package defpackage;

import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yo0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ LinearLayout e;

    public /* synthetic */ yo0(LinearLayout linearLayout, int i) {
        this.d = i;
        this.e = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                this.e.setVisibility(8);
                break;
            default:
                this.e.animate().translationX(0.0f).setDuration(60L).start();
                break;
        }
    }
}
