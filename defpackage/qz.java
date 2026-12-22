package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.TextureView;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class qz implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ qz(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    private final void a(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                ((GalleryActivity) this.b).N = new Surface(surfaceTexture);
                GalleryActivity galleryActivity = (GalleryActivity) this.b;
                MediaPlayer mediaPlayer = galleryActivity.O;
                if (mediaPlayer != null) {
                    try {
                        mediaPlayer.setSurface(galleryActivity.N);
                        break;
                    } catch (Exception unused) {
                    }
                }
                GalleryActivity galleryActivity2 = (GalleryActivity) this.b;
                vz vzVar = galleryActivity2.P;
                if (vzVar != null) {
                    vzVar.c = galleryActivity2.N;
                }
                ((GalleryActivity) this.b).e();
                break;
            default:
                ((c20) this.b).d0 = new Surface(surfaceTexture);
                c20 c20Var = (c20) this.b;
                MediaPlayer mediaPlayer2 = c20Var.e0;
                if (mediaPlayer2 != null) {
                    try {
                        mediaPlayer2.setSurface(c20Var.d0);
                        break;
                    } catch (Exception unused2) {
                    }
                }
                c20 c20Var2 = (c20) this.b;
                vz vzVar2 = c20Var2.f0;
                if (vzVar2 != null) {
                    vzVar2.c = c20Var2.d0;
                }
                ((c20) this.b).b0();
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                MediaPlayer mediaPlayer = ((GalleryActivity) this.b).O;
                if (mediaPlayer != null) {
                    try {
                        mediaPlayer.setSurface(null);
                        break;
                    } catch (Exception unused) {
                    }
                }
                vz vzVar = ((GalleryActivity) this.b).P;
                if (vzVar != null) {
                    vzVar.c = null;
                    vz vzVar2 = ((GalleryActivity) this.b).P;
                    vzVar2.d();
                    Thread thread = vzVar2.w;
                    if (thread != null && thread != Thread.currentThread()) {
                        try {
                            thread.join(250L);
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    ((GalleryActivity) this.b).P = null;
                }
                Surface surface = ((GalleryActivity) this.b).N;
                if (surface != null) {
                    try {
                        surface.release();
                        break;
                    } catch (Exception unused3) {
                    }
                    ((GalleryActivity) this.b).N = null;
                }
                break;
            default:
                MediaPlayer mediaPlayer2 = ((c20) this.b).e0;
                if (mediaPlayer2 != null) {
                    try {
                        mediaPlayer2.setSurface(null);
                        break;
                    } catch (Exception unused4) {
                    }
                }
                vz vzVar3 = ((c20) this.b).f0;
                if (vzVar3 != null) {
                    vzVar3.c = null;
                }
                Surface surface2 = ((c20) this.b).d0;
                if (surface2 != null) {
                    try {
                        surface2.release();
                        break;
                    } catch (Exception unused5) {
                    }
                    ((c20) this.b).d0 = null;
                }
                break;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        KeyEvent.Callback callback = this.b;
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                ((GalleryActivity) callback).e();
                break;
            default:
                ((c20) callback).b0();
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                break;
            default:
                c20 c20Var = (c20) this.b;
                if (c20Var.A && c20Var.h0 && !c20Var.j0) {
                    c20Var.j0 = true;
                    w10 w10Var = c20Var.m0;
                    if (w10Var != null) {
                        w10Var.invalidate();
                    }
                    c20Var.g.post(new k10(c20Var, 2));
                    break;
                }
                break;
        }
    }
}
