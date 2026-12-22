package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fo extends RuntimeException {
    public final transient pl d;

    public fo(pl plVar) {
        this.d = plVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.d.toString();
    }
}
