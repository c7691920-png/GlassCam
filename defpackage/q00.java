package defpackage;

import android.view.TextureView;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q00 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ c20 e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ q00(c20 c20Var, boolean z, int i) {
        this.d = i;
        this.e = c20Var;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gz gzVar;
        boolean z = this.f;
        c20 c20Var = this.e;
        switch (this.d) {
            case 0:
                if (c20Var.p.y != z) {
                    c20Var.x();
                    c20Var.p.y = z;
                    c20Var.v();
                    c20Var.C();
                }
                break;
            default:
                c20Var.setVisibility(8);
                c20Var.setScaleX(1.0f);
                c20Var.setScaleY(1.0f);
                c20Var.setAlpha(1.0f);
                TextureView textureView = c20Var.c0;
                if (textureView != null) {
                    textureView.setVisibility(8);
                }
                if (z && (gzVar = c20Var.h) != null) {
                    int[] iArr = GalleryActivity.f4;
                    GalleryActivity galleryActivity = gzVar.e;
                    h00 h00VarO = galleryActivity.o();
                    if (galleryActivity.l || h00VarO == null || !h00VarO.d) {
                        galleryActivity.c0(true);
                    } else {
                        galleryActivity.u0(galleryActivity.y, false);
                    }
                    break;
                }
                break;
        }
    }
}
