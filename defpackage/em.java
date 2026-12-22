package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import com.ellioxf.smoothcam.MainActivity;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class em extends View {
    public float d;
    public float e;
    public float f;
    public float g;
    public if0 h;
    public int i;
    public long j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Path s;
    public final RectF t;
    public final float u;
    public float v;
    public ValueAnimator w;
    public PathInterpolator x;

    public em(MainActivity mainActivity) {
        super(mainActivity);
        this.d = 0.42f;
        this.e = 0.0f;
        this.f = 0.2f;
        this.g = 1.0f;
        this.i = 0;
        this.j = 0L;
        Paint paint = new Paint(1);
        this.k = paint;
        Paint paint2 = new Paint(1);
        this.l = paint2;
        Paint paint3 = new Paint(1);
        this.m = paint3;
        Paint paint4 = new Paint(1);
        this.n = paint4;
        Paint paint5 = new Paint(1);
        this.o = paint5;
        Paint paint6 = new Paint(1);
        this.p = paint6;
        Paint paint7 = new Paint(1);
        this.q = paint7;
        Paint paint8 = new Paint(1);
        this.r = paint8;
        this.s = new Path();
        this.t = new RectF();
        this.v = -1.0f;
        float f = mainActivity.getResources().getDisplayMetrics().density;
        this.u = f;
        paint.setColor(587202559);
        paint2.setColor(587202559);
        paint2.setStrokeWidth(f);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint3.setColor(1157627903);
        paint3.setStyle(style);
        paint3.setStrokeWidth(1.2f * f);
        paint3.setPathEffect(new DashPathEffect(new float[]{8.0f * f, 6.0f * f}, 0.0f));
        paint4.setColor(-10742);
        paint4.setStyle(style);
        paint4.setStrokeWidth(2.6f * f);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        paint5.setColor(-1996488705);
        paint5.setStrokeWidth(1.4f * f);
        paint6.setColor(-1);
        paint7.setColor(-10742);
        paint8.setColor(-1275068417);
        paint8.setTextSize(f * 10.5f);
    }

    public static float a(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    public final float b(float f) {
        RectF rectF = this.t;
        return (rectF.width() * f) + rectF.left;
    }

    public final float c(float f) {
        RectF rectF = this.t;
        return rectF.bottom - (rectF.height() * ((f - (-0.3f)) / 1.5999999f));
    }

    public final void d(long j) {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PathInterpolator pathInterpolator = new PathInterpolator(this.d, this.e, this.f, this.g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(Math.max(200L, j));
        this.w.addUpdateListener(new cm(this, 0));
        this.w.addListener(new dm(0, this));
        this.w.start();
        this.x = pathInterpolator;
    }

    public final void e(float f, float f2, float f3, float f4) {
        this.d = a(f, 0.0f, 1.0f);
        this.e = a(f2, -0.3f, 1.3f);
        this.f = a(f3, 0.0f, 1.0f);
        this.g = a(f4, -0.3f, 1.3f);
        invalidate();
    }

    public final void f(if0 if0Var) {
        this.h = if0Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        PathInterpolator pathInterpolator;
        float f = this.u;
        float f2 = 12.0f * f;
        RectF rectF = this.t;
        rectF.set(f2, f2, getWidth() - f2, getHeight() - f2);
        canvas.drawRoundRect(rectF, f * 10.0f, 10.0f * f, this.k);
        int i = 1;
        while (true) {
            paint = this.l;
            if (i >= 4) {
                break;
            }
            float fWidth = ((rectF.width() * i) / 4.0f) + rectF.left;
            canvas.drawLine(fWidth, rectF.top, fWidth, rectF.bottom, paint);
            i++;
        }
        canvas.drawLine(rectF.left, c(0.0f), rectF.right, c(0.0f), paint);
        canvas.drawLine(rectF.left, c(1.0f), rectF.right, c(1.0f), paint);
        canvas.drawLine(b(0.0f), c(0.0f), b(1.0f), c(1.0f), this.m);
        Path path = this.s;
        path.reset();
        path.moveTo(b(0.0f), c(0.0f));
        path.cubicTo(b(this.d), c(this.e), b(this.f), c(this.g), b(1.0f), c(1.0f));
        canvas.drawPath(path, this.n);
        float fB = b(0.0f);
        float fC = c(0.0f);
        float fB2 = b(this.d);
        float fC2 = c(this.e);
        Paint paint2 = this.o;
        canvas.drawLine(fB, fC, fB2, fC2, paint2);
        canvas.drawLine(b(1.0f), c(1.0f), b(this.f), c(this.g), paint2);
        Paint paint3 = this.p;
        canvas.drawCircle(b(this.d), c(this.e), f * 9.0f, paint3);
        canvas.drawCircle(b(this.f), c(this.g), 9.0f * f, paint3);
        float f3 = this.v;
        if (f3 >= 0.0f && (pathInterpolator = this.x) != null) {
            canvas.drawCircle(b(this.v), c(pathInterpolator.getInterpolation(f3)), f * 6.0f, this.q);
        }
        float f4 = (f * 6.0f) + rectF.left;
        float f5 = rectF.bottom - (5.0f * f);
        Paint paint4 = this.r;
        canvas.drawText("time →", f4, f5, paint4);
        canvas.drawText(String.format(Locale.US, "(%.2f, %.2f, %.2f, %.2f)", Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g)), (6.0f * f) + rectF.left, (f * 14.0f) + rectF.top, paint4);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0115  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        int i = 2;
        if (actionMasked == 0) {
            float fHypot = (float) Math.hypot(x - b(this.d), y - c(this.e));
            float fHypot2 = (float) Math.hypot(x - b(this.f), y - c(this.g));
            float f = this.u * 28.0f;
            if (fHypot <= fHypot2) {
                if (fHypot < f) {
                    i = 1;
                } else {
                    i = 0;
                }
            } else if (fHypot2 >= f) {
                i = 0;
            }
            this.i = i;
            if (i == 0) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            yh.m(this, 0);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.i == 0) {
                    return false;
                }
                RectF rectF = this.t;
                float fA = a((x - rectF.left) / rectF.width(), 0.0f, 1.0f);
                float fA2 = a((((rectF.bottom - y) / rectF.height()) * 1.5999999f) - 0.3f, -0.3f, 1.3f);
                int i2 = this.i;
                float f2 = i2 == 1 ? this.d : this.f;
                float f3 = i2 == 1 ? this.e : this.g;
                if (i2 == 1) {
                    this.d = fA;
                    this.e = fA2;
                } else {
                    this.f = fA;
                    this.g = fA2;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                int iRound = Math.round(fA * 20.0f);
                int iRound2 = Math.round(fA2 * 20.0f);
                int iRound3 = Math.round(f2 * 20.0f);
                int iRound4 = Math.round(f3 * 20.0f);
                if ((iRound != iRound3 || iRound2 != iRound4) && jUptimeMillis - this.j >= 30) {
                    this.j = jUptimeMillis;
                    yh.m(this, 0);
                }
                invalidate();
                if0 if0Var = this.h;
                if (if0Var != null) {
                    float f4 = this.d;
                    float f5 = this.e;
                    float f6 = this.f;
                    float f7 = this.g;
                    MainActivity mainActivity = if0Var.b;
                    float[] fArr = mainActivity.o2;
                    fArr[0] = f4;
                    fArr[1] = f5;
                    fArr[2] = f6;
                    fArr[3] = f7;
                    TextView textView = mainActivity.y8;
                    if (textView != null) {
                        textView.setText(String.format(Locale.US, "%.2f, %.2f, %.2f, %.2f", Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6), Float.valueOf(f7)));
                    }
                    mainActivity.q3();
                }
                return true;
            }
            if (actionMasked != 3) {
                return true;
            }
        }
        this.i = 0;
        getParent().requestDisallowInterceptTouchEvent(false);
        return true;
    }
}
