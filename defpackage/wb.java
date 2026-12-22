package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wb implements hx {
    public final /* synthetic */ bd d;
    public final /* synthetic */ nb e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ gm0 h;

    public wb(bd bdVar, nb nbVar, Context context, boolean z, gm0 gm0Var) {
        this.d = bdVar;
        this.e = nbVar;
        this.f = context;
        this.g = z;
        this.h = gm0Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        sj sjVar = (sj) obj2;
        int iIntValue = ((Number) obj3).intValue();
        g60.v((a) obj, "$this$LiquidGlassSurface");
        if ((iIntValue & 17) == 16 && sjVar.B()) {
            sjVar.P();
        } else {
            float f = 10;
            pk0 pk0VarB = b.b(mk0.a, f, 6);
            i9 i9Var = d2.o;
            x7 x7Var = z7.a;
            sy0 sy0VarA = ry0.a(new w7(f), i9Var, sjVar, 54);
            int i = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, pk0VarB);
            lj.b.getClass();
            ck ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, sy0VarA);
            wk0.H(sjVar, kj.d, zr0VarM);
            u3 u3Var = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i))) {
                z1.s(i, sjVar, i, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ);
            bd bdVar = this.d;
            boolean z = bdVar.l != CameraUiStateHolder$StabilizationMode.d;
            String str = z ? "EIS" : "EIS·0";
            nb nbVar = this.e;
            od1.q(str, z, nbVar.f, sjVar, 0);
            List list = o51.a;
            Context context = this.f;
            od1.q(o51.b(context, "lut", "LUT"), bdVar.n.length() > 0, nbVar.g, sjVar, 0);
            od1.q(o51.b(context, "log_title", "LOG"), this.g, nbVar.h, sjVar, 0);
            gm0 gm0Var = this.h;
            boolean zBooleanValue = ((Boolean) gm0Var.getValue()).booleanValue();
            sjVar.U(-1524426540);
            Object objK = sjVar.K();
            if (objK == nj.a) {
                objK = new qb(gm0Var, 3);
                sjVar.d0(objK);
            }
            sjVar.p(false);
            od1.q("⋮⋮", zBooleanValue, (cx) objK, sjVar, 390);
            sjVar.p(true);
        }
        return ie1.a;
    }
}
