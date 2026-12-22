package com.ellioxf.smoothcam;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a20;
import defpackage.ad0;
import defpackage.cp0;
import defpackage.dp0;
import defpackage.ep0;
import defpackage.hp0;
import defpackage.kc;
import defpackage.mh0;
import defpackage.ob;
import defpackage.p7;
import defpackage.r7;
import defpackage.to0;
import defpackage.w1;
import defpackage.xo0;
import defpackage.yn;
import defpackage.yo0;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final MainActivity a;
    public final FrameLayout b;
    public final mh0 c;
    public final boolean d;
    public final int e;
    public final int f;
    public FrameLayout h;
    public LinearLayout i;
    public LinearLayout j;
    public LinearLayout k;
    public kc l;
    public TextView p;
    public hp0 q;
    public LinearLayout r;
    public LinearLayout s;
    public LinearLayout t;
    public TextView u;
    public LinearLayout v;
    public LinearLayout w;
    public final Handler g = new Handler(Looper.getMainLooper());
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public final View[] x = new View[3];

    public b(MainActivity mainActivity, FrameLayout frameLayout, boolean z, int i, int i2, mh0 mh0Var) {
        this.a = mainActivity;
        this.b = frameLayout;
        this.d = z;
        this.e = i > 0 ? ad0.f(mainActivity, 20.0f) + i : ad0.f(mainActivity, 44.0f);
        this.f = i2 > 0 ? ad0.f(mainActivity, 16.0f) + i2 : ad0.f(mainActivity, 28.0f);
        this.c = mh0Var;
    }

    public static void c(LinearLayout linearLayout, LinearLayout linearLayout2, Runnable runnable) {
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setVisibility(0);
        linearLayout.animate().alpha(0.0f).setDuration(240L).withEndAction(new yo0(linearLayout, 0)).start();
        linearLayout2.animate().alpha(1.0f).setStartDelay(120L).setDuration(280L).withStartAction(runnable).start();
    }

    public static FrameLayout.LayoutParams j() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void a(LinearLayout linearLayout, String str, String str2, boolean z) {
        MainActivity mainActivity = this.a;
        LinearLayout linearLayout2 = new LinearLayout(mainActivity);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(0, ad0.f(mainActivity, 12.0f), 0, ad0.f(mainActivity, 12.0f));
        View view = new View(mainActivity);
        view.setBackgroundColor(-14474458);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, ad0.f(mainActivity, 0.75f))));
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextColor(-7434605);
        textView.setTextSize(12.0f);
        textView.setTypeface(ad0.m(400));
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(mainActivity);
        textView2.setText(str2);
        textView2.setTextColor(-855309);
        textView2.setTextSize(13.5f);
        textView2.setLineSpacing(ad0.f(mainActivity, 2.0f), 1.0f);
        textView2.setTypeface(ad0.m(400));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ad0.f(mainActivity, 4.0f);
        linearLayout2.addView(textView2, layoutParams);
        linearLayout.addView(linearLayout2);
        if (z) {
            View view2 = new View(mainActivity);
            view2.setBackgroundColor(-14474458);
            linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, Math.max(1, ad0.f(mainActivity, 0.75f))));
        }
    }

    public final LinearLayout b() {
        MainActivity mainActivity = this.a;
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ad0.f(mainActivity, 26.0f), this.e, ad0.f(mainActivity, 26.0f), this.f);
        TextView textViewI = i();
        linearLayout.addView(textViewI);
        LinearLayout linearLayout2 = new LinearLayout(mainActivity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        a20 a20Var = new a20(mainActivity);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ad0.f(mainActivity, 96.0f), ad0.f(mainActivity, 96.0f));
        layoutParams.bottomMargin = ad0.f(mainActivity, 24.0f);
        linearLayout2.addView(a20Var, layoutParams);
        FrameLayout frameLayout = new FrameLayout(mainActivity);
        TextView textView = new TextView(mainActivity);
        textView.setText(r7.c("onb_step_cpu"));
        textView.setTextColor(-7434605);
        textView.setTextSize(15.0f);
        textView.setTypeface(ad0.m(400));
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout3 = new LinearLayout(mainActivity);
        linearLayout3.setOrientation(1);
        linearLayout3.setAlpha(0.0f);
        linearLayout3.setVisibility(4);
        TextView textView2 = new TextView(mainActivity);
        textView2.setText(r7.c("onb_ready_title"));
        textView2.setTextColor(-855309);
        textView2.setTextSize(34.0f);
        textView2.setLineSpacing(0.0f, 1.08f);
        textView2.setTypeface(ad0.m(700));
        linearLayout3.addView(textView2);
        TextView textView3 = new TextView(mainActivity);
        textView3.setText("-");
        textView3.setTextColor(-7434605);
        textView3.setTextSize(14.5f);
        textView3.setTypeface(ad0.m(400));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = ad0.f(mainActivity, 10.0f);
        linearLayout3.addView(textView3, layoutParams2);
        frameLayout.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = ad0.f(mainActivity, 22.0f);
        linearLayout2.addView(frameLayout, layoutParams3);
        LinearLayout linearLayout4 = new LinearLayout(mainActivity);
        linearLayout4.setOrientation(1);
        TextView[] textViewArr = new TextView[3];
        View[] viewArr = {h(OnboardingOverlay$IconKind.g, textViewArr, 0), h(OnboardingOverlay$IconKind.h, textViewArr, 1), h(OnboardingOverlay$IconKind.i, textViewArr, 2)};
        int i = 0;
        for (int i2 = 3; i < i2; i2 = 3) {
            View view = viewArr[i];
            view.setAlpha(0.0f);
            view.setVisibility(4);
            linearLayout4.addView(view);
            i++;
        }
        View view2 = new View(mainActivity);
        view2.setBackgroundColor(-14737630);
        view2.setAlpha(0.0f);
        linearLayout4.addView(view2, new LinearLayout.LayoutParams(-1, Math.max(1, ad0.f(mainActivity, 0.75f))));
        linearLayout2.addView(linearLayout4);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout5 = new LinearLayout(mainActivity);
        linearLayout5.setOrientation(1);
        linearLayout5.setGravity(1);
        linearLayout5.setAlpha(0.0f);
        linearLayout5.setVisibility(4);
        TextView textView4 = new TextView(mainActivity);
        textView4.setText("</>\u2002" + r7.c("onb_tech_details"));
        textView4.setTextColor(-4934471);
        textView4.setTextSize(13.0f);
        textView4.setTypeface(ad0.m(500));
        textView4.setGravity(17);
        GradientDrawable gradientDrawableJ = z1.j(textView4, ad0.f(mainActivity, 18.0f), 0, ad0.f(mainActivity, 18.0f), 0);
        gradientDrawableJ.setColor(0);
        gradientDrawableJ.setStroke(ad0.f(mainActivity, 1.0f), -14013907);
        gradientDrawableJ.setCornerRadius(ad0.f(mainActivity, 22.0f));
        textView4.setBackground(gradientDrawableJ);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, ad0.f(mainActivity, 42.0f));
        layoutParams4.bottomMargin = ad0.f(mainActivity, 12.0f);
        linearLayout5.addView(textView4, layoutParams4);
        TextView textViewF = f(true, r7.c(this.d ? "onb_start_shooting" : "onb_back_camera"));
        linearLayout5.addView(textViewF, new LinearLayout.LayoutParams(-1, ad0.f(mainActivity, 54.0f)));
        TextView textView5 = new TextView(mainActivity);
        textView5.setText("Smooth Camera · Crafted by EllioWz & AmiaXf");
        textView5.setTextColor(-9539981);
        textView5.setTextSize(11.5f);
        textView5.setTypeface(ad0.m(500));
        textView5.setGravity(17);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = ad0.f(mainActivity, 10.0f);
        linearLayout5.addView(textView5, layoutParams5);
        linearLayout.addView(linearLayout5);
        linearLayout.setTag(new dp0(textViewI, a20Var, textView, linearLayout3, textView3, viewArr, view2, textViewArr, linearLayout5, textView4, textViewF));
        return linearLayout;
    }

    public final void d(View view, long j, long j2) {
        view.setAlpha(0.0f);
        view.setTranslationY(ad0.f(this.a, 12.0f));
        view.animate().alpha(1.0f).translationY(0.0f).setStartDelay(j).setDuration(j2).setInterpolator(new DecelerateInterpolator(1.6f)).start();
    }

    public final boolean e() {
        int i = Build.VERSION.SDK_INT;
        MainActivity mainActivity = this.a;
        if (i < 33) {
            return mainActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0 || mainActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
        }
        if (mainActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || mainActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) {
            return true;
        }
        return i >= 34 && mainActivity.checkSelfPermission("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0;
    }

    public final TextView f(boolean z, String str) {
        MainActivity mainActivity = this.a;
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextColor(z ? -16053492 : -9737360);
        textView.setTextSize(16.0f);
        textView.setTypeface(ad0.m(600));
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(z ? -10742 : -14737630);
        gradientDrawable.setCornerRadius(ad0.f(mainActivity, 28.0f));
        textView.setBackground(gradientDrawable);
        textView.setEnabled(z);
        return textView;
    }

    public final LinearLayout g(int i, OnboardingOverlay$IconKind onboardingOverlay$IconKind, String str, String str2, TextView[] textViewArr, cp0[] cp0VarArr, View.OnClickListener onClickListener) {
        MainActivity mainActivity = this.a;
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        View view = new View(mainActivity);
        view.setBackgroundColor(-14737630);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, ad0.f(mainActivity, 0.75f))));
        LinearLayout linearLayout2 = new LinearLayout(mainActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, ad0.f(mainActivity, 14.0f), 0, ad0.f(mainActivity, 14.0f));
        a aVar = new a(mainActivity, onboardingOverlay$IconKind);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ad0.f(mainActivity, 22.0f), ad0.f(mainActivity, 22.0f));
        layoutParams.rightMargin = ad0.f(mainActivity, 16.0f);
        linearLayout2.addView(aVar, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(mainActivity);
        linearLayout3.setOrientation(1);
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextColor(-855309);
        textView.setTextSize(16.0f);
        textView.setTypeface(ad0.m(500));
        linearLayout3.addView(textView);
        TextView textView2 = new TextView(mainActivity);
        textView2.setText(str2);
        textView2.setTextColor(-7434605);
        textView2.setTextSize(13.0f);
        textView2.setTypeface(ad0.m(400));
        linearLayout3.addView(textView2);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(mainActivity);
        textView3.setText(r7.c("onb_perm_allow"));
        textView3.setTextColor(-855309);
        textView3.setTextSize(13.0f);
        textView3.setTypeface(ad0.m(500));
        textView3.setGravity(17);
        GradientDrawable gradientDrawableJ = z1.j(textView3, ad0.f(mainActivity, 18.0f), 0, ad0.f(mainActivity, 18.0f), 0);
        gradientDrawableJ.setColor(0);
        gradientDrawableJ.setStroke(ad0.f(mainActivity, 1.0f), -14013907);
        gradientDrawableJ.setCornerRadius(ad0.f(mainActivity, 22.0f));
        textView3.setBackground(gradientDrawableJ);
        textView3.setOnClickListener(onClickListener);
        linearLayout2.addView(textView3, new LinearLayout.LayoutParams(-2, ad0.f(mainActivity, 40.0f)));
        cp0 cp0Var = new cp0(mainActivity);
        cp0Var.setVisibility(8);
        linearLayout2.addView(cp0Var, new LinearLayout.LayoutParams(ad0.f(mainActivity, 38.0f), ad0.f(mainActivity, 38.0f)));
        textViewArr[i] = textView3;
        cp0VarArr[i] = cp0Var;
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }

    public final LinearLayout h(OnboardingOverlay$IconKind onboardingOverlay$IconKind, TextView[] textViewArr, int i) {
        MainActivity mainActivity = this.a;
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        View view = new View(mainActivity);
        view.setBackgroundColor(-14737630);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, ad0.f(mainActivity, 0.75f))));
        LinearLayout linearLayout2 = new LinearLayout(mainActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, ad0.f(mainActivity, 16.0f), 0, ad0.f(mainActivity, 16.0f));
        a aVar = new a(mainActivity, onboardingOverlay$IconKind);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ad0.f(mainActivity, 22.0f), ad0.f(mainActivity, 22.0f));
        layoutParams.rightMargin = ad0.f(mainActivity, 16.0f);
        linearLayout2.addView(aVar, layoutParams);
        TextView textView = new TextView(mainActivity);
        textView.setTextColor(-855309);
        textView.setTextSize(15.5f);
        textView.setTypeface(ad0.m(500));
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        textViewArr[i] = textView;
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }

    public final TextView i() {
        MainActivity mainActivity = this.a;
        TextView textView = new TextView(mainActivity);
        textView.setText("Smooth Camera");
        textView.setTextColor(-855309);
        textView.setTextSize(21.0f);
        textView.setGravity(17);
        textView.setTypeface(ad0.m(600));
        textView.setPadding(0, ad0.f(mainActivity, 12.0f), 0, ad0.f(mainActivity, 8.0f));
        return textView;
    }

    public final void k() {
        MainActivity mainActivity = this.a;
        try {
            mainActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", mainActivity.getPackageName(), null)));
        } catch (Exception unused) {
        }
    }

    public final void l(int i) {
        MainActivity mainActivity = this.a;
        if (i == 0) {
            if (this.m && !mainActivity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                k();
                return;
            } else {
                this.m = true;
                mainActivity.requestPermissions(new String[]{"android.permission.CAMERA"}, 101);
                return;
            }
        }
        if (i == 1) {
            if (this.n && !mainActivity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                k();
                return;
            } else {
                this.n = true;
                mainActivity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 102);
                return;
            }
        }
        String[] strArr = Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"} : new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        if (this.o && !mainActivity.shouldShowRequestPermissionRationale(strArr[0])) {
            k();
        } else {
            this.o = true;
            mainActivity.requestPermissions(strArr, 103);
        }
    }

    public final void m() {
        int i = 0;
        dp0 dp0Var = (dp0) this.k.getTag();
        d(dp0Var.a, 40L, 600L);
        long j = this.d ? 1150L : 520L;
        long j2 = j * 5;
        String[] strArr = {r7.c("onb_step_cpu"), r7.c("onb_step_lens"), r7.c("onb_step_gpu"), r7.c("onb_step_gyro"), r7.c("onb_step_stab")};
        yn[] ynVarArr = {null};
        boolean[] zArr = {false};
        ob obVar = new ob(this, zArr, ynVarArr, dp0Var, 5);
        a20 a20Var = dp0Var.b;
        ValueAnimator valueAnimator = (ValueAnimator) a20Var.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        a20Var.k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j2);
        ((ValueAnimator) a20Var.k).setInterpolator(new LinearInterpolator());
        ((ValueAnimator) a20Var.k).addUpdateListener(new ep0(a20Var, 0));
        ((ValueAnimator) a20Var.k).start();
        int i2 = 0;
        while (true) {
            Handler handler = this.g;
            if (i2 >= 5) {
                handler.postDelayed(new to0(i, zArr, obVar), j2);
                p7 p7Var = new p7();
                p7Var.c = this;
                p7Var.a = ynVarArr;
                p7Var.b = obVar;
                new Thread(new w1(6, this.a.getApplicationContext(), p7Var), "device-inspector").start();
                return;
            }
            handler.postDelayed(new xo0(this, dp0Var, i2, strArr), ((long) i2) * j);
            i2++;
        }
    }
}
