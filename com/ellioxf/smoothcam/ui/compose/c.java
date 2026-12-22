package com.ellioxf.smoothcam.ui.compose;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$CameraMode;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.at;
import defpackage.bd;
import defpackage.cd;
import defpackage.cx;
import defpackage.ed;
import defpackage.ei;
import defpackage.ex;
import defpackage.f60;
import defpackage.g60;
import defpackage.gm0;
import defpackage.gx;
import defpackage.hm;
import defpackage.hx;
import defpackage.ie1;
import defpackage.jd0;
import defpackage.l;
import defpackage.l20;
import defpackage.ld0;
import defpackage.nb;
import defpackage.nj;
import defpackage.o31;
import defpackage.od;
import defpackage.od1;
import defpackage.rb;
import defpackage.sj;
import defpackage.u21;
import defpackage.vn0;
import defpackage.w4;
import defpackage.wi0;
import defpackage.wm0;
import defpackage.wq;
import defpackage.wy0;
import defpackage.xa;
import defpackage.xq;
import defpackage.z21;

/* JADX INFO: loaded from: classes.dex */
public final class c implements gx {
    public final /* synthetic */ cd d;
    public final /* synthetic */ gm0 e;
    public final /* synthetic */ NativeBridge f;
    public final /* synthetic */ gm0 g;
    public final /* synthetic */ cd h;
    public final /* synthetic */ wq i;
    public final /* synthetic */ gm0 j;
    public final /* synthetic */ gm0 k;
    public final /* synthetic */ gm0 l;
    public final /* synthetic */ gm0 m;

    public c(cd cdVar, gm0 gm0Var, NativeBridge nativeBridge, gm0 gm0Var2, cd cdVar2, wq wqVar, gm0 gm0Var3, gm0 gm0Var4, gm0 gm0Var5, gm0 gm0Var6) {
        this.d = cdVar;
        this.e = gm0Var;
        this.f = nativeBridge;
        this.g = gm0Var2;
        this.h = cdVar2;
        this.i = wqVar;
        this.j = gm0Var3;
        this.k = gm0Var4;
        this.l = gm0Var5;
        this.m = gm0Var6;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        sj sjVar = (sj) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
            sjVar.P();
        } else {
            final gm0 gm0Var = this.j;
            int iOrdinal = ((ComposeRoute) gm0Var.getValue()).ordinal();
            w4 w4Var = nj.a;
            gm0 gm0Var2 = this.e;
            NativeBridge nativeBridge = this.f;
            final cd cdVar = this.d;
            if (iOrdinal == 0) {
                sjVar.U(-1082037482);
                bd bdVar = (bd) gm0Var2.getValue();
                sjVar.U(-1082034275);
                boolean zH = sjVar.h(cdVar);
                Object objK = sjVar.K();
                if (zH || objK == w4Var) {
                    final int i = 0;
                    objK = new ex() { // from class: j51
                        @Override // defpackage.ex
                        public final Object g(Object obj3) {
                            Object value;
                            bd bdVar2;
                            switch (i) {
                                case 0:
                                    CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode = (CameraUiStateHolder$CameraMode) obj3;
                                    g60.v(cameraUiStateHolder$CameraMode, "it");
                                    cd cdVar2 = cdVar;
                                    cdVar2.getClass();
                                    while (true) {
                                        p71 p71Var = cdVar2.a;
                                        Object value2 = p71Var.getValue();
                                        cd cdVar3 = cdVar2;
                                        if (!p71Var.i(value2, bd.a((bd) value2, cameraUiStateHolder$CameraMode, null, false, 0.0f, 0.0f, 0.0f, false, 0L, 0, null, null, null, 0.0f, 0.0f, false, 0, 0, false, false, false, 134217726))) {
                                            cdVar2 = cdVar3;
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    float fFloatValue = ((Float) obj3).floatValue();
                                    p71 p71Var2 = cdVar.a;
                                    do {
                                        value = p71Var2.getValue();
                                        bdVar2 = (bd) value;
                                    } while (!p71Var2.i(value, bd.a(bdVar2, null, null, false, vn0.m(fFloatValue, bdVar2.e, bdVar2.f), 0.0f, 0.0f, false, 0L, 0, null, null, null, 0.0f, 0.0f, false, 0, 0, false, false, false, 134217719)));
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK);
                }
                ex exVar = (ex) objK;
                sjVar.p(false);
                sjVar.U(-1082031875);
                boolean zH2 = sjVar.h(cdVar);
                Object objK2 = sjVar.K();
                if (zH2 || objK2 == w4Var) {
                    final int i2 = 1;
                    objK2 = new ex() { // from class: j51
                        @Override // defpackage.ex
                        public final Object g(Object obj3) {
                            Object value;
                            bd bdVar2;
                            switch (i2) {
                                case 0:
                                    CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode = (CameraUiStateHolder$CameraMode) obj3;
                                    g60.v(cameraUiStateHolder$CameraMode, "it");
                                    cd cdVar2 = cdVar;
                                    cdVar2.getClass();
                                    while (true) {
                                        p71 p71Var = cdVar2.a;
                                        Object value2 = p71Var.getValue();
                                        cd cdVar3 = cdVar2;
                                        if (!p71Var.i(value2, bd.a((bd) value2, cameraUiStateHolder$CameraMode, null, false, 0.0f, 0.0f, 0.0f, false, 0L, 0, null, null, null, 0.0f, 0.0f, false, 0, 0, false, false, false, 134217726))) {
                                            cdVar2 = cdVar3;
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    float fFloatValue = ((Float) obj3).floatValue();
                                    p71 p71Var2 = cdVar.a;
                                    do {
                                        value = p71Var2.getValue();
                                        bdVar2 = (bd) value;
                                    } while (!p71Var2.i(value, bd.a(bdVar2, null, null, false, vn0.m(fFloatValue, bdVar2.e, bdVar2.f), 0.0f, 0.0f, false, 0L, 0, null, null, null, 0.0f, 0.0f, false, 0, 0, false, false, false, 134217719)));
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK2);
                }
                ex exVar2 = (ex) objK2;
                sjVar.p(false);
                sjVar.U(-1082028852);
                boolean zF = sjVar.f(gm0Var2) | sjVar.h(cdVar);
                Object objK3 = sjVar.K();
                if (zF || objK3 == w4Var) {
                    objK3 = new rb(6, cdVar, gm0Var2);
                    sjVar.d0(objK3);
                }
                cx cxVar = (cx) objK3;
                sjVar.p(false);
                sjVar.U(-1082014119);
                Object objK4 = sjVar.K();
                if (objK4 == w4Var) {
                    final int i3 = 2;
                    objK4 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i3) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                }
                cx cxVar2 = (cx) objK4;
                sjVar.p(false);
                sjVar.U(-1082011846);
                Object objK5 = sjVar.K();
                if (objK5 == w4Var) {
                    final int i4 = 3;
                    objK5 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i4) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK5);
                }
                cx cxVar3 = (cx) objK5;
                sjVar.p(false);
                sjVar.U(-1082009310);
                Object objK6 = sjVar.K();
                if (objK6 == w4Var) {
                    final int i5 = 4;
                    objK6 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i5) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK6);
                }
                cx cxVar4 = (cx) objK6;
                sjVar.p(false);
                sjVar.U(-1082006727);
                boolean zH3 = sjVar.h(nativeBridge);
                Object objK7 = sjVar.K();
                if (zH3 || objK7 == w4Var) {
                    objK7 = new od(2, nativeBridge);
                    sjVar.d0(objK7);
                }
                hx hxVar = (hx) objK7;
                sjVar.p(false);
                sjVar.U(-1082003323);
                boolean zH4 = sjVar.h(nativeBridge);
                Object objK8 = sjVar.K();
                if (zH4 || objK8 == w4Var) {
                    objK8 = new u21(1, nativeBridge);
                    sjVar.d0(objK8);
                }
                sjVar.p(false);
                od1.j(bdVar, null, null, false, false, null, null, new nb(exVar, exVar2, cxVar, cxVar2, cxVar3, cxVar4, hxVar, (cx) objK8, 2012), sjVar, 0);
                sjVar.p(false);
            } else if (iOrdinal == 1) {
                sjVar.U(-1081997175);
                bd bdVar2 = (bd) gm0Var2.getValue();
                gm0 gm0Var3 = this.g;
                ld0 ld0Var = (ld0) gm0Var3.getValue();
                gm0 gm0Var4 = this.k;
                String str = (String) gm0Var4.getValue();
                sjVar.U(-1081992011);
                boolean zF2 = sjVar.f(nativeBridge);
                Object objK9 = sjVar.K();
                if (zF2 || objK9 == w4Var) {
                    objK9 = nativeBridge != null ? nativeBridge.queryCapabilities() : null;
                    sjVar.d0(objK9);
                }
                sjVar.p(false);
                o31 o31Var = new o31(bdVar2, ld0Var, str, (wm0) objK9);
                sjVar.U(-1081987016);
                Object objK10 = sjVar.K();
                if (objK10 == w4Var) {
                    final int i6 = 5;
                    objK10 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i6) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK10);
                }
                cx cxVar5 = (cx) objK10;
                sjVar.p(false);
                sjVar.U(-1081984070);
                boolean zH5 = sjVar.h(cdVar) | sjVar.f(gm0Var2);
                Object objK11 = sjVar.K();
                if (zH5 || objK11 == w4Var) {
                    objK11 = new ed(5, cdVar, gm0Var2);
                    sjVar.d0(objK11);
                }
                ex exVar3 = (ex) objK11;
                sjVar.p(false);
                sjVar.U(-1081962365);
                boolean zF3 = sjVar.f(gm0Var3);
                Object objK12 = sjVar.K();
                if (zF3 || objK12 == w4Var) {
                    objK12 = new jd0(gm0Var3, 1);
                    sjVar.d0(objK12);
                }
                ex exVar4 = (ex) objK12;
                sjVar.p(false);
                sjVar.U(-1081947300);
                boolean zH6 = sjVar.h(cdVar) | sjVar.f(gm0Var2);
                Object objK13 = sjVar.K();
                if (zH6 || objK13 == w4Var) {
                    objK13 = new xa(2, cdVar, gm0Var2);
                    sjVar.d0(objK13);
                }
                hx hxVar2 = (hx) objK13;
                sjVar.p(false);
                sjVar.U(-1081928784);
                boolean zH7 = sjVar.h(cdVar);
                Object objK14 = sjVar.K();
                if (zH7 || objK14 == w4Var) {
                    objK14 = new wy0(1, cdVar);
                    sjVar.d0(objK14);
                }
                gx gxVar = (gx) objK14;
                sjVar.p(false);
                sjVar.U(-1081925686);
                Object objK15 = sjVar.K();
                if (objK15 == w4Var) {
                    objK15 = new jd0(gm0Var4, 2);
                    sjVar.d0(objK15);
                }
                ex exVar5 = (ex) objK15;
                sjVar.p(false);
                sjVar.U(-1081923646);
                Object objK16 = sjVar.K();
                if (objK16 == w4Var) {
                    final int i7 = 6;
                    objK16 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i7) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK16);
                }
                sjVar.p(false);
                vn0.e(o31Var, new z21(cxVar5, exVar3, exVar4, hxVar2, gxVar, exVar5, (cx) objK16, 288), sjVar, 0);
                sjVar.p(false);
            } else if (iOrdinal == 2) {
                sjVar.U(-1081919601);
                gm0 gm0Var5 = this.l;
                at atVar = (at) gm0Var5.getValue();
                sjVar.U(-1081916886);
                Object objK17 = sjVar.K();
                if (objK17 == w4Var) {
                    objK17 = new jd0(gm0Var5, 3);
                    sjVar.d0(objK17);
                }
                ex exVar6 = (ex) objK17;
                sjVar.p(false);
                sjVar.U(-1081915462);
                Object objK18 = sjVar.K();
                if (objK18 == w4Var) {
                    final int i8 = 7;
                    objK18 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i8) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK18);
                }
                sjVar.p(false);
                f60.d(atVar, exVar6, null, null, (cx) objK18, sjVar, 24624);
                sjVar.p(false);
            } else if (iOrdinal == 3) {
                sjVar.U(-1081912470);
                l20 l20Var = (l20) this.m.getValue();
                sjVar.U(-1081909792);
                cd cdVar2 = this.h;
                boolean zH8 = sjVar.h(cdVar2);
                Object objK19 = sjVar.K();
                if (zH8 || objK19 == w4Var) {
                    objK19 = new l(3, cdVar2);
                    sjVar.d0(objK19);
                }
                ex exVar7 = (ex) objK19;
                sjVar.p(false);
                sjVar.U(-1081907552);
                Object objK20 = sjVar.K();
                if (objK20 == w4Var) {
                    final int i9 = 1;
                    objK20 = new ex() { // from class: com.ellioxf.smoothcam.ui.compose.b
                        @Override // defpackage.ex
                        public final Object g(Object obj3) {
                            switch (i9) {
                                case 0:
                                    g60.v((xq) obj3, "it");
                                    gm0Var.setValue(ComposeRoute.g);
                                    return ie1.a;
                                default:
                                    if (obj3 != null) {
                                        throw new ClassCastException();
                                    }
                                    g60.v(null, "it");
                                    gm0Var.setValue(ComposeRoute.h);
                                    return ie1.a;
                            }
                        }
                    };
                    sjVar.d0(objK20);
                }
                ex exVar8 = (ex) objK20;
                sjVar.p(false);
                sjVar.U(-1081905448);
                Object objK21 = sjVar.K();
                if (objK21 == w4Var) {
                    final int i10 = 0;
                    objK21 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i10) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK21);
                }
                sjVar.p(false);
                hm.c(l20Var, null, exVar7, null, exVar8, (cx) objK21, sjVar, 221184);
                sjVar.p(false);
            } else {
                if (iOrdinal != 4) {
                    sjVar.U(-1082035755);
                    sjVar.p(false);
                    throw new ei();
                }
                sjVar.U(-1081902372);
                sjVar.U(-1081899751);
                Object objK22 = sjVar.K();
                if (objK22 == w4Var) {
                    final int i11 = 0;
                    objK22 = new ex() { // from class: com.ellioxf.smoothcam.ui.compose.b
                        @Override // defpackage.ex
                        public final Object g(Object obj3) {
                            switch (i11) {
                                case 0:
                                    g60.v((xq) obj3, "it");
                                    gm0Var.setValue(ComposeRoute.g);
                                    return ie1.a;
                                default:
                                    if (obj3 != null) {
                                        throw new ClassCastException();
                                    }
                                    g60.v(null, "it");
                                    gm0Var.setValue(ComposeRoute.h);
                                    return ie1.a;
                            }
                        }
                    };
                    sjVar.d0(objK22);
                }
                ex exVar9 = (ex) objK22;
                sjVar.p(false);
                sjVar.U(-1081897799);
                Object objK23 = sjVar.K();
                if (objK23 == w4Var) {
                    final int i12 = 1;
                    objK23 = new cx() { // from class: com.ellioxf.smoothcam.ui.compose.a
                        @Override // defpackage.cx
                        public final Object a() {
                            switch (i12) {
                                case 0:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 1:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case 2:
                                    gm0Var.setValue(ComposeRoute.g);
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                                case 4:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                case 5:
                                    gm0Var.setValue(ComposeRoute.d);
                                    break;
                                case 6:
                                    gm0Var.setValue(ComposeRoute.f);
                                    break;
                                default:
                                    gm0Var.setValue(ComposeRoute.e);
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK23);
                }
                sjVar.p(false);
                wi0.i(this.i, null, exVar9, (cx) objK23, sjVar, 3456);
                sjVar.p(false);
            }
        }
        return ie1.a;
    }
}
