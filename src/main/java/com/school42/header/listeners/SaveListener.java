package com.school42.header.listeners;

import com.intellij.openapi.editor.Document;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.fileEditor.FileDocumentManagerListener;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.project.ProjectManager;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.application.ApplicationManager;
import com.school42.header.HeaderGenerator;
import com.school42.header.norminette.NorminetteCache;
import com.school42.header.norminette.NorminetteDetector;
import com.school42.header.norminette.NorminetteNotifier;
import com.school42.header.settings.HeaderSettings;
import org.jetbrains.annotations.NotNull;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SaveListener implements FileDocumentManagerListener {

    private static final Pattern UPDATED_PATTERN = Pattern.compile(
            "(/\\*   Updated: )(\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2})( by \\S+)"
    );

    @Override
    public void beforeDocumentSaving(@NotNull Document document) {
        VirtualFile file = FileDocumentManager.getInstance().getFile(document);
        if (file == null) return;

        String ext = file.getExtension();
        if (!"c".equals(ext) && !"h".equals(ext)) return;

        HeaderSettings settings = HeaderSettings.getInstance();

        // 1. Update the Updated: timestamp
        if (settings.isAutoUpdateOnSave()) {
            String text    = document.getText();
            Matcher matcher = UPDATED_PATTERN.matcher(text);
            if (matcher.find()) {
                String newLeft  = matcher.group(1) + HeaderGenerator.now() + matcher.group(3);
                String right    = "###   ########.fr       */";
                int spaces      = 80 - newLeft.length() - right.length();
                if (spaces < 1) spaces = 1;
                String newLine  = newLeft + " ".repeat(spaces) + right;
                String newText  = text.substring(0, matcher.start())
                                + newLine
                                + text.substring(matcher.end());
                if (!newText.equals(text)) {
                    ApplicationManager.getApplication().runWriteAction(() ->
                            document.setText(newText));
                }
            }
        }

        // 2. Run norminette in background after save
        if (settings.isNorminetteEnabled()) {
            String path = file.getPath();
            if (NorminetteDetector.getOS() == NorminetteDetector.OS.WINDOWS) {
                path = path.replace('/', '\\');
            }

            if (!NorminetteDetector.isInstalled()) {
                // Show notification once
                Project project = getActiveProject();
                if (project != null) {
                    NorminetteNotifier.notifyNotInstalled(project);
                }
                return;
            }

            // Invalidate old cache and schedule fresh run
            NorminetteCache.invalidate(path);
            final String finalPath = path;
            Project project = getActiveProject();
            NorminetteCache.runAsync(finalPath, file, project);
        }
    }

    private Project getActiveProject() {
        Project[] projects = ProjectManager.getInstance().getOpenProjects();
        if (projects.length > 0) return projects[0];
        return null;
    }
}
