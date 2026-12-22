package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ka1 extends dx0 implements gx {
    public Object f;
    public Object g;
    public aw0 h;
    public long i;
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ wl l;
    public final /* synthetic */ hx m;
    public final /* synthetic */ ex n;
    public final /* synthetic */ ex o;
    public final /* synthetic */ ex p;
    public final /* synthetic */ hu0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka1(wl wlVar, hx hxVar, ex exVar, ex exVar2, ex exVar3, hu0 hu0Var, hl hlVar) {
        super(hlVar);
        this.l = wlVar;
        this.m = hxVar;
        this.n = exVar;
        this.o = exVar2;
        this.p = exVar3;
        this.q = hu0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ka1) h((hl) obj2, (e91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ka1 ka1Var = new ka1(this.l, this.m, this.n, this.o, this.p, this.q, hlVar);
        ka1Var.k = obj;
        return ka1Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee A[Catch: kt0 -> 0x00f7, TryCatch #0 {kt0 -> 0x00f7, blocks: (B:34:0x00e8, B:36:0x00ee, B:38:0x00fb), top: B:83:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb A[Catch: kt0 -> 0x00f7, TRY_LEAVE, TryCatch #0 {kt0 -> 0x00f7, blocks: (B:34:0x00e8, B:36:0x00ee, B:38:0x00fb), top: B:83:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x010b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    /* JADX WARN: Code duplicated, block: B:50:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x013c  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0170 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0171  */
    /* JADX WARN: Code duplicated, block: B:58:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x018b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01de  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x020c A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v43, types: [hl, kotlinx.coroutines.CoroutineStart, pl] */
    /* JADX WARN: Type inference failed for: r2v44 */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        e91 e91Var;
        Object objB;
        e91 e91Var2;
        ot0 ot0Var;
        long jD;
        aw0 aw0Var;
        Object objC;
        e91 e91Var3;
        ot0 ot0Var2;
        aw0 aw0Var2;
        e91 e91Var4;
        Object obj2;
        Object obj3;
        long j;
        Object objD;
        e91 e91Var5;
        aw0 aw0Var3;
        long j2;
        ot0 ot0Var3;
        e91 e91Var6;
        aw0 aw0Var4;
        aw0 aw0Var5;
        e91 e91Var7;
        ja1 ja1Var;
        long j3;
        ?? r2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.j;
        hu0 hu0Var = this.q;
        wl wlVar = this.l;
        hx hxVar = this.m;
        ex exVar = this.p;
        ex exVar2 = this.n;
        switch (i) {
            case 0:
                k2.B(obj);
                e91Var = (e91) this.k;
                this.k = e91Var;
                this.j = 1;
                objB = na1.b(e91Var, (3 & 1) != 0, PointerEventPass.e, this);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                e91Var2 = e91Var;
                ot0Var = (ot0) objB;
                ot0Var.a();
                yi0.y(wlVar, null, null, new z91(hu0Var, null), 3);
                if (hxVar != na1.a) {
                    yi0.y(wlVar, null, null, new aa1(hxVar, hu0Var, ot0Var, null), 3);
                }
                if (exVar2 != null) {
                    jD = e91Var2.b().d();
                } else {
                    jD = 4611686018427387903L;
                }
                aw0Var = new aw0();
                try {
                    ba1 ba1Var = new ba1(null);
                    this.k = e91Var2;
                    this.f = ot0Var;
                    this.g = aw0Var;
                    this.h = aw0Var;
                    this.i = jD;
                    this.j = 2;
                    objC = e91Var2.c(jD, ba1Var, this);
                    if (objC == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    e91Var3 = e91Var2;
                    ot0Var2 = ot0Var;
                    aw0Var2 = aw0Var;
                    try {
                        aw0Var.d = objC;
                        obj2 = aw0Var2.d;
                        if (obj2 == null) {
                            yi0.y(wlVar, null, null, new ca1(hu0Var, null), 3);
                        } else {
                            ((ot0) obj2).a();
                            yi0.y(wlVar, null, null, new da1(hu0Var, null), 3);
                        }
                        break;
                    } catch (kt0 unused) {
                        aw0Var = aw0Var2;
                        ot0Var = ot0Var2;
                        e91Var4 = e91Var3;
                        if (exVar2 != null) {
                            exVar2.g(new io0(ot0Var.c));
                        }
                        this.k = e91Var4;
                        this.f = aw0Var;
                        this.g = null;
                        this.h = null;
                        this.i = jD;
                        this.j = 3;
                        if (na1.a(e91Var4, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        yi0.y(wlVar, null, null, new ea1(hu0Var, null), 3);
                        aw0Var2 = aw0Var;
                        e91Var3 = e91Var4;
                    }
                    obj3 = aw0Var2.d;
                    if (obj3 != null) {
                        if (this.o == null) {
                            this.k = e91Var3;
                            this.f = aw0Var2;
                            this.g = null;
                            this.h = null;
                            this.i = jD;
                            this.j = 4;
                            dq dqVar = na1.a;
                            j = jD;
                            objD = e91Var3.d(e91Var3.b().c(), new q91((ot0) obj3, null), this);
                            if (objD == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            e91Var5 = e91Var3;
                            aw0Var3 = aw0Var2;
                            j2 = j;
                            ot0Var3 = (ot0) objD;
                            if (ot0Var3 != null) {
                                yi0.y(wlVar, null, null, new fa1(hu0Var, null), 3);
                                if (hxVar != na1.a) {
                                    yi0.y(wlVar, null, null, new ga1(hxVar, hu0Var, ot0Var3, null), 3);
                                }
                                try {
                                    j3 = j2;
                                    e91Var6 = e91Var5;
                                    aw0Var4 = aw0Var3;
                                    try {
                                        ja1Var = new ja1(this.l, this.o, this.p, aw0Var3, hu0Var, null);
                                        this.k = e91Var6;
                                        this.f = aw0Var4;
                                        this.g = ot0Var3;
                                        this.j = 5;
                                        if (e91Var6.c(j3, ja1Var, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } catch (kt0 unused2) {
                                        aw0Var5 = aw0Var4;
                                        e91Var7 = e91Var6;
                                        if (exVar != null) {
                                            exVar.g(new io0(((ot0) aw0Var5.d).c));
                                        }
                                        if (exVar2 != null) {
                                            exVar2.g(new io0(ot0Var3.c));
                                        }
                                        r2 = 0;
                                        this.k = null;
                                        this.f = null;
                                        this.g = null;
                                        this.j = 6;
                                        if (na1.a(e91Var7, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        yi0.y(wlVar, r2, r2, new y91(hu0Var, r2), 3);
                                    }
                                } catch (kt0 unused3) {
                                    e91Var6 = e91Var5;
                                    aw0Var4 = aw0Var3;
                                }
                            } else if (exVar != null) {
                                exVar.g(new io0(((ot0) aw0Var3.d).c));
                            }
                        } else if (exVar != null) {
                            exVar.g(new io0(((ot0) obj3).c));
                        }
                    }
                    return ie1.a;
                } catch (kt0 unused4) {
                    e91Var4 = e91Var2;
                    if (exVar2 != null) {
                        exVar2.g(new io0(ot0Var.c));
                    }
                    this.k = e91Var4;
                    this.f = aw0Var;
                    this.g = null;
                    this.h = null;
                    this.i = jD;
                    this.j = 3;
                    if (na1.a(e91Var4, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    yi0.y(wlVar, null, null, new ea1(hu0Var, null), 3);
                    aw0Var2 = aw0Var;
                    e91Var3 = e91Var4;
                    obj3 = aw0Var2.d;
                    if (obj3 != null) {
                        if (this.o == null) {
                            this.k = e91Var3;
                            this.f = aw0Var2;
                            this.g = null;
                            this.h = null;
                            this.i = jD;
                            this.j = 4;
                            dq dqVar2 = na1.a;
                            j = jD;
                            objD = e91Var3.d(e91Var3.b().c(), new q91((ot0) obj3, null), this);
                            if (objD == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            e91Var5 = e91Var3;
                            aw0Var3 = aw0Var2;
                            j2 = j;
                            ot0Var3 = (ot0) objD;
                            if (ot0Var3 != null) {
                                yi0.y(wlVar, null, null, new fa1(hu0Var, null), 3);
                                if (hxVar != na1.a) {
                                    yi0.y(wlVar, null, null, new ga1(hxVar, hu0Var, ot0Var3, null), 3);
                                }
                                j3 = j2;
                                e91Var6 = e91Var5;
                                aw0Var4 = aw0Var3;
                                ja1Var = new ja1(this.l, this.o, this.p, aw0Var3, hu0Var, null);
                                this.k = e91Var6;
                                this.f = aw0Var4;
                                this.g = ot0Var3;
                                this.j = 5;
                                if (e91Var6.c(j3, ja1Var, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else if (exVar != null) {
                                exVar.g(new io0(((ot0) aw0Var3.d).c));
                            }
                        } else if (exVar != null) {
                            exVar.g(new io0(((ot0) obj3).c));
                        }
                    }
                    return ie1.a;
                }
            case 1:
                e91Var = (e91) this.k;
                k2.B(obj);
                objB = obj;
                e91Var2 = e91Var;
                ot0Var = (ot0) objB;
                ot0Var.a();
                yi0.y(wlVar, null, null, new z91(hu0Var, null), 3);
                if (hxVar != na1.a) {
                    yi0.y(wlVar, null, null, new aa1(hxVar, hu0Var, ot0Var, null), 3);
                }
                if (exVar2 != null) {
                    jD = e91Var2.b().d();
                } else {
                    jD = 4611686018427387903L;
                }
                aw0Var = new aw0();
                ba1 ba1Var2 = new ba1(null);
                this.k = e91Var2;
                this.f = ot0Var;
                this.g = aw0Var;
                this.h = aw0Var;
                this.i = jD;
                this.j = 2;
                objC = e91Var2.c(jD, ba1Var2, this);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                e91Var3 = e91Var2;
                ot0Var2 = ot0Var;
                aw0Var2 = aw0Var;
                aw0Var.d = objC;
                obj2 = aw0Var2.d;
                if (obj2 == null) {
                    yi0.y(wlVar, null, null, new ca1(hu0Var, null), 3);
                } else {
                    ((ot0) obj2).a();
                    yi0.y(wlVar, null, null, new da1(hu0Var, null), 3);
                }
                obj3 = aw0Var2.d;
                if (obj3 != null) {
                    if (this.o == null) {
                        this.k = e91Var3;
                        this.f = aw0Var2;
                        this.g = null;
                        this.h = null;
                        this.i = jD;
                        this.j = 4;
                        dq dqVar3 = na1.a;
                        j = jD;
                        objD = e91Var3.d(e91Var3.b().c(), new q91((ot0) obj3, null), this);
                        if (objD == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        e91Var5 = e91Var3;
                        aw0Var3 = aw0Var2;
                        j2 = j;
                        ot0Var3 = (ot0) objD;
                        if (ot0Var3 != null) {
                            yi0.y(wlVar, null, null, new fa1(hu0Var, null), 3);
                            if (hxVar != na1.a) {
                                yi0.y(wlVar, null, null, new ga1(hxVar, hu0Var, ot0Var3, null), 3);
                            }
                            j3 = j2;
                            e91Var6 = e91Var5;
                            aw0Var4 = aw0Var3;
                            ja1Var = new ja1(this.l, this.o, this.p, aw0Var3, hu0Var, null);
                            this.k = e91Var6;
                            this.f = aw0Var4;
                            this.g = ot0Var3;
                            this.j = 5;
                            if (e91Var6.c(j3, ja1Var, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else if (exVar != null) {
                            exVar.g(new io0(((ot0) aw0Var3.d).c));
                        }
                    } else if (exVar != null) {
                        exVar.g(new io0(((ot0) obj3).c));
                    }
                }
                return ie1.a;
            case 2:
                jD = this.i;
                aw0Var = this.h;
                aw0 aw0Var6 = (aw0) this.g;
                ot0Var = (ot0) this.f;
                e91Var2 = (e91) this.k;
                try {
                    k2.B(obj);
                    e91Var3 = e91Var2;
                    ot0Var2 = ot0Var;
                    aw0Var2 = aw0Var6;
                    objC = obj;
                    aw0Var.d = objC;
                    obj2 = aw0Var2.d;
                    if (obj2 == null) {
                        yi0.y(wlVar, null, null, new ca1(hu0Var, null), 3);
                    } else {
                        ((ot0) obj2).a();
                        yi0.y(wlVar, null, null, new da1(hu0Var, null), 3);
                    }
                    break;
                } catch (kt0 unused5) {
                    aw0Var = aw0Var6;
                    e91Var4 = e91Var2;
                    if (exVar2 != null) {
                        exVar2.g(new io0(ot0Var.c));
                    }
                    this.k = e91Var4;
                    this.f = aw0Var;
                    this.g = null;
                    this.h = null;
                    this.i = jD;
                    this.j = 3;
                    if (na1.a(e91Var4, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    yi0.y(wlVar, null, null, new ea1(hu0Var, null), 3);
                    aw0Var2 = aw0Var;
                    e91Var3 = e91Var4;
                    obj3 = aw0Var2.d;
                    if (obj3 != null) {
                        if (this.o == null) {
                            this.k = e91Var3;
                            this.f = aw0Var2;
                            this.g = null;
                            this.h = null;
                            this.i = jD;
                            this.j = 4;
                            dq dqVar4 = na1.a;
                            j = jD;
                            objD = e91Var3.d(e91Var3.b().c(), new q91((ot0) obj3, null), this);
                            if (objD == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            e91Var5 = e91Var3;
                            aw0Var3 = aw0Var2;
                            j2 = j;
                            ot0Var3 = (ot0) objD;
                            if (ot0Var3 != null) {
                                yi0.y(wlVar, null, null, new fa1(hu0Var, null), 3);
                                if (hxVar != na1.a) {
                                    yi0.y(wlVar, null, null, new ga1(hxVar, hu0Var, ot0Var3, null), 3);
                                }
                                j3 = j2;
                                e91Var6 = e91Var5;
                                aw0Var4 = aw0Var3;
                                ja1Var = new ja1(this.l, this.o, this.p, aw0Var3, hu0Var, null);
                                this.k = e91Var6;
                                this.f = aw0Var4;
                                this.g = ot0Var3;
                                this.j = 5;
                                if (e91Var6.c(j3, ja1Var, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else if (exVar != null) {
                                exVar.g(new io0(((ot0) aw0Var3.d).c));
                            }
                        } else if (exVar != null) {
                            exVar.g(new io0(((ot0) obj3).c));
                        }
                    }
                    return ie1.a;
                }
                obj3 = aw0Var2.d;
                if (obj3 != null) {
                    if (this.o == null) {
                        this.k = e91Var3;
                        this.f = aw0Var2;
                        this.g = null;
                        this.h = null;
                        this.i = jD;
                        this.j = 4;
                        dq dqVar5 = na1.a;
                        j = jD;
                        objD = e91Var3.d(e91Var3.b().c(), new q91((ot0) obj3, null), this);
                        if (objD == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        e91Var5 = e91Var3;
                        aw0Var3 = aw0Var2;
                        j2 = j;
                        ot0Var3 = (ot0) objD;
                        if (ot0Var3 != null) {
                            yi0.y(wlVar, null, null, new fa1(hu0Var, null), 3);
                            if (hxVar != na1.a) {
                                yi0.y(wlVar, null, null, new ga1(hxVar, hu0Var, ot0Var3, null), 3);
                            }
                            j3 = j2;
                            e91Var6 = e91Var5;
                            aw0Var4 = aw0Var3;
                            ja1Var = new ja1(this.l, this.o, this.p, aw0Var3, hu0Var, null);
                            this.k = e91Var6;
                            this.f = aw0Var4;
                            this.g = ot0Var3;
                            this.j = 5;
                            if (e91Var6.c(j3, ja1Var, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else if (exVar != null) {
                            exVar.g(new io0(((ot0) aw0Var3.d).c));
                        }
                    } else if (exVar != null) {
                        exVar.g(new io0(((ot0) obj3).c));
                    }
                }
                return ie1.a;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                jD = this.i;
                aw0Var = (aw0) this.f;
                e91Var4 = (e91) this.k;
                k2.B(obj);
                yi0.y(wlVar, null, null, new ea1(hu0Var, null), 3);
                aw0Var2 = aw0Var;
                e91Var3 = e91Var4;
                obj3 = aw0Var2.d;
                if (obj3 != null) {
                    if (this.o == null) {
                        this.k = e91Var3;
                        this.f = aw0Var2;
                        this.g = null;
                        this.h = null;
                        this.i = jD;
                        this.j = 4;
                        dq dqVar6 = na1.a;
                        j = jD;
                        objD = e91Var3.d(e91Var3.b().c(), new q91((ot0) obj3, null), this);
                        if (objD == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        e91Var5 = e91Var3;
                        aw0Var3 = aw0Var2;
                        j2 = j;
                        ot0Var3 = (ot0) objD;
                        if (ot0Var3 != null) {
                            yi0.y(wlVar, null, null, new fa1(hu0Var, null), 3);
                            if (hxVar != na1.a) {
                                yi0.y(wlVar, null, null, new ga1(hxVar, hu0Var, ot0Var3, null), 3);
                            }
                            j3 = j2;
                            e91Var6 = e91Var5;
                            aw0Var4 = aw0Var3;
                            ja1Var = new ja1(this.l, this.o, this.p, aw0Var3, hu0Var, null);
                            this.k = e91Var6;
                            this.f = aw0Var4;
                            this.g = ot0Var3;
                            this.j = 5;
                            if (e91Var6.c(j3, ja1Var, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else if (exVar != null) {
                            exVar.g(new io0(((ot0) aw0Var3.d).c));
                        }
                    } else if (exVar != null) {
                        exVar.g(new io0(((ot0) obj3).c));
                    }
                }
                return ie1.a;
            case 4:
                long j4 = this.i;
                aw0 aw0Var7 = (aw0) this.f;
                e91 e91Var8 = (e91) this.k;
                k2.B(obj);
                aw0Var3 = aw0Var7;
                e91Var5 = e91Var8;
                objD = obj;
                j2 = j4;
                ot0Var3 = (ot0) objD;
                if (ot0Var3 != null) {
                    yi0.y(wlVar, null, null, new fa1(hu0Var, null), 3);
                    if (hxVar != na1.a) {
                        yi0.y(wlVar, null, null, new ga1(hxVar, hu0Var, ot0Var3, null), 3);
                    }
                    j3 = j2;
                    e91Var6 = e91Var5;
                    aw0Var4 = aw0Var3;
                    ja1Var = new ja1(this.l, this.o, this.p, aw0Var3, hu0Var, null);
                    this.k = e91Var6;
                    this.f = aw0Var4;
                    this.g = ot0Var3;
                    this.j = 5;
                    if (e91Var6.c(j3, ja1Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (exVar != null) {
                    exVar.g(new io0(((ot0) aw0Var3.d).c));
                }
                return ie1.a;
            case 5:
                ot0Var3 = (ot0) this.g;
                aw0Var5 = (aw0) this.f;
                e91Var7 = (e91) this.k;
                try {
                    k2.B(obj);
                    break;
                } catch (kt0 unused6) {
                    wlVar = wlVar;
                    exVar = exVar;
                    exVar2 = exVar2;
                    if (exVar != null) {
                        exVar.g(new io0(((ot0) aw0Var5.d).c));
                    }
                    if (exVar2 != null) {
                        exVar2.g(new io0(ot0Var3.c));
                    }
                    r2 = 0;
                    this.k = null;
                    this.f = null;
                    this.g = null;
                    this.j = 6;
                    if (na1.a(e91Var7, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    yi0.y(wlVar, r2, r2, new y91(hu0Var, r2), 3);
                }
                return ie1.a;
            case 6:
                k2.B(obj);
                wlVar = wlVar;
                r2 = 0;
                yi0.y(wlVar, r2, r2, new y91(hu0Var, r2), 3);
                return ie1.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
