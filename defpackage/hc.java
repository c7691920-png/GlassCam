package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlassPreviewCard;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hc implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hc(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        final int i = 2;
        final int i2 = 1;
        final int i3 = 0;
        switch (this.a) {
            case 0:
                ad adVar = (ad) this.b;
                adVar.getClass();
                yh.m(view, 0);
                if (adVar.m != 0) {
                    adVar.k(0);
                    return;
                }
                mh0 mh0Var = (mh0) this.c;
                CaptureResult.Key key = MainActivity.Gb;
                mh0Var.a.a0();
                return;
            case 1:
                ad adVar2 = (ad) this.b;
                Context context = (Context) this.c;
                adVar2.getClass();
                yh.m(view, 0);
                int i4 = s61.a;
                synchronized (s61.class) {
                    s61.a = 100;
                    s61.b = 0;
                    s61.c = 50;
                    s61.d = 1;
                    s61.e = true;
                    s61.f = true;
                    s61.c(context);
                }
                adVar2.r();
                return;
            case 2:
                ps psVar = rs.e;
                vt vtVar = (vt) this.b;
                vtVar.getClass();
                yh.m(view, 1);
                psVar.a = !psVar.a;
                ((y1) this.c).run();
                rs.k(vtVar.getContext());
                mh0 mh0Var2 = vtVar.d;
                if (mh0Var2 != null) {
                    mh0Var2.c();
                }
                vtVar.l();
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                vt vtVar2 = (vt) this.b;
                vtVar2.getClass();
                yh.m(view, 0);
                rs.k(vtVar2.getContext());
                mh0 mh0Var3 = (mh0) this.c;
                if (mh0Var3 != null) {
                    CaptureResult.Key key2 = MainActivity.Gb;
                    mh0Var3.a.Z();
                    return;
                }
                return;
            case 4:
                vt vtVar3 = (vt) this.b;
                vtVar3.getClass();
                yh.m(view, 1);
                float[] fArrA = rs.d.a(((int[]) this.c)[0]);
                for (int i5 = 0; i5 < 5; i5++) {
                    fArrA[i5] = i5 * 0.25f;
                }
                vtVar3.x.invalidate();
                rs.k(vtVar3.getContext());
                vtVar3.l();
                return;
            case 5:
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity = (MainActivity) this.b;
                mainActivity.getClass();
                q7 q7Var = (q7) this.c;
                r7.o((String) q7Var.e);
                mainActivity.getSharedPreferences("smoothcam_prefs", 0).edit().putString("app_lang", (String) q7Var.e).apply();
                mainActivity.v();
                mainActivity.X2(false);
                return;
            case 6:
                MainActivity mainActivity2 = (MainActivity) this.b;
                mainActivity2.a7.h((LiquidGlass$GlassMode) this.c);
                mainActivity2.U2();
                mainActivity2.u4();
                LiquidGlassPreviewCard liquidGlassPreviewCard = mainActivity2.d8;
                if (liquidGlassPreviewCard != null) {
                    liquidGlassPreviewCard.c();
                }
                mainActivity2.q3();
                return;
            case 7:
                CaptureResult.Key key4 = MainActivity.Gb;
                final MainActivity mainActivity3 = (MainActivity) this.b;
                mainActivity3.getClass();
                yh.m(view, 0);
                mainActivity3.A0();
                LinearLayout linearLayout = (LinearLayout) this.c;
                if (mainActivity3.isFinishing() || mainActivity3.isDestroyed()) {
                    return;
                }
                List<se0> listJ = ue0.j(mainActivity3);
                ArrayList<se0> arrayList = new ArrayList();
                Iterator it = listJ.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    LinkedHashSet linkedHashSet = mainActivity3.U5;
                    if (!zHasNext) {
                        LinearLayout linearLayout2 = new LinearLayout(mainActivity3);
                        linearLayout2.setOrientation(1);
                        linearLayout2.setPadding(ad0.f(mainActivity3, 6.0f), ad0.f(mainActivity3, 6.0f), ad0.f(mainActivity3, 6.0f), ad0.f(mainActivity3, 6.0f));
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(-182838754);
                        gradientDrawable.setCornerRadius(ad0.f(mainActivity3, 18.0f));
                        gradientDrawable.setStroke(Math.max(1, ad0.f(mainActivity3, 0.9f)), 956301311);
                        linearLayout2.setBackground(gradientDrawable);
                        linearLayout2.setElevation(ad0.f(mainActivity3, 14.0f));
                        int iMin = Math.min(ad0.f(mainActivity3, 290.0f), Math.round(mainActivity3.getResources().getDisplayMetrics().heightPixels * 0.42f));
                        th0 th0Var = new th0(mainActivity3, iMin, 3);
                        th0Var.setVerticalScrollBarEnabled(true);
                        th0Var.setOverScrollMode(2);
                        LinearLayout linearLayout3 = new LinearLayout(mainActivity3);
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(mainActivity3.d2(r7.c("lut_off"), mainActivity3.R5.isEmpty(), false, false, new kg0(mainActivity3, 0), null, null));
                        if (!arrayList.isEmpty()) {
                            linearLayout3.addView(mainActivity3.e2(r7.c("lut_favorites")));
                            for (final se0 se0Var : arrayList) {
                                String str = se0Var.b;
                                boolean zEquals = se0Var.a.equals(mainActivity3.R5);
                                View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: lg0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        se0 se0Var2 = se0Var;
                                        MainActivity mainActivity4 = mainActivity3;
                                        switch (i3) {
                                            case 0:
                                                CaptureResult.Key key5 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var2.a);
                                                break;
                                            case 1:
                                                CaptureResult.Key key6 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var2.a);
                                                break;
                                            case 2:
                                                CaptureResult.Key key7 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var2);
                                                break;
                                            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                                CaptureResult.Key key8 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var2.a);
                                                break;
                                            case 4:
                                                CaptureResult.Key key9 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var2.a);
                                                break;
                                            default:
                                                CaptureResult.Key key10 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var2);
                                                break;
                                        }
                                    }
                                };
                                View.OnClickListener onClickListener3 = new View.OnClickListener() { // from class: lg0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        se0 se0Var2 = se0Var;
                                        MainActivity mainActivity4 = mainActivity3;
                                        switch (i2) {
                                            case 0:
                                                CaptureResult.Key key5 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var2.a);
                                                break;
                                            case 1:
                                                CaptureResult.Key key6 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var2.a);
                                                break;
                                            case 2:
                                                CaptureResult.Key key7 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var2);
                                                break;
                                            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                                CaptureResult.Key key8 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var2.a);
                                                break;
                                            case 4:
                                                CaptureResult.Key key9 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var2.a);
                                                break;
                                            default:
                                                CaptureResult.Key key10 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var2);
                                                break;
                                        }
                                    }
                                };
                                boolean z = se0Var.c;
                                linearLayout3.addView(mainActivity3.d2(str, zEquals, true, z, onClickListener2, onClickListener3, z ? new View.OnClickListener() { // from class: lg0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        se0 se0Var2 = se0Var;
                                        MainActivity mainActivity4 = mainActivity3;
                                        switch (i) {
                                            case 0:
                                                CaptureResult.Key key5 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var2.a);
                                                break;
                                            case 1:
                                                CaptureResult.Key key6 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var2.a);
                                                break;
                                            case 2:
                                                CaptureResult.Key key7 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var2);
                                                break;
                                            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                                CaptureResult.Key key8 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var2.a);
                                                break;
                                            case 4:
                                                CaptureResult.Key key9 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var2.a);
                                                break;
                                            default:
                                                CaptureResult.Key key10 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var2);
                                                break;
                                        }
                                    }
                                } : null));
                                i3 = 0;
                            }
                        }
                        if (!listJ.isEmpty()) {
                            linearLayout3.addView(mainActivity3.e2(r7.c("lut_all") + " (" + listJ.size() + ")"));
                            for (final se0 se0Var2 : listJ) {
                                boolean zContains = linkedHashSet.contains(se0Var2.a);
                                boolean zEquals2 = se0Var2.a.equals(mainActivity3.R5);
                                final int i6 = 3;
                                View.OnClickListener onClickListener4 = new View.OnClickListener() { // from class: lg0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        se0 se0Var3 = se0Var2;
                                        MainActivity mainActivity4 = mainActivity3;
                                        switch (i6) {
                                            case 0:
                                                CaptureResult.Key key5 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var3.a);
                                                break;
                                            case 1:
                                                CaptureResult.Key key6 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var3.a);
                                                break;
                                            case 2:
                                                CaptureResult.Key key7 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var3);
                                                break;
                                            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                                CaptureResult.Key key8 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var3.a);
                                                break;
                                            case 4:
                                                CaptureResult.Key key9 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var3.a);
                                                break;
                                            default:
                                                CaptureResult.Key key10 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var3);
                                                break;
                                        }
                                    }
                                };
                                final int i7 = 4;
                                View.OnClickListener onClickListener5 = new View.OnClickListener() { // from class: lg0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        se0 se0Var3 = se0Var2;
                                        MainActivity mainActivity4 = mainActivity3;
                                        switch (i7) {
                                            case 0:
                                                CaptureResult.Key key5 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var3.a);
                                                break;
                                            case 1:
                                                CaptureResult.Key key6 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var3.a);
                                                break;
                                            case 2:
                                                CaptureResult.Key key7 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var3);
                                                break;
                                            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                                CaptureResult.Key key8 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.w3(se0Var3.a);
                                                break;
                                            case 4:
                                                CaptureResult.Key key9 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.B4(se0Var3.a);
                                                break;
                                            default:
                                                CaptureResult.Key key10 = MainActivity.Gb;
                                                mainActivity4.A0();
                                                mainActivity4.p0(se0Var3);
                                                break;
                                        }
                                    }
                                };
                                boolean z2 = se0Var2.c;
                                if (z2) {
                                    final int i8 = 5;
                                    onClickListener = new View.OnClickListener() { // from class: lg0
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            se0 se0Var3 = se0Var2;
                                            MainActivity mainActivity4 = mainActivity3;
                                            switch (i8) {
                                                case 0:
                                                    CaptureResult.Key key5 = MainActivity.Gb;
                                                    mainActivity4.A0();
                                                    mainActivity4.w3(se0Var3.a);
                                                    break;
                                                case 1:
                                                    CaptureResult.Key key6 = MainActivity.Gb;
                                                    mainActivity4.A0();
                                                    mainActivity4.B4(se0Var3.a);
                                                    break;
                                                case 2:
                                                    CaptureResult.Key key7 = MainActivity.Gb;
                                                    mainActivity4.A0();
                                                    mainActivity4.p0(se0Var3);
                                                    break;
                                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                                    CaptureResult.Key key8 = MainActivity.Gb;
                                                    mainActivity4.A0();
                                                    mainActivity4.w3(se0Var3.a);
                                                    break;
                                                case 4:
                                                    CaptureResult.Key key9 = MainActivity.Gb;
                                                    mainActivity4.A0();
                                                    mainActivity4.B4(se0Var3.a);
                                                    break;
                                                default:
                                                    CaptureResult.Key key10 = MainActivity.Gb;
                                                    mainActivity4.A0();
                                                    mainActivity4.p0(se0Var3);
                                                    break;
                                            }
                                        }
                                    };
                                } else {
                                    onClickListener = null;
                                }
                                linearLayout3.addView(mainActivity3.d2(se0Var2.b, zEquals2, zContains, z2, onClickListener4, onClickListener5, onClickListener));
                            }
                        }
                        th0Var.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
                        linearLayout2.addView(th0Var, new LinearLayout.LayoutParams(-1, -2));
                        View view2 = new View(mainActivity3);
                        view2.setBackgroundColor(587202559);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, ad0.f(mainActivity3, 0.75f)));
                        layoutParams.setMargins(ad0.f(mainActivity3, 8.0f), ad0.f(mainActivity3, 4.0f), ad0.f(mainActivity3, 8.0f), ad0.f(mainActivity3, 4.0f));
                        linearLayout2.addView(view2, layoutParams);
                        TextView textView = new TextView(mainActivity3);
                        textView.setText(r7.c("lut_import_zip_hint"));
                        textView.setTextColor(mainActivity3.d);
                        textView.setTextSize(12.5f);
                        textView.setTypeface(ad0.m(700));
                        textView.setGravity(17);
                        textView.setPadding(ad0.f(mainActivity3, 10.0f), ad0.f(mainActivity3, 9.0f), ad0.f(mainActivity3, 10.0f), ad0.f(mainActivity3, 9.0f));
                        textView.setOnClickListener(new kg0(mainActivity3, 1));
                        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-1, -2));
                        int iMax = Math.max(ad0.f(mainActivity3, 236.0f), Math.min(ad0.f(mainActivity3, 310.0f), ad0.f(mainActivity3, 48.0f) + linearLayout.getWidth()));
                        final PopupWindow popupWindow = new PopupWindow((View) linearLayout2, iMax, -2, true);
                        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                        popupWindow.setOutsideTouchable(true);
                        popupWindow.setElevation(ad0.f(mainActivity3, 14.0f));
                        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: mg0
                            @Override // android.widget.PopupWindow.OnDismissListener
                            public final void onDismiss() {
                                MainActivity mainActivity4 = mainActivity3;
                                if (mainActivity4.p1 == popupWindow) {
                                    mainActivity4.p1 = null;
                                }
                            }
                        });
                        mainActivity3.p1 = popupWindow;
                        int[] iArr = new int[2];
                        linearLayout.getLocationOnScreen(iArr);
                        int i9 = mainActivity3.getResources().getDisplayMetrics().heightPixels;
                        linearLayout2.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(ad0.f(mainActivity3, 70.0f) + iMin, Integer.MIN_VALUE));
                        int measuredHeight = linearLayout2.getMeasuredHeight();
                        try {
                            if (iArr[1] + linearLayout.getHeight() + measuredHeight + ad0.f(mainActivity3, 16.0f) <= i9 || iArr[1] <= ad0.f(mainActivity3, 24.0f) + measuredHeight) {
                                popupWindow.showAsDropDown(linearLayout, 0, ad0.f(mainActivity3, 6.0f));
                            } else {
                                popupWindow.showAsDropDown(linearLayout, 0, -(linearLayout.getHeight() + measuredHeight + ad0.f(mainActivity3, 6.0f)));
                            }
                            return;
                        } catch (Exception unused) {
                            mainActivity3.p1 = null;
                            return;
                        }
                    }
                    se0 se0Var3 = (se0) it.next();
                    if (linkedHashSet.contains(se0Var3.a)) {
                        arrayList.add(se0Var3);
                    }
                }
                break;
            case 8:
                CaptureResult.Key key5 = MainActivity.Gb;
                ((uf0) this.b).run();
                sf0 sf0Var = (sf0) this.c;
                if (sf0Var != null) {
                    sf0Var.run();
                    return;
                }
                return;
            case 9:
                MainActivity mainActivity4 = (MainActivity) this.b;
                si0 si0Var = (si0) this.c;
                if (mainActivity4.M6 != si0Var) {
                    mainActivity4.M6 = si0Var;
                    mainActivity4.a4 = false;
                    mainActivity4.Z3 = false;
                    mainActivity4.b4 = false;
                    mainActivity4.c4 = false;
                    mainActivity4.d4 = false;
                    if (!mainActivity4.M6.d.contains(Integer.valueOf(mainActivity4.N6))) {
                        mainActivity4.N6 = mainActivity4.M6.d.contains(30) ? 30 : ((Integer) r71.c(1, mainActivity4.M6.d)).intValue();
                    }
                    mainActivity4.m2(mainActivity4.M6, mainActivity4.N6);
                    mainActivity4.T();
                    mainActivity4.e3();
                    if (mainActivity4.o6) {
                        mainActivity4.c3();
                    }
                    if (!mainActivity4.w4()) {
                        mainActivity4.m4();
                    }
                }
                mainActivity4.X2(false);
                return;
            default:
                b bVar = (b) this.b;
                bVar.getClass();
                ((dp0) this.c).k.setEnabled(false);
                if (!bVar.d) {
                    bVar.h.animate().alpha(0.0f).setDuration(ad0.a(260L)).withEndAction(new vo0(bVar, 4)).start();
                    return;
                }
                MainActivity mainActivity5 = bVar.c.a;
                mainActivity5.o5 = false;
                jc0 jc0Var = mainActivity5.a7;
                if (jc0Var != null) {
                    jc0Var.D = false;
                }
                mainActivity5.i3();
                if (mainActivity5.b7.isAvailable()) {
                    mainActivity5.w2(null);
                }
                fp0 fp0Var = new fp0(bVar.a);
                bVar.h.addView(fp0Var, b.j());
                bVar.h.setBackgroundColor(0);
                bVar.k.animate().alpha(0.0f).setDuration(140L).withEndAction(new vo0(bVar, 2)).start();
                vo0 vo0Var = new vo0(bVar, 3);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                fp0Var.k = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(3600L);
                fp0Var.k.setInterpolator(new LinearInterpolator());
                fp0Var.k.addUpdateListener(new cm(fp0Var, 6));
                fp0Var.k.addListener(new dm(4, vo0Var));
                fp0Var.k.start();
                return;
        }
    }

    public /* synthetic */ hc(vt vtVar, y1 y1Var) {
        this.a = 2;
        float[] fArr = rs.a;
        this.b = vtVar;
        this.c = y1Var;
    }

    public /* synthetic */ hc(vt vtVar, int[] iArr) {
        this.a = 4;
        float[] fArr = rs.a;
        this.b = vtVar;
        this.c = iArr;
    }
}
