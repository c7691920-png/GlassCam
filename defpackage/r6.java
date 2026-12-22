package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class r6 implements tu {
    public final /* synthetic */ int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public /* synthetic */ r6(Object obj, Object obj2, Object obj3, int i) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        boolean zBooleanValue;
        wo woVar;
        vu vuVar;
        r6 r6Var;
        switch (this.d) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    gx gxVar = (gx) ((gm0) this.g).getValue();
                    ad1 ad1Var = (ad1) this.f;
                    zBooleanValue = ((Boolean) gxVar.f(ad1Var.c(), ad1Var.d.getValue())).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ((qu0) this.e).setValue(Boolean.valueOf(zBooleanValue));
                return ie1.a;
            case 1:
                if (hlVar instanceof wo) {
                    woVar = (wo) hlVar;
                    int i = woVar.i;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        woVar.i = i - Integer.MIN_VALUE;
                    } else {
                        woVar = new wo(this, hlVar);
                    }
                } else {
                    woVar = new wo(this, hlVar);
                }
                Object obj2 = woVar.g;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
                int i2 = woVar.i;
                ie1 ie1Var = ie1.a;
                if (i2 == 0) {
                    k2.B(obj2);
                    ((xo) this.e).getClass();
                    aw0 aw0Var = (aw0) this.f;
                    Object obj3 = aw0Var.d;
                    if (obj3 == wi0.f || !g60.p(obj3, obj)) {
                        aw0Var.d = obj;
                        woVar.i = 1;
                        if (((tu) this.g).b(obj, woVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k2.B(obj2);
                }
                return ie1Var;
            case 2:
                if (hlVar instanceof vu) {
                    vuVar = (vu) hlVar;
                    int i3 = vuVar.k;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        vuVar.k = i3 - Integer.MIN_VALUE;
                    } else {
                        vuVar = new vu(this, hlVar);
                    }
                } else {
                    vuVar = new vu(this, hlVar);
                }
                Object objF = vuVar.i;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.d;
                int i4 = vuVar.k;
                ie1 ie1Var2 = ie1.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            obj = vuVar.h;
                            r6Var = vuVar.g;
                            k2.B(objF);
                            if (!((Boolean) objF).booleanValue()) {
                                ((wv0) r6Var.e).d = true;
                                vuVar.g = null;
                                vuVar.h = null;
                                vuVar.k = 3;
                                if (((tu) r6Var.f).b(obj, vuVar) == coroutineSingletons2) {
                                    return coroutineSingletons2;
                                }
                            }
                        } else if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    k2.B(objF);
                } else {
                    k2.B(objF);
                    if (((wv0) this.e).d) {
                        vuVar.k = 1;
                        if (((tu) this.f).b(obj, vuVar) == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    } else {
                        vuVar.g = this;
                        vuVar.h = obj;
                        vuVar.k = 2;
                        objF = ((k71) this.g).f(obj, vuVar);
                        if (objF == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                        r6Var = this;
                        if (!((Boolean) objF).booleanValue()) {
                            ((wv0) r6Var.e).d = true;
                            vuVar.g = null;
                            vuVar.h = null;
                            vuVar.k = 3;
                            if (((tu) r6Var.f).b(obj, vuVar) == coroutineSingletons2) {
                                return coroutineSingletons2;
                            }
                        }
                    }
                }
                return ie1Var2;
            default:
                Object objX = od1.X((pl) this.e, obj, this.f, (ee1) this.g, hlVar);
                return objX == CoroutineSingletons.d ? objX : ie1.a;
        }
    }

    public r6(tu tuVar, pl plVar) {
        this.d = 3;
        this.e = plVar;
        this.f = f60.N(plVar);
        this.g = new ee1(tuVar, null);
    }
}
