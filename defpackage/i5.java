package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i5 {
    public final long a;

    public i5(long j) {
        this.a = j;
    }

    public final long a() {
        return Math.max(0L, this.a - System.nanoTime());
    }
}
