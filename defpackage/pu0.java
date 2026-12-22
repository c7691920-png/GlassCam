package defpackage;

import android.os.Handler;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final class pu0 implements rb0 {
    public static final pu0 l = new pu0();
    public int d;
    public int e;
    public Handler h;
    public boolean f = true;
    public boolean g = true;
    public final tb0 i = new tb0(this);
    public final x1 j = new x1(24, this);
    public final d1 k = new d1(19, this);

    @Override // defpackage.rb0
    public final tb0 a() {
        return this.i;
    }

    public final void b() {
        int i = this.e + 1;
        this.e = i;
        if (i == 1) {
            if (this.f) {
                this.i.d(Lifecycle$Event.ON_RESUME);
                this.f = false;
            } else {
                Handler handler = this.h;
                g60.s(handler);
                handler.removeCallbacks(this.j);
            }
        }
    }
}
