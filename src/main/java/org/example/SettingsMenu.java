package org.example;

public enum SettingsMenu {
    NETWORK("Network & internet"),
    CONNECTED_DEVICES("Connected devices"),
    APPS("Apps & notifications"),
    BATTERY("Battery"),
    DISPLAY("Display"),
    SYSTEM("System"); // התפריט שאנחנו צריכים למשימה

    private final String menuName;

    SettingsMenu(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuName() {
        return menuName;
    }
}