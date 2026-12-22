package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class g00 extends FrameLayout {
    public final View d;
    public final View e;
    public final float f;
    public gz g;
    public int h;
    public float i;
    public float j;
    public float k;
    public float l;
    public boolean m;
    public ValueAnimator n;

    public g00(GalleryActivity galleryActivity, View view, View view2) {
        super(galleryActivity);
        this.h = 0;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = true;
        this.d = view;
        this.e = view2;
        this.f = ViewConfiguration.get(galleryActivity).getScaledTouchSlop();
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        addView(view2, new FrameLayout.LayoutParams(-1, -1));
        a();
    }

    public final void a() {
        int width = getWidth();
        if (width <= 0) {
            return;
        }
        float f = width;
        this.d.setTranslationX((-this.i) * f);
        this.e.setTranslationX((1.0f - this.i) * f);
    }

    public final void b(int i, boolean z) {
        int i2 = 1;
        int iMax = Math.max(0, Math.min(1, i));
        this.h = iMax;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z || getWidth() <= 0) {
            this.i = iMax;
            a();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.i, iMax);
        this.n = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(300L));
        this.n.setInterpolator(ad0.g);
        this.n.addUpdateListener(new cm(this, i2));
        this.n.addListener(new f00(this));
        this.n.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.m && motionEvent.getPointerCount() < 2) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                ValueAnimator valueAnimator = this.n;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.j = motionEvent.getX();
                this.k = motionEvent.getY();
                this.l = this.i;
            } else if (actionMasked == 2) {
                float x = motionEvent.getX() - this.j;
                float y = motionEvent.getY() - this.k;
                if (Math.abs(x) > this.f * 1.4f && Math.abs(x) > Math.abs(y) * 1.35f) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int iMax = Math.max(1, getWidth());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 2) {
            this.i = Math.max(0.0f, Math.min(1.0f, this.l - ((motionEvent.getX() - this.j) / iMax)));
            a();
            gz gzVar = this.g;
            if (gzVar != null) {
                gzVar.a(this.i);
            }
            return true;
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        int i = this.i >= 0.45f ? 1 : 0;
        b(i, true);
        gz gzVar2 = this.g;
        if (gzVar2 != null) {
            gzVar2.b(i);
        }
        return true;
    }
}
