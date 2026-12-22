package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class CaretType {
    public static final /* synthetic */ CaretType[] d = {new CaretType("Plain", 0), new CaretType("Rich", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    CaretType EF5;

    public static CaretType valueOf(String str) {
        return (CaretType) Enum.valueOf(CaretType.class, str);
    }

    public static CaretType[] values() {
        return (CaretType[]) d.clone();
    }
}
