package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i21 {
    public final String a;
    public final gx b;
    public boolean c;

    public i21(String str, gx gxVar) {
        this.a = str;
        this.b = gxVar;
    }

    public final void a(x11 x11Var, Object obj) {
        x11Var.c(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ i21(String str) {
        this(str, wz0.H);
    }

    public i21(String str, boolean z, gx gxVar) {
        this(str, gxVar);
        this.c = z;
    }
}
