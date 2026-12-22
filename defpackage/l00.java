package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class l00 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ int b;
    public final /* synthetic */ m00 c;

    public l00(m00 m00Var, int i) {
        this.c = m00Var;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            return;
        }
        m00 m00Var = this.c;
        m00Var.p = 0.0f;
        gz gzVar = m00Var.D;
        if (gzVar != null) {
            GalleryActivity galleryActivity = gzVar.e;
            galleryActivity.i0 = 0.0f;
            galleryActivity.f();
            int i = this.b;
            if (i != 0) {
                GalleryActivity galleryActivity2 = m00Var.D.e;
                if (galleryActivity2.I1) {
                    galleryActivity2.p0(false);
                }
                int i2 = galleryActivity2.y + i;
                if (i2 >= 0 && i2 < galleryActivity2.q.size()) {
                    yh.m(galleryActivity2.K, 0);
                    galleryActivity2.u0(i2, true);
                }
            }
        }
        m00Var.invalidate();
    }
}
