package androidx.compose.ui.graphics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Path$Direction {
    public static final Path$Direction d;
    public static final /* synthetic */ Path$Direction[] e;

    static {
        Path$Direction path$Direction = new Path$Direction("CounterClockwise", 0);
        d = path$Direction;
        e = new Path$Direction[]{path$Direction, new Path$Direction("Clockwise", 1)};
    }

    public static Path$Direction valueOf(String str) {
        return (Path$Direction) Enum.valueOf(Path$Direction.class, str);
    }

    public static Path$Direction[] values() {
        return (Path$Direction[]) e.clone();
    }
}
