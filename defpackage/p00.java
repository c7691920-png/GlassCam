package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p00 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ c20 e;
    public final /* synthetic */ int f;

    public /* synthetic */ p00(c20 c20Var, int i, int i2) {
        this.d = i2;
        this.e = c20Var;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                c20 c20Var = this.e;
                c20Var.x();
                c20Var.p.f = this.f;
                c20Var.v();
                c20Var.B();
                c20Var.W();
                break;
            case 1:
                c20 c20Var2 = this.e;
                c20Var2.t = this.f;
                c20Var2.B();
                c20Var2.W();
                break;
            case 2:
                c20 c20Var3 = this.e;
                c20Var3.u = this.f;
                c20Var3.B();
                c20Var3.W();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                c20 c20Var4 = this.e;
                c20Var4.s = this.f;
                c20Var4.w = false;
                c20Var4.R0.setVisibility(8);
                c20Var4.B();
                c20Var4.E();
                c20Var4.W();
                c20Var4.v();
                break;
            case 4:
                c20 c20Var5 = this.e;
                c20Var5.g.post(new p00(c20Var5, this.f, 5));
                break;
            case 5:
                c20 c20Var6 = this.e;
                if (this.f == c20Var6.b0 && c20Var6.A) {
                    c20Var6.i0 = false;
                    c20Var6.g.removeCallbacks(c20Var6.r1);
                    c20Var6.V();
                    c20Var6.L(c20Var6.p.s);
                    break;
                }
                break;
            default:
                c20 c20Var7 = this.e;
                if (this.f == c20Var7.b0) {
                    c20Var7.h0 = false;
                    c20Var7.i0 = false;
                    c20Var7.j0 = false;
                    c20Var7.V();
                    w10 w10Var = c20Var7.m0;
                    if (w10Var != null) {
                        w10Var.invalidate();
                    }
                    break;
                }
                break;
        }
    }
}
