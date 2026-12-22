package defpackage;

import android.content.Context;
import android.os.Handler;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class to0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ to0(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                ((boolean[]) this.e)[0] = true;
                ((ob) this.f).run();
                break;
            case 1:
                b bVar = (b) this.e;
                LinearLayout linearLayout = (LinearLayout) this.f;
                linearLayout.animate().translationX(-ad0.f(bVar.a, 6.0f)).setDuration(60L).withEndAction(new yo0(linearLayout, 1)).start();
                break;
            case 2:
                FrameLayout frameLayout = (FrameLayout) this.f;
                b bVar2 = (b) this.e;
                bVar2.getClass();
                try {
                    bVar2.h.removeView(frameLayout);
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                hm.Q((Context) this.e);
                hm.r(false);
                fr frVar = hm.A;
                Handler handler = (Handler) this.f;
                handler.removeCallbacks(frVar);
                handler.postDelayed(frVar, 8000L);
                break;
        }
    }
}
