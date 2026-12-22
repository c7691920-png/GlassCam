package defpackage;

import android.animation.ValueAnimator;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cz implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;

    public /* synthetic */ cz(GalleryActivity galleryActivity, int i) {
        this.a = i;
        this.b = galleryActivity;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        GalleryActivity galleryActivity = this.b;
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.c0(false);
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.c0(false);
                break;
            default:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.c0(false);
                break;
        }
    }
}
