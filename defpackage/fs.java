package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fs extends gs {
    public final pd f;
    public final /* synthetic */ is g;

    public fs(is isVar, long j, pd pdVar) {
        this.g = isVar;
        this.d = j;
        this.e = -1;
        this.f = pdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.D(this.g);
    }

    @Override // defpackage.gs
    public final String toString() {
        return super.toString() + this.f;
    }
}
