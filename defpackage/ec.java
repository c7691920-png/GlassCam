package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ellioxf.smoothcam.ColorWheelView;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$PhotoProgressView;
import com.ellioxf.smoothcam.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ float f;
    public final /* synthetic */ KeyEvent.Callback g;

    public /* synthetic */ ec(KeyEvent.Callback callback, int i, float f, int i2) {
        this.d = i2;
        this.g = callback;
        this.e = i;
        this.f = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wc wcVar;
        LiquidGlass$PhotoProgressView liquidGlass$PhotoProgressView;
        int i = 0;
        switch (this.d) {
            case 0:
                ad adVar = (ad) this.g;
                int i2 = this.e;
                if (i2 == 1) {
                    adVar.q();
                } else if (i2 == 2) {
                    adVar.p();
                } else {
                    ArrayList arrayList = adVar.k;
                    HashMap map = adVar.j;
                    HashMap map2 = adVar.i;
                    LinearLayout linearLayout = adVar.g;
                    TextView textView = adVar.f;
                    int i3 = -2;
                    float f = 16.0f;
                    float f2 = 18.0f;
                    if (i2 == 3) {
                        if (adVar.m == 3) {
                            textView.setText(r7.c("set_lang_title"));
                            textView.setTypeface(ad0.m(700));
                            linearLayout.removeAllViews();
                            map2.clear();
                            map.clear();
                            arrayList.clear();
                            Context context = adVar.getContext();
                            String str = r7.a;
                            ViewGroup viewGroupA = adVar.A();
                            ArrayList arrayList2 = new ArrayList();
                            int i4 = 0;
                            while (true) {
                                q7[] q7VarArr = r7.c;
                                if (i4 < 27) {
                                    q7 q7Var = q7VarArr[i4];
                                    LinearLayout linearLayout2 = new LinearLayout(context);
                                    linearLayout2.setOrientation(i);
                                    linearLayout2.setGravity(16);
                                    linearLayout2.setMinimumHeight(adVar.u(50.0f));
                                    linearLayout2.setPadding(adVar.u(f2), adVar.u(10.0f), adVar.u(f), adVar.u(10.0f));
                                    TextView textView2 = new TextView(context);
                                    textView2.setText("auto".equals((String) q7Var.e) ? r7.c("lang_auto_system") : (String) q7Var.f);
                                    textView2.setTextColor(-1);
                                    textView2.setTextSize(15.5f);
                                    textView2.setTypeface(ad0.m(500));
                                    linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, i3, 1.0f));
                                    TextView textView3 = new TextView(context);
                                    textView3.setText("✓");
                                    textView3.setTextColor(-16087809);
                                    textView3.setTextSize(17.0f);
                                    textView3.setTypeface(ad0.m(700));
                                    textView3.setVisibility(((String) q7Var.e).equals(str) ? 0 : 4);
                                    arrayList2.add(textView3);
                                    linearLayout2.addView(textView3, new LinearLayout.LayoutParams(i3, i3));
                                    int i5 = i4;
                                    ArrayList arrayList3 = arrayList2;
                                    ViewGroup viewGroup = viewGroupA;
                                    int i6 = i3;
                                    linearLayout2.setOnClickListener(new fc(adVar, arrayList2, i5, (Object) q7Var, 1));
                                    viewGroup.addView(linearLayout2, new LinearLayout.LayoutParams(-1, i6));
                                    i4 = i5 + 1;
                                    if (i4 < 27) {
                                        View view = new View(context);
                                        view.setBackgroundColor(385875967);
                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, adVar.u(0.5f)));
                                        layoutParams.leftMargin = adVar.u(18.0f);
                                        viewGroup.addView(view, layoutParams);
                                    }
                                    viewGroupA = viewGroup;
                                    i3 = i6;
                                    arrayList2 = arrayList3;
                                    f2 = 18.0f;
                                    f = 16.0f;
                                    i = 0;
                                }
                            }
                        }
                    } else if (i2 == 4) {
                        if (adVar.m == 4 && (wcVar = adVar.l) != null) {
                            textView.setText(r7.c("set_accent_title"));
                            textView.setTypeface(ad0.m(700));
                            linearLayout.removeAllViews();
                            map2.clear();
                            map.clear();
                            arrayList.clear();
                            Context context2 = adVar.getContext();
                            LinearLayout linearLayoutA = adVar.A();
                            linearLayoutA.setGravity(1);
                            linearLayoutA.setPadding(adVar.u(14.0f), adVar.u(16.0f), adVar.u(14.0f), adVar.u(18.0f));
                            int[] iArr = {-10742, -16087809, -13318311, -51361, -4236558, -24822, -10169601, -1};
                            LinearLayout linearLayout3 = new LinearLayout(context2);
                            linearLayout3.setOrientation(0);
                            linearLayout3.setGravity(17);
                            ArrayList arrayList4 = new ArrayList();
                            ColorWheelView colorWheelView = new ColorWheelView(context2);
                            colorWheelView.setColor(wcVar.D);
                            ob obVar = new ob(adVar, wcVar, arrayList4, iArr, 1);
                            int i7 = 0;
                            for (int i8 = 8; i7 < i8; i8 = 8) {
                                int i9 = iArr[i7];
                                View view2 = new View(context2);
                                arrayList4.add(view2);
                                view2.setOnClickListener(new fc(adVar, i9, colorWheelView, obVar));
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(adVar.u(30.0f), adVar.u(30.0f));
                                layoutParams2.setMargins(adVar.u(5.0f), adVar.u(4.0f), adVar.u(5.0f), adVar.u(4.0f));
                                linearLayout3.addView(view2, layoutParams2);
                                i7++;
                            }
                            obVar.run();
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams3.bottomMargin = adVar.u(14.0f);
                            linearLayoutA.addView(linearLayout3, layoutParams3);
                            colorWheelView.setOnColorSelectedListener(new jc(1, adVar, obVar));
                            linearLayoutA.addView(colorWheelView, new LinearLayout.LayoutParams(adVar.u(200.0f), adVar.u(200.0f)));
                            adVar.a(r7.c("set_accent_desc"));
                        }
                    } else if (i2 == 5) {
                        adVar.r();
                    } else {
                        adVar.o();
                    }
                }
                ScrollView scrollView = adVar.h;
                scrollView.scrollTo(0, 0);
                scrollView.setTranslationX(this.f);
                scrollView.setScaleX(0.985f);
                scrollView.setScaleY(0.985f);
                scrollView.animate().alpha(1.0f).translationX(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(290L)).setInterpolator(ad0.g).withLayer().start();
                break;
            case 1:
                GalleryActivity galleryActivity = (GalleryActivity) this.g;
                if (galleryActivity.L2 != null && galleryActivity.M2 != null) {
                    int i10 = this.e;
                    float f3 = this.f;
                    if (i10 >= 0) {
                        ArrayList<int[]> arrayList5 = galleryActivity.g3;
                        if (!arrayList5.isEmpty()) {
                            int i11 = ((int[]) r71.c(1, arrayList5))[0];
                            for (int[] iArr2 : arrayList5) {
                                if (iArr2[2] >= i10) {
                                    i11 = iArr2[0];
                                    int iMax = Math.max(0, galleryActivity.M2.getHeight() - galleryActivity.L2.getHeight());
                                    int iMax2 = Math.max(0, Math.min(iMax, Math.round(i11 - f3)));
                                    galleryActivity.L2.scrollTo(0, iMax2);
                                    galleryActivity.I(iMax2, iMax);
                                }
                            }
                            int iMax3 = Math.max(0, galleryActivity.M2.getHeight() - galleryActivity.L2.getHeight());
                            int iMax4 = Math.max(0, Math.min(iMax3, Math.round(i11 - f3)));
                            galleryActivity.L2.scrollTo(0, iMax4);
                            galleryActivity.I(iMax4, iMax3);
                        }
                    }
                    galleryActivity.M2.setPivotY(Math.max(0.0f, galleryActivity.L2.getScrollY() + f3));
                    galleryActivity.M2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.g).withEndAction(new qy(galleryActivity, 2)).start();
                    break;
                }
                break;
            default:
                MainActivity mainActivity = (MainActivity) this.g;
                int i12 = this.e;
                float f4 = this.f;
                if (i12 == mainActivity.N3.get() && mainActivity.M3 && (liquidGlass$PhotoProgressView = mainActivity.S3) != null && liquidGlass$PhotoProgressView.n) {
                    float fMax = Math.max(0.08f, Math.min(1.0f, f4));
                    if (fMax > liquidGlass$PhotoProgressView.j) {
                        liquidGlass$PhotoProgressView.j = fMax;
                    }
                    liquidGlass$PhotoProgressView.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ec(MainActivity mainActivity, int i, float f, String str) {
        this.d = 2;
        this.g = mainActivity;
        this.e = i;
        this.f = f;
    }
}
