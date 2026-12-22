package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class k61 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k61(int i, Object obj) {
        super(1);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        int i = 4;
        switch (this.e) {
            case 0:
                if (obj instanceof v71) {
                    ((v71) obj).f(4);
                }
                ((em0) this.f).a(obj);
                return ie1.a;
            case 1:
                p61 p61Var = (p61) this.f;
                p61Var.getClass();
                synchronized (p61Var.f) {
                    o61 o61Var = p61Var.h;
                    g60.s(o61Var);
                    wq0 wq0Var = o61Var.b;
                    g60.s(wq0Var);
                    int i2 = o61Var.d;
                    ul0 ul0Var = o61Var.c;
                    if (ul0Var == null) {
                        ul0Var = new ul0();
                        o61Var.c = ul0Var;
                        o61Var.f.i(wq0Var, ul0Var);
                    }
                    o61Var.c(obj, i2, wq0Var, ul0Var);
                }
                return ie1.a;
            case 2:
                a7 a7Var = (a7) obj;
                Object value = a7Var.e.getValue();
                q7 q7Var = xe1.a;
                ((c4) this.f).f(value, yz0.F.g(a7Var.f));
                return ie1.a;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                Throwable th = (Throwable) obj;
                e91 e91Var = (e91) this.f;
                pd pdVar = e91Var.f;
                if (pdVar != null) {
                    pdVar.G(th);
                }
                e91Var.f = null;
                return ie1.a;
            default:
                return new b4(i, (ad1) this.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(c4 c4Var) {
        super(1);
        this.e = 2;
        q7 q7Var = xe1.a;
        this.f = c4Var;
    }
}
