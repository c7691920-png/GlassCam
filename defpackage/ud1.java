package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ud1 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final mw b;
    public volatile int c = 0;

    public ud1(mw mwVar, int i) {
        this.b = mwVar;
        this.a = i;
    }

    public final int a(int i) {
        gk0 gk0VarC = c();
        int iA = gk0VarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = gk0VarC.b;
        int i2 = iA + gk0VarC.a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final int b() {
        gk0 gk0VarC = c();
        int iA = gk0VarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + gk0VarC.a;
        return gk0VarC.b.getInt(gk0VarC.b.getInt(i) + i);
    }

    public final gk0 c() {
        ThreadLocal threadLocal = d;
        gk0 gk0Var = (gk0) threadLocal.get();
        if (gk0Var == null) {
            gk0Var = new gk0();
            threadLocal.set(gk0Var);
        }
        hk0 hk0Var = (hk0) this.b.e;
        int iA = hk0Var.a(6);
        if (iA != 0) {
            int i = iA + hk0Var.a;
            int i2 = (this.a * 4) + hk0Var.b.getInt(i) + i + 4;
            int i3 = hk0Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = hk0Var.b;
            gk0Var.b = byteBuffer;
            if (byteBuffer != null) {
                gk0Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                gk0Var.c = i4;
                gk0Var.d = gk0Var.b.getShort(i4);
            } else {
                gk0Var.a = 0;
                gk0Var.c = 0;
                gk0Var.d = 0;
            }
        }
        return gk0Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        gk0 gk0VarC = c();
        int iA = gk0VarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? gk0VarC.b.getInt(iA + gk0VarC.a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i = 0; i < iB; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
