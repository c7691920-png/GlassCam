package kotlin.io.path;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class PathWalkOption {
    public static final /* synthetic */ PathWalkOption[] d = {new PathWalkOption("INCLUDE_DIRECTORIES", 0), new PathWalkOption("BREADTH_FIRST", 1), new PathWalkOption("FOLLOW_LINKS", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    PathWalkOption EF5;

    public static PathWalkOption valueOf(String str) {
        return (PathWalkOption) Enum.valueOf(PathWalkOption.class, str);
    }

    public static PathWalkOption[] values() {
        return (PathWalkOption[]) d.clone();
    }
}
