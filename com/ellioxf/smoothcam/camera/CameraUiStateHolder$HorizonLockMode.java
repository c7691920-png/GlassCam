package com.ellioxf.smoothcam.camera;

import defpackage.es;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CameraUiStateHolder$HorizonLockMode {
    public static final CameraUiStateHolder$HorizonLockMode d;
    public static final /* synthetic */ CameraUiStateHolder$HorizonLockMode[] e;
    public static final /* synthetic */ es f;

    static {
        CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode = new CameraUiStateHolder$HorizonLockMode("OFF", 0);
        d = cameraUiStateHolder$HorizonLockMode;
        CameraUiStateHolder$HorizonLockMode[] cameraUiStateHolder$HorizonLockModeArr = {cameraUiStateHolder$HorizonLockMode, new CameraUiStateHolder$HorizonLockMode("LEVEL", 1), new CameraUiStateHolder$HorizonLockMode("FULL_360", 2)};
        e = cameraUiStateHolder$HorizonLockModeArr;
        f = new es(cameraUiStateHolder$HorizonLockModeArr);
    }

    public static CameraUiStateHolder$HorizonLockMode valueOf(String str) {
        return (CameraUiStateHolder$HorizonLockMode) Enum.valueOf(CameraUiStateHolder$HorizonLockMode.class, str);
    }

    public static CameraUiStateHolder$HorizonLockMode[] values() {
        return (CameraUiStateHolder$HorizonLockMode[]) e.clone();
    }
}
