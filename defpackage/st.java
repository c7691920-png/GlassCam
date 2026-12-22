package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class st extends View {
    public static final int[] t = {-1, -47814, -13577896, -16087809};
    public static final String[] u = {"BLK", "SHD", "MID", "HI", "WHT"};
    public final qs d;
    public final ht e;
    public final ht f;
    public int g;
    public int h;
    public long i;
    public long j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Path q;
    public final Path r;
    public final RectF s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st(Context context, ht htVar, ht htVar2) {
        super(context);
        qs qsVar = rs.d;
        this.g = 0;
        this.h = -1;
        this.i = 0L;
        this.j = 0L;
        Paint paint = new Paint(1);
        this.k = paint;
        Paint paint2 = new Paint(1);
        this.l = paint2;
        Paint paint3 = new Paint(1);
        this.m = paint3;
        Paint paint4 = new Paint(1);
        this.n = paint4;
        this.o = new Paint(1);
        Paint paint5 = new Paint(1);
        this.p = paint5;
        this.q = new Path();
        this.r = new Path();
        this.s = new RectF();
        this.d = qsVar;
        this.e = htVar;
        this.f = htVar2;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(553648127);
        paint.setStrokeWidth(1.2f);
        paint2.setStyle(style);
        paint2.setColor(956301311);
        paint2.setStrokeWidth(1.5f);
        paint2.setPathEffect(new DashPathEffect(new float[]{10.0f, 8.0f}, 0.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint4.setStyle(Paint.Style.FILL);
        paint5.setColor(-1711276033);
        paint5.setTextSize(ad0.f(context, 10.0f));
        paint5.setTypeface(ad0.m(600));
        paint5.setTextAlign(Paint.Align.CENTER);
    }

    public final void a(Canvas canvas, int i, boolean z) {
        RectF rectF;
        float[] fArrC = rs.c(this.d.a(i));
        Path path = this.q;
        path.reset();
        int i2 = 0;
        while (true) {
            rectF = this.s;
            if (i2 > 64) {
                break;
            }
            float f = i2 / 64.0f;
            float fJ = rs.j(fArrC, f);
            float fWidth = (rectF.width() * f) + rectF.left;
            float fHeight = rectF.bottom - (rectF.height() * fJ);
            if (i2 == 0) {
                path.moveTo(fWidth, fHeight);
            } else {
                path.lineTo(fWidth, fHeight);
            }
            i2++;
        }
        int i3 = t[i];
        Paint paint = this.m;
        if (z) {
            Path path2 = this.r;
            path2.set(path);
            path2.lineTo(rectF.right, rectF.bottom);
            path2.lineTo(rectF.left, rectF.bottom);
            path2.close();
            Paint paint2 = this.n;
            paint2.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, (16777215 & i3) | 939524096, 0, Shader.TileMode.CLAMP));
            canvas.drawPath(path2, paint2);
            paint.setColor(i3);
            paint.setStrokeWidth(ad0.f(getContext(), 2.8f));
        } else {
            paint.setColor((i3 & 16777215) | 1157627904);
            paint.setStrokeWidth(ad0.f(getContext(), 1.5f));
        }
        canvas.drawPath(path, paint);
    }

    public final void b(float f) {
        if (this.h >= 0) {
            RectF rectF = this.s;
            float f2 = 1.0f;
            if (rectF.height() <= 1.0f) {
                return;
            }
            float fHeight = (rectF.bottom - f) / rectF.height();
            if (fHeight < 0.0f) {
                f2 = 0.0f;
            } else if (fHeight <= 1.0f) {
                f2 = fHeight;
            }
            float f3 = this.h * 0.25f;
            if (Math.abs(f2 - f3) < 0.018f) {
                f2 = f3;
            }
            this.d.a(this.g)[this.h] = f2;
            invalidate();
            ht htVar = this.e;
            if (htVar != null) {
                htVar.run();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        Paint paint2;
        String[] strArr;
        super.onDraw(canvas);
        float f2 = ad0.f(getContext(), 16.0f);
        float f3 = ad0.f(getContext(), 14.0f);
        float f4 = ad0.f(getContext(), 22.0f);
        RectF rectF = this.s;
        rectF.set(f2, f3, getWidth() - f2, getHeight() - f4);
        if (rectF.width() <= 10.0f || rectF.height() <= 10.0f) {
            return;
        }
        boolean z = true;
        int i = -15592940;
        canvas.drawRoundRect(rectF, 18.0f, 18.0f, z1.i(1, -15592940));
        int i2 = 1;
        while (true) {
            paint = this.k;
            f = 0.25f;
            if (i2 > 3) {
                break;
            }
            float f5 = i2 * 0.25f;
            float fWidth = (rectF.width() * f5) + rectF.left;
            float fHeight = (rectF.height() * f5) + rectF.top;
            canvas.drawLine(fWidth, rectF.top, fWidth, rectF.bottom, paint);
            canvas.drawLine(rectF.left, fHeight, rectF.right, fHeight, paint);
            i2++;
        }
        canvas.drawRoundRect(rectF, 18.0f, 18.0f, paint);
        canvas.drawLine(rectF.left, rectF.bottom, rectF.right, rectF.top, this.l);
        for (int i3 = 0; i3 < 4; i3++) {
            if (i3 != this.g) {
                a(canvas, i3, false);
            }
        }
        a(canvas, this.g, true);
        float[] fArrA = this.d.a(this.g);
        int i4 = t[this.g];
        float f6 = ad0.f(getContext(), 7.5f);
        int i5 = 0;
        while (true) {
            paint2 = this.p;
            strArr = u;
            if (i5 >= 5) {
                break;
            }
            float fWidth2 = (rectF.width() * i5 * f) + rectF.left;
            float fHeight2 = rectF.bottom - (rectF.height() * fArrA[i5]);
            boolean z2 = i5 == this.h ? z : false;
            Paint paint3 = this.o;
            if (z2) {
                paint3.setStyle(Paint.Style.FILL);
                paint3.setColor((16777215 & i4) | 1140850688);
                canvas.drawCircle(fWidth2, fHeight2, 2.1f * f6, paint3);
            }
            paint3.setStyle(Paint.Style.FILL);
            paint3.setColor(i);
            canvas.drawCircle(fWidth2, fHeight2, z2 ? f6 * 1.25f : f6, paint3);
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setStrokeWidth(ad0.f(getContext(), 2.5f));
            paint3.setColor(i4);
            canvas.drawCircle(fWidth2, fHeight2, z2 ? 1.25f * f6 : f6, paint3);
            canvas.drawText(strArr[i5], fWidth2, getHeight() - ad0.f(getContext(), 4.0f), paint2);
            i5++;
            z = true;
            i = -15592940;
            f = 0.25f;
        }
        if (this.h >= 0) {
            String str = strArr[this.h] + "  " + Math.round(fArrA[this.h] * 100.0f) + "%";
            Paint paint4 = new Paint(paint2);
            paint4.setTextAlign(Paint.Align.LEFT);
            paint4.setColor(i4);
            paint4.setTextSize(ad0.f(getContext(), 11.5f));
            canvas.drawText(str, rectF.left + ad0.f(getContext(), 8.0f), rectF.top + ad0.f(getContext(), 16.0f), paint4);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int i = this.g;
        qs qsVar = this.d;
        float[] fArrA = qsVar.a(i);
        int i2 = -1;
        ht htVar = this.f;
        if (actionMasked != 0) {
            if (actionMasked == 2 && this.h >= 0) {
                b(y);
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - this.j >= 65) {
                    this.j = jUptimeMillis;
                    yh.m(this, 0);
                }
                return true;
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            if (this.h >= 0) {
                this.h = -1;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                invalidate();
                if (htVar != null) {
                    htVar.run();
                }
            }
            return true;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        if (jUptimeMillis2 - this.i < 260) {
            float[] fArrA2 = qsVar.a(this.g);
            for (int i3 = 0; i3 < 5; i3++) {
                fArrA2[i3] = i3 * 0.25f;
            }
            yh.m(this, 1);
            invalidate();
            ht htVar2 = this.e;
            if (htVar2 != null) {
                htVar2.run();
            }
            if (htVar != null) {
                htVar.run();
            }
            this.i = 0L;
            return true;
        }
        this.i = jUptimeMillis2;
        float f = Float.MAX_VALUE;
        for (int i4 = 0; i4 < 5; i4++) {
            RectF rectF = this.s;
            float fHypot = (float) Math.hypot(x - ((rectF.width() * (i4 * 0.25f)) + rectF.left), y - (rectF.bottom - (rectF.height() * fArrA[i4])));
            if (fHypot < f) {
                i2 = i4;
                f = fHypot;
            }
        }
        if (i2 >= 0 && f <= ad0.f(getContext(), 56.0f)) {
            this.h = i2;
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
            yh.m(this, 0);
            b(y);
        }
        return true;
    }
}
