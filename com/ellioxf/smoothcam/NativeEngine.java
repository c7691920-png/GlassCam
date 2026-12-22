package com.ellioxf.smoothcam;

import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class NativeEngine {
    public static final boolean AVAILABLE;

    static {
        boolean z;
        try {
            System.loadLibrary("smoothcam_native");
            try {
                Log.i("SmoothCam", "Loaded native C++17 engine (libsmoothcam_native.so)");
            } catch (Throwable unused) {
            }
            z = true;
        } catch (Throwable th) {
            try {
                Log.w("SmoothCam", "Native C++17 engine unavailable on this ABI, using Java fallback: " + th.getMessage());
            } catch (Throwable unused2) {
            }
            z = false;
        }
        AVAILABLE = z;
    }

    private NativeEngine() {
    }

    public static native void bokehCompositeRows(int[] iArr, float[] fArr, int i, int i2, int[] iArr2, int i3, int i4, int i5, int i6, int i7, int[] iArr3, int[] iArr4, float[] fArr2);

    public static native void bokehGatherRows(int[] iArr, int i, int i2, float[] fArr, int[] iArr2, int i3, int i4, float f, int i5, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6, float[] fArr7, float[] fArr8, float[] fArr9, float[] fArr10, int i6);

    public static native void boxBlurLuma(int[] iArr, int[] iArr2, int[] iArr3, int i, int i2, int i3);

    public static native void boxBlurLumaHalfRes(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int i, int i2, int i3);

    public static native void chromaDenoiseStrip(int[] iArr, int[] iArr2, int[] iArr3, int i, int i2, int i3);

    public static native void computeGuidedFilterAB(int[] iArr, int i, int i2, int i3, float f, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6, float[] fArr7, float[] fArr8, float[] fArr9);

    public static native void guidedRgbFilter(int[] iArr, float[] fArr, float[] fArr2, int i, int i2, int i3, float f);

    public static native void gyroflowLookaheadQuat(long[] jArr, float[] fArr, float[] fArr2, int i, int i2, int i3, long j, long j2, boolean z, boolean z2, float[] fArr3);

    public static native void gyroflowLookaheadQuatV2(long[] jArr, float[] fArr, float[] fArr2, int i, int i2, int i3, long j, long j2, boolean z, boolean z2, float f, int i4, float[] fArr3);

    public static native boolean isSealIntactNative();

    public static native void postSmoothPath(long[] jArr, float[] fArr, float[] fArr2, int i, float[] fArr3, float[] fArr4);

    public static native void radialLensCorrectionRows(int[] iArr, int[] iArr2, int i, int i2, float f, int i3, int i4);

    public static native void smooth1DZeroPhase(float[] fArr, float[] fArr2, int i, int i2);

    public static native void toneMapGcamRows(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, int[] iArr5, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, float f2, float f3, float f4, float f5, float f6, boolean z, float f7, float f8, float f9);

    public static native void trackVisualFlow(ByteBuffer byteBuffer, int i, int i2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z, float f, float f2, boolean z2, float[] fArr);

    public static native boolean verifySealNative(String str, String str2, String str3);
}
