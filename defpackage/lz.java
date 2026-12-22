package defpackage;

import android.media.MediaPlayer;
import android.widget.TextView;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lz implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;

    public /* synthetic */ lz(GalleryActivity galleryActivity, int i) {
        this.d = i;
        this.e = galleryActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int currentPosition;
        LiquidGlass$LiquidSlider liquidGlass$LiquidSlider;
        switch (this.d) {
            case 0:
                GalleryActivity galleryActivity = this.e;
                if (galleryActivity.B) {
                    ArrayList arrayList = galleryActivity.q;
                    if (!arrayList.isEmpty() && !galleryActivity.isFinishing() && !galleryActivity.isDestroyed()) {
                        galleryActivity.u0((galleryActivity.y + 1) % arrayList.size(), true);
                        galleryActivity.e.postDelayed(this, 2600L);
                    }
                }
                galleryActivity.B = false;
                break;
            case 1:
                GalleryActivity galleryActivity2 = this.e;
                if (galleryActivity2.X && galleryActivity2.Y && !galleryActivity2.b0) {
                    try {
                        vz vzVar = galleryActivity2.P;
                        int iMax = 1;
                        if (vzVar != null) {
                            currentPosition = (int) vzVar.p;
                            iMax = Math.max(1, (int) this.e.P.q);
                        } else {
                            MediaPlayer mediaPlayer = galleryActivity2.O;
                            if (mediaPlayer != null) {
                                currentPosition = mediaPlayer.getCurrentPosition();
                                iMax = Math.max(1, this.e.O.getDuration());
                            } else {
                                currentPosition = 0;
                            }
                        }
                        GalleryActivity galleryActivity3 = this.e;
                        if (!galleryActivity3.Z0 && (liquidGlass$LiquidSlider = galleryActivity3.W0) != null) {
                            liquidGlass$LiquidSlider.setMax(iMax);
                            this.e.W0.setProgress(currentPosition);
                        }
                        TextView textView = this.e.V0;
                        if (textView != null) {
                            textView.setText(GalleryActivity.v(currentPosition));
                        }
                        TextView textView2 = this.e.X0;
                        if (textView2 != null) {
                            textView2.setText(GalleryActivity.v(iMax));
                        }
                        this.e.c0(false);
                        break;
                    } catch (Exception unused) {
                    }
                    this.e.e.postDelayed(this, 36L);
                    break;
                }
                break;
            default:
                GalleryActivity galleryActivity4 = this.e;
                if (galleryActivity4.b0 && !galleryActivity4.l) {
                    galleryActivity4.c0(false);
                    galleryActivity4.e.postDelayed(this, 40L);
                    break;
                }
                break;
        }
    }
}
