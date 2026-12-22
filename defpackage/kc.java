package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc implements Runnable {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ TextView e;
    public final /* synthetic */ TextView f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ kc(ad adVar, wc wcVar, LinearLayout linearLayout, LiquidGlass$LiquidSlider liquidGlass$LiquidSlider, LiquidGlass$LiquidSlider liquidGlass$LiquidSlider2, TextView textView, TextView textView2) {
        this.g = adVar;
        this.h = wcVar;
        this.i = linearLayout;
        this.j = liquidGlass$LiquidSlider;
        this.k = liquidGlass$LiquidSlider2;
        this.e = textView;
        this.f = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f;
        Object obj = this.k;
        TextView textView2 = this.e;
        Object obj2 = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        int i = 2;
        Object obj5 = this.g;
        switch (this.d) {
            case 0:
                wc wcVar = ((ad) obj5).l;
                boolean z = wcVar != null ? wcVar.F : ((wc) obj4).F;
                ((LinearLayout) obj3).setAlpha(z ? 1.0f : 0.38f);
                ((LiquidGlass$LiquidSlider) obj2).setEnabled(z);
                ((LiquidGlass$LiquidSlider) obj).setEnabled(z);
                textView2.setEnabled(z);
                textView.setEnabled(z);
                break;
            default:
                b bVar = (b) obj5;
                MainActivity mainActivity = bVar.a;
                boolean[] zArr = {mainActivity.checkSelfPermission("android.permission.CAMERA") == 0, mainActivity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0, bVar.e()};
                int i2 = 0;
                boolean z2 = true;
                for (int i3 = 3; i2 < i3; i3 = 3) {
                    TextView[] textViewArr = (TextView[]) obj4;
                    cp0[] cp0VarArr = (cp0[]) obj3;
                    if (zArr[i2]) {
                        textViewArr[i2].setVisibility(8);
                        cp0VarArr[i2].setVisibility(0);
                        boolean[] zArr2 = (boolean[]) obj2;
                        if (!zArr2[i2]) {
                            zArr2[i2] = true;
                            cp0 cp0Var = cp0VarArr[i2];
                            cp0Var.getClass();
                            float[] fArr = new float[i];
                            // fill-array-data instruction
                            fArr[0] = 0.0f;
                            fArr[1] = 1.0f;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                            valueAnimatorOfFloat.setDuration(480L);
                            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat.addUpdateListener(new cm(cp0Var, 5));
                            valueAnimatorOfFloat.start();
                        }
                    } else {
                        textViewArr[i2].setVisibility(0);
                        cp0VarArr[i2].setVisibility(8);
                        z2 = false;
                    }
                    i2++;
                    i = 2;
                }
                textView2.setEnabled(z2);
                ((GradientDrawable) obj).setColor(z2 ? -10742 : -14737630);
                textView2.setTextColor(z2 ? -16053492 : -9737360);
                textView.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(300L).start();
                break;
        }
    }

    public /* synthetic */ kc(b bVar, TextView[] textViewArr, cp0[] cp0VarArr, boolean[] zArr, TextView textView, GradientDrawable gradientDrawable, TextView textView2) {
        this.g = bVar;
        this.h = textViewArr;
        this.i = cp0VarArr;
        this.j = zArr;
        this.e = textView;
        this.k = gradientDrawable;
        this.f = textView2;
    }
}
