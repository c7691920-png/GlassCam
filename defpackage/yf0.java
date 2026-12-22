package defpackage;

import android.content.DialogInterface;
import android.hardware.camera2.CaptureResult;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yf0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ yf0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = this.b;
                mainActivity.w3 = -1;
                mainActivity.x3 = false;
                mainActivity.l0 = false;
                mainActivity.q3();
                mainActivity.m4();
                mainActivity.X2(false);
                break;
            default:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity2 = this.b;
                mainActivity2.getClass();
                mainActivity2.g.a("eis-dump", new qg0(mainActivity2, 6));
                break;
        }
    }
}
