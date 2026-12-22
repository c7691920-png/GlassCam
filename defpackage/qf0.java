package defpackage;

import android.hardware.camera2.CaptureResult;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qf0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ Exception f;

    public /* synthetic */ qf0(MainActivity mainActivity, Exception exc, int i) {
        this.d = i;
        this.e = mainActivity;
        this.f = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                Exception exc = this.f;
                mainActivity.k.removeCallbacks(mainActivity.j0);
                mainActivity.i0 = false;
                Toast.makeText(mainActivity, "Failed to open camera: " + exc.getMessage(), 0).show();
                break;
            case 1:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity2 = this.e;
                mainActivity2.V4();
                Toast.makeText(mainActivity2, "Failed to start recording: " + this.f.getMessage(), 0).show();
                break;
            default:
                MainActivity mainActivity3 = this.e;
                jc0 jc0Var = mainActivity3.a7;
                if (jc0Var != null) {
                    jc0Var.D = false;
                }
                Toast.makeText(mainActivity3, "Error session: " + this.f.getMessage(), 0).show();
                break;
        }
    }
}
