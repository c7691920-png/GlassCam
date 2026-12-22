package defpackage;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class w5 implements ag1 {
    public final ViewConfiguration a;

    public w5(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.ag1
    public final float a() {
        return this.a.getScaledTouchSlop();
    }

    @Override // defpackage.ag1
    public final float b() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.ag1
    public final long c() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.ag1
    public final long d() {
        return ViewConfiguration.getLongPressTimeout();
    }
}
