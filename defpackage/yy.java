package defpackage;

import android.widget.FrameLayout;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yy implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;
    public final /* synthetic */ FrameLayout f;
    public final /* synthetic */ String g;
    public final /* synthetic */ int h;

    public /* synthetic */ yy(GalleryActivity galleryActivity, FrameLayout frameLayout, String str, int i, int i2) {
        this.d = i2;
        this.e = galleryActivity;
        this.f = frameLayout;
        this.g = str;
        this.h = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        String str = this.g;
        FrameLayout frameLayout = this.f;
        GalleryActivity galleryActivity = this.e;
        switch (this.d) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.K(frameLayout, str, i);
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.K(frameLayout, str, i);
                break;
            default:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.K(frameLayout, str, i);
                break;
        }
    }
}
