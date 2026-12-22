package androidx.compose.ui.node;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNode$UsageByParent {
    public static final LayoutNode$UsageByParent d;
    public static final LayoutNode$UsageByParent e;
    public static final LayoutNode$UsageByParent f;
    public static final /* synthetic */ LayoutNode$UsageByParent[] g;

    static {
        LayoutNode$UsageByParent layoutNode$UsageByParent = new LayoutNode$UsageByParent("InMeasureBlock", 0);
        d = layoutNode$UsageByParent;
        LayoutNode$UsageByParent layoutNode$UsageByParent2 = new LayoutNode$UsageByParent("InLayoutBlock", 1);
        e = layoutNode$UsageByParent2;
        LayoutNode$UsageByParent layoutNode$UsageByParent3 = new LayoutNode$UsageByParent("NotUsed", 2);
        f = layoutNode$UsageByParent3;
        g = new LayoutNode$UsageByParent[]{layoutNode$UsageByParent, layoutNode$UsageByParent2, layoutNode$UsageByParent3};
    }

    public static LayoutNode$UsageByParent valueOf(String str) {
        return (LayoutNode$UsageByParent) Enum.valueOf(LayoutNode$UsageByParent.class, str);
    }

    public static LayoutNode$UsageByParent[] values() {
        return (LayoutNode$UsageByParent[]) g.clone();
    }
}
