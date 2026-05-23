package com.school42.header.listeners;

import com.intellij.openapi.editor.Document;
import com.intellij.openapi.fileEditor.FileDocumentManagerListener;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.application.ApplicationManager;
import com.school42.header.HeaderGenerator;
import com.school42.header.settings.HeaderSettings;
import org.jetbrains.annotations.NotNull;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SaveListener implements FileDocumentManagerListener {

    // Captures group(1)=prefix "/*   Updated: ", group(2)=timestamp, group(3)=" by login"
    private static final Pattern UPDATED_PATTERN = Pattern.compile(
            "(/\\*   Updated: )(\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2})( by \\S+)"
    );

    @Override
    public void beforeDocumentSaving(@NotNull Document document) {
        if (!HeaderSettings.getInstance().isAutoUpdateOnSave()) return;

        VirtualFile file = FileDocumentManager.getInstance().getFile(document);
        if (file == null) return;

        String ext = file.getExtension();
        if (!"c".equals(ext) && !"h".equals(ext)) return;

        String text = document.getText();
        Matcher matcher = UPDATED_PATTERN.matcher(text);
        if (!matcher.find()) return;

        String newTimestamp = HeaderGenerator.now();
        // Rebuild the left portion with the new timestamp
        String newLeft   = matcher.group(1) + newTimestamp + matcher.group(3);
        String right     = "###   ########.fr       */";
        int spaces       = 80 - newLeft.length() - right.length();
        if (spaces < 1) spaces = 1;
        String newLine   = newLeft + " ".repeat(spaces) + right;

        // Replace only the matched portion (group 1+2+3) with the new line content
        String newText = text.substring(0, matcher.start())
                + newLine
                + text.substring(matcher.end());

        if (!newText.equals(text)) {
            ApplicationManager.getApplication().runWriteAction(() ->
                    document.setText(newText));
        }
    }
}
