package defpackage;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n2 {
    public static /* synthetic */ CameraCharacteristics.Key A(String str) {
        return new CameraCharacteristics.Key(str, Integer.class);
    }

    public static /* synthetic */ CameraCharacteristics.Key B(String str) {
        return new CameraCharacteristics.Key(str, Byte.class);
    }

    public static /* synthetic */ CameraCharacteristics.Key C(String str) {
        return new CameraCharacteristics.Key(str, Float.class);
    }

    public static /* synthetic */ CameraCharacteristics.Key D(String str) {
        return new CameraCharacteristics.Key(str, String.class);
    }

    public static /* synthetic */ BlendModeColorFilter f(int i, BlendMode blendMode) {
        return new BlendModeColorFilter(i, blendMode);
    }

    public static /* synthetic */ CameraCharacteristics.Key g(String str) {
        return new CameraCharacteristics.Key(str, int[].class);
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ CameraCharacteristics.Key v(String str) {
        return new CameraCharacteristics.Key(str, byte[].class);
    }

    public static /* synthetic */ CameraCharacteristics.Key y(String str) {
        return new CameraCharacteristics.Key(str, float[].class);
    }
}
