package defpackage;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.HorizontalScrollView;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class b00 extends HorizontalScrollView {
    public float d;
    public float e;
    public final float f;
    public Runnable g;
    public Runnable h;

    public b00(GalleryActivity galleryActivity) {
        super(galleryActivity);
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = ViewConfiguration.get(galleryActivity).getScaledTouchSlop();
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setOverScrollMode(0);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.d = motionEvent.getX();
            this.e = motionEvent.getY();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX() - this.d;
            float y = motionEvent.getY() - this.e;
            float fAbs = Math.abs(y);
            float fAbs2 = Math.abs(x) * 1.35f;
            float f = this.f;
            if (fAbs <= fAbs2 || Math.abs(y) <= f) {
                if (Math.abs(x) > f * 0.45f) {
                    boolean zCanScrollHorizontally = canScrollHorizontally(x >= 0.0f ? -1 : 1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(zCanScrollHorizontally);
                    }
                }
            } else if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            Runnable runnable = this.h;
            if (runnable != null) {
                postDelayed(runnable, 160L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        Runnable runnable = this.g;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 2 && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(motionEvent.getX() - this.d >= 0.0f ? -1 : 1));
        } else if (actionMasked == 1 || actionMasked == 3) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            Runnable runnable = this.h;
            if (runnable != null) {
                postDelayed(runnable, 160L);
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
