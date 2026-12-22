package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CaptureResult;
import android.view.TextureView;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class lh0 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ lh0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = this.b;
                mainActivity.m0(i, i2);
                if (!mainActivity.o5) {
                    mainActivity.w2(null);
                }
                break;
            default:
                MainActivity mainActivity2 = this.b;
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity2.m0(i, i2);
                MainActivity mainActivity3 = this.b;
                if ((!mainActivity3.q2 || ((i3 = mainActivity3.t2) != 3 && mainActivity3.u2 == 0 && !mainActivity3.W8 && (!mainActivity3.H0 || i3 == 2))) && (!mainActivity3.o1() || this.b.v2 < 1)) {
                    MainActivity mainActivity4 = this.b;
                    if ((mainActivity4.q2 || !mainActivity4.E5 || mainActivity4.J8 || mainActivity4.r1) && !this.b.B2() && !this.b.K1() && !this.b.n()) {
                    }
                }
                if (this.b.E3 == null && this.b.n != null) {
                    this.b.m4();
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.m0(i, i2);
                break;
            default:
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity.m0(i, i2);
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                if (!this.b.w1) {
                    this.b.w1 = true;
                    this.b.t1 = 0;
                    MainActivity mainActivity = this.b;
                    mainActivity.k.removeCallbacks(mainActivity.y1);
                }
                if (!this.b.t1() && !this.b.p1()) {
                    MainActivity mainActivity2 = this.b;
                    mainActivity2.a7.f(mainActivity2.r2);
                }
                MainActivity mainActivity3 = this.b;
                if (mainActivity3.O7 && (i = mainActivity3.P7) > 0) {
                    int i3 = i - 1;
                    mainActivity3.P7 = i3;
                    if (i3 == 0) {
                        mainActivity3.V();
                    }
                    break;
                }
                break;
            default:
                if (this.b.E3 != null) {
                    if (!this.b.w1) {
                        this.b.w1 = true;
                        this.b.t1 = 0;
                        MainActivity mainActivity4 = this.b;
                        mainActivity4.k.removeCallbacks(mainActivity4.y1);
                    }
                    if (!this.b.t1() && !this.b.p1()) {
                        MainActivity mainActivity5 = this.b;
                        mainActivity5.a7.f(mainActivity5.r2);
                    }
                    MainActivity mainActivity6 = this.b;
                    if (mainActivity6.O7 && (i2 = mainActivity6.P7) > 0) {
                        int i4 = i2 - 1;
                        mainActivity6.P7 = i4;
                        if (i4 == 0) {
                            mainActivity6.V();
                        }
                        break;
                    }
                }
                break;
        }
    }
}
