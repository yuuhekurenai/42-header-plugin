package com.school42.header.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;
import com.school42.header.HeaderGenerator;
import org.jetbrains.annotations.NotNull;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Action: Tools -> Insert 42 Header  (Alt+H)
 *
 * - File has no header  -> inserts full header at top
 * - File already has header -> updates the "Updated:" timestamp only
 */
public class InsertHeaderAction extends AnAction {

    // Detects the 42 header separator line
    private static final Pattern HEADER_PRESENT = Pattern.compile(
            "^/\\* \\*{74} \\*/$", Pattern.MULTILINE
    );

    // Matches the Created timestamp to preserve it
    private static final Pattern CREATED_PATTERN = Pattern.compile(
            "/\\*   Created: (\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2})"
    );

    // Matches the Updated line for replacement
    private static final Pattern UPDATED_PATTERN = Pattern.compile(
            "(/\\*   Updated: )(\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2})( by \\S+)"
    );

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Editor editor    = e.getData(CommonDataKeys.EDITOR);
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);

        if (editor == null || file == null) return;

        String ext = file.getExtension();
        if (!"c".equals(ext) && !"h".equals(ext)) {
            Messages.showInfoMessage(
                    "42 header can only be inserted in .c and .h files.",
                    "42 School Header");
            return;
        }

        Document doc  = editor.getDocument();
        String text   = doc.getText();

        ApplicationManager.getApplication().runWriteAction(() -> {
            if (HEADER_PRESENT.matcher(text).find()) {
                // Header exists -> only update the Updated timestamp
                Matcher m = UPDATED_PATTERN.matcher(text);
                if (m.find()) {
                    String newLeft  = m.group(1) + HeaderGenerator.now() + m.group(3);
                    String right    = "###   ########.fr       */";
                    int spaces      = 80 - newLeft.length() - right.length();
                    if (spaces < 1) spaces = 1;
                    String newLine  = newLeft + " ".repeat(spaces) + right;
                    String newText  = text.substring(0, m.start())
                                   + newLine
                                   + text.substring(m.end());
                    doc.setText(newText);
                }
            } else {
                // No header -> insert fresh header preserving any existing content
                String header = HeaderGenerator.generate(file.getName());
                if (text.isEmpty()) {
                    doc.setText(header);
                } else {
                    doc.setText(header + "\n" + text);
                }
            }
        });
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        boolean enabled  = file != null
                && ("c".equals(file.getExtension()) || "h".equals(file.getExtension()));
        e.getPresentation().setEnabled(enabled);
    }
}
