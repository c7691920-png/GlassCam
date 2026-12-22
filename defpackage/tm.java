package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class tm extends z81 implements gx {
    public xv0 h;
    public c7 i;
    public int j;
    public final /* synthetic */ float k;
    public final /* synthetic */ um l;
    public final /* synthetic */ k11 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm(float f, um umVar, k11 k11Var, hl hlVar) {
        super(2, hlVar);
        this.k = f;
        this.l = umVar;
        this.m = k11Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((tm) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new tm(this.k, this.l, this.m, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        float f;
        c7 c7Var;
        xv0 xv0Var;
        Object obj2 = CoroutineSingletons.d;
        int i = this.j;
        if (i == 0) {
            k2.B(obj);
            f = this.k;
            if (Math.abs(f) > 1.0f) {
                xv0 xv0Var2 = new xv0();
                xv0Var2.d = f;
                xv0 xv0Var3 = new xv0();
                q7 q7Var = xe1.a;
                c7 c7Var2 = new c7(q7Var, Float.valueOf(0.0f), new d7(f), Long.MIN_VALUE, Long.MIN_VALUE, false);
                try {
                    um umVar = this.l;
                    jm jmVar = umVar.a;
                    h6 h6Var = new h6(xv0Var3, this.m, xv0Var2, umVar, 1);
                    this.h = xv0Var2;
                    this.i = c7Var2;
                    this.j = 1;
                    try {
                        Object objE = k2.e(c7Var2, new im(jmVar, q7Var, c7Var2.e.getValue(), c7Var2.f), Long.MIN_VALUE, h6Var, this);
                        if (objE != obj2) {
                            objE = ie1.a;
                        }
                        if (objE == obj2) {
                            return obj2;
                        }
                        xv0Var = xv0Var2;
                        f = xv0Var.d;
                    } catch (CancellationException unused) {
                        c7Var = c7Var2;
                        xv0Var = xv0Var2;
                        xv0Var.d = ((Number) ((ex) c7Var.d.f).g(c7Var.f)).floatValue();
                    }
                } catch (CancellationException unused2) {
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7Var = this.i;
            xv0Var = this.h;
            try {
                k2.B(obj);
            } catch (CancellationException unused3) {
                xv0Var.d = ((Number) ((ex) c7Var.d.f).g(c7Var.f)).floatValue();
            }
            f = xv0Var.d;
        }
        return new Float(f);
    }
}
