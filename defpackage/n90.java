package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class n90 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ pl0 b;

    public /* synthetic */ n90(pl0 pl0Var, int i) {
        this.a = i;
        this.b = pl0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object objB = ((ta0) obj).b();
                pl0 pl0Var = this.b;
                return f60.l(Integer.valueOf(pl0Var.j(objB)), Integer.valueOf(pl0Var.j(((ta0) obj2).b())));
            default:
                Object objB2 = ((ta0) obj2).b();
                pl0 pl0Var2 = this.b;
                return f60.l(Integer.valueOf(pl0Var2.j(objB2)), Integer.valueOf(pl0Var2.j(((ta0) obj).b())));
        }
    }
}
