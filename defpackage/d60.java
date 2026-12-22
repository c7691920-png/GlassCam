package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d60 {
    public final int a;
    public final int b;
    public final ia0 c;

    public d60(int i, int i2, ia0 ia0Var) {
        this.a = i;
        this.b = i2;
        this.c = ia0Var;
        if (i < 0) {
            throw new IllegalArgumentException(z1.l("startIndex should be >= 0, but was ", i).toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(z1.l("size should be >0, but was ", i2).toString());
        }
    }
}
