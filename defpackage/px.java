package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.widget.ImageView;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class px implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;
    public final /* synthetic */ h00 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ ImageView h;

    public /* synthetic */ px(GalleryActivity galleryActivity, h00 h00Var, String str, ImageView imageView, int i) {
        this.d = i;
        this.e = galleryActivity;
        this.f = h00Var;
        this.g = str;
        this.h = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h00 h00Var = this.f;
        switch (this.d) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                final GalleryActivity galleryActivity = this.e;
                galleryActivity.getClass();
                final Bitmap bitmapV = yh.v(galleryActivity, h00Var.a, h00Var.d, 360);
                if (bitmapV != null) {
                    pz pzVar = galleryActivity.o;
                    final String str = this.g;
                    pzVar.put(str, bitmapV);
                    Handler handler = galleryActivity.e;
                    final ImageView imageView = this.h;
                    final int i = 0;
                    handler.post(new Runnable() { // from class: fy
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bitmap bitmap = bitmapV;
                            String str2 = str;
                            ImageView imageView2 = imageView;
                            GalleryActivity galleryActivity2 = galleryActivity;
                            switch (i) {
                                case 0:
                                    int[] iArr2 = GalleryActivity.f4;
                                    if (!galleryActivity2.isFinishing() && str2.equals(imageView2.getTag())) {
                                        imageView2.setImageBitmap(bitmap);
                                        if (galleryActivity2.l) {
                                            galleryActivity2.g0(false);
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    int[] iArr3 = GalleryActivity.f4;
                                    if (!galleryActivity2.isFinishing() && str2.equals(imageView2.getTag())) {
                                        imageView2.setImageBitmap(bitmap);
                                        if (galleryActivity2.l) {
                                            galleryActivity2.g0(false);
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
                break;
            default:
                int[] iArr2 = GalleryActivity.f4;
                final GalleryActivity galleryActivity2 = this.e;
                galleryActivity2.getClass();
                boolean z = h00Var.d;
                Uri uri = h00Var.a;
                Bitmap bitmapV2 = z ? yh.v(galleryActivity2, uri, true, 640) : galleryActivity2.p(uri, 680);
                final Bitmap bitmapV3 = bitmapV2 == null ? yh.v(galleryActivity2, uri, h00Var.d, 640) : bitmapV2;
                if (bitmapV3 != null) {
                    pz pzVar2 = galleryActivity2.p;
                    final String str2 = this.g;
                    if (pzVar2 != null) {
                        pzVar2.put(str2, bitmapV3);
                    }
                    Handler handler2 = galleryActivity2.e;
                    final ImageView imageView2 = this.h;
                    final int i2 = 1;
                    handler2.post(new Runnable() { // from class: fy
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bitmap bitmap = bitmapV3;
                            String str3 = str2;
                            ImageView imageView3 = imageView2;
                            GalleryActivity galleryActivity3 = galleryActivity2;
                            switch (i2) {
                                case 0:
                                    int[] iArr3 = GalleryActivity.f4;
                                    if (!galleryActivity3.isFinishing() && str3.equals(imageView3.getTag())) {
                                        imageView3.setImageBitmap(bitmap);
                                        if (galleryActivity3.l) {
                                            galleryActivity3.g0(false);
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    int[] iArr4 = GalleryActivity.f4;
                                    if (!galleryActivity3.isFinishing() && str3.equals(imageView3.getTag())) {
                                        imageView3.setImageBitmap(bitmap);
                                        if (galleryActivity3.l) {
                                            galleryActivity3.g0(false);
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
                break;
        }
    }
}
