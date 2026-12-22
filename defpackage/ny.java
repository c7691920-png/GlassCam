package defpackage;

import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ny implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;

    public /* synthetic */ ny(int i, int i2, Object obj) {
        this.d = i2;
        this.e = obj;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                GalleryActivity galleryActivity = (GalleryActivity) this.e;
                galleryActivity.I(galleryActivity.L2.getScrollY(), this.f);
                galleryActivity.g0(true);
                break;
            case 1:
                GalleryActivity galleryActivity2 = (GalleryActivity) this.e;
                galleryActivity2.e3 = this.f;
                galleryActivity2.o0(1, true);
                break;
            default:
                ((r61) this.e).c(this.f);
                break;
        }
    }
}
