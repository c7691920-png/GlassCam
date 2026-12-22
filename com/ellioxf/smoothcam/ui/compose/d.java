package com.ellioxf.smoothcam.ui.compose;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.at;
import defpackage.bd;
import defpackage.cd;
import defpackage.d2;
import defpackage.e20;
import defpackage.g60;
import defpackage.gm0;
import defpackage.iv0;
import defpackage.ld0;
import defpackage.mg;
import defpackage.nd0;
import defpackage.nj;
import defpackage.p51;
import defpackage.sj;
import defpackage.w4;
import defpackage.wi0;
import defpackage.wk0;
import defpackage.wq;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(cd cdVar, cd cdVar2, wq wqVar, NativeBridge nativeBridge, sj sjVar, int i) {
        int i2;
        g60.v(cdVar, "cameraStateHolder");
        g60.v(cdVar2, "galleryStateHolder");
        g60.v(wqVar, "editorHistory");
        sjVar.V(-1468940720);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(cdVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.h(cdVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.h(wqVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= sjVar.h(nativeBridge) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && sjVar.B()) {
            sjVar.P();
        } else {
            gm0 gm0VarR = wk0.r(cdVar.b, sjVar);
            gm0 gm0VarR2 = wk0.r(nd0.b, sjVar);
            gm0 gm0VarR3 = wk0.r(cdVar2.b, sjVar);
            sjVar.U(738911146);
            Object objK = sjVar.K();
            w4 w4Var = nj.a;
            d2 d2Var = d2.M;
            if (objK == w4Var) {
                objK = wk0.E(ComposeRoute.d, d2Var);
                sjVar.d0(objK);
            }
            gm0 gm0Var = (gm0) objK;
            sjVar.p(false);
            sjVar.U(738913359);
            Object objK2 = sjVar.K();
            if (objK2 == w4Var) {
                objK2 = wk0.E(new at("Custom Look", mg.a0(Float.valueOf(0.0f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f)), 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f), d2Var);
                sjVar.d0(objK2);
            }
            gm0 gm0Var2 = (gm0) objK2;
            sjVar.p(false);
            sjVar.U(738915709);
            Object objK3 = sjVar.K();
            if (objK3 == w4Var) {
                objK3 = wk0.E("auto", d2Var);
                sjVar.d0(objK3);
            }
            sjVar.p(false);
            p51.a((ld0) gm0VarR2.getValue(), Float.valueOf(((bd) gm0VarR.getValue()).u), wi0.W(1492992231, new c(cdVar, gm0VarR, nativeBridge, gm0VarR2, cdVar2, wqVar, gm0Var, (gm0) objK3, gm0Var2, gm0VarR3), sjVar), sjVar, 384);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new e20(cdVar, cdVar2, wqVar, nativeBridge, i);
        }
    }
}
