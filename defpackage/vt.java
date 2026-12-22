package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vt extends FrameLayout {
    public final mh0 d;
    public final Handler e;
    public final LinearLayout f;
    public final ScrollView g;
    public final LinearLayout h;
    public final ImageView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final Bitmap n;
    public Bitmap o;
    public final Bitmap p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public tt w;
    public st x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt(Context context, mh0 mh0Var) {
        super(context);
        int i = 3;
        this.e = new Handler(Looper.getMainLooper());
        this.q = true;
        this.r = false;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = false;
        this.d = mh0Var;
        rs.h(context);
        setBackgroundColor(-16777216);
        setClickable(true);
        setFocusable(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(320, 200, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        float f = 200;
        int iRound = Math.round(0.58f * f);
        float f2 = iRound;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f2, new int[]{-14856567, -10705702, -732773, -13805002}, new float[]{0.0f, 0.42f, 0.72f, 1.0f}, tileMode));
        float f3 = 320;
        canvas.drawRect(0.0f, 0.0f, f3, f2, paint);
        float f4 = 0.72f * f3;
        float f5 = 0.48f * f2;
        float f6 = 0.24f * f3;
        paint.setShader(new RadialGradient(f4, f5, f6, new int[]{-2593, -855654794, 16760438}, new float[]{0.0f, 0.35f, 1.0f}, tileMode));
        canvas.drawCircle(f4, f5, f6, paint);
        paint.setShader(null);
        paint.setShader(new RadialGradient(f6, f2 * 0.54f, f3 * 0.17f, new int[]{-734296, -2516366, -8565964}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
        canvas.drawCircle(0.26f * f3, 0.56f * f2, 0.16f * f3, paint);
        paint.setShader(null);
        int iRound2 = Math.round(f * 0.22f);
        int[] iArr = {-2540741, -1736146, -1521608, -12212142, -13654856, -13276983, -8173374, -3060849};
        float f7 = f3 / 8;
        int i2 = 0;
        while (i2 < 8) {
            paint.setColor(iArr[i2]);
            int i3 = i2 + 1;
            canvas.drawRect(i2 * f7, f2, (i3 * f7) + 1.0f, iRound + iRound2, paint);
            i2 = i3;
            iArr = iArr;
        }
        float f8 = iRound + iRound2;
        paint.setShader(new LinearGradient(0.0f, f8, f3, f8, -16777216, -1, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, f8, f3, f, paint);
        this.n = bitmapCreateBitmap;
        this.p = Bitmap.createBitmap(320, 200, Bitmap.Config.ARGB_8888);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.f = linearLayout2;
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-16777216);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setText("‹");
        textView.setTextColor(-1);
        textView.setTextSize(26.0f);
        textView.setTypeface(ad0.m(500));
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-14935010);
        gradientDrawable.setStroke(1, 587202559);
        textView.setBackground(gradientDrawable);
        textView.setOnClickListener(new hc(i, this, mh0Var));
        frameLayout.addView(textView, new FrameLayout.LayoutParams(e(40.0f), e(40.0f), 8388627));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout3.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setText(r7.c("exp_lab_title"));
        textView2.setTextColor(-1);
        textView2.setTextSize(16.5f);
        textView2.setTypeface(ad0.m(700));
        linearLayout3.addView(textView2);
        TextView textView3 = new TextView(context);
        textView3.setText(r7.c("exp_badge_experimental"));
        textView3.setTextColor(-10742);
        textView3.setTextSize(9.5f);
        textView3.setLetterSpacing(0.12f);
        textView3.setTypeface(ad0.m(700));
        linearLayout3.addView(textView3);
        frameLayout.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
        linearLayout2.addView(frameLayout, new LinearLayout.LayoutParams(-1, e(50.0f)));
        FrameLayout frameLayout2 = new FrameLayout(context);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(e(16.0f));
        gradientDrawable2.setColor(-15658733);
        gradientDrawable2.setStroke(1, 620756991);
        frameLayout2.setBackground(gradientDrawable2);
        frameLayout2.setClipToOutline(true);
        ImageView imageView = new ImageView(context);
        this.i = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        frameLayout2.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.setOnTouchListener(new hf0(this, i));
        TextView textViewG = g(r7.c("exp_preview_lut"), -1207959552, -10742);
        this.j = textViewG;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388659);
        layoutParams.setMargins(e(10.0f), e(10.0f), 0, 0);
        frameLayout2.addView(textViewG, layoutParams);
        TextView textViewG2 = g(r7.c("exp_src_chart"), -1206117346, -1);
        this.k = textViewG2;
        textViewG2.setOnClickListener(new gt(this, 1, false));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 8388691);
        layoutParams2.setMargins(e(10.0f), 0, 0, e(10.0f));
        frameLayout2.addView(textViewG2, layoutParams2);
        TextView textViewG3 = g(r7.c("exp_hold_compare"), -1206117346, -855638017);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388693);
        layoutParams3.setMargins(0, 0, e(10.0f), e(10.0f));
        frameLayout2.addView(textViewG3, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, e(176.0f));
        layoutParams4.topMargin = e(8.0f);
        linearLayout2.addView(frameLayout2, layoutParams4);
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(e(3.0f), e(3.0f), e(3.0f), e(3.0f));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(e(12.0f));
        gradientDrawable3.setColor(-14935010);
        gradientDrawable3.setStroke(1, 419430399);
        linearLayout4.setBackground(gradientDrawable3);
        TextView textViewI = i(r7.c("exp_tab_lut"));
        this.l = textViewI;
        TextView textViewI2 = i(r7.c("exp_tab_isp"));
        this.m = textViewI2;
        boolean z = false;
        textViewI.setOnClickListener(new gt(this, 2, z));
        textViewI2.setOnClickListener(new gt(this, i, z));
        linearLayout4.addView(textViewI, new LinearLayout.LayoutParams(0, e(36.0f), 1.0f));
        linearLayout4.addView(textViewI2, new LinearLayout.LayoutParams(0, e(36.0f), 1.0f));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = e(10.0f);
        layoutParams5.bottomMargin = e(6.0f);
        linearLayout2.addView(linearLayout4, layoutParams5);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        View view = new View(context);
        view.setBackgroundColor(419430399);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, e(0.5f))));
        ScrollView scrollView = new ScrollView(context);
        this.g = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(0);
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.h = linearLayout5;
        linearLayout5.setOrientation(1);
        scrollView.addView(linearLayout5, new FrameLayout.LayoutParams(-1, -2));
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        d(0, 0);
        p();
        j();
        new Thread(new ht(this, 1), "exp-lab-sample").start();
        l();
    }

    public final ut a(LinearLayout linearLayout, String str, float f, final float f2, final float f3, final float f4, int i, boolean z, final rt rtVar, final qt qtVar, final Runnable runnable) {
        Context context = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(e(16.0f), e(11.0f), e(16.0f), e(1.0f));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setTypeface(ad0.m(500));
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView textView2 = new TextView(context);
        textView2.setText(rtVar.c(f));
        textView2.setTextColor(i);
        textView2.setTextSize(13.0f);
        textView2.setTypeface(ad0.m(700));
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        final LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = new LiquidGlass$LiquidSlider(context);
        liquidGlass$LiquidSlider.setMax(200);
        liquidGlass$LiquidSlider.setProgress(Math.max(0, Math.min(200, Math.round(((f - f2) / Math.max(1.0E-5f, f3 - f2)) * 200.0f))));
        liquidGlass$LiquidSlider.setAccentColor(i);
        liquidGlass$LiquidSlider.setTrackColors(-12961220, 587202559);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(e(4.0f), e(0.0f), e(4.0f), e(4.0f));
        linearLayout.addView(liquidGlass$LiquidSlider, layoutParams);
        final ut utVar = new ut(liquidGlass$LiquidSlider, textView2, f2, f3, rtVar);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: bt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yh.m(view, 0);
                float f5 = f4;
                float f6 = f2;
                liquidGlass$LiquidSlider.setProgress(Math.max(0, Math.min(200, Math.round(((f5 - f6) / Math.max(1.0E-5f, f3 - f6)) * 200.0f))));
                textView2.setText(rtVar.c(f5));
                qtVar.a(f5);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        final long[] jArr = {0};
        liquidGlass$LiquidSlider.setOnChangeListener(new vc0() { // from class: ct
            @Override // defpackage.vc0
            public final void a(int i2) {
                if (utVar.f) {
                    return;
                }
                float f5 = f3;
                float f6 = f2;
                float f7 = f5 - f6;
                float fB = z1.B(i2, 200.0f, f7, f6);
                float f8 = f4;
                if (Math.abs(fB - f8) < f7 * 0.012f) {
                    fB = f8;
                }
                textView2.setText(rtVar.c(fB));
                qtVar.a(fB);
                long jUptimeMillis = SystemClock.uptimeMillis();
                long[] jArr2 = jArr;
                if (jUptimeMillis - jArr2[0] >= 55) {
                    jArr2[0] = jUptimeMillis;
                    yh.m(liquidGlass$LiquidSlider, 0);
                }
            }
        });
        liquidGlass$LiquidSlider.setOnTrackingListener(new d1(10, runnable));
        if (z) {
            View view = new View(context);
            view.setBackgroundColor(419430399);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 1);
            layoutParams2.leftMargin = e(16.0f);
            linearLayout.addView(view, layoutParams2);
        }
        return utVar;
    }

    public final void b(String str) {
        c(this.h, str);
    }

    public final void c(LinearLayout linearLayout, String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(-7434605);
        textView.setTextSize(11.8f);
        textView.setLetterSpacing(0.05f);
        textView.setTypeface(ad0.m(600));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = e(10.0f);
        layoutParams.topMargin = e(6.0f);
        layoutParams.bottomMargin = e(6.0f);
        linearLayout.addView(textView, layoutParams);
    }

    public final void d(int i, int i2) {
        this.t = Math.max(0, i);
        this.u = Math.max(0, i2);
        this.f.setPadding(e(16.0f), e(6.0f) + this.t, e(16.0f), e(4.0f));
        this.h.setPadding(e(16.0f), e(10.0f), e(16.0f), e(36.0f) + this.u);
    }

    public final int e(float f) {
        return ad0.f(getContext(), f);
    }

    public final TextView f(String str, int i) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(i);
        textView.setTextSize(12.2f);
        textView.setTypeface(ad0.m(600));
        textView.setGravity(17);
        GradientDrawable gradientDrawableJ = z1.j(textView, e(12.0f), e(7.0f), e(12.0f), e(7.0f));
        gradientDrawableJ.setCornerRadius(e(14.0f));
        gradientDrawableJ.setColor(-13882322);
        gradientDrawableJ.setStroke(1, 553648127);
        textView.setBackground(gradientDrawableJ);
        return textView;
    }

    public final TextView g(String str, int i, int i2) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(i2);
        textView.setTextSize(11.0f);
        textView.setTypeface(ad0.m(700));
        GradientDrawable gradientDrawableJ = z1.j(textView, e(10.0f), e(4.5f), e(10.0f), e(4.5f));
        gradientDrawableJ.setCornerRadius(e(12.0f));
        gradientDrawableJ.setColor(i);
        gradientDrawableJ.setStroke(1, 687865855);
        textView.setBackground(gradientDrawableJ);
        return textView;
    }

    public final TextView h(String str, int i, int i2) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(i2);
        textView.setTextSize(14.0f);
        textView.setTypeface(ad0.m(700));
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(e(14.0f));
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke(1, 587202559);
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public final TextView i(String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextSize(13.5f);
        textView.setTypeface(ad0.m(700));
        textView.setGravity(17);
        return textView;
    }

    public final void j() {
        vt vtVar;
        int i = 6;
        LinearLayout linearLayout = this.h;
        linearLayout.removeAllViews();
        this.w = null;
        this.x = null;
        float f = 14.0f;
        int i2 = -285212673;
        int i3 = 1;
        if (this.s == 0) {
            Context context = getContext();
            qs qsVar = rs.d;
            b(r7.c("exp_lut_presets"));
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            String[] strArr = {r7.c("exp_preset_neutral"), "Kodak Gold", r7.c("exp_preset_teal_orange"), "Fuji Classic", r7.c("exp_preset_warm_vintage"), r7.c("exp_preset_noir_bw")};
            int i4 = 0;
            while (i4 < i) {
                TextView textViewF = f(strArr[i4], i2);
                textViewF.setOnClickListener(new ft(this, i4, i3));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.rightMargin = e(8.0f);
                linearLayout2.addView(textViewF, layoutParams);
                i4++;
                i = 6;
                i2 = -285212673;
            }
            horizontalScrollView.addView(linearLayout2);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.bottomMargin = e(14.0f);
            linearLayout.addView(horizontalScrollView, layoutParams2);
            b(r7.c("exp_lut_curve_sec"));
            LinearLayout linearLayoutM = m(linearLayout);
            LinearLayout linearLayout3 = new LinearLayout(context);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(16);
            linearLayout3.setPadding(e(12.0f), e(12.0f), e(12.0f), e(6.0f));
            String[] strArr2 = {"RGB", "R", "G", "B"};
            int[] iArr = {-1, -47814, -13318311, -16087809};
            ArrayList arrayList = new ArrayList();
            int[] iArr2 = {0};
            int i5 = 0;
            int i6 = 4;
            while (i5 < i6) {
                TextView textView = new TextView(context);
                textView.setText(strArr2[i5]);
                textView.setTextSize(12.5f);
                textView.setTypeface(ad0.m(700));
                textView.setGravity(17);
                qs qsVar2 = qsVar;
                textView.setPadding(e(f), e(6.0f), e(f), e(6.0f));
                arrayList.add(textView);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.rightMargin = e(6.0f);
                linearLayout3.addView(textView, layoutParams3);
                i3 = 1;
                i5++;
                qsVar = qsVar2;
                i6 = 4;
                f = 14.0f;
            }
            qs qsVar3 = qsVar;
            linearLayout3.addView(new View(context), new LinearLayout.LayoutParams(0, i3, 1.0f));
            TextView textViewF2 = f(r7.c("exp_reset_curve"), -855638017);
            linearLayout3.addView(textViewF2);
            linearLayoutM.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
            this.x = new st(context, new ht(this, 5), new ht(this, 10));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, e(200.0f));
            layoutParams4.setMargins(e(12.0f), e(4.0f), e(12.0f), e(12.0f));
            linearLayoutM.addView(this.x, layoutParams4);
            ob obVar = new ob(this, iArr2, iArr, arrayList, 3);
            int i7 = 0;
            for (int i8 = 4; i7 < i8; i8 = 4) {
                ((TextView) arrayList.get(i7)).setOnClickListener(new fc(this, iArr2, i7, obVar, 5));
                i7++;
            }
            textViewF2.setOnClickListener(new hc(this, iArr2));
            obVar.run();
            b(r7.c("exp_lut_tone_sec"));
            LinearLayout linearLayoutM2 = m(linearLayout);
            final int i9 = 11;
            a(linearLayoutM2, r7.c("exp_gamma"), qsVar3.f, 0.5f, 2.0f, 1.0f, -16087809, true, new ot(1), new qt(this, i9) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i9;
                    switch (i9) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f2) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f2;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f2;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f2;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f2;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f2;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f2;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f2;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f2;
                            if (Math.abs(f2 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f2;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f2;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f2;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f2;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 18));
            final int i10 = 0;
            a(linearLayoutM2, r7.c("exp_brightness"), qsVar3.g, -0.5f, 0.5f, 0.0f, -16087809, true, new ot(2), new qt(this, i10) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i10;
                    switch (i10) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f2) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f2;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f2;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f2;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f2;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f2;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f2;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f2;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f2;
                            if (Math.abs(f2 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f2;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f2;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f2;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f2;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 2));
            final int i11 = 1;
            a(linearLayoutM2, r7.c("exp_contrast"), qsVar3.h, -0.6f, 0.6f, 0.0f, -16087809, true, new ch(17), new qt(this, i11) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i11;
                    switch (i11) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f2) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f2;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f2;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f2;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f2;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f2;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f2;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f2;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f2;
                            if (Math.abs(f2 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f2;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f2;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f2;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f2;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 3));
            final int i12 = 2;
            a(linearLayoutM2, r7.c("exp_saturation"), qsVar3.i, -1.0f, 1.0f, 0.0f, -16087809, true, new ch(18), new qt(this, i12) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i12;
                    switch (i12) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f2) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f2;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f2;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f2;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f2;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f2;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f2;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f2;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f2;
                            if (Math.abs(f2 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f2;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f2;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f2;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f2;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 4));
            final int i13 = 3;
            final int i14 = 6;
            a(linearLayoutM2, r7.c("exp_vibrance"), qsVar3.j, -1.0f, 1.0f, 0.0f, -16087809, true, new ch(19), new qt(this, i13) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i13;
                    switch (i13) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f2) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f2;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f2;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f2;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f2;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f2;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f2;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f2;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f2;
                            if (Math.abs(f2 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f2;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f2;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f2;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f2;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, i14));
            final int i15 = 4;
            a(linearLayoutM2, r7.c("exp_temperature"), qsVar3.k, -1.0f, 1.0f, 0.0f, -10742, true, new ch(20), new qt(this, i15) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i15;
                    switch (i15) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f2) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f2;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f2;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f2;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f2;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f2;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f2;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f2;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f2;
                            if (Math.abs(f2 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f2;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f2;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f2;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f2;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 7));
            final int i16 = 5;
            a(linearLayoutM2, r7.c("exp_tint"), qsVar3.l, -1.0f, 1.0f, 0.0f, -4236558, true, new ch(21), new qt(this, i16) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i16;
                    switch (i16) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f2) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f2;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f2;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f2;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f2;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f2;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f2;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f2;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f2;
                            if (Math.abs(f2 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f2;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f2;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f2;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f2;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 8));
            String strC = r7.c("exp_fade");
            float f2 = qsVar3.m;
            rt chVar = new ch(22);
            qt qtVar = new qt(this, i14) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i14;
                    switch (i14) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f3) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f3;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f3;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f3;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f3;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f3;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f3;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f3;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f3;
                            if (Math.abs(f3 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f3;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f3;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f3;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f3;
                            vtVar13.l();
                            break;
                    }
                }
            };
            final int i17 = 9;
            a(linearLayoutM2, strC, f2, 0.0f, 0.35f, 0.0f, -7434605, true, chVar, qtVar, new ht(this, i17));
            final int i18 = 7;
            a(linearLayoutM2, r7.c("exp_lut_sharpen"), rs.e.b, 0.4f, 2.0f, 1.0f, -13318311, false, new ch(23), new qt(this, i18) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i18;
                    switch (i18) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f3) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f3;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f3;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f3;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f3;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f3;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f3;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f3;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f3;
                            if (Math.abs(f3 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f3;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f3;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f3;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f3;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 11));
            b(r7.c("exp_lut_rgb_sec"));
            LinearLayout linearLayoutM3 = m(linearLayout);
            final int i19 = 8;
            a(linearLayoutM3, r7.c("exp_rgb_red"), qsVar3.n, 0.5f, 1.5f, 1.0f, -47814, true, new ch(24), new qt(this, i19) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i19;
                    switch (i19) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f3) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f3;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f3;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f3;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f3;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f3;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f3;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f3;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f3;
                            if (Math.abs(f3 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f3;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f3;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f3;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f3;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 12));
            a(linearLayoutM3, r7.c("exp_rgb_green"), qsVar3.o, 0.5f, 1.5f, 1.0f, -13318311, true, new ch(25), new qt(this, i17) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i17;
                    switch (i17) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f3) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f3;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f3;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f3;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f3;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f3;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f3;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f3;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f3;
                            if (Math.abs(f3 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f3;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f3;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f3;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f3;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 13));
            final int i20 = 10;
            a(linearLayoutM3, r7.c("exp_rgb_blue"), qsVar3.p, 0.5f, 1.5f, 1.0f, -16087809, false, new ch(26), new qt(this, i20) { // from class: jt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;

                {
                    this.a = i20;
                    switch (i20) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            break;
                        case 4:
                            float[] fArr4 = rs.a;
                            this.b = this;
                            break;
                        case 5:
                            float[] fArr5 = rs.a;
                            this.b = this;
                            break;
                        case 6:
                            float[] fArr6 = rs.a;
                            this.b = this;
                            break;
                        case 7:
                            this.b = this;
                            break;
                        case 8:
                            float[] fArr7 = rs.a;
                            this.b = this;
                            break;
                        case 9:
                            float[] fArr8 = rs.a;
                            this.b = this;
                            break;
                        case 10:
                            float[] fArr9 = rs.a;
                            this.b = this;
                            break;
                        case 11:
                            float[] fArr10 = rs.a;
                            this.b = this;
                            break;
                        default:
                            float[] fArr11 = rs.a;
                            this.b = this;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f3) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.g = f3;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.h = f3;
                            vtVar3.l();
                            break;
                        case 2:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.i = f3;
                            vtVar4.l();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            vt vtVar5 = this.b;
                            vtVar5.getClass();
                            rs.d.j = f3;
                            vtVar5.l();
                            break;
                        case 4:
                            vt vtVar6 = this.b;
                            vtVar6.getClass();
                            rs.d.k = f3;
                            vtVar6.l();
                            break;
                        case 5:
                            vt vtVar7 = this.b;
                            vtVar7.getClass();
                            rs.d.l = f3;
                            vtVar7.l();
                            break;
                        case 6:
                            vt vtVar8 = this.b;
                            vtVar8.getClass();
                            rs.d.m = f3;
                            vtVar8.l();
                            break;
                        case 7:
                            vt vtVar9 = this.b;
                            vtVar9.getClass();
                            ps psVar = rs.e;
                            psVar.b = f3;
                            if (Math.abs(f3 - 1.0f) > 0.02f) {
                                psVar.a = true;
                            }
                            vtVar9.l();
                            break;
                        case 8:
                            vt vtVar10 = this.b;
                            vtVar10.getClass();
                            rs.d.n = f3;
                            vtVar10.l();
                            break;
                        case 9:
                            vt vtVar11 = this.b;
                            vtVar11.getClass();
                            rs.d.o = f3;
                            vtVar11.l();
                            break;
                        case 10:
                            vt vtVar12 = this.b;
                            vtVar12.getClass();
                            rs.d.p = f3;
                            vtVar12.l();
                            break;
                        default:
                            vt vtVar13 = this.b;
                            vtVar13.getClass();
                            rs.d.f = f3;
                            vtVar13.l();
                            break;
                    }
                }
            }, new ht(this, 14));
            b(r7.c("exp_lut_hsl_sec"));
            LinearLayout linearLayoutM4 = m(linearLayout);
            final int[] iArr3 = {0};
            String[] strArr3 = {r7.c("exp_hsl_red"), r7.c("exp_hsl_orange"), r7.c("exp_hsl_yellow"), r7.c("exp_hsl_green"), r7.c("exp_hsl_blue"), r7.c("exp_hsl_purple")};
            ArrayList arrayList2 = new ArrayList();
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(16);
            linearLayout4.setPadding(e(12.0f), e(12.0f), e(12.0f), e(8.0f));
            int i21 = 0;
            for (int i22 = 6; i21 < i22; i22 = 6) {
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(new View(context), new FrameLayout.LayoutParams(e(26.0f), e(26.0f), 17));
                arrayList2.add(frameLayout);
                linearLayout4.addView(frameLayout, new LinearLayout.LayoutParams(0, e(36.0f), 1.0f));
                i21++;
            }
            linearLayoutM4.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(16);
            linearLayout5.setPadding(e(16.0f), e(2.0f), e(14.0f), e(4.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(13.5f);
            textView2.setTypeface(ad0.m(700));
            linearLayout5.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textViewF3 = f(r7.c("exp_reset_band"), -855638017);
            linearLayout5.addView(textViewF3);
            linearLayoutM4.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
            String strC2 = r7.c("exp_hsl_hue");
            final int i23 = 0;
            float f3 = qsVar3.q[0];
            int[] iArr4 = rs.c;
            ut utVarA = a(linearLayoutM4, strC2, f3, -30.0f, 30.0f, 0.0f, iArr4[0], true, new ch(27), new qt(this, iArr3, i23) { // from class: kt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;
                public final /* synthetic */ int[] c;

                {
                    this.a = i23;
                    switch (i23) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                        default:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.q[this.c[0]] = f4;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.r[this.c[0]] = f4;
                            vtVar3.l();
                            break;
                        default:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.s[this.c[0]] = f4;
                            vtVar4.l();
                            break;
                    }
                }
            }, new ht(this, 15));
            final int i24 = 1;
            ut utVarA2 = a(linearLayoutM4, r7.c("exp_hsl_sat"), qsVar3.r[0], -1.0f, 1.0f, 0.0f, iArr4[0], true, new ch(28), new qt(this, iArr3, i24) { // from class: kt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;
                public final /* synthetic */ int[] c;

                {
                    this.a = i24;
                    switch (i24) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                        default:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.q[this.c[0]] = f4;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.r[this.c[0]] = f4;
                            vtVar3.l();
                            break;
                        default:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.s[this.c[0]] = f4;
                            vtVar4.l();
                            break;
                    }
                }
            }, new ht(this, 16));
            final int i25 = 2;
            lt ltVar = new lt(this, iArr3, textView2, strArr3, arrayList2, utVarA, utVarA2, a(linearLayoutM4, r7.c("exp_hsl_lum"), qsVar3.s[0], -0.5f, 0.5f, 0.0f, iArr4[0], false, new ch(29), new qt(this, iArr3, i25) { // from class: kt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;
                public final /* synthetic */ int[] c;

                {
                    this.a = i25;
                    switch (i25) {
                        case 1:
                            float[] fArr = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                        case 2:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                        default:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            this.c = iArr3;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            rs.d.q[this.c[0]] = f4;
                            vtVar2.l();
                            break;
                        case 1:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            rs.d.r[this.c[0]] = f4;
                            vtVar3.l();
                            break;
                        default:
                            vt vtVar4 = this.b;
                            vtVar4.getClass();
                            rs.d.s[this.c[0]] = f4;
                            vtVar4.l();
                            break;
                    }
                }
            }, new ht(this, 17)));
            int i26 = 0;
            for (int i27 = 6; i26 < i27; i27 = 6) {
                ((FrameLayout) arrayList2.get(i26)).setOnClickListener(new mt(iArr3, i26, ltVar, 0));
                i26++;
            }
            textViewF3.setOnClickListener(new ic(this, iArr3, ltVar));
            ltVar.run();
            b(r7.c("exp_lut_save_sec"));
            LinearLayout linearLayoutM5 = m(linearLayout);
            linearLayoutM5.setPadding(e(14.0f), e(14.0f), e(14.0f), e(14.0f));
            final EditText editText = new EditText(context);
            editText.setText(qsVar3.a);
            editText.setHint(r7.c("exp_lut_name_hint"));
            editText.setTextColor(-1);
            editText.setHintTextColor(-7434605);
            editText.setTextSize(14.5f);
            editText.setTypeface(ad0.m(500));
            editText.setSingleLine(true);
            editText.setInputType(8193);
            editText.setPadding(e(14.0f), e(11.0f), e(14.0f), e(11.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(e(12.0f));
            gradientDrawable.setColor(-13882322);
            gradientDrawable.setStroke(1, 587202559);
            editText.setBackground(gradientDrawable);
            float[] fArr = rs.a;
            editText.addTextChangedListener(new pt());
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.bottomMargin = e(12.0f);
            linearLayoutM5.addView(editText, layoutParams5);
            final TextView textViewH = h(r7.c("exp_save_apply_lut"), -16087809, -1);
            final int i28 = 0;
            textViewH.setOnClickListener(new View.OnClickListener(this, editText, textViewH, i28) { // from class: nt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;
                public final /* synthetic */ EditText c;
                public final /* synthetic */ TextView d;

                {
                    this.a = i28;
                    switch (i28) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            this.c = editText;
                            this.d = textViewH;
                            break;
                        default:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            this.c = editText;
                            this.d = textViewH;
                            break;
                    }
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            yh.m(view, 2);
                            EditText editText2 = this.c;
                            String strTrim = editText2.getText().toString().trim().isEmpty() ? "My Custom LUT" : editText2.getText().toString().trim();
                            rs.d.a = strTrim;
                            rs.k(vtVar2.getContext());
                            TextView textView3 = this.d;
                            textView3.setEnabled(false);
                            textView3.setText(r7.c("exp_baking_lut"));
                            new Thread(new dt(vtVar2, strTrim, textView3, 0), "exp-bake-lut").start();
                            break;
                        default:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            yh.m(view, 1);
                            EditText editText3 = this.c;
                            String strTrim2 = editText3.getText().toString().trim().isEmpty() ? "My Custom LUT" : editText3.getText().toString().trim();
                            rs.d.a = strTrim2;
                            TextView textView4 = this.d;
                            textView4.setEnabled(false);
                            new Thread(new dt(vtVar3, strTrim2, textView4, 2), "exp-export-lut").start();
                            break;
                    }
                }
            });
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, e(44.0f));
            layoutParams6.bottomMargin = e(10.0f);
            linearLayoutM5.addView(textViewH, layoutParams6);
            LinearLayout linearLayout6 = new LinearLayout(context);
            linearLayout6.setOrientation(0);
            final TextView textViewH2 = h(r7.c("exp_export_cube"), -13882322, -1);
            final int i29 = 1;
            textViewH2.setOnClickListener(new View.OnClickListener(this, editText, textViewH2, i29) { // from class: nt
                public final /* synthetic */ int a;
                public final /* synthetic */ vt b;
                public final /* synthetic */ EditText c;
                public final /* synthetic */ TextView d;

                {
                    this.a = i29;
                    switch (i29) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = this;
                            this.c = editText;
                            this.d = textViewH2;
                            break;
                        default:
                            float[] fArr3 = rs.a;
                            this.b = this;
                            this.c = editText;
                            this.d = textViewH2;
                            break;
                    }
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (this.a) {
                        case 0:
                            vt vtVar2 = this.b;
                            vtVar2.getClass();
                            yh.m(view, 2);
                            EditText editText2 = this.c;
                            String strTrim = editText2.getText().toString().trim().isEmpty() ? "My Custom LUT" : editText2.getText().toString().trim();
                            rs.d.a = strTrim;
                            rs.k(vtVar2.getContext());
                            TextView textView3 = this.d;
                            textView3.setEnabled(false);
                            textView3.setText(r7.c("exp_baking_lut"));
                            new Thread(new dt(vtVar2, strTrim, textView3, 0), "exp-bake-lut").start();
                            break;
                        default:
                            vt vtVar3 = this.b;
                            vtVar3.getClass();
                            yh.m(view, 1);
                            EditText editText3 = this.c;
                            String strTrim2 = editText3.getText().toString().trim().isEmpty() ? "My Custom LUT" : editText3.getText().toString().trim();
                            rs.d.a = strTrim2;
                            TextView textView4 = this.d;
                            textView4.setEnabled(false);
                            new Thread(new dt(vtVar3, strTrim2, textView4, 2), "exp-export-lut").start();
                            break;
                    }
                }
            });
            TextView textViewH3 = h(r7.c("exp_reset_all"), -13882322, -47814);
            textViewH3.setOnClickListener(new gt(this, 4));
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, e(40.0f), 1.0f);
            layoutParams7.rightMargin = e(6.0f);
            linearLayout6.addView(textViewH2, layoutParams7);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, e(40.0f), 1.0f);
            layoutParams8.leftMargin = e(6.0f);
            linearLayout6.addView(textViewH3, layoutParams8);
            linearLayoutM5.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
            vtVar = this;
        } else {
            Context context2 = getContext();
            ps psVar = rs.e;
            LinearLayout linearLayoutM6 = m(linearLayout);
            LinearLayout linearLayout7 = new LinearLayout(context2);
            linearLayout7.setOrientation(0);
            linearLayout7.setGravity(16);
            linearLayout7.setPadding(e(16.0f), e(14.0f), e(14.0f), e(14.0f));
            LinearLayout linearLayout8 = new LinearLayout(context2);
            linearLayout8.setOrientation(1);
            TextView textView3 = new TextView(context2);
            textView3.setText(r7.c("exp_isp_enable_title"));
            textView3.setTextColor(-1);
            textView3.setTextSize(15.5f);
            textView3.setTypeface(ad0.m(600));
            linearLayout8.addView(textView3);
            TextView textView4 = new TextView(context2);
            textView4.setText(r7.c("exp_isp_enable_sub"));
            textView4.setTextColor(-7434605);
            textView4.setTextSize(12.0f);
            textView4.setTypeface(ad0.m(400));
            linearLayout8.addView(textView4);
            linearLayout7.addView(linearLayout8, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView5 = new TextView(context2);
            textView5.setTextSize(12.5f);
            textView5.setTypeface(ad0.m(700));
            textView5.setGravity(17);
            textView5.setPadding(e(14.0f), e(7.0f), e(14.0f), e(7.0f));
            linearLayout7.addView(textView5);
            linearLayoutM6.addView(linearLayout7);
            LinearLayout linearLayout9 = new LinearLayout(context2);
            linearLayout9.setOrientation(1);
            y1 y1Var = new y1(this, textView5, linearLayout9);
            linearLayout7.setOnClickListener(new hc(this, y1Var));
            y1Var.run();
            linearLayout.addView(linearLayout9, new LinearLayout.LayoutParams(-1, -2));
            c(linearLayout9, r7.c("exp_isp_presets"));
            HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(context2);
            horizontalScrollView2.setHorizontalScrollBarEnabled(false);
            LinearLayout linearLayout10 = new LinearLayout(context2);
            linearLayout10.setOrientation(0);
            String[] strArr4 = {r7.c("exp_isp_p_default"), r7.c("exp_isp_p_film"), r7.c("exp_isp_p_crisp"), r7.c("exp_isp_p_lowlight"), r7.c("exp_isp_p_hdr")};
            int i30 = 0;
            for (int i31 = 5; i30 < i31; i31 = 5) {
                TextView textViewF4 = f(strArr4[i30], -285212673);
                textViewF4.setOnClickListener(new ft(this, i30, 0));
                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams9.rightMargin = e(8.0f);
                linearLayout10.addView(textViewF4, layoutParams9);
                i30++;
            }
            horizontalScrollView2.addView(linearLayout10);
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams10.bottomMargin = e(12.0f);
            linearLayout9.addView(horizontalScrollView2, layoutParams10);
            c(linearLayout9, r7.c("exp_isp_curve_sec"));
            LinearLayout linearLayoutM7 = m(linearLayout9);
            this.w = new tt(context2);
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, e(130.0f));
            layoutParams11.setMargins(e(12.0f), e(12.0f), e(12.0f), e(12.0f));
            linearLayoutM7.addView(this.w, layoutParams11);
            Runnable htVar = new ht(this, 0);
            final w1 w1Var = new w1(this, y1Var);
            c(linearLayout9, r7.c("exp_isp_detail_sec"));
            LinearLayout linearLayoutM8 = m(linearLayout9);
            final int i32 = 9;
            a(linearLayoutM8, r7.c("exp_isp_sharp"), psVar.b, 0.4f, 2.0f, 1.0f, -16087809, true, new ch(14), new qt(w1Var, i32) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i32;
                    switch (i32) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i33 = 10;
            a(linearLayoutM8, r7.c("exp_isp_clarity"), psVar.c, 0.4f, 2.0f, 1.0f, -16087809, true, new ch(15), new qt(w1Var, i33) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i33;
                    switch (i33) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i34 = 11;
            a(linearLayoutM8, r7.c("exp_isp_denoise"), psVar.i, 0.25f, 1.9f, 1.0f, -13318311, false, new ch(16), new qt(w1Var, i34) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i34;
                    switch (i34) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            c(linearLayout9, r7.c("exp_isp_tone_sec"));
            LinearLayout linearLayoutM9 = m(linearLayout9);
            final int i35 = 12;
            a(linearLayoutM9, r7.c("exp_isp_shadow"), psVar.g, 0.4f, 1.8f, 1.0f, -10742, true, new ot(0), new qt(w1Var, i35) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i35;
                    switch (i35) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i36 = 0;
            a(linearLayoutM9, r7.c("exp_isp_highlight"), psVar.h, 0.55f, 1.75f, 1.0f, -10742, true, new ch(5), new qt(w1Var, i36) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i36;
                    switch (i36) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i37 = 1;
            a(linearLayoutM9, r7.c("exp_contrast"), psVar.d, 0.55f, 1.65f, 1.0f, -16087809, true, new ch(6), new qt(w1Var, i37) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i37;
                    switch (i37) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i38 = 2;
            a(linearLayoutM9, r7.c("exp_isp_dehaze"), psVar.j, 0.0f, 0.3f, 0.0f, -7434605, false, new ch(7), new qt(w1Var, i38) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i38;
                    switch (i38) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            c(linearLayout9, r7.c("exp_isp_color_sec"));
            LinearLayout linearLayoutM10 = m(linearLayout9);
            final int i39 = 3;
            vt vtVar2 = this;
            a(linearLayoutM10, r7.c("exp_saturation"), psVar.e, 0.5f, 1.6f, 1.0f, -16087809, true, new ch(8), new qt(w1Var, i39) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i39;
                    switch (i39) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i40 = 4;
            a(linearLayoutM10, r7.c("exp_vibrance"), psVar.f, 0.0f, 1.8f, 1.0f, -16087809, true, new ch(9), new qt(w1Var, i40) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i40;
                    switch (i40) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i41 = 5;
            a(linearLayoutM10, r7.c("exp_temperature"), psVar.k, -0.18f, 0.18f, 0.0f, -10742, true, new ch(10), new qt(w1Var, i41) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i41;
                    switch (i41) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i42 = 6;
            a(linearLayoutM10, r7.c("exp_tint"), psVar.l, -0.14f, 0.14f, 0.0f, -4236558, true, new ch(11), new qt(w1Var, i42) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i42;
                    switch (i42) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i43 = 7;
            a(linearLayoutM10, r7.c("exp_isp_vignette"), psVar.m, 0.0f, 0.45f, 0.0f, -7434605, true, new ch(12), new qt(w1Var, i43) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i43;
                    switch (i43) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            final int i44 = 8;
            a(linearLayoutM10, r7.c("exp_isp_jpgq"), psVar.n, 85.0f, 100.0f, 95.0f, -13318311, false, new ch(13), new qt(w1Var, i44) { // from class: et
                public final /* synthetic */ int a;
                public final /* synthetic */ w1 b;

                {
                    this.a = i44;
                    switch (i44) {
                        case 1:
                            float[] fArr2 = rs.a;
                            this.b = w1Var;
                            break;
                        case 2:
                            float[] fArr3 = rs.a;
                            this.b = w1Var;
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            float[] fArr4 = rs.a;
                            this.b = w1Var;
                            break;
                        case 4:
                            float[] fArr5 = rs.a;
                            this.b = w1Var;
                            break;
                        case 5:
                            float[] fArr6 = rs.a;
                            this.b = w1Var;
                            break;
                        case 6:
                            float[] fArr7 = rs.a;
                            this.b = w1Var;
                            break;
                        case 7:
                            float[] fArr8 = rs.a;
                            this.b = w1Var;
                            break;
                        case 8:
                            float[] fArr9 = rs.a;
                            this.b = w1Var;
                            break;
                        case 9:
                            float[] fArr10 = rs.a;
                            this.b = w1Var;
                            break;
                        case 10:
                            float[] fArr11 = rs.a;
                            this.b = w1Var;
                            break;
                        case 11:
                            float[] fArr12 = rs.a;
                            this.b = w1Var;
                            break;
                        case 12:
                            float[] fArr13 = rs.a;
                            this.b = w1Var;
                            break;
                        default:
                            float[] fArr14 = rs.a;
                            this.b = w1Var;
                            break;
                    }
                }

                @Override // defpackage.qt
                public final void a(float f4) {
                    switch (this.a) {
                        case 0:
                            rs.e.h = f4;
                            this.b.run();
                            break;
                        case 1:
                            rs.e.d = f4;
                            this.b.run();
                            break;
                        case 2:
                            rs.e.j = f4;
                            this.b.run();
                            break;
                        case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                            rs.e.e = f4;
                            this.b.run();
                            break;
                        case 4:
                            rs.e.f = f4;
                            this.b.run();
                            break;
                        case 5:
                            rs.e.k = f4;
                            this.b.run();
                            break;
                        case 6:
                            rs.e.l = f4;
                            this.b.run();
                            break;
                        case 7:
                            rs.e.m = f4;
                            this.b.run();
                            break;
                        case 8:
                            rs.e.n = Math.round(f4);
                            this.b.run();
                            break;
                        case 9:
                            rs.e.b = f4;
                            this.b.run();
                            break;
                        case 10:
                            rs.e.c = f4;
                            this.b.run();
                            break;
                        case 11:
                            rs.e.i = f4;
                            this.b.run();
                            break;
                        default:
                            rs.e.g = f4;
                            this.b.run();
                            break;
                    }
                }
            }, htVar);
            View viewH = vtVar2.h(r7.c("exp_reset_isp"), -13882322, -47814);
            viewH.setOnClickListener(new gt(vtVar2, 0));
            LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, vtVar2.e(42.0f));
            layoutParams12.topMargin = vtVar2.e(4.0f);
            linearLayout9.addView(viewH, layoutParams12);
            vtVar = vtVar2;
        }
        vtVar.g.scrollTo(0, 0);
    }

    public final void k() {
        Bitmap bitmap;
        if (!this.q || (bitmap = this.o) == null) {
            bitmap = this.n;
        }
        boolean z = this.r;
        ImageView imageView = this.i;
        TextView textView = this.j;
        if (z) {
            imageView.setImageBitmap(bitmap);
            textView.setText(r7.c("exp_preview_before"));
            textView.setTextColor(-1);
            return;
        }
        imageView.setImageBitmap(this.p);
        if (this.s == 0) {
            textView.setText(r7.c("exp_preview_lut"));
            textView.setTextColor(-10742);
        } else {
            ps psVar = rs.e;
            textView.setText(r7.c(psVar.a ? "exp_preview_isp_on" : "exp_preview_isp_off"));
            textView.setTextColor(psVar.a ? -13318311 : -855638017);
        }
    }

    public final void l() {
        if (this.v) {
            return;
        }
        this.v = true;
        this.e.post(new ht(this, 19));
    }

    public final LinearLayout m(LinearLayout linearLayout) {
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(e(18.0f));
        gradientDrawable.setColor(-14935010);
        gradientDrawable.setStroke(1, 452984831);
        linearLayout2.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = e(14.0f);
        linearLayout.addView(linearLayout2, layoutParams);
        return linearLayout2;
    }

    public final void n(TextView textView, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(e(9.5f));
        gradientDrawable.setColor(z ? -16087809 : 0);
        textView.setBackground(gradientDrawable);
        textView.setTextColor(z ? -1 : -1191182337);
    }

    public final void o() {
        this.k.setText(r7.c((!this.q || this.o == null) ? "exp_src_chart" : "exp_src_photo"));
    }

    public final void p() {
        n(this.l, this.s == 0);
        n(this.m, this.s == 1);
    }
}
