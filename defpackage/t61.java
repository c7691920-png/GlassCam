package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t61 extends View {
    public boolean A;
    public final float B;
    public Bitmap d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Matrix i;
    public final Path j;
    public final Path k;
    public final RectF l;
    public final float[] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final float[] q;
    public final float[] r;
    public final float[] s;
    public final float[] t;
    public final float[] u;
    public final float[] v;
    public float w;
    public float x;
    public float y;
    public long z;

    public t61(Context context) {
        super(context);
        this.e = new Paint(3);
        this.f = new Paint(1);
        Paint paint = new Paint(1);
        this.g = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.i = new Matrix();
        this.j = new Path();
        this.k = new Path();
        this.l = new RectF();
        this.m = new float[8];
        this.n = new float[8];
        this.o = new float[3];
        this.p = new float[3];
        this.q = new float[3];
        this.r = new float[9];
        this.s = new float[9];
        this.t = new float[9];
        this.u = new float[9];
        this.v = new float[2];
        this.w = 0.0f;
        this.x = 1.0E-6f;
        this.y = 1.0E-6f;
        this.z = 0L;
        this.A = false;
        float f = context.getResources().getDisplayMetrics().density;
        this.B = f;
        paint.setColor(-1);
        paint.setTextSize(f * 11.5f);
        paint.setFakeBoldText(true);
        paint2.setColor(-1442840576);
    }

    public static void c(Canvas canvas, Paint paint, int i, float f, float[] fArr, float[] fArr2) {
        Path path = new Path();
        path.moveTo(0.0f, 380.0f);
        for (int i2 = 0; i2 < fArr.length; i2++) {
            path.lineTo(fArr[i2] * 1140.0f, 380.0f - (fArr2[i2] * f));
        }
        path.lineTo(1140.0f, 380.0f);
        path.close();
        paint.setColor(i);
        canvas.drawPath(path, paint);
    }

    public static void d(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArr4 = new float[9];
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = i * 3;
                fArr4[i3 + i2] = (fArr[i3 + 2] * fArr2[i2 + 6]) + (fArr[i3 + 1] * fArr2[i2 + 3]) + (fArr[i3] * fArr2[i2]);
            }
        }
        System.arraycopy(fArr4, 0, fArr3, 0, 9);
    }

    public static void g(float f, float f2, float f3, float[] fArr) {
        double d = f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        double d2 = f2;
        float fCos2 = (float) Math.cos(d2);
        float fSin2 = (float) Math.sin(d2);
        double d3 = f3;
        float fCos3 = (float) Math.cos(d3);
        float fSin3 = (float) Math.sin(d3);
        d(new float[]{fCos, 0.0f, fSin, 0.0f, 1.0f, 0.0f, -fSin, 0.0f, fCos}, new float[]{1.0f, 0.0f, 0.0f, 0.0f, fCos2, -fSin2, 0.0f, fSin2, fCos2}, fArr);
        d((float[]) fArr.clone(), new float[]{fCos3, -fSin3, 0.0f, fSin3, fCos3, 0.0f, 0.0f, 0.0f, 1.0f}, fArr);
    }

    public static float i(float f, float f2) {
        float fAbs = Math.abs(f) / Math.max(1.0E-6f, f2);
        if (fAbs <= 0.82f) {
            return f;
        }
        return Math.signum(f) * ((((float) Math.tanh((fAbs - 0.82f) / 0.18f)) * 0.18f) + 0.82f) * f2;
    }

    public static void j(float[] fArr, int i, float[] fArr2, float f, float f2) {
        float f3 = (fArr[1] * f2) + (fArr[0] * f) + fArr[2];
        float f4 = (fArr[4] * f2) + (fArr[3] * f) + fArr[5];
        float fMax = Math.max(0.2f, (fArr[7] * f2) + (fArr[6] * f) + fArr[8]);
        fArr2[i] = z1.B(f3, fMax, 380.0f, 570.0f);
        fArr2[i + 1] = z1.B(f4, fMax, 380.0f, 380.0f);
    }

    public static void k(double d, float[] fArr, float[] fArr2) {
        double dPow = ((Math.pow(Math.max(0.0d, Math.sin((6.283185307179586d * d) / 9.0d)), 6.0d) * 1.7d) + 1.0d) * 0.042d;
        double dSin = Math.sin(0.6911503837897545d * d) * 0.3d;
        double dSin2 = Math.sin(0.4398229715025711d * d) * 0.04d;
        double dSin3 = ((Math.sin((29.530970943744055d * d) + 1.3d) * 0.5d) + (Math.sin(11.938052083641214d * d) * 0.9d)) * dPow;
        double dSin4 = ((Math.sin(38.32743037379547d * d) * 0.5d) + (Math.sin((16.336281798666924d * d) + 0.4d) * 0.8d)) * dPow;
        double dSin5 = ((Math.sin(33.3008821280518d * d) * 0.2d) + (Math.sin((13.823007675795091d * d) + 2.0d) * 0.45d)) * dPow;
        fArr[0] = (float) (dSin3 + dSin);
        fArr[1] = (float) (dSin4 + dSin2);
        fArr[2] = (float) dSin5;
        if (fArr2 != null) {
            fArr2[0] = (float) dSin;
            fArr2[1] = (float) dSin2;
            fArr2[2] = 0.0f;
        }
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4) {
        canvas.save();
        RectF rectF = this.l;
        rectF.set(f, f2, f3 + f, f4 + f2);
        Path path = this.j;
        path.reset();
        float f5 = this.B;
        path.addRoundRect(rectF, f5 * 14.0f, f5 * 14.0f, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.translate(f, f2);
    }

    public final void b(Canvas canvas, float f, float f2) {
        Paint paint = this.f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.B * 0.8f);
        paint.setColor(587202559);
        float f3 = f / 2.0f;
        canvas.drawLine(f3, 0.0f, f3, f2, paint);
        float f4 = f2 / 2.0f;
        canvas.drawLine(0.0f, f4, f, f4, paint);
    }

    public final void e(int i, float f, float f2, float[] fArr) {
        float[] fArr2 = this.t;
        if (i == 1) {
            float f3 = (fArr2[1] * f2) + (fArr2[0] * f) + fArr2[2];
            float f4 = (fArr2[4] * f2) + (fArr2[3] * f) + fArr2[5];
            float fMax = Math.max(0.25f, (fArr2[7] * f2) + (fArr2[6] * f) + fArr2[8]);
            fArr[0] = f3 / fMax;
            fArr[1] = f4 / fMax;
            return;
        }
        float fMax2 = 1.0f / Math.max(0.25f, fArr2[8]);
        float f5 = fArr2[2] * fMax2;
        float f6 = fArr2[5] * fMax2;
        double d = i == 0 ? this.q[2] : 0.0f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        fArr[0] = ((f * fCos) - (f2 * fSin)) + f5;
        fArr[1] = (f2 * fCos) + (f * fSin) + f6;
    }

    public final void f(Canvas canvas, float f, float f2, String str) {
        Paint paint = this.g;
        float f3 = this.B;
        paint.setTextSize(10.5f * f3);
        paint.setColor(-1);
        float fMeasureText = paint.measureText(str);
        RectF rectF = this.l;
        rectF.set(f, f2, (f3 * 14.0f) + fMeasureText + f, (20.0f * f3) + f2);
        canvas.drawRoundRect(rectF, f3 * 10.0f, 10.0f * f3, this.h);
        canvas.drawText(str, (7.0f * f3) + f, (f3 * 14.0f) + f2, paint);
    }

    public final void h(float f, float f2) {
        float[] fArr = this.n;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = f;
        fArr[3] = 0.0f;
        fArr[4] = f;
        fArr[5] = f2;
        fArr[6] = 0.0f;
        fArr[7] = f2;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A = true;
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.A = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = 9;
        char c = 2;
        char c2 = 0;
        if (this.d == null) {
            this.d = Bitmap.createBitmap(1140, 760, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(this.d);
            Paint paint = new Paint(1);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 380.0f, new int[]{-14995590, -10516776, -16246}, new float[]{0.0f, 0.62f, 1.0f}, tileMode));
            canvas2.drawRect(0.0f, 0.0f, 1140.0f, 380.0f, paint);
            paint.setShader(null);
            paint.setShader(new RadialGradient(729.6f, 340.0f, 230.0f, -1996496216, 16769704, tileMode));
            canvas2.drawCircle(729.6f, 340.0f, 230.0f, paint);
            paint.setShader(null);
            paint.setColor(-3639);
            canvas2.drawCircle(729.6f, 340.0f, 58.0f, paint);
            paint.setColor(1442840575);
            float[][] fArr = {new float[]{200.0f, 150.0f, 120.0f, 26.0f}, new float[]{290.0f, 168.0f, 90.0f, 20.0f}, new float[]{860.0f, 110.0f, 140.0f, 28.0f}, new float[]{780.0f, 132.0f, 90.0f, 20.0f}, new float[]{520.0f, 200.0f, 100.0f, 18.0f}};
            int i2 = 0;
            while (i2 < 5) {
                float[] fArr2 = fArr[i2];
                RectF rectF = this.l;
                float f2 = fArr2[c2];
                float f3 = fArr2[2];
                float f4 = fArr2[1];
                float f5 = fArr2[3];
                rectF.set(f2 - f3, f4 - f5, f2 + f3, f4 + f5);
                canvas2.drawOval(rectF, paint);
                i2++;
                c2 = 0;
            }
            c(canvas2, paint, -9668168, 190.0f, new float[]{0.0f, 0.12f, 0.22f, 0.35f, 0.5f, 0.62f, 0.78f, 0.9f, 1.0f}, new float[]{0.4f, 0.9f, 0.55f, 1.0f, 0.6f, 0.85f, 0.5f, 0.8f, 0.45f});
            c(canvas2, paint, -12167537, 120.0f, new float[]{0.0f, 0.08f, 0.2f, 0.33f, 0.47f, 0.6f, 0.74f, 0.88f, 1.0f}, new float[]{0.5f, 0.8f, 1.0f, 0.6f, 0.9f, 0.55f, 1.0f, 0.7f, 0.5f});
            c(canvas2, paint, -13879448, 70.0f, new float[]{0.0f, 0.1f, 0.25f, 0.4f, 0.55f, 0.7f, 0.85f, 1.0f}, new float[]{0.6f, 1.0f, 0.5f, 0.9f, 0.6f, 1.0f, 0.6f, 0.8f});
            paint.setShader(new LinearGradient(0.0f, 380.0f, 0.0f, 760.0f, -11558818, -14986704, Shader.TileMode.CLAMP));
            canvas2.drawRect(0.0f, 380.0f, 1140.0f, 760.0f, paint);
            paint.setShader(null);
            paint.setColor(1442840575);
            paint.setStrokeWidth(2.0f);
            canvas2.drawLine(0.0f, 380.0f, 1140.0f, 380.0f, paint);
            Path path = new Path();
            path.moveTo(567.0f, 380.0f);
            path.lineTo(573.0f, 380.0f);
            path.lineTo(912.0f, 760.0f);
            path.lineTo(228.0f, 760.0f);
            path.close();
            paint.setColor(-12895420);
            canvas2.drawPath(path, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(5.0f);
            paint.setColor(-723724);
            canvas2.drawLine(567.0f, 380.0f, 228.0f, 760.0f, paint);
            canvas2.drawLine(573.0f, 380.0f, 912.0f, 760.0f, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(-10742);
            int i3 = 0;
            while (true) {
                f = 570.0f;
                if (i3 >= i) {
                    break;
                }
                double d = (((double) i3) * 0.11d) + 0.1d;
                float fPow = (float) Math.pow(d, 1.7d);
                float fPow2 = (float) Math.pow(d + 0.05d, 1.7d);
                float f6 = (fPow * 380.0f) + 380.0f;
                float f7 = (fPow2 * 380.0f) + 380.0f;
                Path path2 = new Path();
                float f8 = ((fPow * 13.0f) + 1.5f) / 2.0f;
                path2.moveTo(570.0f - f8, f6);
                path2.lineTo(f8 + 570.0f, f6);
                float f9 = ((fPow2 * 13.0f) + 1.5f) / 2.0f;
                path2.lineTo(570.0f + f9, f7);
                path2.lineTo(570.0f - f9, f7);
                path2.close();
                canvas2.drawPath(path2, paint);
                i3++;
                i = 9;
            }
            paint.setStrokeWidth(4.0f);
            float f10 = Float.NaN;
            float f11 = 0.0f;
            float f12 = 0.0f;
            float f13 = 0.0f;
            int i4 = 0;
            while (i4 < 8) {
                float fPow3 = (float) Math.pow((((double) i4) * 0.125d) + 0.12d, 1.8d);
                float f14 = ((-501.6f) * fPow3) + f;
                float fA = z1.A(fPow3, 380.0f, 0.98f, 380.0f);
                float f15 = (330.0f * fPow3) + 20.0f;
                paint.setColor(-10863061);
                paint.setStrokeWidth((fPow3 * 8.0f) + 2.0f);
                canvas2.drawLine(f14, fA, f14, fA - f15, paint);
                float f16 = 38.0f * fPow3;
                float f17 = (f14 - f16) - 4.0f;
                float f18 = fA - (f15 * 0.92f);
                float f19 = f14 + f16 + 4.0f;
                canvas2.drawLine(f17, f18, f19, f18, paint);
                paint.setStrokeWidth((fPow3 * 1.5f) + 1.5f);
                paint.setColor(-14803422);
                if (!Float.isNaN(f10)) {
                    canvas2.drawLine(f10, f12, f17, f18, paint);
                    canvas2.drawLine(f11, f13, f19, f18, paint);
                }
                i4++;
                f11 = f19;
                f12 = f18;
                f13 = f12;
                f = 570.0f;
                f10 = f17;
            }
            int i5 = 0;
            while (i5 < 6) {
                paint.setColor(i5 % 2 == 0 ? -1513236 : -3131077);
                float f20 = (i5 * 48) + 130.0f;
                i5++;
                canvas2.drawRect(176.0f, f20, 236.0f, (i5 * 48) + 130.0f, paint);
            }
            paint.setColor(-14013904);
            canvas2.drawRect(166.0f, 110.0f, 246.0f, 130.0f, paint);
            paint.setColor(-10742);
            canvas2.drawRect(190.0f, 80.0f, 222.0f, 110.0f, paint);
            paint.setColor(-991552);
            canvas2.drawRect(820.0f, 310.0f, 990.0f, 450.0f, paint);
            Path path3 = new Path();
            path3.moveTo(806.0f, 310.0f);
            path3.lineTo(905.0f, 230.0f);
            path3.lineTo(1004.0f, 310.0f);
            path3.close();
            paint.setColor(-5749958);
            canvas2.drawPath(path3, paint);
            paint.setColor(-10863061);
            canvas2.drawRect(886.0f, 390.0f, 924.0f, 450.0f, paint);
            paint.setColor(-7354642);
            canvas2.drawRect(840.0f, 340.0f, 876.0f, 374.0f, paint);
            canvas2.drawRect(934.0f, 340.0f, 970.0f, 374.0f, paint);
            paint.setColor(-10863061);
            paint.setStrokeWidth(3.0f);
            canvas2.drawLine(858.0f, 340.0f, 858.0f, 374.0f, paint);
            canvas2.drawLine(840.0f, 357.0f, 876.0f, 357.0f, paint);
            canvas2.drawLine(952.0f, 340.0f, 952.0f, 374.0f, paint);
            canvas2.drawLine(934.0f, 357.0f, 970.0f, 357.0f, paint);
            float[][] fArr3 = {new float[]{720.0f, 90.0f, 1.0f}, new float[]{1060.0f, 80.0f, 1.2f}, new float[]{120.0f, 120.0f, 0.9f}, new float[]{640.0f, 50.0f, 0.6f}, new float[]{350.0f, 60.0f, 0.7f}};
            for (int i6 = 0; i6 < 5; i6++) {
                float[] fArr4 = fArr3[i6];
                float f21 = fArr4[0];
                float f22 = fArr4[1] + 380.0f;
                float f23 = fArr4[2];
                paint.setColor(-10863061);
                float f24 = f23 * 6.0f;
                canvas2.drawRect(f21 - f24, f22 - (40.0f * f23), f21 + f24, f22, paint);
                paint.setColor(-14718150);
                for (int i7 = 0; i7 < 3; i7++) {
                    Path path4 = new Path();
                    float f25 = (f22 - (30.0f * f23)) - ((i7 * 42) * f23);
                    float f26 = (62 - (i7 * 12)) * f23;
                    path4.moveTo(f21 - f26, f25);
                    path4.lineTo(f21, f25 - (72.0f * f23));
                    path4.lineTo(f26 + f21, f25);
                    path4.close();
                    canvas2.drawPath(path4, paint);
                }
            }
        }
        long jUptimeMillis = SystemClock.uptimeMillis() * 1000000;
        double d2 = jUptimeMillis / 1.0E9d;
        long j = this.z;
        float fMin = j == 0 ? 0.016f : Math.min(0.1f, (jUptimeMillis - j) / 1.0E9f);
        this.z = jUptimeMillis;
        int i8 = s61.a;
        int i9 = s61.b;
        int i10 = s61.d;
        boolean z = s61.e;
        float f27 = (50 - s61.c) / 50.0f;
        float fMax = Math.max(0.6f, Math.min(0.97f, (f27 >= 0.0f ? f27 * 0.06f : f27 * 0.07f) + 0.86f));
        float[] fArr5 = new float[3];
        k(d2, this.o, fArr5);
        float fMax2 = Math.max(0.03f, (i8 / 100.0f) * 0.16f * (i10 == 0 ? 1.3f : i10 == 2 ? 0.7f : 1.0f));
        float[] fArr6 = new float[3];
        float[] fArr7 = this.p;
        fArr7[2] = 0.0f;
        fArr7[1] = 0.0f;
        fArr7[0] = 0.0f;
        int i11 = -9;
        float f28 = 0.0f;
        while (i11 <= 9) {
            float[] fArr8 = fArr6;
            float f29 = (i11 / 9.0f) * 2.0f * fMax2;
            float f30 = f29 / fMax2;
            float fExp = (float) Math.exp((-0.5f) * f30 * f30);
            k(((double) f29) + d2, fArr8, null);
            float[] fArr9 = this.p;
            fArr9[0] = (fArr8[0] * fExp) + fArr9[0];
            fArr9[1] = (fArr8[1] * fExp) + fArr9[1];
            fArr9[2] = (fArr8[2] * fExp) + fArr9[2];
            f28 += fExp;
            i11++;
            c = 2;
            z = z;
            fArr6 = fArr8;
            i9 = i9;
        }
        boolean z2 = z;
        int i12 = i9;
        char c3 = c;
        float[] fArr10 = this.p;
        fArr10[0] = fArr10[0] / f28;
        fArr10[1] = fArr10[1] / f28;
        fArr10[c3] = fArr10[c3] / f28;
        float f31 = (1.0f - this.w) * fMax;
        float f32 = 1.0f - f31;
        float fAtan = (float) Math.atan(f32 * 0.9f * 0.95f);
        float fAtan2 = (float) Math.atan(f32 * 0.50624996f * 0.95f);
        float[] fArr11 = this.p;
        float f33 = fArr11[0];
        float[] fArr12 = this.o;
        float f34 = f33 - fArr12[0];
        float f35 = fArr11[1] - fArr12[1];
        float f36 = fArr11[2] - fArr12[2];
        float fMin2 = z2 ? Math.min(0.1f, Math.max(0.0f, (Math.max(Math.abs(f34) / fAtan, Math.abs(f35) / fAtan2) - 0.82f) * 0.2f)) : 0.0f;
        float f37 = this.w;
        this.w = (Math.min(1.0f, fMin * 6.0f) * (fMin2 - f37)) + f37;
        this.q[0] = i(f34, fAtan);
        this.q[1] = i(f35, fAtan2);
        this.q[2] = i12 == 2 ? 0.0f : i(f36, 0.06f);
        float[] fArr13 = this.o;
        float f38 = fArr13[0] - fArr5[0];
        float f39 = fArr13[1] - fArr5[1];
        float f40 = fArr13[2];
        float fSqrt = (float) Math.sqrt((f40 * f40) + (f39 * f39) + (f38 * f38));
        float[] fArr14 = this.o;
        float f41 = fArr14[0];
        float[] fArr15 = this.q;
        float f42 = (f41 + fArr15[0]) - fArr5[0];
        float f43 = (fArr14[1] + fArr15[1]) - fArr5[1];
        float f44 = fArr14[2] + fArr15[2];
        float fSqrt2 = (float) Math.sqrt((f44 * f44) + (f43 * f43) + (f42 * f42));
        float fMin3 = Math.min(1.0f, fMin * 1.5f);
        float f45 = this.x;
        this.x = z1.b(fSqrt, fSqrt, f45, fMin3, f45);
        float f46 = this.y;
        this.y = z1.b(fSqrt2, fSqrt2, f46, fMin3, f46);
        float[] fArr16 = this.o;
        g(fArr16[0], fArr16[1], fArr16[2], this.r);
        float[] fArr17 = this.o;
        float f47 = fArr17[0];
        float[] fArr18 = this.q;
        g(f47 + fArr18[0], fArr17[1] + fArr18[1], fArr17[2] + fArr18[2], this.s);
        float[] fArr19 = this.r;
        System.arraycopy(new float[]{fArr19[0], fArr19[3], fArr19[6], fArr19[1], fArr19[4], fArr19[7], fArr19[2], fArr19[5], fArr19[8]}, 0, this.u, 0, 9);
        d(this.u, this.s, this.t);
        float f48 = this.B * 10.0f;
        float width = getWidth() - (f48 * 2.0f);
        float f49 = (9.0f * width) / 16.0f;
        float f50 = f48 + f49 + f48;
        a(canvas, f48, f48, width, f49);
        float[] fArr20 = this.r;
        float[] fArr21 = this.m;
        float[][] fArr22 = {new float[]{-0.9f, -0.50624996f}, new float[]{0.9f, -0.50624996f}, new float[]{0.9f, 0.50624996f}, new float[]{-0.9f, 0.50624996f}};
        int i13 = 0;
        for (int i14 = 4; i13 < i14; i14 = 4) {
            float[] fArr23 = fArr22[i13];
            j(fArr20, i13 * 2, fArr21, fArr23[0], fArr23[1]);
            i13++;
        }
        h(width, f49);
        this.i.setPolyToPoly(this.m, 0, this.n, 0, 4);
        canvas.drawBitmap(this.d, this.i, this.e);
        b(canvas, width, f49);
        float f51 = f31 * 0.9f;
        float f52 = f31 * 0.50624996f;
        this.k.reset();
        float f53 = -f51;
        float f54 = -f52;
        char c4 = 0;
        char c5 = 1;
        float[][] fArr24 = {new float[]{f53, f54}, new float[]{f51, f54}, new float[]{f51, f52}, new float[]{f53, f52}};
        int i15 = 0;
        int i16 = 4;
        while (i15 < i16) {
            float[] fArr25 = fArr24[i15];
            e(i12, fArr25[c4], fArr25[c5], this.v);
            float[] fArr26 = this.v;
            float f55 = (((fArr26[c4] / 0.9f) * 0.5f) + 0.5f) * width;
            float f56 = (((fArr26[c5] / 0.50624996f) * 0.5f) + 0.5f) * f49;
            Path path5 = this.k;
            if (i15 == 0) {
                path5.moveTo(f55, f56);
            } else {
                path5.lineTo(f55, f56);
            }
            c5 = 1;
            i15++;
            i16 = 4;
            c4 = 0;
        }
        this.k.close();
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.B * 2.2f);
        this.f.setColor(-10742);
        canvas.drawPath(this.k, this.f);
        this.f.setStrokeWidth(this.B * 1.0f);
        this.f.setColor(-1996488705);
        float f57 = ((-f31) * 0.5f) + 0.5f;
        float f58 = (f31 * 0.5f) + 0.5f;
        canvas.drawRect(f57 * width, f57 * f49, f58 * width, f58 * f49, this.f);
        canvas.restore();
        float f59 = (this.B * 8.0f) + f48;
        f(canvas, f59, f59, s61.d("ORIGINAL (shaky)", "ASLI (goyang)"));
        a(canvas, f48, f50, width, f49);
        float[] fArr27 = this.r;
        float[] fArr28 = this.m;
        float[][] fArr29 = {new float[]{f53, f54}, new float[]{f51, f54}, new float[]{f51, f52}, new float[]{f53, f52}};
        for (int i17 = 0; i17 < 4; i17++) {
            float[] fArr30 = fArr29[i17];
            float f60 = fArr30[0];
            float f61 = fArr30[1];
            float[] fArr31 = this.v;
            e(i12, f60, f61, fArr31);
            j(fArr27, i17 * 2, fArr28, fArr31[0], fArr31[1]);
        }
        h(width, f49);
        this.i.setPolyToPoly(this.m, 0, this.n, 0, 4);
        canvas.drawBitmap(this.d, this.i, this.e);
        b(canvas, width, f49);
        canvas.restore();
        float f62 = this.B * 8.0f;
        f(canvas, f62 + f48, f62 + f50, s61.d("STABILIZED", "HASIL STABIL"));
        String str = s61.d("Shake reduced ", "Getaran berkurang ") + Math.round(Math.max(0.0f, Math.min(1.0f, 1.0f - ((float) Math.sqrt(this.y / this.x)))) * 100.0f) + "%   ·   " + s61.d("Crop ", "Crop ") + Math.round(f32 * 100.0f) + "%";
        this.g.setTextSize(this.B * 12.0f);
        this.g.setColor(-7434605);
        float f63 = this.B;
        canvas.drawText(str, (f63 * 4.0f) + f48, (f63 * 20.0f) + f50 + f49, this.g);
        if (this.A) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        float f = this.B;
        setMeasuredDimension(size, z1.d(f, 26.0f, z1.A(f, 10.0f, 3.0f, Math.round(((size - (20.0f * f)) * 9.0f) / 16.0f) * 2)));
    }
}
