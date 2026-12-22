package defpackage;

import android.view.MotionEvent;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class y5 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ViewFactoryHolder f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y5(ViewFactoryHolder viewFactoryHolder, int i) {
        super(1);
        this.e = i;
        this.f = viewFactoryHolder;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        boolean zDispatchTouchEvent;
        switch (this.e) {
            case 0:
                vq0 vq0Var = (vq0) obj;
                AndroidComposeView androidComposeView = vq0Var instanceof AndroidComposeView ? (AndroidComposeView) vq0Var : null;
                ViewFactoryHolder viewFactoryHolder = this.f;
                if (androidComposeView != null) {
                    z2 z2Var = new z2(1, androidComposeView, viewFactoryHolder);
                    lm0 lm0Var = androidComposeView.s0;
                    if (!lm0Var.h(z2Var)) {
                        lm0Var.b(z2Var);
                    }
                }
                viewFactoryHolder.removeAllViewsInLayout();
                return ie1.a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                ViewFactoryHolder viewFactoryHolder2 = this.f;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = viewFactoryHolder2.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = viewFactoryHolder2.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
