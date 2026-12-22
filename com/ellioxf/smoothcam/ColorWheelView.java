package com.ellioxf.smoothcam;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.hardware.camera2.CaptureResult;
import android.view.MotionEvent;
import android.view.View;
import defpackage.ad;
import defpackage.ad0;
import defpackage.du;
import defpackage.fh;
import defpackage.gr0;
import defpackage.jc;
import defpackage.mh0;
import defpackage.ob;
import defpackage.ui1;
import defpackage.wc;

/* JADX INFO: loaded from: classes.dex */
public final class ColorWheelView extends View {
    public static final int[] o = {-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final float[] j;
    public float k;
    public float l;
    public float m;
    public fh n;

    public ColorWheelView(Context context) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.g = paint2;
        Paint paint3 = new Paint(1);
        this.h = paint3;
        Paint paint4 = new Paint(1);
        this.i = paint4;
        this.j = new float[]{48.0f, 0.96f, 1.0f};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(ad0.g(context, 1.2f));
        paint.setColor(1442840575);
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        paint3.setStyle(style);
        paint3.setStrokeWidth(ad0.g(context, 2.6f));
        paint3.setColor(-1);
        paint4.setStyle(style2);
        paint4.setColor(1426063360);
    }

    public int getColor() {
        return Color.HSVToColor(255, this.j);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.m;
        if (f <= 1.0f) {
            return;
        }
        canvas.drawCircle(this.k, this.l, f, this.d);
        canvas.drawCircle(this.k, this.l, this.m, this.e);
        canvas.drawCircle(this.k, this.l, this.m, this.f);
        float[] fArr = this.j;
        double radians = Math.toRadians(fArr[0]);
        float fCos = this.k + ((float) (Math.cos(radians) * ((double) fArr[1]) * ((double) this.m)));
        float fSin = this.l + ((float) (Math.sin(radians) * ((double) fArr[1]) * ((double) this.m)));
        float fG = ad0.g(getContext(), 10.5f);
        canvas.drawCircle(fCos, ad0.g(getContext(), 1.5f) + fSin, 1.5f + fG, this.i);
        Paint paint = this.g;
        paint.setColor(getColor());
        canvas.drawCircle(fCos, fSin, fG, paint);
        canvas.drawCircle(fCos, fSin, fG, this.h);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.k = i * 0.5f;
        this.l = i2 * 0.5f;
        this.m = Math.max(1.0f, (Math.min(i, i2) * 0.5f) - ad0.g(getContext(), 12.0f));
        this.d.setShader(new SweepGradient(this.k, this.l, o, (float[]) null));
        this.e.setShader(new RadialGradient(this.k, this.l, this.m, -1, 16777215, Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 2) {
            if (actionMasked != 1 && actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return true;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        double d = x - this.k;
        double d2 = y - this.l;
        float fMax = Math.max(0.0f, Math.min(1.0f, ((float) Math.hypot(d, d2)) / Math.max(1.0f, this.m)));
        float degrees = (float) Math.toDegrees(Math.atan2(d2, d));
        if (degrees < 0.0f) {
            degrees += 360.0f;
        }
        float[] fArr = this.j;
        fArr[0] = degrees;
        fArr[1] = fMax;
        fArr[2] = 1.0f;
        invalidate();
        fh fhVar = this.n;
        if (fhVar != null) {
            int color = getColor();
            jc jcVar = (jc) fhVar;
            ad adVar = (ad) jcVar.b;
            wc wcVar = adVar.l;
            if (wcVar != null) {
                wcVar.D = color;
            }
            ((ob) jcVar.c).run();
            mh0 mh0Var = adVar.d;
            if (mh0Var != null) {
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = mh0Var.a;
                mainActivity.d = color;
                mainActivity.q3();
                mainActivity.e3();
                LiquidGlass$CircleIconButton liquidGlass$CircleIconButton = mainActivity.La;
                if (liquidGlass$CircleIconButton != null) {
                    liquidGlass$CircleIconButton.setActive(mainActivity.S7 != 0, color);
                }
                LiquidGlass$CamIconView liquidGlass$CamIconView = mainActivity.J7;
                if (liquidGlass$CamIconView != null) {
                    liquidGlass$CamIconView.setIconColor(mainActivity.S7 != 0 ? color : -1);
                }
                mainActivity.c5();
                LiquidGlass$GlassButton liquidGlass$GlassButton = mainActivity.q8;
                if (liquidGlass$GlassButton != null) {
                    liquidGlass$GlassButton.setActiveStyle(mainActivity.r8, color);
                }
                mainActivity.a3();
                mainActivity.Y2();
                mainActivity.Y7.setAccentColor(color);
                LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = mainActivity.a8;
                if (liquidGlass$LiquidSlider != null) {
                    liquidGlass$LiquidSlider.setAccentColor(color);
                }
                LiquidGlass$LiquidSlider liquidGlass$LiquidSlider2 = mainActivity.c8;
                if (liquidGlass$LiquidSlider2 != null) {
                    liquidGlass$LiquidSlider2.setAccentColor(color);
                }
                LiquidGlass$LiquidSlider liquidGlass$LiquidSlider3 = mainActivity.e8;
                if (liquidGlass$LiquidSlider3 != null) {
                    liquidGlass$LiquidSlider3.setAccentColor(color);
                }
                LiquidGlassPreviewCard liquidGlassPreviewCard = mainActivity.d8;
                if (liquidGlassPreviewCard != null) {
                    liquidGlassPreviewCard.setAccentColor(color);
                }
                LiquidGlass$LiquidSlider liquidGlass$LiquidSlider4 = mainActivity.i8;
                if (liquidGlass$LiquidSlider4 != null) {
                    liquidGlass$LiquidSlider4.setAccentColor(color);
                }
                LiquidGlass$LiquidSlider liquidGlass$LiquidSlider5 = mainActivity.l8;
                if (liquidGlass$LiquidSlider5 != null) {
                    liquidGlass$LiquidSlider5.setAccentColor(color);
                }
                mainActivity.g8.setAccentColor(color);
                mainActivity.Da.setAccentColor(color);
                mainActivity.Ba.setTextColor(color);
                mainActivity.Oa.setAccentColor(color);
                LiquidGlass$PhotoProgressView liquidGlass$PhotoProgressView = mainActivity.S3;
                if (liquidGlass$PhotoProgressView != null) {
                    liquidGlass$PhotoProgressView.setAccentColor(color);
                }
                ui1 ui1Var = mainActivity.Fa;
                if (ui1Var != null) {
                    ui1Var.f(color);
                }
                gr0 gr0Var = mainActivity.F9;
                if (gr0Var != null) {
                    gr0Var.invalidate();
                }
                du duVar = mainActivity.B9;
                if (duVar != null && duVar.l != color) {
                    duVar.l = color;
                    duVar.e.setColor(color);
                    duVar.invalidate();
                }
                if (mainActivity.X5) {
                    mainActivity.O4();
                }
                LiquidGlass$CineApertureRulerView liquidGlass$CineApertureRulerView = mainActivity.j9;
                if (liquidGlass$CineApertureRulerView != null) {
                    liquidGlass$CineApertureRulerView.setAccentColor(color);
                }
                LiquidGlass$GlassButton liquidGlass$GlassButton2 = mainActivity.c9;
                if (liquidGlass$GlassButton2 != null) {
                    liquidGlass$GlassButton2.setActiveStyle(mainActivity.v2 != 0, color);
                }
                LiquidGlass$GlassButton liquidGlass$GlassButton3 = mainActivity.d9;
                if (liquidGlass$GlassButton3 != null) {
                    liquidGlass$GlassButton3.setActiveStyle(mainActivity.A2, color);
                }
                LiquidGlass$CircleIconButton liquidGlass$CircleIconButton2 = mainActivity.m9;
                if (liquidGlass$CircleIconButton2 != null) {
                    liquidGlass$CircleIconButton2.setActive(mainActivity.v2 != 0, color);
                }
                mainActivity.j7.setAccentColor(color);
                mainActivity.h7.setAccentColor(color);
                mainActivity.e5();
                if (mainActivity.n1 != null && mainActivity.t1()) {
                    mainActivity.n1.D(mainActivity.J());
                }
            }
        }
        return true;
    }

    public void setColor(int i) {
        float[] fArr = this.j;
        Color.colorToHSV(i, fArr);
        if (fArr[2] < 0.25f) {
            fArr[2] = 1.0f;
        }
        invalidate();
    }

    public void setOnColorSelectedListener(fh fhVar) {
        this.n = fhVar;
    }
}
