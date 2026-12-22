package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class e91 implements rn, hl {
    public final pd d;
    public final /* synthetic */ g91 e;
    public pd f;
    public PointerEventPass g = PointerEventPass.e;
    public final /* synthetic */ g91 h;

    public e91(g91 g91Var, pd pdVar) {
        this.h = g91Var;
        this.d = pdVar;
        this.e = g91Var;
    }

    @Override // defpackage.rn
    public final long C(long j) {
        return this.e.C(j);
    }

    @Override // defpackage.rn
    public final long F(float f) {
        return this.e.F(f);
    }

    @Override // defpackage.rn
    public final float J(float f) {
        return this.e.getDensity() * f;
    }

    @Override // defpackage.rn
    public final float L(long j) {
        return this.e.L(j);
    }

    @Override // defpackage.rn
    public final long X(float f) {
        return this.e.X(f);
    }

    public final Object a(PointerEventPass pointerEventPass, b9 b9Var) {
        pd pdVar = new pd(1, f60.t(b9Var));
        pdVar.r();
        this.g = pointerEventPass;
        this.f = pdVar;
        return pdVar.q();
    }

    public final ag1 b() {
        g91 g91Var = this.h;
        g91Var.getClass();
        return g60.U(g91Var).w;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [r60] */
    /* JADX WARN: Type inference failed for: r7v4, types: [r60] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [gx] */
    public final Object c(long j, gx gxVar, b9 b9Var) {
        b91 b91Var;
        pd pdVar;
        if (b9Var instanceof b91) {
            b91Var = (b91) b9Var;
            int i = b91Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                b91Var.j = i - Integer.MIN_VALUE;
            } else {
                b91Var = new b91(this, b9Var);
            }
        } else {
            b91Var = new b91(this, b9Var);
        }
        Object objF = b91Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = b91Var.j;
        try {
            if (i2 == 0) {
                k2.B(objF);
                if (j <= 0 && (pdVar = this.f) != null) {
                    pdVar.o(k2.m(new kt0(j)));
                }
                g71 g71VarY = yi0.y(this.h.m0(), null, null, new c91(j, this, null), 3);
                b91Var.g = g71VarY;
                b91Var.j = 1;
                objF = gxVar.f(this, b91Var);
                j = g71VarY;
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g71 g71Var = b91Var.g;
                k2.B(objF);
                j = g71Var;
            }
            j.a(md.d);
            return objF;
        } catch (Throwable th) {
            j.a(md.d);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, q91 q91Var, b9 b9Var) {
        d91 d91Var;
        if (b9Var instanceof d91) {
            d91Var = (d91) b9Var;
            int i = d91Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                d91Var.i = i - Integer.MIN_VALUE;
            } else {
                d91Var = new d91(this, b9Var);
            }
        } else {
            d91Var = new d91(this, b9Var);
        }
        Object objC = d91Var.g;
        Object obj = CoroutineSingletons.d;
        int i2 = d91Var.i;
        try {
            if (i2 == 0) {
                k2.B(objC);
                d91Var.i = 1;
                objC = c(j, q91Var, d91Var);
                if (objC == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(objC);
            }
            return objC;
        } catch (kt0 unused) {
            return null;
        }
    }

    @Override // defpackage.rn
    public final float d0(long j) {
        return this.e.d0(j);
    }

    @Override // defpackage.rn
    public final float e0(float f) {
        return f / this.e.getDensity();
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.e.getDensity();
    }

    @Override // defpackage.rn
    public final int h(float f) {
        return this.e.h(f);
    }

    @Override // defpackage.hl
    public final pl m() {
        return or.d;
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        g91 g91Var = this.h;
        synchronized (g91Var.w) {
            g91Var.w.m(this);
        }
        this.d.o(obj);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.e.p();
    }
}
