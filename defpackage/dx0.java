package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class dx0 extends cx0 implements lx {
    public final int e;

    public dx0(hl hlVar) {
        super(hlVar);
        this.e = 2;
    }

    @Override // defpackage.lx
    public final int c() {
        return this.e;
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
