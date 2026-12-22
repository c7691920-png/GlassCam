package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CaptureResult;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.CamIconView;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import com.ellioxf.smoothcam.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes.dex */
public final class ad extends FrameLayout {
    public final mh0 d;
    public final LinearLayout e;
    public final TextView f;
    public final LinearLayout g;
    public final ScrollView h;
    public final HashMap i;
    public final HashMap j;
    public final ArrayList k;
    public wc l;
    public int m;
    public int n;
    public int o;

    public ad(MainActivity mainActivity, mh0 mh0Var) {
        super(mainActivity);
        this.i = new HashMap();
        this.j = new HashMap();
        this.k = new ArrayList();
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.d = mh0Var;
        setBackgroundColor(-16777216);
        setClickable(true);
        setFocusable(true);
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(mainActivity);
        this.e = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setBackgroundColor(-16777216);
        FrameLayout frameLayout = new FrameLayout(mainActivity);
        FrameLayout frameLayout2 = new FrameLayout(mainActivity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-14935010);
        gradientDrawable.setStroke(Math.max(1, u(0.75f)), 587202559);
        frameLayout2.setBackground(gradientDrawable);
        CamIconView camIconView = new CamIconView(mainActivity, 14);
        camIconView.setIconColor(-1);
        frameLayout2.addView(camIconView, new FrameLayout.LayoutParams(u(22.0f), u(22.0f), 17));
        frameLayout2.setOnClickListener(new hc(0, this, mh0Var));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(u(40.0f), u(40.0f), 8388627));
        TextView textView = new TextView(mainActivity);
        this.f = textView;
        textView.setText(r7.c("ios_settings_title"));
        textView.setTextColor(-1);
        textView.setTextSize(17.5f);
        textView.setTypeface(ad0.m(700));
        textView.setGravity(17);
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        linearLayout2.addView(frameLayout, new LinearLayout.LayoutParams(-1, u(52.0f)));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        View view = new View(mainActivity);
        view.setBackgroundColor(419430399);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f))));
        ScrollView scrollView = new ScrollView(mainActivity);
        this.h = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(0);
        LinearLayout linearLayout3 = new LinearLayout(mainActivity);
        this.g = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setClipChildren(false);
        linearLayout3.setClipToPadding(false);
        scrollView.setClipChildren(false);
        scrollView.setClipToPadding(false);
        scrollView.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        l(0, 0);
    }

    public static String v(int i) {
        String strC;
        if (i <= 25) {
            strC = r7.c("set_haptic_lvl_ultrasoft");
        } else if (i <= 45) {
            strC = r7.c("set_haptic_lvl_soft");
        } else if (i <= 70) {
            strC = r7.c("set_haptic_lvl_balanced");
        } else {
            strC = i <= 88 ? r7.c("set_haptic_lvl_crisp") : r7.c("set_haptic_lvl_strong");
        }
        return i + "% · " + strC;
    }

    public static String w(yc ycVar) {
        String str = ycVar.a;
        if ("720p".equals(str)) {
            str = "720p HD";
        } else if ("1080p".equals(str)) {
            str = "1080p HD";
        } else if ("8K".equals(str)) {
            str = "8K UHD";
        }
        String str2 = String.format(Locale.US, r7.c("set_rec_fmt_at"), str, Integer.valueOf(ycVar.b));
        return ycVar.c ? str2.concat(" (PAL)") : str2;
    }

    public static String y(int i) {
        if (i <= 15) {
            return s61.d("Minimal crop", "Crop minimal");
        }
        return i >= 85 ? s61.d("Max stability", "Stabil maksimal") : s61.d("Balanced", "Seimbang");
    }

    public static String z(int i) {
        String str;
        String str2;
        String strD;
        if (i < 80) {
            strD = s61.d("Light", "Ringan");
        } else {
            if (i <= 120) {
                str = "Balanced";
                str2 = "Seimbang";
            } else {
                str = "Strong";
                str2 = "Kuat";
            }
            strD = s61.d(str, str2);
        }
        return i + "% · " + strD;
    }

    public final LinearLayout A() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-14935010);
        gradientDrawable.setCornerRadius(u(24.0f));
        gradientDrawable.setStroke(Math.max(1, u(0.5f)), 385875967);
        linearLayout.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout2 = this.g;
        layoutParams.topMargin = linearLayout2.getChildCount() == 0 ? u(6.0f) : 0;
        layoutParams.bottomMargin = u(8.0f);
        linearLayout2.addView(linearLayout, layoutParams);
        return linearLayout;
    }

    public final void B(TextView textView, String str) {
        textView.setText(str);
        textView.setTextColor(-285212673);
        textView.setTextSize(13.0f);
        textView.setTypeface(ad0.m(600));
        textView.setGravity(17);
        GradientDrawable gradientDrawableJ = z1.j(textView, u(12.0f), u(9.0f), u(12.0f), u(9.0f));
        gradientDrawableJ.setCornerRadius(u(14.0f));
        gradientDrawableJ.setColor(-13882322);
        gradientDrawableJ.setStroke(1, 587202559);
        textView.setBackground(gradientDrawableJ);
    }

    public final void C(String str, boolean z, boolean z2, String str2) {
        TextView textView;
        vc vcVar = (vc) this.i.get(str);
        if (vcVar == null) {
            return;
        }
        boolean z3 = z && z2;
        uc ucVar = vcVar.a;
        if (ucVar.d != z3) {
            ucVar.b(z3, true);
        }
        if (str2 == null || (textView = vcVar.b) == null) {
            return;
        }
        textView.setText(str2);
    }

    public final void D(wc wcVar) {
        String strC;
        wc wcVar2;
        boolean z = (this.m != 1 || (wcVar2 = this.l) == null || (wcVar2.t == wcVar.t && wcVar2.y.size() == wcVar.y.size())) ? false : true;
        this.l = wcVar;
        int i = this.m;
        if (i == 1) {
            if (z) {
                q();
                return;
            }
            for (zc zcVar : this.k) {
                zcVar.c.setVisibility((zcVar.a.equals(wcVar.q) && zcVar.b == wcVar.r) ? 0 : 4);
            }
            C("rec_show_pal", wcVar.s, true, null);
            C("rec_open_gate", wcVar.t, true, "4:3 FULL");
            return;
        }
        if (i == 2) {
            p();
            return;
        }
        if (i == 3 || i == 4 || i == 5) {
            return;
        }
        if (this.i.isEmpty()) {
            o();
            return;
        }
        C("haptic_enabled", wcVar.F, true, null);
        TextView textView = (TextView) this.j.get("lang");
        if (textView != null && wcVar.z != null) {
            textView.setText(wcVar.z + "  ›");
        }
        C("ten_bit_photo", wcVar.a, true, null);
        C("heif_image", wcVar.b, true, null);
        C("raw_image", wcVar.c, wcVar.e0, null);
        C("ultra_hdr_image", wcVar.d, wcVar.f0, null);
        boolean z2 = wcVar.f;
        String str = wcVar.g;
        C("full_resolution", z2, true, (str == null || str.isEmpty()) ? "MAX" : wcVar.g);
        boolean z3 = wcVar.e;
        if (!wcVar.g0) {
            strC = r7.c("set_badge_fallback");
        } else if (z3) {
            strC = "BINNED";
        } else {
            strC = wcVar.g;
            if (strC == null) {
                strC = "FULL RES";
            }
        }
        C("pixel_binning", z3, true, strC);
        C("rec_open_gate", wcVar.t, true, "4:3 FULL");
        C("hevc_video", wcVar.i, true, null);
        C("hdr_video", wcVar.j, wcVar.i0, null);
        C("ois_enabled", wcVar.k, wcVar.j0, null);
        C("comp_grid", wcVar.l, true, null);
        C("comp_level", wcVar.m, true, null);
        C("comp_mirror_front", wcVar.n, true, null);
        C("cap_smart_hdr", wcVar.o, true, null);
        C("feat_scan_qr", wcVar.J, true, null);
        C("feat_detected_text", wcVar.K, true, null);
        C("feat_lens_correction", wcVar.N, true, null);
        C("feat_macro_control", wcVar.O, true, null);
        C("feat_post_video_stab", wcVar.P, true, null);
        C("pres_camera_mode", wcVar.Q, true, null);
        C("pres_creative_controls", wcVar.R, true, null);
        C("pres_depth_control", wcVar.S, true, null);
        C("pres_exposure_adjustment", wcVar.T, true, null);
    }

    public final void a(String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(-7434605);
        textView.setTextSize(12.2f);
        textView.setTypeface(ad0.m(400));
        textView.setLineSpacing(u(2.0f), 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = u(14.0f);
        layoutParams.rightMargin = u(14.0f);
        layoutParams.topMargin = u(2.0f);
        layoutParams.bottomMargin = u(14.0f);
        this.g.addView(textView, layoutParams);
    }

    public final void b(LinearLayout linearLayout, String str, String str2, int i, boolean z) {
        Context context = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setMinimumHeight(u(42.0f));
        linearLayout2.setPadding(u(18.0f), u(8.0f), u(16.0f), u(8.0f));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setTypeface(ad0.m(500));
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(context);
        textView2.setText(str2);
        textView2.setTextColor(i);
        textView2.setTextSize(12.5f);
        textView2.setTypeface(ad0.m(600));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        if (z) {
            View view = new View(context);
            view.setBackgroundColor(385875967);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f)));
            layoutParams.leftMargin = u(18.0f);
            linearLayout.addView(view, layoutParams);
        }
    }

    public final TextView c(LinearLayout linearLayout, String str, String str2, boolean z, Runnable runnable) {
        Context context = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setMinimumHeight(u(52.0f));
        linearLayout2.setPadding(u(18.0f), u(11.0f), u(16.0f), u(11.0f));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(15.5f);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ad0.m(500));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.rightMargin = u(10.0f);
        linearLayout2.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        if (str2 == null) {
            str2 = "";
        }
        textView2.setText(str2.concat("  ›"));
        textView2.setTextColor(-7434605);
        textView2.setTextSize(14.5f);
        textView2.setSingleLine(true);
        textView2.setTypeface(ad0.m(400));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.setOnClickListener(new gc(0, runnable));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        if (z) {
            View view = new View(context);
            view.setBackgroundColor(385875967);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f)));
            layoutParams2.leftMargin = u(18.0f);
            linearLayout.addView(view, layoutParams2);
        }
        return textView2;
    }

    public final void d(LinearLayout linearLayout, String str, String str2, boolean z, boolean z2, String str3, boolean z3, xc xcVar) {
        Context context = getContext();
        View viewT = t(context, str, str2, z, z2, str3, xcVar);
        viewT.setPadding(u(18.0f), u(11.0f), u(16.0f), u(11.0f));
        linearLayout.addView(viewT, new LinearLayout.LayoutParams(-1, -2));
        if (z3) {
            View view = new View(context);
            view.setBackgroundColor(385875967);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f)));
            layoutParams.leftMargin = u(18.0f);
            linearLayout.addView(view, layoutParams);
        }
    }

    public final void e(LinearLayout linearLayout, String str, String[] strArr, int i, cc ccVar) {
        Context context = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setMinimumHeight(u(52.0f));
        linearLayout2.setPadding(u(18.0f), u(9.0f), u(14.0f), u(9.0f));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(15.2f);
        boolean z = true;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ad0.m(500));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.rightMargin = u(8.0f);
        linearLayout2.addView(textView, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(u(2.5f), u(2.5f), u(2.5f), u(2.5f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(u(16.0f));
        gradientDrawable.setColor(-13882322);
        linearLayout3.setBackground(gradientDrawable);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < strArr.length) {
            TextView textView2 = new TextView(context);
            textView2.setText(strArr[i2]);
            textView2.setTextSize(12.2f);
            textView2.setSingleLine(z);
            textView2.setTypeface(ad0.m(600));
            textView2.setGravity(17);
            textView2.setPadding(u(11.0f), u(6.0f), u(11.0f), u(6.0f));
            m(textView2, i2 == i ? z : false);
            arrayList.add(textView2);
            LinearLayout linearLayout4 = linearLayout3;
            textView2.setOnClickListener(new fc(this, arrayList, i2, (Object) ccVar, 4));
            linearLayout4.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
            i2++;
            linearLayout3 = linearLayout4;
            arrayList = arrayList;
            z = true;
        }
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        View view = new View(context);
        view.setBackgroundColor(385875967);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f)));
        layoutParams2.leftMargin = u(18.0f);
        linearLayout.addView(view, layoutParams2);
    }

    public final void f(String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(-7434605);
        textView.setTextSize(13.0f);
        textView.setTypeface(ad0.m(500));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = u(14.0f);
        LinearLayout linearLayout = this.g;
        layoutParams.topMargin = u(linearLayout.getChildCount() == 0 ? 6.0f : 16.0f);
        layoutParams.bottomMargin = u(8.0f);
        linearLayout.addView(textView, layoutParams);
    }

    public final void g(LinearLayout linearLayout) {
        View view = new View(getContext());
        view.setBackgroundColor(385875967);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f)));
        layoutParams.leftMargin = u(18.0f);
        linearLayout.addView(view, layoutParams);
    }

    public final void h(LinearLayout linearLayout, String str, String[] strArr, int i, IntConsumer intConsumer, boolean z) {
        Context context = getContext();
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(14.8f);
        textView.setTypeface(ad0.m(500));
        float f = 6.0f;
        textView.setPadding(u(18.0f), u(12.0f), u(16.0f), u(6.0f));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(u(2.5f), u(2.5f), u(2.5f), u(2.5f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(u(16.0f));
        gradientDrawable.setColor(-13882322);
        linearLayout2.setBackground(gradientDrawable);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < strArr.length) {
            TextView textView2 = new TextView(context);
            textView2.setText(strArr[i2]);
            textView2.setTextSize(12.2f);
            textView2.setSingleLine(true);
            textView2.setTypeface(ad0.m(600));
            textView2.setGravity(17);
            textView2.setPadding(u(f), u(8.0f), u(f), u(8.0f));
            m(textView2, i2 == i);
            arrayList.add(textView2);
            textView2.setOnClickListener(new fc(this, arrayList, i2, (Object) intConsumer, 3));
            linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            i2++;
            arrayList = arrayList;
            f = 6.0f;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(u(14.0f), 0, u(14.0f), u(12.0f));
        linearLayout.addView(linearLayout2, layoutParams);
        if (z) {
            g(linearLayout);
        }
    }

    public final void i(LinearLayout linearLayout, String str, int i, String str2, IntFunction intFunction, IntConsumer intConsumer) {
        Context context = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(u(18.0f), u(12.0f), u(16.0f), u(2.0f));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(14.8f);
        textView.setTypeface(ad0.m(500));
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(context);
        textView2.setText(str2);
        textView2.setTextColor(-16087809);
        textView2.setTextSize(13.5f);
        textView2.setTypeface(ad0.m(700));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = new LiquidGlass$LiquidSlider(context);
        liquidGlass$LiquidSlider.setMax(20);
        liquidGlass$LiquidSlider.setProgress(i);
        liquidGlass$LiquidSlider.setAccentColor(-16087809);
        liquidGlass$LiquidSlider.setTrackColors(-12961220, 587202559);
        liquidGlass$LiquidSlider.setOnChangeListener(new rc(textView2, intFunction, intConsumer));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(u(4.0f), 0, u(4.0f), u(4.0f));
        linearLayout.addView(liquidGlass$LiquidSlider, layoutParams);
        g(linearLayout);
    }

    public final void j(String str, String str2, boolean z, boolean z2, String str3, String str4, xc xcVar) {
        Context context = getContext();
        LinearLayout linearLayoutT = t(context, str, str2, z, z2, str3, xcVar);
        linearLayoutT.setPadding(u(18.0f), u(11.0f), u(16.0f), u(11.0f));
        linearLayoutT.setMinimumHeight(u(52.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-14935010);
        gradientDrawable.setCornerRadius(u(22.0f));
        gradientDrawable.setStroke(Math.max(1, u(0.5f)), 385875967);
        linearLayoutT.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = this.g;
        linearLayout.addView(linearLayoutT, layoutParams);
        if (str4 == null || str4.isEmpty()) {
            return;
        }
        TextView textView = new TextView(context);
        textView.setText(str4);
        textView.setTextColor(-7434605);
        textView.setTextSize(12.2f);
        textView.setTypeface(ad0.m(400));
        textView.setLineSpacing(u(2.5f), 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = u(14.0f);
        layoutParams2.rightMargin = u(14.0f);
        layoutParams2.topMargin = u(7.0f);
        layoutParams2.bottomMargin = u(16.0f);
        linearLayout.addView(textView, layoutParams2);
    }

    public final void k(int i) {
        boolean z = i != 0;
        this.m = i;
        ScrollView scrollView = this.h;
        scrollView.animate().cancel();
        int iU = u(26.0f);
        if (z) {
            iU = -iU;
        }
        scrollView.animate().alpha(0.0f).translationX(iU).scaleX(0.985f).scaleY(0.985f).setDuration(ad0.a(120L)).setInterpolator(ad0.j).withLayer().withEndAction(new ec(this, i, z ? u(26.0f) : -u(26.0f), 0)).start();
    }

    public final void l(int i, int i2) {
        this.n = Math.max(0, i);
        this.o = Math.max(0, i2);
        this.e.setPadding(u(16.0f), u(8.0f) + this.n, u(16.0f), u(6.0f));
        this.g.setPadding(u(16.0f), u(8.0f), u(16.0f), u(34.0f) + this.o);
    }

    public final void m(TextView textView, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(u(13.0f));
        gradientDrawable.setColor(z ? -16087809 : 0);
        textView.setBackground(gradientDrawable);
        textView.setTextColor(z ? -1 : -1191182337);
    }

    public final void n(TextView textView, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(u(16.0f));
        gradientDrawable.setColor(z ? -16087809 : -13882322);
        textView.setBackground(gradientDrawable);
        textView.setTextColor(z ? -1 : -855638017);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o() {
        String strD;
        String strC;
        int i = 1;
        final wc wcVar = this.l;
        if (wcVar == null) {
            return;
        }
        this.f.setText(r7.c("ios_settings_title"));
        this.f.setTypeface(ad0.m(700));
        this.g.removeAllViews();
        this.i.clear();
        this.j.clear();
        this.k.clear();
        LinearLayout linearLayoutA = A();
        String strO = wcVar.p;
        if (strO == null) {
            StringBuilder sb = new StringBuilder();
            String str = wcVar.q;
            if (str == null) {
                str = "1080p";
            }
            sb.append(str);
            sb.append(" · ");
            int i2 = wcVar.r;
            if (i2 <= 0) {
                i2 = 30;
            }
            strO = z1.o(sb, i2, " fps");
        }
        c(linearLayoutA, r7.c("set_rec_video_title"), strO, true, new dc(this, 15));
        d(linearLayoutA, "rec_open_gate", r7.c("set_opengate_title"), wcVar.t, true, "4:3 FULL", true, new cc(this, 7));
        d(linearLayoutA, "hevc_video", r7.c("set_hevc_title"), wcVar.i, true, wcVar.h0 ? "HEVC" : r7.c("set_badge_fallback"), true, new cc(this, 15));
        String strC2 = r7.c("set_hdr_vid_title");
        boolean z = wcVar.j;
        boolean z2 = wcVar.i0;
        d(linearLayoutA, "hdr_video", strC2, z, z2, z2 ? "10-BIT HLG" : r7.c("set_badge_unsup"), true, new cc(this, 16));
        d(linearLayoutA, "heif_image", r7.c("set_heif_title"), wcVar.b, true, wcVar.d0 ? "HEIF" : r7.c("set_badge_fallback"), true, new cc(this, 17));
        d(linearLayoutA, "ten_bit_photo", r7.c("set_10bit_title"), wcVar.a, true, wcVar.c0 ? "10-BIT" : r7.c("set_badge_fallback"), true, new cc(this, 18));
        String strC3 = r7.c("set_raw_title");
        boolean z3 = wcVar.c;
        boolean z4 = wcVar.e0;
        d(linearLayoutA, "raw_image", strC3, z3, z4, z4 ? "DNG" : r7.c("set_badge_unsup"), true, new cc(this, 19));
        String strC4 = r7.c("set_ultrahdr_title");
        boolean z5 = wcVar.d;
        boolean z6 = wcVar.f0;
        d(linearLayoutA, "ultra_hdr_image", strC4, z5, z6, z6 ? "HDR" : "API 34+", false, new cc(this, 20));
        f(s61.d("Stabilization", "Stabilisasi"));
        LinearLayout linearLayoutA2 = A();
        s61.b(getContext());
        if (s61.b == 0) {
            strD = s61.d("No warp", "Tanpa warp");
        } else {
            strD = s61.b == 1 ? "3D" : "2D";
        }
        c(linearLayoutA2, "Soft Gyro", s61.a + "% · " + strD, false, new dc(this, 10));
        f(r7.c("set_sec_comp"));
        LinearLayout linearLayoutA3 = A();
        d(linearLayoutA3, "comp_grid", r7.c("set_grid_title"), wcVar.l, true, null, true, new cc(this, 21));
        d(linearLayoutA3, "comp_level", r7.c("set_level_title"), wcVar.m, true, null, true, new cc(this, 27));
        d(linearLayoutA3, "comp_mirror_front", r7.c("set_mirror_title"), wcVar.n, true, null, false, new cc(this, 0));
        f(r7.c("set_sec_capture"));
        LinearLayout linearLayoutA4 = A();
        String str2 = wcVar.h;
        c(linearLayoutA4, r7.c("set_xml_title"), (str2 == null || str2.isEmpty()) ? r7.c("set_xml_none") : wcVar.h, false, new dc(this, 0));
        String strC5 = r7.c("set_fullres_title");
        boolean z7 = wcVar.f;
        String str3 = wcVar.g;
        j("full_resolution", strC5, z7, true, (str3 == null || str3.isEmpty()) ? "MAX" : wcVar.g, r7.c("set_fullres_desc"), new cc(this, 1));
        j("cap_smart_hdr", r7.c("set_smarthdr_title"), wcVar.o, true, null, r7.c("set_smarthdr_desc"), new cc(this, 2));
        String strC6 = r7.c("set_binning_title");
        boolean z8 = wcVar.e;
        if (!wcVar.g0) {
            strC = r7.c("set_badge_fallback");
        } else if (z8) {
            strC = "BINNED";
        } else {
            strC = wcVar.g;
            if (strC == null) {
                strC = "FULL RES";
            }
        }
        j("pixel_binning", strC6, z8, true, strC, r7.c("set_binning_desc"), new cc(this, 3));
        String strC7 = r7.c("set_ois_title");
        boolean z9 = wcVar.k;
        boolean z10 = wcVar.j0;
        j("ois_enabled", strC7, z9, z10, z10 ? "HW OIS" : r7.c("set_badge_unsup"), r7.c(wcVar.j0 ? "set_ois_desc" : "set_ois_unsup_desc"), new cc(this, 4));
        j("feat_post_video_stab", r7.c("set_post_stab_title"), wcVar.P, true, "2-PASS GPU", r7.c("set_post_stab_desc"), new cc(this, 5));
        f(r7.c("set_sec_features"));
        LinearLayout linearLayoutA5 = A();
        String str4 = wcVar.M;
        c(linearLayoutA5, r7.c("set_photo_style_title"), (str4 == null || str4.isEmpty()) ? "Standard" : wcVar.M, true, new dc(this, 1));
        d(linearLayoutA5, "feat_scan_qr", r7.c("set_scan_qr_title"), wcVar.J, true, "QR", true, new cc(this, 6));
        d(linearLayoutA5, "feat_detected_text", r7.c("set_live_text_title"), wcVar.K, true, "LIVE", true, new cc(this, 8));
        d(linearLayoutA5, "feat_lens_correction", r7.c("set_lens_corr_title"), wcVar.N, true, "0.6×", true, new cc(this, 9));
        d(linearLayoutA5, "feat_macro_control", r7.c("set_macro_ctrl_title"), wcVar.O, true, "MACRO", false, new cc(this, 10));
        a(r7.c("set_lens_corr_desc"));
        f(r7.c("set_sec_preserve"));
        LinearLayout linearLayoutA6 = A();
        d(linearLayoutA6, "pres_camera_mode", r7.c("set_pres_mode_title"), wcVar.Q, true, null, true, new cc(this, 11));
        d(linearLayoutA6, "pres_creative_controls", r7.c("set_pres_creative_title"), wcVar.R, true, null, true, new cc(this, 12));
        d(linearLayoutA6, "pres_depth_control", r7.c("set_pres_depth_title"), wcVar.S, true, "ƒ", true, new cc(this, 13));
        d(linearLayoutA6, "pres_exposure_adjustment", r7.c("set_pres_ev_title"), wcVar.T, true, "EV", false, new cc(this, 14));
        a(r7.c("set_pres_mode_desc") + " " + r7.c("set_pres_creative_desc"));
        f(r7.c("set_sec_display"));
        Context context = getContext();
        LinearLayout linearLayoutA7 = A();
        String str5 = wcVar.z;
        this.j.put("lang", c(linearLayoutA7, r7.c("set_lang_title"), (str5 == null || str5.isEmpty()) ? r7.d() : wcVar.z, true, new dc(this, 11)));
        e(linearLayoutA7, r7.c("set_font_title"), new String[]{r7.c("set_font_system"), "Inter"}, !wcVar.A ? 1 : 0, new cc(this, 22));
        e(linearLayoutA7, r7.c("glass_ui_style"), new String[]{r7.c("ui_style_classic"), r7.c("ui_style_modern")}, wcVar.B == 27 ? 1 : 0, new cc(this, 23));
        e(linearLayoutA7, r7.c("glass_gallery_theme"), new String[]{r7.c("theme_light"), r7.c("theme_dark")}, wcVar.C ? 1 : 0, new cc(this, 24));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight(u(52.0f));
        linearLayout.setPadding(u(18.0f), u(11.0f), u(16.0f), u(11.0f));
        TextView textView = new TextView(context);
        textView.setText(r7.c("set_accent_title"));
        textView.setTextColor(-1);
        textView.setTextSize(15.5f);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ad0.m(500));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        View view = new View(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(wcVar.D);
        gradientDrawable.setStroke(Math.max(1, u(1.2f)), -1996488705);
        view.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(u(18.0f), u(18.0f));
        float f = 8.0f;
        layoutParams.rightMargin = u(8.0f);
        linearLayout.addView(view, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText("›");
        textView2.setTextColor(-7434605);
        textView2.setTextSize(16.0f);
        textView2.setTypeface(ad0.m(400));
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setOnClickListener(new gc(i, this));
        linearLayoutA7.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        float f2 = wcVar.E;
        Context context2 = getContext();
        LinearLayout linearLayoutA8 = A();
        linearLayoutA8.setClipChildren(true);
        linearLayoutA8.setClipToPadding(true);
        linearLayoutA8.setClipToOutline(true);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(u(18.0f), u(14.0f), u(16.0f), u(8.0f));
        TextView textView3 = new TextView(context2);
        textView3.setText(r7.c("set_uiscale_title"));
        textView3.setTextColor(-1);
        textView3.setTextSize(15.5f);
        textView3.setTypeface(ad0.m(500));
        linearLayout2.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(context2);
        textView4.setText(Math.round(100.0f * f2) + "%");
        textView4.setTextColor(-16087809);
        textView4.setTextSize(14.5f);
        textView4.setTypeface(ad0.m(700));
        linearLayout2.addView(textView4, new LinearLayout.LayoutParams(-2, -2));
        linearLayoutA8.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context2);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(true);
        horizontalScrollView.setClipToPadding(true);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout linearLayout3 = new LinearLayout(context2);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(u(2.0f), u(4.0f), u(2.0f), u(2.0f));
        final float[] fArr = {0.8f, 0.85f, 0.9f, 0.95f, 1.0f, 1.05f, 1.1f};
        CharSequence[] charSequenceArr = {"80%", "85%", "90% " + r7.c("set_uiscale_compact"), "95%", "100%", "105%", "110%"};
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < 7) {
            final float f3 = fArr[i3];
            boolean z11 = Math.abs(f2 - f3) < 0.026f ? i : 0;
            TextView textView5 = new TextView(context2);
            textView5.setText(charSequenceArr[i3]);
            textView5.setTextSize(13.0f);
            textView5.setTypeface(ad0.m(600));
            textView5.setGravity(17);
            LinearLayout linearLayout4 = linearLayout3;
            HorizontalScrollView horizontalScrollView2 = horizontalScrollView;
            textView5.setPadding(u(12.0f), u(f), u(12.0f), u(f));
            n(textView5, z11);
            arrayList.add(textView5);
            final TextView textView6 = textView4;
            int i4 = i3;
            final ArrayList arrayList2 = arrayList;
            textView5.setOnClickListener(new View.OnClickListener() { // from class: qc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ad adVar = this.a;
                    adVar.getClass();
                    yh.m(view2, 0);
                    wc wcVar2 = adVar.l;
                    float f4 = f3;
                    if (wcVar2 != null) {
                        wcVar2.E = f4;
                    }
                    textView6.setText(Math.round(f4 * 100.0f) + "%");
                    int i5 = 0;
                    while (true) {
                        ArrayList arrayList3 = arrayList2;
                        if (i5 >= arrayList3.size()) {
                            break;
                        }
                        adVar.n((TextView) arrayList3.get(i5), Math.abs(fArr[i5] - f4) < 0.005f);
                        i5++;
                    }
                    mh0 mh0Var = adVar.d;
                    if (mh0Var != null) {
                        float fMax = Math.max(0.78f, Math.min(1.15f, f4));
                        MainActivity mainActivity = mh0Var.a;
                        if (Math.abs(fMax - mainActivity.z0) < 0.005f) {
                            return;
                        }
                        mainActivity.z0 = fMax;
                        Typeface typeface = ad0.a;
                        nd0.b(fMax);
                        mainActivity.q3();
                        Toast.makeText(mainActivity, "UI Scale " + Math.round(mainActivity.z0 * 100.0f) + "%", 0).show();
                        mainActivity.k.postDelayed(new sh0(mh0Var, 1), 120L);
                    }
                }
            });
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(u(3.5f), 0, u(3.5f), 0);
            linearLayout4.addView(textView5, layoutParams2);
            i3 = i4 + 1;
            i = 1;
            horizontalScrollView = horizontalScrollView2;
            linearLayout3 = linearLayout4;
            arrayList = arrayList;
            context2 = context2;
            textView4 = textView4;
            f = 8.0f;
        }
        HorizontalScrollView horizontalScrollView3 = horizontalScrollView;
        horizontalScrollView3.addView(linearLayout3);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = u(12.0f);
        layoutParams3.rightMargin = u(12.0f);
        layoutParams3.bottomMargin = u(14.0f);
        linearLayoutA8.addView(horizontalScrollView3, layoutParams3);
        a(r7.c("set_uiscale_desc"));
        f(r7.c("set_sec_haptic"));
        Context context3 = getContext();
        final LinearLayout linearLayoutA9 = A();
        LinearLayout linearLayout5 = new LinearLayout(context3);
        linearLayout5.setOrientation(1);
        final LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = new LiquidGlass$LiquidSlider(context3);
        final LiquidGlass$LiquidSlider liquidGlass$LiquidSlider2 = new LiquidGlass$LiquidSlider(context3);
        TextView textView7 = new TextView(context3);
        TextView textView8 = new TextView(context3);
        final kc kcVar = new kc(this, wcVar, linearLayout5, liquidGlass$LiquidSlider, liquidGlass$LiquidSlider2, textView7, textView8);
        d(linearLayoutA9, "haptic_enabled", r7.c("set_haptic_enable_title"), wcVar.F, true, null, true, new xc() { // from class: lc
            @Override // defpackage.xc
            public final void b(boolean z12) {
                ad adVar = this.a;
                wc wcVar2 = adVar.l;
                if (wcVar2 != null) {
                    wcVar2.F = z12;
                }
                wc wcVar3 = wcVar;
                int i5 = wcVar2 != null ? wcVar2.G : wcVar3.G;
                int i6 = wcVar2 != null ? wcVar2.H : wcVar3.H;
                yh.d(i5, i6, z12);
                kcVar.run();
                if (z12) {
                    yh.C(linearLayoutA9, 0, true);
                }
                mh0 mh0Var = adVar.d;
                if (mh0Var != null) {
                    mh0Var.b(i5, i6, z12);
                }
            }
        });
        LinearLayout linearLayout6 = new LinearLayout(context3);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        linearLayout6.setPadding(u(18.0f), u(12.0f), u(16.0f), u(2.0f));
        TextView textView9 = new TextView(context3);
        textView9.setText(r7.c("set_haptic_strength_title"));
        textView9.setTextColor(-1);
        textView9.setTextSize(14.8f);
        textView9.setTypeface(ad0.m(500));
        linearLayout6.addView(textView9, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView textView10 = new TextView(context3);
        int iMax = Math.max(10, Math.min(100, wcVar.G));
        textView10.setText(v(iMax));
        textView10.setTextColor(-16087809);
        textView10.setTextSize(13.5f);
        textView10.setTypeface(ad0.m(700));
        linearLayout6.addView(textView10, new LinearLayout.LayoutParams(-2, -2));
        linearLayout5.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
        liquidGlass$LiquidSlider.setMax(18);
        liquidGlass$LiquidSlider.setProgress(Math.max(0, Math.min(18, Math.round((iMax - 10) / 5.0f))));
        liquidGlass$LiquidSlider.setAccentColor(-16087809);
        liquidGlass$LiquidSlider.setTrackColors(-12961220, 587202559);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(u(4.0f), u(0.0f), u(4.0f), u(4.0f));
        linearLayout5.addView(liquidGlass$LiquidSlider, layoutParams4);
        View view2 = new View(context3);
        view2.setBackgroundColor(419430399);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.leftMargin = u(18.0f);
        linearLayout5.addView(view2, layoutParams5);
        LinearLayout linearLayout7 = new LinearLayout(context3);
        linearLayout7.setOrientation(0);
        linearLayout7.setGravity(16);
        linearLayout7.setPadding(u(18.0f), u(12.0f), u(16.0f), u(2.0f));
        TextView textView11 = new TextView(context3);
        textView11.setText(r7.c("set_haptic_duration_title"));
        textView11.setTextColor(-1);
        textView11.setTextSize(14.8f);
        textView11.setTypeface(ad0.m(500));
        linearLayout7.addView(textView11, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView textView12 = new TextView(context3);
        int iMax2 = Math.max(4, Math.min(40, wcVar.H));
        textView12.setText(iMax2 + " ms");
        textView12.setTextColor(-16087809);
        textView12.setTextSize(13.5f);
        textView12.setTypeface(ad0.m(700));
        linearLayout7.addView(textView12, new LinearLayout.LayoutParams(-2, -2));
        linearLayout5.addView(linearLayout7, new LinearLayout.LayoutParams(-1, -2));
        liquidGlass$LiquidSlider2.setMax(18);
        liquidGlass$LiquidSlider2.setProgress(Math.max(0, Math.min(18, Math.round((iMax2 - 4) / 2.0f))));
        liquidGlass$LiquidSlider2.setAccentColor(-16087809);
        liquidGlass$LiquidSlider2.setTrackColors(-12961220, 587202559);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.setMargins(u(4.0f), u(0.0f), u(4.0f), u(6.0f));
        linearLayout5.addView(liquidGlass$LiquidSlider2, layoutParams6);
        View view3 = new View(context3);
        view3.setBackgroundColor(419430399);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams7.leftMargin = u(18.0f);
        linearLayout5.addView(view3, layoutParams7);
        LinearLayout linearLayout8 = new LinearLayout(context3);
        linearLayout8.setOrientation(0);
        linearLayout8.setGravity(16);
        linearLayout8.setPadding(u(14.0f), u(10.0f), u(14.0f), u(12.0f));
        B(textView7, r7.c("set_haptic_test_soft"));
        B(textView8, r7.c("set_haptic_test_shutter"));
        final int i5 = 0;
        textView7.setOnClickListener(new View.OnClickListener() { // from class: mc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                switch (i5) {
                    case 0:
                        yh.C(view4, 0, true);
                        break;
                    default:
                        yh.C(view4, 1, true);
                        break;
                }
            }
        });
        final int i6 = 1;
        textView8.setOnClickListener(new View.OnClickListener() { // from class: mc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                switch (i6) {
                    case 0:
                        yh.C(view4, 0, true);
                        break;
                    default:
                        yh.C(view4, 1, true);
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams8.rightMargin = u(6.0f);
        linearLayout8.addView(textView7, layoutParams8);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams9.leftMargin = u(6.0f);
        linearLayout8.addView(textView8, layoutParams9);
        linearLayout5.addView(linearLayout8, new LinearLayout.LayoutParams(-1, -2));
        final long[] jArr = {0};
        final int i7 = 0;
        liquidGlass$LiquidSlider.setOnChangeListener(new vc0(this) { // from class: nc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // defpackage.vc0
            public final void a(int i8) {
                switch (i7) {
                    case 0:
                        int i9 = (i8 * 5) + 10;
                        ad adVar = this.b;
                        adVar.getClass();
                        textView10.setText(ad.v(i9));
                        wc wcVar2 = adVar.l;
                        if (wcVar2 != null) {
                            wcVar2.G = i9;
                        }
                        wc wcVar3 = wcVar;
                        yh.d(i9, wcVar2 != null ? wcVar2.H : wcVar3.H, wcVar2 != null ? wcVar2.F : wcVar3.F);
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        long[] jArr2 = jArr;
                        if (jUptimeMillis - jArr2[0] >= 85) {
                            jArr2[0] = jUptimeMillis;
                            yh.C(liquidGlass$LiquidSlider, 0, true);
                        }
                        break;
                    default:
                        ad adVar2 = this.b;
                        adVar2.getClass();
                        int i10 = (i8 * 2) + 4;
                        textView10.setText(i10 + " ms");
                        wc wcVar4 = adVar2.l;
                        if (wcVar4 != null) {
                            wcVar4.H = i10;
                        }
                        wc wcVar5 = wcVar;
                        yh.d(wcVar4 != null ? wcVar4.G : wcVar5.G, i10, wcVar4 != null ? wcVar4.F : wcVar5.F);
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        long[] jArr3 = jArr;
                        if (jUptimeMillis2 - jArr3[0] >= 95) {
                            jArr3[0] = jUptimeMillis2;
                            yh.C(liquidGlass$LiquidSlider, 1, true);
                        }
                        break;
                }
            }
        });
        liquidGlass$LiquidSlider.setOnTrackingListener(new sc(this, wcVar, liquidGlass$LiquidSlider, 0));
        final long[] jArr2 = {0};
        final int i8 = 1;
        liquidGlass$LiquidSlider2.setOnChangeListener(new vc0(this) { // from class: nc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // defpackage.vc0
            public final void a(int i9) {
                switch (i8) {
                    case 0:
                        int i10 = (i9 * 5) + 10;
                        ad adVar = this.b;
                        adVar.getClass();
                        textView12.setText(ad.v(i10));
                        wc wcVar2 = adVar.l;
                        if (wcVar2 != null) {
                            wcVar2.G = i10;
                        }
                        wc wcVar3 = wcVar;
                        yh.d(i10, wcVar2 != null ? wcVar2.H : wcVar3.H, wcVar2 != null ? wcVar2.F : wcVar3.F);
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        long[] jArr3 = jArr2;
                        if (jUptimeMillis - jArr3[0] >= 85) {
                            jArr3[0] = jUptimeMillis;
                            yh.C(liquidGlass$LiquidSlider2, 0, true);
                        }
                        break;
                    default:
                        ad adVar2 = this.b;
                        adVar2.getClass();
                        int i11 = (i9 * 2) + 4;
                        textView12.setText(i11 + " ms");
                        wc wcVar4 = adVar2.l;
                        if (wcVar4 != null) {
                            wcVar4.H = i11;
                        }
                        wc wcVar5 = wcVar;
                        yh.d(wcVar4 != null ? wcVar4.G : wcVar5.G, i11, wcVar4 != null ? wcVar4.F : wcVar5.F);
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        long[] jArr4 = jArr2;
                        if (jUptimeMillis2 - jArr4[0] >= 95) {
                            jArr4[0] = jUptimeMillis2;
                            yh.C(liquidGlass$LiquidSlider2, 1, true);
                        }
                        break;
                }
            }
        });
        liquidGlass$LiquidSlider2.setOnTrackingListener(new sc(this, wcVar, liquidGlass$LiquidSlider2, 1));
        linearLayoutA9.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
        kcVar.run();
        a(r7.c("set_haptic_desc"));
        f(r7.c("set_sec_exp"));
        LinearLayout linearLayoutA10 = A();
        String str6 = wcVar.I;
        c(linearLayoutA10, r7.c("set_exp_title"), (str6 == null || str6.isEmpty()) ? r7.c("set_exp_summary_off") : wcVar.I, false, new dc(this, 2));
        a(r7.c("set_exp_desc"));
        f(r7.c("set_sec_camids"));
        LinearLayout linearLayoutA11 = A();
        c(linearLayoutA11, r7.c("set_camid_main"), wcVar.U, true, new dc(this, 3));
        c(linearLayoutA11, r7.c("set_camid_uw"), wcVar.V, true, new dc(this, 4));
        c(linearLayoutA11, r7.c("set_camid_tele"), wcVar.W, true, new dc(this, 5));
        c(linearLayoutA11, r7.c("set_camid_peri"), wcVar.X, true, new dc(this, 6));
        c(linearLayoutA11, r7.c("set_camid_macro"), wcVar.Y, true, new dc(this, 7));
        c(linearLayoutA11, r7.c("set_camid_front"), wcVar.Z, true, new dc(this, 8));
        c(linearLayoutA11, r7.c("set_camid_scan_all"), wcVar.b0 > 0 ? r7.b("set_camid_hidden_fmt", Integer.valueOf(wcVar.a0), Integer.valueOf(wcVar.b0)) : z1.o(new StringBuilder(), wcVar.a0, " IDs"), false, new dc(this, 9));
        a(r7.c("set_camid_desc"));
    }

    public final void p() {
        wc wcVar = this.l;
        if (wcVar == null) {
            return;
        }
        this.f.setText(r7.c("set_photo_style_title"));
        this.g.removeAllViews();
        this.i.clear();
        this.k.clear();
        Context context = getContext();
        LinearLayout linearLayoutA = A();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i2 < 15) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(i);
            linearLayout.setGravity(16);
            linearLayout.setMinimumHeight(u(50.0f));
            linearLayout.setPadding(u(18.0f), u(10.0f), u(16.0f), u(10.0f));
            View view = new View(context);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(ss0.d[i2]);
            gradientDrawable.setStroke(Math.max(1, u(1.0f)), 1157627903);
            view.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(u(16.0f), u(16.0f));
            layoutParams.rightMargin = u(12.0f);
            linearLayout.addView(view, layoutParams);
            TextView textView = new TextView(context);
            textView.setText(r7.p(i2));
            textView.setTextColor(-1);
            textView.setTextSize(15.5f);
            textView.setTypeface(ad0.m(500));
            linearLayout.addView(textView, new LinearLayout.LayoutParams(i, -2, 1.0f));
            TextView textView2 = new TextView(context);
            textView2.setText("✓");
            textView2.setTextColor(-16087809);
            textView2.setTextSize(17.0f);
            textView2.setTypeface(ad0.m(700));
            textView2.setVisibility(i2 == wcVar.L ? i : 4);
            arrayList.add(textView2);
            linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.setOnClickListener(new fc(this, wcVar, i2, arrayList, 0));
            linearLayoutA.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            i2++;
            if (i2 < 15) {
                View view2 = new View(context);
                view2.setBackgroundColor(385875967);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f)));
                layoutParams2.leftMargin = u(46.0f);
                linearLayoutA.addView(view2, layoutParams2);
            }
            i = 0;
        }
        c(A(), r7.c("set_photo_style_pad"), "2D Pad", false, new w1(3, this, wcVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v35, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r21v0 */
    public final void q() {
        wc wcVar;
        String strC;
        int i;
        String strC2;
        if (this.m == 1 && (wcVar = this.l) != null) {
            this.f.setText(r7.c("set_rec_video_title"));
            LinearLayout linearLayout = this.g;
            linearLayout.removeAllViews();
            this.i.clear();
            ArrayList arrayList = this.k;
            arrayList.clear();
            Context context = getContext();
            f(r7.c("vid_hw_compat_title"));
            LinearLayout linearLayoutA = A();
            b(linearLayoutA, "8K (7680×4320)", wcVar.u ? r7.c("vid_hw_yes") : r7.c("vid_hw_no_forced"), wcVar.u ? -13577896 : -24822, true);
            if (!wcVar.v) {
                strC = r7.c("vid_hw_no_forced");
            } else if (wcVar.x) {
                strC = r7.c("vid_hw_yes") + " · 60fps";
            } else {
                strC = r7.c("vid_hw_yes");
            }
            b(linearLayoutA, "4K (3840×2160)", strC, wcVar.v ? -13577896 : -24822, true);
            b(linearLayoutA, "60 FPS", wcVar.w ? r7.c("vid_hw_yes") : r7.c("vid_hw_no_forced"), wcVar.w ? -13577896 : -24822, false);
            j("rec_open_gate", r7.c("set_opengate_title"), wcVar.t, true, "4:3 FULL", r7.c("set_opengate_desc"), new cc(this, 25));
            ArrayList arrayList2 = new ArrayList();
            Iterator it = wcVar.y.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                yc ycVar = (yc) it.next();
                if (ycVar.a.equals(wcVar.q) && ycVar.b == wcVar.r) {
                    i = 1;
                }
                if (!ycVar.c || wcVar.s || i != 0) {
                    arrayList2.add(ycVar);
                }
            }
            int i2 = 0;
            ?? A = A();
            while (i2 < arrayList2.size()) {
                yc ycVar2 = (yc) arrayList2.get(i2);
                boolean zEquals = ycVar2.a.equals(wcVar.q);
                int i3 = ycVar2.b;
                int i4 = (zEquals && i3 == wcVar.r) ? 1 : i;
                String strW = w(ycVar2);
                LinearLayout linearLayout2 = linearLayout;
                ?? linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(i);
                linearLayout3.setGravity(16);
                linearLayout3.setMinimumHeight(u(50.0f));
                ArrayList arrayList3 = arrayList2;
                int i5 = i2;
                ?? r21 = A;
                wc wcVar2 = wcVar;
                linearLayout3.setPadding(u(18.0f), u(10.0f), u(16.0f), u(10.0f));
                TextView textView = new TextView(context);
                textView.setText(strW);
                textView.setTextColor(-1);
                textView.setTextSize(15.2f);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTypeface(ad0.m(400));
                linearLayout3.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
                boolean z = (ycVar2.e && ycVar2.f) ? false : true;
                String str = ycVar2.a;
                boolean z2 = !z && (i3 >= 60 || (str != null && (str.contains("4K") || str.contains("8K") || str.contains("OG"))));
                if (z || z2) {
                    TextView textView2 = new TextView(context);
                    textView2.setText(r7.c(z ? "vid_forced_badge" : "vid_hw_badge"));
                    textView2.setTextColor(z ? -24822 : -13577896);
                    textView2.setTextSize(10.0f);
                    textView2.setTypeface(ad0.m(700));
                    GradientDrawable gradientDrawableJ = z1.j(textView2, u(6.0f), u(2.0f), u(6.0f), u(2.0f));
                    gradientDrawableJ.setCornerRadius(u(6.0f));
                    gradientDrawableJ.setColor(z ? 654286602 : 573624664);
                    textView2.setBackground(gradientDrawableJ);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.rightMargin = u(8.0f);
                    linearLayout3.addView(textView2, layoutParams);
                }
                TextView textView3 = new TextView(context);
                textView3.setText("✓");
                textView3.setTextColor(-16087809);
                textView3.setTextSize(17.0f);
                textView3.setTypeface(ad0.m(700));
                textView3.setVisibility(i4 != 0 ? 0 : 4);
                linearLayout3.addView(textView3, new LinearLayout.LayoutParams(-2, -2));
                arrayList.add(new zc(str, i3, textView3));
                linearLayout3.setOnClickListener(new ic(this, wcVar2, ycVar2, 1));
                ?? r1 = r21;
                r1.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
                int i6 = i5 + 1;
                if (i6 < arrayList3.size()) {
                    View view = new View(context);
                    view.setBackgroundColor(385875967);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, Math.max(1, u(0.5f)));
                    layoutParams2.leftMargin = u(18.0f);
                    r1.addView(view, layoutParams2);
                }
                wcVar = wcVar2;
                linearLayout = linearLayout2;
                i = 0;
                i2 = i6;
                arrayList2 = arrayList3;
                A = r1;
            }
            ArrayList<yc> arrayList4 = arrayList2;
            wc wcVar3 = wcVar;
            ViewGroup viewGroup = linearLayout;
            StringBuilder sb = new StringBuilder();
            sb.append(r7.c("set_rec_quicktake_note"));
            sb.append("\n\n");
            sb.append(r7.c("set_rec_approx_hdr"));
            for (yc ycVar3 : arrayList4) {
                sb.append("\n");
                Locale locale = Locale.US;
                String strC3 = r7.c("set_rec_est_line");
                Integer numValueOf = Integer.valueOf(ycVar3.d);
                String strW2 = w(ycVar3);
                if (ycVar3.c) {
                    strC2 = r7.c("set_rec_note_pal");
                } else {
                    String str2 = ycVar3.a;
                    if ("720p".equals(str2)) {
                        strC2 = r7.c("set_rec_note_space");
                    } else {
                        int i7 = ycVar3.b;
                        if (str2 != null && str2.contains("8K")) {
                            strC2 = r7.c(i7 >= 60 ? "set_rec_note_8k_60" : "set_rec_note_8k");
                        } else if (str2 == null || !str2.contains("OG")) {
                            if (str2 == null || !(str2.contains("4K") || str2.contains("2160"))) {
                                strC2 = i7 >= 60 ? r7.c("set_rec_note_smoother") : r7.c("set_rec_note_default");
                            } else if (i7 <= 24) {
                                strC2 = r7.c("set_rec_note_film");
                            } else {
                                strC2 = i7 >= 60 ? r7.c("set_rec_note_hires_smooth") : r7.c("set_rec_note_hires");
                            }
                            sb.append(String.format(locale, strC3, numValueOf, strW2, strC2));
                        } else {
                            strC2 = r7.c(i7 >= 60 ? "set_rec_note_og_60" : "set_rec_note_og");
                        }
                    }
                }
                sb.append(String.format(locale, strC3, numValueOf, strW2, strC2));
            }
            TextView textView4 = new TextView(context);
            textView4.setText(sb.toString());
            textView4.setTextColor(-7434605);
            textView4.setTextSize(12.2f);
            textView4.setTypeface(ad0.m(400));
            textView4.setLineSpacing(u(2.5f), 1.0f);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.leftMargin = u(14.0f);
            layoutParams3.rightMargin = u(14.0f);
            layoutParams3.topMargin = u(4.0f);
            layoutParams3.bottomMargin = u(18.0f);
            viewGroup.addView(textView4, layoutParams3);
            j("rec_show_pal", r7.c("set_rec_pal_title"), wcVar3.s, true, null, r7.c("set_rec_pal_desc"), new jc(2, this, wcVar3));
        }
    }

    public final void r() {
        if (this.m != 5) {
            return;
        }
        Context context = getContext();
        s61.b(context);
        this.f.setText("Soft Gyro");
        this.f.setTypeface(ad0.m(700));
        this.g.removeAllViews();
        this.i.clear();
        this.j.clear();
        this.k.clear();
        f(s61.d("Live preview", "Pratinjau langsung"));
        LinearLayout linearLayoutA = A();
        linearLayoutA.setClipChildren(true);
        linearLayoutA.setClipToPadding(true);
        linearLayoutA.setClipToOutline(true);
        linearLayoutA.addView(new t61(context), new LinearLayout.LayoutParams(-1, -2));
        a(s61.d("Simulated shaky camera on a vector landscape. Yellow frame = the window the stabilizer cuts out of the shaky frame. Straight poles, road lines and the horizon show any bending.", "Simulasi kamera goyang pada pemandangan vector. Bingkai kuning = jendela yang diambil stabilizer dari frame yang goyang. Tiang, garis jalan, dan horizon yang lurus memperlihatkan jika ada pembengkokan."));
        f(s61.d("Options", "Opsi"));
        LinearLayout linearLayoutA2 = A();
        final int i = 0;
        i(linearLayoutA2, s61.d("Strength", "Kekuatan"), Math.round((s61.a - 50) / 5.0f), z(s61.a), new IntFunction(this) { // from class: oc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntFunction
            public final Object apply(int i2) {
                switch (i) {
                    case 0:
                        this.b.getClass();
                        return ad.z((i2 * 5) + 50);
                    default:
                        this.b.getClass();
                        return ad.y(i2 * 5);
                }
            }
        }, new IntConsumer(this) { // from class: pc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i2) {
                switch (i) {
                    case 0:
                        ad adVar = this.b;
                        adVar.getClass();
                        s61.a = (i2 * 5) + 50;
                        s61.c(adVar.getContext());
                        break;
                    case 1:
                        ad adVar2 = this.b;
                        adVar2.getClass();
                        s61.b = i2;
                        s61.c(adVar2.getContext());
                        break;
                    case 2:
                        ad adVar3 = this.b;
                        adVar3.getClass();
                        s61.c = i2 * 5;
                        s61.c(adVar3.getContext());
                        break;
                    default:
                        ad adVar4 = this.b;
                        adVar4.getClass();
                        s61.d = i2;
                        s61.c(adVar4.getContext());
                        break;
                }
            }
        });
        final int i2 = 1;
        h(linearLayoutA2, s61.d("Warping", "Warping"), new String[]{s61.d("No warp", "Tanpa warp"), s61.d("3D perspective", "Perspektif 3D"), s61.d("2D shift", "Geser 2D")}, s61.b, new IntConsumer(this) { // from class: pc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i3) {
                switch (i2) {
                    case 0:
                        ad adVar = this.b;
                        adVar.getClass();
                        s61.a = (i3 * 5) + 50;
                        s61.c(adVar.getContext());
                        break;
                    case 1:
                        ad adVar2 = this.b;
                        adVar2.getClass();
                        s61.b = i3;
                        s61.c(adVar2.getContext());
                        break;
                    case 2:
                        ad adVar3 = this.b;
                        adVar3.getClass();
                        s61.c = i3 * 5;
                        s61.c(adVar3.getContext());
                        break;
                    default:
                        ad adVar4 = this.b;
                        adVar4.getClass();
                        s61.d = i3;
                        s61.c(adVar4.getContext());
                        break;
                }
            }
        }, false);
        TextView textView = new TextView(context);
        textView.setText(s61.d("No warp: only moves & rolls the picture, straight lines stay straight. 3D perspective: corrects rotation exactly but can stretch the edges. 2D shift: moves only, no roll fix.", "Tanpa warp: gambar hanya digeser & diputar, garis lurus tetap lurus. Perspektif 3D: koreksi rotasi akurat tapi tepi bisa tertarik. Geser 2D: hanya geser, tanpa koreksi roll."));
        textView.setTextColor(-7434605);
        textView.setTextSize(11.5f);
        textView.setPadding(u(18.0f), 0, u(16.0f), u(12.0f));
        linearLayoutA2.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        g(linearLayoutA2);
        String strD = s61.d("Crop vs stability", "Crop vs stabilitas");
        int iRound = Math.round(s61.c / 5.0f);
        String strY = y(s61.c);
        final int i3 = 1;
        IntFunction intFunction = new IntFunction(this) { // from class: oc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntFunction
            public final Object apply(int i4) {
                switch (i3) {
                    case 0:
                        this.b.getClass();
                        return ad.z((i4 * 5) + 50);
                    default:
                        this.b.getClass();
                        return ad.y(i4 * 5);
                }
            }
        };
        final int i4 = 2;
        i(linearLayoutA2, strD, iRound, strY, intFunction, new IntConsumer(this) { // from class: pc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i5) {
                switch (i4) {
                    case 0:
                        ad adVar = this.b;
                        adVar.getClass();
                        s61.a = (i5 * 5) + 50;
                        s61.c(adVar.getContext());
                        break;
                    case 1:
                        ad adVar2 = this.b;
                        adVar2.getClass();
                        s61.b = i5;
                        s61.c(adVar2.getContext());
                        break;
                    case 2:
                        ad adVar3 = this.b;
                        adVar3.getClass();
                        s61.c = i5 * 5;
                        s61.c(adVar3.getContext());
                        break;
                    default:
                        ad adVar4 = this.b;
                        adVar4.getClass();
                        s61.d = i5;
                        s61.c(adVar4.getContext());
                        break;
                }
            }
        });
        final int i5 = 3;
        h(linearLayoutA2, s61.d("Response", "Respons"), new String[]{s61.d("Smooth", "Halus"), s61.d("Balanced", "Seimbang"), s61.d("Responsive", "Responsif")}, s61.d, new IntConsumer(this) { // from class: pc
            public final /* synthetic */ ad b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i6) {
                switch (i5) {
                    case 0:
                        ad adVar = this.b;
                        adVar.getClass();
                        s61.a = (i6 * 5) + 50;
                        s61.c(adVar.getContext());
                        break;
                    case 1:
                        ad adVar2 = this.b;
                        adVar2.getClass();
                        s61.b = i6;
                        s61.c(adVar2.getContext());
                        break;
                    case 2:
                        ad adVar3 = this.b;
                        adVar3.getClass();
                        s61.c = i6 * 5;
                        s61.c(adVar3.getContext());
                        break;
                    default:
                        ad adVar4 = this.b;
                        adVar4.getClass();
                        s61.d = i6;
                        s61.c(adVar4.getContext());
                        break;
                }
            }
        }, true);
        d(linearLayoutA2, "sg_adaptive_zoom", s61.d("Adaptive zoom on heavy shake", "Zoom adaptif saat goyang berat"), s61.e, true, null, true, new cc(this, 26));
        TextView textView2 = new TextView(context);
        textView2.setText(s61.d("Reset to default", "Reset ke default"));
        textView2.setTextColor(-47814);
        textView2.setTextSize(15.0f);
        textView2.setTypeface(ad0.m(600));
        textView2.setGravity(17);
        textView2.setPadding(u(16.0f), u(14.0f), u(16.0f), u(14.0f));
        textView2.setOnClickListener(new hc(1, this, context));
        linearLayoutA2.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
        a(s61.d("Strength and warping apply instantly. Crop and response take effect the next time the camera / recording starts. On phones without a gyroscope, Soft Gyro uses optical tracking + the accelerometer instead.", "Kekuatan dan warping langsung berlaku. Crop dan respons berlaku saat kamera / rekaman dimulai lagi. Di HP tanpa gyroscope, Soft Gyro memakai optical tracking + accelerometer."));
    }

    public final void s(wc wcVar) {
        this.l = wcVar;
        this.m = 0;
        o();
    }

    public final LinearLayout t(Context context, String str, String str2, boolean z, boolean z2, String str3, xc xcVar) {
        TextView textView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight(u(52.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setAlpha(z2 ? 1.0f : 0.52f);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView2 = new TextView(context);
        textView2.setText(str2);
        textView2.setTextColor(-1);
        textView2.setTextSize(15.5f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setTypeface(ad0.m(500));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (str3 == null || str3.isEmpty()) {
            textView = null;
        } else {
            textView = new TextView(context);
            textView.setText(str3);
            textView.setTextColor(z2 ? -856493321 : -1718710637);
            textView.setTextSize(9.5f);
            textView.setTypeface(ad0.m(700));
            textView.setLetterSpacing(0.04f);
            GradientDrawable gradientDrawableJ = z1.j(textView, u(6.0f), u(2.0f), u(6.0f), u(2.0f));
            gradientDrawableJ.setColor(520093695);
            gradientDrawableJ.setCornerRadius(u(6.0f));
            textView.setBackground(gradientDrawableJ);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = u(8.0f);
            linearLayout2.addView(textView, layoutParams);
        }
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        uc ucVar = new uc(context);
        ucVar.b(z && z2, false);
        ucVar.setEnabled(z2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(u(58.0f), u(28.0f));
        layoutParams2.leftMargin = u(12.0f);
        linearLayout.addView(ucVar, layoutParams2);
        this.i.put(str, new vc(ucVar, textView));
        if (z2) {
            int i = 0;
            linearLayout.setOnClickListener(new ic(ucVar, linearLayout, xcVar, i));
            ucVar.k = new jc(i, linearLayout, xcVar);
        }
        return linearLayout;
    }

    public final int u(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    public final void x(boolean z, String str) {
        mh0 mh0Var = this.d;
        if (mh0Var != null) {
            CaptureResult.Key key = MainActivity.Gb;
            mh0Var.a.e1(z, str);
        }
    }
}
