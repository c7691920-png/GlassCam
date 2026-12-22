package androidx.compose.ui.text.input;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class TextInputServiceAndroid$TextInputCommand {
    public static final /* synthetic */ TextInputServiceAndroid$TextInputCommand[] d = {new TextInputServiceAndroid$TextInputCommand("StartInput", 0), new TextInputServiceAndroid$TextInputCommand("StopInput", 1), new TextInputServiceAndroid$TextInputCommand("ShowKeyboard", 2), new TextInputServiceAndroid$TextInputCommand("HideKeyboard", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    TextInputServiceAndroid$TextInputCommand EF5;

    public static TextInputServiceAndroid$TextInputCommand valueOf(String str) {
        return (TextInputServiceAndroid$TextInputCommand) Enum.valueOf(TextInputServiceAndroid$TextInputCommand.class, str);
    }

    public static TextInputServiceAndroid$TextInputCommand[] values() {
        return (TextInputServiceAndroid$TextInputCommand[]) d.clone();
    }
}
