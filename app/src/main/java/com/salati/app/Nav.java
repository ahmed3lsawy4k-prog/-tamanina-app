package com.salati.app;

public class Nav {

    public static final String TAB_HOME    = "home";
    public static final String TAB_FOCUS   = "focus";
    public static final String TAB_WORSHIP = "worship";
    public static final String TAB_LIFE    = "life";
    public static final String TAB_MORE    = "more";

    public interface Host {
        void navigateTo(String tabId);
    }

    private Nav() {}
}
