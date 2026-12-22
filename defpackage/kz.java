package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class kz extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;

    public /* synthetic */ kz(GalleryActivity galleryActivity, int i) {
        this.a = i;
        this.b = galleryActivity;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        GalleryActivity galleryActivity = this.b;
        switch (this.a) {
            case 0:
                galleryActivity.v0 = false;
                galleryActivity.q0.setScaleX(1.0f);
                galleryActivity.q0.setScaleY(1.0f);
                galleryActivity.q0.setTranslationX(0.0f);
                galleryActivity.q0.setTranslationY(0.0f);
                galleryActivity.q0.setAlpha(1.0f);
                galleryActivity.r0 = 0.0f;
                galleryActivity.q0.invalidateOutline();
                LinearLayout linearLayout = galleryActivity.w0;
                if (linearLayout != null) {
                    linearLayout.setAlpha(1.0f);
                }
                LinearLayout linearLayout2 = galleryActivity.b1;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(1.0f);
                }
                galleryActivity.A2.setVisibility(8);
                galleryActivity.A2.bringToFront();
                FrameLayout frameLayout = galleryActivity.h3;
                if (frameLayout != null) {
                    frameLayout.bringToFront();
                }
                c20 c20Var = galleryActivity.n2;
                if (c20Var != null) {
                    c20Var.bringToFront();
                }
                galleryActivity.d();
                break;
            case 1:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.u();
                break;
            case 2:
                galleryActivity.u3.setScaleX(1.0f);
                galleryActivity.u3.setScaleY(1.0f);
                galleryActivity.u3.setTranslationX(0.0f);
                galleryActivity.u3.setTranslationY(0.0f);
                galleryActivity.u3.setAlpha(1.0f);
                galleryActivity.N3 = 0.0f;
                galleryActivity.u3.invalidateOutline();
                galleryActivity.g0(true);
                break;
            default:
                galleryActivity.u3.setVisibility(8);
                galleryActivity.u3.setScaleX(1.0f);
                galleryActivity.u3.setScaleY(1.0f);
                galleryActivity.u3.setTranslationX(0.0f);
                galleryActivity.u3.setTranslationY(0.0f);
                galleryActivity.u3.setAlpha(1.0f);
                galleryActivity.N3 = 0.0f;
                galleryActivity.u3.invalidateOutline();
                galleryActivity.g0(true);
                break;
        }
    }
}
