package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class n21 extends s11 {
    public final /* synthetic */ AtomicReferenceArray e;

    public n21(long j, n21 n21Var, int i) {
        super(j, n21Var, i);
        this.e = new AtomicReferenceArray(m21.f);
    }

    @Override // defpackage.s11
    public final int f() {
        return m21.f;
    }

    @Override // defpackage.s11
    public final void g(int i, pl plVar) {
        this.e.set(i, m21.e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }
}
