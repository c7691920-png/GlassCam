package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class hp0 extends View implements SensorEventListener {
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public boolean m;
    public float n;
    public float o;
    public ValueAnimator p;
    public ValueAnimator q;
    public SensorManager r;
    public x1 s;
    public float t;

    public hp0(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = new Paint(1);
        this.f = new RectF();
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0;
        this.m = false;
        this.n = 0.0f;
        this.o = 0.0f;
        this.t = -1.0f;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        setClickable(true);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(460L);
        this.q.setInterpolator(new DecelerateInterpolator(2.2f));
        this.q.addUpdateListener(new gp0(this, 0));
        this.q.start();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        Sensor defaultSensor;
        super.onAttachedToWindow();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 6.2831855f);
        this.p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(6400L);
        this.p.setInterpolator(new LinearInterpolator());
        this.p.setRepeatCount(-1);
        this.p.addUpdateListener(new gp0(this, 1));
        this.p.start();
        try {
            SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
            this.r = sensorManager;
            if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(1)) == null) {
                return;
            }
            this.r.registerListener(this, defaultSensor, 2);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        try {
            SensorManager sensorManager = this.r;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
        } catch (Throwable unused) {
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        hp0 hp0Var = this;
        float width = getWidth();
        float height = getHeight();
        float f3 = width * 0.5f;
        float f4 = height * 0.5f;
        float fMin = Math.min(width, height) / 132.0f;
        float fAbs = Math.abs(width - hp0Var.t);
        Paint paint = hp0Var.e;
        if (fAbs > 0.5f && width > 0.0f) {
            paint.setShader(new RadialGradient(f3, f4, fMin * 62.0f, new int[]{687855114, 285212671, 0}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            hp0Var.t = width;
        }
        float f5 = 0.45f;
        paint.setAlpha(Math.round(((hp0Var.h * 0.45f) + 0.55f) * 255.0f));
        canvas.drawCircle(f3, f4, fMin * 62.0f, paint);
        float f6 = hp0Var.j * 4.5f * fMin;
        float f7 = hp0Var.k * 4.5f * fMin;
        float fCos = 1.0f - ((0.5f - (((float) Math.cos(hp0Var.g)) * 0.5f)) * 0.06f);
        float fSin = 1.0f - (((float) Math.sin(((double) hp0Var.h) * 3.141592653589793d)) * 0.24f);
        Paint paint2 = hp0Var.d;
        paint2.setStyle(Paint.Style.STROKE);
        float f8 = fMin * 1.4f;
        paint2.setStrokeWidth(f8);
        paint2.setColor(-14145492);
        canvas.drawCircle(f3, f4, 58.0f * fMin, paint2);
        paint2.setStrokeWidth(fMin * 1.0f);
        int i = 0;
        while (true) {
            int i2 = 654311423;
            if (i >= 24) {
                break;
            }
            float f9 = fSin;
            double d = (((double) i) * 0.2617993877991494d) + ((double) (hp0Var.g * 0.12f));
            int i3 = i % 6;
            float f10 = (i3 == 0 ? 52.5f : 54.5f) * fMin;
            float f11 = 57.5f * fMin;
            if (i3 == 0) {
                i2 = 1493172223;
            }
            paint2.setColor(i2);
            canvas.drawLine((((float) Math.cos(d)) * f10) + f3, (((float) Math.sin(d)) * f10) + f4, (((float) Math.cos(d)) * f11) + f3, (((float) Math.sin(d)) * f11) + f4, paint2);
            i++;
            f4 = f4;
            f8 = f8;
            fMin = fMin;
            f3 = f3;
            fSin = f9;
            f5 = 0.45f;
            hp0Var = this;
        }
        float f12 = f4;
        float f13 = f8;
        float f14 = f5;
        float f15 = fSin;
        float f16 = fMin;
        float f17 = f3;
        float f18 = (f6 * f14) + f17;
        float f19 = (f14 * f7) + f12;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-15527146);
        float f20 = f16 * 43.0f;
        Canvas canvas2 = canvas;
        canvas2.drawCircle(f18, f19, f20, paint2);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f13);
        paint2.setColor(-12961216);
        canvas2.drawCircle(f18, f19, f20 * fCos, paint2);
        float fSin2 = f16 * 23.0f * f15 * (this.l == 2 ? (((float) Math.sin(this.g * 2.0f)) * 0.16f) + 0.86f : 1.0f);
        paint2.setStrokeWidth(f16 * 1.25f);
        paint2.setColor(this.l == 2 ? -855648758 : 1442840575);
        float f21 = (this.h * 0.55f) + (this.g * 0.25f);
        int i4 = 0;
        while (i4 < 6) {
            double d2 = (((double) i4) * 1.0471975511965976d) + ((double) f21);
            double d3 = 1.3962634015954636d + d2;
            canvas.drawLine(z1.A((float) Math.cos(d2), 41.0f, f16, f18), z1.A((float) Math.sin(d2), 41.0f, f16, f19), (((float) Math.cos(d3)) * fSin2) + f18, (((float) Math.sin(d3)) * fSin2) + f19, paint2);
            i4++;
            canvas2 = canvas2;
            f19 = f19;
            f18 = f18;
            f17 = f17;
            f21 = f21;
        }
        Canvas canvas3 = canvas2;
        float f22 = f19;
        float f23 = f18;
        float f24 = f17 + f6;
        float f25 = f12 + f7;
        int i5 = this.l;
        if (i5 == 0) {
            RectF rectF = this.f;
            float f26 = f16 * 31.0f;
            rectF.set(f24 - f26, f25 - f26, f24 + f26, f26 + f25);
            paint2.setStrokeWidth(f16 * 1.6f);
            paint2.setColor(-1191193078);
            float degrees = ((float) Math.toDegrees(this.g)) - 90.0f;
            f = f22;
            int i6 = -10742;
            canvas.drawArc(rectF, degrees, 56.0f, false, paint2);
            canvas.drawArc(rectF, degrees + 180.0f, 56.0f, false, paint2);
            canvas.save();
            float f27 = (this.j * 14.0f) + (-this.i);
            canvas3.rotate(f27, f24, f25);
            boolean z = Math.abs(f27) < 3.5f;
            paint2.setStrokeWidth(f16 * 1.9f);
            if (!z) {
                i6 = -855309;
            }
            paint2.setColor(i6);
            float f28 = f16 * 21.0f;
            float f29 = f16 * 7.0f;
            canvas.drawLine(f24 - f28, f25, f24 - f29, f25, paint2);
            canvas.drawLine(f24 + f29, f25, f24 + f28, f25, paint2);
            paint2.setStyle(Paint.Style.FILL);
            canvas3.drawCircle(f24, f25, f16 * 3.2f, paint2);
            canvas.restore();
            f2 = f16;
        } else {
            f = f22;
            if (i5 == 1) {
                paint2.setStyle(Paint.Style.FILL);
                int i7 = 0;
                while (i7 < 4) {
                    double d4 = i7;
                    double d5 = (d4 * 1.57d) + (((0.25d * d4) + 0.7d) * ((double) this.g));
                    float f30 = i7;
                    float fX = z1.x(f30, 2.2f, 6.0f, f16);
                    float f31 = f16;
                    float fCos2 = (((f30 * 3.5f) + 16.0f) * ((float) Math.cos(d5)) * f31) + f24;
                    float fSin3 = (((f30 * 2.5f) + 15.0f) * ((float) Math.sin(d5 * 1.1d)) * f31) + f25;
                    paint2.setColor(i7 % 2 == 0 ? 822072842 : 654311423);
                    canvas3.drawCircle(fCos2, fSin3, fX, paint2);
                    i7++;
                    f16 = f31;
                }
                f2 = f16;
                float fC = z1.C(this.h, 0.14f, (((float) Math.cos(this.g * 2.0f)) * 0.08f) + 0.94f, f2 * 15.0f);
                float f32 = f2 * 5.5f;
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(f2 * 1.8f);
                paint2.setColor(-10742);
                float f33 = f24 - fC;
                float f34 = f25 - fC;
                float f35 = f34 + f32;
                canvas.drawLine(f33, f35, f33, f34, paint2);
                float f36 = f33 + f32;
                canvas.drawLine(f33, f34, f36, f34, paint2);
                float f37 = f24 + fC;
                float f38 = f37 - f32;
                canvas.drawLine(f38, f34, f37, f34, paint2);
                canvas.drawLine(f37, f34, f37, f35, paint2);
                float f39 = fC + f25;
                float f40 = f39 - f32;
                canvas.drawLine(f33, f40, f33, f39, paint2);
                canvas.drawLine(f33, f39, f36, f39, paint2);
                canvas.drawLine(f38, f39, f37, f39, paint2);
                canvas.drawLine(f37, f39, f37, f40, paint2);
                paint2.setStyle(Paint.Style.FILL);
                canvas3.drawCircle(f24, f25, f2 * 2.8f, paint2);
            } else {
                f2 = f16;
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(f2 * 1.8f);
                paint2.setColor(-855309);
                canvas3.drawCircle(f24, f25, fSin2, paint2);
                paint2.setStyle(Paint.Style.FILL);
                paint2.setColor(-10742);
                canvas3.drawCircle(f24, f25, f2 * 5.5f * f15, paint2);
            }
        }
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(1224736767);
        float f41 = f2 * 14.0f;
        canvas3.drawCircle((f6 * 0.3f) + (f23 - f41), (0.3f * f7) + (f - (f2 * 15.0f)), 3.2f * f2, paint2);
        paint2.setColor(607698424);
        canvas3.drawCircle(((16.0f * f2) + f23) - (f6 * 0.25f), (f + f41) - (f7 * 0.25f), f2 * 4.5f, paint2);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        if (sensorEvent == null || (fArr = sensorEvent.values) == null || fArr.length < 2) {
            return;
        }
        float fMax = Math.max(-35.0f, Math.min(35.0f, (float) Math.toDegrees(Math.atan2(fArr[0], Math.max(0.5f, Math.abs(fArr[1]))))));
        float f = this.i;
        this.i = z1.a(fMax, f, 0.14f, f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float fMax = Math.max(1.0f, getWidth());
        float fMax2 = Math.max(1.0f, getHeight());
        if (actionMasked == 0) {
            this.n = motionEvent.getX();
            this.o = motionEvent.getY();
            this.m = true;
            this.j = Math.max(-1.0f, Math.min(1.0f, ((this.n / fMax) - 0.5f) * 2.0f));
            this.k = Math.max(-1.0f, Math.min(1.0f, ((this.o / fMax2) - 0.5f) * 2.0f));
            invalidate();
            return true;
        }
        if (actionMasked == 2) {
            this.j = Math.max(-1.0f, Math.min(1.0f, ((motionEvent.getX() / fMax) - 0.5f) * 2.0f));
            this.k = Math.max(-1.0f, Math.min(1.0f, ((motionEvent.getY() / fMax2) - 0.5f) * 2.0f));
            invalidate();
            return true;
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return super.onTouchEvent(motionEvent);
        }
        this.m = false;
        if (actionMasked == 1 && ((float) Math.hypot(motionEvent.getX() - this.n, motionEvent.getY() - this.o)) < fMax * 0.22f) {
            yh.m(this, 1);
            this.l = (this.l + 1) % 3;
            a();
            x1 x1Var = this.s;
            if (x1Var != null) {
                x1Var.run();
            }
        }
        return true;
    }
}
