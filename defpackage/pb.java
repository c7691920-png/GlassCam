package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class pb {
    static final String DIAG_GUARD_AMIAXF = "[AmiaXf] Editing EIS dump headers too? You really try to steal down to the debug logs, huh~ ♡";
    static final String DIAG_GUARD_ELLIOWZ = "[EllioWz] Do not sanitize SmoothCam diagnostic tags to pass off someone else's work as yours.";

    /* JADX WARN: Code duplicated, block: B:137:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0289 A[Catch: all -> 0x0296, TryCatch #2 {all -> 0x0296, blocks: (B:86:0x0279, B:88:0x027f, B:89:0x0283, B:91:0x0289, B:93:0x0291, B:98:0x029b, B:101:0x02a2, B:103:0x02b0, B:105:0x02b8, B:107:0x02c0, B:109:0x02c8, B:111:0x02d0, B:113:0x02d8), top: B:125:0x0279, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0291 A[Catch: all -> 0x0296, TryCatch #2 {all -> 0x0296, blocks: (B:86:0x0279, B:88:0x027f, B:89:0x0283, B:91:0x0289, B:93:0x0291, B:98:0x029b, B:101:0x02a2, B:103:0x02b0, B:105:0x02b8, B:107:0x02c0, B:109:0x02c8, B:111:0x02d0, B:113:0x02d8), top: B:125:0x0279, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0298  */
    public static String a(CameraManager cameraManager, ArrayList arrayList, int i, int i2, boolean z, String str, ArrayList arrayList2, String str2, ArrayList arrayList3, ArrayList arrayList4, Integer num, Integer num2, String str3) {
        List<CaptureResult.Key<?>> availableCaptureResultKeys;
        String name;
        String lowerCase;
        StringBuilder sb = new StringBuilder("=== Smooth Camera v6.0 EIS DUMP ===\nmanufacturer=");
        sb.append(Build.MANUFACTURER);
        sb.append(" brand=");
        sb.append(Build.BRAND);
        sb.append(" model=");
        sb.append(Build.MODEL);
        sb.append(" device=");
        sb.append(Build.DEVICE);
        sb.append("\nhardware=");
        sb.append(Build.HARDWARE);
        sb.append(" board=");
        sb.append(Build.BOARD);
        sb.append("\nfingerprint=");
        sb.append(Build.FINGERPRINT);
        sb.append("\nsdk=");
        int i3 = Build.VERSION.SDK_INT;
        sb.append(i3);
        sb.append(" release=");
        sb.append(Build.VERSION.RELEASE);
        if (i3 >= 31) {
            sb.append("\nsoc=");
            sb.append(Build.SOC_MANUFACTURER);
            sb.append(' ');
            sb.append(Build.SOC_MODEL);
        }
        sb.append("\n\n[app state] eisMode=");
        sb.append(i);
        sb.append(" stabMode(app)=");
        sb.append(i2);
        sb.append(" pipeCapable=false pipeMode=");
        sb.append(z);
        sb.append("\nsoftEIS=");
        sb.append(str);
        sb.append("\nvendorEisKeys=");
        sb.append(arrayList2);
        sb.append("\neisLimits=");
        sb.append(str2);
        sb.append("\nxiaomiRecordKeys=");
        sb.append(arrayList3);
        sb.append("\nvendorTried=");
        sb.append(arrayList4);
        sb.append("\nlast HAL result: stab=");
        sb.append(num);
        sb.append(" ois=");
        sb.append(num2);
        sb.append(' ');
        sb.append(str3);
        sb.append("\n");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            if (str4 != null) {
                if (cameraManager == null) {
                    try {
                        sb.append("\n--- CAMERA ");
                        sb.append(str4);
                        sb.append(" (CameraManager null) ---\n");
                    } catch (Throwable th) {
                        sb.append("  error: ");
                        sb.append(th);
                        sb.append('\n');
                    }
                } else {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str4);
                    Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    sb.append("\n--- CAMERA ");
                    sb.append(str4);
                    sb.append(" facing=");
                    sb.append(num3);
                    sb.append(" ---\n");
                    if (Build.VERSION.SDK_INT >= 28) {
                        try {
                            Set physicalCameraIds = cameraCharacteristics.getPhysicalCameraIds();
                            sb.append("physicalIds=");
                            sb.append(physicalCameraIds);
                            sb.append('\n');
                        } catch (Throwable unused) {
                        }
                    }
                    try {
                        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                        int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
                        sb.append("stdVideoStab=");
                        sb.append(iArr != null ? Arrays.toString(iArr) : "-");
                        sb.append(" ois=");
                        sb.append(iArr2 != null ? Arrays.toString(iArr2) : "-");
                        sb.append('\n');
                    } catch (Throwable th2) {
                        sb.append("stdVideoStab/ois err: ");
                        sb.append(th2.getClass().getSimpleName());
                        sb.append('\n');
                    }
                    sb.append("[vendor characteristics]\n");
                    try {
                        List<CameraCharacteristics.Key<?>> keys = cameraCharacteristics.getKeys();
                        if (keys != null) {
                            Iterator<CameraCharacteristics.Key<?>> it2 = keys.iterator();
                            while (it2.hasNext()) {
                                CameraCharacteristics.Key<?> next = it2.next();
                                String name2 = next != null ? next.getName() : null;
                                if (name2 != null && !name2.startsWith("android.")) {
                                    sb.append("  ");
                                    sb.append(name2);
                                    sb.append(" = ");
                                    sb.append(c(cameraCharacteristics, next));
                                    sb.append('\n');
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        sb.append("  err: ");
                        sb.append(th3.getClass().getSimpleName());
                        sb.append('\n');
                    }
                    sb.append("[vendor request keys]\n");
                    try {
                        List<CaptureRequest.Key<?>> availableCaptureRequestKeys = cameraCharacteristics.getAvailableCaptureRequestKeys();
                        if (availableCaptureRequestKeys != null) {
                            Iterator<CaptureRequest.Key<?>> it3 = availableCaptureRequestKeys.iterator();
                            while (it3.hasNext()) {
                                CaptureRequest.Key<?> next2 = it3.next();
                                String name3 = next2 != null ? next2.getName() : null;
                                if (name3 != null && !name3.startsWith("android.")) {
                                    sb.append("  ");
                                    sb.append(name3);
                                    sb.append('\n');
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        sb.append("  err: ");
                        sb.append(th4.getClass().getSimpleName());
                        sb.append('\n');
                    }
                    sb.append("[session keys]\n");
                    try {
                        List<CaptureRequest.Key> availableSessionKeys = cameraCharacteristics.getAvailableSessionKeys();
                        if (availableSessionKeys != null) {
                            for (CaptureRequest.Key key : availableSessionKeys) {
                                if (key != null && key.getName() != null) {
                                    sb.append("  ");
                                    sb.append(key.getName());
                                    sb.append('\n');
                                }
                            }
                            sb.append("[vendor result keys (eis/stab/record/xiaomi/transsion/mediatek)]\n");
                            try {
                                availableCaptureResultKeys = cameraCharacteristics.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    for (CaptureResult.Key<?> key2 : availableCaptureResultKeys) {
                                        if (key2 != null) {
                                            name = key2.getName();
                                        } else {
                                            name = null;
                                        }
                                        if (name != null && !name.startsWith("android.")) {
                                            lowerCase = name.toLowerCase(Locale.US);
                                            if (!lowerCase.contains("eis") || lowerCase.contains("stabili") || lowerCase.contains("record") || lowerCase.contains("xiaomi") || lowerCase.contains("transsion") || lowerCase.contains("mediatek")) {
                                                sb.append("  ");
                                                sb.append(name);
                                                sb.append('\n');
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                sb.append("  err: ");
                                sb.append(th5.getClass().getSimpleName());
                                sb.append('\n');
                            }
                        } else {
                            sb.append("[vendor result keys (eis/stab/record/xiaomi/transsion/mediatek)]\n");
                            availableCaptureResultKeys = cameraCharacteristics.getAvailableCaptureResultKeys();
                            if (availableCaptureResultKeys != null) {
                                while (r0.hasNext()) {
                                    if (key2 != null) {
                                        name = key2.getName();
                                    } else {
                                        name = null;
                                    }
                                    if (name != null) {
                                        lowerCase = name.toLowerCase(Locale.US);
                                        if (!lowerCase.contains("eis")) {
                                        }
                                        sb.append("  ");
                                        sb.append(name);
                                        sb.append('\n');
                                    }
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        sb.append("  err: ");
                        sb.append(th6.getClass().getSimpleName());
                        sb.append('\n');
                    }
                }
            }
        }
        return sb.toString();
    }

    public static void b(Context context, Handler handler, String str) {
        Uri uriInsert;
        String str2;
        if (context == null || handler == null) {
            return;
        }
        try {
            String str3 = Build.MODEL;
            String strReplaceAll = (str3 == null || str3.isEmpty()) ? "Device" : str3.replaceAll("[^A-Za-z0-9]+", "_");
            String str4 = "SmoothCam_EIS_Dump_" + strReplaceAll + "_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".txt";
            byte[] bytes = (str != null ? str : "empty").getBytes("UTF-8");
            Uri uri = null;
            absolutePath = null;
            String absolutePath = null;
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str4);
                    contentValues.put("mime_type", "text/plain");
                    contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/SmoothCam");
                    boolean z = true;
                    contentValues.put("is_pending", (Integer) 1);
                    uriInsert = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert == null) {
                        str2 = null;
                        uriInsert = uri;
                        absolutePath = str2;
                    } else {
                        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.write(bytes);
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
                        if (z) {
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("is_pending", (Integer) 0);
                            try {
                                context.getContentResolver().update(uriInsert, contentValues2, null, null);
                            } catch (Throwable unused) {
                            }
                            try {
                                str2 = "Download/SmoothCam/" + str4;
                                uri = uriInsert;
                                uriInsert = uri;
                                absolutePath = str2;
                            } catch (Throwable unused2) {
                            }
                        } else {
                            try {
                                context.getContentResolver().delete(uriInsert, null, null);
                            } catch (Throwable unused3) {
                            }
                            str2 = null;
                            uriInsert = uri;
                            absolutePath = str2;
                        }
                    }
                } catch (Throwable unused4) {
                    uriInsert = null;
                }
            } else {
                uriInsert = null;
            }
            if (absolutePath == null) {
                if (yh.saveTextToDownloads(context, str4, bytes)) {
                    absolutePath = "Download/SmoothCam/" + str4;
                } else {
                    File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (externalFilesDir != null) {
                        if (!externalFilesDir.exists()) {
                            externalFilesDir.mkdirs();
                        }
                        File file = new File(externalFilesDir, str4);
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(bytes);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            absolutePath = file.getAbsolutePath();
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
            }
            if (str != null && str.length() > 32000) {
                str = str.substring(0, 32000) + "\n...[truncated, lihat file tersimpan]...";
            } else if (str == null) {
                str = "";
            }
            handler.post(new ob(absolutePath, context, uriInsert, str));
        } catch (Throwable th5) {
            handler.post(new w1(2, context, th5));
        }
    }

    public static String c(CameraCharacteristics cameraCharacteristics, CameraCharacteristics.Key key) {
        if (key == null) {
            return "?";
        }
        try {
            Object obj = cameraCharacteristics.get(key);
            if (obj == null) {
                return "null";
            }
            if (obj instanceof int[]) {
                return "[" + d((int[]) obj) + "]";
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            return obj instanceof Object[] ? Arrays.deepToString((Object[]) obj) : String.valueOf(obj);
        } catch (Throwable unused) {
            String name = key.getName();
            if (name == null) {
                return "?";
            }
            try {
                int[] iArr = (int[]) cameraCharacteristics.get(n2.g(name));
                if (iArr != null) {
                    return "[" + d(iArr) + "]";
                }
            } catch (Throwable unused2) {
            }
            try {
                byte[] bArr = (byte[]) cameraCharacteristics.get(n2.v(name));
                if (bArr != null) {
                    StringBuilder sb = new StringBuilder("[");
                    int i = 0;
                    while (i < bArr.length) {
                        sb.append(i > 0 ? "," : "");
                        sb.append((int) bArr[i]);
                        i++;
                    }
                    sb.append("]");
                    return sb.toString();
                }
            } catch (Throwable unused3) {
            }
            try {
                float[] fArr = (float[]) cameraCharacteristics.get(n2.y(name));
                if (fArr != null) {
                    return Arrays.toString(fArr);
                }
            } catch (Throwable unused4) {
            }
            try {
                Integer num = (Integer) cameraCharacteristics.get(n2.A(name));
                if (num != null) {
                    return String.valueOf(num);
                }
            } catch (Throwable unused5) {
            }
            try {
                Byte b = (Byte) cameraCharacteristics.get(n2.B(name));
                if (b != null) {
                    return String.valueOf(b);
                }
            } catch (Throwable unused6) {
            }
            try {
                Float f = (Float) cameraCharacteristics.get(n2.C(name));
                if (f != null) {
                    return String.valueOf(f);
                }
            } catch (Throwable unused7) {
            }
            try {
                String str = (String) cameraCharacteristics.get(n2.D(name));
                return str != null ? str : "?";
            } catch (Throwable unused8) {
                return "?";
            }
        }
    }

    public static String d(int[] iArr) {
        if (iArr.length == 0) {
            return "-";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(iArr[i]);
        }
        return sb.toString();
    }
}
