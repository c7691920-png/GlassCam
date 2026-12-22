package defpackage;

import com.ellioxf.smoothcam.ui.compose.SmoothCamComposeActivity;
import com.ellioxf.smoothcam.ui.compose.d;

/* JADX INFO: loaded from: classes.dex */
public final class m31 implements gx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m31(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    o31 o31Var = (o31) this.e;
                    sjVar.U(-462112240);
                    Object objK = sjVar.K();
                    w4 w4Var = nj.a;
                    if (objK == w4Var) {
                        objK = new lb(0);
                        sjVar.d0(objK);
                    }
                    sjVar.p(false);
                    vn0.c("Main Camera (1×)", o31Var.i, (cx) objK, sjVar, 390);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462108272);
                    Object objK2 = sjVar.K();
                    if (objK2 == w4Var) {
                        objK2 = new lb(0);
                        sjVar.d0(objK2);
                    }
                    sjVar.p(false);
                    vn0.c("Ultrawide Camera (0.6×)", o31Var.j, (cx) objK2, sjVar, 390);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462104432);
                    Object objK3 = sjVar.K();
                    if (objK3 == w4Var) {
                        objK3 = new lb(0);
                        sjVar.d0(objK3);
                    }
                    sjVar.p(false);
                    vn0.c("Telephoto Camera (2×/3×)", o31Var.k, (cx) objK3, sjVar, 390);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462100400);
                    Object objK4 = sjVar.K();
                    if (objK4 == w4Var) {
                        objK4 = new lb(0);
                        sjVar.d0(objK4);
                    }
                    sjVar.p(false);
                    vn0.c("Periscope Camera (5×/10×)", o31Var.l, (cx) objK4, sjVar, 390);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462096912);
                    Object objK5 = sjVar.K();
                    if (objK5 == w4Var) {
                        objK5 = new lb(0);
                        sjVar.d0(objK5);
                    }
                    sjVar.p(false);
                    vn0.c("Macro Camera", o31Var.m, (cx) objK5, sjVar, 390);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462093424);
                    Object objK6 = sjVar.K();
                    if (objK6 == w4Var) {
                        objK6 = new lb(0);
                        sjVar.d0(objK6);
                    }
                    sjVar.p(false);
                    vn0.c("Front Camera", o31Var.n, (cx) objK6, sjVar, 390);
                }
                break;
            default:
                sj sjVar2 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    SmoothCamComposeActivity smoothCamComposeActivity = (SmoothCamComposeActivity) this.e;
                    d.a(smoothCamComposeActivity.w, smoothCamComposeActivity.x, smoothCamComposeActivity.y, smoothCamComposeActivity.v, sjVar2, 0);
                }
                break;
        }
        return ie1.a;
    }
}
