package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class e extends z81 implements gx {
    public ju0 h;
    public int i;
    public final /* synthetic */ dg j;
    public final /* synthetic */ long k;
    public final /* synthetic */ ol0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(dg dgVar, long j, ol0 ol0Var, hl hlVar) {
        super(2, hlVar);
        this.j = dgVar;
        this.k = j;
        this.l = ol0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((e) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new e(this.j, this.k, this.l, hlVar);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [ok0] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v6 */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        boolean z;
        boolean z2;
        xj xjVar;
        boolean z3;
        ju0 ju0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.i;
        dg dgVar = this.j;
        if (i != 0) {
            if (i == 1) {
                k2.B(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ju0Var = this.h;
                k2.B(obj);
            }
            dgVar.C = ju0Var;
            return ie1.a;
        }
        k2.B(obj);
        it0 it0Var = r01.r;
        ok0 ok0Var = dgVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(dgVar);
        boolean z4 = false;
        loop0: while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 262144) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 262144) != 0) {
                        ?? N = ok0Var2;
                        ?? lm0Var = 0;
                        while (N != 0) {
                            if (N instanceof fd1) {
                                fd1 fd1Var = (fd1) N;
                                if (it0Var.equals(fd1Var.s())) {
                                    z4 = z4 || ((r01) fd1Var).q;
                                    z3 = !z4;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    break loop0;
                                }
                            } else if ((N.f & 262144) != 0 && (N instanceof nn)) {
                                ok0 ok0Var3 = ((nn) N).r;
                                int i2 = 0;
                                N = N;
                                lm0Var = lm0Var;
                                while (ok0Var3 != null) {
                                    if ((ok0Var3.f & 262144) != 0) {
                                        i2++;
                                        lm0Var = lm0Var;
                                        if (i2 == 1) {
                                            N = ok0Var3;
                                        } else {
                                            if (lm0Var == 0) {
                                                lm0Var = new lm0(new ok0[16]);
                                            }
                                            if (N != 0) {
                                                lm0Var.b(N);
                                                N = 0;
                                            }
                                            lm0Var.b(ok0Var3);
                                        }
                                    }
                                    ok0Var3 = ok0Var3.i;
                                    N = N;
                                    lm0Var = lm0Var;
                                }
                                if (i2 == 1) {
                                }
                            }
                            N = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        if (z4) {
            z = true;
        } else {
            int i3 = eg.b;
            if (!dgVar.d.p) {
                g60.Z("Cannot get View because the Modifier node is not currently attached.");
                throw null;
            }
            ViewParent parent = ((View) o80.a(g60.U(dgVar))).getParent();
            while (true) {
                if (parent == null || !(parent instanceof ViewGroup)) {
                    z2 = false;
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.shouldDelayChildPressedState()) {
                    z2 = true;
                    break;
                }
                parent = viewGroup.getParent();
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            long j = eg.a;
            this.i = 1;
            if (f60.p(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        ju0Var = new ju0(this.k);
        this.h = ju0Var;
        this.i = 2;
        if (this.l.a(ju0Var, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        dgVar.C = ju0Var;
        return ie1.a;
    }
}
