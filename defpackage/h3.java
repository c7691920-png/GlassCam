package defpackage;

import android.hardware.camera2.CaptureResult;
import android.media.MediaPlayer;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class h3 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public /* synthetic */ h3(View view, int i) {
        this.d = i;
        this.e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.e;
                androidComposeView.removeCallbacks(this);
                MotionEvent motionEvent = androidComposeView.p0;
                if (motionEvent != null) {
                    boolean z = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z) {
                        if (actionMasked == 10 || actionMasked == 1) {
                        }
                    } else if (actionMasked == 1) {
                    }
                    int i = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    AndroidComposeView androidComposeView2 = (AndroidComposeView) this.e;
                    androidComposeView2.G(motionEvent, i, androidComposeView2.q0, false);
                }
                break;
            case 1:
                m00 m00Var = (m00) this.e;
                if (!m00Var.u && m00Var.m <= 1.05f && !m00Var.s && !m00Var.t && m00Var.D != null) {
                    m00Var.u = true;
                    m00Var.v = true;
                    if (m00Var.getParent() != null) {
                        ((m00) this.e).getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    gz gzVar = ((m00) this.e).D;
                    GalleryActivity galleryActivity = gzVar.e;
                    int[] iArr = GalleryActivity.f4;
                    h00 h00VarO = galleryActivity.o();
                    if (h00VarO != null && !h00VarO.d) {
                        if (h00VarO.a() || !h00VarO.j) {
                            GalleryActivity galleryActivity2 = gzVar.e;
                            if (!galleryActivity2.b0) {
                                galleryActivity2.w0(h00VarO);
                            }
                        }
                        break;
                    }
                }
                break;
            case 2:
                c20 c20Var = (c20) this.e;
                if (c20Var.z && c20Var.A && c20Var.i0 && c20Var.h0) {
                    MediaPlayer mediaPlayer = c20Var.e0;
                    if (mediaPlayer != null || c20Var.f0 != null) {
                        try {
                            vz vzVar = c20Var.f0;
                            long currentPosition = vzVar != null ? vzVar.p : mediaPlayer.getCurrentPosition();
                            c20 c20Var2 = (c20) this.e;
                            v10 v10Var = c20Var2.p;
                            long j = v10Var.t;
                            if (j <= 0) {
                                j = c20Var2.R;
                            }
                            if (j > 0 && currentPosition >= j) {
                                currentPosition = Math.max(0L, v10Var.s);
                                c20 c20Var3 = (c20) this.e;
                                vz vzVar2 = c20Var3.f0;
                                if (vzVar2 != null) {
                                    vzVar2.e(currentPosition);
                                } else {
                                    c20Var3.e0.seekTo(currentPosition, 3);
                                }
                            }
                            b20 b20Var = ((c20) this.e).e1;
                            if (b20Var != null) {
                                long j2 = b20Var.e;
                                b20Var.h = Math.max(0L, j2 > 0 ? Math.min(j2, currentPosition) : currentPosition);
                                b20Var.invalidate();
                            }
                            ((c20) this.e).c0(currentPosition);
                            ((c20) this.e).D();
                            break;
                        } catch (Exception unused) {
                        }
                        ((c20) this.e).g.postDelayed(this, 36L);
                    }
                    break;
                }
                break;
            default:
                gr0 gr0Var = (gr0) this.e;
                if (gr0Var.s == 0 && !gr0Var.v) {
                    gr0Var.w = true;
                    ss0.m();
                    yh.m(gr0Var, 2);
                    gr0Var.i();
                    mh0 mh0Var = gr0Var.r;
                    if (mh0Var != null) {
                        CaptureResult.Key key = MainActivity.Gb;
                        MainActivity mainActivity = mh0Var.a;
                        mainActivity.d3();
                        mainActivity.t2(true);
                    }
                    break;
                }
                break;
        }
    }
}
