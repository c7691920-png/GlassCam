package defpackage;

import android.view.ViewGroup;
import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.material.ripple.RippleHostView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l5 implements fw0, yx0, x40 {
    public final boolean d;
    public final ef e;
    public final boolean f;
    public final float g;
    public final gm0 h;
    public final gm0 i;
    public final ViewGroup j;
    public RippleContainer k;
    public final qr0 l;
    public final qr0 m;
    public long n;
    public int o;
    public final b p;

    public l5(boolean z, float f, gm0 gm0Var, gm0 gm0Var2, ViewGroup viewGroup) {
        this.d = z;
        this.e = new ef(z, new s90(gm0Var2, 2));
        this.f = z;
        this.g = f;
        this.h = gm0Var;
        this.i = gm0Var2;
        this.j = viewGroup;
        d2 d2Var = d2.M;
        this.l = wk0.E(null, d2Var);
        this.m = wk0.E(Boolean.TRUE, d2Var);
        this.n = 0L;
        this.o = -1;
        this.p = new b(1, this);
    }

    @Override // defpackage.yx0
    public final void T() {
        this.l.setValue(null);
    }

    @Override // defpackage.fw0
    public final void a() {
        RippleContainer rippleContainer = this.k;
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

    @Override // defpackage.fw0
    public final void c() {
    }

    @Override // defpackage.fw0
    public final void d() {
        RippleContainer rippleContainer = this.k;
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

    @Override // defpackage.x40
    public final void k(n80 n80Var) {
        int iH;
        float fJ;
        yd ydVar = n80Var.d;
        this.n = ydVar.f();
        float f = this.g;
        if (Float.isNaN(f)) {
            iH = yi0.C(wx0.a(n80Var, this.f, ydVar.f()));
        } else {
            iH = ydVar.h(f);
        }
        this.o = iH;
        long j = ((sg) this.h.getValue()).a;
        float f2 = ((nx0) this.i.getValue()).d;
        n80Var.a();
        if (Float.isNaN(f)) {
            fJ = wx0.a(n80Var, this.d, ydVar.f());
        } else {
            fJ = n80Var.J(f);
        }
        this.e.d(n80Var, fJ, j);
        rd rdVarH = ydVar.e.h();
        ((Boolean) this.m.getValue()).booleanValue();
        RippleHostView rippleHostView = (RippleHostView) this.l.getValue();
        if (rippleHostView != null) {
            rippleHostView.m0setRippleProperties07v42R4(ydVar.f(), j, f2);
            rippleHostView.draw(q2.a(rdVarH));
        }
    }
}
