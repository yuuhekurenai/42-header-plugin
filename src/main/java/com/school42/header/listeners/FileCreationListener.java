package com.school42.header.listeners;

import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.event.EditorFactoryEvent;
import com.intellij.openapi.editor.event.EditorFactoryListener;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.application.ApplicationManager;
import com.school42.header.HeaderGenerator;
import com.school42.header.settings.HeaderSettings;
import org.jetbrains.annotations.NotNull;

public class FileCreationListener implements EditorFactoryListener {

    @Override
    public void editorCreated(@NotNull EditorFactoryEvent event) {
        if (!HeaderSettings.getInstance().isAutoInsertOnCreate()) return;

        Editor editor = event.getEditor();
        VirtualFile file = FileDocumentManager.getInstance().getFile(editor.getDocument());
        if (file == null) return;

        // Skip directories and binary files
        if (file.isDirectory() || file.getFileType().isBinary()) return;

        // Only insert if the file is empty (new file)
        if (!editor.getDocument().getText().trim().isEmpty()) return;

        ApplicationManager.getApplication().invokeLater(() ->
            ApplicationManager.getApplication().runWriteAction(() -> {
                String header = HeaderGenerator.generate(file.getName());
                editor.getDocument().setText(header + "\n");
            })
        );
    }
}
