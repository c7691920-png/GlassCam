package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class w7 implements v7 {
    public final float d;
    public final float e;

    public w7(float f) {
        this.d = f;
        this.e = f;
    }

    @Override // defpackage.u7, defpackage.y7
    public final float a() {
        return this.e;
    }

    @Override // defpackage.u7
    public final void b(rn rnVar, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        int i2;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iH = rnVar.h(this.d);
        boolean z = layoutDirection == LayoutDirection.e;
        x7 x7Var = z7.a;
        if (z) {
            i2 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i3 = iArr[length];
                int iMin2 = Math.min(i2, i - i3);
                iArr2[length] = iMin2;
                iMin = Math.min(iH, (i - iMin2) - i3);
                i2 = iArr2[length] + i3 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i4 = 0;
            i2 = 0;
            iMin = 0;
            int i5 = 0;
            while (i4 < length2) {
                int i6 = iArr[i4];
                int iMin3 = Math.min(i2, i - i6);
                iArr2[i5] = iMin3;
                int iMin4 = Math.min(iH, (i - iMin3) - i6);
                int i7 = iArr2[i5] + i6 + iMin4;
                i4++;
                i5++;
                iMin = iMin4;
                i2 = i7;
            }
        }
        int i8 = i2 - iMin;
        if (i8 < i) {
            int iRound = Math.round((1 + (layoutDirection != LayoutDirection.d ? (-1.0f) * (-1) : -1.0f)) * ((i - i8) / 2.0f));
            int length3 = iArr2.length;
            for (int i9 = 0; i9 < length3; i9++) {
                iArr2[i9] = iArr2[i9] + iRound;
            }
        }
    }

    @Override // defpackage.y7
    public final void d(int i, ej0 ej0Var, int[] iArr, int[] iArr2) {
        b(ej0Var, i, iArr, LayoutDirection.d, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7)) {
            return false;
        }
        if (!cp.a(this.d, ((w7) obj).d)) {
            return false;
        }
        Object obj2 = u3.r;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return u3.r.hashCode() + r71.b(Float.hashCode(this.d) * 31, 31, true);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) cp.b(this.d)) + ", " + u3.r + ')';
    }
}
