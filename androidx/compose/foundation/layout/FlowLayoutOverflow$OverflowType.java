package androidx.compose.foundation.layout;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutOverflow$OverflowType {
    public static final /* synthetic */ FlowLayoutOverflow$OverflowType[] d = {new FlowLayoutOverflow$OverflowType("Visible", 0), new FlowLayoutOverflow$OverflowType("Clip", 1), new FlowLayoutOverflow$OverflowType("ExpandIndicator", 2), new FlowLayoutOverflow$OverflowType("ExpandOrCollapseIndicator", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    FlowLayoutOverflow$OverflowType EF5;

    public static FlowLayoutOverflow$OverflowType valueOf(String str) {
        return (FlowLayoutOverflow$OverflowType) Enum.valueOf(FlowLayoutOverflow$OverflowType.class, str);
    }

    public static FlowLayoutOverflow$OverflowType[] values() {
        return (FlowLayoutOverflow$OverflowType[]) d.clone();
    }
}
