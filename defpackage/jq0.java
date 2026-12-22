package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class jq0 {
    public final int a;
    public final int b;

    public jq0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public abstract void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar);

    public String b(int i) {
        return "IntParameter(" + i + ')';
    }

    public String c(int i) {
        return "ObjectParameter(" + i + ')';
    }

    public final String toString() {
        String strB = bw0.a(getClass()).b();
        return strB == null ? "" : strB;
    }

    public /* synthetic */ jq0(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
