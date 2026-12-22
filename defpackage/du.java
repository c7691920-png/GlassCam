package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class du extends View {
    public static final String[] q = {"RESET", "FUJI", "BLEACH", "GLOW", "SILVER"};
    public static final float[][] r = {new float[]{0.0f, 0.0f, 0.0f, 0.0f}, new float[]{0.22f, 0.35f, 0.22f, 0.18f}, new float[]{0.65f, 0.15f, 0.28f, 0.3f}, new float[]{0.0f, 0.75f, 0.14f, 0.2f}, new float[]{0.5f, 0.3f, 0.45f, 0.42f}};
    public static final String[] s = {"BLEACH", "BLOOM", "GRAIN", "VIGNETTE"};
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final RectF k;
    public int l;
    public int m;
    public int n;
    public long o;
    public if0 p;

    public du(MainActivity mainActivity) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint(1);
        this.g = paint4;
        Paint paint5 = new Paint(1);
        this.h = paint5;
        Paint paint6 = new Paint(1);
        this.i = paint6;
        Paint paint7 = new Paint(1);
        this.j = paint7;
        this.k = new RectF();
        this.l = -864197;
        this.m = -1;
        this.n = -1;
        this.o = 0L;
        paint.setColor(956301311);
        paint2.setColor(this.l);
        paint3.setColor(-1);
        paint4.setColor(587202559);
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeWidth(a(1.0f));
        paint6.setColor(-335544321);
        paint6.setTextSize(a(9.5f));
        paint6.setTypeface(ad0.m(700));
        paint7.setColor(-1191182337);
        paint7.setTextSize(a(9.5f));
        paint7.setTypeface(ad0.m(600));
        paint7.setTextAlign(Paint.Align.RIGHT);
    }

    public static void c(float f, int i) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        if (i == 0) {
            ss0.l = fMax;
            return;
        }
        if (i == 1) {
            ss0.m = fMax;
        } else if (i != 2) {
            ss0.o = fMax;
        } else {
            ss0.n = fMax;
        }
    }

    public final float a(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final void b(if0 if0Var) {
        this.p = if0Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float fA = a(4.0f);
        float fA2 = a(22.0f);
        float fA3 = a(5.0f);
        float f2 = width;
        int i3 = 5;
        float f3 = ((f2 - (fA * 2.0f)) - (4 * fA3)) / 5;
        this.i.setTextAlign(Paint.Align.CENTER);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = 2;
            i2 = 1;
            if (i5 >= i3) {
                break;
            }
            float f4 = ((f3 + fA3) * i5) + fA;
            this.k.set(f4, fA, f4 + f3, fA + fA2);
            float[] fArr = r[i5];
            i2 = (Math.abs(ss0.l - fArr[0]) >= 0.02f || Math.abs(ss0.m - fArr[1]) >= 0.02f || Math.abs(ss0.n - fArr[2]) >= 0.02f || Math.abs(ss0.o - fArr[3]) >= 0.02f) ? 0 : 1;
            this.g.setColor(i2 != 0 ? (this.l & 16777215) | 1107296256 : 520093695);
            this.h.setColor(i2 != 0 ? this.l : 654311423);
            float f5 = fA2 * 0.5f;
            canvas.drawRoundRect(this.k, f5, f5, this.g);
            canvas.drawRoundRect(this.k, f5, f5, this.h);
            this.i.setColor(i2 != 0 ? this.l : -335544321);
            canvas.drawText(q[i5], this.k.centerX(), a(3.3f) + this.k.centerY(), this.i);
            i5++;
            i3 = 5;
        }
        float fA4 = a(7.0f) + fA2 + fA;
        float fA5 = ((height - fA4) - a(2.0f)) / 4.0f;
        float fA6 = a(56.0f) + fA;
        float f6 = f2 - fA;
        float fA7 = f6 - a(30.0f);
        float fMax = Math.max(a(40.0f), fA7 - fA6);
        float fA8 = a(4.5f);
        float fA9 = a(6.5f);
        int i6 = 4;
        while (i4 < i6) {
            float f7 = ((i4 + 0.5f) * fA5) + fA4;
            if (i4 == 0) {
                f = ss0.l;
            } else if (i4 != i2) {
                f = i4 != i ? ss0.o : ss0.n;
            } else {
                f = ss0.m;
            }
            this.i.setTextAlign(Paint.Align.LEFT);
            this.i.setColor(f > 0.001f ? -1 : -1325400065);
            float f8 = fA5;
            canvas.drawText(s[i4], fA, a(3.3f) + f7, this.i);
            float f9 = fA8 * 0.5f;
            float f10 = f7 - f9;
            float f11 = fA4;
            float f12 = f7 + f9;
            this.k.set(fA6, f10, fA7, f12);
            float f13 = fA;
            canvas.drawRoundRect(this.k, f9, f9, this.d);
            float f14 = (fMax * f) + fA6;
            if (f > 0.002f) {
                this.k.set(fA6, f10, f14, f12);
                this.e.setColor(this.l);
                canvas.drawRoundRect(this.k, f9, f9, this.e);
            }
            canvas.drawCircle(f14, f7, fA9, this.f);
            this.j.setColor(f > 0.001f ? this.l : -2130706433);
            canvas.drawText(String.valueOf(Math.round(f * 100.0f)), f6, a(3.3f) + f7, this.j);
            i4++;
            fA5 = f8;
            fA4 = f11;
            fA = f13;
            i2 = 1;
            i6 = 4;
            i = 2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), Math.round(a(122.0f)));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return false;
        }
        float fA = a(4.0f);
        float fA2 = a(7.0f) + a(22.0f) + fA;
        float fA3 = ((height - fA2) - a(2.0f)) / 4.0f;
        float fA4 = a(56.0f) + fA;
        float f = width;
        float fMax = Math.max(a(40.0f), ((f - fA) - a(30.0f)) - fA4);
        if (actionMasked != 0) {
            if (actionMasked == 2 && (i2 = this.m) >= 0) {
                c((x - fA4) / fMax, i2);
                invalidate();
                if0 if0Var = this.p;
                if (if0Var != null) {
                    if0Var.d(false);
                }
                return true;
            }
            if ((actionMasked != 1 && actionMasked != 3) || (i = this.m) < 0) {
                return super.onTouchEvent(motionEvent);
            }
            c((x - fA4) / fMax, i);
            this.m = -1;
            invalidate();
            if0 if0Var2 = this.p;
            if (if0Var2 != null) {
                if0Var2.d(true);
            }
            return true;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (y < fA2) {
            float fA5 = a(5.0f);
            float[] fArr = r[Math.max(0, Math.min(4, (int) ((x - fA) / ((((f - (2.0f * fA)) - (4 * fA5)) / 5) + fA5))))];
            ss0.l = fArr[0];
            ss0.m = fArr[1];
            ss0.n = fArr[2];
            ss0.o = fArr[3];
            yh.m(this, 1);
            invalidate();
            if0 if0Var3 = this.p;
            if (if0Var3 != null) {
                if0Var3.d(true);
            }
            this.m = -1;
            return true;
        }
        int iMax = Math.max(0, Math.min(3, (int) ((y - fA2) / fA3)));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iMax == this.n && jCurrentTimeMillis - this.o < 300 && Math.abs(x - fA4) < a(24.0f)) {
            c(0.0f, iMax);
            yh.m(this, 0);
            invalidate();
            if0 if0Var4 = this.p;
            if (if0Var4 != null) {
                if0Var4.d(true);
            }
            this.m = -1;
            return true;
        }
        this.n = iMax;
        this.o = jCurrentTimeMillis;
        this.m = iMax;
        c((x - fA4) / fMax, iMax);
        invalidate();
        if0 if0Var5 = this.p;
        if (if0Var5 != null) {
            if0Var5.d(false);
        }
        return true;
    }
}
