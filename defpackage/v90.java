package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v90 implements m71 {
    public final int d;
    public final int e;
    public final qr0 f;
    public int g;

    public v90(int i, int i2, int i3) {
        this.d = i2;
        this.e = i3;
        int i4 = (i / i2) * i2;
        this.f = wk0.E(vn0.x(Math.max(i4 - i3, 0), i4 + i2 + i3), d2.M);
        this.g = i;
    }

    public final void a(int i) {
        if (i != this.g) {
            this.g = i;
            int i2 = this.d;
            int i3 = (i / i2) * i2;
            int i4 = this.e;
            this.f.setValue(vn0.x(Math.max(i3 - i4, 0), i3 + i2 + i4));
        }
    }

    @Override // defpackage.m71
    public final Object getValue() {
        return (v50) this.f.getValue();
    }
}
