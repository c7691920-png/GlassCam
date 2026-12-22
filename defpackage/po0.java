package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class po0 {
    public final x1 a;
    public final b8 b = new b8();
    public final OnBackInvokedCallback c;
    public boolean d;

    public po0(x1 x1Var) {
        OnBackInvokedCallback oo0Var;
        this.a = x1Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                oo0Var = new oo0(new lo0(this, 0), new lo0(this, 1), new mo0(this, 0), new mo0(this, 1));
            } else {
                final mo0 mo0Var = new mo0(this, 2);
                oo0Var = new OnBackInvokedCallback() { // from class: no0
                    public final void onBackInvoked() {
                        mo0Var.a();
                    }
                };
            }
            this.c = oo0Var;
        }
    }

    public final void a() {
        b8 b8Var = this.b;
        ListIterator listIterator = b8Var.listIterator(b8Var.a());
        if (listIterator.hasPrevious()) {
            listIterator.previous().getClass();
            throw new ClassCastException();
        }
        this.a.run();
    }
}
