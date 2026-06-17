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
        public String  login              = "your_login";
        public String  email              = "your_login@student.42.fr";
        public boolean autoInsertOnCreate = true;
        public boolean autoUpdateOnSave   = true;
        public boolean norminetteEnabled  = true;
        public String  norminettePath     = "";
    }

    private State myState = new State();

    public static HeaderSettings getInstance() {
        return ApplicationManager.getApplication().getService(HeaderSettings.class);
    }

    @Override public @Nullable State getState()           { return myState; }
    @Override public void loadState(@NotNull State state) { myState = state; }

    public String  getLogin()               { return myState.login; }
    public void    setLogin(String v)       { myState.login = v; }
    public String  getEmail()               { return myState.email; }
    public void    setEmail(String v)       { myState.email = v; }
    public boolean isAutoInsertOnCreate()   { return myState.autoInsertOnCreate; }
    public void    setAutoInsertOnCreate(boolean v) { myState.autoInsertOnCreate = v; }
    public boolean isAutoUpdateOnSave()     { return myState.autoUpdateOnSave; }
    public void    setAutoUpdateOnSave(boolean v)   { myState.autoUpdateOnSave = v; }
    public boolean isNorminetteEnabled()    { return myState.norminetteEnabled; }
    public void    setNorminetteEnabled(boolean v)  { myState.norminetteEnabled = v; }
    public String  getNorminettePath()      { return myState.norminettePath; }
    public void    setNorminettePath(String v)      { myState.norminettePath = v; }
}
