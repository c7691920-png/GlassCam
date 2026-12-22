package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class au0 {
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public int a(int i) {
        int i2 = this.a + 1;
        int[] iArr = (int[]) this.c;
        int length = iArr.length;
        if (i2 > length) {
            int i3 = length * 2;
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            j8.Z(0, 0, 14, iArr, iArr2);
            j8.Z(0, 0, 14, (int[]) this.d, iArr3);
            this.c = iArr2;
            this.d = iArr3;
        }
        int i4 = this.a;
        this.a = i4 + 1;
        int length2 = ((int[]) this.e).length;
        if (this.b >= length2) {
            int i5 = length2 * 2;
            int[] iArr4 = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int i7 = i6 + 1;
                iArr4[i6] = i7;
                i6 = i7;
            }
            j8.Z(0, 0, 14, (int[]) this.e, iArr4);
            this.e = iArr4;
        }
        int i8 = this.b;
        int[] iArr5 = (int[]) this.e;
        this.b = iArr5[i8];
        int[] iArr6 = (int[]) this.c;
        iArr6[i4] = i;
        ((int[]) this.d)[i4] = i8;
        iArr5[i8] = i4;
        int i9 = iArr6[i4];
        while (i4 > 0) {
            int i10 = ((i4 + 1) >> 1) - 1;
            if (iArr6[i10] <= i9) {
                break;
            }
            b(i10, i4);
            i4 = i10;
        }
        return i8;
    }

    public void b(int i, int i2) {
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.d;
        int[] iArr3 = (int[]) this.e;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = iArr2[i];
        iArr2[i] = iArr2[i2];
        iArr2[i2] = i4;
        iArr3[iArr2[i]] = i;
        iArr3[iArr2[i2]] = i2;
    }
}
