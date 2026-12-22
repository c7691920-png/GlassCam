package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ui1 extends View {
    public final Paint A;
    public final Paint B;
    public final Paint C;
    public final Paint D;
    public final Paint E;
    public final Paint F;
    public final Paint G;
    public final Paint H;
    public final Path I;
    public final RectF J;
    public float K;
    public float L;
    public float M;
    public float N;
    public int O;
    public final float d;
    public mh0 e;
    public float f;
    public float g;
    public float h;
    public float[] i;
    public final float j;
    public int k;
    public float l;
    public boolean m;
    public ValueAnimator n;
    public final x1 o;
    public boolean p;
    public boolean q;
    public float r;
    public float s;
    public int t;
    public int u;
    public long v;
    public float w;
    public final Paint x;
    public final Paint y;
    public final Paint z;

    public ui1(MainActivity mainActivity) {
        super(mainActivity);
        this.f = 0.5f;
        this.g = 10.0f;
        this.h = 1.0f;
        this.i = new float[]{0.5f, 1.0f, 2.0f, 3.0f, 5.0f};
        this.j = 26.0f;
        this.k = -10742;
        this.l = 0.0f;
        this.m = false;
        this.o = new x1(29, this);
        this.p = false;
        this.q = false;
        this.t = -1;
        this.u = -1;
        this.v = 0L;
        this.w = 0.0f;
        Paint paint = new Paint(1);
        this.x = paint;
        Paint paint2 = new Paint(1);
        this.y = paint2;
        Paint paint3 = new Paint(1);
        Paint paint4 = new Paint(1);
        this.z = paint4;
        Paint paint5 = new Paint(1);
        this.A = paint5;
        Paint paint6 = new Paint(1);
        this.B = paint6;
        Paint paint7 = new Paint(1);
        this.C = paint7;
        Paint paint8 = new Paint(1);
        this.D = paint8;
        Paint paint9 = new Paint(1);
        this.E = paint9;
        Paint paint10 = new Paint(1);
        this.F = paint10;
        Paint paint11 = new Paint(1);
        this.G = paint11;
        Paint paint12 = new Paint(1);
        this.H = paint12;
        this.I = new Path();
        this.J = new RectF();
        this.O = 0;
        float f = mainActivity.getResources().getDisplayMetrics().density;
        this.d = f;
        this.O = Math.round(196.0f * f);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-1038871530);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        paint2.setStrokeWidth(1.2f * f);
        paint2.setColor(922746879);
        paint3.setStyle(style);
        paint3.setColor(1377047574);
        paint4.setStyle(style);
        paint4.setColor(-870046682);
        paint5.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint5.setStrokeCap(cap);
        paint5.setStrokeWidth(1.6f * f);
        paint5.setColor(-335544321);
        paint6.setStyle(style2);
        paint6.setStrokeCap(cap);
        paint6.setStrokeWidth(f * 1.0f);
        paint6.setColor(1308622847);
        paint7.setStyle(style);
        paint7.setColor(this.k);
        Paint.Align align = Paint.Align.CENTER;
        paint8.setTextAlign(align);
        paint8.setTypeface(ad0.m(700));
        paint8.setColor(this.k);
        paint9.setTextAlign(align);
        paint9.setTypeface(ad0.m(500));
        paint9.setColor(a(0.78f, this.k));
        paint10.setTextAlign(align);
        paint10.setTypeface(ad0.m(600));
        paint10.setColor(-520093697);
        paint11.setTextAlign(align);
        paint11.setTypeface(ad0.m(400));
        paint11.setColor(2063597567);
        paint12.setTextAlign(align);
        paint12.setTypeface(ad0.m(700));
    }

    public static int a(float f, int i) {
        return (z1.f(Color.alpha(i), f, 255, 0) << 24) | (i & 16777215);
    }

    public static float b(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    public static String e(float f, boolean z) {
        if (f < 0.98f) {
            String strReplace = String.format(Locale.US, "%.1f", Float.valueOf(f)).replace('.', ',');
            if (!z) {
                return strReplace;
            }
            return strReplace + "×";
        }
        float fRound = Math.round(f);
        if (Math.abs(f - fRound) < 0.06f) {
            StringBuilder sb = new StringBuilder();
            sb.append((int) fRound);
            sb.append(z ? "×" : "");
            return sb.toString();
        }
        String strReplace2 = String.format(Locale.US, "%.1f", Float.valueOf(f)).replace('.', ',');
        if (!z) {
            return strReplace2;
        }
        return strReplace2 + "×";
    }

    public final void c() {
        int width = getWidth();
        int height = getHeight();
        float f = width;
        this.K = 0.5f * f;
        float f2 = this.d;
        float fMax = Math.max(f * 0.64f, 235.0f * f2);
        this.M = fMax;
        this.L = (8.0f * f2) + fMax;
        this.N = Math.max(f2 * 24.0f, (height - this.O) - (f2 * 24.0f));
    }

    public final int d(float f) {
        float f2 = Float.MAX_VALUE;
        int i = 0;
        for (int i2 = 0; i2 < this.i.length; i2++) {
            float fAbs = Math.abs((float) Math.log(Math.max(0.1f, f) / Math.max(0.1f, this.i[i2])));
            if (fAbs < f2) {
                i = i2;
                f2 = fAbs;
            }
        }
        return i;
    }

    public final void f(int i) {
        this.k = i;
        this.C.setColor(i);
        this.D.setColor(i);
        this.E.setColor(a(0.78f, i));
        invalidate();
    }

    public final void g(boolean z) {
        x1 x1Var = this.o;
        removeCallbacks(x1Var);
        if (this.m == z) {
            if (z) {
                postDelayed(x1Var, 1500L);
                return;
            }
            return;
        }
        this.m = z;
        mh0 mh0Var = this.e;
        if (mh0Var != null && !z) {
            CaptureResult.Key key = MainActivity.Gb;
            mh0Var.a.u3(true);
        }
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.l, z ? 1.0f : 0.0f);
        this.n = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(z ? 310L : 210L));
        this.n.setInterpolator(z ? ad0.h : ad0.j);
        this.n.addUpdateListener(new cm(this, 7));
        this.n.start();
        if (z) {
            postDelayed(x1Var, 1800L);
        }
    }

    public final void h(mh0 mh0Var) {
        this.e = mh0Var;
    }

    public final float i(float f) {
        return ((float) (Math.log(Math.max(0.1f, f) / Math.max(0.1f, this.h)) / Math.log(2.0d))) * 34.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int length;
        float f2;
        float[] fArr;
        int i;
        double d;
        boolean z;
        double d2;
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        c();
        float f3 = this.l;
        float f4 = this.d;
        float f5 = 1.0f;
        if (f3 > 0.01f) {
            canvas.save();
            canvas.translate(0.0f, (1.0f - f3) * 48.0f * f4);
            int width = getWidth();
            int height = getHeight();
            float fMax = Math.max(0.0f, height - this.O);
            Paint paint = this.x;
            paint.setAlpha((int) (204.0f * f3));
            canvas.save();
            float f6 = width;
            canvas.clipRect(0.0f, 0.0f, f6, fMax);
            canvas.drawCircle(this.K, this.L, this.M, paint);
            Paint paint2 = this.y;
            float f7 = 58.0f;
            paint2.setAlpha((int) (f3 * 58.0f));
            canvas.drawCircle(this.K, this.L, this.M - (0.6f * f4), paint2);
            canvas.restore();
            float f8 = height;
            if (fMax < f8) {
                canvas.drawRect(0.0f, fMax, f6, f8, paint);
            }
            double d3 = 2.0d;
            double dLog = Math.log(this.f) / Math.log(2.0d);
            double dLog2 = Math.log(this.g) / Math.log(2.0d);
            double dCeil = Math.ceil(dLog / 0.1d) * 0.1d;
            float f9 = this.M;
            float f10 = f9 - (6.0f * f4);
            float f11 = f4 * 15.0f;
            float f12 = f9 - f11;
            float f13 = f9 - (21.0f * f4);
            Paint paint3 = this.A;
            paint3.setAlpha((int) (235.0f * f3));
            Paint paint4 = this.B;
            paint4.setAlpha((int) (f3 * 82.0f));
            while (dCeil <= dLog2 + 1.0E-4d) {
                float f14 = f4;
                float fPow = (float) Math.pow(d3, dCeil);
                float fI = i(fPow);
                if (Math.abs(fI) > f7) {
                    d = dCeil;
                    d2 = d3;
                } else {
                    float fB = f5 - b((Math.abs(fI) - 42.0f) / 16.0f, 0.0f, f5);
                    float[] fArr2 = this.i;
                    int length2 = fArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            d = dCeil;
                            z = false;
                            break;
                        }
                        d = dCeil;
                        if (Math.abs(Math.log(fPow / fArr2[i2])) < 0.045d) {
                            z = true;
                            break;
                        } else {
                            i2++;
                            dCeil = d;
                        }
                    }
                    double radians = Math.toRadians(((double) fI) - 90.0d);
                    float fCos = (float) Math.cos(radians);
                    float fSin = (float) Math.sin(radians);
                    float f15 = z ? f13 : f12;
                    Paint paint5 = z ? paint3 : paint4;
                    paint5.setAlpha((int) ((z ? 235 : 82) * f3 * fB));
                    float f16 = this.K;
                    float f17 = this.L;
                    d2 = 2.0d;
                    canvas.drawLine((f10 * fCos) + f16, (f10 * fSin) + f17, (fCos * f15) + f16, (f15 * fSin) + f17, paint5);
                }
                dCeil = d + 0.1d;
                paint4 = paint4;
                paint3 = paint3;
                d3 = d2;
                f4 = f14;
                f7 = 58.0f;
                f5 = 1.0f;
            }
            f = f4;
            Paint paint6 = this.F;
            paint6.setTextSize(f * 13.5f);
            Paint paint7 = this.G;
            paint7.setTextSize(f * 9.5f);
            float f18 = this.M;
            float f19 = f18 - (f * 38.0f);
            float f20 = 52.0f;
            float f21 = f18 - (f * 52.0f);
            float[] fArr3 = this.i;
            int length3 = fArr3.length;
            int i3 = 0;
            while (true) {
                f2 = this.j;
                if (i3 >= length3) {
                    break;
                }
                float f22 = fArr3[i3];
                float fI2 = i(f22);
                if (Math.abs(fI2) > f20) {
                    fArr = fArr3;
                    i = length3;
                } else {
                    fArr = fArr3;
                    i = length3;
                    float fB2 = b((Math.abs(fI2) - 10.0f) / 8.0f, 0.0f, 1.0f) * f3 * (1.0f - b((Math.abs(fI2) - 38.0f) / 14.0f, 0.0f, 1.0f));
                    if (fB2 >= 0.04f) {
                        canvas.save();
                        canvas.rotate(fI2, this.K, this.L);
                        paint6.setAlpha((int) (230.0f * fB2));
                        canvas.drawText(e(f22, false), this.K, this.L - f19, paint6);
                        int iE = z1.e(f2, f22, 10);
                        paint7.setAlpha((int) (fB2 * 122.0f));
                        canvas.drawText(iE + "MM", this.K, this.L - f21, paint7);
                        canvas.restore();
                    }
                }
                i3++;
                fArr3 = fArr;
                length3 = i;
                f20 = 52.0f;
            }
            float f23 = this.L - this.M;
            float f24 = f11 + f23;
            float f25 = (3.0f * f) + f23;
            float f26 = 3.2f * f;
            Path path = this.I;
            path.reset();
            path.moveTo(this.K, f24);
            path.lineTo(this.K - f26, f25);
            path.lineTo(this.K + f26, f25);
            path.close();
            Paint paint8 = this.C;
            int i4 = (int) (255.0f * f3);
            paint8.setAlpha(i4);
            canvas.drawPath(path, paint8);
            Paint paint9 = this.D;
            paint9.setTextSize(16.5f * f);
            paint9.setAlpha(i4);
            canvas.drawText(e(this.h, true), this.K, (f * 40.0f) + (this.L - this.M), paint9);
            int iE2 = z1.e(f2, this.h, 10);
            Paint paint10 = this.E;
            paint10.setTextSize(f * 10.0f);
            paint10.setAlpha((int) (f3 * 200.0f));
            canvas.drawText(iE2 + "MM", this.K, (f * 54.0f) + (this.L - this.M), paint10);
            canvas.restore();
        } else {
            f = f4;
        }
        float fMin = 1.0f - Math.min(1.0f, this.l * 1.8f);
        if (fMin <= 0.02f || (length = this.i.length) == 0) {
            return;
        }
        float f27 = f * 40.0f;
        float f28 = 17.0f * f;
        float f29 = (length - 1) * f27;
        float f30 = (12.0f * f) + (2.0f * f28) + f29;
        float f31 = this.K - (f30 * 0.5f);
        RectF rectF = this.J;
        float f32 = this.N;
        float f33 = 38.0f * f * 0.5f;
        rectF.set(f31, f32 - f33, f30 + f31, f32 + f33);
        int iD = d(this.h);
        float f34 = this.K - (f29 * 0.5f);
        Paint paint11 = this.H;
        paint11.setTextSize(13.0f * f);
        paint11.setShadowLayer(2.5f * f, 0.0f, 1.0f * f, a(fMin, -1442840576));
        Paint.FontMetrics fontMetrics = paint11.getFontMetrics();
        float f35 = (-(fontMetrics.ascent + fontMetrics.descent)) * 0.5f;
        for (int i5 = 0; i5 < length; i5++) {
            float f36 = (i5 * f27) + f34;
            if (i5 == iD) {
                Paint paint12 = this.z;
                paint12.setColor(-652074460);
                paint12.setAlpha((int) (217.0f * fMin));
                canvas.drawCircle(f36, this.N, f28, paint12);
                paint11.setColor(a(fMin, this.k));
                canvas.drawText(e(this.h, true), f36, this.N + f35, paint11);
            } else {
                paint11.setColor(a(fMin, -167772161));
                canvas.drawText(e(this.i[i5], false), f36, this.N + f35, paint11);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x020d, code lost:
    
        r13.t = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0213, code lost:
    
        if (getParent() == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0215, code lost:
    
        getParent().requestDisallowInterceptTouchEvent(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ab, code lost:
    
        if (r1 >= 0.0f) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ce, code lost:
    
        if (r1 <= (r4 + r14.bottom)) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d0, code lost:
    
        r13.s = r0;
        r13.r = r0;
        r13.p = true;
        r13.q = false;
        r13.t = -1;
        removeCallbacks(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01df, code lost:
    
        if (r13.m != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01e1, code lost:
    
        r14 = r13.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e4, code lost:
    
        if (r14.length <= 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e6, code lost:
    
        r1 = 40.0f * r6;
        r3 = r13.K - (((r14.length - 1) * r1) * 0.5f);
        r6 = r6 * 26.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01f9, code lost:
    
        if (r7 >= r13.i.length) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01fb, code lost:
    
        r14 = java.lang.Math.abs(r0 - ((r7 * r1) + r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0206, code lost:
    
        if (r14 >= r6) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0208, code lost:
    
        r6 = r14;
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020a, code lost:
    
        r7 = r7 + 1;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui1.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
