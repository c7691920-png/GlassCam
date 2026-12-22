package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class SliderComponents {
    public static final SliderComponents d;
    public static final SliderComponents e;
    public static final /* synthetic */ SliderComponents[] f;

    static {
        SliderComponents sliderComponents = new SliderComponents("THUMB", 0);
        d = sliderComponents;
        SliderComponents sliderComponents2 = new SliderComponents("TRACK", 1);
        e = sliderComponents2;
        f = new SliderComponents[]{sliderComponents, sliderComponents2};
    }

    public static SliderComponents valueOf(String str) {
        return (SliderComponents) Enum.valueOf(SliderComponents.class, str);
    }

    public static SliderComponents[] values() {
        return (SliderComponents[]) f.clone();
    }
}
