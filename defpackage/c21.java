package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c21 {
    public final x11 a;
    public final nl0 b;

    public c21(b21 b21Var, ml0 ml0Var) {
        this.a = b21Var.d;
        int[] iArr = y50.a;
        this.b = new nl0();
        List listH = b21.h(b21Var, true, 4);
        int size = listH.size();
        for (int i = 0; i < size; i++) {
            b21 b21Var2 = (b21) listH.get(i);
            if (ml0Var.b(b21Var2.g)) {
                this.b.a(b21Var2.g);
            }
        }
    }
}
