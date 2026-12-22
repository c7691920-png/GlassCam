package defpackage;

import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.material.ripple.RippleHostView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class zu implements tu {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zu(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x010a  */
    /* JADX WARN: Type inference failed for: r13v3, types: [gx, z81] */
    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        yu yuVar;
        zu zuVar;
        switch (this.d) {
            case 0:
                if (hlVar instanceof yu) {
                    yuVar = (yu) hlVar;
                    int i = yuVar.i;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        yuVar.i = i - Integer.MIN_VALUE;
                    } else {
                        yuVar = new yu(this, hlVar);
                    }
                } else {
                    yuVar = new yu(this, hlVar);
                }
                Object objF = yuVar.h;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
                int i2 = yuVar.i;
                if (i2 == 0) {
                    k2.B(objF);
                    yuVar.g = this;
                    yuVar.k = obj;
                    yuVar.i = 1;
                    objF = ((z81) this.e).f(obj, yuVar);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    zuVar = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = yuVar.k;
                    zuVar = yuVar.g;
                    k2.B(objF);
                }
                if (!((Boolean) objF).booleanValue()) {
                    return ie1.a;
                }
                ((aw0) zuVar.f).d = obj;
                throw new a(zuVar);
            case 1:
                b60 b60Var = (b60) obj;
                boolean z = b60Var instanceof ju0;
                l5 l5Var = (l5) this.e;
                if (z) {
                    ju0 ju0Var = (ju0) b60Var;
                    RippleContainer rippleContainerA = l5Var.k;
                    if (rippleContainerA == null) {
                        rippleContainerA = gy0.a(l5Var.j);
                        l5Var.k = rippleContainerA;
                        g60.s(rippleContainerA);
                    }
                    RippleHostView rippleHostViewA = rippleContainerA.a(l5Var);
                    rippleHostViewA.a(ju0Var, l5Var.f, l5Var.n, l5Var.o, ((sg) l5Var.h.getValue()).a, ((nx0) l5Var.i.getValue()).d, l5Var.p);
                    l5Var.l.setValue(rippleHostViewA);
                } else if (b60Var instanceof ku0) {
                    ju0 ju0Var2 = ((ku0) b60Var).a;
                    RippleHostView rippleHostView = (RippleHostView) l5Var.l.getValue();
                    if (rippleHostView != null) {
                        rippleHostView.c(false);
                    }
                } else if (b60Var instanceof iu0) {
                    ju0 ju0Var3 = ((iu0) b60Var).a;
                    RippleHostView rippleHostView2 = (RippleHostView) l5Var.l.getValue();
                    if (rippleHostView2 != null) {
                        rippleHostView2.c(false);
                    }
                } else {
                    l5Var.e.f(b60Var, (wl) this.f);
                }
                return ie1.a;
            case 2:
                b60 b60Var2 = (b60) obj;
                boolean z2 = b60Var2 instanceof lu0;
                cy0 cy0Var = (cy0) this.e;
                if (!z2) {
                    ef efVar = cy0Var.v;
                    if (efVar == null) {
                        efVar = new ef(cy0Var.r, cy0Var.u);
                        f60.u(cy0Var);
                        cy0Var.v = efVar;
                    }
                    efVar.f(b60Var2, (wl) this.f);
                } else if (cy0Var.y) {
                    cy0Var.A0((lu0) b60Var2);
                } else {
                    cy0Var.z.a(b60Var2);
                }
                return ie1.a;
            default:
                b60 b60Var3 = (b60) obj;
                boolean z3 = b60Var3 instanceof ju0;
                yv0 yv0Var = (yv0) this.e;
                if (z3) {
                    yv0Var.d++;
                } else if ((b60Var3 instanceof ku0) || (b60Var3 instanceof iu0)) {
                    yv0Var.d--;
                }
                boolean z4 = yv0Var.d > 0;
                ic1 ic1Var = (ic1) this.f;
                if (ic1Var.s != z4) {
                    ic1Var.s = z4;
                    f60.v(ic1Var);
                }
                return ie1.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zu(gx gxVar, aw0 aw0Var) {
        this.d = 0;
        this.e = (z81) gxVar;
        this.f = aw0Var;
    }
}
