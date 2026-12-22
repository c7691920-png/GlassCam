package com.ellioxf.smoothcam.camera;

import defpackage.es;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CameraUiStateHolder$StabilizationMode {
    public static final CameraUiStateHolder$StabilizationMode d;
    public static final CameraUiStateHolder$StabilizationMode e;
    public static final /* synthetic */ CameraUiStateHolder$StabilizationMode[] f;
    public static final /* synthetic */ es g;

    static {
        CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode = new CameraUiStateHolder$StabilizationMode("OFF", 0);
        d = cameraUiStateHolder$StabilizationMode;
        CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode2 = new CameraUiStateHolder$StabilizationMode("SOFT_EIS", 1);
        e = cameraUiStateHolder$StabilizationMode2;
        CameraUiStateHolder$StabilizationMode[] cameraUiStateHolder$StabilizationModeArr = {cameraUiStateHolder$StabilizationMode, cameraUiStateHolder$StabilizationMode2, new CameraUiStateHolder$StabilizationMode("SUPER_EIS", 2), new CameraUiStateHolder$StabilizationMode("POST_2PASS", 3)};
        f = cameraUiStateHolder$StabilizationModeArr;
        g = new es(cameraUiStateHolder$StabilizationModeArr);
    }

    public static CameraUiStateHolder$StabilizationMode valueOf(String str) {
        return (CameraUiStateHolder$StabilizationMode) Enum.valueOf(CameraUiStateHolder$StabilizationMode.class, str);
    }

    public static CameraUiStateHolder$StabilizationMode[] values() {
        return (CameraUiStateHolder$StabilizationMode[]) f.clone();
    }
}
