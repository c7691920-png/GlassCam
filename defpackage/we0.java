package defpackage;

import android.R;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class we0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ we0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                Dialog dialog = new Dialog(mainActivity, R.style.Theme.DeviceDefault.NoActionBar);
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(-671088640));
                    window.setLayout(-1, -1);
                }
                FrameLayout frameLayout = new FrameLayout(mainActivity);
                frameLayout.setPadding(ad0.f(mainActivity, 18.0f), ad0.f(mainActivity, 42.0f), ad0.f(mainActivity, 18.0f), ad0.f(mainActivity, 28.0f));
                frameLayout.setOnClickListener(new zf0(dialog, 2));
                LinearLayout linearLayout = new LinearLayout(mainActivity);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                linearLayout.setPadding(ad0.f(mainActivity, 18.0f), ad0.f(mainActivity, 16.0f), ad0.f(mainActivity, 18.0f), ad0.f(mainActivity, 16.0f));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(ad0.f(mainActivity, 26.0f));
                gradientDrawable.setColor(-233564384);
                gradientDrawable.setStroke(Math.max(1, ad0.f(mainActivity, 1.0f)), 922746879);
                linearLayout.setBackground(gradientDrawable);
                LinearLayout linearLayoutK = z1.k(mainActivity, 0, 16);
                linearLayoutK.setPadding(0, 0, 0, ad0.f(mainActivity, 12.0f));
                TextView textView = new TextView(mainActivity);
                textView.setText(r7.c("about_credits_title"));
                textView.setTextColor(-1);
                textView.setTextSize(16.5f);
                textView.setTypeface(ad0.m(700));
                linearLayoutK.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
                TextView textView2 = new TextView(mainActivity);
                textView2.setText(r7.c("done"));
                textView2.setTextColor(mainActivity.d);
                textView2.setTextSize(13.0f);
                textView2.setTypeface(ad0.m(700));
                GradientDrawable gradientDrawableJ = z1.j(textView2, ad0.f(mainActivity, 12.0f), ad0.f(mainActivity, 6.0f), ad0.f(mainActivity, 12.0f), ad0.f(mainActivity, 6.0f));
                gradientDrawableJ.setCornerRadius(ad0.f(mainActivity, 99.0f));
                gradientDrawableJ.setColor((mainActivity.d & 16777215) | 570425344);
                gradientDrawableJ.setStroke(Math.max(1, ad0.f(mainActivity, 0.75f)), (16777215 & mainActivity.d) | 1426063360);
                textView2.setBackground(gradientDrawableJ);
                textView2.setOnClickListener(new zf0(dialog, 3));
                linearLayoutK.addView(textView2);
                linearLayout.addView(linearLayoutK);
                ScrollView scrollView = new ScrollView(mainActivity);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                LinearLayout linearLayout2 = new LinearLayout(mainActivity);
                linearLayout2.setOrientation(1);
                linearLayout2.setPadding(0, ad0.f(mainActivity, 2.0f), 0, ad0.f(mainActivity, 8.0f));
                TextView textView3 = new TextView(mainActivity);
                textView3.setText(r7.c("about_credits_intro"));
                textView3.setTextColor(-1191182337);
                textView3.setTextSize(11.5f);
                textView3.setLineSpacing(ad0.f(mainActivity, 2.0f), 1.0f);
                textView3.setTypeface(ad0.m(400));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = ad0.f(mainActivity, 12.0f);
                linearLayout2.addView(textView3, layoutParams);
                linearLayout2.addView(mainActivity.U1(r7.c("about_credits_oss_sec")));
                String[][] strArr = {new String[]{"PhotonCamera LUT Collection", "Apache License 2.0", "Bundled film & color-science .cube LUT profiles adapted under Apache-2.0."}, new String[]{"TensorFlow Lite & MediaPipe", "Apache License 2.0", "On-device neural inference runtime for AI Compose, Portrait Matting & Depth."}, new String[]{"Depth Anything V2", "Apache License 2.0", "Monocular depth estimation model for Cinematic AI depth blur."}, new String[]{"MiDaS Depth Estimation", "MIT License", "Lightweight monocular depth estimation engine (Intel ISL)."}, new String[]{"Inter Typeface (Rasmus Andersson)", "SIL Open Font License 1.1", "Optional UI sans-serif font family selectable alongside System Default font."}, new String[]{"millkivey/liquid-glass", "MIT License", "Optical refraction, squircle bevel & chromatic dispersion math inspiration."}};
                for (int i = 0; i < 6; i++) {
                    String[] strArr2 = strArr[i];
                    linearLayout2.addView(mainActivity.T1(strArr2[0], strArr2[1], strArr2[2]));
                }
                linearLayout2.addView(new View(mainActivity), new LinearLayout.LayoutParams(1, ad0.f(mainActivity, 10.0f)));
                linearLayout2.addView(mainActivity.U1(r7.c("about_credits_tm_sec")));
                String[][] strArr3 = {new String[]{"Leica Camera AG", "Trademark", "Leica watermark & color-profile labels are inspired by classic optical aesthetics. Not affiliated with or endorsed by Leica Camera AG."}, new String[]{"Hasselblad (XPAN)", "Trademark", "XPAN 65:24 panoramic framing mode honors the classic panoramic film format. Not affiliated with Victor Hasselblad AB."}, new String[]{"Kodak, Fujifilm & Polaroid", "Trademarks", "Classic film emulation LUTs and instant-frame watermark styles pay tribute to analog photography heritage."}, new String[]{"Sony, Panasonic, Canon & Apple", "LOG Profiles", "S-Log3, V-Log, C-Log3, and Apple Log refer to standardized logarithmic transfer curves for color grading interoperability."}, new String[]{"Google / GCam Community", "XML Format", "GCam XML import provides compatibility with community-shared tuning profiles."}};
                for (int i2 = 0; i2 < 5; i2++) {
                    String[] strArr4 = strArr3[i2];
                    linearLayout2.addView(mainActivity.T1(strArr4[0], strArr4[1], strArr4[2]));
                }
                TextView textView4 = new TextView(mainActivity);
                textView4.setText(r7.c("about_all_rights") + "\n" + r7.c("about_credits_disclaimer"));
                textView4.setTextColor(-1962934273);
                textView4.setTextSize(10.5f);
                textView4.setGravity(17);
                textView4.setLineSpacing((float) ad0.f(mainActivity, 2.0f), 1.0f);
                textView4.setTypeface(ad0.m(500));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = ad0.f(mainActivity, 12.0f);
                linearLayout2.addView(textView4, layoutParams2);
                scrollView.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
                linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1, 17));
                dialog.setContentView(frameLayout);
                dialog.show();
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity.i4();
                break;
            case 2:
                CaptureResult.Key key3 = MainActivity.Gb;
                mainActivity.k4();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key4 = MainActivity.Gb;
                mainActivity.F2();
                break;
            case 4:
                CaptureResult.Key key5 = MainActivity.Gb;
                mainActivity.F2();
                break;
            case 5:
                mainActivity.X2 = 0;
                if (mainActivity.q1() && mainActivity.T2 != 0) {
                    mainActivity.T2 = 1;
                }
                mainActivity.q3();
                mainActivity.e3();
                mainActivity.X2(false);
                break;
            case 6:
                CaptureResult.Key key6 = MainActivity.Gb;
                mainActivity.v3("");
                break;
            case 7:
                mainActivity.X2 = 1;
                if (mainActivity.q1() && mainActivity.T2 != 0) {
                    mainActivity.T2 = 2;
                }
                mainActivity.q3();
                mainActivity.e3();
                mainActivity.X2(false);
                break;
            case 8:
                CaptureResult.Key key7 = MainActivity.Gb;
                mainActivity.y2(2);
                break;
            case 9:
                CaptureResult.Key key8 = MainActivity.Gb;
                mainActivity.y2(12);
                break;
            case 10:
                CaptureResult.Key key9 = MainActivity.Gb;
                mainActivity.y2(16);
                break;
            case 11:
                CaptureResult.Key key10 = MainActivity.Gb;
                mainActivity.x2();
                break;
            case 12:
                CaptureResult.Key key11 = MainActivity.Gb;
                mainActivity.m1();
                mainActivity.C4();
                break;
            case 13:
                CaptureResult.Key key12 = MainActivity.Gb;
                mainActivity.y2(20);
                break;
            case 14:
                CaptureResult.Key key13 = MainActivity.Gb;
                mainActivity.m1();
                mainActivity.z3(!mainActivity.Qa);
                break;
            case 15:
                CaptureResult.Key key14 = MainActivity.Gb;
                mainActivity.y2(11);
                break;
            case 16:
                CaptureResult.Key key15 = MainActivity.Gb;
                mainActivity.y2(2);
                break;
            case 17:
                CaptureResult.Key key16 = MainActivity.Gb;
                mainActivity.y2(8);
                break;
            case 18:
                CaptureResult.Key key17 = MainActivity.Gb;
                mainActivity.y2(5);
                break;
            case 19:
                CaptureResult.Key key18 = MainActivity.Gb;
                mainActivity.y2(3);
                break;
            case 20:
                CaptureResult.Key key19 = MainActivity.Gb;
                mainActivity.y2(9);
                break;
            case 21:
                CaptureResult.Key key20 = MainActivity.Gb;
                mainActivity.y2(6);
                break;
            case 22:
                CaptureResult.Key key21 = MainActivity.Gb;
                mainActivity.y2(13);
                break;
            case 23:
                CaptureResult.Key key22 = MainActivity.Gb;
                mainActivity.y2(12);
                break;
            case 24:
                CaptureResult.Key key23 = MainActivity.Gb;
                mainActivity.y2(10);
                break;
            case 25:
                CaptureResult.Key key24 = MainActivity.Gb;
                mainActivity.y2(17);
                break;
            case 26:
                CaptureResult.Key key25 = MainActivity.Gb;
                mainActivity.x2();
                break;
            case 27:
                CaptureResult.Key key26 = MainActivity.Gb;
                mainActivity.y2(11);
                break;
            case 28:
                CaptureResult.Key key27 = MainActivity.Gb;
                mainActivity.x2();
                break;
            default:
                CaptureResult.Key key28 = MainActivity.Gb;
                mainActivity.y2(11);
                break;
        }
    }
}
