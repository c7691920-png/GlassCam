package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ AndroidComposeView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g3(AndroidComposeView androidComposeView, int i) {
        super(0);
        this.e = i;
        this.f = androidComposeView;
    }

    @Override // defpackage.cx
    public final Object a() {
        int actionMasked;
        switch (this.e) {
            case 0:
                AndroidComposeView androidComposeView = this.f;
                MotionEvent motionEvent = androidComposeView.p0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    androidComposeView.q0 = SystemClock.uptimeMillis();
                    androidComposeView.post(androidComposeView.t0);
                }
                return ie1.a;
            default:
                return (w2) this.f.U.getValue();
        }
    }
}
