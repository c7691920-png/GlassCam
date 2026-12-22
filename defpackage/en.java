package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class en implements pb0 {
    public final /* synthetic */ int d = 0;
    public final Object e;
    public final Object f;

    public en(cn cnVar, pb0 pb0Var) {
        g60.v(cnVar, "defaultLifecycleObserver");
        this.e = cnVar;
        this.f = pb0Var;
    }

    @Override // defpackage.pb0
    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        switch (this.d) {
            case 0:
                int i = dn.a[lifecycle$Event.ordinal()];
                cn cnVar = (cn) this.e;
                switch (i) {
                    case 1:
                        cnVar.getClass();
                        break;
                    case 2:
                        cnVar.c(rb0Var);
                        break;
                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                        cnVar.d(rb0Var);
                        break;
                    case 4:
                        cnVar.getClass();
                        break;
                    case 5:
                        cnVar.b(rb0Var);
                        break;
                    case 6:
                        cnVar.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                pb0 pb0Var = (pb0) this.f;
                if (pb0Var != null) {
                    pb0Var.a(rb0Var, lifecycle$Event);
                    return;
                }
                return;
            case 1:
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    ((tb0) this.e).f(this);
                    ((rz0) this.f).c();
                    return;
                }
                return;
            default:
                HashMap map = ((zf) this.f).a;
                List list = (List) map.get(lifecycle$Event);
                qb0 qb0Var = (qb0) this.e;
                zf.a(list, rb0Var, lifecycle$Event, qb0Var);
                zf.a((List) map.get(Lifecycle$Event.ON_ANY), rb0Var, lifecycle$Event, qb0Var);
                return;
        }
    }

    public en(qb0 qb0Var) {
        this.e = qb0Var;
        bg bgVar = bg.c;
        Class<?> cls = qb0Var.getClass();
        zf zfVar = (zf) bgVar.a.get(cls);
        this.f = zfVar == null ? bgVar.a(cls, null) : zfVar;
    }

    public en(tb0 tb0Var, rz0 rz0Var) {
        this.e = tb0Var;
        this.f = rz0Var;
    }
}
