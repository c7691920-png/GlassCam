package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j41 implements tu {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ j41(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        switch (this.d) {
            case 0:
                b60 b60Var = (b60) obj;
                boolean z = b60Var instanceof ju0;
                n61 n61Var = (n61) this.e;
                if (z) {
                    n61Var.add(b60Var);
                } else if (b60Var instanceof ku0) {
                    n61Var.remove(((ku0) b60Var).a);
                } else if (b60Var instanceof iu0) {
                    n61Var.remove(((iu0) b60Var).a);
                } else if (b60Var instanceof bq) {
                    n61Var.add(b60Var);
                } else if (b60Var instanceof cq) {
                    n61Var.remove(((cq) b60Var).a);
                } else if (b60Var instanceof aq) {
                    n61Var.remove(((aq) b60Var).a);
                }
                break;
            default:
                ((yk0) this.e).d.h(((Number) obj).floatValue());
                break;
        }
        return ie1.a;
    }
}
