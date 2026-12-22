package androidx.compose.ui.platform.actionmodecallback;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemOption {
    public static final /* synthetic */ MenuItemOption[] d = {new MenuItemOption("Copy", 0), new MenuItemOption("Paste", 1), new MenuItemOption("Cut", 2), new MenuItemOption("SelectAll", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    MenuItemOption EF5;

    public static MenuItemOption valueOf(String str) {
        return (MenuItemOption) Enum.valueOf(MenuItemOption.class, str);
    }

    public static MenuItemOption[] values() {
        return (MenuItemOption[]) d.clone();
    }
}
