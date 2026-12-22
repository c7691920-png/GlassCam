package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class pe1 implements d90, Serializable {
    public s70 d;
    public Object e;

    /* JADX WARN: Type inference failed for: r0v2, types: [cx, java.lang.Object, s70] */
    @Override // defpackage.d90
    public final Object getValue() {
        if (this.e == d2.O) {
            ?? r0 = this.d;
            g60.s(r0);
            this.e = r0.a();
            this.d = null;
        }
        return this.e;
    }

    public final String toString() {
        return this.e != d2.O ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
