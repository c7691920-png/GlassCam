package defpackage;

import android.window.BackEvent;

/* JADX INFO: loaded from: classes.dex */
public final class t8 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public t8(BackEvent backEvent) {
        g60.v(backEvent, "backEvent");
        float fC = o7.c(backEvent);
        float fD = o7.d(backEvent);
        float fA = o7.a(backEvent);
        int iB = o7.b(backEvent);
        this.a = fC;
        this.b = fD;
        this.c = fA;
        this.d = iB;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
