package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class j90 implements sk0 {
    public static final h90 f = new h90();
    public final ha0 a;
    public final fa b;
    public final boolean c;
    public final LayoutDirection d;
    public final Orientation e;

    public j90(ha0 ha0Var, fa faVar, boolean z, LayoutDirection layoutDirection, Orientation orientation) {
        this.a = ha0Var;
        this.b = faVar;
        this.c = z;
        this.d = layoutDirection;
        this.e = orientation;
    }

    @Override // defpackage.sk0
    public final cv0 getKey() {
        return g9.a;
    }

    @Override // defpackage.sk0
    public final Object getValue() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean i(g90 g90Var, int i) {
        boolean z;
        boolean zC = od1.C(i, 5) ? true : od1.C(i, 6);
        Orientation orientation = this.e;
        if (!zC) {
            if (!(od1.C(i, 3) ? true : od1.C(i, 4))) {
                if (!(od1.C(i, 1) ? true : od1.C(i, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                }
            } else if (orientation == Orientation.d) {
                z = true;
            }
            z = false;
        } else if (orientation == Orientation.e) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        if (j(i)) {
            if (g90Var.b < this.a.a() - 1) {
                return true;
            }
        } else if (g90Var.a > 0) {
            return true;
        }
        return false;
    }

    public final boolean j(int i) {
        if (!od1.C(i, 1)) {
            if (od1.C(i, 2)) {
                return true;
            }
            boolean zC = od1.C(i, 5);
            boolean z = this.c;
            if (!zC) {
                if (!od1.C(i, 6)) {
                    boolean zC2 = od1.C(i, 3);
                    LayoutDirection layoutDirection = this.d;
                    if (zC2) {
                        int iOrdinal = layoutDirection.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new ei();
                            }
                            if (!z) {
                                return true;
                            }
                        }
                    } else {
                        if (!od1.C(i, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int iOrdinal2 = layoutDirection.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new ei();
                            }
                        } else if (!z) {
                            return true;
                        }
                    }
                } else if (!z) {
                    return true;
                }
            }
            return z;
        }
        return false;
    }
}
