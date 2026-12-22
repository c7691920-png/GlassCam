package defpackage;

import android.app.Dialog;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zf0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Dialog b;

    public /* synthetic */ zf0(Dialog dialog, int i) {
        this.a = i;
        this.b = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Dialog dialog = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                dialog.dismiss();
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                dialog.dismiss();
                break;
            case 2:
                CaptureResult.Key key3 = MainActivity.Gb;
                dialog.dismiss();
                break;
            default:
                CaptureResult.Key key4 = MainActivity.Gb;
                dialog.dismiss();
                break;
        }
    }
}
