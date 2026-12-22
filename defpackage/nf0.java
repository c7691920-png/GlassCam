package defpackage;

import android.view.TextureView;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nf0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ nf0(MainActivity mainActivity, boolean z, int i) {
        this.d = i;
        this.e = mainActivity;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                View childAt = mainActivity.c6.getChildAt(mainActivity.Q5);
                if (childAt != null) {
                    int iMax = Math.max(0, childAt.getLeft() - ((mainActivity.b6.getWidth() - childAt.getWidth()) / 2));
                    if (!this.f) {
                        mainActivity.b6.scrollTo(iMax, 0);
                    } else {
                        mainActivity.b6.smoothScrollTo(iMax, 0);
                    }
                    break;
                }
                break;
            default:
                MainActivity mainActivity2 = this.e;
                TextureView textureView = mainActivity2.b7;
                boolean z = this.f;
                textureView.setAlpha(z ? 0.0f : 1.0f);
                if (!z) {
                    mainActivity2.b7.invalidate();
                }
                TextureView textureView2 = mainActivity2.c7;
                if (textureView2 != null) {
                    textureView2.setAlpha(z ? 1.0f : 0.0f);
                    mainActivity2.c7.setClickable(z);
                    if (z) {
                        mainActivity2.c7.invalidate();
                    }
                    mainActivity2.a7.l = z ? mainActivity2.c7 : mainActivity2.b7;
                }
                break;
        }
    }
}
