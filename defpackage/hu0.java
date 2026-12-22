package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class hu0 implements rn {
    public final /* synthetic */ rn d;
    public boolean e;
    public boolean f;
    public final um0 g = new um0(false);

    public hu0(rn rnVar) {
        this.d = rnVar;
    }

    @Override // defpackage.rn
    public final long C(long j) {
        return this.d.C(j);
    }

    @Override // defpackage.rn
    public final long F(float f) {
        return this.d.F(f);
    }

    @Override // defpackage.rn
    public final float J(float f) {
        return this.d.J(f);
    }

    @Override // defpackage.rn
    public final float L(long j) {
        return this.d.L(j);
    }

    @Override // defpackage.rn
    public final long X(float f) {
        return this.d.X(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(il ilVar) {
        fu0 fu0Var;
        hu0 hu0Var;
        if (ilVar instanceof fu0) {
            fu0Var = (fu0) ilVar;
            int i = fu0Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                fu0Var.j = i - Integer.MIN_VALUE;
            } else {
                fu0Var = new fu0(this, ilVar);
            }
        } else {
            fu0Var = new fu0(this, ilVar);
        }
        Object obj = fu0Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = fu0Var.j;
        if (i2 == 0) {
            k2.B(obj);
            fu0Var.g = this;
            fu0Var.j = 1;
            if (this.g.c(null, fu0Var) == coroutineSingletons) {
                return coroutineSingletons;
            }
            hu0Var = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hu0Var = fu0Var.g;
            k2.B(obj);
        }
        hu0Var.e = false;
        hu0Var.f = false;
        return ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(il ilVar) {
        gu0 gu0Var;
        hu0 hu0Var;
        if (ilVar instanceof gu0) {
            gu0Var = (gu0) ilVar;
            int i = gu0Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                gu0Var.j = i - Integer.MIN_VALUE;
            } else {
                gu0Var = new gu0(this, ilVar);
            }
        } else {
            gu0Var = new gu0(this, ilVar);
        }
        Object obj = gu0Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = gu0Var.j;
        if (i2 == 0) {
            k2.B(obj);
            if (this.e || this.f) {
                hu0Var = this;
            } else {
                gu0Var.g = this;
                gu0Var.j = 1;
                if (this.g.c(null, gu0Var) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hu0Var = this;
            }
            return Boolean.valueOf(hu0Var.e);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hu0Var = gu0Var.g;
        k2.B(obj);
        hu0Var.g.d(null);
        return Boolean.valueOf(hu0Var.e);
    }

    @Override // defpackage.rn
    public final float d0(long j) {
        return this.d.d0(j);
    }

    @Override // defpackage.rn
    public final float e0(float f) {
        return this.d.e0(f);
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.d.getDensity();
    }

    @Override // defpackage.rn
    public final int h(float f) {
        return this.d.h(f);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.d.p();
    }
}
