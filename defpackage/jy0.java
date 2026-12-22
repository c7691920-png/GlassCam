package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jy0 extends j80 {
    public static final jy0 c = new jy0("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jy0(String str, int i) {
        super(str);
        this.b = i;
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        switch (this.b) {
            case 0:
                boolean zIsEmpty = list.isEmpty();
                rr rrVar = rr.d;
                if (zIsEmpty) {
                    return ej0Var.D(rk.j(j), rk.i(j), rrVar, ra0.u);
                }
                if (list.size() == 1) {
                    vs0 vs0VarB = ((zi0) list.get(0)).b(j);
                    return ej0Var.D(hm.z(j, vs0VarB.d), hm.y(j, vs0VarB.e), rrVar, new u6(vs0VarB, 4));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((zi0) list.get(i)).b(j));
                }
                int size2 = arrayList.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    vs0 vs0Var = (vs0) arrayList.get(i2);
                    iMax = Math.max(vs0Var.d, iMax);
                    iMax2 = Math.max(vs0Var.e, iMax2);
                }
                return ej0Var.D(hm.z(j, iMax), hm.y(j, iMax2), rrVar, new n6(1, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
