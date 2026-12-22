package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;

/* JADX INFO: loaded from: classes.dex */
public final class s80 {
    public final l80 a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public boolean o;
    public boolean p;
    public int q;
    public q80 s;
    public LayoutNode$LayoutState c = LayoutNode$LayoutState.h;
    public final r80 r = new r80(this);
    public long t = hm.b(0, 0, 15);
    public final b u = new b(7, this);

    public s80(l80 l80Var) {
        this.a = l80Var;
    }

    public final un0 a() {
        return (un0) this.a.B.d;
    }

    public final void b(int i) {
        int i2 = this.n;
        this.n = i;
        if ((i2 == 0) != (i == 0)) {
            l80 l80VarS = this.a.s();
            s80 s80Var = l80VarS != null ? l80VarS.C : null;
            if (s80Var != null) {
                if (i == 0) {
                    s80Var.b(s80Var.n - 1);
                } else {
                    s80Var.b(s80Var.n + 1);
                }
            }
        }
    }

    public final void c(int i) {
        int i2 = this.q;
        this.q = i;
        if ((i2 == 0) != (i == 0)) {
            l80 l80VarS = this.a.s();
            s80 s80Var = l80VarS != null ? l80VarS.C : null;
            if (s80Var != null) {
                if (i == 0) {
                    s80Var.c(s80Var.q - 1);
                } else {
                    s80Var.c(s80Var.q + 1);
                }
            }
        }
    }

    public final void d(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.l) {
                b(this.n + 1);
            } else {
                if (z || this.l) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void e(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (z && !this.m) {
                b(this.n + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void f(boolean z) {
        if (this.p != z) {
            this.p = z;
            if (z && !this.o) {
                c(this.q + 1);
            } else {
                if (z || this.o) {
                    return;
                }
                c(this.q - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.o != z) {
            this.o = z;
            if (z && !this.p) {
                c(this.q + 1);
            } else {
                if (z || this.p) {
                    return;
                }
                c(this.q - 1);
            }
        }
    }

    public final void h() {
        r80 r80Var = this.r;
        Object obj = r80Var.s;
        l80 l80Var = this.a;
        s80 s80Var = r80Var.H;
        if ((obj != null || s80Var.a().m() != null) && r80Var.r) {
            r80Var.r = false;
            r80Var.s = s80Var.a().m();
            l80 l80VarS = l80Var.s();
            if (l80VarS != null) {
                l80.R(l80VarS, false, 7);
            }
        }
        q80 q80Var = this.s;
        if (q80Var != null) {
            Object obj2 = q80Var.x;
            s80 s80Var2 = q80Var.z;
            if (obj2 == null) {
                je0 je0VarZ0 = s80Var2.a().z0();
                g60.s(je0VarZ0);
                if (je0VarZ0.o.m() == null) {
                    return;
                }
            }
            if (q80Var.w) {
                q80Var.w = false;
                je0 je0VarZ1 = s80Var2.a().z0();
                g60.s(je0VarZ1);
                q80Var.x = je0VarZ1.o.m();
                if (g60.O(l80Var)) {
                    l80 l80VarS2 = l80Var.s();
                    if (l80VarS2 != null) {
                        l80.R(l80VarS2, false, 7);
                        return;
                    }
                    return;
                }
                l80 l80VarS3 = l80Var.s();
                if (l80VarS3 != null) {
                    l80.P(l80VarS3, false, 7);
                }
            }
        }
    }
}
