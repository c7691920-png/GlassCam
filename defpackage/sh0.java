package defpackage;

import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sh0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ mh0 e;

    public /* synthetic */ sh0(mh0 mh0Var, int i) {
        this.d = i;
        this.e = mh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e.a;
                if (mainActivity.n1 != null && mainActivity.t1()) {
                    mainActivity.n1.s(mainActivity.J());
                    break;
                }
                break;
            default:
                MainActivity mainActivity2 = this.e.a;
                if (!mainActivity2.isFinishing() && !mainActivity2.isDestroyed()) {
                    mainActivity2.recreate();
                    break;
                }
                break;
        }
    }
}
