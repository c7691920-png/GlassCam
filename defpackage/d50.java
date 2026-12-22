package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.LayoutNode$UsageByParent;

/* JADX INFO: loaded from: classes.dex */
public final class d50 extends je0 {
    @Override // defpackage.zi0
    public final int H(int i) {
        q7 q7VarR = this.o.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.g((un0) l80Var.B.d, l80Var.l(), i);
    }

    @Override // defpackage.zi0
    public final int K(int i) {
        q7 q7VarR = this.o.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.d((un0) l80Var.B.d, l80Var.l(), i);
    }

    @Override // defpackage.he0
    public final int U(z30 z30Var) {
        q80 q80Var = this.o.o.C.s;
        g60.s(q80Var);
        s80 s80Var = q80Var.z;
        LayoutNode$LayoutState layoutNode$LayoutState = s80Var.c;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.e;
        m80 m80Var = q80Var.s;
        if (layoutNode$LayoutState == layoutNode$LayoutState2) {
            m80Var.d = true;
            if (m80Var.b) {
                s80Var.h = true;
                s80Var.i = true;
            }
        } else {
            m80Var.e = true;
        }
        d50 d50Var = q80Var.B().M;
        if (d50Var != null) {
            d50Var.k = true;
        }
        q80Var.e();
        d50 d50Var2 = q80Var.B().M;
        if (d50Var2 != null) {
            d50Var2.k = false;
        }
        Integer num = (Integer) m80Var.g.get(z30Var);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.t.put(z30Var, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // defpackage.zi0
    public final vs0 b(long j) {
        T(j);
        un0 un0Var = this.o;
        lm0 lm0VarV = un0Var.o.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                q80 q80Var = ((l80) objArr[i2]).C.s;
                g60.s(q80Var);
                q80Var.l = LayoutNode$UsageByParent.f;
                i2++;
            } while (i2 < i);
        }
        l80 l80Var = un0Var.o;
        je0.p0(this, l80Var.s.b(this, l80Var.l(), j));
        return this;
    }

    @Override // defpackage.zi0
    public final int c(int i) {
        q7 q7VarR = this.o.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.c((un0) l80Var.B.d, l80Var.l(), i);
    }

    @Override // defpackage.je0
    public final void q0() {
        q80 q80Var = this.o.o.C.s;
        g60.s(q80Var);
        q80Var.b0();
    }

    @Override // defpackage.zi0
    public final int y(int i) {
        q7 q7VarR = this.o.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.h((un0) l80Var.B.d, l80Var.l(), i);
    }
}
