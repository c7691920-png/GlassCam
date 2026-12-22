package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dj extends IllegalStateException {
    public final String d;

    public dj(String str) {
        this.d = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.d;
    }
}
