package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qa1 extends pa1 {
    public final Runnable f;

    public qa1(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(hm.M(runnable));
        sb.append(", ");
        sb.append(this.d);
        sb.append(", ");
        sb.append(this.e ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
