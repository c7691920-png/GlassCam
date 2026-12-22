package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class iz implements View.OnTouchListener {
    public float a;
    public final /* synthetic */ GalleryActivity b;

    public iz(GalleryActivity galleryActivity) {
        this.b = galleryActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.a = motionEvent.getRawY();
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        GalleryActivity galleryActivity = this.b;
        if (actionMasked == 2) {
            galleryActivity.p1.setTranslationY(Math.max(0.0f, motionEvent.getRawY() - this.a));
            return true;
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return true;
        }
        float rawY = motionEvent.getRawY() - this.a;
        int[] iArr = GalleryActivity.f4;
        if (rawY > galleryActivity.q(64.0f)) {
            galleryActivity.p0(false);
        } else {
            galleryActivity.p1.animate().translationY(0.0f).setDuration(ad0.a(260L)).setInterpolator(ad0.g).start();
        }
        return true;
    }
}
