package com.school42.header.listeners;

import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.EditorFactory;
import com.intellij.openapi.editor.event.DocumentEvent;
import com.intellij.openapi.editor.event.DocumentListener;
import com.intellij.openapi.editor.event.EditorFactoryEvent;
import com.intellij.openapi.editor.event.EditorFactoryListener;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.application.ApplicationManager;
import com.school42.header.HeaderGenerator;
import com.school42.header.settings.HeaderSettings;
import org.jetbrains.annotations.NotNull;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Updates the "Updated:" timestamp on every document change (not just on save),
 * since CLion does not have auto-save like VSCode.
 *
 * Uses EditorFactoryListener to attach a DocumentListener to each opened editor.
 */
public class SaveListener implements EditorFactoryListener {

    private static final Pattern UPDATED_PATTERN = Pattern.compile(
            "(/\\*   Updated: )(\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2})( by \\S+)([\\s\\S]*?\\*/)"
    );

    @Override
    public void editorCreated(@NotNull EditorFactoryEvent event) {
        Document document = event.getEditor().getDocument();

        document.addDocumentListener(new DocumentListener() {
            // Flag to prevent recursive updates when we write the new timestamp
            private boolean updating = false;

            @Override
            public void documentChanged(@NotNull DocumentEvent e) {
                if (updating) return;
                if (!HeaderSettings.getInstance().isAutoUpdateOnSave()) return;

                VirtualFile file = FileDocumentManager.getInstance().getFile(document);
                if (file == null) return;
                if (file.isDirectory() || file.getFileType().isBinary()) return;

                String text = document.getText();
                Matcher matcher = UPDATED_PATTERN.matcher(text);
                if (!matcher.find()) return;

                // Don't update if the change IS inside the Updated line (avoid loop)
                int changeStart = e.getOffset();
                if (changeStart >= matcher.start() && changeStart <= matcher.end()) return;

                String prefix  = matcher.group(1);
                String login   = matcher.group(3);
                String right   = "###   ########.fr       */";
                String newLeft = prefix + HeaderGenerator.now() + login;
                int spaces     = 80 - newLeft.length() - right.length();
                if (spaces < 1) spaces = 1;
                String newLine = newLeft + " ".repeat(spaces) + right;

                String newText = text.substring(0, matcher.start())
                               + newLine
                               + text.substring(matcher.end());

                if (!newText.equals(text)) {
                    updating = true;
                    ApplicationManager.getApplication().runWriteAction(() -> {
                        try {
                            document.setText(newText);
                        } finally {
                            updating = false;
                        }
                    });
                }
            }
        });
    }
}
