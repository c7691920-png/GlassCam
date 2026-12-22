package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class dm extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dm(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                em emVar = (em) this.b;
                emVar.v = -1.0f;
                emVar.invalidate();
                break;
            case 1:
                a00 a00Var = (a00) this.b;
                a00Var.s = 0.0f;
                a00Var.E = -1;
                a00Var.q.c();
                a00Var.j.setMovingGlint(0.0f, 0.0f);
                a00Var.b();
                break;
            case 2:
                oh0 oh0Var = (oh0) this.b;
                MainActivity mainActivity = oh0Var.d;
                if (mainActivity.S7 != 0) {
                    mainActivity.Q7.setCornerRadiusDp(34.0f);
                    MainActivity mainActivity2 = oh0Var.d;
                    mainActivity2.Q7.setScaleX(1.0f);
                    mainActivity2.Q7.setScaleY(1.0f);
                    mainActivity2.Q7.setTranslationX(0.0f);
                    mainActivity2.Q7.setTranslationY(0.0f);
                    mainActivity2.Q7.setAlpha(1.0f);
                    mainActivity2.R7.setAlpha(1.0f);
                    mainActivity2.R7.setTranslationY(0.0f);
                    mainActivity2.Q3(0.0f);
                    break;
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                MainActivity mainActivity3 = (MainActivity) this.b;
                mainActivity3.ia = null;
                mainActivity3.V9 = 0.0f;
                mainActivity3.A();
                break;
            default:
                ((vo0) this.b).run();
                break;
        }
    }
}
