package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class yn0 extends p implements r60 {
    public static final yn0 e = new yn0(d2.B);

    @Override // defpackage.r60
    public final void a(CancellationException cancellationException) {
    }

    @Override // defpackage.r60
    public final boolean b() {
        return true;
    }

    @Override // defpackage.r60
    public final CancellationException g() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.r60
    public final boolean h() {
        return false;
    }

    @Override // defpackage.r60
    public final to k(ex exVar) {
        return zn0.d;
    }

    @Override // defpackage.r60
    public final to p(boolean z, boolean z2, a3 a3Var) {
        return zn0.d;
    }

    @Override // defpackage.r60
    public final cf t(a70 a70Var) {
        return zn0.d;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.r60
    public final Object v(il ilVar) {
        throw new UnsupportedOperationException("This job is always active");
    }
}
