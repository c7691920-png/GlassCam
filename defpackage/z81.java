package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class z81 extends il implements lx {
    public final int g;

    public z81(int i, hl hlVar) {
        super(hlVar);
        this.g = i;
    }

    @Override // defpackage.lx
    public final int c() {
        return this.g;
    }

    @Override // defpackage.b9
    public final String toString() {
        if (this.d != null) {
            return super.toString();
        }
        bw0.a.getClass();
        String strA = cw0.a(this);
        g60.u(strA, "renderLambdaToString(...)");
        return strA;
    }
}
