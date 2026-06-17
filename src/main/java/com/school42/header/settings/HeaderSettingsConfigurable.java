package com.school42.header.settings;

import com.intellij.openapi.options.Configurable;
import com.school42.header.norminette.NorminetteDetector;
import com.school42.header.norminette.NorminetteNotifier;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public class HeaderSettingsConfigurable implements Configurable {

    private HeaderSettingsPanel panel;

    @Nls(capitalization = Nls.Capitalization.Title)
    @Override
    public String getDisplayName() { return "42 School Header"; }

    @Override
    public @Nullable JComponent createComponent() {
        panel = new HeaderSettingsPanel();
        return panel.getPanel();
    }

    @Override
    public boolean isModified() {
        HeaderSettings s = HeaderSettings.getInstance();
        return !panel.getLogin().equals(s.getLogin())
            || !panel.getEmail().equals(s.getEmail())
            || panel.isAutoInsert()      != s.isAutoInsertOnCreate()
            || panel.isAutoUpdate()      != s.isAutoUpdateOnSave()
            || panel.isNorminette()      != s.isNorminetteEnabled()
            || !panel.getNorminettePath().equals(s.getNorminettePath());
    }

    @Override
    public void apply() {
        HeaderSettings s = HeaderSettings.getInstance();
        s.setLogin(panel.getLogin());
        s.setEmail(panel.getEmail());
        s.setAutoInsertOnCreate(panel.isAutoInsert());
        s.setAutoUpdateOnSave(panel.isAutoUpdate());
        s.setNorminetteEnabled(panel.isNorminette());
        s.setNorminettePath(panel.getNorminettePath());

        // Reset caches so changes take effect immediately
        NorminetteDetector.resetCache();
        NorminetteNotifier.reset();
    }

    @Override
    public void reset() {
        HeaderSettings s = HeaderSettings.getInstance();
        panel.setLogin(s.getLogin());
        panel.setEmail(s.getEmail());
        panel.setAutoInsert(s.isAutoInsertOnCreate());
        panel.setAutoUpdate(s.isAutoUpdateOnSave());
        panel.setNorminette(s.isNorminetteEnabled());
        panel.setNorminettePath(s.getNorminettePath());
    }

    @Override
    public void disposeUIResources() { panel = null; }
}
