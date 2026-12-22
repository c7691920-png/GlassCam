package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dt implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ vt e;
    public final /* synthetic */ TextView f;
    public final /* synthetic */ String g;

    public /* synthetic */ dt(vt vtVar, TextView textView, String str) {
        this.d = 1;
        this.e = vtVar;
        this.f = textView;
        this.g = str;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b4 A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:7:0x0021, B:11:0x0035, B:15:0x0046, B:17:0x0052, B:19:0x0089, B:22:0x00a1, B:31:0x00b1, B:29:0x00ae, B:28:0x00ab, B:32:0x00b4, B:34:0x00c7, B:35:0x00ca, B:37:0x00da, B:44:0x00eb, B:43:0x00e8, B:14:0x0042, B:36:0x00d4, B:21:0x008f, B:40:0x00e3, B:25:0x00a6), top: B:70:0x0021, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7 A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:7:0x0021, B:11:0x0035, B:15:0x0046, B:17:0x0052, B:19:0x0089, B:22:0x00a1, B:31:0x00b1, B:29:0x00ae, B:28:0x00ab, B:32:0x00b4, B:34:0x00c7, B:35:0x00ca, B:37:0x00da, B:44:0x00eb, B:43:0x00e8, B:14:0x0042, B:36:0x00d4, B:21:0x008f, B:40:0x00e3, B:25:0x00a6), top: B:70:0x0021, inners: #0, #1, #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath;
        File file;
        FileOutputStream fileOutputStream;
        TextView textView = this.f;
        String str = this.g;
        vt vtVar = this.e;
        switch (this.d) {
            case 0:
                float[] fArr = rs.a;
                Handler handler = vtVar.e;
                try {
                    handler.post(new ob(vtVar, textView, str, ue0.x(vtVar.getContext(), str, rs.g(str))));
                    return;
                } catch (Throwable th) {
                    handler.post(new y1(vtVar, textView, th, 2));
                    return;
                }
            case 1:
                vtVar.getClass();
                textView.setEnabled(true);
                Toast.makeText(vtVar.getContext(), str != null ? r7.b("exp_export_ok_fmt", str) : r7.c("exp_export_fail"), 1).show();
                return;
            default:
                vtVar.getClass();
                float[] fArr2 = rs.a;
                String strG = rs.g(str);
                Context context = vtVar.getContext();
                String strConcat = "SmoothCam_LUT";
                if (str == null) {
                    str = "SmoothCam_LUT";
                }
                try {
                    String strTrim = str.replaceAll("[^A-Za-z0-9._-]", "_").trim();
                    if (!strTrim.isEmpty()) {
                        strConcat = strTrim;
                    }
                    if (!strConcat.toLowerCase(Locale.US).endsWith(".cube")) {
                        strConcat = strConcat.concat(".cube");
                    }
                    byte[] bytes = strG.getBytes(StandardCharsets.UTF_8);
                    if (Build.VERSION.SDK_INT >= 29) {
                        ContentResolver contentResolver = context.getContentResolver();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("_display_name", strConcat);
                        contentValues.put("mime_type", "text/plain");
                        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/SmoothCam_LUTs");
                        Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                        if (uriInsert == null) {
                            file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "SmoothCam_LUTs");
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            File file2 = new File(file, strConcat);
                            fileOutputStream = new FileOutputStream(file2);
                            try {
                                fileOutputStream.write(bytes);
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                absolutePath = file2.getAbsolutePath();
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                    break;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } else {
                            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    outputStreamOpenOutputStream.write(bytes);
                                    outputStreamOpenOutputStream.flush();
                                    absolutePath = "Download/SmoothCam_LUTs/" + strConcat;
                                    outputStreamOpenOutputStream.close();
                                } catch (Throwable th4) {
                                    try {
                                        outputStreamOpenOutputStream.close();
                                        break;
                                    } catch (Throwable th5) {
                                        th4.addSuppressed(th5);
                                    }
                                    throw th4;
                                }
                            } else {
                                if (outputStreamOpenOutputStream != null) {
                                    outputStreamOpenOutputStream.close();
                                }
                                file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "SmoothCam_LUTs");
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                                File file3 = new File(file, strConcat);
                                fileOutputStream = new FileOutputStream(file3);
                                fileOutputStream.write(bytes);
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                absolutePath = file3.getAbsolutePath();
                            }
                        }
                    } else {
                        file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "SmoothCam_LUTs");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        File file4 = new File(file, strConcat);
                        fileOutputStream = new FileOutputStream(file4);
                        fileOutputStream.write(bytes);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        absolutePath = file4.getAbsolutePath();
                    }
                } catch (Throwable unused) {
                    absolutePath = null;
                }
                vtVar.e.post(new dt(vtVar, textView, absolutePath));
                return;
        }
    }

    public /* synthetic */ dt(vt vtVar, String str, TextView textView, int i) {
        this.d = i;
        switch (i) {
            case 2:
                float[] fArr = rs.a;
                this.e = vtVar;
                this.g = str;
                this.f = textView;
                break;
            default:
                float[] fArr2 = rs.a;
                this.e = vtVar;
                this.g = str;
                this.f = textView;
                break;
        }
    }
}
