package defpackage;

import androidx.compose.ui.state.ToggleableState;

/* JADX INFO: loaded from: classes.dex */
public final class mc1 extends dg {
    public boolean K;
    public ex L;
    public final b M;

    public mc1(boolean z, ol0 ol0Var, boolean z2, hy0 hy0Var, ex exVar) {
        super(ol0Var, null, z2, null, hy0Var, new lc1(exVar, z));
        this.K = z;
        this.L = exVar;
        this.M = new b(25, this);
    }

    @Override // defpackage.dg
    public final void B0(x11 x11Var) {
        ToggleableState toggleableState = this.K ? ToggleableState.d : ToggleableState.e;
        k70[] k70VarArr = h21.a;
        i21 i21Var = f21.y;
        k70 k70Var = h21.a[22];
        i21Var.a(x11Var, toggleableState);
    }
}
