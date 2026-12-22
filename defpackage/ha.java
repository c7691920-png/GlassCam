package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ha extends z81 implements gx {
    public int h;
    public final /* synthetic */ ka i;
    public final /* synthetic */ un0 j;
    public final /* synthetic */ s70 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ha(ka kaVar, un0 un0Var, cx cxVar, hl hlVar) {
        super(2, hlVar);
        this.i = kaVar;
        this.j = un0Var;
        this.k = (s70) cxVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ha) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cx, s70] */
    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ha(this.i, this.j, this.k, hlVar);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:42:0x0100  */
    /* JADX WARN: Type inference failed for: r8v0, types: [cx, s70] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        Object objQ;
        int i;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = this.h;
        ie1 ie1Var = ie1.a;
        boolean z2 = true;
        if (i2 == 0) {
            k2.B(obj);
            ka kaVar = this.i;
            dl dlVar = kaVar.q;
            ga gaVar = new ga(kaVar, this.j, this.k);
            this.h = 1;
            dlVar.getClass();
            vv0 vv0Var = (vv0) gaVar.a();
            if (vv0Var == null || dlVar.A0(vv0Var, dlVar.y)) {
                objQ = ie1Var;
            } else {
                pd pdVar = new pd(1, f60.t(this));
                pdVar.r();
                al alVar = new al(gaVar, pdVar);
                fa faVar = dlVar.u;
                faVar.getClass();
                vv0 vv0Var2 = (vv0) gaVar.a();
                if (vv0Var2 == null) {
                    pdVar.o(ie1Var);
                } else {
                    pdVar.t(new f4(9, faVar, alVar));
                    lm0 lm0Var = faVar.a;
                    int i3 = new v50(0, lm0Var.f - 1, 1).e;
                    if (i3 >= 0) {
                        while (true) {
                            vv0 vv0Var3 = (vv0) ((al) lm0Var.d[i3]).a.a();
                            if (vv0Var3 == null) {
                                z = z2;
                            } else {
                                vv0Var2.getClass();
                                vv0 vv0Var4 = new vv0(Math.max(vv0Var2.a, vv0Var3.a), Math.max(vv0Var2.b, vv0Var3.b), Math.min(vv0Var2.c, vv0Var3.c), Math.min(vv0Var2.d, vv0Var3.d));
                                if (vv0Var4.equals(vv0Var2)) {
                                    lm0Var.a(i3 + 1, alVar);
                                    break;
                                }
                                if (!vv0Var4.equals(vv0Var3)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    z = true;
                                    int i4 = lm0Var.f - 1;
                                    if (i4 <= i3) {
                                        while (true) {
                                            ((al) lm0Var.d[i3]).b.G(cancellationException);
                                            if (i4 == i3) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                } else {
                                    z = true;
                                }
                            }
                            if (i3 != 0) {
                                i3--;
                                z2 = z;
                            } else {
                                i = 0;
                            }
                        }
                        if (!dlVar.z) {
                            dlVar.B0();
                        }
                    } else {
                        i = 0;
                    }
                    lm0Var.a(i, alVar);
                    if (!dlVar.z) {
                        dlVar.B0();
                    }
                }
                objQ = pdVar.q();
                if (objQ != coroutineSingletons) {
                    objQ = ie1Var;
                }
            }
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1Var;
    }
}
