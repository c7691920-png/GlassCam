package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class js extends rl {
    public static final /* synthetic */ int i = 0;
    public long f;
    public boolean g;
    public b8 h;

    public void A(long j, gs gsVar) {
        rm.m.G(j, gsVar);
    }

    public abstract void B();

    public final void m(boolean z) {
        long j = this.f - (z ? 4294967296L : 1L);
        this.f = j;
        if (j <= 0 && this.g) {
            B();
        }
    }

    public final void n(ko koVar) {
        b8 b8Var = this.h;
        if (b8Var == null) {
            b8Var = new b8();
            this.h = b8Var;
        }
        b8Var.addLast(koVar);
    }

    public abstract Thread o();

    public final void w(boolean z) {
        this.f = (z ? 4294967296L : 1L) + this.f;
        if (z) {
            return;
        }
        this.g = true;
    }

    public final boolean x() {
        return this.f >= 4294967296L;
    }

    public abstract long y();

    public final boolean z() {
        b8 b8Var = this.h;
        if (b8Var == null) {
            return false;
        }
        ko koVar = (ko) (b8Var.isEmpty() ? null : b8Var.removeFirst());
        if (koVar == null) {
            return false;
        }
        koVar.run();
        return true;
    }
}
