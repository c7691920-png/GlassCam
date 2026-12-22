package androidx.compose.foundation.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class KeyCommand {
    public static final /* synthetic */ KeyCommand[] d = {new KeyCommand("LEFT_CHAR", 0), new KeyCommand("RIGHT_CHAR", 1), new KeyCommand("RIGHT_WORD", 2), new KeyCommand("LEFT_WORD", 3), new KeyCommand("NEXT_PARAGRAPH", 4), new KeyCommand("PREV_PARAGRAPH", 5), new KeyCommand("LINE_START", 6), new KeyCommand("LINE_END", 7), new KeyCommand("LINE_LEFT", 8), new KeyCommand("LINE_RIGHT", 9), new KeyCommand("UP", 10), new KeyCommand("DOWN", 11), new KeyCommand("PAGE_UP", 12), new KeyCommand("PAGE_DOWN", 13), new KeyCommand("HOME", 14), new KeyCommand("END", 15), new KeyCommand("COPY", 16), new KeyCommand("PASTE", 17), new KeyCommand("CUT", 18), new KeyCommand("DELETE_PREV_CHAR", 19), new KeyCommand("DELETE_NEXT_CHAR", 20), new KeyCommand("DELETE_PREV_WORD", 21), new KeyCommand("DELETE_NEXT_WORD", 22), new KeyCommand("DELETE_FROM_LINE_START", 23), new KeyCommand("DELETE_TO_LINE_END", 24), new KeyCommand("SELECT_ALL", 25), new KeyCommand("SELECT_LEFT_CHAR", 26), new KeyCommand("SELECT_RIGHT_CHAR", 27), new KeyCommand("SELECT_UP", 28), new KeyCommand("SELECT_DOWN", 29), new KeyCommand("SELECT_PAGE_UP", 30), new KeyCommand("SELECT_PAGE_DOWN", 31), new KeyCommand("SELECT_HOME", 32), new KeyCommand("SELECT_END", 33), new KeyCommand("SELECT_LEFT_WORD", 34), new KeyCommand("SELECT_RIGHT_WORD", 35), new KeyCommand("SELECT_NEXT_PARAGRAPH", 36), new KeyCommand("SELECT_PREV_PARAGRAPH", 37), new KeyCommand("SELECT_LINE_START", 38), new KeyCommand("SELECT_LINE_END", 39), new KeyCommand("SELECT_LINE_LEFT", 40), new KeyCommand("SELECT_LINE_RIGHT", 41), new KeyCommand("DESELECT", 42), new KeyCommand("NEW_LINE", 43), new KeyCommand("TAB", 44), new KeyCommand("UNDO", 45), new KeyCommand("REDO", 46), new KeyCommand("CHARACTER_PALETTE", 47)};

    /* JADX INFO: Fake field, exist only in values array */
    KeyCommand EF5;

    public static KeyCommand valueOf(String str) {
        return (KeyCommand) Enum.valueOf(KeyCommand.class, str);
    }

    public static KeyCommand[] values() {
        return (KeyCommand[]) d.clone();
    }
}
