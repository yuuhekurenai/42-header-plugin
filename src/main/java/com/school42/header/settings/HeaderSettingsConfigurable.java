package com.school42.header.settings;

import com.intellij.openapi.options.Configurable;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public class HeaderSettingsConfigurable implements Configurable {

    private HeaderSettingsPanel panel;

    @Nls(capitalization = Nls.Capitalization.Title)
    @Override
    public String getDisplayName() {
        return "42 School Header";
    }

    @Override
    public @Nullable JComponent createComponent() {
        panel = new HeaderSettingsPanel();
        return panel.getPanel();
    }

    @Override
    public boolean isModified() {
        HeaderSettings settings = HeaderSettings.getInstance();
        return !panel.getLogin().equals(settings.getLogin())
                || !panel.getEmail().equals(settings.getEmail())
                || panel.isAutoInsert() != settings.isAutoInsertOnCreate()
                || panel.isAutoUpdate() != settings.isAutoUpdateOnSave();
    }

    @Override
    public void apply() {
        HeaderSettings settings = HeaderSettings.getInstance();
        settings.setLogin(panel.getLogin());
        settings.setEmail(panel.getEmail());
        settings.setAutoInsertOnCreate(panel.isAutoInsert());
        settings.setAutoUpdateOnSave(panel.isAutoUpdate());
    }

    @Override
    public void reset() {
        HeaderSettings settings = HeaderSettings.getInstance();
        panel.setLogin(settings.getLogin());
        panel.setEmail(settings.getEmail());
        panel.setAutoInsert(settings.isAutoInsertOnCreate());
        panel.setAutoUpdate(settings.isAutoUpdateOnSave());
    }

    @Override
    public void disposeUIResources() {
        panel = null;
    }
}
