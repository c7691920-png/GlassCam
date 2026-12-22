package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class t3 implements Comparator {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Comparator b;

    public t3(t3 t3Var) {
        this.b = t3Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int iCompare = this.b.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return l80.O.compare(((b21) obj).c, ((b21) obj2).c);
            default:
                int iCompare2 = ((t3) this.b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : f60.l(Integer.valueOf(((b21) obj).g), Integer.valueOf(((b21) obj2).g));
        }
    }

    public t3(Comparator comparator) {
        this.b = comparator;
    }
}
