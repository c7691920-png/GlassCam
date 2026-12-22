package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.widget.TextView;
import com.ellioxf.smoothcam.MainActivity;
import java.io.Serializable;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h10 implements vc0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ IntConsumer c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h10(c20 c20Var, int i, TextView textView, long[] jArr, IntConsumer intConsumer) {
        this.e = c20Var;
        this.b = i;
        this.d = textView;
        this.f = jArr;
        this.c = intConsumer;
    }

    @Override // defpackage.vc0
    public final void a(int i) {
        TextView textView = this.d;
        Object obj = this.f;
        IntConsumer intConsumer = this.c;
        int i2 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (this.a) {
            case 0:
                c20 c20Var = (c20) callback;
                c20Var.getClass();
                int i3 = i2 + i;
                textView.setText(i3 + "%");
                long jUptimeMillis = SystemClock.uptimeMillis();
                long[] jArr = (long[]) obj;
                if (jUptimeMillis - jArr[0] > 700) {
                    c20Var.x();
                }
                jArr[0] = jUptimeMillis;
                intConsumer.accept(i3);
                break;
            default:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = (MainActivity) callback;
                mainActivity.getClass();
                int i4 = i2 + i;
                intConsumer.accept(i4);
                textView.setText(((String) obj) + "  " + i4 + "%");
                mainActivity.q3();
                break;
        }
    }

    public /* synthetic */ h10(MainActivity mainActivity, int i, IntConsumer intConsumer, TextView textView, String str) {
        this.e = mainActivity;
        this.b = i;
        this.c = intConsumer;
        this.d = textView;
        this.f = str;
    }
}
