package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class jd extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ gx j;
    public final /* synthetic */ gx k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(gx gxVar, gx gxVar2, hl hlVar) {
        super(2, hlVar);
        this.j = gxVar;
        this.k = gxVar2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((jd) h((hl) obj2, (g91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        jd jdVar = new jd(this.j, this.k, hlVar);
        jdVar.i = obj;
        return jdVar;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [id] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            final g91 g91Var = (g91) this.i;
            final gx gxVar = this.j;
            final int i2 = 0;
            ?? r4 = new ex() { // from class: id
                @Override // defpackage.ex
                public final Object g(Object obj2) {
                    io0 io0Var = (io0) obj2;
                    switch (i2) {
                        case 0:
                            g91 g91Var2 = g91Var;
                            long j = g91Var2.z;
                            if (((int) (j >> 32)) > 0 && ((int) (j & 4294967295L)) > 0) {
                                gxVar.f(Float.valueOf(vn0.m(io0.d(io0Var.a) / ((int) (g91Var2.z >> 32)), 0.03f, 0.97f)), Float.valueOf(vn0.m(io0.e(io0Var.a) / ((int) (4294967295L & g91Var2.z)), 0.03f, 0.97f)));
                            }
                            break;
                        default:
                            g91 g91Var3 = g91Var;
                            long j2 = g91Var3.z;
                            if (((int) (j2 >> 32)) > 0 && ((int) (j2 & 4294967295L)) > 0) {
                                gxVar.f(Float.valueOf(vn0.m(io0.d(io0Var.a) / ((int) (g91Var3.z >> 32)), 0.03f, 0.97f)), Float.valueOf(vn0.m(io0.e(io0Var.a) / ((int) (4294967295L & g91Var3.z)), 0.03f, 0.97f)));
                            }
                            break;
                    }
                    return ie1.a;
                }
            };
            final gx gxVar2 = this.k;
            final int i3 = 1;
            ex exVar = new ex() { // from class: id
                @Override // defpackage.ex
                public final Object g(Object obj2) {
                    io0 io0Var = (io0) obj2;
                    switch (i3) {
                        case 0:
                            g91 g91Var2 = g91Var;
                            long j = g91Var2.z;
                            if (((int) (j >> 32)) > 0 && ((int) (j & 4294967295L)) > 0) {
                                gxVar2.f(Float.valueOf(vn0.m(io0.d(io0Var.a) / ((int) (g91Var2.z >> 32)), 0.03f, 0.97f)), Float.valueOf(vn0.m(io0.e(io0Var.a) / ((int) (4294967295L & g91Var2.z)), 0.03f, 0.97f)));
                            }
                            break;
                        default:
                            g91 g91Var3 = g91Var;
                            long j2 = g91Var3.z;
                            if (((int) (j2 >> 32)) > 0 && ((int) (j2 & 4294967295L)) > 0) {
                                gxVar2.f(Float.valueOf(vn0.m(io0.d(io0Var.a) / ((int) (g91Var3.z >> 32)), 0.03f, 0.97f)), Float.valueOf(vn0.m(io0.e(io0Var.a) / ((int) (4294967295L & g91Var3.z)), 0.03f, 0.97f)));
                            }
                            break;
                    }
                    return ie1.a;
                }
            };
            this.h = 1;
            if (na1.d(g91Var, r4, null, exVar, this, 5) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}
