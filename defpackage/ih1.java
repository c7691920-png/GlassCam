package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class ih1 {
    public hh1 a;

    public ih1(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new gh1(x0.k(i, interpolator, j));
        } else {
            this.a = new eh1(interpolator, j);
        }
    }
}
