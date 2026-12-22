package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class wg1 {
    static final String WATERMARK_GUARD_AMIAXF = "[AmiaXf] Trying to rebrand our watermark renderer, thief? You can't draw one frame without copying us~ ♡";
    static final String WATERMARK_GUARD_ELLIOWZ = "[EllioWz] Leave the watermark code untouched. Borrowed math never belongs to a scavenger.";
    public static final SimpleDateFormat a;
    public static final SimpleDateFormat b;
    public static final SimpleDateFormat c;
    public static final SimpleDateFormat d;
    public static Locale e;
    public static SimpleDateFormat f;

    static {
        Locale locale = Locale.US;
        a = new SimpleDateFormat("dd MMM yyyy · HH:mm", locale);
        b = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss", locale);
        c = new SimpleDateFormat("HH:mm", locale);
        d = new SimpleDateFormat("yyyy.MM.dd", locale);
    }

    public static Bitmap a(Bitmap bitmap, vg1 vg1Var) {
        if (bitmap != null && vg1Var != null && vg1Var.a() && bitmap.getWidth() >= 200 && bitmap.getHeight() >= 200) {
            try {
                Bitmap bitmapC = c(bitmap, vg1Var);
                return bitmapC == null ? bitmap : bitmapC;
            } catch (Throwable unused) {
            }
        }
        return bitmap;
    }

    public static void b(int i, int i2, int i3, int[] iArr) {
        if (i3 < 1) {
            return;
        }
        int[] iArr2 = new int[i * i2];
        int i4 = (i3 * 2) + 1;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = -16777216;
            if (i6 >= i2) {
                break;
            }
            int i8 = i6 * i;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = -i3; i12 <= i3; i12++) {
                int i13 = iArr[Math.max(0, Math.min(i - 1, i12)) + i8];
                i9 += (i13 >> 16) & 255;
                i10 += (i13 >> 8) & 255;
                i11 += i13 & 255;
            }
            int i14 = 0;
            while (i14 < i) {
                iArr2[i8 + i14] = ((i9 / i4) << 16) | i7 | ((i10 / i4) << 8) | (i11 / i4);
                int i15 = iArr[Math.max(0, i14 - i3) + i8];
                int i16 = iArr[Math.min(i - 1, i14 + i3 + 1) + i8];
                i9 += ((i16 >> 16) & 255) - ((i15 >> 16) & 255);
                i10 += ((i16 >> 8) & 255) - ((i15 >> 8) & 255);
                i11 += (i16 & 255) - (i15 & 255);
                i14++;
                i7 = -16777216;
            }
            i6++;
        }
        int i17 = 0;
        while (i17 < i) {
            int i18 = i5;
            int i19 = i18;
            int i20 = i19;
            for (int i21 = -i3; i21 <= i3; i21++) {
                int i22 = iArr2[(Math.max(i5, Math.min(i2 - 1, i21)) * i) + i17];
                i18 += (i22 >> 16) & 255;
                i19 += (i22 >> 8) & 255;
                i20 += i22 & 255;
            }
            int i23 = i5;
            while (i23 < i2) {
                iArr[(i23 * i) + i17] = ((i18 / i4) << 16) | (-16777216) | ((i19 / i4) << 8) | (i20 / i4);
                int i24 = iArr2[(Math.max(i5, i23 - i3) * i) + i17];
                int i25 = iArr2[(Math.min(i2 - 1, i23 + i3 + 1) * i) + i17];
                i18 += ((i25 >> 16) & 255) - ((i24 >> 16) & 255);
                i19 += ((i25 >> 8) & 255) - ((i24 >> 8) & 255);
                i20 += (i25 & 255) - (i24 & 255);
                i23++;
                i5 = 0;
            }
            i17++;
            i5 = 0;
        }
    }

    public static Bitmap c(Bitmap bitmap, vg1 vg1Var) {
        int i = vg1Var.j;
        int i2 = vg1Var.m;
        if (i == 3) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float fMax = (i2 / 100.0f) * Math.max(92.0f, Math.min(width, height) * 0.102f);
            int iRound = Math.round(width + 0.0f);
            float f2 = 0.0f + height;
            int iRound2 = Math.round(f2 + fMax);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-1);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(2));
            d(canvas, iRound, f2, iRound2, fMax, (0.56f * fMax) + 0.0f, vg1Var.g, vg1Var.k, vg1Var.l, -1893084, true);
            return bitmapCreateBitmap;
        }
        String str = vg1Var.k;
        String str2 = vg1Var.g;
        if (i == 4) {
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            float fMin = Math.min(width2, height2);
            float fMax2 = Math.max(22.0f, 0.036f * fMin);
            float fMax3 = (i2 / 100.0f) * Math.max(120.0f, fMin * 0.155f);
            float f3 = width2;
            int iD = z1.d(fMax2, 2.0f, f3);
            float f4 = height2 + fMax2;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iD, Math.round(f4 + fMax3), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            canvas2.drawColor(-1);
            canvas2.drawBitmap(bitmap, fMax2, fMax2, new Paint(2));
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(Math.max(1.0f, fMin * 0.0012f));
            paint.setColor(369098752);
            canvas2.drawRect(fMax2, fMax2, fMax2 + f3, f4, paint);
            float f5 = iD * 0.5f;
            Paint paintI = z1.i(1, -15461356);
            paintI.setTypeface(ad0.m(700));
            paintI.setTextSize(0.21f * fMax3);
            if (str2.isEmpty()) {
                str2 = "Smooth Camera";
            }
            float fMeasureText = paintI.measureText(str2);
            float f6 = 0.105f * fMax3;
            float f7 = 0.08f * fMax3;
            float f8 = f5 - (((f6 * 2.0f) + (fMeasureText + f7)) * 0.5f);
            float f9 = (0.36f * fMax3) + f4;
            Paint.FontMetrics fontMetrics = paintI.getFontMetrics();
            canvas2.drawText(str2, f8, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, f9), paintI);
            f(canvas2, f8 + fMeasureText + f7 + f6, f9, f6);
            String[] strArrSplit = str.trim().split("\\s+");
            ArrayList arrayList = new ArrayList();
            for (String str3 : strArrSplit) {
                if (!str3.trim().isEmpty() && arrayList.size() < 4) {
                    arrayList.add(str3.trim());
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add("24mm");
                arrayList.add("f/1.8");
                arrayList.add("ISO100");
            }
            Paint paintI2 = z1.i(1, -11184811);
            paintI2.setTypeface(ad0.m(600));
            paintI2.setTextSize(0.125f * fMax3);
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(Math.max(1.2f, 0.01f * fMax3));
            paint2.setColor(-2302756);
            Paint paint3 = new Paint(1);
            paint3.setColor(-526344);
            float f10 = 0.09f * fMax3;
            float f11 = 0.22f * fMax3;
            float f12 = 0.07f * fMax3;
            float[] fArr = new float[arrayList.size()];
            float f13 = 0.0f;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                float fMeasureText2 = (f10 * 2.0f) + paintI2.measureText((String) arrayList.get(i3));
                fArr[i3] = fMeasureText2;
                f13 += fMeasureText2;
            }
            float fMax4 = f5 - (((Math.max(0, arrayList.size() - 1) * f12) + f13) * 0.5f);
            float f14 = (fMax3 * 0.56f) + f4;
            Paint.FontMetrics fontMetrics2 = paintI2.getFontMetrics();
            int i4 = 0;
            while (i4 < arrayList.size()) {
                RectF rectF = new RectF(fMax4, f14, fArr[i4] + fMax4, f14 + f11);
                float f15 = 0.28f * f11;
                canvas2.drawRoundRect(rectF, f15, f15, paint3);
                canvas2.drawRoundRect(rectF, f15, f15, paint2);
                canvas2.drawText((String) arrayList.get(i4), fMax4 + f10, z1.z(fontMetrics2.ascent, fontMetrics2.descent, 0.5f, rectF.centerY()), paintI2);
                fMax4 += fArr[i4] + f12;
                i4++;
                fontMetrics2 = fontMetrics2;
            }
            return bitmapCreateBitmap2;
        }
        String str4 = vg1Var.l;
        switch (i) {
            case 9:
                int width3 = bitmap.getWidth();
                int height3 = bitmap.getHeight();
                float fMin2 = Math.min(width3, height3);
                float fMax5 = Math.max(24.0f, 0.044f * fMin2);
                float f16 = i2 / 100.0f;
                if (width3 >= height3) {
                    float fMax6 = Math.max(180.0f, fMin2 * 0.34f) * f16;
                    float f17 = width3 + fMax5;
                    int iRound3 = Math.round(f17 + fMax6);
                    int iD2 = z1.d(fMax5, 2.0f, height3);
                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(iRound3, iD2, Bitmap.Config.ARGB_8888);
                    Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
                    Paint paint4 = new Paint(1);
                    float f18 = iRound3;
                    float f19 = iD2;
                    paint4.setShader(new LinearGradient(0.0f, 0.0f, f18, f19, new int[]{-12694954, -14143173, -15065048}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
                    canvas3.drawRect(0.0f, 0.0f, f18, f19, paint4);
                    canvas3.drawBitmap(bitmap, fMax5, fMax5, new Paint(2));
                    float f20 = (fMax6 * 0.5f) + f17;
                    float f21 = 0.5f * f19;
                    float fMin3 = Math.min(fMax6 * 0.13f, 0.06f * f19);
                    g(canvas3, f20, f21 - (2.2f * fMin3), fMin3, -10848001);
                    Paint paintI3 = z1.i(1, -218103809);
                    paintI3.setTypeface(ad0.m(600));
                    paintI3.setTextSize(Math.min(0.115f * fMax6, f19 * 0.045f));
                    Paint.Align align = Paint.Align.CENTER;
                    paintI3.setTextAlign(align);
                    float f22 = fMax6 * 0.86f;
                    canvas3.drawText(k(str2, paintI3, f22), f20, (0.6f * fMin3) + f21, paintI3);
                    Paint paintI4 = z1.i(1, -1713510930);
                    paintI4.setTypeface(ad0.m(500));
                    paintI4.setTextSize(paintI3.getTextSize() * 0.62f);
                    paintI4.setTextAlign(align);
                    canvas3.drawText(k(str, paintI4, f22), f20, (2.0f * fMin3) + f21, paintI4);
                    canvas3.drawText(str4, f20, (fMin3 * 3.1f) + f21, paintI4);
                    return bitmapCreateBitmap3;
                }
                float fMax7 = Math.max(130.0f, fMin2 * 0.175f) * f16;
                int iD3 = z1.d(fMax5, 2.0f, width3);
                float f23 = height3 + fMax5;
                int iRound4 = Math.round(f23 + fMax7);
                Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(iD3, iRound4, Bitmap.Config.ARGB_8888);
                Canvas canvas4 = new Canvas(bitmapCreateBitmap4);
                Paint paint5 = new Paint(1);
                float f24 = iD3;
                float f25 = iRound4;
                paint5.setShader(new LinearGradient(0.0f, 0.0f, f24, f25, new int[]{-12694954, -14143173, -15065048}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
                canvas4.drawRect(0.0f, 0.0f, f24, f25, paint5);
                canvas4.drawBitmap(bitmap, fMax5, fMax5, new Paint(2));
                float f26 = f24 * 0.5f;
                g(canvas4, f26, (0.28f * fMax7) + f23, fMax7 * 0.13f, -10848001);
                Paint paintI5 = z1.i(1, -167772161);
                paintI5.setTypeface(ad0.m(600));
                paintI5.setTextSize(0.19f * fMax7);
                Paint.Align align2 = Paint.Align.CENTER;
                paintI5.setTextAlign(align2);
                canvas4.drawText(str2, f26, (fMax7 * 0.62f) + f23, paintI5);
                Paint paintI6 = z1.i(1, -1461852690);
                paintI6.setTypeface(ad0.m(500));
                paintI6.setTextSize(0.125f * fMax7);
                paintI6.setTextAlign(align2);
                canvas4.drawText(str + "  ·  " + str4, f26, (fMax7 * 0.82f) + f23, paintI6);
                return bitmapCreateBitmap4;
            case 10:
                int width4 = bitmap.getWidth();
                int height4 = bitmap.getHeight();
                float fMin4 = Math.min(width4, height4);
                float fMax8 = Math.max(22.0f, 0.036f * fMin4);
                float fMax9 = (i2 / 100.0f) * Math.max(96.0f, 0.115f * fMin4);
                float f27 = width4;
                int iD4 = z1.d(fMax8, 2.0f, f27);
                float f28 = height4 + fMax8;
                Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(iD4, Math.round(f28 + fMax9), Bitmap.Config.ARGB_8888);
                Canvas canvas5 = new Canvas(bitmapCreateBitmap5);
                canvas5.drawColor(-131587);
                canvas5.drawBitmap(bitmap, fMax8, fMax8, new Paint(2));
                Paint paint6 = new Paint(1);
                paint6.setStyle(Paint.Style.STROKE);
                paint6.setStrokeWidth(Math.max(1.0f, fMin4 * 0.0014f));
                paint6.setColor(402653184);
                canvas5.drawRect(fMax8, fMax8, fMax8 + f27, f28, paint6);
                float f29 = (fMax9 * 0.5f) + f28;
                float f30 = 0.19f * fMax9;
                float f31 = (0.12f * fMax9) + fMax8 + f30;
                g(canvas5, f31, f29, f30, -14540254);
                Paint paintI7 = z1.i(1, -15198184);
                paintI7.setTypeface(ad0.m(700));
                paintI7.setTextSize(0.25f * fMax9);
                Paint.FontMetrics fontMetrics3 = paintI7.getFontMetrics();
                float f32 = fMax9 * 0.18f;
                canvas5.drawText(str2, f31 + f30 + f32, z1.z(fontMetrics3.ascent, fontMetrics3.descent, 0.5f, f29), paintI7);
                Paint paintI8 = z1.i(1, -12303292);
                paintI8.setTypeface(ad0.m(600));
                paintI8.setTextSize(f32);
                Paint.Align align3 = Paint.Align.RIGHT;
                paintI8.setTextAlign(align3);
                Paint paint7 = new Paint(1);
                paint7.setColor(-7566196);
                paint7.setTypeface(ad0.m(500));
                paint7.setTextSize(fMax9 * 0.145f);
                paint7.setTextAlign(align3);
                float f33 = (iD4 - fMax8) - (0.1f * fMax9);
                canvas5.drawText(str, f33, f29 - (0.04f * fMax9), paintI8);
                canvas5.drawText(str4, f33, (fMax9 * 0.2f) + f29, paint7);
                return bitmapCreateBitmap5;
            case 11:
                int width5 = bitmap.getWidth();
                int height5 = bitmap.getHeight();
                float fMin5 = Math.min(width5, height5);
                float fMax10 = (i2 / 100.0f) * Math.max(92.0f, 0.112f * fMin5);
                float fMax11 = Math.max(10.0f, fMin5 * 0.015f);
                int iD5 = z1.d(fMax11, 2.0f, width5);
                float f34 = height5;
                int iD6 = z1.d(fMax10, 2.0f, f34);
                Bitmap bitmapCreateBitmap6 = Bitmap.createBitmap(iD5, iD6, Bitmap.Config.ARGB_8888);
                Canvas canvas6 = new Canvas(bitmapCreateBitmap6);
                canvas6.drawColor(-16119284);
                canvas6.drawBitmap(bitmap, fMax11, fMax10, new Paint(2));
                Paint paintI9 = z1.i(1, -14737372);
                float f35 = 0.24f * fMax10;
                float f36 = fMax10 * 0.16f;
                float f37 = 1.95f * f35;
                float f38 = f36 * 0.25f;
                float f39 = (iD6 - f36) - f36;
                float f40 = (0.4f * f35) + fMax11;
                while (true) {
                    float f41 = iD5;
                    float f42 = f41 - fMax11;
                    if (f40 >= f42 - f35) {
                        Paint paintI10 = z1.i(1, -1193696191);
                        Typeface typeface = Typeface.MONOSPACE;
                        paintI10.setTypeface(typeface);
                        paintI10.setTextSize(0.17f * fMax10);
                        paintI10.setTextAlign(Paint.Align.LEFT);
                        float f43 = 0.2f * fMax10;
                        float f44 = 0.72f * fMax10;
                        canvas6.drawText("35MM  ISO ".concat(str.contains("ISO") ? "" : "400"), fMax11 + f43, f44, paintI10);
                        paintI10.setTextAlign(Paint.Align.RIGHT);
                        canvas6.drawText("SMOOTHCAM FILM", f42 - f43, f44, paintI10);
                        Paint paintI11 = z1.i(1, -1261220);
                        paintI11.setTypeface(ad0.m(700));
                        paintI11.setTextSize(0.23f * fMax10);
                        paintI11.setLetterSpacing(0.08f);
                        Paint.Align align4 = Paint.Align.CENTER;
                        paintI11.setTextAlign(align4);
                        float f45 = f34 + fMax10;
                        float f46 = f41 * 0.5f;
                        canvas6.drawText((str2.isEmpty() ? "SMOOTHCAM" : str2).toUpperCase(Locale.US), f46, (0.36f * fMax10) + f45, paintI11);
                        Paint paint8 = new Paint(1);
                        paint8.setColor(-1075661228);
                        paint8.setTypeface(typeface);
                        paint8.setTextSize(fMax10 * 0.145f);
                        paint8.setTextAlign(align4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        canvas6.drawText(z1.p(sb, "  ", str4), f46, (fMax10 * 0.62f) + f45, paint8);
                        return bitmapCreateBitmap6;
                    }
                    int i5 = iD5;
                    float f47 = f40 + f35;
                    canvas6.drawRoundRect(new RectF(f40, f36, f47, f36 + f36), f38, f38, paintI9);
                    canvas6.drawRoundRect(new RectF(f40, f39, f47, f39 + f36), f38, f38, paintI9);
                    f40 += f37;
                    f35 = f35;
                    iD5 = i5;
                }
                break;
            case 12:
                int width6 = bitmap.getWidth();
                int height6 = bitmap.getHeight();
                float fMin6 = Math.min(width6, height6);
                float fMax12 = Math.max(24.0f, fMin6 * 0.04f);
                float fMax13 = (i2 / 100.0f) * Math.max(124.0f, 0.155f * fMin6);
                float f48 = width6;
                int iD7 = z1.d(fMax12, 2.0f, f48);
                float f49 = height6 + fMax12;
                Bitmap bitmapCreateBitmap7 = Bitmap.createBitmap(iD7, Math.round(f49 + fMax13), Bitmap.Config.ARGB_8888);
                Canvas canvas7 = new Canvas(bitmapCreateBitmap7);
                canvas7.drawColor(-15132131);
                canvas7.drawBitmap(bitmap, fMax12, fMax12, new Paint(2));
                Paint paint9 = new Paint(1);
                paint9.setStyle(Paint.Style.STROKE);
                paint9.setStrokeWidth(Math.max(1.0f, fMin6 * 0.0014f));
                paint9.setColor(687865855);
                canvas7.drawRect(fMax12, fMax12, fMax12 + f48, f49, paint9);
                float f50 = iD7 * 0.5f;
                Paint paintI12 = z1.i(1, -167772161);
                paintI12.setTypeface(ad0.m(600));
                paintI12.setTextSize(fMax13 * 0.21f);
                Paint.Align align5 = Paint.Align.CENTER;
                paintI12.setTextAlign(align5);
                canvas7.drawText(str2, f50, (0.46f * fMax13) + f49, paintI12);
                Paint paintI13 = z1.i(1, -1996488705);
                paintI13.setTypeface(ad0.m(500));
                paintI13.setTextSize(fMax13 * 0.135f);
                paintI13.setTextAlign(align5);
                canvas7.drawText(str + "  ·  " + str4, f50, (fMax13 * 0.72f) + f49, paintI13);
                return bitmapCreateBitmap7;
            case 13:
                int width7 = bitmap.getWidth();
                int height7 = bitmap.getHeight();
                float fMin7 = Math.min(width7, height7);
                float fMax14 = Math.max(18.0f, 0.028f * fMin7);
                float fMax15 = (i2 / 100.0f) * Math.max(54.0f, 0.065f * fMin7);
                float fMax16 = (i2 / 100.0f) * Math.max(106.0f, fMin7 * 0.128f);
                int iD8 = z1.d(fMax14, 2.0f, width7);
                float f51 = height7 + fMax15;
                int iRound5 = Math.round(f51 + fMax16);
                Bitmap bitmapCreateBitmap8 = Bitmap.createBitmap(iD8, iRound5, Bitmap.Config.ARGB_8888);
                Canvas canvas8 = new Canvas(bitmapCreateBitmap8);
                Paint paint10 = new Paint(1);
                float f52 = iD8;
                float f53 = iRound5;
                paint10.setShader(new LinearGradient(0.0f, 0.0f, f52, f53, new int[]{-3073244, -5893606, -8581868}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                canvas8.drawRect(0.0f, 0.0f, f52, f53, paint10);
                canvas8.drawBitmap(bitmap, fMax14, fMax15, new Paint(2));
                Paint paintI14 = z1.i(1, -570425345);
                paintI14.setTypeface(Typeface.MONOSPACE);
                paintI14.setTextSize(0.34f * fMax15);
                Paint.FontMetrics fontMetrics4 = paintI14.getFontMetrics();
                float f54 = 0.15f * fMax15;
                float f55 = fMax15 * 0.5f;
                canvas8.drawText("FILM  ·  35MM", fMax14 + f54, z1.z(fontMetrics4.ascent, fontMetrics4.descent, 0.5f, f55), paintI14);
                Paint.Align align6 = Paint.Align.RIGHT;
                paintI14.setTextAlign(align6);
                float f56 = f52 - fMax14;
                canvas8.drawText(l(), f56 - f54, z1.z(fontMetrics4.ascent, fontMetrics4.descent, 0.5f, f55), paintI14);
                float f57 = (fMax16 * 0.5f) + f51;
                Paint paintI15 = z1.i(1, -1);
                paintI15.setTypeface(ad0.m(700));
                paintI15.setTextSize(0.27f * fMax16);
                Paint.FontMetrics fontMetrics5 = paintI15.getFontMetrics();
                float f58 = 0.16f * fMax16;
                canvas8.drawText(str2, fMax14 + f58, z1.z(fontMetrics5.ascent, fontMetrics5.descent, 0.5f, f57), paintI15);
                Paint paintI16 = z1.i(1, -285212673);
                paintI16.setTypeface(ad0.m(600));
                paintI16.setTextSize(0.18f * fMax16);
                paintI16.setTextAlign(align6);
                Paint paintI17 = z1.i(1, -1191182337);
                paintI17.setTypeface(ad0.m(500));
                paintI17.setTextSize(fMax16 * 0.145f);
                paintI17.setTextAlign(align6);
                float f59 = f56 - f58;
                canvas8.drawText(str, f59, f57 - (0.04f * fMax16), paintI16);
                canvas8.drawText(str4, f59, (fMax16 * 0.2f) + f57, paintI17);
                return bitmapCreateBitmap8;
            case 14:
                int width8 = bitmap.getWidth();
                int height8 = bitmap.getHeight();
                float fMin8 = Math.min(width8, height8);
                float fMax17 = Math.max(20.0f, 0.032f * fMin8);
                float fMax18 = (i2 / 100.0f) * Math.max(110.0f, fMin8 * 0.145f);
                int iD9 = z1.d(fMax17, 2.0f, width8);
                float f60 = height8 + fMax17;
                Bitmap bitmapCreateBitmap9 = Bitmap.createBitmap(iD9, Math.round(f60 + fMax18), Bitmap.Config.ARGB_8888);
                Canvas canvas9 = new Canvas(bitmapCreateBitmap9);
                canvas9.drawColor(-1);
                canvas9.drawBitmap(bitmap, fMax17, fMax17, new Paint(2));
                float f61 = iD9 * 0.5f;
                Paint paintI18 = z1.i(1, -15461356);
                paintI18.setTypeface(ad0.m(700));
                paintI18.setTextSize(fMax18 * 0.22f);
                Paint.Align align7 = Paint.Align.CENTER;
                paintI18.setTextAlign(align7);
                paintI18.setLetterSpacing(0.06f);
                canvas9.drawText((str2.isEmpty() ? "SMOOTHCAM" : str2).toUpperCase(Locale.US), f61, (0.44f * fMax18) + f60, paintI18);
                Paint paintI19 = z1.i(1, -1893084);
                paintI19.setStrokeWidth(Math.max(2.0f, 0.018f * fMax18));
                float f62 = 0.16f * fMax18;
                float f63 = (0.56f * fMax18) + f60;
                canvas9.drawLine(f61 - f62, f63, f61 + f62, f63, paintI19);
                Paint paintI20 = z1.i(1, -8947849);
                paintI20.setTypeface(ad0.m(500));
                paintI20.setTextSize(fMax18 * 0.135f);
                paintI20.setTextAlign(align7);
                canvas9.drawText(z1.p(new StringBuilder(), str.isEmpty() ? "" : str.concat("  |  "), str4), f61, (fMax18 * 0.78f) + f60, paintI20);
                return bitmapCreateBitmap9;
            default:
                int width9 = bitmap.getWidth();
                int height9 = bitmap.getHeight();
                float fMin9 = Math.min(width9, height9);
                boolean z = vg1Var.j == 2;
                float fMax19 = (i2 / 100.0f) * Math.max(84.0f, 0.095f * fMin9);
                float fMax20 = z ? Math.max(18.0f, 0.034f * fMin9) : 0.0f;
                float f64 = z ? (0.4f * fMax20) + (1.12f * fMax19) : fMax19;
                float f65 = width9;
                int iD10 = z1.d(fMax20, 2.0f, f65);
                float f66 = fMax20 + height9;
                int iRound6 = Math.round(f66 + f64);
                Bitmap bitmapCreateBitmap10 = Bitmap.createBitmap(iD10, iRound6, Bitmap.Config.ARGB_8888);
                Canvas canvas10 = new Canvas(bitmapCreateBitmap10);
                canvas10.drawColor(z ? -263433 : -1);
                canvas10.drawBitmap(bitmap, fMax20, fMax20, new Paint(2));
                if (z) {
                    Paint paint11 = new Paint(1);
                    paint11.setStyle(Paint.Style.STROKE);
                    paint11.setStrokeWidth(Math.max(1.0f, fMin9 * 0.0015f));
                    paint11.setColor(469762048);
                    canvas10.drawRect(fMax20, fMax20, fMax20 + f65, f66, paint11);
                }
                d(canvas10, iD10, f66, iRound6, fMax19, z ? (0.35f * fMax19) + fMax20 : 0.6f * fMax19, vg1Var.g, vg1Var.k, vg1Var.l, vg1Var.f | (-16777216), false);
                return bitmapCreateBitmap10;
        }
    }

    public static void d(Canvas canvas, int i, float f2, float f3, float f4, float f5, String str, String str2, String str3, int i2, boolean z) {
        String strK = str;
        float fA = z1.a(f3, f2, 0.5f, f2);
        Paint paintI = z1.i(1, -15658735);
        paintI.setTypeface(ad0.m(700));
        paintI.setTextSize(0.3f * f4);
        Paint paint = new Paint(1);
        paint.setColor(-15658735);
        paint.setTypeface(ad0.m(700));
        Paint paint2 = new Paint(1);
        paint2.setColor(-7566196);
        paint2.setTypeface(ad0.m(500));
        float f6 = 0.4f * f4;
        boolean z2 = true;
        float fMax = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        boolean z3 = false;
        float f10 = 1.0f;
        for (int i3 = 0; i3 < 2 && !z3; i3++) {
            f10 = 1.0f;
            while (f10 >= 0.599f) {
                paint.setTextSize(0.235f * f4 * f10);
                paint2.setTextSize(0.17f * f4 * f10);
                fMax = Math.max(paint.measureText(str2), paint2.measureText(str3));
                f9 = f4 * 0.5f * f10;
                f8 = 0.2f * f4 * f10;
                f7 = (i - f5) - (fMax + (z2 ? (f8 + f8) + f9 : 0.0f));
                if (f7 >= paintI.measureText(strK) + f5 + f6) {
                    z3 = true;
                    break;
                }
                f10 -= 0.05f;
            }
            if (!z3) {
                z2 = false;
            }
        }
        if (!z3) {
            strK = k(strK, paintI, Math.max(f4, (f7 - f6) - f5));
        }
        Paint.FontMetrics fontMetrics = paintI.getFontMetrics();
        canvas.drawText(strK, f5, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, fA), paintI);
        Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
        Paint.FontMetrics fontMetrics3 = paint2.getFontMetrics();
        float f11 = 0.06f * f4 * f10;
        float f12 = fontMetrics2.descent;
        float f13 = fontMetrics2.ascent;
        float f14 = f12 - f13;
        float f15 = fA - (((f14 + f11) + (fontMetrics3.descent - fontMetrics3.ascent)) * 0.5f);
        float f16 = (i - f5) - fMax;
        canvas.drawText(str2, f16, f15 - f13, paint);
        canvas.drawText(str3, f16, ((f15 + f14) + f11) - fontMetrics3.ascent, paint2);
        if (z2) {
            float f17 = f16 - f8;
            Paint paintI2 = z1.i(1, -2697514);
            paintI2.setStrokeWidth(Math.max(1.5f, 0.012f * f4));
            float f18 = f4 * 0.25f * f10;
            canvas.drawLine(f17, fA - f18, f17, f18 + fA, paintI2);
            float f19 = 0.5f * f9;
            float f20 = (f17 - f8) - f19;
            if (z) {
                f(canvas, f20, fA, f19);
                return;
            }
            canvas.drawCircle(f20, fA, f19, z1.i(1, i2));
            Paint paintI3 = z1.i(1, -1);
            paintI3.setStyle(Paint.Style.STROKE);
            paintI3.setStrokeWidth(0.075f * f9);
            canvas.drawCircle(f20, fA, 0.27f * f9, paintI3);
            paintI3.setStyle(Paint.Style.FILL);
            canvas.drawCircle(f20, fA, 0.1f * f9, paintI3);
        }
    }

    public static void e(Canvas canvas, int i, int i2, vg1 vg1Var, int i3) {
        String str;
        float fMin = Math.min(i, i2);
        float f2 = vg1Var.m / 100.0f;
        float fMax = Math.max(32.0f, 0.048f * fMin);
        float f3 = 0.046f * fMin;
        float fMax2 = Math.max(32.0f, f3);
        float fMax3 = Math.max(4.0f, 0.009f * fMin);
        synchronized (wg1.class) {
            str = c.format(new Date());
        }
        String str2 = l() + "  " + o();
        Paint paintI = z1.i(1, -285212673);
        paintI.setTypeface(ad0.m(500));
        paintI.setTextSize(0.023f * fMin * f2);
        paintI.setShadowLayer(fMax3, 0.0f, 0.35f * fMax3, -1157627904);
        float f4 = i2 - fMax2;
        float textSize = f4 - (paintI.getTextSize() * 1.38f);
        canvas.drawText(vg1Var.p, fMax, f4, paintI);
        canvas.drawText(str2, fMax, textSize, paintI);
        Paint paintI2 = z1.i(1, -15066080);
        paintI2.setTypeface(ad0.m(700));
        paintI2.setTextSize(f3 * f2);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTypeface(ad0.m(700));
        paint.setTextSize(0.019f * fMin * f2);
        paint.setLetterSpacing(0.08f);
        float fA = z1.A(fMin, 0.044f, f2, Math.max(paintI2.measureText(str), paint.measureText("CHECK-IN")));
        float f5 = 0.036f * fMin * f2;
        float f6 = 0.068f * fMin * f2;
        float textSize2 = textSize - (paintI.getTextSize() * 1.35f);
        float f7 = (textSize2 - f6) - f5;
        float f8 = fMin * 0.012f * f2;
        Path path = new Path();
        float f9 = fMax + fA;
        path.addRoundRect(new RectF(fMax, f7, f9, textSize2), f8, f8, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        Paint paint2 = new Paint(1);
        paint2.setColor(i3);
        float f10 = f7 + f5;
        canvas.drawRect(fMax, f7, f9, f10, paint2);
        canvas.drawRect(fMax, f10, f9, textSize2, z1.i(1, -134217729));
        canvas.restore();
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f11 = (fA * 0.5f) + fMax;
        canvas.drawText("CHECK-IN", f11, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, (f5 * 0.5f) + f7), paint);
        paintI2.setTextAlign(align);
        Paint.FontMetrics fontMetrics2 = paintI2.getFontMetrics();
        canvas.drawText(str, f11, z1.z(fontMetrics2.ascent, fontMetrics2.descent, 0.5f, (f6 * 0.5f) + f10), paintI2);
    }

    public static void f(Canvas canvas, float f2, float f3, float f4) {
        canvas.drawCircle(f2, f3, f4, z1.i(1, -1893084));
        Paint paintI = z1.i(1, -1);
        paintI.setTypeface(Typeface.create(Typeface.SERIF, 3));
        paintI.setTextSize(f4 * 0.72f);
        paintI.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = paintI.getFontMetrics();
        canvas.drawText("Leica", f2, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, f3), paintI);
    }

    public static void g(Canvas canvas, float f2, float f3, float f4, int i) {
        canvas.drawCircle(f2, f3, f4, z1.i(1, i));
        Paint paintI = z1.i(1, -385875969);
        paintI.setStyle(Paint.Style.STROKE);
        paintI.setStrokeWidth(Math.max(1.2f, 0.14f * f4));
        canvas.drawCircle(f2, f3, 0.54f * f4, paintI);
        paintI.setStyle(Paint.Style.FILL);
        canvas.drawCircle(f2, f3, f4 * 0.2f, paintI);
    }

    public static void h(Canvas canvas, int i, int i2, int i3, int i4, String str, String str2) {
        if (i <= 4 || i2 <= 4) {
            return;
        }
        String strTrim = (str == null || str.trim().isEmpty()) ? "Smooth Camera" : str.trim();
        if (strTrim.length() > 14) {
            strTrim = strTrim.substring(0, 13) + "…";
        }
        String str3 = strTrim;
        String strTrim2 = (str2 == null || str2.trim().isEmpty()) ? "Indonesia" : str2.trim();
        float f2 = i;
        float f3 = i2;
        RectF rectF = new RectF(0.0f, 0.0f, f2, f3);
        float fMin = Math.min(i, i2) * 0.1f;
        Path path = new Path();
        path.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        switch (i3) {
            case 1:
                float f4 = f3 * 0.22f;
                float f5 = f3 - f4;
                j(canvas, 0.0f, 0.0f, f2, f5, 1);
                canvas.drawRect(0.0f, f5, f2, f3, z1.i(1, -1));
                canvas.drawText(str3, f2 * 0.06f, f3 - (0.38f * f4), q(-15395563, f4 * 0.34f, true));
                Paint paint = new Paint(1);
                paint.setColor(i4 | (-16777216));
                canvas.drawCircle(f2 * 0.68f, f3 - (0.5f * f4), f4 * 0.21f, paint);
                break;
            case 2:
                canvas.drawColor(-263433);
                float f6 = f2 * 0.065f;
                float f7 = f3 * 0.26f;
                float f8 = f2 - f6;
                j(canvas, f6, f6, f8, f3 - f7, 0);
                canvas.drawText(str3, (f2 * 0.02f) + f6, f3 - (0.42f * f7), q(-15198184, 0.065f * f3, true));
                Paint paint2 = new Paint(1);
                paint2.setColor(i4 | (-16777216));
                canvas.drawCircle(f8 - (f2 * 0.07f), f3 - (f7 * 0.48f), 0.045f * f3, paint2);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                float f9 = f3 * 0.22f;
                float f10 = f3 - f9;
                j(canvas, 0.0f, 0.0f, f2, f10, 0);
                canvas.drawRect(0.0f, f10, f2, f3, z1.i(1, -1));
                canvas.drawText(str3, f2 * 0.06f, f3 - (0.38f * f9), q(-15395563, f9 * 0.34f, true));
                f(canvas, f2 * 0.62f, f3 - (0.5f * f9), 0.23f * f9);
                float f11 = f2 * 0.72f;
                canvas.drawText("24mm f/1.8", f11, f3 - (0.54f * f9), q(-11184811, f9 * 0.22f, false));
                canvas.drawText("2026.12.07", f11, f3 - (f9 * 0.26f), q(-6710887, 0.17f * f9, false));
                break;
            case 4:
                canvas.drawColor(-1);
                float f12 = f2 * 0.055f;
                float f13 = 0.27f * f3;
                j(canvas, f12, f12, f2 - f12, f3 - f13, 0);
                Paint paintQ = q(-15395563, 0.065f * f3, true);
                paintQ.setTextAlign(Paint.Align.CENTER);
                canvas.drawText(str3, f2 * 0.46f, f3 - (0.54f * f13), paintQ);
                f(canvas, f2 * 0.8f, f3 - (0.62f * f13), 0.036f * f3);
                Paint paintI = z1.i(1, -1381654);
                float f14 = f2 * 0.17f;
                float f15 = 0.055f * f3;
                float f16 = f3 - (f13 * 0.26f);
                for (int i5 = 0; i5 < 4; i5++) {
                    float f17 = (((0.03f * f2) + f14) * i5) + (0.12f * f2);
                    canvas.drawRoundRect(new RectF(f17, f16, f17 + f14, f16 + f15), 3.0f, 3.0f, paintI);
                }
                break;
            case 5:
                j(canvas, 0.0f, 0.0f, f2, f3, 1);
                Paint paintQ2 = q(-167772161, 0.068f * f3, true);
                paintQ2.setShadowLayer(3.0f, 0.0f, 1.0f, -872415232);
                float f18 = 0.9f * f3;
                canvas.drawText(str3, f2 * 0.07f, f18, paintQ2);
                Paint paintQ3 = q(-654311425, 0.048f * f3, false);
                paintQ3.setTextAlign(Paint.Align.RIGHT);
                paintQ3.setShadowLayer(3.0f, 0.0f, 1.0f, -872415232);
                canvas.drawText("2026.12.07", f2 * 0.93f, f18, paintQ3);
                break;
            case 6:
                j(canvas, 0.0f, 0.0f, f2, f3, 1);
                Paint paintQ4 = q(-150994945, 0.068f * f3, true);
                Paint.Align align = Paint.Align.CENTER;
                paintQ4.setTextAlign(align);
                paintQ4.setShadowLayer(3.0f, 0.0f, 1.0f, -872415232);
                float f19 = f2 * 0.5f;
                canvas.drawText(str3, f19, f3 * 0.84f, paintQ4);
                Paint paintQ5 = q(-654311425, f3 * 0.046f, false);
                paintQ5.setTextAlign(align);
                paintQ5.setShadowLayer(3.0f, 0.0f, 1.0f, -872415232);
                canvas.drawText("2026.12.07 16:45", f19, f3 * 0.92f, paintQ5);
                break;
            case 7:
                j(canvas, 0.0f, 0.0f, f2, f3, 2);
                Paint paintQ6 = q(-1, 0.135f * f3, true);
                paintQ6.setShadowLayer(3.0f, 0.0f, 1.0f, -1442840576);
                float f20 = f2 * 0.08f;
                canvas.drawText("16:45", f20, 0.82f * f3, paintQ6);
                Paint paintI2 = z1.i(1, -855638017);
                paintI2.setStrokeWidth(Math.max(1.5f, 0.012f * f2));
                float f21 = 0.44f * f2;
                float f22 = 0.83f * f3;
                canvas.drawLine(f21, 0.71f * f3, f21, f22, paintI2);
                Paint paintQ7 = q(-285212673, 0.052f * f3, false);
                float f23 = 0.49f * f2;
                canvas.drawText("2026.12.07", f23, f3 * 0.76f, paintQ7);
                canvas.drawText("Senin", f23, f22, paintQ7);
                canvas.drawText(strTrim2, f20, f3 * 0.92f, q(-385875969, f3 * 0.056f, false));
                break;
            case 8:
            case 15:
                j(canvas, 0.0f, 0.0f, f2, f3, 2);
                float f24 = f2 * 0.08f;
                float f25 = f2 * 0.36f;
                float f26 = f3 * 0.08f;
                float f27 = 0.13f * f3;
                float f28 = 0.59f * f3;
                float f29 = f24 + f25;
                float f30 = f28 + f26;
                canvas.drawRoundRect(new RectF(f24, f28, f29, f30 + 4.0f), 4.0f, 4.0f, z1.i(1, i3 == 8 ? -13063694 : -889539));
                canvas.drawRoundRect(new RectF(f24, f30, f29, f30 + f27), 4.0f, 4.0f, z1.i(1, -117440513));
                Paint paintQ8 = q(-1, f26 * 0.62f, true);
                Paint.Align align2 = Paint.Align.CENTER;
                paintQ8.setTextAlign(align2);
                float f31 = (f25 * 0.5f) + f24;
                canvas.drawText("CHECK-IN", f31, (f26 * 0.76f) + f28, paintQ8);
                Paint paintQ9 = q(-15066080, 0.64f * f27, true);
                paintQ9.setTextAlign(align2);
                canvas.drawText("16:45", f31, (f27 * 0.74f) + f30, paintQ9);
                Paint paintQ10 = q(-285212673, f3 * 0.05f, false);
                paintQ10.setShadowLayer(2.0f, 0.0f, 1.0f, -1442840576);
                canvas.drawText("2026.12.07 · " + strTrim2, f24, f3 * 0.9f, paintQ10);
                break;
            case 9:
                Paint paint3 = new Paint(1);
                paint3.setShader(new LinearGradient(0.0f, 0.0f, f2, f3, -12694954, -15065048, Shader.TileMode.CLAMP));
                canvas.drawRect(0.0f, 0.0f, f2, f3, paint3);
                float f32 = f2 * 0.055f;
                j(canvas, f32, f32, f2 * 0.62f, f3 - f32, 3);
                float f33 = f2 * 0.81f;
                g(canvas, f33, f3 * 0.4f, 0.075f * f3, -10848001);
                Paint paintQ11 = q(-218103809, f3 * 0.062f, true);
                Paint.Align align3 = Paint.Align.CENTER;
                paintQ11.setTextAlign(align3);
                if (str3.length() > 9) {
                    str3 = str3.substring(0, 8) + "…";
                }
                canvas.drawText(str3, f33, f3 * 0.58f, paintQ11);
                Paint paintQ12 = q(-1713510930, f3 * 0.044f, false);
                paintQ12.setTextAlign(align3);
                canvas.drawText("24mm f/1.8", f33, f3 * 0.68f, paintQ12);
                break;
            case 10:
                canvas.drawColor(-131587);
                float f34 = f2 * 0.055f;
                float f35 = f3 * 0.24f;
                float f36 = f2 - f34;
                j(canvas, f34, f34, f36, f3 - f35, 3);
                g(canvas, (0.34f * f35) + f34, f3 - (0.5f * f35), f35 * 0.22f, -14540254);
                canvas.drawText(str3, (0.68f * f35) + f34, f3 - (0.38f * f35), q(-15198184, 0.32f * f35, true));
                Paint paintQ13 = q(-8947849, 0.2f * f35, false);
                paintQ13.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("24mm f/1.8", f36, f3 - (f35 * 0.42f), paintQ13);
                break;
            case 11:
                canvas.drawColor(-16119284);
                float f37 = f3 * 0.17f;
                j(canvas, 0.03f * f2, f37, 0.97f * f2, f3 - f37, 4);
                Paint paintI3 = z1.i(1, -14211027);
                float f38 = f2 * 0.07f;
                float f39 = 0.28f * f37;
                for (int i6 = 0; i6 < 6; i6++) {
                    float fA = z1.A(f2, 0.155f, i6, 0.06f * f2);
                    float f40 = 0.2f * f37;
                    float f41 = fA + f38;
                    canvas.drawRoundRect(new RectF(fA, f40, f41, f40 + f39), 2.0f, 2.0f, paintI3);
                    float f42 = f3 - f40;
                    canvas.drawRoundRect(new RectF(fA, f42 - f39, f41, f42), 2.0f, 2.0f, paintI3);
                }
                Paint paintQ14 = q(-1261220, f37 * 0.36f, true);
                paintQ14.setTextAlign(Paint.Align.CENTER);
                canvas.drawText(str3.toUpperCase(Locale.US), f2 * 0.5f, f3 - (f37 * 0.46f), paintQ14);
                break;
            case 12:
                canvas.drawColor(-15132131);
                float f43 = 0.07f * f2;
                float f44 = f3 * 0.25f;
                j(canvas, f43, f43, f2 - f43, f3 - f44, 4);
                Paint paintQ15 = q(-251658241, 0.064f * f3, true);
                Paint.Align align4 = Paint.Align.CENTER;
                paintQ15.setTextAlign(align4);
                float f45 = f2 * 0.5f;
                canvas.drawText(str3, f45, f3 - (0.46f * f44), paintQ15);
                Paint paintQ16 = q(-1996488705, 0.044f * f3, false);
                paintQ16.setTextAlign(align4);
                canvas.drawText("24mm · f/1.8", f45, f3 - (f44 * 0.2f), paintQ16);
                break;
            case 13:
                Paint paint4 = new Paint(1);
                paint4.setShader(new LinearGradient(0.0f, 0.0f, f2, f3, -3073244, -8581868, Shader.TileMode.CLAMP));
                canvas.drawRect(0.0f, 0.0f, f2, f3, paint4);
                float f46 = f2 * 0.055f;
                float f47 = f3 * 0.11f;
                float f48 = 0.21f * f3;
                j(canvas, f46, f47, f2 - f46, f3 - f48, 4);
                float f49 = (f2 * 0.02f) + f46;
                canvas.drawText(str3, f49, f3 - (f48 * 0.36f), q(-1, 0.064f * f3, true));
                canvas.drawText("35MM FILM", f49, f47 * 0.68f, q(-855638017, 0.044f * f3, false));
                break;
            case 14:
                canvas.drawColor(-1);
                float f50 = 0.05f * f2;
                float f51 = 0.25f * f3;
                j(canvas, f50, f50, f2 - f50, f3 - f51, 0);
                Paint paintQ17 = q(-15395563, 0.064f * f3, true);
                Paint.Align align5 = Paint.Align.CENTER;
                paintQ17.setTextAlign(align5);
                float f52 = f2 * 0.5f;
                canvas.drawText(str3.toUpperCase(Locale.US), f52, f3 - (0.52f * f51), paintQ17);
                canvas.drawRect(0.42f * f2, f3 - (0.4f * f51), 0.58f * f2, f3 - (0.36f * f51), z1.i(1, -1893084));
                Paint paintQ18 = q(-7829368, 0.044f * f3, false);
                paintQ18.setTextAlign(align5);
                canvas.drawText("24mm · f/1.8 · ISO100", f52, f3 - (f51 * 0.16f), paintQ18);
                break;
            default:
                j(canvas, 0.0f, 0.0f, f2, f3, 3);
                float f53 = f3 * 0.22f;
                float f54 = 0.88f * f2;
                float f55 = 0.08f * f3;
                RectF rectF2 = new RectF((f2 - f54) * 0.5f, (f3 - f53) - f55, (f2 + f54) * 0.5f, f3 - f55);
                float f56 = f53 * 0.5f;
                canvas.drawRoundRect(rectF2, f56, f56, z1.i(1, 2014582818));
                Paint paint5 = new Paint(1);
                paint5.setStyle(Paint.Style.STROKE);
                paint5.setStrokeWidth(1.5f);
                paint5.setColor(-1711276033);
                canvas.drawRoundRect(rectF2, f56, f56, paint5);
                float f57 = 0.45f * f53;
                canvas.drawText(str3, rectF2.left + f57, (0.02f * f53) + rectF2.centerY(), q(-1, f53 * 0.34f, true));
                canvas.drawText("SMOOTHCAM", rectF2.left + f57, (f53 * 0.28f) + rectF2.centerY(), q(i4 | (-16777216), f53 * 0.22f, true));
                break;
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0476  */
    /* JADX WARN: Code duplicated, block: B:105:0x04e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:110:0x0512  */
    /* JADX WARN: Code duplicated, block: B:111:0x0519  */
    /* JADX WARN: Code duplicated, block: B:115:0x0616  */
    /* JADX WARN: Code duplicated, block: B:117:0x0623  */
    /* JADX WARN: Code duplicated, block: B:120:0x0748  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x02f3 A[Catch: all -> 0x03aa, LOOP:0: B:67:0x02f0->B:69:0x02f3, LOOP_END, TryCatch #5 {all -> 0x03aa, blocks: (B:67:0x02f0, B:69:0x02f3, B:70:0x0346, B:55:0x01ca, B:57:0x022a, B:60:0x022f, B:62:0x0233, B:63:0x02bd), top: B:145:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:86:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:88:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0404  */
    /* JADX WARN: Code duplicated, block: B:94:0x041c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0420  */
    /* JADX WARN: Code duplicated, block: B:97:0x0447  */
    public static void i(Bitmap bitmap, vg1 vg1Var) {
        String str;
        RectF rectF;
        Canvas canvas;
        float f2;
        String str2;
        float f3;
        LiquidGlass$GlassMode liquidGlass$GlassMode;
        LiquidGlass$GlassMode liquidGlass$GlassMode2;
        float fMax;
        Paint paint;
        LiquidGlass$GlassMode liquidGlass$GlassMode3;
        LiquidGlass$GlassMode liquidGlass$GlassMode4;
        float f4;
        float f5;
        Paint paint2;
        String str3;
        float fMax2;
        float f6;
        float fMax3;
        Paint paintI;
        float f7;
        RectF rectF2;
        Paint paintI2;
        float f8;
        float fMax4;
        Bitmap bitmap2;
        Bitmap bitmap3;
        int i;
        int[] iArr;
        int i2;
        if (bitmap == null || vg1Var == null || vg1Var.a()) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < 200 || height < 200) {
            return;
        }
        Canvas canvas2 = new Canvas(bitmap);
        int i3 = vg1Var.j;
        String str4 = vg1Var.g;
        int i4 = vg1Var.m;
        if (i3 == 5) {
            float fMin = Math.min(width, height);
            float f9 = i4 / 100.0f;
            float fMax5 = Math.max(28.0f, fMin * 0.042f);
            float fMax6 = Math.max(28.0f, fMin * 0.04f);
            float fMax7 = Math.max(4.0f, fMin * 0.008f);
            Paint paintI3 = z1.i(1, -167772161);
            paintI3.setTypeface(ad0.m(700));
            paintI3.setTextSize(0.03f * fMin * f9);
            float f10 = fMax7 * 0.35f;
            paintI3.setShadowLayer(fMax7, 0.0f, f10, -1157627904);
            Paint paintI4 = z1.i(1, -520093697);
            paintI4.setTypeface(ad0.m(500));
            paintI4.setTextSize(fMin * 0.021f * f9);
            paintI4.setTextAlign(Paint.Align.RIGHT);
            paintI4.setShadowLayer(fMax7, 0.0f, f10, -1157627904);
            float f11 = height - fMax6;
            canvas2.drawText(str4, fMax5, f11, paintI3);
            canvas2.drawText(vg1Var.l, width - fMax5, f11, paintI4);
            return;
        }
        if (i3 == 6) {
            float fMin2 = Math.min(width, height);
            float f12 = i4 / 100.0f;
            float fMax8 = Math.max(30.0f, fMin2 * 0.042f);
            float fMax9 = Math.max(4.0f, fMin2 * 0.008f);
            float f13 = width * 0.5f;
            Paint paintI5 = z1.i(1, -150994945);
            paintI5.setTypeface(ad0.m(700));
            paintI5.setTextSize(0.031f * fMin2 * f12);
            Paint.Align align = Paint.Align.CENTER;
            paintI5.setTextAlign(align);
            float f14 = fMax9 * 0.35f;
            paintI5.setShadowLayer(fMax9, 0.0f, f14, -1157627904);
            Paint paintI6 = z1.i(1, -654311425);
            paintI6.setTypeface(ad0.m(500));
            paintI6.setTextSize(fMin2 * 0.02f * f12);
            paintI6.setTextAlign(align);
            paintI6.setShadowLayer(fMax9, 0.0f, f14, -1157627904);
            float f15 = height - fMax8;
            canvas2.drawText(str4, f13, f15 - (paintI6.getTextSize() * 1.45f), paintI5);
            canvas2.drawText(vg1Var.l, f13, f15, paintI6);
            return;
        }
        if (i3 == 7) {
            float fMin3 = Math.min(width, height);
            float f16 = i4 / 100.0f;
            float fMax10 = Math.max(32.0f, 0.048f * fMin3);
            float fMax11 = Math.max(32.0f, 0.046f * fMin3);
            float fMax12 = Math.max(5.0f, fMin3 * 0.01f);
            synchronized (wg1.class) {
                str = c.format(new Date());
            }
            String strL = l();
            String strO = o();
            Paint paintI7 = z1.i(1, -335544321);
            paintI7.setTypeface(ad0.m(500));
            float f17 = 0.024f * fMin3 * f16;
            paintI7.setTextSize(f17);
            float f18 = fMax12 * 0.35f;
            paintI7.setShadowLayer(fMax12, 0.0f, f18, -1157627904);
            Paint paintI8 = z1.i(1, -1);
            paintI8.setTypeface(ad0.m(700));
            paintI8.setTextSize(0.068f * fMin3 * f16);
            paintI8.setShadowLayer(fMax12, 0.0f, f18, -1157627904);
            Paint paintI9 = z1.i(1, -218103809);
            paintI9.setTypeface(ad0.m(600));
            paintI9.setTextSize(f17);
            paintI9.setShadowLayer(fMax12, 0.0f, f18, -1157627904);
            float f19 = height - fMax11;
            float textSize = f19 - (paintI7.getTextSize() * 1.65f);
            canvas2.drawText(vg1Var.p, fMax10, f19, paintI7);
            canvas2.drawText(str, fMax10, textSize, paintI8);
            float fMeasureText = paintI8.measureText(str) + fMax10;
            float f20 = 0.022f * fMin3 * f16;
            float f21 = fMeasureText + f20;
            Paint paintI10 = z1.i(1, -855638017);
            paintI10.setStrokeWidth(Math.max(2.0f, fMin3 * 0.003f * f16));
            paintI10.setShadowLayer(fMax12, 0.0f, f18, -2013265920);
            canvas2.drawLine(f21, textSize - (paintI8.getTextSize() * 0.76f), f21, (paintI8.getTextSize() * 0.04f) + textSize, paintI10);
            float f22 = f21 + f20;
            canvas2.drawText(strL, f22, textSize - (paintI8.getTextSize() * 0.42f), paintI9);
            canvas2.drawText(strO, f22, textSize - (paintI8.getTextSize() * 0.05f), paintI9);
            return;
        }
        if (i3 == 8) {
            e(canvas2, width, height, vg1Var, -13063694);
            return;
        }
        if (i3 == 15) {
            e(canvas2, width, height, vg1Var, -889539);
            return;
        }
        float fMin4 = Math.min(width, height);
        float f23 = width;
        float f24 = (vg1Var.n / 100.0f) * f23;
        float fMax13 = (i4 / 100.0f) * Math.max(68.0f, fMin4 * 0.084f);
        float f25 = (f23 - f24) * 0.5f;
        float fMax14 = (height - Math.max(26.0f, fMin4 * 0.032f)) - fMax13;
        RectF rectF3 = new RectF(f25, fMax14, f25 + f24, fMax14 + fMax13);
        float f26 = vg1Var.o / 100.0f;
        float f27 = fMax13 * 0.5f * f26;
        Path path = new Path();
        path.addRoundRect(rectF3, f27, f27, Path.Direction.CW);
        LiquidGlass$GlassMode liquidGlass$GlassMode5 = LiquidGlass$GlassMode.f;
        LiquidGlass$GlassMode liquidGlass$GlassMode6 = LiquidGlass$GlassMode.d;
        int i5 = vg1Var.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode7 = vg1Var.a;
        if (liquidGlass$GlassMode7 != liquidGlass$GlassMode5) {
            int i6 = liquidGlass$GlassMode7 == liquidGlass$GlassMode6 ? 640 : 280;
            float f28 = i6;
            f2 = f24;
            try {
                str2 = str4;
                try {
                    int iMax = Math.max(32, Math.round((rectF3.height() / Math.max(1.0f, rectF3.width())) * f28));
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i6, iMax, Bitmap.Config.ARGB_8888);
                    f3 = fMax13;
                    try {
                        f27 = f27;
                        try {
                            liquidGlass$GlassMode2 = liquidGlass$GlassMode5;
                            try {
                                path = path;
                                try {
                                    canvas2 = canvas2;
                                    try {
                                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, new Rect(Math.max(0, Math.round(rectF3.left)), Math.max(0, Math.round(rectF3.top)), Math.min(bitmap.getWidth(), Math.round(rectF3.right)), Math.min(bitmap.getHeight(), Math.round(rectF3.bottom))), new Rect(0, 0, i6, iMax), new Paint(2));
                                        int i7 = i6 * iMax;
                                        int[] iArr2 = new int[i7];
                                        bitmapCreateBitmap.getPixels(iArr2, 0, i6, 0, 0, i6, iMax);
                                        if (liquidGlass$GlassMode7 == LiquidGlass$GlassMode.e) {
                                            int iMax2 = Math.max(3, Math.round(((vg1Var.e / 100.0f) * 16.0f) + 3.0f));
                                            b(i6, iMax, iMax2, iArr2);
                                            b(i6, iMax, iMax2, iArr2);
                                        } else if (liquidGlass$GlassMode7 == liquidGlass$GlassMode6) {
                                            b(i6, iMax, 2, iArr2);
                                            float f29 = (vg1Var.c / 100.0f) * 2.0f;
                                            float f30 = (i5 / 100.0f) * 1.4f;
                                            if (f29 > 0.01f) {
                                                int[] iArr3 = new int[i7];
                                                float f31 = f28 * 0.5f;
                                                float f32 = iMax * 0.5f;
                                                float f33 = f26 * f32;
                                                i5 = i5;
                                                try {
                                                    float fMin5 = Math.min(f32 * 0.86f, 30.0f);
                                                    float fMin6 = 1.0f - (Math.min(1.4f, f29) * 0.04f);
                                                    float f34 = 10.5f * f29;
                                                    float f35 = f29 * 1.7f;
                                                    liquidGlass$GlassMode = liquidGlass$GlassMode6;
                                                    int i8 = 0;
                                                    while (i8 < iMax) {
                                                        liquidGlass$GlassMode7 = liquidGlass$GlassMode7;
                                                        float f36 = (i8 - f32) + 0.5f;
                                                        int i9 = 0;
                                                        while (i9 < i6) {
                                                            rectF3 = rectF3;
                                                            float f37 = (i9 - f31) + 0.5f;
                                                            Bitmap bitmap4 = bitmapCreateBitmap;
                                                            try {
                                                                int[] iArr4 = iArr3;
                                                                float fMax15 = Math.max(0.0f, Math.min(1.0f, 1.0f - (Math.max(0.0f, -s(f37, f36, f31, f32, f33)) / Math.max(1.0f, fMin5))));
                                                                int i10 = i9;
                                                                float f38 = fMin5;
                                                                float fC = z1.C(fMax15, 2.0f, 3.0f, fMax15 * fMax15);
                                                                int i11 = i8;
                                                                float fS = s(f37 + 1.0f, f36, f31, f32, f33) - s(f37 - 1.0f, f36, f31, f32, f33);
                                                                float f39 = f30;
                                                                float fS2 = s(f37, f36 + 1.0f, f31, f32, f33) - s(f37, f36 - 1.0f, f31, f32, f33);
                                                                float f40 = f33;
                                                                int i12 = iMax;
                                                                float fHypot = (float) Math.hypot(fS, fS2);
                                                                float f41 = fHypot > 1.0E-4f ? fS / fHypot : 0.0f;
                                                                float f42 = fHypot > 1.0E-4f ? fS2 / fHypot : 0.0f;
                                                                float f43 = fC * f34;
                                                                float f44 = ((f37 * fMin6) + f31) - (f41 * f43);
                                                                float f45 = ((f36 * fMin6) + f32) - (f43 * f42);
                                                                float f46 = fC * f35;
                                                                float f47 = f41 * f46;
                                                                float f48 = f42 * f46;
                                                                int iR = r(iArr2, i6, i12, f44 - f47, f45 - f48);
                                                                int iR2 = r(iArr2, i6, i12, f44, f45);
                                                                int iR3 = r(iArr2, i6, i12, f44 + f47, f45 + f48);
                                                                int[] iArr5 = iArr2;
                                                                float fPow = ((float) Math.pow(fMax15, 2.4d)) * f39;
                                                                iArr4[(i11 * i6) + i10] = (Math.min(255, ((iR >> 16) & 255) + Math.round(22.0f * fPow)) << 16) | (-16777216) | (Math.min(255, ((iR2 >> 8) & 255) + Math.round(34.0f * fPow)) << 8) | Math.min(255, (iR3 & 255) + Math.round(fPow * 52.0f));
                                                                i9 = i10 + 1;
                                                                iArr2 = iArr5;
                                                                f33 = f40;
                                                                iMax = i12;
                                                                f36 = f36;
                                                                iArr3 = iArr4;
                                                                fMin5 = f38;
                                                                i8 = i11;
                                                                f30 = f39;
                                                                rectF3 = rectF3;
                                                                bitmapCreateBitmap = bitmap4;
                                                            } catch (Throwable unused) {
                                                                bitmap2 = null;
                                                                if (bitmap2 != null) {
                                                                    canvas2.save();
                                                                    canvas = canvas2;
                                                                    canvas.clipPath(path);
                                                                    rectF = rectF3;
                                                                    canvas.drawBitmap(bitmap2, (Rect) null, rectF, new Paint(3));
                                                                    canvas.restore();
                                                                    bitmap2.recycle();
                                                                } else {
                                                                    canvas = canvas2;
                                                                    rectF = rectF3;
                                                                }
                                                                fMax = Math.max(0.0f, Math.min(1.0f, vg1Var.b / 100.0f));
                                                                paint = new Paint(1);
                                                                liquidGlass$GlassMode3 = liquidGlass$GlassMode2;
                                                                liquidGlass$GlassMode4 = liquidGlass$GlassMode7;
                                                                if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                                                    paint.setColor(Color.argb(z1.d(fMax, 55.0f, 180.0f), 18, 20, 26));
                                                                } else if (liquidGlass$GlassMode4 == liquidGlass$GlassMode) {
                                                                    int iD = z1.d(fMax, 148.0f, 14.0f);
                                                                    int iD2 = z1.d(fMax, 16.0f, (1.0f - fMax) * 255.0f * 0.65f);
                                                                    paint.setColor(Color.argb(iD, iD2, iD2, Math.min(255, 6 + iD2)));
                                                                } else {
                                                                    int iD3 = z1.d(fMax, 152.0f, 36.0f);
                                                                    int iD4 = z1.d(fMax, 16.0f, (1.0f - fMax) * 230.0f * 0.25f);
                                                                    paint.setColor(Color.argb(iD3, iD4, 2 + iD4, 6 + iD4));
                                                                }
                                                                f4 = f27;
                                                                canvas.drawRoundRect(rectF, f4, f4, paint);
                                                                f5 = (i5 / 100.0f) * 2.0f;
                                                                if (liquidGlass$GlassMode4 != liquidGlass$GlassMode3) {
                                                                    Paint paint3 = new Paint(1);
                                                                    int iArgb = Color.argb(Math.min(175, Math.round(62.0f * f5)), 255, 255, 255);
                                                                    int iArgb2 = Color.argb(Math.min(90, Math.round(14.0f * f5)), 255, 255, 255);
                                                                    int iArgb3 = Color.argb(Math.min(115, Math.round(26.0f * f5)), 215, 232, 255);
                                                                    float f49 = rectF.left;
                                                                    paint3.setShader(new LinearGradient(f49, rectF.top, f49, rectF.bottom, new int[]{iArgb, iArgb2, 16777215, iArgb3}, new float[]{0.0f, 0.36f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
                                                                    canvas.drawRoundRect(rectF, f4, f4, paint3);
                                                                }
                                                                if (f5 <= 0.01f) {
                                                                    paint2 = new Paint(1);
                                                                    paint2.setStyle(Paint.Style.STROKE);
                                                                    float fMax16 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                                                                    paint2.setStrokeWidth(fMax16);
                                                                    if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                                                        paint2.setColor(1090519039);
                                                                    } else {
                                                                        paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                                                                    }
                                                                    float f50 = fMax16 * 0.5f;
                                                                    float f51 = f4 - f50;
                                                                    canvas.drawRoundRect(new RectF(rectF.left + f50, rectF.top + f50, rectF.right - f50, rectF.bottom - f50), Math.max(1.0f, f51), Math.max(1.0f, f51), paint2);
                                                                } else {
                                                                    paint2 = new Paint(1);
                                                                    paint2.setStyle(Paint.Style.STROKE);
                                                                    float fMax17 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                                                                    paint2.setStrokeWidth(fMax17);
                                                                    if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                                                        paint2.setColor(1090519039);
                                                                    } else {
                                                                        paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                                                                    }
                                                                    float f52 = fMax17 * 0.5f;
                                                                    float f53 = f4 - f52;
                                                                    canvas.drawRoundRect(new RectF(rectF.left + f52, rectF.top + f52, rectF.right - f52, rectF.bottom - f52), Math.max(1.0f, f53), Math.max(1.0f, f53), paint2);
                                                                }
                                                                float f54 = f3 * 0.55f;
                                                                float f55 = 0.08f * f3;
                                                                Paint paint4 = new Paint(1);
                                                                paint4.setTypeface(ad0.m(700));
                                                                float f56 = 0.32f * f3;
                                                                paint4.setTextSize(f56);
                                                                str3 = str2;
                                                                float fMeasureText2 = paint4.measureText(str3);
                                                                paint4.setTypeface(ad0.m(600));
                                                                float f57 = 0.205f * f3;
                                                                paint4.setTextSize(f57);
                                                                paint4.setLetterSpacing(0.06f);
                                                                float fMeasureText3 = paint4.measureText("SMOOTHCAM");
                                                                paint4.setLetterSpacing(0.0f);
                                                                float f58 = 0.245f * f3;
                                                                paint4.setTextSize(f58);
                                                                String str5 = vg1Var.h;
                                                                float fMeasureText4 = paint4.measureText(str5);
                                                                paint4.setTypeface(ad0.m(500));
                                                                float f59 = 0.21f * f3;
                                                                paint4.setTextSize(f59);
                                                                String str6 = vg1Var.i;
                                                                fMax2 = (0.6f * f3) + Math.max(fMeasureText4, paint4.measureText(str6)) + Math.max(fMeasureText2, fMeasureText3);
                                                                f6 = f2 - (2.0f * f54);
                                                                if (fMax2 > f6) {
                                                                    fMax3 = Math.max(0.55f, f6 / fMax2);
                                                                } else {
                                                                    fMax3 = 1.0f;
                                                                }
                                                                paintI = z1.i(1, -150994945);
                                                                paintI.setTypeface(ad0.m(700));
                                                                paintI.setTextSize(f56 * fMax3);
                                                                float f60 = f55 * 0.35f;
                                                                paintI.setShadowLayer(f55, 0.0f, f60, -1728053248);
                                                                Paint paint5 = new Paint(1);
                                                                paint5.setColor(vg1Var.f);
                                                                paint5.setTypeface(ad0.m(600));
                                                                paint5.setTextSize(f57 * fMax3);
                                                                paint5.setLetterSpacing(0.06f);
                                                                paint5.setShadowLayer(f55, 0.0f, f60, -2013265920);
                                                                f7 = rectF.left + f54;
                                                                float fCenterY = rectF.centerY();
                                                                Paint.FontMetrics fontMetrics = paintI.getFontMetrics();
                                                                Paint.FontMetrics fontMetrics2 = paint5.getFontMetrics();
                                                                float f61 = 0.06f * f3;
                                                                float f62 = fontMetrics.descent;
                                                                rectF2 = rectF;
                                                                float f63 = fontMetrics.ascent;
                                                                float f64 = fCenterY - (((fontMetrics2.descent - fontMetrics2.ascent) + ((f62 - f63) + f61)) * 0.5f);
                                                                canvas.drawText(str3, f7, f64 - f63, paintI);
                                                                canvas.drawText("SMOOTHCAM", f7, (((fontMetrics.descent - fontMetrics.ascent) + f64) + f61) - fontMetrics2.ascent, paint5);
                                                                paintI2 = z1.i(1, 1124073471);
                                                                paintI2.setStrokeWidth(Math.max(1.2f, f3 * 0.015f));
                                                                Paint paint6 = new Paint(1);
                                                                paint6.setColor(-218103809);
                                                                paint6.setTypeface(ad0.m(600));
                                                                paint6.setTextSize(f58 * fMax3);
                                                                Paint.Align align2 = Paint.Align.RIGHT;
                                                                paint6.setTextAlign(align2);
                                                                paint6.setShadowLayer(f55, 0.0f, f60, -1728053248);
                                                                Paint paintI11 = z1.i(1, -922746881);
                                                                paintI11.setTypeface(ad0.m(500));
                                                                paintI11.setTextSize(fMax3 * f59);
                                                                paintI11.setTextAlign(align2);
                                                                paintI11.setShadowLayer(f55, 0.0f, f60, -2013265920);
                                                                float f65 = rectF2.right - f54;
                                                                Paint.FontMetrics fontMetrics3 = paint6.getFontMetrics();
                                                                Paint.FontMetrics fontMetrics4 = paintI11.getFontMetrics();
                                                                float f66 = fontMetrics3.descent;
                                                                float f67 = fontMetrics3.ascent;
                                                                float f68 = fCenterY - (((fontMetrics4.descent - fontMetrics4.ascent) + ((f66 - f67) + f61)) * 0.5f);
                                                                canvas.drawText(str5, f65, f68 - f67, paint6);
                                                                canvas.drawText(str6, f65, (((fontMetrics3.descent - fontMetrics3.ascent) + f68) + f61) - fontMetrics4.ascent, paintI11);
                                                                f8 = f3 * 0.28f;
                                                                fMax4 = (f65 - Math.max(paint6.measureText(str5), paintI11.measureText(str6))) - f8;
                                                                if (fMax4 > paintI.measureText(str3) + f7 + f8) {
                                                                    float f69 = f3 * 0.24f;
                                                                    canvas.drawLine(fMax4, rectF2.top + f69, fMax4, rectF2.bottom - f69, paintI2);
                                                                }
                                                            }
                                                        }
                                                        i8++;
                                                        iArr3 = iArr3;
                                                        fMin5 = fMin5;
                                                        liquidGlass$GlassMode7 = liquidGlass$GlassMode7;
                                                        rectF3 = rectF3;
                                                        bitmapCreateBitmap = bitmapCreateBitmap;
                                                    }
                                                    liquidGlass$GlassMode7 = liquidGlass$GlassMode7;
                                                    rectF3 = rectF3;
                                                    bitmap3 = bitmapCreateBitmap;
                                                    i = iMax;
                                                    iArr = iArr3;
                                                } catch (Throwable unused2) {
                                                    liquidGlass$GlassMode7 = liquidGlass$GlassMode7;
                                                    rectF3 = rectF3;
                                                    liquidGlass$GlassMode = liquidGlass$GlassMode6;
                                                    bitmap2 = null;
                                                }
                                            }
                                            for (i2 = 0; i2 < iArr.length; i2++) {
                                                int i13 = iArr[i2];
                                                int i14 = (i13 >> 16) & 255;
                                                int i15 = (i13 >> 8) & 255;
                                                int i16 = i13 & 255;
                                                int i17 = ((i16 * 29) + ((i15 * 150) + (i14 * 77))) >> 8;
                                                iArr[i2] = Math.max(0, Math.min(255, i17 + (((i16 - i17) * 124) / 100) + 8)) | (Math.max(0, Math.min(255, ((((i14 - i17) * 124) / 100) + i17) + 8)) << 16) | (-16777216) | (Math.max(0, Math.min(255, ((((i15 - i17) * 124) / 100) + i17) + 8)) << 8);
                                            }
                                            bitmap3.setPixels(iArr, 0, i6, 0, 0, i6, i);
                                            bitmap2 = bitmap3;
                                            if (bitmap2 != null) {
                                                canvas2.save();
                                                canvas = canvas2;
                                                canvas.clipPath(path);
                                                rectF = rectF3;
                                                canvas.drawBitmap(bitmap2, (Rect) null, rectF, new Paint(3));
                                                canvas.restore();
                                                bitmap2.recycle();
                                            } else {
                                                canvas = canvas2;
                                                rectF = rectF3;
                                            }
                                        }
                                        liquidGlass$GlassMode7 = liquidGlass$GlassMode7;
                                        rectF3 = rectF3;
                                        i5 = i5;
                                        bitmap3 = bitmapCreateBitmap;
                                        liquidGlass$GlassMode = liquidGlass$GlassMode6;
                                        iArr = iArr2;
                                        i = iMax;
                                        while (i2 < iArr.length) {
                                            int i18 = iArr[i2];
                                            int i19 = (i18 >> 16) & 255;
                                            int i110 = (i18 >> 8) & 255;
                                            int i111 = i18 & 255;
                                            int i112 = ((i111 * 29) + ((i110 * 150) + (i19 * 77))) >> 8;
                                            iArr[i2] = Math.max(0, Math.min(255, i112 + (((i111 - i112) * 124) / 100) + 8)) | (Math.max(0, Math.min(255, ((((i19 - i112) * 124) / 100) + i112) + 8)) << 16) | (-16777216) | (Math.max(0, Math.min(255, ((((i110 - i112) * 124) / 100) + i112) + 8)) << 8);
                                        }
                                        bitmap3.setPixels(iArr, 0, i6, 0, 0, i6, i);
                                        bitmap2 = bitmap3;
                                    } catch (Throwable unused3) {
                                        liquidGlass$GlassMode7 = liquidGlass$GlassMode7;
                                        rectF3 = rectF3;
                                        i5 = i5;
                                    }
                                } catch (Throwable unused4) {
                                    canvas2 = canvas2;
                                    liquidGlass$GlassMode = liquidGlass$GlassMode6;
                                    bitmap2 = null;
                                    if (bitmap2 != null) {
                                        canvas2.save();
                                        canvas = canvas2;
                                        canvas.clipPath(path);
                                        rectF = rectF3;
                                        canvas.drawBitmap(bitmap2, (Rect) null, rectF, new Paint(3));
                                        canvas.restore();
                                        bitmap2.recycle();
                                    } else {
                                        canvas = canvas2;
                                        rectF = rectF3;
                                    }
                                    fMax = Math.max(0.0f, Math.min(1.0f, vg1Var.b / 100.0f));
                                    paint = new Paint(1);
                                    liquidGlass$GlassMode3 = liquidGlass$GlassMode2;
                                    liquidGlass$GlassMode4 = liquidGlass$GlassMode7;
                                    if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                        paint.setColor(Color.argb(z1.d(fMax, 55.0f, 180.0f), 18, 20, 26));
                                    } else if (liquidGlass$GlassMode4 == liquidGlass$GlassMode) {
                                        int iD5 = z1.d(fMax, 148.0f, 14.0f);
                                        int iD6 = z1.d(fMax, 16.0f, (1.0f - fMax) * 255.0f * 0.65f);
                                        paint.setColor(Color.argb(iD5, iD6, iD6, Math.min(255, 6 + iD6)));
                                    } else {
                                        int iD7 = z1.d(fMax, 152.0f, 36.0f);
                                        int iD8 = z1.d(fMax, 16.0f, (1.0f - fMax) * 230.0f * 0.25f);
                                        paint.setColor(Color.argb(iD7, iD8, 2 + iD8, 6 + iD8));
                                    }
                                    f4 = f27;
                                    canvas.drawRoundRect(rectF, f4, f4, paint);
                                    f5 = (i5 / 100.0f) * 2.0f;
                                    if (liquidGlass$GlassMode4 != liquidGlass$GlassMode3) {
                                        Paint paint7 = new Paint(1);
                                        int iArgb4 = Color.argb(Math.min(175, Math.round(62.0f * f5)), 255, 255, 255);
                                        int iArgb5 = Color.argb(Math.min(90, Math.round(14.0f * f5)), 255, 255, 255);
                                        int iArgb6 = Color.argb(Math.min(115, Math.round(26.0f * f5)), 215, 232, 255);
                                        float f410 = rectF.left;
                                        paint7.setShader(new LinearGradient(f410, rectF.top, f410, rectF.bottom, new int[]{iArgb4, iArgb5, 16777215, iArgb6}, new float[]{0.0f, 0.36f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
                                        canvas.drawRoundRect(rectF, f4, f4, paint7);
                                    }
                                    if (f5 <= 0.01f) {
                                        paint2 = new Paint(1);
                                        paint2.setStyle(Paint.Style.STROKE);
                                        float fMax18 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                                        paint2.setStrokeWidth(fMax18);
                                        if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                            paint2.setColor(1090519039);
                                        } else {
                                            paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                                        }
                                        float f510 = fMax18 * 0.5f;
                                        float f511 = f4 - f510;
                                        canvas.drawRoundRect(new RectF(rectF.left + f510, rectF.top + f510, rectF.right - f510, rectF.bottom - f510), Math.max(1.0f, f511), Math.max(1.0f, f511), paint2);
                                    } else {
                                        paint2 = new Paint(1);
                                        paint2.setStyle(Paint.Style.STROKE);
                                        float fMax19 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                                        paint2.setStrokeWidth(fMax19);
                                        if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                            paint2.setColor(1090519039);
                                        } else {
                                            paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                                        }
                                        float f512 = fMax19 * 0.5f;
                                        float f513 = f4 - f512;
                                        canvas.drawRoundRect(new RectF(rectF.left + f512, rectF.top + f512, rectF.right - f512, rectF.bottom - f512), Math.max(1.0f, f513), Math.max(1.0f, f513), paint2);
                                    }
                                    float f514 = f3 * 0.55f;
                                    float f515 = 0.08f * f3;
                                    Paint paint8 = new Paint(1);
                                    paint8.setTypeface(ad0.m(700));
                                    float f516 = 0.32f * f3;
                                    paint8.setTextSize(f516);
                                    str3 = str2;
                                    float fMeasureText5 = paint8.measureText(str3);
                                    paint8.setTypeface(ad0.m(600));
                                    float f517 = 0.205f * f3;
                                    paint8.setTextSize(f517);
                                    paint8.setLetterSpacing(0.06f);
                                    float fMeasureText6 = paint8.measureText("SMOOTHCAM");
                                    paint8.setLetterSpacing(0.0f);
                                    float f518 = 0.245f * f3;
                                    paint8.setTextSize(f518);
                                    String str7 = vg1Var.h;
                                    float fMeasureText7 = paint8.measureText(str7);
                                    paint8.setTypeface(ad0.m(500));
                                    float f519 = 0.21f * f3;
                                    paint8.setTextSize(f519);
                                    String str8 = vg1Var.i;
                                    fMax2 = (0.6f * f3) + Math.max(fMeasureText7, paint8.measureText(str8)) + Math.max(fMeasureText5, fMeasureText6);
                                    f6 = f2 - (2.0f * f514);
                                    if (fMax2 > f6) {
                                        fMax3 = Math.max(0.55f, f6 / fMax2);
                                    } else {
                                        fMax3 = 1.0f;
                                    }
                                    paintI = z1.i(1, -150994945);
                                    paintI.setTypeface(ad0.m(700));
                                    paintI.setTextSize(f516 * fMax3);
                                    float f610 = f515 * 0.35f;
                                    paintI.setShadowLayer(f515, 0.0f, f610, -1728053248);
                                    Paint paint9 = new Paint(1);
                                    paint9.setColor(vg1Var.f);
                                    paint9.setTypeface(ad0.m(600));
                                    paint9.setTextSize(f517 * fMax3);
                                    paint9.setLetterSpacing(0.06f);
                                    paint9.setShadowLayer(f515, 0.0f, f610, -2013265920);
                                    f7 = rectF.left + f514;
                                    float fCenterY2 = rectF.centerY();
                                    Paint.FontMetrics fontMetrics5 = paintI.getFontMetrics();
                                    Paint.FontMetrics fontMetrics6 = paint9.getFontMetrics();
                                    float f611 = 0.06f * f3;
                                    float f612 = fontMetrics5.descent;
                                    rectF2 = rectF;
                                    float f613 = fontMetrics5.ascent;
                                    float f614 = fCenterY2 - (((fontMetrics6.descent - fontMetrics6.ascent) + ((f612 - f613) + f611)) * 0.5f);
                                    canvas.drawText(str3, f7, f614 - f613, paintI);
                                    canvas.drawText("SMOOTHCAM", f7, (((fontMetrics5.descent - fontMetrics5.ascent) + f614) + f611) - fontMetrics6.ascent, paint9);
                                    paintI2 = z1.i(1, 1124073471);
                                    paintI2.setStrokeWidth(Math.max(1.2f, f3 * 0.015f));
                                    Paint paint10 = new Paint(1);
                                    paint10.setColor(-218103809);
                                    paint10.setTypeface(ad0.m(600));
                                    paint10.setTextSize(f518 * fMax3);
                                    Paint.Align align3 = Paint.Align.RIGHT;
                                    paint10.setTextAlign(align3);
                                    paint10.setShadowLayer(f515, 0.0f, f610, -1728053248);
                                    Paint paintI12 = z1.i(1, -922746881);
                                    paintI12.setTypeface(ad0.m(500));
                                    paintI12.setTextSize(fMax3 * f519);
                                    paintI12.setTextAlign(align3);
                                    paintI12.setShadowLayer(f515, 0.0f, f610, -2013265920);
                                    float f615 = rectF2.right - f514;
                                    Paint.FontMetrics fontMetrics7 = paint10.getFontMetrics();
                                    Paint.FontMetrics fontMetrics8 = paintI12.getFontMetrics();
                                    float f616 = fontMetrics7.descent;
                                    float f617 = fontMetrics7.ascent;
                                    float f618 = fCenterY2 - (((fontMetrics8.descent - fontMetrics8.ascent) + ((f616 - f617) + f611)) * 0.5f);
                                    canvas.drawText(str7, f615, f618 - f617, paint10);
                                    canvas.drawText(str8, f615, (((fontMetrics7.descent - fontMetrics7.ascent) + f618) + f611) - fontMetrics8.ascent, paintI12);
                                    f8 = f3 * 0.28f;
                                    fMax4 = (f615 - Math.max(paint10.measureText(str7), paintI12.measureText(str8))) - f8;
                                    if (fMax4 > paintI.measureText(str3) + f7 + f8) {
                                        float f619 = f3 * 0.24f;
                                        canvas.drawLine(fMax4, rectF2.top + f619, fMax4, rectF2.bottom - f619, paintI2);
                                    }
                                }
                            } catch (Throwable unused5) {
                                path = path;
                            }
                        } catch (Throwable unused6) {
                            rectF3 = rectF3;
                            i5 = i5;
                            path = path;
                            canvas2 = canvas2;
                            liquidGlass$GlassMode = liquidGlass$GlassMode6;
                            liquidGlass$GlassMode2 = liquidGlass$GlassMode5;
                            bitmap2 = null;
                            if (bitmap2 != null) {
                                canvas2.save();
                                canvas = canvas2;
                                canvas.clipPath(path);
                                rectF = rectF3;
                                canvas.drawBitmap(bitmap2, (Rect) null, rectF, new Paint(3));
                                canvas.restore();
                                bitmap2.recycle();
                            } else {
                                canvas = canvas2;
                                rectF = rectF3;
                            }
                            fMax = Math.max(0.0f, Math.min(1.0f, vg1Var.b / 100.0f));
                            paint = new Paint(1);
                            liquidGlass$GlassMode3 = liquidGlass$GlassMode2;
                            liquidGlass$GlassMode4 = liquidGlass$GlassMode7;
                            if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                paint.setColor(Color.argb(z1.d(fMax, 55.0f, 180.0f), 18, 20, 26));
                            } else if (liquidGlass$GlassMode4 == liquidGlass$GlassMode) {
                                int iD9 = z1.d(fMax, 148.0f, 14.0f);
                                int iD10 = z1.d(fMax, 16.0f, (1.0f - fMax) * 255.0f * 0.65f);
                                paint.setColor(Color.argb(iD9, iD10, iD10, Math.min(255, 6 + iD10)));
                            } else {
                                int iD11 = z1.d(fMax, 152.0f, 36.0f);
                                int iD12 = z1.d(fMax, 16.0f, (1.0f - fMax) * 230.0f * 0.25f);
                                paint.setColor(Color.argb(iD11, iD12, 2 + iD12, 6 + iD12));
                            }
                            f4 = f27;
                            canvas.drawRoundRect(rectF, f4, f4, paint);
                            f5 = (i5 / 100.0f) * 2.0f;
                            if (liquidGlass$GlassMode4 != liquidGlass$GlassMode3) {
                                Paint paint11 = new Paint(1);
                                int iArgb7 = Color.argb(Math.min(175, Math.round(62.0f * f5)), 255, 255, 255);
                                int iArgb8 = Color.argb(Math.min(90, Math.round(14.0f * f5)), 255, 255, 255);
                                int iArgb9 = Color.argb(Math.min(115, Math.round(26.0f * f5)), 215, 232, 255);
                                float f411 = rectF.left;
                                paint11.setShader(new LinearGradient(f411, rectF.top, f411, rectF.bottom, new int[]{iArgb7, iArgb8, 16777215, iArgb9}, new float[]{0.0f, 0.36f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
                                canvas.drawRoundRect(rectF, f4, f4, paint11);
                            }
                            if (f5 <= 0.01f) {
                                paint2 = new Paint(1);
                                paint2.setStyle(Paint.Style.STROKE);
                                float fMax110 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                                paint2.setStrokeWidth(fMax110);
                                if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                    paint2.setColor(1090519039);
                                } else {
                                    paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                                }
                                float f5110 = fMax110 * 0.5f;
                                float f5111 = f4 - f5110;
                                canvas.drawRoundRect(new RectF(rectF.left + f5110, rectF.top + f5110, rectF.right - f5110, rectF.bottom - f5110), Math.max(1.0f, f5111), Math.max(1.0f, f5111), paint2);
                            } else {
                                paint2 = new Paint(1);
                                paint2.setStyle(Paint.Style.STROKE);
                                float fMax111 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                                paint2.setStrokeWidth(fMax111);
                                if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                                    paint2.setColor(1090519039);
                                } else {
                                    paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                                }
                                float f5112 = fMax111 * 0.5f;
                                float f5113 = f4 - f5112;
                                canvas.drawRoundRect(new RectF(rectF.left + f5112, rectF.top + f5112, rectF.right - f5112, rectF.bottom - f5112), Math.max(1.0f, f5113), Math.max(1.0f, f5113), paint2);
                            }
                            float f5114 = f3 * 0.55f;
                            float f5115 = 0.08f * f3;
                            Paint paint12 = new Paint(1);
                            paint12.setTypeface(ad0.m(700));
                            float f5116 = 0.32f * f3;
                            paint12.setTextSize(f5116);
                            str3 = str2;
                            float fMeasureText8 = paint12.measureText(str3);
                            paint12.setTypeface(ad0.m(600));
                            float f5117 = 0.205f * f3;
                            paint12.setTextSize(f5117);
                            paint12.setLetterSpacing(0.06f);
                            float fMeasureText9 = paint12.measureText("SMOOTHCAM");
                            paint12.setLetterSpacing(0.0f);
                            float f5118 = 0.245f * f3;
                            paint12.setTextSize(f5118);
                            String str9 = vg1Var.h;
                            float fMeasureText10 = paint12.measureText(str9);
                            paint12.setTypeface(ad0.m(500));
                            float f5119 = 0.21f * f3;
                            paint12.setTextSize(f5119);
                            String str10 = vg1Var.i;
                            fMax2 = (0.6f * f3) + Math.max(fMeasureText10, paint12.measureText(str10)) + Math.max(fMeasureText8, fMeasureText9);
                            f6 = f2 - (2.0f * f5114);
                            if (fMax2 > f6) {
                                fMax3 = Math.max(0.55f, f6 / fMax2);
                            } else {
                                fMax3 = 1.0f;
                            }
                            paintI = z1.i(1, -150994945);
                            paintI.setTypeface(ad0.m(700));
                            paintI.setTextSize(f5116 * fMax3);
                            float f6110 = f5115 * 0.35f;
                            paintI.setShadowLayer(f5115, 0.0f, f6110, -1728053248);
                            Paint paint13 = new Paint(1);
                            paint13.setColor(vg1Var.f);
                            paint13.setTypeface(ad0.m(600));
                            paint13.setTextSize(f5117 * fMax3);
                            paint13.setLetterSpacing(0.06f);
                            paint13.setShadowLayer(f5115, 0.0f, f6110, -2013265920);
                            f7 = rectF.left + f5114;
                            float fCenterY3 = rectF.centerY();
                            Paint.FontMetrics fontMetrics9 = paintI.getFontMetrics();
                            Paint.FontMetrics fontMetrics10 = paint13.getFontMetrics();
                            float f6111 = 0.06f * f3;
                            float f6112 = fontMetrics9.descent;
                            rectF2 = rectF;
                            float f6113 = fontMetrics9.ascent;
                            float f6114 = fCenterY3 - (((fontMetrics10.descent - fontMetrics10.ascent) + ((f6112 - f6113) + f6111)) * 0.5f);
                            canvas.drawText(str3, f7, f6114 - f6113, paintI);
                            canvas.drawText("SMOOTHCAM", f7, (((fontMetrics9.descent - fontMetrics9.ascent) + f6114) + f6111) - fontMetrics10.ascent, paint13);
                            paintI2 = z1.i(1, 1124073471);
                            paintI2.setStrokeWidth(Math.max(1.2f, f3 * 0.015f));
                            Paint paint14 = new Paint(1);
                            paint14.setColor(-218103809);
                            paint14.setTypeface(ad0.m(600));
                            paint14.setTextSize(f5118 * fMax3);
                            Paint.Align align4 = Paint.Align.RIGHT;
                            paint14.setTextAlign(align4);
                            paint14.setShadowLayer(f5115, 0.0f, f6110, -1728053248);
                            Paint paintI13 = z1.i(1, -922746881);
                            paintI13.setTypeface(ad0.m(500));
                            paintI13.setTextSize(fMax3 * f5119);
                            paintI13.setTextAlign(align4);
                            paintI13.setShadowLayer(f5115, 0.0f, f6110, -2013265920);
                            float f6115 = rectF2.right - f5114;
                            Paint.FontMetrics fontMetrics11 = paint14.getFontMetrics();
                            Paint.FontMetrics fontMetrics12 = paintI13.getFontMetrics();
                            float f6116 = fontMetrics11.descent;
                            float f6117 = fontMetrics11.ascent;
                            float f6118 = fCenterY3 - (((fontMetrics12.descent - fontMetrics12.ascent) + ((f6116 - f6117) + f6111)) * 0.5f);
                            canvas.drawText(str9, f6115, f6118 - f6117, paint14);
                            canvas.drawText(str10, f6115, (((fontMetrics11.descent - fontMetrics11.ascent) + f6118) + f6111) - fontMetrics12.ascent, paintI13);
                            f8 = f3 * 0.28f;
                            fMax4 = (f6115 - Math.max(paint14.measureText(str9), paintI13.measureText(str10))) - f8;
                            if (fMax4 > paintI.measureText(str3) + f7 + f8) {
                                float f6119 = f3 * 0.24f;
                                canvas.drawLine(fMax4, rectF2.top + f6119, fMax4, rectF2.bottom - f6119, paintI2);
                            }
                        }
                    } catch (Throwable unused7) {
                        f27 = f27;
                    }
                } catch (Throwable unused8) {
                    f3 = fMax13;
                    liquidGlass$GlassMode = liquidGlass$GlassMode6;
                    liquidGlass$GlassMode2 = liquidGlass$GlassMode5;
                    bitmap2 = null;
                    if (bitmap2 != null) {
                        canvas2.save();
                        canvas = canvas2;
                        canvas.clipPath(path);
                        rectF = rectF3;
                        canvas.drawBitmap(bitmap2, (Rect) null, rectF, new Paint(3));
                        canvas.restore();
                        bitmap2.recycle();
                    } else {
                        canvas = canvas2;
                        rectF = rectF3;
                    }
                    fMax = Math.max(0.0f, Math.min(1.0f, vg1Var.b / 100.0f));
                    paint = new Paint(1);
                    liquidGlass$GlassMode3 = liquidGlass$GlassMode2;
                    liquidGlass$GlassMode4 = liquidGlass$GlassMode7;
                    if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                        paint.setColor(Color.argb(z1.d(fMax, 55.0f, 180.0f), 18, 20, 26));
                    } else if (liquidGlass$GlassMode4 == liquidGlass$GlassMode) {
                        int iD13 = z1.d(fMax, 148.0f, 14.0f);
                        int iD14 = z1.d(fMax, 16.0f, (1.0f - fMax) * 255.0f * 0.65f);
                        paint.setColor(Color.argb(iD13, iD14, iD14, Math.min(255, 6 + iD14)));
                    } else {
                        int iD15 = z1.d(fMax, 152.0f, 36.0f);
                        int iD16 = z1.d(fMax, 16.0f, (1.0f - fMax) * 230.0f * 0.25f);
                        paint.setColor(Color.argb(iD15, iD16, 2 + iD16, 6 + iD16));
                    }
                    f4 = f27;
                    canvas.drawRoundRect(rectF, f4, f4, paint);
                    f5 = (i5 / 100.0f) * 2.0f;
                    if (liquidGlass$GlassMode4 != liquidGlass$GlassMode3) {
                        Paint paint15 = new Paint(1);
                        int iArgb10 = Color.argb(Math.min(175, Math.round(62.0f * f5)), 255, 255, 255);
                        int iArgb11 = Color.argb(Math.min(90, Math.round(14.0f * f5)), 255, 255, 255);
                        int iArgb12 = Color.argb(Math.min(115, Math.round(26.0f * f5)), 215, 232, 255);
                        float f412 = rectF.left;
                        paint15.setShader(new LinearGradient(f412, rectF.top, f412, rectF.bottom, new int[]{iArgb10, iArgb11, 16777215, iArgb12}, new float[]{0.0f, 0.36f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
                        canvas.drawRoundRect(rectF, f4, f4, paint15);
                    }
                    if (f5 <= 0.01f) {
                        paint2 = new Paint(1);
                        paint2.setStyle(Paint.Style.STROKE);
                        float fMax112 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                        paint2.setStrokeWidth(fMax112);
                        if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                            paint2.setColor(1090519039);
                        } else {
                            paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                        }
                        float f51110 = fMax112 * 0.5f;
                        float f51111 = f4 - f51110;
                        canvas.drawRoundRect(new RectF(rectF.left + f51110, rectF.top + f51110, rectF.right - f51110, rectF.bottom - f51110), Math.max(1.0f, f51111), Math.max(1.0f, f51111), paint2);
                    } else {
                        paint2 = new Paint(1);
                        paint2.setStyle(Paint.Style.STROKE);
                        float fMax113 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
                        paint2.setStrokeWidth(fMax113);
                        if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                            paint2.setColor(1090519039);
                        } else {
                            paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                        }
                        float f51112 = fMax113 * 0.5f;
                        float f51113 = f4 - f51112;
                        canvas.drawRoundRect(new RectF(rectF.left + f51112, rectF.top + f51112, rectF.right - f51112, rectF.bottom - f51112), Math.max(1.0f, f51113), Math.max(1.0f, f51113), paint2);
                    }
                    float f51114 = f3 * 0.55f;
                    float f51115 = 0.08f * f3;
                    Paint paint16 = new Paint(1);
                    paint16.setTypeface(ad0.m(700));
                    float f51116 = 0.32f * f3;
                    paint16.setTextSize(f51116);
                    str3 = str2;
                    float fMeasureText11 = paint16.measureText(str3);
                    paint16.setTypeface(ad0.m(600));
                    float f51117 = 0.205f * f3;
                    paint16.setTextSize(f51117);
                    paint16.setLetterSpacing(0.06f);
                    float fMeasureText12 = paint16.measureText("SMOOTHCAM");
                    paint16.setLetterSpacing(0.0f);
                    float f51118 = 0.245f * f3;
                    paint16.setTextSize(f51118);
                    String str11 = vg1Var.h;
                    float fMeasureText13 = paint16.measureText(str11);
                    paint16.setTypeface(ad0.m(500));
                    float f51119 = 0.21f * f3;
                    paint16.setTextSize(f51119);
                    String str12 = vg1Var.i;
                    fMax2 = (0.6f * f3) + Math.max(fMeasureText13, paint16.measureText(str12)) + Math.max(fMeasureText11, fMeasureText12);
                    f6 = f2 - (2.0f * f51114);
                    if (fMax2 > f6) {
                        fMax3 = Math.max(0.55f, f6 / fMax2);
                    } else {
                        fMax3 = 1.0f;
                    }
                    paintI = z1.i(1, -150994945);
                    paintI.setTypeface(ad0.m(700));
                    paintI.setTextSize(f51116 * fMax3);
                    float f61110 = f51115 * 0.35f;
                    paintI.setShadowLayer(f51115, 0.0f, f61110, -1728053248);
                    Paint paint17 = new Paint(1);
                    paint17.setColor(vg1Var.f);
                    paint17.setTypeface(ad0.m(600));
                    paint17.setTextSize(f51117 * fMax3);
                    paint17.setLetterSpacing(0.06f);
                    paint17.setShadowLayer(f51115, 0.0f, f61110, -2013265920);
                    f7 = rectF.left + f51114;
                    float fCenterY4 = rectF.centerY();
                    Paint.FontMetrics fontMetrics13 = paintI.getFontMetrics();
                    Paint.FontMetrics fontMetrics14 = paint17.getFontMetrics();
                    float f61111 = 0.06f * f3;
                    float f61112 = fontMetrics13.descent;
                    rectF2 = rectF;
                    float f61113 = fontMetrics13.ascent;
                    float f61114 = fCenterY4 - (((fontMetrics14.descent - fontMetrics14.ascent) + ((f61112 - f61113) + f61111)) * 0.5f);
                    canvas.drawText(str3, f7, f61114 - f61113, paintI);
                    canvas.drawText("SMOOTHCAM", f7, (((fontMetrics13.descent - fontMetrics13.ascent) + f61114) + f61111) - fontMetrics14.ascent, paint17);
                    paintI2 = z1.i(1, 1124073471);
                    paintI2.setStrokeWidth(Math.max(1.2f, f3 * 0.015f));
                    Paint paint18 = new Paint(1);
                    paint18.setColor(-218103809);
                    paint18.setTypeface(ad0.m(600));
                    paint18.setTextSize(f51118 * fMax3);
                    Paint.Align align5 = Paint.Align.RIGHT;
                    paint18.setTextAlign(align5);
                    paint18.setShadowLayer(f51115, 0.0f, f61110, -1728053248);
                    Paint paintI14 = z1.i(1, -922746881);
                    paintI14.setTypeface(ad0.m(500));
                    paintI14.setTextSize(fMax3 * f51119);
                    paintI14.setTextAlign(align5);
                    paintI14.setShadowLayer(f51115, 0.0f, f61110, -2013265920);
                    float f61115 = rectF2.right - f51114;
                    Paint.FontMetrics fontMetrics15 = paint18.getFontMetrics();
                    Paint.FontMetrics fontMetrics16 = paintI14.getFontMetrics();
                    float f61116 = fontMetrics15.descent;
                    float f61117 = fontMetrics15.ascent;
                    float f61118 = fCenterY4 - (((fontMetrics16.descent - fontMetrics16.ascent) + ((f61116 - f61117) + f61111)) * 0.5f);
                    canvas.drawText(str11, f61115, f61118 - f61117, paint18);
                    canvas.drawText(str12, f61115, (((fontMetrics15.descent - fontMetrics15.ascent) + f61118) + f61111) - fontMetrics16.ascent, paintI14);
                    f8 = f3 * 0.28f;
                    fMax4 = (f61115 - Math.max(paint18.measureText(str11), paintI14.measureText(str12))) - f8;
                    if (fMax4 > paintI.measureText(str3) + f7 + f8) {
                        float f61119 = f3 * 0.24f;
                        canvas.drawLine(fMax4, rectF2.top + f61119, fMax4, rectF2.bottom - f61119, paintI2);
                    }
                }
            } catch (Throwable unused9) {
                str2 = str4;
            }
            if (bitmap2 != null) {
                canvas2.save();
                canvas = canvas2;
                canvas.clipPath(path);
                rectF = rectF3;
                canvas.drawBitmap(bitmap2, (Rect) null, rectF, new Paint(3));
                canvas.restore();
                bitmap2.recycle();
            } else {
                canvas = canvas2;
                rectF = rectF3;
            }
        } else {
            liquidGlass$GlassMode7 = liquidGlass$GlassMode7;
            f27 = f27;
            rectF = rectF3;
            i5 = i5;
            canvas = canvas2;
            f2 = f24;
            str2 = str4;
            f3 = fMax13;
            liquidGlass$GlassMode = liquidGlass$GlassMode6;
            liquidGlass$GlassMode2 = liquidGlass$GlassMode5;
        }
        fMax = Math.max(0.0f, Math.min(1.0f, vg1Var.b / 100.0f));
        paint = new Paint(1);
        liquidGlass$GlassMode3 = liquidGlass$GlassMode2;
        liquidGlass$GlassMode4 = liquidGlass$GlassMode7;
        if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
            paint.setColor(Color.argb(z1.d(fMax, 55.0f, 180.0f), 18, 20, 26));
        } else if (liquidGlass$GlassMode4 == liquidGlass$GlassMode) {
            int iD17 = z1.d(fMax, 148.0f, 14.0f);
            int iD18 = z1.d(fMax, 16.0f, (1.0f - fMax) * 255.0f * 0.65f);
            paint.setColor(Color.argb(iD17, iD18, iD18, Math.min(255, 6 + iD18)));
        } else {
            int iD19 = z1.d(fMax, 152.0f, 36.0f);
            int iD110 = z1.d(fMax, 16.0f, (1.0f - fMax) * 230.0f * 0.25f);
            paint.setColor(Color.argb(iD19, iD110, 2 + iD110, 6 + iD110));
        }
        f4 = f27;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        f5 = (i5 / 100.0f) * 2.0f;
        if (liquidGlass$GlassMode4 != liquidGlass$GlassMode3 && f5 > 0.01f) {
            Paint paint19 = new Paint(1);
            int iArgb13 = Color.argb(Math.min(175, Math.round(62.0f * f5)), 255, 255, 255);
            int iArgb14 = Color.argb(Math.min(90, Math.round(14.0f * f5)), 255, 255, 255);
            int iArgb15 = Color.argb(Math.min(115, Math.round(26.0f * f5)), 215, 232, 255);
            float f413 = rectF.left;
            paint19.setShader(new LinearGradient(f413, rectF.top, f413, rectF.bottom, new int[]{iArgb13, iArgb14, 16777215, iArgb15}, new float[]{0.0f, 0.36f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(rectF, f4, f4, paint19);
        }
        if (f5 <= 0.01f || liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
            paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            float fMax114 = Math.max(1.5f, ((Math.min(1.6f, f5) * 0.014f) + 0.014f) * f3);
            paint2.setStrokeWidth(fMax114);
            if (liquidGlass$GlassMode4 == liquidGlass$GlassMode3) {
                paint2.setColor(1090519039);
            } else {
                paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(Math.min(245, Math.round(152.0f * f5)), 255, 255, 255), Color.argb(Math.min(120, Math.round(40.0f * f5)), 255, 255, 255), Color.argb(Math.min(185, Math.round(f5 * 112.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            }
            float f511110 = fMax114 * 0.5f;
            float f511111 = f4 - f511110;
            canvas.drawRoundRect(new RectF(rectF.left + f511110, rectF.top + f511110, rectF.right - f511110, rectF.bottom - f511110), Math.max(1.0f, f511111), Math.max(1.0f, f511111), paint2);
        }
        float f511112 = f3 * 0.55f;
        float f511113 = 0.08f * f3;
        Paint paint110 = new Paint(1);
        paint110.setTypeface(ad0.m(700));
        float f511114 = 0.32f * f3;
        paint110.setTextSize(f511114);
        str3 = str2;
        float fMeasureText14 = paint110.measureText(str3);
        paint110.setTypeface(ad0.m(600));
        float f511115 = 0.205f * f3;
        paint110.setTextSize(f511115);
        paint110.setLetterSpacing(0.06f);
        float fMeasureText15 = paint110.measureText("SMOOTHCAM");
        paint110.setLetterSpacing(0.0f);
        float f511116 = 0.245f * f3;
        paint110.setTextSize(f511116);
        String str13 = vg1Var.h;
        float fMeasureText16 = paint110.measureText(str13);
        paint110.setTypeface(ad0.m(500));
        float f511117 = 0.21f * f3;
        paint110.setTextSize(f511117);
        String str14 = vg1Var.i;
        fMax2 = (0.6f * f3) + Math.max(fMeasureText16, paint110.measureText(str14)) + Math.max(fMeasureText14, fMeasureText15);
        f6 = f2 - (2.0f * f511112);
        if (fMax2 > f6) {
            fMax3 = Math.max(0.55f, f6 / fMax2);
        } else {
            fMax3 = 1.0f;
        }
        paintI = z1.i(1, -150994945);
        paintI.setTypeface(ad0.m(700));
        paintI.setTextSize(f511114 * fMax3);
        float f611110 = f511113 * 0.35f;
        paintI.setShadowLayer(f511113, 0.0f, f611110, -1728053248);
        Paint paint111 = new Paint(1);
        paint111.setColor(vg1Var.f);
        paint111.setTypeface(ad0.m(600));
        paint111.setTextSize(f511115 * fMax3);
        paint111.setLetterSpacing(0.06f);
        paint111.setShadowLayer(f511113, 0.0f, f611110, -2013265920);
        f7 = rectF.left + f511112;
        float fCenterY5 = rectF.centerY();
        Paint.FontMetrics fontMetrics17 = paintI.getFontMetrics();
        Paint.FontMetrics fontMetrics18 = paint111.getFontMetrics();
        float f611111 = 0.06f * f3;
        float f611112 = fontMetrics17.descent;
        rectF2 = rectF;
        float f611113 = fontMetrics17.ascent;
        float f611114 = fCenterY5 - (((fontMetrics18.descent - fontMetrics18.ascent) + ((f611112 - f611113) + f611111)) * 0.5f);
        canvas.drawText(str3, f7, f611114 - f611113, paintI);
        canvas.drawText("SMOOTHCAM", f7, (((fontMetrics17.descent - fontMetrics17.ascent) + f611114) + f611111) - fontMetrics18.ascent, paint111);
        paintI2 = z1.i(1, 1124073471);
        paintI2.setStrokeWidth(Math.max(1.2f, f3 * 0.015f));
        Paint paint112 = new Paint(1);
        paint112.setColor(-218103809);
        paint112.setTypeface(ad0.m(600));
        paint112.setTextSize(f511116 * fMax3);
        Paint.Align align6 = Paint.Align.RIGHT;
        paint112.setTextAlign(align6);
        paint112.setShadowLayer(f511113, 0.0f, f611110, -1728053248);
        Paint paintI15 = z1.i(1, -922746881);
        paintI15.setTypeface(ad0.m(500));
        paintI15.setTextSize(fMax3 * f511117);
        paintI15.setTextAlign(align6);
        paintI15.setShadowLayer(f511113, 0.0f, f611110, -2013265920);
        float f611115 = rectF2.right - f511112;
        Paint.FontMetrics fontMetrics19 = paint112.getFontMetrics();
        Paint.FontMetrics fontMetrics110 = paintI15.getFontMetrics();
        float f611116 = fontMetrics19.descent;
        float f611117 = fontMetrics19.ascent;
        float f611118 = fCenterY5 - (((fontMetrics110.descent - fontMetrics110.ascent) + ((f611116 - f611117) + f611111)) * 0.5f);
        canvas.drawText(str13, f611115, f611118 - f611117, paint112);
        canvas.drawText(str14, f611115, (((fontMetrics19.descent - fontMetrics19.ascent) + f611118) + f611111) - fontMetrics110.ascent, paintI15);
        f8 = f3 * 0.28f;
        fMax4 = (f611115 - Math.max(paint112.measureText(str13), paintI15.measureText(str14))) - f8;
        if (fMax4 > paintI.measureText(str3) + f7 + f8) {
            float f611119 = f3 * 0.24f;
            canvas.drawLine(fMax4, rectF2.top + f611119, fMax4, rectF2.bottom - f611119, paintI2);
        }
    }

    public static void j(Canvas canvas, float f2, float f3, float f4, float f5, int i) {
        canvas.save();
        canvas.clipRect(f2, f3, f4, f5);
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        Paint paint = new Paint(1);
        if (i == 0) {
            paint.setShader(new LinearGradient(f2, f3, f2, f5, new int[]{-12691858, -10654596, -7572901}, new float[]{0.0f, 0.58f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(f2, f3, f4, f5, paint);
            Paint paintI = z1.i(1, -8561339);
            Path path = new Path();
            path.moveTo(f2, (0.78f * f7) + f3);
            path.lineTo(f4, (f7 * 0.48f) + f3);
            path.lineTo(f4, f5);
            path.lineTo(f2, f5);
            path.close();
            canvas.drawPath(path, paintI);
        } else if (i == 1) {
            paint.setShader(new LinearGradient(f2, f3, f2, f5, new int[]{-14728617, -12619902, -3831211}, new float[]{0.0f, 0.62f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(f2, f3, f4, f5, paint);
            Paint paintI2 = z1.i(1, -1997801992);
            paintI2.setStrokeWidth(Math.max(2.0f, 0.03f * f7));
            paintI2.setStyle(Paint.Style.STROKE);
            Path path2 = new Path();
            path2.moveTo(f2, (0.64f * f7) + f3);
            path2.quadTo((f6 * 0.5f) + f2, (0.54f * f7) + f3, f4, (f7 * 0.66f) + f3);
            canvas.drawPath(path2, paintI2);
        } else if (i == 2) {
            paint.setShader(new LinearGradient(f2, f3, f2, f5, new int[]{-9727056, -4666924, -8095138}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(f2, f3, f4, f5, paint);
            Paint paintI3 = z1.i(1, -1643022);
            Path path3 = new Path();
            path3.moveTo(f2, (0.6f * f7) + f3);
            path3.quadTo((0.35f * f6) + f2, (0.3f * f7) + f3, (0.68f * f6) + f2, (0.56f * f7) + f3);
            path3.quadTo((f6 * 0.88f) + f2, (0.4f * f7) + f3, f4, (0.52f * f7) + f3);
            float f8 = (0.66f * f7) + f3;
            path3.lineTo(f4, f8);
            path3.lineTo(f2, f8);
            path3.close();
            canvas.drawPath(path3, paintI3);
            Paint paint2 = new Paint(1);
            paint2.setColor(-3571653);
            canvas.drawRect(f2, (0.62f * f7) + f3, f4, (f7 * 0.72f) + f3, paint2);
        } else if (i == 3) {
            paint.setShader(new LinearGradient(f2, f3, f2, f5, new int[]{-4405038, -8546907, -13942191}, new float[]{0.0f, 0.52f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(f2, f3, f4, f5, paint);
            Paint paintI4 = z1.i(1, -12694442);
            Path path4 = new Path();
            path4.moveTo(f2, (f7 * 0.36f) + f3);
            path4.lineTo((0.42f * f6) + f2, (0.44f * f7) + f3);
            path4.lineTo((f6 * 0.36f) + f2, (0.62f * f7) + f3);
            path4.lineTo(f2, (f7 * 0.66f) + f3);
            path4.close();
            canvas.drawPath(path4, paintI4);
        } else {
            paint.setShader(new LinearGradient(f2, f3, f2, f5, new int[]{-14125640, -15643770, -16309433}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(f2, f3, f4, f5, paint);
            canvas.drawCircle((0.55f * f6) + f2, (f7 * 0.14f) + f3, 0.28f * f6, z1.i(1, 687865855));
        }
        canvas.restore();
    }

    public static String k(String str, Paint paint, float f2) {
        if (paint.measureText(str) <= f2) {
            return str;
        }
        while (str.length() > 1 && paint.measureText(str.concat("…")) > f2) {
            str = str.substring(0, str.length() - 1);
        }
        return str.concat("…");
    }

    public static synchronized String l() {
        return d.format(new Date());
    }

    public static synchronized String m() {
        return b.format(new Date());
    }

    public static synchronized String n() {
        return a.format(new Date());
    }

    public static synchronized String o() {
        try {
            Locale localeB = m20.b();
            if (f == null || !localeB.equals(e)) {
                e = localeB;
                f = new SimpleDateFormat("EEEE", localeB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f.format(new Date());
    }

    public static String p() {
        String upperCase;
        String str = Build.BRAND;
        String strTrim = str != null ? str.trim() : "";
        String str2 = Build.MODEL;
        String strTrim2 = str2 != null ? str2.trim() : "";
        if (strTrim2.isEmpty()) {
            return strTrim.isEmpty() ? "Android" : strTrim;
        }
        if (!strTrim.isEmpty()) {
            Locale locale = Locale.US;
            if (!strTrim2.toLowerCase(locale).startsWith(strTrim.toLowerCase(locale))) {
                if (strTrim.length() <= 4) {
                    upperCase = strTrim.toUpperCase(locale);
                } else {
                    upperCase = Character.toUpperCase(strTrim.charAt(0)) + strTrim.substring(1);
                }
                return upperCase + " " + strTrim2;
            }
        }
        return strTrim2;
    }

    public static Paint q(int i, float f2, boolean z) {
        Paint paintI = z1.i(1, i);
        paintI.setTextSize(Math.max(6.0f, f2));
        paintI.setTypeface(ad0.m(z ? 700 : 500));
        return paintI;
    }

    public static int r(int[] iArr, int i, int i2, float f2, float f3) {
        float fMax = Math.max(0.0f, Math.min(i - 1.001f, f2));
        float fMax2 = Math.max(0.0f, Math.min(i2 - 1.001f, f3));
        int i3 = (int) fMax;
        int i4 = (int) fMax2;
        int iMin = Math.min(i - 1, i3 + 1);
        int iMin2 = Math.min(i2 - 1, i4 + 1);
        float f4 = fMax - i3;
        float f5 = fMax2 - i4;
        int i5 = i4 * i;
        int i6 = iArr[i5 + i3];
        int i7 = iArr[i5 + iMin];
        int i8 = iMin2 * i;
        int i9 = iArr[i3 + i8];
        int i10 = iArr[i8 + iMin];
        float f6 = 1.0f - f4;
        float f7 = 1.0f - f5;
        float f8 = f6 * f7;
        float f9 = f7 * f4;
        float f10 = f6 * f5;
        float f11 = f4 * f5;
        return z1.d(i10 & 255, f11, ((i9 & 255) * f10) + ((i7 & 255) * f9) + ((i6 & 255) * f8)) | (-16777216) | (z1.d((i10 >> 16) & 255, f11, (((i9 >> 16) & 255) * f10) + ((((i7 >> 16) & 255) * f9) + (((i6 >> 16) & 255) * f8))) << 16) | (z1.d((i10 >> 8) & 255, f11, (((i9 >> 8) & 255) * f10) + ((((i7 >> 8) & 255) * f9) + (((i6 >> 8) & 255) * f8))) << 8);
    }

    public static float s(float f2, float f3, float f4, float f5, float f6) {
        float fAbs = Math.abs(f2) - (f4 - f6);
        float fAbs2 = Math.abs(f3) - (f5 - f6);
        return (Math.min(Math.max(fAbs, fAbs2), 0.0f) + ((float) Math.hypot(Math.max(fAbs, 0.0f), Math.max(fAbs2, 0.0f)))) - f6;
    }

    public static String t(int i) {
        String str = r7.a;
        if (i < 0 || i > 15) {
            return "Watermark";
        }
        HashMap map = r7.h;
        String[] strArr = (String[]) map.get(r7.b);
        if (strArr == null || i >= strArr.length) {
            strArr = (String[]) map.get("en");
        }
        return (strArr == null || i >= strArr.length) ? "Watermark" : strArr[i];
    }
}
