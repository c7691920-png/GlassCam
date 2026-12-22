package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bg0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ bg0(int i, MainActivity mainActivity, String str) {
        this.a = i;
        this.b = mainActivity;
        this.c = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str = this.c;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) mainActivity.getSystemService("clipboard");
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("QR", str));
                        Toast.makeText(mainActivity, "Copied to clipboard", 0).show();
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity.getClass();
                try {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", str);
                    mainActivity.startActivity(Intent.createChooser(intent, "Share QR"));
                } catch (Exception unused2) {
                    return;
                }
                break;
            case 2:
                CaptureResult.Key key3 = MainActivity.Gb;
                ClipboardManager clipboardManager2 = (ClipboardManager) mainActivity.getSystemService("clipboard");
                if (clipboardManager2 != null) {
                    clipboardManager2.setPrimaryClip(ClipData.newPlainText("Smooth Camera Report", str));
                    Toast.makeText(mainActivity, "Report copied", 0).show();
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key4 = MainActivity.Gb;
                mainActivity.getClass();
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str);
                mainActivity.startActivity(Intent.createChooser(intent2, "Share Report"));
                break;
            default:
                CaptureResult.Key key5 = MainActivity.Gb;
                mainActivity.getClass();
                String str2 = "SmoothCam_Audit_" + Build.MODEL.replaceAll("[^A-Za-z0-9_-]", "_") + ".txt";
                Toast.makeText(mainActivity, yh.saveTextToDownloads(mainActivity, str2, str.getBytes(StandardCharsets.UTF_8)) ? "Tersimpan: Download/SmoothCam/" + str2 : "Gagal menyimpan log", 0).show();
                break;
        }
    }
}
