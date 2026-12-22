package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class rp extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rp(int i, Object obj, Object obj2) {
        super(2);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                long j = ((io0) obj2).a;
                en0.c((df1) this.f, (ot0) obj);
                ab abVar = ((zp) this.g).w;
                if (abVar != null) {
                    abVar.n(new jp(j));
                }
                return ie1.a;
            case 1:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    Boolean bool = (Boolean) ((t80) this.f).f.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    sjVar.W(bool);
                    boolean zG = sjVar.g(zBooleanValue);
                    sjVar.U(-869707859);
                    if (zBooleanValue) {
                        ((gx) this.g).f(sjVar, 0);
                    } else {
                        if (!(sjVar.k == 0)) {
                            hm.v("No nodes can be emitted before calling dactivateToEndGroup");
                            throw null;
                        }
                        if (!sjVar.O) {
                            if (zG) {
                                e51 e51Var = sjVar.F;
                                int i = e51Var.g;
                                int i2 = e51Var.h;
                                oj ojVar = sjVar.L;
                                ojVar.getClass();
                                ojVar.d(false);
                                je jeVar = ojVar.b;
                                jeVar.getClass();
                                jeVar.a.u(mp0.c);
                                hm.k(sjVar.r, i, i2);
                                sjVar.F.m();
                            } else {
                                sjVar.O();
                            }
                        }
                    }
                    sjVar.p(false);
                    if (sjVar.x && sjVar.F.i == sjVar.y) {
                        sjVar.y = -1;
                        sjVar.x = false;
                    }
                    sjVar.p(false);
                }
                return ie1.a;
            case 2:
                sj sjVar2 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    p90 p90Var = (p90) this.f;
                    ma0 ma0Var = (ma0) p90Var.b.a();
                    o90 o90Var = (o90) this.g;
                    int iC = o90Var.c;
                    int iD = ma0Var.d();
                    Object obj3 = o90Var.a;
                    if ((iC >= iD || !ma0Var.e(iC).equals(obj3)) && (iC = ma0Var.c(obj3)) != -1) {
                        o90Var.c = iC;
                    }
                    int i3 = iC;
                    if (i3 != -1) {
                        sjVar2.U(-660479623);
                        g60.h(ma0Var, p90Var.a, i3, o90Var.a, sjVar2, 0);
                        sjVar2.p(false);
                    } else {
                        sjVar2.U(-660272047);
                        sjVar2.p(false);
                    }
                    boolean zH = sjVar2.h(o90Var);
                    Object objK = sjVar2.K();
                    if (zH || objK == nj.a) {
                        objK = new h2(15, o90Var);
                        sjVar2.d0(objK);
                    }
                    g60.b(obj3, (ex) objK, sjVar2);
                }
                return ie1.a;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return (dj0) ((gx) this.g).f(new u90((p90) this.f, (r81) obj), new rk(((rk) obj2).a));
            case 4:
                sj sjVar3 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar3.B()) {
                    sjVar3.P();
                } else {
                    sjVar3.U(-796080049);
                    hz0 hz0Var = (hz0) hl0.k(new Object[0], hz0.d, ck.E, sjVar3, 3072);
                    hz0Var.c = (iz0) sjVar3.k(kz0.a);
                    sjVar3.p(false);
                    eb0 eb0Var = (eb0) this.f;
                    eb0Var.b.setValue(hz0Var);
                    ((ri) this.g).e(eb0Var, sjVar3, 0);
                }
                return ie1.a;
            default:
                sj sjVar4 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar4.B()) {
                    sjVar4.P();
                } else {
                    hb1.a(((zd1) this.f).j, (ri) this.g, sjVar4, 0);
                }
                return ie1.a;
        }
    }
}
