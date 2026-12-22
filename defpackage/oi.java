package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class oi extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ ComponentActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oi(ComponentActivity componentActivity, int i) {
        super(0);
        this.e = i;
        this.f = componentActivity;
    }

    @Override // defpackage.cx
    public final Object a() {
        ComponentActivity componentActivity = this.f;
        switch (this.e) {
            case 0:
                return new tz0(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
            case 1:
                componentActivity.reportFullyDrawn();
                return ie1.a;
            case 2:
                return new bx(componentActivity.i, new oi(componentActivity, 1));
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                po0 po0Var = new po0(new x1(9, componentActivity));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (g60.p(Looper.myLooper(), Looper.getMainLooper())) {
                        int i = ComponentActivity.u;
                        componentActivity.getClass();
                        componentActivity.d.a(new ji(po0Var, componentActivity));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new w1(5, componentActivity, po0Var));
                    }
                }
                return po0Var;
            default:
                return vi1.z(componentActivity);
        }
    }
}
