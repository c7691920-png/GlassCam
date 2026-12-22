package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class x7 implements u7 {
    @Override // defpackage.u7
    public final void b(rn rnVar, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        if (layoutDirection == LayoutDirection.d) {
            z7.b(iArr, iArr2, false);
        } else {
            z7.c(i, iArr, iArr2, true);
        }
    }

    public final String toString() {
        return "Arrangement#Start";
    }
}
