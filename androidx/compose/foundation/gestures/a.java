package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import defpackage.h11;
import defpackage.ho;
import defpackage.il;
import defpackage.io0;
import defpackage.k2;
import defpackage.oa;
import defpackage.ol0;
import defpackage.p11;
import defpackage.pk0;
import defpackage.s01;
import defpackage.t01;
import defpackage.tq0;
import defpackage.u01;
import defpackage.um;
import defpackage.v01;
import defpackage.xv0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final s01 a = new s01();
    public static final ho b = new ho(1);
    public static final t01 c = new t01();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p11 p11Var, long j, il ilVar) {
        u01 u01Var;
        xv0 xv0Var;
        if (ilVar instanceof u01) {
            u01Var = (u01) ilVar;
            int i = u01Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                u01Var.j = i - Integer.MIN_VALUE;
            } else {
                u01Var = new u01(ilVar);
            }
        } else {
            u01Var = new u01(ilVar);
        }
        Object obj = u01Var.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = u01Var.j;
        if (i2 == 0) {
            k2.B(obj);
            xv0Var = new xv0();
            MutatePriority mutatePriority = MutatePriority.d;
            v01 v01Var = new v01(p11Var, j, xv0Var, null);
            u01Var.g = p11Var;
            u01Var.h = xv0Var;
            u01Var.j = 1;
            if (p11Var.e(mutatePriority, v01Var, u01Var) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xv0 xv0Var2 = u01Var.h;
            p11 p11Var2 = u01Var.g;
            k2.B(obj);
            xv0Var = xv0Var2;
            p11Var = p11Var2;
        }
        return new io0(p11Var.g(xv0Var.d));
    }

    public static final pk0 b(pk0 pk0Var, h11 h11Var, Orientation orientation, tq0 tq0Var, boolean z, boolean z2, um umVar, ol0 ol0Var, oa oaVar) {
        return pk0Var.h(new ScrollableElement(oaVar, umVar, ol0Var, tq0Var, h11Var, orientation, z, z2));
    }
}
