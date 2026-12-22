package defpackage;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class zc0 implements TimeInterpolator {
    public final md0 a;

    public zc0(float f, float f2) {
        this.a = new md0(f, f2);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        md0 md0Var = this.a;
        md0Var.getClass();
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        double d = f;
        double dExp = Math.exp((-md0Var.c) * d);
        double d2 = md0Var.d * d;
        return (float) ((d * d * d * md0Var.f) + (1.0d - (((Math.sin(d2) * md0Var.e) + Math.cos(d2)) * dExp)));
    }

    public zc0(md0 md0Var) {
        this.a = md0Var;
    }
}
