package defpackage;

import android.view.ScaleGestureDetector;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class mz extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ float[] c;
    public final /* synthetic */ sz d;
    public final /* synthetic */ GalleryActivity e;

    public mz(GalleryActivity galleryActivity, float[] fArr, boolean[] zArr, float[] fArr2, sz szVar) {
        this.e = galleryActivity;
        this.a = fArr;
        this.b = zArr;
        this.c = fArr2;
        this.d = szVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        int i;
        GalleryActivity galleryActivity = this.e;
        if (galleryActivity.b3 == 0 && galleryActivity.d3 == 2 && galleryActivity.M2 != null) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (!Float.isNaN(scaleFactor) && scaleFactor > 0.1f && scaleFactor <= 4.0f) {
                float[] fArr = this.a;
                float f = fArr[0] * scaleFactor;
                fArr[0] = f;
                float fMax = Math.max(0.84f, Math.min(1.16f, f));
                galleryActivity.M2.setScaleX(fMax);
                galleryActivity.M2.setScaleY(fMax);
                float focusX = scaleGestureDetector.getFocusX();
                float[] fArr2 = this.c;
                fArr2[0] = focusX;
                fArr2[1] = scaleGestureDetector.getFocusY();
                boolean[] zArr = this.b;
                if (!zArr[0]) {
                    float f2 = fArr[0];
                    if (f2 <= 0.78f) {
                        int i2 = galleryActivity.x;
                        int[] iArr = GalleryActivity.f4;
                        if (i2 < 3) {
                            zArr[0] = true;
                            fArr[0] = 1.0f;
                            GalleryActivity.a(galleryActivity, i2 + 1, fArr2[0], fArr2[1], true);
                        } else if (f2 >= 1.26f && (i = galleryActivity.x) > 0) {
                            zArr[0] = true;
                            fArr[0] = 1.0f;
                            GalleryActivity.a(galleryActivity, i - 1, fArr2[0], fArr2[1], false);
                        }
                    } else if (f2 >= 1.26f) {
                        zArr[0] = true;
                        fArr[0] = 1.0f;
                        GalleryActivity.a(galleryActivity, i - 1, fArr2[0], fArr2[1], false);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        GalleryActivity galleryActivity = this.e;
        if (galleryActivity.b3 != 0 || galleryActivity.d3 != 2 || galleryActivity.M2 == null) {
            return false;
        }
        this.a[0] = 1.0f;
        this.b[0] = false;
        float focusX = scaleGestureDetector.getFocusX();
        float[] fArr = this.c;
        fArr[0] = focusX;
        fArr[1] = scaleGestureDetector.getFocusY();
        galleryActivity.M2.animate().cancel();
        galleryActivity.M2.setPivotX(fArr[0]);
        galleryActivity.M2.setPivotY(Math.max(0.0f, this.d.getScrollY() + fArr[1]));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        LinearLayout linearLayout = this.e.M2;
        if (linearLayout != null) {
            linearLayout.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(ad0.a(320L)).setInterpolator(ad0.g).withEndAction(new x1(11, this)).start();
        }
    }
}
