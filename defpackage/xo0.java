package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.ellioxf.smoothcam.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xo0 implements Runnable {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ b e;
    public final /* synthetic */ dp0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ String[] h;

    public /* synthetic */ xo0(b bVar, dp0 dp0Var, int i, String[] strArr) {
        this.e = bVar;
        this.f = dp0Var;
        this.g = i;
        this.h = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr = this.h;
        int i = this.g;
        dp0 dp0Var = this.f;
        switch (this.d) {
            case 0:
                b bVar = this.e;
                bVar.getClass();
                TextView textView = dp0Var.c;
                textView.setText(strArr[i]);
                textView.setTranslationY(ad0.f(bVar.a, 8.0f));
                textView.animate().alpha(1.0f).translationY(0.0f).setDuration(240L).start();
                break;
            default:
                b bVar2 = this.e;
                bVar2.getClass();
                a20 a20Var = dp0Var.b;
                a20Var.f = i;
                ValueAnimator valueAnimator = (ValueAnimator) a20Var.l;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                a20Var.l = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(1100L);
                ((ValueAnimator) a20Var.l).setInterpolator(new LinearInterpolator());
                ((ValueAnimator) a20Var.l).addUpdateListener(new ep0(a20Var, 2));
                ((ValueAnimator) a20Var.l).start();
                TextView textView2 = dp0Var.c;
                if (i != 0) {
                    textView2.animate().alpha(0.0f).translationY(-ad0.f(bVar2.a, 6.0f)).setDuration(180L).withEndAction(new xo0(bVar2, dp0Var, strArr, i)).start();
                } else {
                    textView2.setText(strArr[0]);
                    bVar2.d(textView2, 0L, 260L);
                }
                break;
        }
    }

    public /* synthetic */ xo0(b bVar, dp0 dp0Var, String[] strArr, int i) {
        this.e = bVar;
        this.f = dp0Var;
        this.h = strArr;
        this.g = i;
    }
}
