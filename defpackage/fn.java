package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fn extends e01 {
    public static final fn g;

    static {
        int i = ra1.c;
        int i2 = ra1.d;
        long j = ra1.e;
        String str = ra1.a;
        fn fnVar = new fn();
        fnVar.f = new vl(i, i2, j, str);
        g = fnVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.rl
    public final String toString() {
        return "Dispatchers.Default";
    }
}
