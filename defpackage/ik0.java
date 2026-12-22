package defpackage;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class ik0 {
    public final SparseArray a;
    public ud1 b;

    public ik0(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(ud1 ud1Var, int i, int i2) {
        int iA = ud1Var.a(i);
        SparseArray sparseArray = this.a;
        ik0 ik0Var = sparseArray == null ? null : (ik0) sparseArray.get(iA);
        if (ik0Var == null) {
            ik0Var = new ik0(1);
            sparseArray.put(ud1Var.a(i), ik0Var);
        }
        if (i2 > i) {
            ik0Var.a(ud1Var, i + 1, i2);
        } else {
            ik0Var.b = ud1Var;
        }
    }
}
