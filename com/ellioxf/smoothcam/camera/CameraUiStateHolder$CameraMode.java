package com.ellioxf.smoothcam.camera;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CameraUiStateHolder$CameraMode {
    public static final CameraUiStateHolder$CameraMode d;
    public static final CameraUiStateHolder$CameraMode e;
    public static final CameraUiStateHolder$CameraMode f;
    public static final CameraUiStateHolder$CameraMode g;
    public static final CameraUiStateHolder$CameraMode h;
    public static final CameraUiStateHolder$CameraMode i;
    public static final CameraUiStateHolder$CameraMode j;
    public static final CameraUiStateHolder$CameraMode k;
    public static final CameraUiStateHolder$CameraMode l;
    public static final /* synthetic */ CameraUiStateHolder$CameraMode[] m;

    static {
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode = new CameraUiStateHolder$CameraMode("TIMELAPSE", 0);
        d = cameraUiStateHolder$CameraMode;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode2 = new CameraUiStateHolder$CameraMode("SLOMO", 1);
        e = cameraUiStateHolder$CameraMode2;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode3 = new CameraUiStateHolder$CameraMode("CINEMATIC", 2);
        f = cameraUiStateHolder$CameraMode3;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode4 = new CameraUiStateHolder$CameraMode("VIDEO", 3);
        g = cameraUiStateHolder$CameraMode4;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode5 = new CameraUiStateHolder$CameraMode("PHOTO", 4);
        h = cameraUiStateHolder$CameraMode5;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode6 = new CameraUiStateHolder$CameraMode("PORTRAIT", 5);
        i = cameraUiStateHolder$CameraMode6;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode7 = new CameraUiStateHolder$CameraMode("NIGHT", 6);
        j = cameraUiStateHolder$CameraMode7;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode8 = new CameraUiStateHolder$CameraMode("PRO", 7);
        k = cameraUiStateHolder$CameraMode8;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode9 = new CameraUiStateHolder$CameraMode("XPAN", 8);
        l = cameraUiStateHolder$CameraMode9;
        m = new CameraUiStateHolder$CameraMode[]{cameraUiStateHolder$CameraMode, cameraUiStateHolder$CameraMode2, cameraUiStateHolder$CameraMode3, cameraUiStateHolder$CameraMode4, cameraUiStateHolder$CameraMode5, cameraUiStateHolder$CameraMode6, cameraUiStateHolder$CameraMode7, cameraUiStateHolder$CameraMode8, cameraUiStateHolder$CameraMode9};
    }

    public static CameraUiStateHolder$CameraMode valueOf(String str) {
        return (CameraUiStateHolder$CameraMode) Enum.valueOf(CameraUiStateHolder$CameraMode.class, str);
    }

    public static CameraUiStateHolder$CameraMode[] values() {
        return (CameraUiStateHolder$CameraMode[]) m.clone();
    }
}
