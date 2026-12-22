package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.ScrollView;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class sz extends ScrollView {
    public vx d;
    public Runnable e;
    public ScaleGestureDetector f;
    public vx g;
    public boolean h;
    public float i;
    public float j;
    public boolean k;
    public ValueAnimator l;

    public sz(GalleryActivity galleryActivity) {
        super(galleryActivity);
        this.h = false;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = false;
        setOverScrollMode(2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        if (this.f != null) {
            vx vxVar = this.g;
            if (vxVar != null) {
                GalleryActivity galleryActivity = vxVar.b;
                if (galleryActivity.b3 == 0 && galleryActivity.d3 == 2) {
                    if (motionEvent.getPointerCount() >= 2) {
                        this.h = true;
                        this.k = false;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.h) {
                        this.f.onTouchEvent(motionEvent);
                        actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 1 || actionMasked == 3) {
                            this.h = false;
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                            }
                        } else if (motionEvent.getPointerCount() < 2 && actionMasked == 6) {
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                            motionEventObtain.setAction(3);
                            super.dispatchTouchEvent(motionEventObtain);
                            motionEventObtain.recycle();
                            return true;
                        }
                        return true;
                    }
                }
            } else {
                if (motionEvent.getPointerCount() >= 2) {
                    this.h = true;
                    this.k = false;
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (this.h) {
                    this.f.onTouchEvent(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 1) {
                        this.h = false;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        }
                    } else {
                        this.h = false;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        }
                    }
                    return true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        View childAt = getChildAt(0);
        int iMax = childAt != null ? Math.max(0, childAt.getHeight() - getHeight()) : 0;
        vx vxVar = this.d;
        if (vxVar != null) {
            vxVar.c(i2, iMax);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int i = 0;
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (actionMasked == 0) {
                ValueAnimator valueAnimator = this.l;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.l = null;
                }
                this.i = motionEvent.getY();
                this.k = false;
            } else if (actionMasked == 2) {
                float y = motionEvent.getY() - this.i;
                boolean z = !canScrollVertically(-1) && y > 0.0f;
                boolean z2 = !canScrollVertically(1) && y < 0.0f;
                boolean z3 = this.k;
                if (z3 || z || z2) {
                    if (z3) {
                        float y2 = motionEvent.getY() - this.i;
                        if ((z && y2 > 0.0f) || (z2 && y2 < 0.0f)) {
                            float fMax = Math.max((-getHeight()) * 0.24f, Math.min(getHeight() * 0.24f, y2 * 0.34f));
                            this.j = fMax;
                            childAt.setTranslationY(fMax);
                            if (this.d != null) {
                                this.d.c(getScrollY(), Math.max(0, childAt.getHeight() - getHeight()));
                            }
                            invalidate();
                            return true;
                        }
                        this.k = false;
                        this.j = 0.0f;
                        childAt.setTranslationY(0.0f);
                        if (this.d != null) {
                            this.d.c(getScrollY(), Math.max(0, childAt.getHeight() - getHeight()));
                        }
                    } else {
                        this.k = true;
                        this.i = motionEvent.getY();
                    }
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.k = false;
                if (Math.abs(this.j) > 0.5f) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.j, 0.0f);
                    this.l = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(ad0.a(360L));
                    this.l.setInterpolator(ad0.g);
                    this.l.addUpdateListener(new cf0(this, childAt, 5));
                    this.l.addListener(new rz(this, childAt, i));
                    this.l.start();
                }
                Runnable runnable = this.e;
                if (runnable != null) {
                    postDelayed(runnable, 160L);
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
