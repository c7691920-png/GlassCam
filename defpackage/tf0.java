package defpackage;

import android.hardware.camera2.CaptureResult;
import android.widget.TextView;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tf0 implements Runnable {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;

    public /* synthetic */ tf0(MainActivity mainActivity, int i, boolean z) {
        this.e = mainActivity;
        this.g = i;
        this.f = z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0074 A[PHI: r5 r6
  0x0074: PHI (r5v3 if) = (r5v2 if), (r5v2 if), (r5v5 if) binds: [B:17:0x0061, B:18:0x0063, B:20:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x0074: PHI (r6v1 boolean) = (r6v0 boolean), (r6v0 boolean), (r6v3 boolean) binds: [B:17:0x0061, B:18:0x0063, B:20:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        TextView textView;
        int i = this.g;
        boolean z2 = this.f;
        MainActivity mainActivity = this.e;
        switch (this.d) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                Cif cif = new Cif(mainActivity, i);
                boolean zN = cif.n(z2);
                if (!zN && i == 1) {
                    cif.o();
                    cif = new Cif(mainActivity, 0);
                    zN = cif.n(z2);
                    z = zN;
                }
                mainActivity.k.post(new gg0(mainActivity, cif, zN, z));
                break;
            default:
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = mainActivity.U0;
                if (liquidGlass$LiquidGlassPanel != null && (textView = mainActivity.V0) != null) {
                    if (!z2) {
                        ad0.c(liquidGlass$LiquidGlassPanel, false, -ad0.f(mainActivity, 8.0f));
                    } else {
                        textView.setText(r7.b("post_stab_progress", Integer.valueOf(Math.max(0, Math.min(100, i)))));
                        if (mainActivity.U0.getVisibility() != 0) {
                            ad0.c(mainActivity.U0, true, -ad0.f(mainActivity, 8.0f));
                        }
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tf0(MainActivity mainActivity, boolean z, int i) {
        this.e = mainActivity;
        this.f = z;
        this.g = i;
    }
}
