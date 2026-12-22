package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vp0 extends jq0 {
    public static final vp0 c = new vp0(0, 3, 1);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        f51 f51Var = (f51) dk0Var.b(1);
        j2 j2Var = (j2) dk0Var.b(0);
        ju juVar = (ju) dk0Var.b(2);
        h51 h51VarD = f51Var.d();
        try {
            if (!juVar.b.r()) {
                hm.v("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            juVar.a.q(p7Var, h51VarD, xjVar);
            h51VarD.e(true);
            h51Var.d();
            j2Var.getClass();
            h51Var.t(f51Var, f51Var.a(j2Var));
            h51Var.j();
        } catch (Throwable th) {
            h51VarD.e(false);
            throw th;
        }
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        if (eo0.d(i, 0)) {
            return "anchor";
        }
        if (eo0.d(i, 1)) {
            return "from";
        }
        return eo0.d(i, 2) ? "fixups" : super.c(i);
    }
}
