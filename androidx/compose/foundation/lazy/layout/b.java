package androidx.compose.foundation.lazy.layout;

import android.view.View;
import defpackage.aa0;
import defpackage.ba0;
import defpackage.eu0;
import defpackage.ex;
import defpackage.ez0;
import defpackage.gm0;
import defpackage.gx;
import defpackage.h6;
import defpackage.hx;
import defpackage.i4;
import defpackage.ie1;
import defpackage.it0;
import defpackage.j5;
import defpackage.nj;
import defpackage.p90;
import defpackage.pk0;
import defpackage.q7;
import defpackage.q81;
import defpackage.qo;
import defpackage.rp;
import defpackage.s70;
import defpackage.s90;
import defpackage.sj;
import defpackage.w4;
import defpackage.wi0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends s70 implements hx {
    public final /* synthetic */ aa0 e;
    public final /* synthetic */ pk0 f;
    public final /* synthetic */ gx g;
    public final /* synthetic */ gm0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(aa0 aa0Var, pk0 pk0Var, gx gxVar, gm0 gm0Var) {
        super(3);
        this.e = aa0Var;
        this.f = pk0Var;
        this.g = gxVar;
        this.h = gm0Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        pk0 pk0VarH;
        Object obj4;
        ez0 ez0Var = (ez0) obj;
        sj sjVar = (sj) obj2;
        ((Number) obj3).intValue();
        Object objK = sjVar.K();
        w4 w4Var = nj.a;
        if (objK == w4Var) {
            objK = new p90(ez0Var, new s90(this.h, 0));
            sjVar.d0(objK);
        }
        p90 p90Var = (p90) objK;
        Object objK2 = sjVar.K();
        if (objK2 == w4Var) {
            objK2 = new q81(new q7(p90Var));
            sjVar.d0(objK2);
        }
        q81 q81Var = (q81) objK2;
        aa0 aa0Var = this.e;
        if (aa0Var != null) {
            sjVar.U(205264983);
            sjVar.U(6622915);
            it0 it0Var = eu0.a;
            if (it0Var != null) {
                sjVar.U(1213893039);
                sjVar.p(false);
                obj4 = it0Var;
            } else {
                sjVar.U(1213931944);
                View view = (View) sjVar.k(i4.f);
                boolean zF = sjVar.f(view);
                Object objK3 = sjVar.K();
                if (zF || objK3 == w4Var) {
                    objK3 = new j5(view);
                    sjVar.d0(objK3);
                }
                sjVar.p(false);
                obj4 = (j5) objK3;
            }
            sjVar.p(false);
            Object[] objArr = {aa0Var, p90Var, q81Var, obj4};
            boolean zF2 = sjVar.f(aa0Var) | sjVar.h(p90Var) | sjVar.h(q81Var) | sjVar.h(obj4);
            Object objK4 = sjVar.K();
            if (zF2 || objK4 == w4Var) {
                h6 h6Var = new h6(aa0Var, p90Var, q81Var, obj4, 2);
                sjVar.d0(h6Var);
                objK4 = h6Var;
            }
            ex exVar = (ex) objK4;
            boolean zF3 = false;
            for (Object obj5 : Arrays.copyOf(objArr, 4)) {
                zF3 |= sjVar.f(obj5);
            }
            Object objK5 = sjVar.K();
            if (zF3 || objK5 == w4Var) {
                sjVar.d0(new qo(exVar));
            }
            sjVar.p(false);
        } else {
            sjVar.U(205858881);
            sjVar.p(false);
        }
        int i = ba0.b;
        pk0 pk0Var = this.f;
        if (aa0Var != null && (pk0VarH = pk0Var.h(new TraversablePrefetchStateModifierElement(aa0Var))) != null) {
            pk0Var = pk0VarH;
        }
        boolean zF4 = sjVar.f(p90Var);
        gx gxVar = this.g;
        boolean zF5 = zF4 | sjVar.f(gxVar);
        Object objK6 = sjVar.K();
        if (zF5 || objK6 == w4Var) {
            objK6 = new rp(3, p90Var, gxVar);
            sjVar.d0(objK6);
        }
        wi0.n(q81Var, pk0Var, (gx) objK6, sjVar, 8);
        return ie1.a;
    }
}
