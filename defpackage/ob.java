package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ob implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ob(vt vtVar, TextView textView, String str, String str2) {
        this.d = 2;
        this.g = vtVar;
        this.h = textView;
        this.e = str;
        this.f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yn ynVar;
        String str;
        int i = 10;
        Object obj = this.h;
        Object obj2 = this.g;
        int i2 = 0;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (this.d) {
            case 0:
                String str2 = (String) obj4;
                Context context = (Context) obj2;
                Uri uri = (Uri) obj;
                String str3 = (String) obj3;
                try {
                    if (str2 != null) {
                        Toast.makeText(context.getApplicationContext(), "Tersimpan: ".concat(str2), 1).show();
                    } else {
                        Toast.makeText(context.getApplicationContext(), "Gagal menulis file Dump EIS", 1).show();
                    }
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (!activity.isFinishing()) {
                            if (activity.isDestroyed()) {
                            }
                            break;
                        }
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    if (uri != null) {
                        intent.putExtra("android.intent.extra.STREAM", uri);
                        try {
                            intent.setClipData(ClipData.newRawUri("", uri));
                            break;
                        } catch (Throwable unused) {
                        }
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("android.intent.extra.TEXT", str3);
                    }
                    Intent intentCreateChooser = Intent.createChooser(intent, "Share EIS Dump");
                    if (!(context instanceof Activity)) {
                        intentCreateChooser.addFlags(268435456);
                    }
                    context.startActivity(intentCreateChooser);
                } catch (Throwable unused2) {
                    if (uri != null) {
                        try {
                            Intent intent2 = new Intent("android.intent.action.SEND");
                            intent2.setType("text/plain");
                            intent2.putExtra("android.intent.extra.TEXT", str3);
                            Intent intentCreateChooser2 = Intent.createChooser(intent2, "Share EIS Dump");
                            if (!(context instanceof Activity)) {
                                intentCreateChooser2.addFlags(268435456);
                            }
                            context.startActivity(intentCreateChooser2);
                            return;
                        } catch (Throwable unused3) {
                            return;
                        }
                    }
                    return;
                }
                break;
            case 1:
                ad adVar = (ad) obj4;
                wc wcVar = adVar.l;
                int i3 = wcVar != null ? wcVar.D : ((wc) obj3).D;
                int i4 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) obj2;
                    if (i4 < arrayList.size()) {
                        int[] iArr = (int[]) obj;
                        boolean z = iArr[i4] == i3;
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(1);
                        gradientDrawable.setColor(iArr[i4]);
                        gradientDrawable.setStroke(adVar.u(z ? 2.8f : 1.0f), z ? -1 : 1157627903);
                        ((View) arrayList.get(i4)).setBackground(gradientDrawable);
                        i4++;
                    }
                    break;
                }
                break;
            case 2:
                vt vtVar = (vt) obj2;
                vtVar.getClass();
                TextView textView = (TextView) obj;
                textView.setEnabled(true);
                textView.setText(r7.c("exp_save_apply_lut"));
                Toast.makeText(vtVar.getContext(), r7.b("exp_lut_saved_fmt", (String) obj4), 0).show();
                mh0 mh0Var = vtVar.d;
                if (mh0Var != null) {
                    String str4 = (String) obj3;
                    MainActivity mainActivity = mh0Var.a;
                    if (str4 != null && !str4.isEmpty()) {
                        if (mainActivity.S5 <= 0) {
                            mainActivity.S5 = 100;
                        }
                        mainActivity.T5 = str4;
                        mainActivity.w3(str4);
                    }
                    CaptureResult.Key key = MainActivity.Gb;
                    mainActivity.Z();
                    mainActivity.a0();
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                vt vtVar2 = (vt) obj4;
                vtVar2.getClass();
                int i5 = 0;
                while (i5 < 4) {
                    boolean z2 = i5 == ((int[]) obj3)[0];
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setCornerRadius(vtVar2.e(14.0f));
                    int[] iArr2 = (int[]) obj2;
                    gradientDrawable2.setColor(z2 ? iArr2[i5] : -13882322);
                    ArrayList arrayList2 = (ArrayList) obj;
                    ((TextView) arrayList2.get(i5)).setBackground(gradientDrawable2);
                    ((TextView) arrayList2.get(i5)).setTextColor(z2 ? i5 == 0 ? -16777216 : -1 : iArr2[i5]);
                    i5++;
                }
                break;
            case 4:
                b bVar = (b) obj4;
                int i6 = ((hp0) obj3).l;
                int i7 = 0;
                while (i7 < 3) {
                    boolean z3 = i7 == i6;
                    GradientDrawable[] gradientDrawableArr = (GradientDrawable[]) obj2;
                    gradientDrawableArr[i7].setColor(z3 ? 687855114 : -15461354);
                    int i8 = -10742;
                    gradientDrawableArr[i7].setStroke(Math.max(1, ad0.f(bVar.a, 1.0f)), z3 ? -10742 : -14013907);
                    TextView textView2 = ((TextView[]) obj)[i7];
                    if (!z3) {
                        i8 = -4671298;
                    }
                    textView2.setTextColor(i8);
                    i7++;
                }
                break;
            default:
                b bVar2 = (b) obj4;
                bVar2.getClass();
                if (((boolean[]) obj3)[0] && (ynVar = ((yn[]) obj2)[0]) != null) {
                    bVar2.c.a(ynVar, bVar2.d);
                    dp0 dp0Var = (dp0) obj;
                    a20 a20Var = dp0Var.b;
                    a20Var.i = true;
                    a20Var.g = 1.0f;
                    ValueAnimator valueAnimator = (ValueAnimator) a20Var.k;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator valueAnimator2 = (ValueAnimator) a20Var.l;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(700L);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
                    valueAnimatorOfFloat.addUpdateListener(new ep0(a20Var, 1));
                    valueAnimatorOfFloat.start();
                    dp0Var.c.animate().alpha(0.0f).translationY(-ad0.f(bVar2.a, 6.0f)).setDuration(220L).withEndAction(new y1(bVar2, dp0Var, ynVar, i)).start();
                    boolean z4 = ynVar.u || ynVar.p <= 2 || ynVar.v;
                    TextView[] textViewArr = dp0Var.h;
                    textViewArr[0].setText(r7.c(z4 ? "onb_sum_stab_on" : "onb_sum_stab_off"));
                    try {
                        str = String.format(r7.c("onb_sum_lenses"), Integer.valueOf(Math.max(1, ynVar.t)));
                    } catch (Exception unused4) {
                        str = Math.max(1, ynVar.t) + " lenses";
                    }
                    textViewArr[1].setText(str);
                    String strO = ynVar.s >= 2160 ? "4K" : z1.o(new StringBuilder(), ynVar.s, "p");
                    TextView textView3 = textViewArr[2];
                    StringBuilder sb = new StringBuilder();
                    sb.append(strO);
                    sb.append(ynVar.q ? " HEVC" : " AVC");
                    textView3.setText(sb.toString());
                    for (int i9 = 0; i9 < 3; i9++) {
                        View[] viewArr = dp0Var.f;
                        viewArr[i9].setVisibility(0);
                        bVar2.d(viewArr[i9], 380 + (((long) i9) * 180), 620L);
                    }
                    dp0Var.g.animate().alpha(1.0f).setStartDelay(740L).setDuration(500L).start();
                    LinearLayout linearLayout = dp0Var.i;
                    linearLayout.setVisibility(0);
                    bVar2.d(linearLayout, 860L, 680L);
                    dp0Var.j.setOnClickListener(new wo0(bVar2, ynVar, i2));
                    dp0Var.k.setOnClickListener(new hc(i, bVar2, dp0Var));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ob(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }

    public /* synthetic */ ob(String str, Context context, Uri uri, String str2) {
        this.d = 0;
        this.e = str;
        this.g = context;
        this.h = uri;
        this.f = str2;
    }
}
