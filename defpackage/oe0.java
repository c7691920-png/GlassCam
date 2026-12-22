package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class oe0 {
    public final byte[] a;
    public int b;
    public final int c;
    public int d;
    public int e;

    public oe0(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i + i2;
    }

    public final int a(short[] sArr, int i) {
        int i2 = sArr[i] & 65535;
        int i3 = this.d;
        int i4 = (i3 >>> 11) * i2;
        int i5 = this.e;
        if ((i5 ^ Integer.MIN_VALUE) < (Integer.MIN_VALUE ^ i4)) {
            this.d = i4;
            sArr[i] = (short) (i2 + ((2048 - i2) >>> 5));
            d();
            return 0;
        }
        this.d = i3 - i4;
        this.e = i5 - i4;
        sArr[i] = (short) (i2 - (i2 >>> 5));
        d();
        return 1;
    }

    public final int b(short[] sArr, int i) {
        int iA = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iA = a(sArr, iA) | (iA << 1);
        }
        return iA - (1 << i);
    }

    public final void c() throws IOException {
        int i = this.b;
        if (i + 5 > this.c) {
            throw new EOFException("LZMA range header truncated");
        }
        int i2 = i + 1;
        this.b = i2;
        byte[] bArr = this.a;
        if (bArr[i] != 0) {
            throw new IOException("Invalid LZMA range init byte");
        }
        this.e = ((bArr[i2] & 255) << 24) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 8) | (bArr[i + 4] & 255);
        this.b = i + 5;
        this.d = -1;
    }

    public final void d() {
        int i;
        int i2 = this.d;
        if (((-16777216) & i2) == 0) {
            this.d = i2 << 8;
            int i3 = this.e << 8;
            int i4 = this.b;
            if (i4 < this.c) {
                this.b = i4 + 1;
                i = this.a[i4] & 255;
            } else {
                i = 0;
            }
            this.e = i3 | i;
        }
    }
}
