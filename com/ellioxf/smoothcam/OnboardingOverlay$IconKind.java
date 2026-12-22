package com.ellioxf.smoothcam;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class OnboardingOverlay$IconKind {
    public static final OnboardingOverlay$IconKind d;
    public static final OnboardingOverlay$IconKind e;
    public static final OnboardingOverlay$IconKind f;
    public static final OnboardingOverlay$IconKind g;
    public static final OnboardingOverlay$IconKind h;
    public static final OnboardingOverlay$IconKind i;
    public static final /* synthetic */ OnboardingOverlay$IconKind[] j;

    static {
        OnboardingOverlay$IconKind onboardingOverlay$IconKind = new OnboardingOverlay$IconKind("CAMERA", 0);
        d = onboardingOverlay$IconKind;
        OnboardingOverlay$IconKind onboardingOverlay$IconKind2 = new OnboardingOverlay$IconKind("MIC", 1);
        e = onboardingOverlay$IconKind2;
        OnboardingOverlay$IconKind onboardingOverlay$IconKind3 = new OnboardingOverlay$IconKind("GALLERY", 2);
        f = onboardingOverlay$IconKind3;
        OnboardingOverlay$IconKind onboardingOverlay$IconKind4 = new OnboardingOverlay$IconKind("STAB", 3);
        g = onboardingOverlay$IconKind4;
        OnboardingOverlay$IconKind onboardingOverlay$IconKind5 = new OnboardingOverlay$IconKind("LENS", 4);
        h = onboardingOverlay$IconKind5;
        OnboardingOverlay$IconKind onboardingOverlay$IconKind6 = new OnboardingOverlay$IconKind("VIDEO", 5);
        i = onboardingOverlay$IconKind6;
        j = new OnboardingOverlay$IconKind[]{onboardingOverlay$IconKind, onboardingOverlay$IconKind2, onboardingOverlay$IconKind3, onboardingOverlay$IconKind4, onboardingOverlay$IconKind5, onboardingOverlay$IconKind6};
    }

    public static OnboardingOverlay$IconKind valueOf(String str) {
        return (OnboardingOverlay$IconKind) Enum.valueOf(OnboardingOverlay$IconKind.class, str);
    }

    public static OnboardingOverlay$IconKind[] values() {
        return (OnboardingOverlay$IconKind[]) j.clone();
    }
}
