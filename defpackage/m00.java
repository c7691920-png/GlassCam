package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class m00 extends View {
    public float A;
    public final Handler B;
    public final h3 C;
    public gz D;
    public final ScaleGestureDetector E;
    public final GestureDetector F;
    public final RectF G;
    public Bitmap d;
    public Bitmap e;
    public Bitmap f;
    public boolean g;
    public boolean h;
    public final Paint i;
    public final Matrix j;
    public final RectF k;
    public final RectF l;
    public float m;
    public float n;
    public float o;
    public float p;
    public ValueAnimator q;
    public ValueAnimator r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public float z;

    public m00(GalleryActivity galleryActivity) {
        super(galleryActivity);
        this.g = true;
        this.h = true;
        this.i = new Paint(3);
        this.j = new Matrix();
        this.k = new RectF();
        this.l = new RectF();
        this.m = 1.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = 0;
        this.y = 0;
        this.z = 0.0f;
        this.A = 0.0f;
        this.B = new Handler(Looper.getMainLooper());
        this.C = new h3(this, 1);
        this.G = new RectF();
        this.E = new ScaleGestureDetector(galleryActivity, new j00(this, 0));
        GestureDetector gestureDetector = new GestureDetector(galleryActivity, new k00(this));
        this.F = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }

    public static void a(final m00 m00Var, final float f, final float f2, final float f3) {
        ValueAnimator valueAnimator = m00Var.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float f4 = m00Var.m;
        final float f5 = m00Var.n;
        final float f6 = m00Var.o;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        m00Var.r = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(380L));
        m00Var.r.setInterpolator(ad0.g);
        m00Var.r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i00
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                m00 m00Var2 = this.a;
                m00Var2.getClass();
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f7 = f;
                float f8 = f4;
                m00Var2.m = z1.a(f7, f8, fFloatValue, f8);
                float f9 = f2;
                float f10 = f5;
                m00Var2.n = z1.a(f9, f10, fFloatValue, f10);
                float f11 = f3;
                float f12 = f6;
                m00Var2.o = z1.a(f11, f12, fFloatValue, f12);
                m00Var2.b();
                m00Var2.invalidate();
                gz gzVar = m00Var2.D;
                if (gzVar != null) {
                    gzVar.c();
                }
            }
        });
        m00Var.r.start();
    }

    public final void b() {
        RectF rectF = this.k;
        if (rectF.isEmpty()) {
            this.n = 0.0f;
            this.o = 0.0f;
        } else {
            float fMax = Math.max(0.0f, ((rectF.width() * this.m) - getWidth()) * 0.5f);
            float fMax2 = Math.max(0.0f, ((rectF.height() * this.m) - getHeight()) * 0.5f);
            this.n = Math.max(-fMax, Math.min(fMax, this.n));
            this.o = Math.max(-fMax2, Math.min(fMax2, this.o));
        }
    }

    public final void c() {
        Bitmap bitmap;
        int width = getWidth();
        int height = getHeight();
        RectF rectF = this.k;
        if (width <= 0 || height <= 0 || (bitmap = this.d) == null || bitmap.isRecycled()) {
            rectF.setEmpty();
            return;
        }
        float fMax = Math.max(1.0f, (height - this.x) - this.y);
        float width2 = this.d.getWidth();
        float height2 = this.d.getHeight();
        float f = width;
        float fMin = Math.min(f / width2, fMax / height2);
        float f2 = width2 * fMin;
        float f3 = height2 * fMin;
        float f4 = (f - f2) * 0.5f;
        float fA = z1.a(fMax, f3, 0.5f, this.x);
        rectF.set(f4, fA, f2 + f4, f3 + fA);
    }

    public final void d(Canvas canvas, Bitmap bitmap, float f) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float fMax = Math.max(1.0f, (height - this.x) - this.y);
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        float f2 = width;
        float fMin = Math.min(f2 / width2, fMax / height2);
        float f3 = width2 * fMin;
        float f4 = height2 * fMin;
        float fA = z1.a(f2, f3, 0.5f, f);
        float fA2 = z1.a(fMax, f4, 0.5f, this.x);
        RectF rectF = this.l;
        rectF.set(fA, fA2, f3 + fA, f4 + fA2);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.i);
    }

    public final void e(int i, int i2) {
        if (this.x == i && this.y == i2) {
            return;
        }
        this.x = i;
        this.y = i2;
        c();
        invalidate();
    }

    public final void f(int i) {
        int i2 = 2;
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.p, i == 0 ? 0.0f : (Math.max(1, getWidth()) + (getResources().getDisplayMetrics().density * 14.0f)) * (-i));
        this.q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i == 0 ? 280L : 220L);
        this.q.setInterpolator(i == 0 ? ad0.i : ad0.j);
        this.q.addUpdateListener(new cm(this, i2));
        this.q.addListener(new l00(this, i));
        this.q.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        animate().cancel();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        int width = getWidth();
        float f = getResources().getDisplayMetrics().density * 14.0f;
        if (this.m <= 1.01f && Math.abs(this.p) > 0.5f && width > 0) {
            float f2 = width + f;
            float f3 = this.p;
            if (f3 > 0.0f && this.g && (bitmap3 = this.e) != null) {
                d(canvas, bitmap3, f3 - f2);
            } else if (f3 < 0.0f && this.h && (bitmap2 = this.f) != null) {
                d(canvas, bitmap2, f3 + f2);
            }
        }
        if (!this.w || (bitmap = this.d) == null || bitmap.isRecycled()) {
            return;
        }
        RectF rectF = this.k;
        if (rectF.isEmpty()) {
            return;
        }
        float height = getHeight() * 0.5f;
        Matrix matrix = this.j;
        matrix.reset();
        RectF rectF2 = this.G;
        rectF2.set(0.0f, 0.0f, this.d.getWidth(), this.d.getHeight());
        matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.FILL);
        float f4 = this.m;
        matrix.postScale(f4, f4, width * 0.5f, height);
        matrix.postTranslate(this.n + this.p, this.o);
        canvas.drawBitmap(this.d, matrix, this.i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        c();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        Handler handler = this.B;
        h3 h3Var = this.C;
        int i = 0;
        if (actionMasked == 0) {
            ValueAnimator valueAnimator = this.q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.q = null;
            }
            this.z = motionEvent.getX();
            this.A = motionEvent.getY();
            this.u = false;
            this.v = false;
            this.t = false;
            handler.removeCallbacks(h3Var);
            handler.postDelayed(h3Var, 220L);
        } else if (actionMasked == 5) {
            handler.removeCallbacks(h3Var);
            this.v = true;
        } else if (actionMasked == 2 && !this.u && Math.hypot(motionEvent.getX() - this.z, motionEvent.getY() - this.A) > getResources().getDisplayMetrics().density * 20.0f) {
            handler.removeCallbacks(h3Var);
        }
        ScaleGestureDetector scaleGestureDetector = this.E;
        scaleGestureDetector.onTouchEvent(motionEvent);
        if (!scaleGestureDetector.isInProgress()) {
            this.F.onTouchEvent(motionEvent);
        }
        if (actionMasked == 1 || actionMasked == 3) {
            handler.removeCallbacks(h3Var);
            if (this.u) {
                this.u = false;
                gz gzVar = this.D;
                if (gzVar != null) {
                    GalleryActivity galleryActivity = gzVar.e;
                    if (galleryActivity.b0) {
                        galleryActivity.z0();
                    }
                }
            }
            if (this.s) {
                float width = getWidth() * 0.22f;
                float f = this.p;
                this.s = false;
                if (Math.abs(f) > width) {
                    int i2 = f < 0.0f ? 1 : -1;
                    if ((i2 > 0 && this.h) || (i2 < 0 && this.g)) {
                        i = i2;
                    }
                }
                f(i);
            }
        }
        return true;
    }
}
