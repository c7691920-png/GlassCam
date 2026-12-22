package kotlin.io;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FileWalkDirection {
    public static final /* synthetic */ FileWalkDirection[] d = {new FileWalkDirection("TOP_DOWN", 0), new FileWalkDirection("BOTTOM_UP", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    FileWalkDirection EF5;

    public static FileWalkDirection valueOf(String str) {
        return (FileWalkDirection) Enum.valueOf(FileWalkDirection.class, str);
    }

    public static FileWalkDirection[] values() {
        return (FileWalkDirection[]) d.clone();
    }
}
