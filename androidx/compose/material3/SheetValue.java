package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SheetValue {
    public static final /* synthetic */ SheetValue[] d = {new SheetValue("Hidden", 0), new SheetValue("Expanded", 1), new SheetValue("PartiallyExpanded", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    SheetValue EF5;

    public static SheetValue valueOf(String str) {
        return (SheetValue) Enum.valueOf(SheetValue.class, str);
    }

    public static SheetValue[] values() {
        return (SheetValue[]) d.clone();
    }
}
