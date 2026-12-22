package androidx.compose.foundation.layout;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Direction {
    public static final Direction d;
    public static final Direction e;
    public static final Direction f;
    public static final /* synthetic */ Direction[] g;

    static {
        Direction direction = new Direction("Vertical", 0);
        d = direction;
        Direction direction2 = new Direction("Horizontal", 1);
        e = direction2;
        Direction direction3 = new Direction("Both", 2);
        f = direction3;
        g = new Direction[]{direction, direction2, direction3};
    }

    public static Direction valueOf(String str) {
        return (Direction) Enum.valueOf(Direction.class, str);
    }

    public static Direction[] values() {
        return (Direction[]) g.clone();
    }
}
