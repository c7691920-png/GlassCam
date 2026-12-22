package defpackage;

import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zo0 implements Runnable {
    public final /* synthetic */ b d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ LinearLayout f;
    public final /* synthetic */ View g;
    public final /* synthetic */ FrameLayout h;

    public /* synthetic */ zo0(b bVar, boolean[] zArr, LinearLayout linearLayout, View view, FrameLayout frameLayout) {
        this.d = bVar;
        this.e = zArr;
        this.f = linearLayout;
        this.g = view;
        this.h = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        b bVar = this.d;
        bVar.getClass();
        boolean[] zArr = this.e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        LinearLayout linearLayout = this.f;
        int height = linearLayout.getHeight();
        MainActivity mainActivity = bVar.a;
        if (height > 0) {
            f = ad0.f(mainActivity, 32.0f) + linearLayout.getHeight();
        } else {
            f = ad0.f(mainActivity, 720.0f);
        }
        this.g.animate().alpha(0.0f).setDuration(280L).start();
        linearLayout.animate().translationY(f).setDuration(320L).setInterpolator(new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f)).withEndAction(new to0(2, bVar, this.h)).start();
    }
}
