package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Gainmap;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.AudioAttributes;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.DisplayCutout;
import android.view.Surface;
import android.view.View;
import android.view.WindowInsets;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.NativeEngine;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class yh {
    static final String FOLDER_GUARD_AMIAXF = "[AmiaXf] Renaming DCIM/SmoothCam to your cheap knockoff name? So shameless, sweetheart~ ♡";
    static final String FOLDER_GUARD_ELLIOWZ = "[EllioWz] Altering save paths and Log tags will never make this architecture yours.";
    public static volatile Vibrator a = null;
    public static volatile Boolean b = null;
    public static long c = 0;
    public static volatile boolean d = true;
    public static volatile int e = 65;
    public static volatile int f = 14;
    public static volatile int g = 30;
    public static volatile ArrayList h;
    public static volatile Boolean i;
    public static volatile Integer j;
    public static volatile Boolean k;
    public static volatile Boolean l;
    public static final int[] m = {57, 14, 5, 65, 19, 17, 232, 226, 253, 225, 198, 137, 221, 216, 211, 172, 190, 185, 187, 190, 139};
    public static final int[] n = {110, 41, 36, 61, 45, 8, 71, 45, 20, 17, 230, 248, 240};
    public static final int[] o = {69, 67, 180, 187, 182, 161, 170, 149, 154, 128, 253, 132, 244, 246, 225, 239, 162, 222, 197, 190, 198, 52, 59, 82, 45, 23, 24, 7, 7, 8, 112, 123, 23, 105, 89, 91, 43, 70, 72, 179, 190, 212, 173, 150, 151, 158, 243, 132, 129, 136, 149, 158, 157, 222, 169, 192, 191, 67, 48, 40, 82, 45, 23, 21};
    public static volatile int p = 1;

    public static void A(OutputConfiguration outputConfiguration) {
        if (outputConfiguration == null || Build.VERSION.SDK_INT < 33) {
            return;
        }
        try {
            outputConfiguration.setDynamicRangeProfile(2L);
        } catch (Throwable unused) {
        }
    }

    public static String B(int i2, int[] iArr) {
        char[] cArr = new char[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            cArr[i3] = (char) (iArr[i3] ^ (((i3 * 7) + i2) & 255));
        }
        return new String(cArr);
    }

    public static void C(View view, int i2, boolean z) {
        int iMax;
        try {
            if (d && view != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j2 = i2 == 0 ? 38L : 18L;
                if (z || jUptimeMillis - c >= j2) {
                    c = jUptimeMillis;
                    Vibrator vibratorD = D(view.getContext());
                    if (vibratorD != null && vibratorD.hasVibrator()) {
                        boolean zBooleanValue = b != null ? b.booleanValue() : vibratorD.hasAmplitudeControl();
                        float fMax = Math.max(0.1f, Math.min(1.0f, e / 100.0f));
                        int iMax2 = Math.max(4, Math.min(40, f));
                        int i3 = 16;
                        if (i2 <= 0) {
                            iMax2 = Math.max(3, Math.round(iMax2 * 0.72f));
                            iMax = Math.max(10, Math.min(255, Math.round(145.0f * fMax)));
                        } else if (i2 == 1) {
                            iMax = Math.max(16, Math.min(255, Math.round(210.0f * fMax)));
                        } else {
                            iMax2 = Math.min(60, Math.round(iMax2 * 1.35f));
                            iMax = Math.max(24, Math.min(255, Math.round(255.0f * fMax)));
                        }
                        if (!zBooleanValue) {
                            if (i2 <= 0) {
                                i3 = 8;
                            } else if (i2 == 1) {
                                i3 = 12;
                            }
                            iMax2 = Math.max(i3, Math.round(((fMax * 0.55f) + 0.65f) * iMax2));
                        }
                        VibrationEffect vibrationEffectCreateOneShot = zBooleanValue ? VibrationEffect.createOneShot(iMax2, iMax) : VibrationEffect.createOneShot(iMax2, -1);
                        if (Build.VERSION.SDK_INT >= 33) {
                            vibratorD.vibrate(vibrationEffectCreateOneShot, VibrationAttributes.createForUsage(50));
                        } else {
                            vibratorD.vibrate(vibrationEffectCreateOneShot, new AudioAttributes.Builder().setUsage(13).setContentType(4).build());
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static Vibrator D(Context context) {
        VibratorManager vibratorManagerH;
        Vibrator defaultVibrator = a;
        if (defaultVibrator != null) {
            return defaultVibrator;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (Build.VERSION.SDK_INT >= 31 && (vibratorManagerH = s2.h(context.getSystemService("vibrator_manager"))) != null) {
                defaultVibrator = vibratorManagerH.getDefaultVibrator();
            }
            if (defaultVibrator == null) {
                defaultVibrator = (Vibrator) context.getSystemService("vibrator");
            }
        } catch (Throwable unused) {
        }
        a = defaultVibrator;
        if (defaultVibrator != null) {
            try {
                b = Boolean.valueOf(defaultVibrator.hasAmplitudeControl());
                if (Build.VERSION.SDK_INT >= 30) {
                    boolean[] zArrArePrimitivesSupported = defaultVibrator.arePrimitivesSupported(8, 7);
                    if (zArrArePrimitivesSupported != null && zArrArePrimitivesSupported.length > 0) {
                        boolean z = zArrArePrimitivesSupported[0];
                    }
                    if (zArrArePrimitivesSupported != null && zArrArePrimitivesSupported.length > 1) {
                        boolean z2 = zArrArePrimitivesSupported[1];
                    }
                }
            } catch (Throwable unused2) {
                b = Boolean.FALSE;
            }
        }
        return defaultVibrator;
    }

    public static String a() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            return z1.m("API ", i2, " (Native AGSL Liquid Glass)");
        }
        if (i2 >= 31) {
            return z1.m("API ", i2, " (LiquidGlassGL + RenderEffect)");
        }
        if (i2 >= 29) {
            return z1.m("API ", i2, " (LiquidGlassGL + Scoped Storage)");
        }
        return i2 >= 28 ? z1.m("API ", i2, " (LiquidGlassGL + Legacy Storage)") : z1.m("API ", i2, " (LiquidGlassGL + Legacy Camera2 & Storage)");
    }

    public static void b(Bitmap bitmap, byte[] bArr, int i2, int i3, float f2) {
        if (Build.VERSION.SDK_INT < 34 || bitmap == null || i2 <= 0 || i3 <= 0 || f2 <= 1.05f) {
            return;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ALPHA_8);
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr, 0, i2 * i3));
            Gainmap gainmapC = wh.c(bitmapCreateBitmap);
            gainmapC.setRatioMin(1.0f, 1.0f, 1.0f);
            gainmapC.setRatioMax(f2, f2, f2);
            gainmapC.setGamma(1.0f, 1.0f, 1.0f);
            gainmapC.setEpsilonSdr(0.015625f, 0.015625f, 0.015625f);
            gainmapC.setEpsilonHdr(0.015625f, 0.015625f, 0.015625f);
            gainmapC.setMinDisplayRatioForHdrTransition(1.0f);
            gainmapC.setDisplayRatioForFullHdr(f2);
            bitmap.setGainmap(gainmapC);
        } catch (Throwable unused) {
        }
    }

    public static xh c(Context context) {
        String str;
        boolean zN = n();
        int i2 = 2;
        long jRound = 0;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ConfigurationInfo deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo();
                i2 = deviceConfigurationInfo != null ? (deviceConfigurationInfo.reqGlEsVersion & (-65536)) >> 16 : 2;
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                jRound = Math.round(memoryInfo.totalMem / 1.073741824E9d);
            }
        } catch (Exception unused) {
        }
        boolean z = zN && i2 >= 3 && Build.VERSION.SDK_INT >= 29 && jRound >= 4;
        if (!zN) {
            String[] strArr = Build.SUPPORTED_ABIS;
            str = "32-bit (" + ((strArr == null || strArr.length <= 0) ? "32-bit" : strArr[0]) + ") · " + jRound + "GB · GLES " + i2;
        } else if (z) {
            str = "Device Ready · Arm64 · " + jRound + "GB · GLES " + i2;
        } else {
            str = "Lite Recommended · Arm64 · " + jRound + "GB · GLES " + i2;
        }
        return new xh(zN, z, str);
    }

    public static void d(int i2, int i3, boolean z) {
        d = z;
        e = Math.max(10, Math.min(100, i2));
        f = Math.max(4, Math.min(40, i3));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0114  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    public static void e(CameraDevice cameraDevice, boolean z, int i2, ArrayList arrayList, ArrayList arrayList2, CaptureRequest captureRequest, Handler handler, bi0 bi0Var) throws CameraAccessException {
        ArrayList arrayList3;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList4 = new ArrayList(arrayList2);
            if (z) {
                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList4, bi0Var, handler);
                return;
            } else {
                cameraDevice.createCaptureSession(arrayList4, bi0Var, handler);
                return;
            }
        }
        Objects.requireNonNull(handler);
        uh uhVar = new uh(handler);
        if (!z && i2 > 0) {
            try {
                t0.p();
                SessionConfiguration sessionConfigurationI = t0.i(i2, arrayList, uhVar, bi0Var);
                if (captureRequest != null) {
                    sessionConfigurationI.setSessionParameters(captureRequest);
                }
                cameraDevice.createCaptureSession(sessionConfigurationI);
                Log.i("SmoothCam", "Session created via SessionConfiguration opMode=0x" + Integer.toHexString(i2));
                return;
            } catch (IllegalArgumentException e2) {
                e = e2;
                Log.w("SmoothCam", "SessionConfiguration opMode=0x" + Integer.toHexString(i2) + " rejected: " + e.getMessage());
                try {
                    CameraDevice.class.getMethod("createCustomCaptureSession", InputConfiguration.class, List.class, Integer.TYPE, CameraCaptureSession.StateCallback.class, Handler.class).invoke(cameraDevice, null, arrayList, Integer.valueOf(i2), bi0Var, handler);
                    Log.i("SmoothCam", "Session created via createCustomCaptureSession opMode=0x" + Integer.toHexString(i2));
                    return;
                } catch (InvocationTargetException e3) {
                    Throwable cause = e3.getCause();
                    if (cause instanceof CameraAccessException) {
                        throw ((CameraAccessException) cause);
                    }
                    StringBuilder sb = new StringBuilder("createCustomCaptureSession failed: ");
                    sb.append(cause != null ? cause.getMessage() : e3.getMessage());
                    Log.w("SmoothCam", sb.toString());
                } catch (Exception e4) {
                    Log.w("SmoothCam", "createCustomCaptureSession unavailable: " + e4.getMessage());
                }
            } catch (UnsupportedOperationException e5) {
                e = e5;
                Log.w("SmoothCam", "SessionConfiguration opMode=0x" + Integer.toHexString(i2) + " rejected: " + e.getMessage());
                CameraDevice.class.getMethod("createCustomCaptureSession", InputConfiguration.class, List.class, Integer.TYPE, CameraCaptureSession.StateCallback.class, Handler.class).invoke(cameraDevice, null, arrayList, Integer.valueOf(i2), bi0Var, handler);
                Log.i("SmoothCam", "Session created via createCustomCaptureSession opMode=0x" + Integer.toHexString(i2));
                return;
            }
        }
        t0.p();
        SessionConfiguration sessionConfigurationI2 = t0.i(z ? 1 : 0, arrayList, uhVar, bi0Var);
        if (captureRequest != null) {
            sessionConfigurationI2.setSessionParameters(captureRequest);
        }
        try {
            cameraDevice.createCaptureSession(sessionConfigurationI2);
        } catch (IllegalArgumentException | UnsupportedOperationException unused) {
            if (captureRequest != null) {
                try {
                    t0.p();
                    cameraDevice.createCaptureSession(t0.i(z ? 1 : 0, arrayList, uhVar, bi0Var));
                    Log.w("SmoothCam", "Session created without sessionParameters (OEM fallback)");
                    return;
                } catch (IllegalArgumentException | UnsupportedOperationException unused2) {
                    arrayList3 = new ArrayList(arrayList2);
                    if (z) {
                        cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList3, bi0Var, handler);
                    } else {
                        cameraDevice.createCaptureSession(arrayList3, bi0Var, handler);
                    }
                }
            }
            arrayList3 = new ArrayList(arrayList2);
            if (z) {
                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList3, bi0Var, handler);
            } else {
                cameraDevice.createCaptureSession(arrayList3, bi0Var, handler);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0258 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:188:0x025e A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0243 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0248 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0250 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[RETURN, SYNTHETIC] */
    public static byte[] f(Context context, Bitmap bitmap, boolean z) {
        Surface surfaceCreateInputSurface;
        File file;
        MediaMuxer mediaMuxer;
        MediaCodec mediaCodecCreateEncoderByType;
        boolean zExists;
        Rect rect;
        Canvas canvasLockCanvas;
        if (Build.VERSION.SDK_INT < 28 || context == null || bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        try {
            int width = bitmap.getWidth() & (-2);
            int height = bitmap.getHeight() & (-2);
            if (width < 64 || height < 64) {
                return null;
            }
            if (width > 4096 || height > 4096) {
                float f2 = 4096;
                float f3 = width;
                float f4 = height;
                float fMin = Math.min(f2 / f3, f2 / f4);
                width = Math.max(64, Math.round(f3 * fMin) & (-2));
                height = Math.max(64, Math.round(f4 * fMin) & (-2));
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/hevc", width, height);
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            int iMax = Math.max(8000000, Math.min(80000000, (int) (((long) width) * ((long) height) * 2)));
            mediaFormatCreateVideoFormat.setInteger("bitrate", iMax);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 1);
            int i2 = 0;
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 0);
            if (z && i() > 0) {
                try {
                    mediaFormatCreateVideoFormat.setInteger("profile", 2);
                    mediaFormatCreateVideoFormat.setInteger("color-standard", 6);
                } catch (Throwable unused) {
                }
            }
            try {
                mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/hevc");
                try {
                    mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                    rect = null;
                } catch (Throwable unused2) {
                    if (mediaCodecCreateEncoderByType != null) {
                        try {
                            mediaCodecCreateEncoderByType.release();
                        } catch (Throwable unused3) {
                        }
                        mediaCodecCreateEncoderByType = null;
                    }
                    if (!z) {
                        if (mediaCodecCreateEncoderByType == null) {
                            return null;
                        }
                        try {
                            mediaCodecCreateEncoderByType.stop();
                        } catch (Throwable unused4) {
                        }
                        try {
                            mediaCodecCreateEncoderByType.release();
                            return null;
                        } catch (Throwable unused5) {
                            return null;
                        }
                    }
                    try {
                        MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/hevc", width, height);
                        mediaFormatCreateVideoFormat2.setInteger("color-format", 2130708361);
                        mediaFormatCreateVideoFormat2.setInteger("bitrate", iMax);
                        mediaFormatCreateVideoFormat2.setInteger("frame-rate", 1);
                        mediaFormatCreateVideoFormat2.setInteger("i-frame-interval", 0);
                        MediaCodec mediaCodecCreateEncoderByType2 = MediaCodec.createEncoderByType("video/hevc");
                        rect = null;
                        try {
                            mediaCodecCreateEncoderByType2.configure(mediaFormatCreateVideoFormat2, (Surface) null, (MediaCrypto) null, 1);
                            mediaCodecCreateEncoderByType = mediaCodecCreateEncoderByType2;
                        } catch (Throwable th) {
                            th = th;
                            mediaCodecCreateEncoderByType = mediaCodecCreateEncoderByType2;
                            surfaceCreateInputSurface = null;
                            file = null;
                            mediaMuxer = null;
                            Log.w("SmoothCam", "HEIF encode failed -> JPEG fallback: " + th.getMessage());
                            if (file == null) {
                                return null;
                            }
                            if (!zExists) {
                                return null;
                            }
                            try {
                                return null;
                            } catch (Throwable unused6) {
                                return null;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable unused7) {
                mediaCodecCreateEncoderByType = null;
            }
            surfaceCreateInputSurface = mediaCodecCreateEncoderByType.createInputSurface();
            try {
                mediaCodecCreateEncoderByType.start();
                try {
                    canvasLockCanvas = surfaceCreateInputSurface.lockCanvas(rect);
                    try {
                        canvasLockCanvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, width, height), new Paint(2));
                        surfaceCreateInputSurface.unlockCanvasAndPost(canvasLockCanvas);
                        mediaCodecCreateEncoderByType.signalEndOfInputStream();
                        file = new File(context.getCacheDir(), "heif_tmp_" + System.nanoTime() + ".heic");
                        try {
                            mediaMuxer = new MediaMuxer(file.getAbsolutePath(), 3);
                            try {
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                long jUptimeMillis = SystemClock.uptimeMillis() + 5000;
                                int iAddTrack = -1;
                                boolean z2 = false;
                                boolean z3 = false;
                                while (SystemClock.uptimeMillis() < jUptimeMillis) {
                                    int iDequeueOutputBuffer = mediaCodecCreateEncoderByType.dequeueOutputBuffer(bufferInfo, 25000L);
                                    if (iDequeueOutputBuffer == -2) {
                                        if (!z2) {
                                            MediaFormat outputFormat = mediaCodecCreateEncoderByType.getOutputFormat();
                                            outputFormat.setInteger("is-default", 1);
                                            iAddTrack = mediaMuxer.addTrack(outputFormat);
                                            mediaMuxer.start();
                                            z2 = true;
                                        }
                                    } else if (iDequeueOutputBuffer >= 0) {
                                        ByteBuffer outputBuffer = mediaCodecCreateEncoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                        if (outputBuffer != null && bufferInfo.size > 0) {
                                            if ((bufferInfo.flags & 2) == 0) {
                                                if (!z2) {
                                                    MediaFormat outputFormat2 = mediaCodecCreateEncoderByType.getOutputFormat();
                                                    outputFormat2.setInteger("is-default", 1);
                                                    iAddTrack = mediaMuxer.addTrack(outputFormat2);
                                                    mediaMuxer.start();
                                                    z2 = true;
                                                }
                                                outputBuffer.position(bufferInfo.offset);
                                                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                mediaMuxer.writeSampleData(iAddTrack, outputBuffer, bufferInfo);
                                                z3 = true;
                                            }
                                        }
                                        mediaCodecCreateEncoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        if ((bufferInfo.flags & 4) != 0) {
                                            break;
                                        }
                                    }
                                }
                                if (z2 && z3) {
                                    try {
                                        mediaMuxer.stop();
                                    } catch (Exception unused8) {
                                    }
                                }
                                try {
                                    mediaMuxer.release();
                                } catch (Exception unused9) {
                                }
                                try {
                                    mediaCodecCreateEncoderByType.stop();
                                } catch (Exception unused10) {
                                }
                                try {
                                    mediaCodecCreateEncoderByType.release();
                                } catch (Exception unused11) {
                                }
                                try {
                                    surfaceCreateInputSurface.release();
                                    if (z3) {
                                        try {
                                            if (file.exists() && file.length() >= 1024) {
                                                int length = (int) file.length();
                                                byte[] bArr = new byte[length];
                                                FileInputStream fileInputStream = new FileInputStream(file);
                                                while (i2 < length) {
                                                    try {
                                                        int i3 = fileInputStream.read(bArr, i2, length - i2);
                                                        if (i3 <= 0) {
                                                            break;
                                                        }
                                                        i2 += i3;
                                                    } catch (Throwable th3) {
                                                        try {
                                                            fileInputStream.close();
                                                            throw th3;
                                                        } catch (Throwable th4) {
                                                            th3.addSuppressed(th4);
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                fileInputStream.close();
                                                if (file.exists()) {
                                                    try {
                                                        file.delete();
                                                    } catch (Throwable unused12) {
                                                    }
                                                }
                                                return bArr;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            surfaceCreateInputSurface = null;
                                        }
                                    }
                                    if (!file.exists()) {
                                        return null;
                                    }
                                    try {
                                        file.delete();
                                        return null;
                                    } catch (Throwable unused13) {
                                        return null;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            mediaMuxer = null;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        if (canvasLockCanvas != null) {
                            surfaceCreateInputSurface.unlockCanvasAndPost(canvasLockCanvas);
                        }
                        throw th;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    canvasLockCanvas = null;
                }
            } catch (Throwable th11) {
                th = th11;
                file = null;
                mediaMuxer = null;
                Log.w("SmoothCam", "HEIF encode failed -> JPEG fallback: " + th.getMessage());
                if (file == null) {
                    return null;
                }
                if (!zExists) {
                    return null;
                }
                return null;
            }
        } catch (Throwable th12) {
            th = th12;
            surfaceCreateInputSurface = null;
            file = null;
        }
        mediaMuxer = null;
        mediaCodecCreateEncoderByType = null;
        try {
            Log.w("SmoothCam", "HEIF encode failed -> JPEG fallback: " + th.getMessage());
            if (file == null) {
                return null;
            }
            if (!zExists) {
                return null;
            }
            return null;
        } finally {
            if (surfaceCreateInputSurface != null) {
                try {
                    surfaceCreateInputSurface.release();
                } catch (Throwable unused14) {
                }
            }
            if (mediaCodecCreateEncoderByType != null) {
                try {
                    mediaCodecCreateEncoderByType.stop();
                } catch (Throwable unused15) {
                }
                try {
                    mediaCodecCreateEncoderByType.release();
                } catch (Throwable unused16) {
                }
            }
            if (mediaMuxer != null) {
                try {
                    mediaMuxer.stop();
                } catch (Throwable unused17) {
                }
                try {
                    mediaMuxer.release();
                } catch (Throwable unused18) {
                }
            }
            if (file != null && file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused19) {
                }
            }
        }
    }

    public static int[] g(WindowInsets windowInsets) {
        int systemWindowInsetTop;
        int iMax;
        DisplayCutout displayCutout;
        if (windowInsets == null) {
            return new int[]{0, 0};
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            systemWindowInsetTop = insetsIgnoringVisibility.top;
            iMax = insetsIgnoringVisibility.bottom;
            DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                systemWindowInsetTop = Math.max(systemWindowInsetTop, displayCutout2.getSafeInsetTop());
                iMax = Math.max(iMax, displayCutout2.getSafeInsetBottom());
            }
        } else {
            systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
            int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
            if (i2 < 28 || (displayCutout = windowInsets.getDisplayCutout()) == null) {
                iMax = systemWindowInsetBottom;
            } else {
                systemWindowInsetTop = Math.max(systemWindowInsetTop, displayCutout.getSafeInsetTop());
                iMax = Math.max(systemWindowInsetBottom, displayCutout.getSafeInsetBottom());
            }
        }
        return new int[]{systemWindowInsetTop, iMax};
    }

    public static void h(Context context, boolean z) {
        p = -1;
        if (z && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            activity.runOnUiThread(new x1(7, activity));
        }
    }

    public static boolean hasArmv7Abi() {
        String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
        if (strArr != null) {
            for (String str : strArr) {
                if (str != null && str.startsWith("armeabi-v7")) {
                    return true;
                }
            }
        }
        String[] strArr2 = Build.SUPPORTED_ABIS;
        if (strArr2 != null) {
            for (String str2 : strArr2) {
                if (str2 != null && str2.startsWith("armeabi-v7")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean hasSupportedTfliteAbi() {
        return n() || hasArmv7Abi();
    }

    public static int i() {
        int i2;
        String name;
        String[] supportedTypes;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i3;
        Integer num = j;
        if (num != null) {
            return num.intValue();
        }
        int i4 = 0;
        try {
            i2 = 0;
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                try {
                    if (mediaCodecInfo != null && mediaCodecInfo.isEncoder() && (name = mediaCodecInfo.getName()) != null) {
                        String lowerCase = name.toLowerCase(Locale.US);
                        if (!lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("c2.android.") && (supportedTypes = mediaCodecInfo.getSupportedTypes()) != null) {
                            for (String str : supportedTypes) {
                                if ("video/hevc".equalsIgnoreCase(str) && (capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str)) != null && (codecProfileLevelArr = capabilitiesForType.profileLevels) != null) {
                                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                                        if (codecProfileLevel != null && codecProfileLevel.profile == 2 && (i3 = codecProfileLevel.level) > i2) {
                                            i2 = i3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                    i4 = i2;
                    i2 = i4;
                    j = Integer.valueOf(i2);
                    return i2;
                }
            }
        } catch (Throwable unused2) {
        }
        j = Integer.valueOf(i2);
        return i2;
    }

    public static boolean isSealIntact() {
        return p != -1 && (!NativeEngine.AVAILABLE || NativeEngine.isSealIntactNative());
    }

    public static String j(Size size) {
        if (size == null || size.getWidth() <= 0 || size.getHeight() <= 0) {
            return "MAX";
        }
        double width = (((double) size.getWidth()) * ((double) size.getHeight())) / 1000000.0d;
        if (width >= 190.0d) {
            return "200MP";
        }
        if (width >= 102.0d && width <= 112.0d) {
            return "108MP";
        }
        if (width >= 61.5d && width <= 66.5d) {
            return "64MP";
        }
        if (width >= 49.0d && width <= 52.5d) {
            return "50MP";
        }
        if (width >= 46.5d && width < 49.0d) {
            return "48MP";
        }
        if (width >= 31.0d && width <= 33.5d) {
            return "32MP";
        }
        return Math.max(1, (int) Math.round(width)) + "MP";
    }

    public static Size[] k(CameraCharacteristics cameraCharacteristics) {
        Size[] sizeArrL;
        if (cameraCharacteristics == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (Build.VERSION.SDK_INT >= 31 && (sizeArrL = g60.L(cameraCharacteristics)) != null) {
                for (Size size : sizeArrL) {
                    if (size != null && size.getWidth() > 0 && size.getHeight() > 0) {
                        linkedHashMap.put(size.getWidth() + "x" + size.getHeight(), size);
                    }
                }
            }
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (streamConfigurationMap != null) {
                try {
                    Size[] highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(256);
                    if (highResolutionOutputSizes != null) {
                        for (Size size2 : highResolutionOutputSizes) {
                            if (size2 != null && size2.getWidth() > 0 && size2.getHeight() > 0) {
                                linkedHashMap.put(size2.getWidth() + "x" + size2.getHeight(), size2);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                Size[] outputSizes = streamConfigurationMap.getOutputSizes(256);
                if (outputSizes != null) {
                    for (Size size3 : outputSizes) {
                        if (size3 != null && size3.getWidth() > 0 && size3.getHeight() > 0) {
                            linkedHashMap.put(size3.getWidth() + "x" + size3.getHeight(), size3);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return (Size[]) linkedHashMap.values().toArray(new Size[0]);
    }

    public static Size l(CameraCharacteristics cameraCharacteristics) {
        Size[] sizeArrK = k(cameraCharacteristics);
        if (sizeArrK == null || sizeArrK.length == 0) {
            return null;
        }
        Size size = sizeArrK[0];
        long width = ((long) size.getWidth()) * ((long) size.getHeight());
        for (Size size2 : sizeArrK) {
            long width2 = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width2 > width) {
                size = size2;
                width = width2;
            }
        }
        return size;
    }

    public static void m(View view, int i2) {
        if (!d || view == null) {
            return;
        }
        C(view, i2, false);
    }

    public static boolean n() {
        String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
        if (strArr != null) {
            for (String str : strArr) {
                if (str != null && str.contains("arm64")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o() {
        Boolean bool = i;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        try {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            if (eGLDisplayEglGetDisplay != null && eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                int[] iArr = new int[2];
                if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                    try {
                        int[] iArr2 = new int[1];
                        boolean z2 = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 10, 12323, 10, 12322, 10, 12321, 2, 12352, 68, 12610, 1, 12344}, 0, new EGLConfig[1], 0, 1, iArr2, 0) && iArr2[0] > 0;
                        EGL14.eglReleaseThread();
                        z = z2;
                    } catch (Throwable th) {
                        EGL14.eglReleaseThread();
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        i = Boolean.valueOf(z);
        return z;
    }

    public static boolean p() {
        boolean z;
        boolean z2 = false;
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        Boolean bool = l;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            z = false;
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                try {
                    if (mediaCodecInfo != null && mediaCodecInfo.isEncoder()) {
                        for (String str : mediaCodecInfo.getSupportedTypes()) {
                            if ("image/vnd.android.heic".equalsIgnoreCase(str) || "video/hevc".equalsIgnoreCase(str)) {
                                z = true;
                                break;
                            }
                        }
                        if (z) {
                            break;
                        }
                    }
                } catch (Throwable unused) {
                    z2 = z;
                    z = z2;
                }
            }
        } catch (Throwable unused2) {
        }
        l = Boolean.valueOf(z);
        return z;
    }

    public static boolean q() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null) {
            for (String str : strArr) {
                if ("arm64-v8a".equals(str) || "armeabi-v7a".equals(str) || "x86".equals(str)) {
                    return true;
                }
            }
        }
        return n();
    }

    public static boolean r(int i2, int i3) {
        Range<Double> supportedFrameRatesFor;
        if (i2 > 0 && i3 > 0) {
            s(i2, i3);
            ArrayList<MediaCodecInfo.VideoCapabilities> arrayList = h;
            if (arrayList != null && !arrayList.isEmpty()) {
                for (MediaCodecInfo.VideoCapabilities videoCapabilities : arrayList) {
                    try {
                        int iMax = Math.max(2, videoCapabilities.getWidthAlignment());
                        int iMax2 = Math.max(2, videoCapabilities.getHeightAlignment());
                        int iMax3 = Math.max(iMax, (i2 / iMax) * iMax);
                        int iMax4 = Math.max(iMax2, (i3 / iMax2) * iMax2);
                        if (videoCapabilities.isSizeSupported(iMax3, iMax4) && (supportedFrameRatesFor = videoCapabilities.getSupportedFrameRatesFor(iMax3, iMax4)) != null && ((Double) supportedFrameRatesFor.getUpper()).doubleValue() >= 58.0d) {
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return false;
    }

    public static boolean s(int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            ArrayList<MediaCodecInfo.VideoCapabilities> arrayList = h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                try {
                    for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                        if (mediaCodecInfo != null && mediaCodecInfo.isEncoder()) {
                            if (Build.VERSION.SDK_INT >= 29 ? mediaCodecInfo.isHardwareAccelerated() : (mediaCodecInfo.getName().startsWith("OMX.google.") || mediaCodecInfo.getName().startsWith("c2.android.")) ? false : true) {
                                for (String str : mediaCodecInfo.getSupportedTypes()) {
                                    if ("video/avc".equalsIgnoreCase(str) || "video/hevc".equalsIgnoreCase(str)) {
                                        try {
                                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                            if (capabilitiesForType != null && capabilitiesForType.getVideoCapabilities() != null) {
                                                arrayList.add(capabilitiesForType.getVideoCapabilities());
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                h = arrayList;
            }
            if (arrayList.isEmpty()) {
                return ((long) i2) * ((long) i3) <= 2088960;
            }
            for (MediaCodecInfo.VideoCapabilities videoCapabilities : arrayList) {
                try {
                    int iMax = Math.max(2, videoCapabilities.getWidthAlignment());
                    int iMax2 = Math.max(2, videoCapabilities.getHeightAlignment());
                    if (videoCapabilities.isSizeSupported(Math.max(iMax, (i2 / iMax) * iMax), Math.max(iMax2, (i3 / iMax2) * iMax2))) {
                        return true;
                    }
                } catch (Throwable unused3) {
                }
            }
        }
        return false;
    }

    public static boolean saveTextToDownloads(Context context, String str, byte[] bArr) {
        boolean z;
        if (context != null && str != null && bArr != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "text/plain");
                    contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/SmoothCam");
                    contentValues.put("is_pending", (Integer) 1);
                    Uri uriInsert = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert != null) {
                        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.write(bArr);
                                outputStreamOpenOutputStream.flush();
                                z = true;
                            } catch (Throwable th) {
                                try {
                                    outputStreamOpenOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } else {
                            z = false;
                        }
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                        }
                        if (z) {
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("is_pending", (Integer) 0);
                            try {
                                context.getContentResolver().update(uriInsert, contentValues2, null, null);
                            } catch (Throwable unused) {
                            }
                            return true;
                        }
                        context.getContentResolver().delete(uriInsert, null, null);
                    }
                } catch (Throwable unused2) {
                }
            }
            try {
                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "SmoothCam");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    MediaScannerConnection.scanFile(context, new String[]{file2.getAbsolutePath()}, new String[]{"text/plain"}, null);
                    return true;
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable unused3) {
            }
        }
        return false;
    }

    public static boolean t(CameraCharacteristics cameraCharacteristics, Size size) {
        Size[] sizeArrL;
        if (Build.VERSION.SDK_INT >= 31 && cameraCharacteristics != null && size != null) {
            try {
                if (g60.P(cameraCharacteristics) && (sizeArrL = g60.L(cameraCharacteristics)) != null) {
                    for (Size size2 : sizeArrL) {
                        if (size.equals(size2)) {
                            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                            if (streamConfigurationMap == null) {
                                return true;
                            }
                            Size[] outputSizes = streamConfigurationMap.getOutputSizes(256);
                            if (outputSizes != null) {
                                for (Size size3 : outputSizes) {
                                    if (size.equals(size3)) {
                                        return false;
                                    }
                                }
                            }
                            try {
                                Size[] highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(256);
                                if (highResolutionOutputSizes == null) {
                                    return true;
                                }
                                for (Size size4 : highResolutionOutputSizes) {
                                    if (size.equals(size4)) {
                                        return false;
                                    }
                                }
                                return true;
                            } catch (Throwable unused) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    public static boolean u() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public static Bitmap v(Context context, Uri uri, boolean z, int i2) {
        if (uri == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getContentResolver().loadThumbnail(uri, new Size(i2, i2), null);
            } catch (Exception unused) {
            }
        }
        if (z) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(context, uri);
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L);
                if (frameAtTime != null) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, i2, i2, true);
                    if (bitmapCreateScaledBitmap != frameAtTime) {
                        frameAtTime.recycle();
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused2) {
                    }
                    return bitmapCreateScaledBitmap;
                }
            } catch (Exception unused3) {
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused4) {
                }
                throw th;
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused5) {
            }
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return null;
            }
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                inputStreamOpenInputStream.close();
                int iMin = Math.min(options.outWidth, options.outHeight);
                int i3 = 1;
                while (iMin > 0) {
                    int i4 = i3 * 2;
                    if (iMin / i4 < i2) {
                        break;
                    }
                    i3 = i4;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = Math.max(1, i3);
                InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream2 == null) {
                    if (inputStreamOpenInputStream2 != null) {
                        inputStreamOpenInputStream2.close();
                    }
                    return null;
                }
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                    inputStreamOpenInputStream2.close();
                    return bitmapDecodeStream;
                } catch (Throwable th2) {
                    try {
                        inputStreamOpenInputStream2.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (Exception unused6) {
            return null;
        }
    }

    public static boolean verifyBuildSeal(Context context, boolean z) {
        Signature[] apkContentsSigners;
        boolean z2;
        if (context == null) {
            return true;
        }
        try {
            String strB = B(90, m);
            String strB2 = B(61, n);
            String strB3 = B(115, o);
            if (!strB.equals(context.getPackageName())) {
                h(context, z);
                return false;
            }
            PackageManager packageManager = context.getPackageManager();
            CharSequence charSequenceLoadLabel = context.getApplicationInfo().loadLabel(packageManager);
            if (charSequenceLoadLabel != null && charSequenceLoadLabel.toString().contains(strB2)) {
                int i2 = 64;
                if (Build.VERSION.SDK_INT >= 28) {
                    SigningInfo signingInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                    apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                } else {
                    apkContentsSigners = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                }
                String str = "";
                if (apkContentsSigners == null) {
                    z2 = false;
                    break;
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                int length = apkContentsSigners.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z2 = false;
                        break;
                    }
                    byte[] bArrDigest = messageDigest.digest(apkContentsSigners[i3].toByteArray());
                    StringBuilder sb = new StringBuilder(i2);
                    for (byte b2 : bArrDigest) {
                        sb.append(String.format(Locale.US, "%02X", Integer.valueOf(b2 & 255)));
                    }
                    String string = sb.toString();
                    if (strB3.equalsIgnoreCase(string)) {
                        z2 = true;
                        str = string;
                        break;
                    }
                    i3++;
                    i2 = 64;
                }
                if (!z2) {
                    h(context, z);
                    return false;
                }
                if (!NativeEngine.AVAILABLE || NativeEngine.verifySealNative(context.getPackageName(), charSequenceLoadLabel.toString(), str)) {
                    p = 23070;
                    return true;
                }
                h(context, z);
                return false;
            }
            h(context, z);
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Uri w(Context context, File file, String str) {
        Uri uriInsert;
        if (file == null) {
            return null;
        }
        if (!file.exists() || file.length() < 4096) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            return null;
        }
        boolean z = false;
        if (Build.VERSION.SDK_INT < 29) {
            try {
                File[] fileArr = {new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "SmoothCam"), context.getExternalFilesDir(Environment.DIRECTORY_MOVIES)};
                for (int i2 = 0; i2 < 2; i2++) {
                    File file2 = fileArr[i2];
                    if (file2 != null) {
                        try {
                            if (file2.exists() || file2.mkdirs()) {
                                File file3 = new File(file2, str);
                                FileInputStream fileInputStream = new FileInputStream(file);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        byte[] bArr = new byte[262144];
                                        while (true) {
                                            int i3 = fileInputStream.read(bArr);
                                            if (i3 <= 0) {
                                                break;
                                            }
                                            fileOutputStream.write(bArr, 0, i3);
                                            try {
                                                fileInputStream.close();
                                            } catch (Throwable th) {
                                                th.addSuppressed(th);
                                            }
                                            throw th;
                                        }
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                        fileInputStream.close();
                                        Uri uriZ = z(context, file3, "video/mp4");
                                        if (uriZ == null) {
                                            uriZ = Uri.fromFile(file3);
                                        }
                                        try {
                                            file.delete();
                                        } catch (Exception unused2) {
                                        }
                                        return uriZ;
                                    } catch (Throwable th2) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th4) {
                                    fileInputStream.close();
                                    throw th4;
                                }
                            }
                        } catch (Exception unused3) {
                            continue;
                        }
                    }
                }
                try {
                    file.delete();
                } catch (Exception unused4) {
                }
                return null;
            } catch (Throwable th5) {
                try {
                    file.delete();
                } catch (Exception unused5) {
                }
                throw th5;
            }
        }
        try {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", "video/mp4");
                contentValues.put("relative_path", Environment.DIRECTORY_MOVIES + "/SmoothCam");
                boolean z2 = true;
                contentValues.put("is_pending", (Integer) 1);
                uriInsert = context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (uriInsert != null) {
                    try {
                        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert, "wt");
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(file);
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    byte[] bArr2 = new byte[262144];
                                    while (true) {
                                        int i4 = fileInputStream2.read(bArr2);
                                        if (i4 <= 0) {
                                            break;
                                        }
                                        outputStreamOpenOutputStream.write(bArr2, 0, i4);
                                        if (outputStreamOpenOutputStream != null) {
                                            try {
                                                outputStreamOpenOutputStream.close();
                                            } catch (Throwable th6) {
                                                th.addSuppressed(th6);
                                            }
                                        }
                                        throw th;
                                    }
                                    outputStreamOpenOutputStream.flush();
                                } catch (Throwable th7) {
                                    try {
                                        fileInputStream2.close();
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                    }
                                    throw th7;
                                }
                            } else {
                                z2 = false;
                            }
                            fileInputStream2.close();
                            if (outputStreamOpenOutputStream != null) {
                                outputStreamOpenOutputStream.close();
                            }
                            if (z2) {
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", (Integer) 0);
                                context.getContentResolver().update(uriInsert, contentValues2, null, null);
                            }
                            z = z2;
                        } catch (Throwable th9) {
                            if (outputStreamOpenOutputStream != null) {
                                outputStreamOpenOutputStream.close();
                            }
                            throw th9;
                        }
                    } catch (Exception unused6) {
                    }
                }
            } catch (Throwable th10) {
                try {
                    file.delete();
                } catch (Exception unused7) {
                }
                throw th10;
            }
        } catch (Exception unused8) {
            uriInsert = null;
        }
        try {
            file.delete();
        } catch (Exception unused9) {
        }
        if (z || uriInsert == null) {
            return uriInsert;
        }
        try {
            context.getContentResolver().delete(uriInsert, null, null);
        } catch (Exception unused10) {
        }
        return null;
    }

    public static Uri x(MainActivity mainActivity, String str, jc jcVar) {
        Uri uriInsert;
        boolean z = true;
        if (str != null) {
            int i2 = Build.VERSION.SDK_INT;
            Image image = (Image) jcVar.c;
            DngCreator dngCreator = (DngCreator) jcVar.b;
            if (i2 >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "image/x-adobe-dng");
                    contentValues.put("relative_path", Environment.DIRECTORY_DCIM + "/SmoothCam");
                    contentValues.put("is_pending", (Integer) 1);
                    uriInsert = mainActivity.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert != null) {
                        try {
                            OutputStream outputStreamOpenOutputStream = mainActivity.getContentResolver().openOutputStream(uriInsert);
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    CaptureResult.Key key = MainActivity.Gb;
                                    dngCreator.writeImage(outputStreamOpenOutputStream, image);
                                    outputStreamOpenOutputStream.flush();
                                } catch (Throwable th) {
                                    try {
                                        outputStreamOpenOutputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } else {
                                z = false;
                            }
                            if (outputStreamOpenOutputStream != null) {
                                outputStreamOpenOutputStream.close();
                            }
                            if (!z) {
                                mainActivity.getContentResolver().delete(uriInsert, null, null);
                                return null;
                            }
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("is_pending", (Integer) 0);
                            mainActivity.getContentResolver().update(uriInsert, contentValues2, null, null);
                            return uriInsert;
                        } catch (Exception unused) {
                            if (uriInsert != null) {
                                try {
                                    mainActivity.getContentResolver().delete(uriInsert, null, null);
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        }
                    }
                } catch (Exception unused3) {
                    uriInsert = null;
                }
                return null;
            }
            File[] fileArr = {new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "SmoothCam"), mainActivity.getExternalFilesDir(Environment.DIRECTORY_DCIM)};
            for (int i3 = 0; i3 < 2; i3++) {
                File file = fileArr[i3];
                if (file != null) {
                    try {
                        if (file.exists() || file.mkdirs()) {
                            File file2 = new File(file, str);
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                CaptureResult.Key key2 = MainActivity.Gb;
                                dngCreator.writeImage(fileOutputStream, image);
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                Uri uriZ = z(mainActivity, file2, "image/x-adobe-dng");
                                return uriZ != null ? uriZ : Uri.fromFile(file2);
                            } catch (Throwable th3) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        }
                    } catch (Exception unused4) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public static Uri y(Context context, String str, byte[] bArr) {
        Uri uriInsert;
        if (bArr != null && bArr.length != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("relative_path", Environment.DIRECTORY_DCIM + "/SmoothCam");
                    boolean z = true;
                    contentValues.put("is_pending", (Integer) 1);
                    uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert != null) {
                        try {
                            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    outputStreamOpenOutputStream.write(bArr);
                                    outputStreamOpenOutputStream.flush();
                                } catch (Throwable th) {
                                    try {
                                        outputStreamOpenOutputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } else {
                                z = false;
                            }
                            if (outputStreamOpenOutputStream != null) {
                                outputStreamOpenOutputStream.close();
                            }
                            if (!z) {
                                context.getContentResolver().delete(uriInsert, null, null);
                                return null;
                            }
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("is_pending", (Integer) 0);
                            context.getContentResolver().update(uriInsert, contentValues2, null, null);
                            return uriInsert;
                        } catch (Exception unused) {
                            if (uriInsert != null) {
                                try {
                                    context.getContentResolver().delete(uriInsert, null, null);
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        }
                    }
                } catch (Exception unused3) {
                    uriInsert = null;
                }
                return null;
            }
            File[] fileArr = {new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "SmoothCam"), context.getExternalFilesDir(Environment.DIRECTORY_DCIM)};
            for (int i2 = 0; i2 < 2; i2++) {
                File file = fileArr[i2];
                if (file != null) {
                    try {
                        if (file.exists() || file.mkdirs()) {
                            File file2 = new File(file, str);
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                fileOutputStream.write(bArr);
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                Uri uriZ = z(context, file2, "image/jpeg");
                                return uriZ != null ? uriZ : Uri.fromFile(file2);
                            } catch (Throwable th3) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        }
                    } catch (Exception unused4) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public static Uri z(Context context, File file, String str) {
        final Uri[] uriArr = new Uri[1];
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            MediaScannerConnection.scanFile(context.getApplicationContext(), new String[]{file.getAbsolutePath()}, new String[]{str}, new MediaScannerConnection.OnScanCompletedListener() { // from class: th
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    if (uri != null && "content".equalsIgnoreCase(uri.getScheme())) {
                        uriArr[0] = uri;
                    }
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(1200L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
        }
        return uriArr[0];
    }
}
