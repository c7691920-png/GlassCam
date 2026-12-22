package defpackage;

import android.view.View;
import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.material.ripple.RippleHostView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m5 extends cy0 implements yx0 {
    public RippleContainer A;
    public RippleHostView B;

    @Override // defpackage.cy0
    public final void B0(ju0 ju0Var) {
        RippleHostView rippleHostView = this.B;
        if (rippleHostView != null) {
            rippleHostView.c(false);
        }
    }

    @Override // defpackage.yx0
    public final void T() {
        this.B = null;
        f60.u(this);
    }

    @Override // defpackage.ok0
    public final void r0() {
        RippleContainer rippleContainer = this.A;
        if (rippleContainer != null) {
            T();
            q7 q7Var = rippleContainer.g;
            RippleHostView rippleHostView = (RippleHostView) ((LinkedHashMap) q7Var.e).get(this);
            if (rippleHostView != null) {
                rippleHostView.b();
                LinkedHashMap linkedHashMap = (LinkedHashMap) q7Var.e;
                RippleHostView rippleHostView2 = (RippleHostView) linkedHashMap.get(this);
                if (rippleHostView2 != null) {
                }
                linkedHashMap.remove(this);
                rippleContainer.f.add(rippleHostView);
            }
        }
    }

    @Override // defpackage.cy0
    public final void y0(ju0 ju0Var, long j, float f) {
        RippleContainer rippleContainerA = this.A;
        if (rippleContainerA == null) {
            rippleContainerA = gy0.a(gy0.b((View) od1.B(this, i4.f)));
            this.A = rippleContainerA;
            g60.s(rippleContainerA);
        }
        RippleHostView rippleHostViewA = rippleContainerA.a(this);
        int iC = yi0.C(f);
        long jW = this.t.w();
        nx0 nx0Var = (nx0) this.u.a();
        rippleHostViewA.a(ju0Var, this.r, j, iC, jW, nx0Var.d, new b(2, this));
        this.B = rippleHostViewA;
        f60.u(this);
    }

    @Override // defpackage.cy0
    public final void z0(n80 n80Var) {
        rd rdVarH = n80Var.d.e.h();
        RippleHostView rippleHostView = this.B;
        if (rippleHostView != null) {
            rippleHostView.m0setRippleProperties07v42R4(this.x, this.t.w(), ((nx0) this.u.a()).d);
            rippleHostView.draw(q2.a(rdVarH));
        }
    }
}
