package com.school42.header.settings;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@State(
        name = "com.school42.header.settings.HeaderSettings",
        storages = @Storage("42HeaderSettings.xml")
)
public class HeaderSettings implements PersistentStateComponent<HeaderSettings.State> {

    public static class State {
        public String login = "your_login";
        public String email = "your_login@student.42.fr";
        public boolean autoInsertOnCreate = true;
        public boolean autoUpdateOnSave = true;
    }

    private State myState = new State();

    public static HeaderSettings getInstance() {
        return ApplicationManager.getApplication().getService(HeaderSettings.class);
    }

    @Override
    public @Nullable State getState() {
        return myState;
    }

    @Override
    public void loadState(@NotNull State state) {
        myState = state;
    }

    public String getLogin() {
        return myState.login;
    }

    public void setLogin(String login) {
        myState.login = login;
    }

    public String getEmail() {
        return myState.email;
    }

    public void setEmail(String email) {
        myState.email = email;
    }

    public boolean isAutoInsertOnCreate() {
        return myState.autoInsertOnCreate;
    }

    public void setAutoInsertOnCreate(boolean value) {
        myState.autoInsertOnCreate = value;
    }

    public boolean isAutoUpdateOnSave() {
        return myState.autoUpdateOnSave;
    }

    public void setAutoUpdateOnSave(boolean value) {
        myState.autoUpdateOnSave = value;
    }
}
