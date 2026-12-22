package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class wh1 {
    public static final wh1 b;
    public final uh1 a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = th1.q;
        } else {
            b = uh1.b;
        }
    }

    public wh1(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new th1(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new rh1(this, windowInsets);
        } else if (i >= 28) {
            this.a = new qh1(this, windowInsets);
        } else {
            this.a = new ph1(this, windowInsets);
        }
    }

    public static wh1 b(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        wh1 wh1Var = new wh1(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = vf1.a;
            wh1 wh1VarA = of1.a(view);
            uh1 uh1Var = wh1Var.a;
            uh1Var.q(wh1VarA);
            uh1Var.d(view.getRootView());
        }
        return wh1Var;
    }

    public final WindowInsets a() {
        uh1 uh1Var = this.a;
        if (uh1Var instanceof oh1) {
            return ((oh1) uh1Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wh1)) {
            return false;
        }
        return Objects.equals(this.a, ((wh1) obj).a);
    }

    public final int hashCode() {
        uh1 uh1Var = this.a;
        if (uh1Var == null) {
            return 0;
        }
        return uh1Var.hashCode();
    }

    public wh1() {
        this.a = new uh1(this);
    }
}
