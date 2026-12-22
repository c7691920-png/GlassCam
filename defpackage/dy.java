package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.widget.EditText;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LogFileProvider;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dy implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dy(Activity activity, Object obj, int i) {
        this.a = i;
        this.b = activity;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        File file;
        switch (this.a) {
            case 0:
                GalleryActivity galleryActivity = (GalleryActivity) this.b;
                int i2 = galleryActivity.g2.get(1);
                int i3 = galleryActivity.g2.get(2);
                int i4 = galleryActivity.g2.get(5);
                int i5 = galleryActivity.g2.get(11);
                int i6 = galleryActivity.g2.get(12);
                int i7 = galleryActivity.g2.get(13);
                TimeZone timeZone = TimeZone.getTimeZone(((String[]) this.c)[i]);
                galleryActivity.i2 = timeZone;
                Calendar calendar = Calendar.getInstance(timeZone);
                galleryActivity.g2 = calendar;
                calendar.set(i2, i3, i4, i5, i6, i7);
                galleryActivity.H0();
                galleryActivity.V();
                return;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                n20 n20Var = (n20) this.c;
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                boolean zEquals = n20Var.a.equals(mainActivity.l1);
                String str = n20Var.a;
                o20 o20Var = p20.a;
                if (str != null && !str.isEmpty()) {
                    if (p20.a != null && str.equals(p20.a.a)) {
                        p20.a = o20.y;
                    }
                    File file2 = new File(p20.c(mainActivity), str);
                    if (file2.exists()) {
                        file2.delete();
                    }
                }
                if (zEquals) {
                    mainActivity.v3("");
                    return;
                } else {
                    mainActivity.X2(false);
                    return;
                }
            case 2:
                MainActivity mainActivity2 = (MainActivity) this.b;
                EditText editText = (EditText) this.c;
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity2.getClass();
                String lowerCase = editText.getText().toString().trim().toLowerCase(Locale.US);
                if (!lowerCase.isEmpty() && !"auto".equals(lowerCase)) {
                    try {
                        if (lowerCase.startsWith("0x")) {
                            lowerCase = lowerCase.substring(2);
                        }
                        mainActivity2.w3 = Integer.parseUnsignedInt(lowerCase, 16);
                    } catch (Exception unused) {
                        Toast.makeText(mainActivity2, "Invalid Hex", 0).show();
                        return;
                    }
                    break;
                } else {
                    mainActivity2.w3 = -1;
                }
                mainActivity2.x3 = false;
                mainActivity2.l0 = false;
                mainActivity2.q3();
                mainActivity2.m4();
                mainActivity2.X2(false);
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity3 = (MainActivity) this.b;
                mainActivity3.getClass();
                if (i >= 0) {
                    ArrayList arrayList = (ArrayList) this.c;
                    if (i >= arrayList.size() || (file = (File) arrayList.get(i)) == null || !file.exists()) {
                        return;
                    }
                    try {
                        Uri uriB = LogFileProvider.b(mainActivity3, file);
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.SUBJECT", "Smooth Camera Diagnostic Log - " + file.getName());
                        intent.putExtra("android.intent.extra.STREAM", uriB);
                        intent.addFlags(1);
                        mainActivity3.startActivity(Intent.createChooser(intent, r7.c("share_log_title")));
                        return;
                    } catch (Throwable th) {
                        StringBuilder sb = new StringBuilder("shareLog failed\n");
                        StringWriter stringWriter = new StringWriter();
                        th.printStackTrace(new PrintWriter(stringWriter));
                        sb.append(stringWriter.toString().trim());
                        hm.i0("E", "SessionLogger", sb.toString());
                        return;
                    }
                }
                return;
            default:
                MainActivity mainActivity4 = (MainActivity) this.b;
                se0 se0Var = (se0) this.c;
                CaptureResult.Key key4 = MainActivity.Gb;
                mainActivity4.getClass();
                if (se0Var.a.equals(mainActivity4.R5)) {
                    mainActivity4.w3("");
                }
                if (se0Var.a.equals(mainActivity4.T5)) {
                    mainActivity4.T5 = "";
                }
                mainActivity4.U5.remove(se0Var.a);
                String str2 = se0Var.a;
                re0 re0Var = ue0.a;
                synchronized (ue0.class) {
                    if (str2 != null) {
                        try {
                            if (str2.startsWith("user:")) {
                                File file3 = new File(ue0.y(mainActivity4), str2.substring(5));
                                if (file3.exists()) {
                                    file3.delete();
                                }
                                ue0.a.remove(str2);
                                ue0.b = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                mainActivity4.q3();
                mainActivity4.X2(false);
                return;
        }
    }
}
