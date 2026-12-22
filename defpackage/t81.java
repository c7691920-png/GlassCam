package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t81 extends a41 implements n71 {
    @Override // defpackage.n71
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.k;
            g60.s(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.l + ((long) ((int) ((o() + ((long) this.n)) - this.l)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i) {
        synchronized (this) {
            Object[] objArr = this.k;
            g60.s(objArr);
            q(Integer.valueOf(((Number) objArr[((int) ((this.l + ((long) ((int) ((o() + ((long) this.n)) - this.l)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
