package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class uh1 {
    public static final wh1 b;
    public final wh1 a;

    static {
        nh1 lh1Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            lh1Var = new mh1();
        } else {
            lh1Var = i >= 29 ? new lh1() : new kh1();
        }
        b = lh1Var.b().a.a().a.b().a.c();
    }

    public uh1(wh1 wh1Var) {
        this.a = wh1Var;
    }

    public wh1 a() {
        return this.a;
    }

    public wh1 b() {
        return this.a;
    }

    public wh1 c() {
        return this.a;
    }

    public void d(View view) {
    }

    public po e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh1)) {
            return false;
        }
        uh1 uh1Var = (uh1) obj;
        return n() == uh1Var.n() && m() == uh1Var.m() && Objects.equals(k(), uh1Var.k()) && Objects.equals(i(), uh1Var.i()) && Objects.equals(e(), uh1Var.e());
    }

    public k50 f(int i) {
        return k50.e;
    }

    public k50 g(int i) {
        if ((i & 8) == 0) {
            return k50.e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public k50 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), k(), i(), e());
    }

    public k50 i() {
        return k50.e;
    }

    public k50 j() {
        return k();
    }

    public k50 k() {
        return k50.e;
    }

    public k50 l() {
        return k();
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i) {
        return true;
    }

    public void p(k50[] k50VarArr) {
    }

    public void q(wh1 wh1Var) {
    }

    public void r(k50 k50Var) {
    }
}
