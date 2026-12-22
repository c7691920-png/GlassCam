package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class m90 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ r90 b;

    public /* synthetic */ m90(r90 r90Var, int i) {
        this.a = i;
        this.b = r90Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object objB = ((ta0) obj).b();
                r90 r90Var = this.b;
                return f60.l(Integer.valueOf(r90Var.j(objB)), Integer.valueOf(r90Var.j(((ta0) obj2).b())));
            default:
                Object objB2 = ((ta0) obj2).b();
                r90 r90Var2 = this.b;
                return f60.l(Integer.valueOf(r90Var2.j(objB2)), Integer.valueOf(r90Var2.j(((ta0) obj).b())));
        }
    }
}
