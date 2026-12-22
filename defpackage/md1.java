package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class md1 extends kd1 {
    public final es0 g;

    public md1(es0 es0Var) {
        this.g = es0Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f;
        this.f = i + 2;
        Object[] objArr = this.d;
        return new sl0(this.g, objArr[i], objArr[i + 1]);
    }
}
