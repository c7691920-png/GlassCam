package com.ellioxf.smoothcam;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.SystemClock;
import android.view.View;
import defpackage.ad0;
import defpackage.jc0;
import defpackage.z1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$CameraOverlayView extends View {
    public boolean A;
    public final RectF A0;
    public final RectF B;
    public final RectF B0;
    public boolean C;
    public final RectF C0;
    public String D;
    public final Paint D0;
    public final Paint E;
    public final Paint E0;
    public final Paint F;
    public final Paint F0;
    public final Paint G;
    public final Paint G0;
    public final Paint H;
    public final Paint H0;
    public boolean I;
    public final Paint I0;
    public int J;
    public final Path J0;
    public float K;
    public final float[] K0;
    public float L;
    public final float[] L0;
    public float M;
    public final float[] M0;
    public float N;
    public final float[] N0;
    public float O;
    public final int[] O0;
    public float P;
    public boolean P0;
    public float Q;
    public float R;
    public boolean S;
    public long T;
    public long U;
    public final Paint V;
    public final Paint W;
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final jc0 d;
    public final Paint d0;
    public final Paint e;
    public final RectF e0;
    public final Paint f;
    public final RectF f0;
    public final Paint g;
    public final Path g0;
    public final Paint h;
    public boolean h0;
    public final Paint i;
    public boolean i0;
    public final Paint j;
    public int j0;
    public final Paint k;
    public long k0;
    public final RectF l;
    public float l0;
    public final Rect m;
    public float m0;
    public final RectF n;
    public float n0;
    public boolean o;
    public float o0;
    public int p;
    public float p0;
    public boolean q;
    public float q0;
    public boolean r;
    public float r0;
    public boolean s;
    public float s0;
    public Bitmap t;
    public float t0;
    public int[] u;
    public float u0;
    public int[] v;
    public boolean v0;
    public float w;
    public boolean w0;
    public int x;
    public final Matrix x0;
    public final RectF y;
    public String y0;
    public boolean z;
    public final RectF z0;

    public LiquidGlass$CameraOverlayView(MainActivity mainActivity, jc0 jc0Var) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        Paint paint3 = new Paint(1);
        this.g = paint3;
        Paint paint4 = new Paint(1);
        this.h = paint4;
        Paint paint5 = new Paint(1);
        this.i = paint5;
        Paint paint6 = new Paint(1);
        this.j = paint6;
        this.k = new Paint(2);
        this.l = new RectF();
        this.m = new Rect();
        this.n = new RectF();
        this.o = false;
        this.p = 0;
        this.q = false;
        this.r = false;
        this.s = false;
        this.u = new int[0];
        this.v = new int[0];
        this.w = 0.0f;
        this.x = -10742;
        this.y = new RectF();
        this.z = false;
        this.A = false;
        this.B = new RectF();
        this.C = false;
        this.D = "45mm · B&W";
        Paint paint7 = new Paint(1);
        this.E = paint7;
        Paint paint8 = new Paint(1);
        this.F = paint8;
        Paint paint9 = new Paint(1);
        this.G = paint9;
        Paint paint10 = new Paint(1);
        this.H = paint10;
        this.I = false;
        this.J = 0;
        this.K = 0.5f;
        this.L = 0.48f;
        this.M = 0.22f;
        this.N = 0.22f;
        this.O = 0.5f;
        this.P = 0.48f;
        this.Q = 0.22f;
        this.R = 0.22f;
        this.S = false;
        this.T = -1L;
        this.U = 0L;
        Paint paint11 = new Paint(1);
        this.V = paint11;
        Paint paint12 = new Paint(1);
        this.W = paint12;
        Paint paint13 = new Paint(1);
        this.a0 = paint13;
        Paint paint14 = new Paint(1);
        this.b0 = paint14;
        Paint paint15 = new Paint(1);
        this.c0 = paint15;
        Paint paint16 = new Paint(1);
        this.d0 = paint16;
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Path();
        this.h0 = false;
        this.i0 = false;
        this.j0 = 0;
        this.k0 = 0L;
        this.l0 = 0.15f;
        this.m0 = 0.15f;
        this.n0 = 0.85f;
        this.o0 = 0.85f;
        this.p0 = 0.15f;
        this.q0 = 0.15f;
        this.r0 = 0.85f;
        this.s0 = 0.85f;
        this.t0 = 1.0f;
        this.u0 = 0.0f;
        this.v0 = false;
        this.w0 = false;
        this.x0 = new Matrix();
        this.y0 = "";
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.C0 = new RectF();
        this.D0 = new Paint(1);
        this.E0 = new Paint(1);
        this.F0 = new Paint(1);
        this.G0 = new Paint(1);
        this.H0 = new Paint(1);
        this.I0 = new Paint(1);
        this.J0 = new Path();
        this.K0 = new float[48];
        this.L0 = new float[48];
        this.M0 = new float[48];
        this.N0 = new float[48];
        this.O0 = new int[48];
        this.P0 = false;
        this.d = jc0Var;
        setClickable(false);
        setFocusable(false);
        paint.setColor(1392508927);
        paint.setStrokeWidth(ad0.g(mainActivity, 0.85f));
        paint2.setStrokeWidth(ad0.g(mainActivity, 1.8f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint3.setColor(1442840575);
        paint3.setStrokeWidth(ad0.g(mainActivity, 1.2f));
        paint3.setStrokeCap(cap);
        paint4.setColor(1375731712);
        paint4.setStrokeWidth(ad0.g(mainActivity, 3.0f));
        paint4.setStrokeCap(cap);
        paint5.setColor(-385875969);
        paint5.setStrokeWidth(ad0.g(mainActivity, 1.35f));
        paint5.setStrokeCap(cap);
        paint6.setColor(-16777216);
        Paint.Style style = Paint.Style.FILL;
        paint6.setStyle(style);
        paint7.setColor(-1996488705);
        Paint.Style style2 = Paint.Style.STROKE;
        paint7.setStyle(style2);
        paint7.setStrokeWidth(ad0.g(mainActivity, 1.0f));
        paint8.setColor(-352321537);
        paint8.setStyle(style2);
        paint8.setStrokeWidth(ad0.g(mainActivity, 1.6f));
        paint8.setStrokeCap(Paint.Cap.SQUARE);
        paint9.setColor(-855638017);
        paint9.setTextSize(ad0.g(mainActivity, 10.2f));
        paint9.setLetterSpacing(0.14f);
        paint9.setTypeface(ad0.m(700));
        paint10.setColor(-38400);
        paint10.setStyle(style);
        paint11.setStyle(style2);
        paint11.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint11.setStrokeJoin(join);
        paint11.setColor(1711276032);
        paint12.setStyle(style2);
        paint12.setStrokeCap(cap);
        paint12.setStrokeJoin(join);
        paint13.setStyle(style);
        paint14.setStyle(style);
        paint14.setColor(-1508764648);
        paint15.setStyle(style2);
        paint15.setStrokeWidth(ad0.g(mainActivity, 0.8f));
        paint16.setTextSize(ad0.g(mainActivity, 9.2f));
        paint16.setLetterSpacing(0.11f);
        paint16.setTypeface(ad0.m(700));
        paint16.setTextAlign(Paint.Align.LEFT);
    }

    public final void a() {
        if (this.I || this.J != 0) {
            this.I = false;
            this.J = 0;
            this.S = false;
            e();
            invalidate();
        }
    }

    public final void b(Canvas canvas, RectF rectF, float f, float f2, Paint paint) {
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = rectF.right;
        float f6 = rectF.bottom;
        Path path = this.g0;
        path.reset();
        float f7 = f4 + f;
        path.moveTo(f3, f7);
        float f8 = f4 + f2;
        path.lineTo(f3, f8);
        float f9 = f3 + f2;
        path.quadTo(f3, f4, f9, f4);
        float f10 = f3 + f;
        path.lineTo(f10, f4);
        canvas.drawPath(path, paint);
        path.reset();
        float f11 = f5 - f;
        path.moveTo(f11, f4);
        float f12 = f5 - f2;
        path.lineTo(f12, f4);
        path.quadTo(f5, f4, f5, f8);
        path.lineTo(f5, f7);
        canvas.drawPath(path, paint);
        path.reset();
        float f13 = f6 - f;
        path.moveTo(f3, f13);
        float f14 = f6 - f2;
        path.lineTo(f3, f14);
        path.quadTo(f3, f6, f9, f6);
        path.lineTo(f10, f6);
        canvas.drawPath(path, paint);
        path.reset();
        path.moveTo(f11, f6);
        path.lineTo(f12, f6);
        path.quadTo(f5, f6, f5, f14);
        path.lineTo(f5, f13);
        canvas.drawPath(path, paint);
    }

    public final void c() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        int[] iArr = {-10557441, -9597185, -5014273, -33848, -1};
        long j = 1592594996;
        for (int i = 0; i < 48; i++) {
            long j2 = (j * 6364136223846793005L) + 1442695040888963407L;
            this.K0[i] = z1.B((j2 >>> 16) & 65535, 65535.0f, 0.88f, 0.06f);
            long j3 = (j2 * 6364136223846793005L) + 1442695040888963407L;
            this.L0[i] = z1.B((j3 >>> 16) & 65535, 65535.0f, 0.84f, 0.08f);
            j = (j3 * 6364136223846793005L) + 1442695040888963407L;
            this.M0[i] = z1.B((j >>> 16) & 65535, 65535.0f, 2.4f, 1.6f);
            this.N0[i] = (i * 0.41f) % 6.283f;
            this.O0[i] = iArr[i % 5];
        }
    }

    public final void d(Bitmap bitmap) {
        if (!this.s || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < 8 || height < 8) {
            return;
        }
        int i = width * height;
        if (this.u.length != i) {
            this.u = new int[i];
            this.v = new int[i];
        }
        Bitmap bitmap2 = this.t;
        if (bitmap2 == null || bitmap2.getWidth() != width || this.t.getHeight() != height) {
            Bitmap bitmap3 = this.t;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                this.t.recycle();
            }
            this.t = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        }
        bitmap.getPixels(this.u, 0, width, 0, 0, width, height);
        Arrays.fill(this.v, 0);
        for (int i2 = 1; i2 < height - 1; i2++) {
            int i3 = i2 * width;
            for (int i4 = 1; i4 < width - 1; i4++) {
                int i5 = i3 + i4;
                int[] iArr = this.u;
                int i6 = (iArr[i5 - 1] >> 8) & 255;
                int i7 = ((iArr[i5 + 1] >> 8) & 255) - i6;
                int i8 = ((iArr[i5 + width] >> 8) & 255) - ((iArr[i5 - width] >> 8) & 255);
                if (i7 < 0) {
                    i7 = -i7;
                }
                if (i8 < 0) {
                    i8 = -i8;
                }
                int i9 = i7 + i8;
                if (i9 > 68) {
                    this.v[i5] = (Math.min(220, ((i9 - 68) * 3) + 95) << 24) | 16726832;
                }
            }
        }
        this.t.setPixels(this.v, 0, width, 0, 0, width, height);
        invalidate();
    }

    public final void e() {
        setVisibility((this.p != 0 || this.q || this.r || this.s || this.o || this.C || this.h0 || this.I) ? 0 : 8);
    }

    public RectF getAiComposeCropNorm() {
        if (!this.h0 || !this.i0 || this.j0 != 3) {
            return null;
        }
        float fMax = Math.max(0.0f, Math.min(0.95f, this.p0));
        float fMax2 = Math.max(0.0f, Math.min(0.95f, this.q0));
        float fMax3 = Math.max(fMax + 0.05f, Math.min(1.0f, this.r0));
        float fMax4 = Math.max(0.05f + fMax2, Math.min(1.0f, this.s0));
        if ((fMax4 - fMax2) * (fMax3 - fMax) < 0.08f) {
            return null;
        }
        return new RectF(fMax, fMax2, fMax3, fMax4);
    }

    public float getAiComposeRecZoom() {
        return this.t0;
    }

    public int getGridMode() {
        return this.p;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x022e  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        RectF rectF2;
        boolean z;
        float f;
        float fMax;
        int i;
        boolean z2;
        float f2;
        float fMax2;
        Bitmap bitmap;
        LiquidGlass$CameraOverlayView liquidGlass$CameraOverlayView = this;
        if (liquidGlass$CameraOverlayView.p != 0 || liquidGlass$CameraOverlayView.q || liquidGlass$CameraOverlayView.r || liquidGlass$CameraOverlayView.s || liquidGlass$CameraOverlayView.o || liquidGlass$CameraOverlayView.C || liquidGlass$CameraOverlayView.h0 || liquidGlass$CameraOverlayView.I) {
            float width = getWidth();
            float height = getHeight();
            boolean z3 = liquidGlass$CameraOverlayView.s;
            RectF rectF3 = liquidGlass$CameraOverlayView.l;
            jc0 jc0Var = liquidGlass$CameraOverlayView.d;
            if (z3 && (bitmap = liquidGlass$CameraOverlayView.t) != null && !bitmap.isRecycled()) {
                liquidGlass$CameraOverlayView.m.set(0, 0, liquidGlass$CameraOverlayView.t.getWidth(), liquidGlass$CameraOverlayView.t.getHeight());
                RectF rectF4 = jc0Var != null ? jc0Var.k : null;
                RectF rectF5 = liquidGlass$CameraOverlayView.n;
                if (rectF4 != null && !rectF4.isEmpty()) {
                    rectF5.set(rectF4);
                } else if (!liquidGlass$CameraOverlayView.o || rectF3.isEmpty()) {
                    rectF5.set(0.0f, 0.0f, width, height);
                } else {
                    rectF5.set(rectF3);
                }
                canvas.save();
                if (!liquidGlass$CameraOverlayView.o || rectF3.isEmpty()) {
                    canvas.clipRect(0.0f, 0.0f, width, height);
                } else {
                    canvas.clipRect(rectF3);
                }
                canvas.drawBitmap(liquidGlass$CameraOverlayView.t, liquidGlass$CameraOverlayView.m, rectF5, liquidGlass$CameraOverlayView.k);
                canvas.restore();
            }
            if (liquidGlass$CameraOverlayView.o && !liquidGlass$CameraOverlayView.z) {
                float f3 = rectF3.top;
                Paint paint = liquidGlass$CameraOverlayView.j;
                if (f3 > 0.0f) {
                    canvas.drawRect(0.0f, 0.0f, width, f3, paint);
                }
                float f4 = rectF3.bottom;
                if (f4 < height) {
                    canvas.drawRect(0.0f, f4, width, height, paint);
                }
                float f5 = rectF3.left;
                if (f5 > 0.0f) {
                    canvas.drawRect(0.0f, rectF3.top, f5, rectF3.bottom, paint);
                }
                float f6 = rectF3.right;
                if (f6 < width) {
                    canvas.drawRect(f6, rectF3.top, width, rectF3.bottom, paint);
                }
                if (liquidGlass$CameraOverlayView.C && !rectF3.isEmpty()) {
                    float fG = ad0.g(getContext(), r2) + rectF3.left;
                    float fG2 = ad0.g(getContext(), r2) + rectF3.top;
                    float fG3 = rectF3.right - ad0.g(getContext(), r2);
                    float fG4 = rectF3.bottom - ad0.g(getContext(), r2);
                    canvas.drawRect(fG, fG2, fG3, fG4, liquidGlass$CameraOverlayView.E);
                    float fG5 = ad0.g(getContext(), 11.0f);
                    float f7 = fG2 + fG5;
                    Paint paint2 = liquidGlass$CameraOverlayView.F;
                    canvas.drawLine(fG, f7, fG, fG2, paint2);
                    float f8 = fG + fG5;
                    canvas.drawLine(fG, fG2, f8, fG2, paint2);
                    float f9 = fG3 - fG5;
                    canvas.drawLine(f9, fG2, fG3, fG2, paint2);
                    canvas.drawLine(fG3, fG2, fG3, f7, paint2);
                    float f10 = fG4 - fG5;
                    canvas.drawLine(fG, f10, fG, fG4, paint2);
                    canvas.drawLine(fG, fG4, f8, fG4, paint2);
                    canvas.drawLine(f9, fG4, fG3, fG4, paint2);
                    canvas.drawLine(fG3, fG4, fG3, f10, paint2);
                    float f11 = (fG + fG3) * 0.5f;
                    float fG6 = ad0.g(getContext(), 5.0f);
                    canvas.drawLine(f11, fG2, f11, fG2 + fG6, paint2);
                    canvas.drawLine(f11, fG4 - fG6, f11, fG4, paint2);
                    float fG7 = ad0.g(getContext(), 18.0f) + fG4;
                    if (fG7 < height - ad0.g(getContext(), 8.0f)) {
                        float fG8 = ad0.g(getContext(), 14.0f);
                        float fG9 = ad0.g(getContext(), 3.0f);
                        float f12 = fG + fG8;
                        canvas.drawCircle(f12 + fG9, fG7 - ad0.g(getContext(), 3.6f), fG9, liquidGlass$CameraOverlayView.H);
                        Paint paint3 = liquidGlass$CameraOverlayView.G;
                        paint3.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText("XPAN · 65:24", ad0.g(getContext(), 6.0f) + (fG9 * 2.0f) + f12, fG7, paint3);
                        String str = liquidGlass$CameraOverlayView.D;
                        if (str != null && !str.isEmpty()) {
                            paint3.setTextAlign(Paint.Align.RIGHT);
                            canvas.drawText(liquidGlass$CameraOverlayView.D, fG3 - fG8, fG7, paint3);
                        }
                    }
                }
            }
            int i2 = liquidGlass$CameraOverlayView.p;
            Paint paint4 = liquidGlass$CameraOverlayView.e;
            Paint paint5 = liquidGlass$CameraOverlayView.i;
            if (i2 != 0 || liquidGlass$CameraOverlayView.q || liquidGlass$CameraOverlayView.r) {
                boolean z4 = liquidGlass$CameraOverlayView.A;
                RectF rectF6 = liquidGlass$CameraOverlayView.y;
                if (z4) {
                    rectF = liquidGlass$CameraOverlayView.B;
                } else if (liquidGlass$CameraOverlayView.o) {
                    rectF = rectF3;
                } else {
                    rectF = (jc0Var == null || jc0Var.k.isEmpty()) ? rectF6 : jc0Var.k;
                }
                if (rectF == rectF6) {
                    rectF6.set(0.0f, 0.0f, width, height);
                } else {
                    rectF6.set(Math.max(0.0f, rectF.left), Math.max(0.0f, rectF.top), Math.min(width, rectF.right), Math.min(height, rectF.bottom));
                }
                if (liquidGlass$CameraOverlayView.p != 0) {
                    float fWidth = rectF6.width();
                    float fHeight = rectF6.height();
                    float f13 = liquidGlass$CameraOverlayView.p == 2 ? 0.381966f : 0.33333334f;
                    float f14 = 1.0f - f13;
                    float f15 = (fWidth * f13) + rectF6.left;
                    canvas.drawLine(f15, rectF6.top, f15, rectF6.bottom, paint4);
                    float f16 = (fWidth * f14) + rectF6.left;
                    canvas.drawLine(f16, rectF6.top, f16, rectF6.bottom, paint4);
                    float f17 = rectF6.left;
                    float f18 = (f13 * fHeight) + rectF6.top;
                    canvas.drawLine(f17, f18, rectF6.right, f18, paint4);
                    float f19 = rectF6.left;
                    float f20 = (fHeight * f14) + rectF6.top;
                    canvas.drawLine(f19, f20, rectF6.right, f20, paint4);
                }
                if (liquidGlass$CameraOverlayView.r) {
                    float fCenterX = rectF6.centerX();
                    float fCenterY = rectF6.centerY();
                    float fG10 = ad0.g(getContext(), 4.5f);
                    float fG11 = ad0.g(getContext(), 13.5f);
                    boolean z5 = liquidGlass$CameraOverlayView.q && Math.abs(liquidGlass$CameraOverlayView.w) <= 1.2f;
                    paint5.setColor(z5 ? liquidGlass$CameraOverlayView.x : -335544321);
                    float f21 = fCenterX - fG11;
                    float f22 = fCenterX - fG10;
                    Paint paint6 = liquidGlass$CameraOverlayView.h;
                    canvas.drawLine(f21, fCenterY, f22, fCenterY, paint6);
                    float f23 = fCenterX + fG10;
                    float f24 = fCenterX + fG11;
                    canvas.drawLine(f23, fCenterY, f24, fCenterY, paint6);
                    float f25 = fCenterY - fG11;
                    float f26 = fCenterY - fG10;
                    canvas.drawLine(fCenterX, f25, fCenterX, f26, paint6);
                    float f27 = fCenterY + fG10;
                    float f28 = fCenterY + fG11;
                    canvas.drawLine(fCenterX, f27, fCenterX, f28, paint6);
                    canvas.drawLine(f21, fCenterY, f22, fCenterY, paint5);
                    canvas.drawLine(f23, fCenterY, f24, fCenterY, paint5);
                    canvas.drawLine(fCenterX, f25, fCenterX, f26, paint5);
                    canvas.drawLine(fCenterX, f27, fCenterX, f28, paint5);
                    if (z5) {
                        canvas.drawCircle(fCenterX, fCenterY, ad0.g(getContext(), 2.0f), paint5);
                    }
                }
                if (liquidGlass$CameraOverlayView.q) {
                    float fCenterX2 = rectF6.centerX();
                    float fCenterY2 = rectF6.centerY();
                    boolean z6 = Math.abs(liquidGlass$CameraOverlayView.w) <= 1.5f;
                    float f29 = z6 ? 0.0f : liquidGlass$CameraOverlayView.w;
                    liquidGlass$CameraOverlayView.f.setColor(z6 ? liquidGlass$CameraOverlayView.x : -285212673);
                    float fG12 = ad0.g(getContext(), liquidGlass$CameraOverlayView.r ? 44.0f : 42.0f);
                    float fG13 = ad0.g(getContext(), 12.0f);
                    float f30 = fCenterX2 - fG12;
                    canvas.drawLine(f30 - fG13, fCenterY2, f30, fCenterY2, liquidGlass$CameraOverlayView.g);
                    float f31 = fCenterX2 + fG12;
                    canvas.drawLine(f31, fCenterY2, f31 + fG13, fCenterY2, liquidGlass$CameraOverlayView.g);
                    canvas.save();
                    canvas.rotate(-f29, fCenterX2, fCenterY2);
                    float fG14 = ad0.g(getContext(), liquidGlass$CameraOverlayView.r ? 28.0f : 34.0f);
                    canvas.drawLine(fCenterX2 - fG14, fCenterY2, fCenterX2 + fG14, fCenterY2, liquidGlass$CameraOverlayView.f);
                    canvas.restore();
                }
            } else {
                paint5 = paint5;
                paint4 = paint4;
            }
            if (liquidGlass$CameraOverlayView.h0) {
                if (!liquidGlass$CameraOverlayView.o || rectF3.isEmpty()) {
                    rectF3 = (jc0Var == null || jc0Var.k.isEmpty()) ? null : jc0Var.k;
                }
                if (rectF3 != null) {
                    f2 = 0.0f;
                    fMax2 = Math.max(0.0f, rectF3.left);
                } else {
                    f2 = 0.0f;
                    fMax2 = 0.0f;
                }
                float fMax3 = rectF3 != null ? Math.max(f2, rectF3.top) : 0.0f;
                float fMin = rectF3 != null ? Math.min(width, rectF3.right) : width;
                float fMin2 = rectF3 != null ? Math.min(height, rectF3.bottom) : height;
                float fMax4 = Math.max(1.0f, fMin - fMax2);
                float fMax5 = Math.max(1.0f, fMin2 - fMax3);
                if (liquidGlass$CameraOverlayView.j0 == 1 || !liquidGlass$CameraOverlayView.i0) {
                    z = true;
                    float f32 = fMax3;
                    float f33 = fMax2;
                    width = width;
                    jc0Var = jc0Var;
                    rectF2 = null;
                    float fUptimeMillis = (SystemClock.uptimeMillis() - liquidGlass$CameraOverlayView.k0) * 0.001f;
                    Paint paint7 = liquidGlass$CameraOverlayView.I0;
                    paint7.setStyle(Paint.Style.FILL);
                    for (int i3 = 0; i3 < 48; i3++) {
                        float fSin = (((((float) Math.sin((3.8f * fUptimeMillis) + liquidGlass$CameraOverlayView.N0[i3])) * 0.5f) + 0.5f) * 0.72f) + 0.28f;
                        float f34 = i3;
                        float fG15 = (ad0.g(getContext(), 3.0f) * ((float) Math.sin((1.3f * fUptimeMillis) + f34))) + (liquidGlass$CameraOverlayView.K0[i3] * fMax4) + f33;
                        float fG16 = (ad0.g(getContext(), 3.0f) * ((float) Math.cos((1.1f * fUptimeMillis) + f34))) + (liquidGlass$CameraOverlayView.L0[i3] * fMax5) + f32;
                        float fX = z1.x(fSin, 0.45f, 0.75f, ad0.g(getContext(), liquidGlass$CameraOverlayView.M0[i3]));
                        paint7.setColor(liquidGlass$CameraOverlayView.O0[i3]);
                        paint7.setAlpha(Math.round(fSin * 190.0f));
                        canvas.drawCircle(fG15, fG16, fX, paint7);
                    }
                    postInvalidateOnAnimation();
                } else {
                    float f35 = liquidGlass$CameraOverlayView.p0;
                    float f36 = liquidGlass$CameraOverlayView.l0;
                    float fA = z1.a(f36, f35, 0.24f, f35);
                    liquidGlass$CameraOverlayView.p0 = fA;
                    float f37 = liquidGlass$CameraOverlayView.q0;
                    liquidGlass$CameraOverlayView.q0 = z1.a(liquidGlass$CameraOverlayView.m0, f37, 0.24f, f37);
                    float f38 = liquidGlass$CameraOverlayView.r0;
                    liquidGlass$CameraOverlayView.r0 = z1.a(liquidGlass$CameraOverlayView.n0, f38, 0.24f, f38);
                    float f39 = liquidGlass$CameraOverlayView.s0;
                    liquidGlass$CameraOverlayView.s0 = z1.a(liquidGlass$CameraOverlayView.o0, f39, 0.24f, f39);
                    if (Math.abs(f36 - fA) > 0.002f || Math.abs(liquidGlass$CameraOverlayView.m0 - liquidGlass$CameraOverlayView.q0) > 0.002f || Math.abs(liquidGlass$CameraOverlayView.n0 - liquidGlass$CameraOverlayView.r0) > 0.002f || Math.abs(liquidGlass$CameraOverlayView.o0 - liquidGlass$CameraOverlayView.s0) > 0.002f) {
                        postInvalidateOnAnimation();
                    }
                    RectF rectF7 = liquidGlass$CameraOverlayView.z0;
                    rectF7.set((liquidGlass$CameraOverlayView.p0 * fMax4) + fMax2, (liquidGlass$CameraOverlayView.q0 * fMax5) + fMax3, (liquidGlass$CameraOverlayView.r0 * fMax4) + fMax2, (liquidGlass$CameraOverlayView.s0 * fMax5) + fMax3);
                    int i4 = liquidGlass$CameraOverlayView.j0;
                    Paint paint8 = liquidGlass$CameraOverlayView.D0;
                    Path path = liquidGlass$CameraOverlayView.J0;
                    Paint paint9 = liquidGlass$CameraOverlayView.F0;
                    Paint paint10 = liquidGlass$CameraOverlayView.E0;
                    if (i4 == 2) {
                        float fCenterX3 = rectF7.centerX();
                        float fCenterY3 = rectF7.centerY();
                        float fG17 = ad0.g(getContext(), 36.0f);
                        paint8.setStyle(Paint.Style.FILL);
                        paint8.setColor(-2013265920);
                        canvas.save();
                        path.reset();
                        path.addCircle(fCenterX3, fCenterY3, fG17, Path.Direction.CW);
                        canvas.clipOutPath(path);
                        z = true;
                        float f40 = fMax3;
                        float f41 = fMax3;
                        float f42 = fMin2;
                        float f43 = fMax2;
                        canvas.drawRect(fMax2, f40, fMin, f42, paint8);
                        canvas.restore();
                        SweepGradient sweepGradient = new SweepGradient(fCenterX3, fCenterY3, new int[]{-10557441, -9597185, -5014273, -33848, -10557441}, (float[]) null);
                        Paint.Style style = Paint.Style.STROKE;
                        paint9.setStyle(style);
                        paint9.setStrokeWidth(ad0.g(getContext(), 7.0f));
                        paint9.setAlpha(90);
                        paint9.setShader(sweepGradient);
                        canvas.drawCircle(fCenterX3, fCenterY3, fG17, paint9);
                        paint10.setStyle(style);
                        paint10.setStrokeWidth(ad0.g(getContext(), 3.2f));
                        paint10.setAlpha(255);
                        paint10.setShader(sweepGradient);
                        canvas.drawCircle(fCenterX3, fCenterY3, fG17, paint10);
                        paint5.setColor(-285212673);
                        float fG18 = ad0.g(getContext(), 7.0f);
                        Paint paint11 = paint5;
                        canvas.drawLine(fCenterX3 - fG18, fCenterY3, fCenterX3 + fG18, fCenterY3, paint11);
                        canvas.drawLine(fCenterX3, fCenterY3 - fG18, fCenterX3, fCenterY3 + fG18, paint11);
                        float f44 = (fMax4 * 0.5f) + f43;
                        float f45 = (fMax5 * 0.5f) + f41;
                        float fG19 = ad0.g(getContext(), 9.0f);
                        paint5.setColor(this.u0 > 0.05f ? -13315175 : -855638017);
                        Paint paint12 = paint5;
                        canvas.drawLine(f44 - fG19, f45, f44 + fG19, f45, paint12);
                        canvas.drawLine(f44, f45 - fG19, f44, f45 + fG19, paint12);
                        canvas.drawCircle(f44, f45, ad0.g(getContext(), 2.5f), paint5);
                        if (this.u0 > 0.02f) {
                            paint10.setShader(null);
                            paint10.setColor(-13315175);
                            paint10.setStrokeWidth(ad0.g(getContext(), 4.0f));
                            this.C0.set(fCenterX3 - fG17, fCenterY3 - fG17, fCenterX3 + fG17, fCenterY3 + fG17);
                            canvas.drawArc(this.C0, -90.0f, this.u0 * 360.0f, false, paint10);
                        }
                        postInvalidateOnAnimation();
                        liquidGlass$CameraOverlayView = this;
                        rectF2 = null;
                    } else {
                        float f46 = fMax3;
                        float f47 = fMax2;
                        z = true;
                        canvas.save();
                        canvas.clipRect(f47, f46, fMin, fMin2);
                        float fMax6 = Math.max(0L, SystemClock.uptimeMillis() - liquidGlass$CameraOverlayView.k0);
                        float f48 = fMax6 * 0.001f;
                        float fMin3 = Math.min(1.0f, fMax6 / 460.0f);
                        float fPow = fMin3 < 1.0f ? 1.0f - ((1.0f - (fMin3 * 0.15f)) * ((float) Math.pow(1.0f - fMin3, 3.0d))) : 1.0f;
                        float fCenterX4 = rectF7.centerX();
                        float fCenterY4 = rectF7.centerY();
                        float fWidth2 = (((rectF7.width() * 0.5f) - ad0.g(getContext(), 32.0f)) * fPow) + ad0.g(getContext(), 32.0f);
                        float fHeight2 = (((rectF7.height() * 0.5f) - ad0.g(getContext(), 32.0f)) * fPow) + ad0.g(getContext(), 32.0f);
                        liquidGlass$CameraOverlayView.A0.set(fCenterX4 - fWidth2, fCenterY4 - fHeight2, fCenterX4 + fWidth2, fHeight2 + fCenterY4);
                        RectF rectF8 = liquidGlass$CameraOverlayView.A0;
                        float fG20 = ad0.g(getContext(), 22.0f);
                        Paint.Style style2 = Paint.Style.FILL;
                        paint8.setStyle(style2);
                        paint8.setColor(-2013265920);
                        canvas.save();
                        path.reset();
                        path.addRoundRect(rectF8, fG20, fG20, Path.Direction.CW);
                        canvas.clipOutPath(path);
                        canvas.drawRect(f47, f46, fMin, fMin2, paint8);
                        canvas.restore();
                        canvas.save();
                        canvas.clipPath(path);
                        float fWidth3 = rectF8.width();
                        float fHeight3 = rectF8.height();
                        float f49 = (fWidth3 / 3.0f) + rectF8.left;
                        Paint paint13 = paint4;
                        canvas.drawLine(f49, rectF8.top, f49, rectF8.bottom, paint13);
                        float f50 = ((fWidth3 * 2.0f) / 3.0f) + rectF8.left;
                        canvas.drawLine(f50, rectF8.top, f50, rectF8.bottom, paint13);
                        float f51 = rectF8.left;
                        float f52 = (fHeight3 / 3.0f) + rectF8.top;
                        canvas.drawLine(f51, f52, rectF8.right, f52, paint13);
                        float f53 = rectF8.left;
                        float f54 = ((fHeight3 * 2.0f) / 3.0f) + rectF8.top;
                        canvas.drawLine(f53, f54, rectF8.right, f54, paint13);
                        canvas.restore();
                        rectF2 = null;
                        SweepGradient sweepGradient2 = new SweepGradient(fCenterX4, fCenterY4, (liquidGlass$CameraOverlayView.v0 || liquidGlass$CameraOverlayView.w0) ? new int[]{-13315175, -10557441, -278748, -9508937, -13315175} : new int[]{-10557441, -9597185, -5014273, -33848, -10557441}, (float[]) null);
                        liquidGlass$CameraOverlayView.x0.setRotate((48.0f * f48) % 360.0f, fCenterX4, fCenterY4);
                        sweepGradient2.setLocalMatrix(liquidGlass$CameraOverlayView.x0);
                        float fSin2 = (((float) Math.sin(f48 * 3.2f)) * 0.15f) + 0.85f;
                        Paint.Style style3 = Paint.Style.STROKE;
                        paint9.setStyle(style3);
                        paint9.setStrokeWidth(ad0.g(getContext(), 9.5f));
                        paint9.setAlpha(Math.round(fSin2 * 85.0f));
                        paint9.setShader(sweepGradient2);
                        canvas.drawRoundRect(rectF8, fG20, fG20, paint9);
                        paint10.setStyle(style3);
                        paint10.setStrokeWidth(ad0.g(getContext(), 3.2f));
                        paint10.setAlpha(250);
                        paint10.setShader(sweepGradient2);
                        canvas.drawRoundRect(rectF8, fG20, fG20, paint10);
                        if (!liquidGlass$CameraOverlayView.y0.isEmpty() && fMin3 > 0.65f) {
                            Paint paint14 = liquidGlass$CameraOverlayView.H0;
                            paint14.setColor(-1);
                            paint14.setTextSize(ad0.g(getContext(), 11.5f));
                            paint14.setTypeface(ad0.m(700));
                            paint14.setTextAlign(Paint.Align.CENTER);
                            float fG21 = ad0.g(getContext(), 18.0f) + paint14.measureText(liquidGlass$CameraOverlayView.y0);
                            float fG22 = ad0.g(getContext(), 22.0f);
                            float fCenterX5 = rectF8.centerX();
                            float fMax7 = Math.max(ad0.g(getContext(), 16.0f) + f46, ad0.g(getContext(), 16.0f) + rectF8.top);
                            float f55 = fG21 * 0.5f;
                            float f56 = fG22 * 0.5f;
                            liquidGlass$CameraOverlayView.B0.set(fCenterX5 - f55, fMax7 - f56, f55 + fCenterX5, fMax7 + f56);
                            Paint paint15 = liquidGlass$CameraOverlayView.G0;
                            paint15.setStyle(style2);
                            paint15.setColor((liquidGlass$CameraOverlayView.v0 || liquidGlass$CameraOverlayView.w0) ? -1072645759 : -1726867936);
                            canvas.drawRoundRect(liquidGlass$CameraOverlayView.B0, f56, f56, paint15);
                            Paint.FontMetrics fontMetrics = paint14.getFontMetrics();
                            canvas.drawText(liquidGlass$CameraOverlayView.y0, fCenterX5, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, fMax7), paint14);
                        }
                        postInvalidateOnAnimation();
                        canvas.restore();
                    }
                }
            } else {
                width = width;
                jc0Var = jc0Var;
                rectF2 = null;
                z = true;
            }
            if (!liquidGlass$CameraOverlayView.I || liquidGlass$CameraOverlayView.J <= 0) {
                return;
            }
            RectF rectF9 = jc0Var != null ? jc0Var.k : rectF2;
            if (rectF9 == null || rectF9.isEmpty()) {
                f = 0.0f;
                fMax = 0.0f;
            } else {
                f = 0.0f;
                fMax = Math.max(0.0f, rectF9.left);
            }
            float fMax8 = (rectF9 == null || rectF9.isEmpty()) ? 0.0f : Math.max(f, rectF9.top);
            float fMin4 = (rectF9 == null || rectF9.isEmpty()) ? width : Math.min(width, rectF9.right);
            float fMin5 = (rectF9 == null || rectF9.isEmpty()) ? height : Math.min(height, rectF9.bottom);
            if (fMin4 <= 20.0f + fMax || fMin5 <= 20.0f + fMax8) {
                return;
            }
            float f57 = liquidGlass$CameraOverlayView.K;
            float f58 = liquidGlass$CameraOverlayView.O;
            float f59 = f57 - f58;
            float f60 = liquidGlass$CameraOverlayView.L;
            float f61 = liquidGlass$CameraOverlayView.P;
            float f62 = f60 - f61;
            float f63 = liquidGlass$CameraOverlayView.M;
            float f64 = liquidGlass$CameraOverlayView.Q;
            float f65 = f63 - f64;
            float f66 = liquidGlass$CameraOverlayView.N;
            float f67 = liquidGlass$CameraOverlayView.R;
            float f68 = f66 - f67;
            liquidGlass$CameraOverlayView.O = (0.26f * f59) + f58;
            liquidGlass$CameraOverlayView.P = (0.26f * f62) + f61;
            liquidGlass$CameraOverlayView.Q = (0.22f * f65) + f64;
            liquidGlass$CameraOverlayView.R = (0.22f * f68) + f67;
            float f69 = fMin4 - fMax;
            float f70 = fMin5 - fMax8;
            long jUptimeMillis = SystemClock.uptimeMillis();
            float fMin6 = Math.min(1.0f, Math.max(0.0f, (jUptimeMillis - liquidGlass$CameraOverlayView.U) / 280.0f));
            float interpolation = 1.24f - (ad0.i.getInterpolation(fMin6) * 0.24f);
            float fG23 = ad0.g(getContext(), 76.0f);
            float fMin7 = Math.min(f69, f70) * 0.64f;
            float fMax9 = Math.max(fG23, Math.min(fMin7, liquidGlass$CameraOverlayView.Q * f69)) * interpolation;
            float fMax10 = Math.max(fG23, Math.min(fMin7, liquidGlass$CameraOverlayView.R * f70)) * interpolation;
            float f71 = (liquidGlass$CameraOverlayView.O * f69) + fMax;
            float f72 = (liquidGlass$CameraOverlayView.P * f70) + fMax8;
            float fG24 = ad0.g(getContext(), 6.0f);
            float f73 = fMax9 * 0.5f;
            float fMax11 = Math.max(fMax + f73 + fG24, Math.min((fMin4 - f73) - fG24, f71));
            float f74 = fMax10 * 0.5f;
            float fMax12 = Math.max(fMax8 + f74 + fG24, Math.min((fMin5 - f74) - fG24, f72));
            RectF rectF10 = liquidGlass$CameraOverlayView.e0;
            rectF10.set(fMax11 - f73, fMax12 - f74, f73 + fMax11, f74 + fMax12);
            int i5 = liquidGlass$CameraOverlayView.J;
            if (i5 >= 2) {
                z2 = z;
                i = 3;
            } else {
                i = 3;
                z2 = false;
            }
            if (i5 < i) {
                z = false;
            }
            int i6 = z2 ? liquidGlass$CameraOverlayView.x : -721420289;
            float fMax13 = Math.max(ad0.g(getContext(), 13.0f), Math.min(ad0.g(getContext(), 24.0f), Math.min(fMax9, fMax10) * 0.22f));
            float fG25 = ad0.g(getContext(), 10.0f);
            canvas.save();
            canvas.clipRect(fMax, fMax8, fMin4, fMin5);
            Paint paint16 = liquidGlass$CameraOverlayView.W;
            int i7 = i6 & 16777215;
            paint16.setColor(i7 | (z2 ? 1140850688 : 637534208));
            paint16.setStrokeWidth(ad0.g(getContext(), 1.0f));
            canvas.drawRoundRect(rectF10, fG25, fG25, paint16);
            Paint paint17 = liquidGlass$CameraOverlayView.V;
            paint17.setStrokeWidth(ad0.g(getContext(), z2 ? 3.8f : 3.0f));
            float f75 = fMin4;
            float f76 = fMax;
            b(canvas, rectF10, fMax13, fG25, paint17);
            paint16.setColor(i6);
            paint16.setStrokeWidth(ad0.g(getContext(), z2 ? 2.15f : 1.65f));
            b(canvas, rectF10, fMax13, fG25, paint16);
            float fG26 = ad0.g(getContext(), 5.0f);
            paint16.setStrokeWidth(ad0.g(getContext(), 1.45f));
            float f77 = rectF10.top;
            float f78 = fMax8;
            canvas.drawLine(fMax11, f77, fMax11, f77 + fG26, paint16);
            float f79 = rectF10.bottom;
            canvas.drawLine(fMax11, f79 - fG26, fMax11, f79, paint16);
            float f80 = rectF10.left;
            canvas.drawLine(f80, fMax12, f80 + fG26, fMax12, paint16);
            float f81 = rectF10.right;
            canvas.drawLine(f81 - fG26, fMax12, f81, fMax12, paint16);
            RectF rectF11 = liquidGlass$CameraOverlayView.f0;
            if (z) {
                float fG27 = ad0.g(getContext(), 4.2f);
                rectF11.set(rectF10.left + fG27, rectF10.top + fG27, rectF10.right - fG27, rectF10.bottom - fG27);
                paint16.setColor(i7 | (-671088640));
                paint16.setStrokeWidth(ad0.g(getContext(), 1.35f));
                b(canvas, rectF11, fMax13 * 0.72f, Math.max(ad0.g(getContext(), 6.0f), fG25 - fG27), paint16);
            }
            float fSin3 = (((float) Math.sin(jUptimeMillis * 0.005f)) * 0.15f) + 0.85f;
            float fG28 = ad0.g(getContext(), z2 ? 6.2f : 4.8f);
            paint17.setStrokeWidth(ad0.g(getContext(), 2.6f));
            canvas.drawCircle(fMax11, fMax12, fG28, paint17);
            paint16.setColor(i7 | (Math.round((z2 ? 225 : 165) * fSin3) << 24));
            paint16.setStrokeWidth(ad0.g(getContext(), 1.35f));
            canvas.drawCircle(fMax11, fMax12, fG28, paint16);
            Paint paint18 = liquidGlass$CameraOverlayView.a0;
            paint18.setColor(i6);
            canvas.drawCircle(fMax11, fMax12, ad0.g(getContext(), z2 ? 2.2f : 1.7f), paint18);
            if (z2) {
                String str2 = z ? "AF LOCK" : "TRACKING";
                Paint paint19 = liquidGlass$CameraOverlayView.d0;
                float fMeasureText = paint19.measureText(str2);
                float fG29 = ad0.g(getContext(), 5.0f);
                float fG30 = ad0.g(getContext(), 8.5f);
                float fG31 = ad0.g(getContext(), 5.0f) + (2.0f * fG30) + fG29 + fMeasureText;
                String str3 = str2;
                float fG32 = ad0.g(getContext(), 19.0f) * 0.5f;
                float fG33 = (rectF10.top - ad0.g(getContext(), 7.0f)) - fG32;
                float fG34 = fG33 - fG32 < ad0.g(getContext(), 6.0f) + f78 ? ad0.g(getContext(), 7.0f) + rectF10.bottom + fG32 : fG33;
                float f82 = fG31 * 0.5f;
                float fMax14 = Math.max(ad0.g(getContext(), 6.0f) + f76 + f82, Math.min((f75 - f82) - ad0.g(getContext(), 6.0f), fMax11));
                rectF11.set(fMax14 - f82, fG34 - fG32, fMax14 + f82, fG34 + fG32);
                canvas.drawRoundRect(rectF11, fG32, fG32, liquidGlass$CameraOverlayView.b0);
                liquidGlass$CameraOverlayView.c0.setColor(i7 | 1711276032);
                canvas.drawRoundRect(rectF11, fG32, fG32, liquidGlass$CameraOverlayView.c0);
                paint18.setColor(i6);
                float f83 = fG29 * 0.5f;
                canvas.drawCircle(rectF11.left + fG30 + f83, fG34, f83 * fSin3, paint18);
                paint19.setColor(i6);
                Paint.FontMetrics fontMetrics2 = paint19.getFontMetrics();
                canvas.drawText(str3, ad0.g(getContext(), 5.0f) + rectF11.left + fG30 + fG29, z1.z(fontMetrics2.ascent, fontMetrics2.descent, 0.5f, fG34), paint19);
            }
            canvas.restore();
            if (Math.abs(f59) > 0.001f || Math.abs(f62) > 0.001f || Math.abs(f65) > 0.001f || Math.abs(f68) > 0.001f || fMin6 < 1.0f || z2) {
                postInvalidateOnAnimation();
            }
        }
    }

    public void setAccentColor(int i) {
        this.x = i;
        invalidate();
    }

    public void setAiAimProgress(float f) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        if (Math.abs(this.u0 - fMax) >= 0.01f) {
            this.u0 = fMax;
            invalidate();
        }
    }

    public void setAiComposeActive(boolean z) {
        if (this.h0 == z) {
            return;
        }
        this.h0 = z;
        if (z) {
            this.w0 = false;
            this.j0 = 1;
            this.k0 = SystemClock.uptimeMillis();
            c();
        } else {
            this.i0 = false;
            this.w0 = false;
            this.j0 = 0;
            this.z0.setEmpty();
        }
        e();
        invalidate();
    }

    public void setAiComposeResult(float f, float f2, float f3, float f4, float f5, boolean z, String str) {
        this.l0 = f;
        this.m0 = f2;
        this.n0 = f3;
        this.o0 = f4;
        if (!this.i0) {
            this.p0 = f;
            this.q0 = f2;
            this.r0 = f3;
            this.s0 = f4;
            this.i0 = true;
        }
        this.t0 = f5;
        this.v0 = z;
        if (str == null) {
            str = "";
        }
        this.y0 = str;
        invalidate();
    }

    public void setAiComposeStage(int i) {
        if (this.j0 == i) {
            return;
        }
        this.j0 = i;
        this.k0 = SystemClock.uptimeMillis();
        if (i == 1) {
            this.w0 = false;
            c();
        }
        if (i == 3) {
            this.w0 = true;
        }
        if (i != 2) {
            this.u0 = 0.0f;
        }
        invalidate();
    }

    public void setCineTrackBox(int i, float f, float f2, float f3, float f4, long j) {
        boolean z = i > 0;
        this.I = z;
        this.J = i;
        if (z) {
            this.K = Math.max(0.03f, Math.min(0.97f, f));
            this.L = Math.max(0.03f, Math.min(0.97f, f2));
            this.M = Math.max(0.12f, Math.min(0.62f, f3));
            float fMax = Math.max(0.12f, Math.min(0.62f, f4));
            this.N = fMax;
            if (!this.S || j != this.T) {
                this.O = this.K;
                this.P = this.L;
                this.Q = this.M;
                this.R = fMax;
                this.S = true;
                if (j != this.T) {
                    this.T = j;
                    this.U = SystemClock.uptimeMillis();
                }
            }
        } else {
            this.S = false;
        }
        e();
        invalidate();
    }

    public void setCropMaskRect(RectF rectF) {
        if (rectF == null || rectF.isEmpty()) {
            this.o = false;
        } else {
            this.l.set(rectF);
            this.o = true;
        }
        e();
        invalidate();
    }

    public void setGridMode(int i) {
        this.p = Math.max(0, Math.min(2, i));
        e();
        invalidate();
    }

    public void setShowCrosshair(boolean z) {
        this.r = z;
        e();
        invalidate();
    }

    public void setShowGrid(boolean z) {
        setGridMode(z ? 1 : 0);
    }

    public void setShowLevel(boolean z) {
        this.q = z;
        e();
        invalidate();
    }

    public void setShowPeaking(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this.s == z) {
            return;
        }
        this.s = z;
        jc0 jc0Var = this.d;
        if (jc0Var != null) {
            jc0Var.I = this;
            jc0Var.H = z;
            if (z && jc0Var.G == null) {
                jc0Var.G = Bitmap.createBitmap(240, 320, Bitmap.Config.ARGB_8888);
            } else if (!z && (bitmap2 = jc0Var.G) != null) {
                if (!bitmap2.isRecycled()) {
                    jc0Var.G.recycle();
                }
                jc0Var.G = null;
            }
        }
        if (!z && (bitmap = this.t) != null) {
            if (!bitmap.isRecycled()) {
                this.t.recycle();
            }
            this.t = null;
            this.u = new int[0];
            this.v = new int[0];
        }
        e();
        invalidate();
    }

    public void setStyleGridBounds(RectF rectF) {
        if (rectF != null && !rectF.isEmpty()) {
            this.A = true;
            this.B.set(rectF);
            invalidate();
        } else if (this.A) {
            this.A = false;
            invalidate();
        }
    }

    public void setSuppressLetterbox(boolean z) {
        if (this.z != z) {
            this.z = z;
            invalidate();
        }
    }

    public void setTiltDegrees(float f) {
        float f2 = this.w;
        float f3 = (f * 0.28f) + (0.72f * f2);
        boolean z = Math.abs(f3 - f2) >= 0.12f;
        this.w = f3;
        if ((this.q || this.r) && z) {
            invalidate();
        }
    }

    public void setXpanOverlay(boolean z, String str) {
        this.C = z;
        if (str != null) {
            this.D = str;
        }
        e();
        invalidate();
    }
}
