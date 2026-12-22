package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.hardware.camera2.CaptureResult;
import android.view.MotionEvent;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class gr0 extends View {
    public final h3 A;
    public final Paint d;
    public final Paint e;
    public final Path f;
    public final Path g;
    public final RectF h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public RadialGradient l;
    public RadialGradient m;
    public RadialGradient n;
    public LinearGradient o;
    public LinearGradient p;
    public int q;
    public mh0 r;
    public int s;
    public float t;
    public float u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    public gr0(MainActivity mainActivity) {
        super(mainActivity);
        this.d = new Paint(1);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Path();
        this.g = new Path();
        this.h = new RectF();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.q = -1;
        this.s = -1;
        this.x = false;
        this.y = false;
        this.z = Integer.MIN_VALUE;
        this.A = new h3(this, 3);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public static boolean e(RectF rectF, float f, float f2, float f3) {
        float fCenterX = f - rectF.centerX();
        float fCenterY = f2 - rectF.centerY();
        float fWidth = (rectF.width() * 0.5f) + f3;
        return (fCenterY * fCenterY) + (fCenterX * fCenterX) <= fWidth * fWidth;
    }

    public final void a(float f, float f2) {
        float fWidth = this.h.width() * 0.115f;
        float f3 = fWidth * 2.0f;
        float fMax = Math.max(1.0f, this.h.width() - f3);
        float fMax2 = Math.max(1.0f, this.h.height() - f3);
        float fMax3 = Math.max(-1.0f, Math.min(1.0f, (((f - (this.h.left + fWidth)) / fMax) * 2.0f) - 1.0f));
        float fMax4 = Math.max(-1.0f, Math.min(1.0f, (((f2 - (this.h.top + fWidth)) / fMax2) * 2.0f) - 1.0f));
        if (Math.abs(fMax3) < 0.045f) {
            fMax3 = 0.0f;
        }
        if (Math.abs(fMax4) < 0.045f) {
            fMax4 = 0.0f;
        }
        ss0.h = fMax3;
        float f4 = -fMax4;
        ss0.g = f4;
        ss0.j = 0.65f * fMax3;
        ss0.k = f4 * 0.45f;
        int iRound = (Math.round((fMax3 + 1.0f) * 4.0f) * 16) + Math.round((1.0f + fMax4) * 4.0f);
        boolean z = fMax3 == 0.0f && fMax4 == 0.0f;
        if (iRound != this.z) {
            this.z = iRound;
            if (z) {
                yh.m(this, 1);
            } else {
                yh.m(this, 0);
            }
        }
        invalidate();
        mh0 mh0Var = this.r;
        if (mh0Var != null) {
            CaptureResult.Key key = MainActivity.Gb;
            mh0Var.a.t2(false);
        }
    }

    public final void b(float f) {
        float fHeight = this.i.height() * 0.5f;
        float fMax = Math.max(0.0f, Math.min(1.0f, (f - (this.i.left + fHeight)) / Math.max(1.0f, this.i.width() - (2.0f * fHeight))));
        ss0.i = fMax;
        int iRound = Math.round(20.0f * fMax) + 1000;
        boolean z = fMax <= 0.001f || fMax >= 0.999f;
        if (iRound != this.z) {
            this.z = iRound;
            if (z) {
                yh.m(this, 1);
            } else {
                yh.m(this, 0);
            }
        }
        invalidate();
        mh0 mh0Var = this.r;
        if (mh0Var != null) {
            CaptureResult.Key key = MainActivity.Gb;
            mh0Var.a.t2(false);
        }
    }

    public final float c(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final void d(Canvas canvas, RectF rectF, boolean z) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fWidth = rectF.width() * 0.5f * (z ? 0.92f : 1.0f);
        Paint paint = this.d;
        paint.setShader(null);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(z ? -1204668864 : -1910891228);
        canvas.drawCircle(fCenterX, fCenterY, fWidth, paint);
        Paint paint2 = this.e;
        paint2.setColor(1056964607);
        paint2.setStrokeWidth(c(0.85f));
        canvas.drawCircle(fCenterX, fCenterY, fWidth - c(0.5f), paint2);
    }

    public final void f() {
        this.q = ss0.f;
        float fMax = Math.max(1.0f, this.h.width());
        float fMax2 = Math.max(1.0f, this.h.height());
        int i = ss0.d[ss0.g(this.q)];
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        int iArgb = Color.argb(215, iRed, iGreen, iBlue);
        int iArgb2 = Color.argb(115, iRed, iGreen, iBlue);
        RectF rectF = this.h;
        float f = fMax * 0.14f;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.m = new RadialGradient(rectF.left + f, (0.14f * fMax2) + rectF.top, fMax * 0.9f, new int[]{-1430731050, 1214411912, 1581096}, new float[]{0.0f, 0.48f, 1.0f}, tileMode);
        RectF rectF2 = this.h;
        this.l = new RadialGradient(rectF2.right - f, (fMax2 * 0.18f) + rectF2.top, fMax * 0.98f, new int[]{iArgb, iArgb2, 1974312}, new float[]{0.0f, 0.46f, 1.0f}, tileMode);
        RectF rectF3 = this.h;
        this.n = new RadialGradient(rectF3.right - (0.18f * fMax), rectF3.bottom - (0.12f * fMax2), fMax * 0.85f, new int[]{-1440797900, 1427249184, 658448}, new float[]{0.0f, 0.55f, 1.0f}, tileMode);
        RectF rectF4 = this.h;
        this.o = new LinearGradient(0.0f, (fMax2 * 0.38f) + rectF4.top, 0.0f, rectF4.bottom, 0, 2047413007, tileMode);
        RectF rectF5 = this.i;
        float f2 = rectF5.left;
        float fCenterY = rectF5.centerY();
        RectF rectF6 = this.i;
        this.p = new LinearGradient(f2, fCenterY, rectF6.right, rectF6.centerY(), new int[]{1488239816, Color.argb(185, Math.min(255, iRed + 36), Math.min(255, iGreen + 36), Math.min(255, iBlue + 36))}, (float[]) null, tileMode);
    }

    public final void g() {
        invalidate();
    }

    public final void h(mh0 mh0Var) {
        this.r = mh0Var;
    }

    public final void i() {
        if (!this.h.isEmpty()) {
            f();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        if (this.h.isEmpty()) {
            return;
        }
        if (this.q != ss0.f) {
            f();
        }
        RectF rectF = this.j;
        d(canvas, rectF, this.x);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fWidth = rectF.width() * 0.16f;
        Paint paint = this.e;
        paint.setColor(-167772161);
        paint.setStrokeWidth(c(2.0f));
        float f2 = fCenterX - fWidth;
        float f3 = fCenterY - fWidth;
        float f4 = fCenterX + fWidth;
        float f5 = fCenterY + fWidth;
        canvas.drawLine(f2, f3, f4, f5, paint);
        canvas.drawLine(f2, f5, f4, f3, paint);
        float fC = c(22.0f);
        this.f.reset();
        this.f.addRoundRect(this.h, fC, fC, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.f);
        this.d.setShader(null);
        this.d.setStyle(Paint.Style.FILL);
        this.d.setColor(-350544347);
        canvas.drawRect(this.h, this.d);
        this.d.setShader(this.n);
        canvas.drawRect(this.h, this.d);
        this.d.setShader(this.m);
        canvas.drawRect(this.h, this.d);
        this.d.setShader(this.l);
        canvas.drawRect(this.h, this.d);
        this.d.setShader(this.o);
        canvas.drawRect(this.h, this.d);
        this.d.setShader(null);
        float fWidth2 = this.h.width() * 0.115f;
        float f6 = 2.0f * fWidth2;
        float fWidth3 = this.h.width() - f6;
        float fHeight = this.h.height() - f6;
        float f7 = 8;
        float f8 = fWidth3 / f7;
        float f9 = fHeight / f7;
        float fC2 = c(1.22f);
        float fMax = Math.max(-1.0f, Math.min(1.0f, ss0.h));
        float fMax2 = Math.max(-1.0f, Math.min(1.0f, -ss0.g));
        RectF rectF2 = this.h;
        float f10 = (((fMax * 0.5f) + 0.5f) * fWidth3) + rectF2.left + fWidth2;
        float f11 = (((fMax2 * 0.5f) + 0.5f) * fHeight) + rectF2.top + fWidth2;
        int i = 0;
        while (true) {
            if (i >= 9) {
                break;
            }
            float f12 = (i * f9) + this.h.top + fWidth2;
            int i2 = 0;
            for (int i3 = 9; i2 < i3; i3 = 9) {
                float f13 = (i2 * f8) + this.h.left + fWidth2;
                if (i2 == 4 && i == 4) {
                    this.e.setColor(2030043135);
                    this.e.setStrokeWidth(c(0.95f));
                    canvas.drawCircle(f13, f12, c(2.3f), this.e);
                    f = fWidth3;
                } else {
                    f = fWidth3;
                    this.d.setColor(Color.argb(Math.round(Math.max(0.28f, Math.min(0.92f, (Math.max(0.0f, 1.0f - (((float) Math.hypot(f13 - f10, f12 - f11)) / (Math.max(1.0f, this.h.width()) * 0.48f))) * 0.45f) + ((i2 == 0 || i == 8) ? 0.16f : 0.0f) + 0.42f)) * 255.0f), 255, 255, 255));
                    canvas.drawCircle(f13, f12, fC2, this.d);
                }
                i2++;
                f9 = f9;
                f8 = f8;
                f11 = f11;
                fWidth3 = f;
            }
            i++;
            fWidth3 = fWidth3;
        }
        float f14 = fWidth3;
        float f15 = f11;
        if (ss0.f == 0 || ss0.i()) {
            z = false;
        } else {
            float[] fArr = ss0.e[ss0.g(ss0.f)];
            RectF rectF3 = this.h;
            float f16 = (((fArr[1] * 0.5f) + 0.5f) * f14) + rectF3.left + fWidth2;
            float f17 = rectF3.top + fWidth2;
            z = false;
            float f18 = ((((-fArr[0]) * 0.5f) + 0.5f) * fHeight) + f17;
            this.d.setColor(-1426063361);
            canvas.drawCircle(f16, f18, c(2.6f), this.d);
        }
        float fC3 = c(this.s == 0 ? 7.8f : 6.6f);
        this.d.setColor(1040187391);
        canvas.drawCircle(f10, f15, c(3.4f) + fC3, this.d);
        this.d.setColor(1375731712);
        canvas.drawCircle(f10, c(0.9f) + f15, c(0.7f) + fC3, this.d);
        this.d.setColor(-1);
        canvas.drawCircle(f10, f15, fC3, this.d);
        canvas.restore();
        this.e.setColor(1090519039);
        this.e.setStrokeWidth(c(0.9f));
        canvas.drawRoundRect(this.h, fC, fC, this.e);
        float fHeight2 = this.i.height() * 0.5f;
        this.d.setStyle(Paint.Style.FILL);
        this.d.setShader(null);
        this.d.setColor(2015043110);
        canvas.drawRoundRect(this.i, fHeight2, fHeight2, this.d);
        float fMax3 = Math.max(0.0f, Math.min(1.0f, ss0.i));
        RectF rectF4 = this.i;
        float f19 = rectF4.left + fHeight2;
        float f20 = (((rectF4.right - fHeight2) - f19) * fMax3) + f19;
        float fCenterY2 = rectF4.centerY();
        if (fMax3 > 0.01f) {
            RectF rectF5 = this.i;
            RectF rectF6 = new RectF(rectF5.left, rectF5.top, Math.min(rectF5.right, f20 + fHeight2), this.i.bottom);
            this.d.setShader(this.p);
            canvas.drawRoundRect(rectF6, fHeight2, fHeight2, this.d);
            this.d.setShader(null);
        }
        this.e.setColor(1124073471);
        this.e.setStrokeWidth(c(0.8f));
        canvas.drawRoundRect(this.i, fHeight2, fHeight2, this.e);
        float fC4 = fHeight2 - c(1.5f);
        this.d.setColor(1207959552);
        canvas.drawCircle(f20, c(0.6f) + fCenterY2, c(0.6f) + fC4, this.d);
        this.d.setColor(-1);
        canvas.drawCircle(f20, fCenterY2, fC4, this.d);
        d(canvas, this.k, this.y);
        float fCenterX2 = this.k.centerX();
        float fCenterY3 = this.k.centerY();
        this.e.setColor((ss0.f != 0 || ss0.l()) ? z : true ? 1761607679 : -167772161);
        this.e.setStrokeWidth(c(1.9f));
        float fWidth4 = this.k.width() * 0.23f;
        RectF rectF7 = new RectF(fCenterX2 - fWidth4, fCenterY3 - fWidth4, fCenterX2 + fWidth4, fCenterY3 + fWidth4);
        this.g.reset();
        this.g.addArc(rectF7, -155.0f, 295.0f);
        canvas.drawPath(this.g, this.e);
        double radians = (float) Math.toRadians(-155.0d);
        float fCos = (((float) Math.cos(radians)) * fWidth4) + fCenterX2;
        float fSin = (((float) Math.sin(radians)) * fWidth4) + fCenterY3;
        float fC5 = c(4.2f);
        canvas.drawLine(fCos, fSin, (0.85f * fC5) + fCos, fSin - (0.35f * fC5), this.e);
        canvas.drawLine(fCos, fSin, fCos - (0.25f * fC5), fSin - (fC5 * 0.95f), this.e);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), Math.round(c(156.0f)));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = i;
        float f2 = f * 0.5f;
        float fMin = Math.min(c(112.0f), Math.max(c(94.0f), 0.31f * f));
        float fC = c(4.0f);
        RectF rectF = this.h;
        float f3 = fMin * 0.5f;
        rectF.set(f2 - f3, fC, f3 + f2, fC + fMin);
        float fMax = Math.max(fMin * 0.94f, c(104.0f));
        float fC2 = c(20.0f);
        float fC3 = c(10.0f) + rectF.bottom;
        float f4 = fMax * 0.5f;
        this.i.set(f2 - f4, fC3, f2 + f4, fC2 + fC3);
        float fCenterY = rectF.centerY();
        float fC4 = c(22.0f);
        float fMax2 = Math.max(c(34.0f), rectF.left * 0.44f);
        float f5 = fCenterY - fC4;
        float f6 = fCenterY + fC4;
        this.j.set(fMax2 - fC4, f5, fMax2 + fC4, f6);
        float fC5 = f - c(34.0f);
        float f7 = rectF.right;
        float fMin2 = Math.min(fC5, ((f - f7) * 0.56f) + f7);
        this.k.set(fMin2 - fC4, f5, fMin2 + fC4, f6);
        f();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mh0 mh0Var;
        mh0 mh0Var2;
        boolean zE;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.s = -1;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.t = x;
            this.u = y;
            if (e(this.j, x, y, c(10.0f))) {
                this.s = 2;
                this.x = true;
                yh.m(this, 0);
                invalidate();
                return true;
            }
            if (e(this.k, x, y, c(10.0f))) {
                this.s = 3;
                this.y = true;
                yh.m(this, 0);
                invalidate();
                return true;
            }
            if (this.h.contains(x, y)) {
                this.s = 0;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                postDelayed(this.A, 650L);
                this.z = Integer.MIN_VALUE;
                a(x, y);
                return true;
            }
            if (x >= this.i.left - c(12.0f)) {
                if (x <= c(12.0f) + this.i.right && y >= this.i.top - c(10.0f)) {
                    if (y <= c(10.0f) + this.i.bottom) {
                        this.s = 1;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.z = Integer.MIN_VALUE;
                        b(x);
                        return true;
                    }
                }
            }
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.s < 0) {
                    return false;
                }
                if (Math.abs(x - this.t) > c(6.0f) || Math.abs(y - this.u) > c(6.0f)) {
                    this.v = true;
                    removeCallbacks(this.A);
                }
                int i = this.s;
                if (i == 0 && !this.w) {
                    a(x, y);
                } else if (i == 1) {
                    b(x);
                } else if (i == 2) {
                    boolean zE2 = e(this.j, x, y, c(14.0f));
                    if (zE2 != this.x) {
                        this.x = zE2;
                        invalidate();
                    }
                } else if (i == 3 && (zE = e(this.k, x, y, c(14.0f))) != this.y) {
                    this.y = zE;
                    invalidate();
                }
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        removeCallbacks(this.A);
        boolean z = motionEvent.getActionMasked() == 1;
        int i2 = this.s;
        if (i2 == 2) {
            boolean z2 = z && this.x;
            this.x = false;
            this.s = -1;
            invalidate();
            if (z2 && (mh0Var2 = this.r) != null) {
                CaptureResult.Key key = MainActivity.Gb;
                mh0Var2.a.R3(false);
            }
            return true;
        }
        if (i2 != 3) {
            if ((i2 == 0 || i2 == 1) && (mh0Var = this.r) != null) {
                CaptureResult.Key key2 = MainActivity.Gb;
                mh0Var.a.t2(true);
            }
            this.s = -1;
            invalidate();
            return true;
        }
        boolean z3 = z && this.y;
        this.y = false;
        this.s = -1;
        invalidate();
        if (z3) {
            if (ss0.f == 0 || !ss0.i()) {
                synchronized (ss0.class) {
                    ss0.n(ss0.f);
                }
            } else {
                ss0.m();
            }
            i();
            mh0 mh0Var3 = this.r;
            if (mh0Var3 != null) {
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity = mh0Var3.a;
                mainActivity.d3();
                mainActivity.t2(true);
            }
        }
        return true;
    }
}
