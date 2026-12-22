package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class hb0 extends View {
    public static final String[] v = {"RESET", "WARM", "COOL", "TEAL", "ROSE"};
    public static final float[][] w = {new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.04f, 0.14f, 12.0f}, new float[]{-0.02f, 0.1f, -18.0f}, new float[]{-0.04f, 0.18f, -34.0f}, new float[]{0.05f, 0.12f, 26.0f}};
    public static final String[] x = {"LIGHT", "CHROMA", "HUE"};
    public static final int[] y = {-13375770, -12877066, -4160260, -770210, -680437, -14498466, -13375770};
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final RectF n;
    public int o;
    public int p;
    public int q;
    public long r;
    public float s;
    public float t;
    public if0 u;

    public hb0(MainActivity mainActivity) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        this.f = new Paint(1);
        Paint paint3 = new Paint(1);
        this.g = paint3;
        Paint paint4 = new Paint(1);
        this.h = paint4;
        Paint paint5 = new Paint(1);
        this.i = paint5;
        Paint paint6 = new Paint(1);
        this.j = paint6;
        Paint paint7 = new Paint(1);
        this.k = paint7;
        Paint paint8 = new Paint(1);
        this.l = paint8;
        Paint paint9 = new Paint(1);
        this.m = paint9;
        this.n = new RectF();
        this.o = -864197;
        this.p = -1;
        this.q = -1;
        this.r = 0L;
        this.s = -1.0f;
        this.t = -1.0f;
        paint.setColor(956301311);
        paint2.setColor(this.o);
        paint3.setColor(-1996488705);
        paint3.setStrokeWidth(a(1.2f));
        paint4.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint5.setStyle(style);
        paint5.setStrokeWidth(a(1.5f));
        paint5.setColor(Integer.MIN_VALUE);
        paint6.setColor(587202559);
        paint7.setStyle(style);
        paint7.setStrokeWidth(a(1.0f));
        paint8.setColor(-335544321);
        paint8.setTextSize(a(9.5f));
        paint8.setTypeface(ad0.m(700));
        paint9.setColor(-1191182337);
        paint9.setTextSize(a(9.5f));
        paint9.setTypeface(ad0.m(600));
        paint9.setTextAlign(Paint.Align.RIGHT);
    }

    public static void b(float f, int i) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        if (Math.abs(fMax - 0.5f) < 0.018f) {
            fMax = 0.5f;
        }
        if (i == 0) {
            ss0.p = fMax - 0.5f;
        } else if (i != 1) {
            ss0.r = Math.round((fMax - 0.5f) * 360.0f);
        } else {
            ss0.q = (fMax - 0.5f) * 1.6f;
        }
    }

    public final float a(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final void c(if0 if0Var) {
        this.u = if0Var;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0294  */
    /* JADX WARN: Code duplicated, block: B:78:0x0297  */
    /* JADX WARN: Code duplicated, block: B:81:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:85:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:89:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:91:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e7  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        int i3;
        int iRound;
        String strValueOf;
        int iRound2;
        int iRound3;
        String strValueOf2;
        int i4 = 2;
        int i5 = 0;
        int i6 = 1;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float fA = a(4.0f);
        float fA2 = a(22.0f);
        float fA3 = a(5.0f);
        float f2 = width;
        float f3 = ((f2 - (fA * 2.0f)) - (4 * fA3)) / 5;
        this.l.setTextAlign(Paint.Align.CENTER);
        int i7 = 0;
        for (int i8 = 5; i7 < i8; i8 = 5) {
            float f4 = ((f3 + fA3) * i7) + fA;
            this.n.set(f4, fA, f4 + f3, fA + fA2);
            float[] fArr = w[i7];
            boolean z = Math.abs(ss0.p - fArr[0]) < 0.015f && Math.abs(ss0.q - fArr[1]) < 0.02f && Math.abs(ss0.r - fArr[2]) < 1.5f;
            this.j.setColor(z ? (this.o & 16777215) | 1107296256 : 520093695);
            this.k.setColor(z ? this.o : 654311423);
            float f5 = fA2 * 0.5f;
            canvas.drawRoundRect(this.n, f5, f5, this.j);
            canvas.drawRoundRect(this.n, f5, f5, this.k);
            this.l.setColor(z ? this.o : -335544321);
            canvas.drawText(v[i7], this.n.centerX(), a(3.3f) + this.n.centerY(), this.l);
            i7++;
        }
        float fA4 = a(7.0f) + fA2 + fA;
        float fA5 = ((height - fA4) - a(2.0f)) / 3.0f;
        float fA6 = fA + a(52.0f);
        float f6 = f2 - fA;
        float fA7 = f6 - a(36.0f);
        float fMax = Math.max(a(40.0f), fA7 - fA6);
        float f7 = (fMax * 0.5f) + fA6;
        float fA8 = a(5.0f);
        float fA9 = a(6.8f);
        if (Math.abs(fA6 - this.s) > 0.5f || Math.abs(fA7 - this.t) > 0.5f) {
            this.f.setShader(new LinearGradient(fA6, 0.0f, fA7, 0.0f, y, (float[]) null, Shader.TileMode.CLAMP));
            this.s = fA6;
            this.t = fA7;
        }
        int i9 = 0;
        int i10 = 3;
        while (i9 < i10) {
            float f8 = ((i9 + 0.5f) * fA5) + fA4;
            float f9 = (i9 != 0 ? i9 != i6 ? ss0.r / 360.0f : ss0.q / 1.6f : ss0.p) + 0.5f;
            int i11 = (i9 == 0 ? Math.abs(ss0.p) <= 0.002f : i9 == i6 ? Math.abs(ss0.q) <= 0.002f : Math.abs(ss0.r) <= 0.25f) ? i5 : i6;
            this.l.setTextAlign(Paint.Align.LEFT);
            this.l.setColor(i11 != 0 ? -1 : -1325400065);
            canvas.drawText(x[i9], fA, a(3.3f) + f8, this.l);
            float f10 = fA8 * 0.5f;
            float f11 = f8 - f10;
            float f12 = fA9;
            float f13 = f8 + f10;
            this.n.set(fA6, f11, fA7, f13);
            if (i9 == i4) {
                canvas.drawRoundRect(this.n, f10, f10, this.f);
                f = fA4;
            } else {
                canvas.drawRoundRect(this.n, f10, f10, this.d);
                float f14 = (fMax * f9) + fA6;
                f = fA4;
                if (Math.abs(f14 - f7) > a(1.5f)) {
                    this.n.set(Math.min(f7, f14), f11, Math.max(f7, f14), f13);
                    this.e.setColor(this.o);
                    canvas.drawRoundRect(this.n, f10, f10, this.e);
                }
            }
            float f15 = 0.95f * fA8;
            int i12 = i9;
            float f16 = fA;
            float f17 = f7;
            float f18 = fA7;
            canvas.drawLine(f7, f8 - f15, f7, f8 + f15, this.g);
            float f19 = (f9 * fMax) + fA6;
            if (i12 == 2) {
                if (i11 != 0) {
                    i = 3;
                    i2 = 0;
                    i4 = 2;
                    this.h.setColor(Color.HSVToColor(new float[]{((ss0.r % 360.0f) + 360.0f) % 360.0f, 0.85f, 1.0f}));
                } else {
                    i = 3;
                    i2 = 0;
                    i4 = 2;
                }
                canvas.drawCircle(f19, f8, f12, this.h);
                canvas.drawCircle(f19, f8, f12, this.i);
                Paint paint = this.m;
                if (i11 != 0) {
                    i3 = this.o;
                } else {
                    i3 = -2130706433;
                }
                paint.setColor(i3);
                if (i12 != 0) {
                    iRound = Math.round(ss0.p * 100.0f);
                    if (iRound > 0) {
                        strValueOf = z1.l("+", iRound);
                    } else {
                        strValueOf = String.valueOf(iRound);
                    }
                } else if (i12 != 1) {
                    iRound3 = Math.round(ss0.r);
                    StringBuilder sb = new StringBuilder();
                    if (iRound3 > 0) {
                        strValueOf2 = z1.l("+", iRound3);
                    } else {
                        strValueOf2 = String.valueOf(iRound3);
                    }
                    strValueOf = z1.p(sb, strValueOf2, "°");
                } else {
                    iRound2 = Math.round(ss0.q * 100.0f);
                    if (iRound2 > 0) {
                        strValueOf = z1.l("+", iRound2);
                    } else {
                        strValueOf = String.valueOf(iRound2);
                    }
                }
                canvas.drawText(strValueOf, f6, a(3.3f) + f8, this.m);
                i9 = i12 + 1;
                i6 = 1;
                i10 = i;
                i5 = i2;
                fA7 = f18;
                fA9 = f12;
                f7 = f17;
                fA4 = f;
                fA = f16;
            } else {
                i4 = 2;
                i = 3;
                i2 = 0;
            }
            this.h.setColor(-1);
            canvas.drawCircle(f19, f8, f12, this.h);
            canvas.drawCircle(f19, f8, f12, this.i);
            Paint paint2 = this.m;
            if (i11 != 0) {
                i3 = this.o;
            } else {
                i3 = -2130706433;
            }
            paint2.setColor(i3);
            if (i12 != 0) {
                iRound = Math.round(ss0.p * 100.0f);
                if (iRound > 0) {
                    strValueOf = z1.l("+", iRound);
                } else {
                    strValueOf = String.valueOf(iRound);
                }
            } else if (i12 != 1) {
                iRound3 = Math.round(ss0.r);
                StringBuilder sb2 = new StringBuilder();
                if (iRound3 > 0) {
                    strValueOf2 = z1.l("+", iRound3);
                } else {
                    strValueOf2 = String.valueOf(iRound3);
                }
                strValueOf = z1.p(sb2, strValueOf2, "°");
            } else {
                iRound2 = Math.round(ss0.q * 100.0f);
                if (iRound2 > 0) {
                    strValueOf = z1.l("+", iRound2);
                } else {
                    strValueOf = String.valueOf(iRound2);
                }
            }
            canvas.drawText(strValueOf, f6, a(3.3f) + f8, this.m);
            i9 = i12 + 1;
            i6 = 1;
            i10 = i;
            i5 = i2;
            fA7 = f18;
            fA9 = f12;
            f7 = f17;
            fA4 = f;
            fA = f16;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), Math.round(a(112.0f)));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return false;
        }
        float fA = a(4.0f);
        float fA2 = a(7.0f) + a(22.0f) + fA;
        float fA3 = ((height - fA2) - a(2.0f)) / 3.0f;
        float fA4 = a(52.0f) + fA;
        float f = width;
        float fMax = Math.max(a(40.0f), ((f - fA) - a(36.0f)) - fA4);
        if (actionMasked != 0) {
            if (actionMasked == 2 && (i2 = this.p) >= 0) {
                b((x2 - fA4) / fMax, i2);
                invalidate();
                if0 if0Var = this.u;
                if (if0Var != null) {
                    if0Var.d(false);
                }
                return true;
            }
            if ((actionMasked != 1 && actionMasked != 3) || (i = this.p) < 0) {
                return super.onTouchEvent(motionEvent);
            }
            b((x2 - fA4) / fMax, i);
            this.p = -1;
            invalidate();
            if0 if0Var2 = this.u;
            if (if0Var2 != null) {
                if0Var2.d(true);
            }
            return true;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (y2 < fA2) {
            float fA5 = a(5.0f);
            float[] fArr = w[Math.max(0, Math.min(4, (int) ((x2 - fA) / ((((f - (2.0f * fA)) - (4 * fA5)) / 5) + fA5))))];
            ss0.p = fArr[0];
            ss0.q = fArr[1];
            ss0.r = fArr[2];
            yh.m(this, 1);
            invalidate();
            if0 if0Var3 = this.u;
            if (if0Var3 != null) {
                if0Var3.d(true);
            }
            this.p = -1;
            return true;
        }
        int iMax = Math.max(0, Math.min(2, (int) ((y2 - fA2) / fA3)));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iMax == this.q && jCurrentTimeMillis - this.r < 300 && x2 < a(12.0f) + fA4) {
            b(0.5f, iMax);
            yh.m(this, 0);
            invalidate();
            if0 if0Var4 = this.u;
            if (if0Var4 != null) {
                if0Var4.d(true);
            }
            this.p = -1;
            return true;
        }
        this.q = iMax;
        this.r = jCurrentTimeMillis;
        this.p = iMax;
        b((x2 - fA4) / fMax, iMax);
        invalidate();
        if0 if0Var5 = this.u;
        if (if0Var5 != null) {
            if0Var5.d(false);
        }
        return true;
    }
}
