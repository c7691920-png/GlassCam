package defpackage;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class gh1 extends hh1 {
    public final WindowInsetsAnimation d;

    public gh1(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.d = windowInsetsAnimation;
    }

    @Override // defpackage.hh1
    public final long a() {
        return this.d.getDurationMillis();
    }

    @Override // defpackage.hh1
    public final float b() {
        return this.d.getInterpolatedFraction();
    }

    @Override // defpackage.hh1
    public final void c(float f) {
        this.d.setFraction(f);
    }
}
