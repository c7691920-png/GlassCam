package com.ellioxf.smoothcam.ui.compose;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class ComposeRoute {
    public static final ComposeRoute d;
    public static final ComposeRoute e;
    public static final ComposeRoute f;
    public static final ComposeRoute g;
    public static final ComposeRoute h;
    public static final /* synthetic */ ComposeRoute[] i;

    static {
        ComposeRoute composeRoute = new ComposeRoute("CAMERA", 0);
        d = composeRoute;
        ComposeRoute composeRoute2 = new ComposeRoute("SETTINGS", 1);
        e = composeRoute2;
        ComposeRoute composeRoute3 = new ComposeRoute("EXPERIMENTAL_LAB", 2);
        f = composeRoute3;
        ComposeRoute composeRoute4 = new ComposeRoute("GALLERY", 3);
        g = composeRoute4;
        ComposeRoute composeRoute5 = new ComposeRoute("GALLERY_EDITOR", 4);
        h = composeRoute5;
        i = new ComposeRoute[]{composeRoute, composeRoute2, composeRoute3, composeRoute4, composeRoute5};
    }

    public static ComposeRoute valueOf(String str) {
        return (ComposeRoute) Enum.valueOf(ComposeRoute.class, str);
    }

    public static ComposeRoute[] values() {
        return (ComposeRoute[]) i.clone();
    }
}
