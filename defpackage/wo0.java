package defpackage;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wo0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ yn c;

    public /* synthetic */ wo0(b bVar, yn ynVar, int i) {
        this.a = i;
        this.b = bVar;
        this.c = ynVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b bVar = this.b;
        int i = 4;
        yn ynVar = this.c;
        final int i2 = 1;
        switch (this.a) {
            case 0:
                b bVar2 = this.b;
                bVar2.getClass();
                MainActivity mainActivity = bVar2.a;
                FrameLayout frameLayout = new FrameLayout(mainActivity);
                frameLayout.setClickable(true);
                View view2 = new View(mainActivity);
                view2.setBackgroundColor(-1644167168);
                view2.setAlpha(0.0f);
                frameLayout.addView(view2, b.j());
                LinearLayout linearLayout = new LinearLayout(mainActivity);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                linearLayout.setPadding(ad0.f(mainActivity, 24.0f), ad0.f(mainActivity, 12.0f), ad0.f(mainActivity, 24.0f), bVar2.f);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-15461354);
                gradientDrawable.setCornerRadii(new float[]{ad0.f(mainActivity, 24.0f), ad0.f(mainActivity, 24.0f), ad0.f(mainActivity, 24.0f), ad0.f(mainActivity, 24.0f), 0.0f, 0.0f, 0.0f, 0.0f});
                gradientDrawable.setStroke(ad0.f(mainActivity, 1.0f), -14474458);
                linearLayout.setBackground(gradientDrawable);
                View view3 = new View(mainActivity);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(-12961219);
                gradientDrawable2.setCornerRadius(ad0.f(mainActivity, 2.0f));
                view3.setBackground(gradientDrawable2);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ad0.f(mainActivity, 36.0f), ad0.f(mainActivity, 4.0f));
                layoutParams.gravity = 1;
                linearLayout.addView(view3, layoutParams);
                TextView textView = new TextView(mainActivity);
                textView.setText(r7.c("onb_tech_details"));
                textView.setTextColor(-855309);
                textView.setTextSize(20.0f);
                textView.setTypeface(ad0.m(600));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = ad0.f(mainActivity, 18.0f);
                layoutParams2.bottomMargin = ad0.f(mainActivity, 10.0f);
                linearLayout.addView(textView, layoutParams2);
                ScrollView scrollView = new ScrollView(mainActivity);
                scrollView.setVerticalScrollBarEnabled(false);
                LinearLayout linearLayout2 = new LinearLayout(mainActivity);
                linearLayout2.setOrientation(1);
                bVar2.a(linearLayout2, r7.c("onb_dt_soc"), ynVar.J, false);
                bVar2.a(linearLayout2, r7.c("onb_dt_gpu"), ynVar.K, false);
                bVar2.a(linearLayout2, r7.c("onb_dt_sensor"), ynVar.L, false);
                bVar2.a(linearLayout2, r7.c("onb_dt_cam"), ynVar.M, false);
                bVar2.a(linearLayout2, r7.c("onb_dt_adapt"), ynVar.N, true);
                scrollView.addView(linearLayout2);
                linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, -2));
                LinearLayout linearLayout3 = new LinearLayout(mainActivity);
                linearLayout3.setOrientation(0);
                linearLayout3.setGravity(16);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = ad0.f(mainActivity, 14.0f);
                TextView textView2 = new TextView(mainActivity);
                textView2.setText(r7.c("onb_dt_full_log"));
                textView2.setTextColor(-10742);
                textView2.setTextSize(13.0f);
                textView2.setTypeface(ad0.m(600));
                textView2.setGravity(17);
                textView2.setPadding(ad0.f(mainActivity, 12.0f), ad0.f(mainActivity, 10.0f), ad0.f(mainActivity, 12.0f), ad0.f(mainActivity, 10.0f));
                textView2.setOnClickListener(new wo0(bVar2, ynVar, i2));
                linearLayout3.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                if (!bVar2.d) {
                    TextView textView3 = new TextView(mainActivity);
                    textView3.setText(r7.c("onb_dt_reapply"));
                    textView3.setTextColor(-855309);
                    textView3.setTextSize(12.5f);
                    textView3.setTypeface(ad0.m(600));
                    textView3.setGravity(17);
                    textView3.setPadding(ad0.f(mainActivity, 10.0f), ad0.f(mainActivity, 10.0f), ad0.f(mainActivity, 10.0f), ad0.f(mainActivity, 10.0f));
                    textView3.setOnClickListener(new wo0(bVar2, ynVar, 2));
                    linearLayout3.addView(textView3);
                }
                linearLayout.addView(linearLayout3, layoutParams3);
                TextView textView4 = new TextView(mainActivity);
                textView4.setText(r7.c("onb_close"));
                textView4.setTextColor(-4934471);
                textView4.setTextSize(14.0f);
                textView4.setTypeface(ad0.m(500));
                textView4.setGravity(17);
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setColor(0);
                gradientDrawable3.setStroke(ad0.f(mainActivity, 1.0f), -14013907);
                gradientDrawable3.setCornerRadius(ad0.f(mainActivity, 24.0f));
                textView4.setBackground(gradientDrawable3);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, ad0.f(mainActivity, 48.0f));
                layoutParams4.topMargin = ad0.f(mainActivity, 10.0f);
                linearLayout.addView(textView4, layoutParams4);
                frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2, 80));
                bVar2.h.addView(frameLayout, b.j());
                final int i3 = 0;
                final zo0 zo0Var = new zo0(bVar2, new boolean[]{false}, linearLayout, view2, frameLayout);
                view2.setOnClickListener(new View.OnClickListener() { // from class: ap0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        switch (i3) {
                            case 0:
                                zo0Var.run();
                                break;
                            default:
                                zo0Var.run();
                                break;
                        }
                    }
                });
                textView4.setOnClickListener(new View.OnClickListener() { // from class: ap0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        switch (i2) {
                            case 0:
                                zo0Var.run();
                                break;
                            default:
                                zo0Var.run();
                                break;
                        }
                    }
                });
                linearLayout.setVisibility(4);
                linearLayout.post(new y1(bVar2, linearLayout, view2, 11));
                break;
            case 1:
                bVar.getClass();
                String str = ynVar.O;
                mh0 mh0Var = bVar.c;
                mh0Var.getClass();
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity2 = mh0Var.a;
                mainActivity2.getClass();
                TextView textView5 = new TextView(mainActivity2);
                textView5.setText(str);
                textView5.setTextIsSelectable(true);
                textView5.setTextColor(-386730241);
                textView5.setTextSize(10.5f);
                textView5.setTypeface(Typeface.MONOSPACE);
                textView5.setLineSpacing(ad0.f(mainActivity2, 2.0f), 1.14f);
                textView5.setPadding(ad0.f(mainActivity2, 16.0f), ad0.f(mainActivity2, 14.0f), ad0.f(mainActivity2, 16.0f), ad0.f(mainActivity2, 14.0f));
                ScrollView scrollView2 = new ScrollView(mainActivity2);
                scrollView2.setBackgroundColor(-15855078);
                scrollView2.addView(textView5);
                new AlertDialog.Builder(mainActivity2, R.style.Theme.DeviceDefault.Dialog.Alert).setTitle("Detail Inspeksi Hardware").setView(scrollView2).setPositiveButton("Tutup", (DialogInterface.OnClickListener) null).setNeutralButton("Simpan Log (.txt)", new bg0(i, mainActivity2, str)).show();
                break;
            default:
                bVar.c.a(ynVar, true);
                Toast.makeText(bVar.a, ynVar.N, 0).show();
                break;
        }
    }
}
