package defpackage;

import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sy implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ sy(GalleryActivity galleryActivity, int i, boolean z, int i2) {
        this.d = i2;
        this.e = galleryActivity;
        this.f = i;
        this.g = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                GalleryActivity galleryActivity = this.e;
                galleryActivity.e.post(new sy(galleryActivity, this.f, this.g, 1));
                break;
            case 1:
                GalleryActivity galleryActivity2 = this.e;
                if (this.f == galleryActivity2.Z3 && !galleryActivity2.isFinishing() && !galleryActivity2.isDestroyed()) {
                    if (!this.g) {
                        galleryActivity2.Z = true;
                        galleryActivity2.e.removeCallbacks(galleryActivity2.a4);
                        galleryActivity2.P0(false);
                        LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = galleryActivity2.W0;
                        int max = liquidGlass$LiquidSlider != null ? liquidGlass$LiquidSlider.getMax() : 0;
                        if (max > 0) {
                            galleryActivity2.W0.setProgress(max);
                            galleryActivity2.V0.setText(GalleryActivity.v(max));
                        }
                    } else {
                        galleryActivity2.z0();
                    }
                    break;
                }
                break;
            default:
                GalleryActivity galleryActivity3 = this.e;
                if (this.f == galleryActivity3.Z3 && !galleryActivity3.isFinishing() && !galleryActivity3.isDestroyed()) {
                    galleryActivity3.d0();
                    if (!this.g) {
                        galleryActivity3.P0(false);
                        Toast.makeText(galleryActivity3, m20.e("Codec video tidak didukung"), 0).show();
                    } else {
                        galleryActivity3.z0();
                    }
                    break;
                }
                break;
        }
    }
}
