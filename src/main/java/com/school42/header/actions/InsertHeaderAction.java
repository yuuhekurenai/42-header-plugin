package com.school42.header.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.vfs.VirtualFile;
import com.school42.header.HeaderGenerator;
import org.jetbrains.annotations.NotNull;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InsertHeaderAction extends AnAction {

    private static final Pattern HEADER_PRESENT = Pattern.compile(
            "^/\\* \\*{74} \\*/$", Pattern.MULTILINE
    );

    private static final Pattern UPDATED_PATTERN = Pattern.compile(
            "(/\\*   Updated: )(\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2})( by \\S+)([\\s\\S]*?\\*/)"
    );

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Editor editor    = e.getData(CommonDataKeys.EDITOR);
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);

        if (editor == null || file == null) return;
        if (file.isDirectory() || file.getFileType().isBinary()) return;

        Document doc = editor.getDocument();
        String text  = doc.getText();

        ApplicationManager.getApplication().runWriteAction(() -> {
            if (HEADER_PRESENT.matcher(text).find()) {
                Matcher m = UPDATED_PATTERN.matcher(text);
                if (m.find()) {
                    String prefix  = m.group(1);
                    String login   = m.group(3);
                    String right   = "###   ########.fr       */";
                    String newLeft = prefix + HeaderGenerator.now() + login;
                    int spaces     = 80 - newLeft.length() - right.length();
                    if (spaces < 1) spaces = 1;
                    String newLine = newLeft + " ".repeat(spaces) + right;

                    doc.setText(text.substring(0, m.start())
                              + newLine
                              + text.substring(m.end()));
                }
            } else {
                String header = HeaderGenerator.generate(file.getName());
                doc.setText(header + (text.isEmpty() ? "" : "\n" + text));
            }
        });
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        // Enable for any non-binary file
        e.getPresentation().setEnabled(
                file != null && !file.isDirectory() && !file.getFileType().isBinary()
        );
    }
}
