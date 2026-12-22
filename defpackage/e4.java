package defpackage;

import android.content.Context;
import android.view.View;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class e4 implements ro {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e4(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.ro
    public final void a() {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((g4) obj);
                break;
            case 1:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((h4) obj);
                break;
            case 2:
                ((eb0) obj2).c.add(obj);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ((ad1) obj2).j.remove((ad1) obj);
                break;
            case 4:
                ad1 ad1Var = (ad1) obj2;
                tc1 tc1Var = (tc1) ((uc1) obj).b.getValue();
                if (tc1Var != null) {
                    ad1Var.i.remove(tc1Var.d);
                }
                break;
            default:
                xh1 xh1Var = (xh1) obj2;
                int i = xh1Var.s - 1;
                xh1Var.s = i;
                if (i == 0) {
                    Field field = vf1.a;
                    View view = (View) obj;
                    nf1.u(view, null);
                    vf1.b(view, null);
                    view.removeOnAttachStateChangeListener(xh1Var.t);
                }
                break;
        }
    }
}
