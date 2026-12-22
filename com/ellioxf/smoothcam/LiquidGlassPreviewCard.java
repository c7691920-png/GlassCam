package com.ellioxf.smoothcam;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import defpackage.ad0;
import defpackage.gd0;
import defpackage.hd0;
import defpackage.jc0;
import defpackage.mc0;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlassPreviewCard extends FrameLayout {
    public final jc0 d;
    public final Bitmap e;
    public float f;
    public float g;
    public boolean h;
    public int i;
    public final hd0 j;
    public final gd0 k;
    public final gd0 l;

    public LiquidGlassPreviewCard(MainActivity mainActivity, jc0 jc0Var) {
        super(mainActivity);
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = false;
        this.i = -10742;
        this.d = jc0Var;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(480, 680, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        float f = 680;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f * 0.52f, new int[]{-10509594, -6632974, -2495494}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
        float f2 = 480;
        float f3 = f * 0.55f;
        canvas.drawRect(0.0f, 0.0f, f2, f3, paint);
        paint.setShader(null);
        float f4 = f2 * 0.14f;
        float f5 = f * 0.34f;
        float f6 = 0.34f * f2;
        paint.setShader(new RadialGradient(f4, f5, f6, -385875969, 16777215, tileMode));
        canvas.drawCircle(f4, f5, f6, paint);
        paint.setShader(null);
        int i = 0;
        while (i < 4) {
            float fX = z1.x(i, 0.115f, 0.04f, f);
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(f2 * 0.35f, fX, f2, (0.08f * f) + fX, new int[]{-14133110, -11564862, -14730408}, (float[]) null, tileMode2));
            Path path = new Path();
            path.moveTo(f6, (0.09f * f) + fX);
            float f7 = 0.62f * f2;
            float f8 = 490;
            float f9 = fX - (0.04f * f);
            path.quadTo(f7, fX - (0.02f * f), f8, f9);
            path.lineTo(f8, (0.06f * f) + fX);
            float f10 = 0.07f * f;
            float f11 = fX + f10;
            path.quadTo(f7, f11, f6, (f * 0.14f) + fX);
            path.close();
            canvas.drawPath(path, paint);
            paint.setShader(null);
            float f12 = 0.32f * f2;
            paint.setShader(new LinearGradient(f12, fX, f2, (0.05f * f) + fX, new int[]{-1513768, -2829889, -4672352}, (float[]) null, tileMode2));
            Path path2 = new Path();
            path2.moveTo(f12, f11);
            float f13 = 0.6f * f2;
            path2.quadTo(f13, f9, f8, fX - f10);
            path2.lineTo(f8, fX - (0.03f * f));
            path2.quadTo(f13, fX - (0.005f * f), f12, (0.098f * f) + fX);
            path2.close();
            canvas.drawPath(path2, paint);
            paint.setShader(null);
            i++;
            f6 = f6;
            bitmapCreateBitmap = bitmapCreateBitmap;
        }
        Bitmap bitmap = bitmapCreateBitmap;
        paint.setColor(-13807320);
        float f14 = f * 0.44f;
        canvas.drawCircle(0.08f * f2, f14, 0.22f * f2, paint);
        paint.setColor(-12686286);
        float f15 = 0.24f * f2;
        float f16 = 0.47f * f;
        canvas.drawCircle(f15, f16, 0.18f * f2, paint);
        paint.setColor(-11109064);
        float f17 = 0.56f * f;
        canvas.drawRect(0.0f, f14, f2, f17, paint);
        paint.setColor(-13947600);
        Path path3 = new Path();
        path3.moveTo(0.0f, f17);
        path3.quadTo(f15, f16, f2 * 0.35f, f17);
        path3.close();
        canvas.drawPath(path3, paint);
        paint.setColor(-1250586);
        canvas.drawRect(0.0f, f3, f2, f, paint);
        paint.setColor(-15460838);
        paint.setTextSize(34.0f);
        paint.setTypeface(ad0.m(700));
        canvas.drawText("Smooth Camera Liquid", 28.0f, 0.625f * f, paint);
        paint.setColor(-11907497);
        paint.setTextSize(19.0f);
        paint.setTypeface(ad0.m(400));
        canvas.drawText("Scroll this card to test glass", 28.0f, 0.672f * f, paint);
        canvas.drawText("refraction, clarity & contrast.", 28.0f, 0.708f * f, paint);
        int[] iArr = {-41385, -10742, -13445301, -16087809, -4236558};
        float f18 = ((f2 - 56.0f) - 32.0f) / 5;
        for (int i2 = 0; i2 < 5; i2++) {
            paint.setColor(iArr[i2]);
            float f19 = ((8.0f + f18) * i2) + 28.0f;
            canvas.drawRoundRect(new RectF(f19, 0.75f * f, f19 + f18, 0.87f * f), 14.0f, 14.0f, paint);
        }
        paint.setColor(-15197664);
        paint.setTextSize(26.0f);
        paint.setTypeface(ad0.m(700));
        canvas.drawText("Smooth Camera Optical Glass", 28.0f, f * 0.94f, paint);
        this.e = bitmap;
        setClipToOutline(true);
        setOutlineProvider(new mc0(mainActivity, 1));
        hd0 hd0Var = new hd0(this, mainActivity);
        this.j = hd0Var;
        addView(hd0Var, new FrameLayout.LayoutParams(-1, -1));
        gd0 gd0Var = new gd0(this, mainActivity, true);
        this.k = gd0Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b(mainActivity, 44.0f), b(mainActivity, 44.0f), 8388691);
        layoutParams.leftMargin = b(mainActivity, 14.0f);
        layoutParams.bottomMargin = b(mainActivity, 16.0f);
        addView(gd0Var, layoutParams);
        gd0 gd0Var2 = new gd0(this, mainActivity, false);
        this.l = gd0Var2;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, b(mainActivity, 44.0f), 80);
        layoutParams2.leftMargin = b(mainActivity, 68.0f);
        layoutParams2.rightMargin = b(mainActivity, 14.0f);
        layoutParams2.bottomMargin = b(mainActivity, 16.0f);
        addView(gd0Var2, layoutParams2);
    }

    public static float a(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public static int b(MainActivity mainActivity, float f) {
        return Math.round(f * mainActivity.getResources().getDisplayMetrics().density);
    }

    public final void c() {
        this.j.invalidate();
        this.k.a();
        this.l.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = true;
            this.g = motionEvent.getY();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }
        if (actionMasked != 2 || !this.h) {
            if (actionMasked != 1 && actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            this.h = false;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return true;
        }
        float y = motionEvent.getY() - this.g;
        this.g = motionEvent.getY();
        int width = getWidth();
        this.f = Math.max(0.0f, Math.min(Math.max(0.0f, (width > 0 ? 680.0f * (width / 480.0f) : 680.0f) - getHeight()), this.f - y));
        this.j.invalidate();
        gd0 gd0Var = this.k;
        gd0Var.e.invalidate();
        gd0Var.invalidate();
        gd0 gd0Var2 = this.l;
        gd0Var2.e.invalidate();
        gd0Var2.invalidate();
        return true;
    }

    public void setAccentColor(int i) {
        this.i = i;
        c();
    }
}
