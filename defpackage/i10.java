package defpackage;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i10 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public /* synthetic */ i10(int i, int i2, h00 h00Var, GalleryActivity galleryActivity) {
        this.d = 3;
        this.e = galleryActivity;
        this.h = h00Var;
        this.f = i;
        this.g = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w10 w10Var;
        b20 b20Var;
        y10 y10Var;
        switch (this.d) {
            case 0:
                c20 c20Var = (c20) this.e;
                int i = this.f;
                int i2 = this.g;
                Bitmap bitmap = (Bitmap) this.h;
                if (i != c20Var.L || !c20Var.z || c20Var.A || i2 != c20Var.b0 || (w10Var = c20Var.m0) == null) {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    break;
                } else {
                    Bitmap bitmap2 = c20Var.J;
                    c20Var.J = bitmap;
                    w10Var.f = bitmap;
                    w10Var.invalidate();
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                        break;
                    }
                }
                break;
            case 1:
                c20 c20Var2 = (c20) this.e;
                boolean z = c20Var2.z;
                Bitmap bitmap3 = (Bitmap) this.h;
                if (z && c20Var2.A) {
                    if (this.f == c20Var2.b0 && (b20Var = c20Var2.e1) != null) {
                        int i3 = this.g;
                        if (i3 >= 0 && i3 < 10) {
                            b20Var.d[i3] = bitmap3;
                            b20Var.invalidate();
                            break;
                        }
                    }
                }
                bitmap3.recycle();
                break;
            case 2:
                c20 c20Var3 = (c20) this.e;
                boolean z2 = c20Var3.z;
                Bitmap bitmap4 = (Bitmap) this.h;
                if (z2 && c20Var3.B) {
                    if (this.f == c20Var3.b0 && (y10Var = c20Var3.f1) != null) {
                        int i4 = this.g;
                        if (i4 >= 0 && i4 < 12) {
                            y10Var.d[i4] = bitmap4;
                            y10Var.invalidate();
                            break;
                        }
                    }
                }
                if (!bitmap4.isRecycled()) {
                    bitmap4.recycle();
                }
                break;
            default:
                int[] iArr = GalleryActivity.f4;
                GalleryActivity galleryActivity = (GalleryActivity) this.e;
                galleryActivity.getClass();
                h00 h00Var = (h00) this.h;
                galleryActivity.e.post(new hy(galleryActivity, this.f, galleryActivity.U(h00Var.a), h00Var, this.g, 0));
                break;
        }
    }

    public /* synthetic */ i10(c20 c20Var, int i, int i2, Bitmap bitmap, int i3) {
        this.d = i3;
        this.e = c20Var;
        this.f = i;
        this.g = i2;
        this.h = bitmap;
    }
}
