package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xj0 implements ck0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ int[] d;

    public /* synthetic */ xj0(int i, int i2, int[] iArr, int[] iArr2) {
        this.a = i2;
        this.b = i;
        this.c = iArr;
        this.d = iArr2;
    }

    @Override // defpackage.ck0
    public final void c(int i, int i2) {
        switch (this.a) {
            case 0:
                int i3 = this.b;
                for (int i4 = i * i3; i4 < i2 * i3; i4++) {
                    int i5 = this.c[i4];
                    int[] iArr = this.d;
                    iArr[i4] = (((i5 & 255) * 29) + ((((i5 >> 8) & 255) * 150) + (((i5 >> 16) & 255) * 77))) >> 8;
                }
                break;
            default:
                int i6 = this.b;
                for (int i7 = i * i6; i7 < i2 * i6; i7++) {
                    int i8 = this.c[i7];
                    int[] iArr2 = this.d;
                    iArr2[i7] = (((i8 & 255) * 19) + ((((i8 >> 8) & 255) * 183) + (((i8 >> 16) & 255) * 54))) >> 8;
                }
                break;
        }
    }
}
