package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class yp0 extends jq0 {
    public static final yp0 c;

    static {
        int i = 1;
        c = new yp0(0, i, i);
    }

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        ((ArrayList) xjVar.c).add((fw0) dk0Var.b(0));
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        return eo0.d(i, 0) ? "value" : super.c(i);
    }
}
