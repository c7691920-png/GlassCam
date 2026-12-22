package androidx.compose.ui.text.android.animation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentType {
    public static final /* synthetic */ SegmentType[] d = {new SegmentType("Document", 0), new SegmentType("Paragraph", 1), new SegmentType("Line", 2), new SegmentType("Word", 3), new SegmentType("Character", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    SegmentType EF5;

    public static SegmentType valueOf(String str) {
        return (SegmentType) Enum.valueOf(SegmentType.class, str);
    }

    public static SegmentType[] values() {
        return (SegmentType[]) d.clone();
    }
}
