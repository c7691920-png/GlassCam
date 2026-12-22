package androidx.compose.animation.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RepeatMode {
    public static final /* synthetic */ RepeatMode[] d = {new RepeatMode("Restart", 0), new RepeatMode("Reverse", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    RepeatMode EF5;

    public static RepeatMode valueOf(String str) {
        return (RepeatMode) Enum.valueOf(RepeatMode.class, str);
    }

    public static RepeatMode[] values() {
        return (RepeatMode[]) d.clone();
    }
}
