package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n6 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n6(int i, ArrayList arrayList) {
        super(1);
        this.e = i;
        this.f = arrayList;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                us0 us0Var = (us0) obj;
                ArrayList arrayList = this.f;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    us0.d(us0Var, (vs0) arrayList.get(i), 0, 0);
                }
                break;
            default:
                us0 us0Var2 = (us0) obj;
                ArrayList arrayList2 = this.f;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    us0.g(us0Var2, (vs0) arrayList2.get(i2), 0, 0);
                }
                break;
        }
        return ie1.a;
    }
}
