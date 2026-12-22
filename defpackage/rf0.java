package defpackage;

import android.graphics.Bitmap;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rf0 implements Runnable {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ rf0(MainActivity mainActivity, String str, String str2, int i, boolean z, String str3) {
        this.e = mainActivity;
        this.h = str;
        this.i = str2;
        this.g = i;
        this.f = z;
        this.j = str3;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0196  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0 A[Catch: Exception -> 0x01b3, TRY_LEAVE, TryCatch #7 {Exception -> 0x01b3, blocks: (B:77:0x01aa, B:79:0x01b0), top: B:134:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d2  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Uri uriW;
        String strB;
        Bitmap bitmapV;
        Uri uriW2;
        boolean zK3;
        switch (this.d) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = this.e;
                mainActivity.getClass();
                String str = (String) this.h;
                if (str == null) {
                    String str2 = (String) this.i;
                    Toast.makeText(mainActivity, (str2 == null || !str2.contains("RAR")) ? r7.c("lut_import_failed") : r7.c("lut_rar_unsupported"), 1).show();
                    return;
                }
                int i = this.g;
                if (i > 1 || this.f) {
                    Integer numValueOf = Integer.valueOf(i);
                    String str3 = (String) this.j;
                    if (str3.isEmpty()) {
                        str3 = "archive";
                    }
                    String strB2 = r7.b("lut_import_multi_fmt", numValueOf, str3);
                    z = false;
                    Toast.makeText(mainActivity, strB2, 0).show();
                } else {
                    Toast.makeText(mainActivity, r7.c("lut_added"), 0).show();
                    z = false;
                }
                if (!mainActivity.R5.equals(str)) {
                    mainActivity.w3(str);
                    return;
                } else {
                    mainActivity.N2();
                    mainActivity.X2(z);
                    return;
                }
            default:
                MainActivity mainActivity2 = this.e;
                boolean z2 = this.f;
                File file = (File) this.h;
                int i2 = this.g;
                File file2 = (File) this.i;
                q61 q61Var = (q61) this.j;
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity2.getClass();
                if (z2 && file != null) {
                    mainActivity2.k.post(new sf0(mainActivity2, 9));
                    if (file.exists() && file.length() >= 1024) {
                        qi0 qi0VarF = mainActivity2.f();
                        int iMax = Math.max(1, (qi0VarF != null ? qi0VarF.a : 120) / 30);
                        String str4 = "SLO_" + System.currentTimeMillis() + ".mp4";
                        File file3 = new File(mainActivity2.getCacheDir(), "slowmo_out_" + System.currentTimeMillis() + ".mp4");
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            try {
                                zK3 = MainActivity.k3(file, fileOutputStream.getFD(), i2, iMax);
                                fileOutputStream.close();
                                if (!zK3 || !file3.exists() || file3.length() <= 4096 || (uriW = yh.w(mainActivity2, file3, str4)) == null) {
                                    try {
                                        file3.delete();
                                        break;
                                    } catch (Exception unused) {
                                    }
                                    uriW = yh.w(mainActivity2, file, str4);
                                } else {
                                    try {
                                        file.delete();
                                        break;
                                    } catch (Exception unused2) {
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    fileOutputStream.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        } catch (Exception unused3) {
                            zK3 = false;
                        }
                    }
                    if (!z2 && file2 != null && uriW == null) {
                        String str5 = "VID_" + System.currentTimeMillis() + ".mp4";
                        if (q61Var == null || !file2.exists() || file2.length() <= 4096) {
                            uriW = yh.w(mainActivity2, file2, str5);
                        } else {
                            File file4 = new File(mainActivity2.getCacheDir(), "post_stab_" + System.currentTimeMillis() + ".mp4");
                            mainActivity2.k.post(new tf0(mainActivity2, true, 1));
                            boolean zB = zt0.b(file2, file4, q61Var, new if0(mainActivity2, 20));
                            mainActivity2.k.post(new tf0(mainActivity2, false, 100));
                            if (!zB || !file4.exists() || file4.length() <= 4096 || (uriW2 = yh.w(mainActivity2, file4, str5)) == null) {
                                Log.w("SmoothCam", "PostVideoStabilizer failed or skipped (ok=" + zB + ") -> saving raw video");
                                mainActivity2.k.post(new qg0(mainActivity2, 10));
                                try {
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                    break;
                                } catch (Exception unused4) {
                                }
                                uriW = yh.w(mainActivity2, file2, str5);
                            } else {
                                try {
                                    file2.delete();
                                    break;
                                } catch (Exception unused5) {
                                }
                                uriW = uriW2;
                            }
                        }
                    } else if (file2 != null && file2.exists()) {
                        try {
                            file2.delete();
                            break;
                        } catch (Exception unused6) {
                        }
                    }
                    if (uriW != null) {
                        mainActivity2.k.post(new sf0(mainActivity2, 10));
                        return;
                    }
                    mainActivity2.N = uriW;
                    mainActivity2.O = "video/mp4";
                    try {
                        bitmapV = yh.v(mainActivity2, uriW, true, NativeBridge.FRAME_META_BYTES);
                        if (bitmapV != null) {
                            mainActivity2.I3(bitmapV);
                        }
                        break;
                    } catch (Exception unused7) {
                    }
                    if (q61Var != null) {
                        strB = r7.c("post_stab_done");
                    } else {
                        strB = r7.b("toast_video_saved", uriW.getLastPathSegment() != null ? "Movies/SmoothCam" : "SmoothCam");
                    }
                    mainActivity2.j4(strB);
                    return;
                }
                if (file != null && file.exists()) {
                    try {
                        file.delete();
                        break;
                    } catch (Exception unused8) {
                    }
                }
                uriW = null;
                if (!z2) {
                    if (file2 != null) {
                        file2.delete();
                    }
                    break;
                } else {
                    if (file2 != null) {
                        file2.delete();
                    }
                    break;
                }
                if (uriW != null) {
                    mainActivity2.k.post(new sf0(mainActivity2, 10));
                    return;
                }
                mainActivity2.N = uriW;
                mainActivity2.O = "video/mp4";
                bitmapV = yh.v(mainActivity2, uriW, true, NativeBridge.FRAME_META_BYTES);
                if (bitmapV != null) {
                    mainActivity2.I3(bitmapV);
                    break;
                }
                if (q61Var != null) {
                    strB = r7.c("post_stab_done");
                } else {
                    strB = r7.b("toast_video_saved", uriW.getLastPathSegment() != null ? "Movies/SmoothCam" : "SmoothCam");
                }
                mainActivity2.j4(strB);
                return;
        }
    }

    public /* synthetic */ rf0(MainActivity mainActivity, boolean z, File file, int i, File file2, q61 q61Var) {
        this.e = mainActivity;
        this.f = z;
        this.h = file;
        this.g = i;
        this.i = file2;
        this.j = q61Var;
    }
}
