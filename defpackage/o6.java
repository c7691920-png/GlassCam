package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o6 implements cj0 {
    public final w6 a;
    public boolean b;

    public o6(w6 w6Var) {
        this.a = w6Var;
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((zi0) list.get(i)).b(j));
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i2 = ((vs0) obj).d;
            int iZ = mg.Z(arrayList);
            if (1 <= iZ) {
                int i3 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i3);
                    int i4 = ((vs0) obj3).d;
                    if (i2 < i4) {
                        obj = obj3;
                        i2 = i4;
                    }
                    if (i3 == iZ) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            obj = null;
        }
        vs0 vs0Var = (vs0) obj;
        int i5 = vs0Var != null ? vs0Var.d : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i6 = ((vs0) obj2).e;
            int iZ2 = mg.Z(arrayList);
            if (1 <= iZ2) {
                int i7 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i7);
                    int i8 = ((vs0) obj4).e;
                    if (i6 < i8) {
                        obj2 = obj4;
                        i6 = i8;
                    }
                    if (i7 == iZ2) {
                        break;
                    }
                    i7++;
                }
            }
        }
        vs0 vs0Var2 = (vs0) obj2;
        int i9 = vs0Var2 != null ? vs0Var2.e : 0;
        boolean z = ej0Var.z();
        w6 w6Var = this.a;
        if (z) {
            this.b = true;
            w6Var.a.setValue(new z50(wi0.l(i5, i9)));
        } else if (!this.b) {
            w6Var.a.setValue(new z50(wi0.l(i5, i9)));
        }
        return ej0Var.D(i5, i9, rr.d, new n6(0, arrayList));
    }

    @Override // defpackage.cj0
    public final int c(e60 e60Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((zi0) list.get(0)).c(i));
            int iZ = mg.Z(list);
            int i2 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((zi0) list.get(i2)).c(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iZ) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.cj0
    public final int d(e60 e60Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((zi0) list.get(0)).K(i));
            int iZ = mg.Z(list);
            int i2 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((zi0) list.get(i2)).K(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iZ) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.cj0
    public final int g(e60 e60Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((zi0) list.get(0)).H(i));
            int iZ = mg.Z(list);
            int i2 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((zi0) list.get(i2)).H(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iZ) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.cj0
    public final int h(e60 e60Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((zi0) list.get(0)).y(i));
            int iZ = mg.Z(list);
            int i2 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((zi0) list.get(i2)).y(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iZ) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
