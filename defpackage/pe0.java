package defpackage;

import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class pe0 implements ze1 {
    public int d;
    public final int e;
    public final Object f;

    public pe0(byte[] bArr, int i, int i2) {
        this.f = bArr;
        this.d = i;
        this.e = i + i2;
    }

    public boolean[] c(int i) {
        boolean[] zArr = new boolean[i];
        int i2 = 0;
        int iD = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (i2 == 0) {
                iD = d();
                i2 = 128;
            }
            zArr[i3] = (iD & i2) != 0;
            i2 >>>= 1;
        }
        return zArr;
    }

    public int d() {
        int i = this.d;
        if (i >= this.e) {
            throw new EOFException("7z unexpected EOF");
        }
        this.d = i + 1;
        return ((byte[]) this.f)[i] & 255;
    }

    public byte[] e(int i) throws EOFException {
        if (i >= 0) {
            int i2 = this.d;
            if (i2 + i <= this.e) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange((byte[]) this.f, i2, i2 + i);
                this.d += i;
                return bArrCopyOfRange;
            }
        }
        throw new EOFException("7z readBytes OOB");
    }

    public long f() {
        int iD = d();
        int i = 128;
        long jD = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            if ((iD & i) == 0) {
                return (((long) (iD & (i - 1))) << (i2 * 8)) | jD;
            }
            jD |= ((long) d()) << (i2 * 8);
            i >>>= 1;
        }
        return jD;
    }

    @Override // defpackage.ye1
    public h7 g(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return ((mw) this.f).g(j, h7Var, h7Var2, h7Var3);
    }

    @Override // defpackage.ze1
    public int h() {
        return this.d;
    }

    @Override // defpackage.ye1
    public h7 i(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return ((mw) this.f).i(j, h7Var, h7Var2, h7Var3);
    }

    public void k(long j) {
        if (j >= 0) {
            int i = this.d;
            if (((long) i) + j <= this.e) {
                this.d = i + ((int) j);
                return;
            }
        }
        throw new EOFException("7z skip OOB");
    }

    @Override // defpackage.ze1
    public int n() {
        return this.e;
    }

    public pe0(int i, int i2, qq qqVar) {
        this.d = i;
        this.e = i2;
        this.f = new mw(new ru(i, i2, qqVar));
    }
}
