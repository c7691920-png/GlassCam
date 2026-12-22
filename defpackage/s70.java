package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class s70 implements lx, Serializable {
    public final int d;

    public s70(int i) {
        this.d = i;
    }

    @Override // defpackage.lx
    public final int c() {
        return this.d;
    }

    public final String toString() {
        bw0.a.getClass();
        String strA = cw0.a(this);
        g60.u(strA, "renderLambdaToString(...)");
        return strA;
    }
}
