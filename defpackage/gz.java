package defpackage;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.ViewParent;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class gz implements wc0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;

    public /* synthetic */ gz(GalleryActivity galleryActivity, int i) {
        this.d = i;
        this.e = galleryActivity;
    }

    public void a(float f) {
        ValueAnimator valueAnimator;
        GalleryActivity galleryActivity = this.e;
        switch (this.d) {
            case 2:
                a00 a00Var = galleryActivity.S2;
                if (a00Var != null && !galleryActivity.c3 && ((valueAnimator = a00Var.v) == null || !valueAnimator.isRunning())) {
                    ValueAnimator valueAnimator2 = a00Var.v;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    int i = a00Var.f - 1;
                    a00Var.n = Math.max(-0.18f, Math.min(i + 0.18f, f));
                    a00Var.m = Math.max(0, Math.min(i, Math.round(f)));
                    a00Var.b();
                }
                galleryActivity.g0(false);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                g00 g00Var = galleryActivity.C2;
                if (g00Var != null) {
                    ValueAnimator valueAnimator3 = g00Var.n;
                    if (valueAnimator3 != null) {
                        valueAnimator3.cancel();
                    }
                    g00Var.i = Math.max(0.0f, Math.min(1.0f, f));
                    g00Var.a();
                }
                galleryActivity.g0(false);
                break;
            default:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
        }
    }

    public void b(int i) {
        GalleryActivity galleryActivity = this.e;
        galleryActivity.b3 = i;
        if (galleryActivity.c3 && i == 1) {
            galleryActivity.l0(false);
        }
        galleryActivity.K0();
        a00 a00Var = galleryActivity.S2;
        if (a00Var != null && !a00Var.c(i)) {
            galleryActivity.S2.d(i, false);
        }
        galleryActivity.g0(true);
    }

    public void c() {
        int[] iArr = GalleryActivity.f4;
        GalleryActivity galleryActivity = this.e;
        h00 h00VarO = galleryActivity.o();
        if (h00VarO != null && h00VarO.d) {
            galleryActivity.f();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - galleryActivity.j0 >= 85) {
            galleryActivity.j0 = jUptimeMillis;
            galleryActivity.c0(false);
        }
    }

    @Override // defpackage.wc0
    public void l(int i) {
        GalleryActivity galleryActivity = this.e;
        galleryActivity.Z0 = false;
        galleryActivity.i0(i);
    }

    @Override // defpackage.wc0
    public void o() {
        GalleryActivity galleryActivity = this.e;
        galleryActivity.Z0 = true;
        galleryActivity.a1 = 0L;
        for (ViewParent parent = galleryActivity.W0.getParent(); parent != null; parent = parent.getParent()) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }
}
