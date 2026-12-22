package defpackage;

import android.widget.LinearLayout;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xx implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ xx(int i, GalleryActivity galleryActivity, boolean z) {
        this.d = i;
        this.e = galleryActivity;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                GalleryActivity galleryActivity = this.e;
                LinearLayout linearLayout = galleryActivity.M2;
                if (linearLayout != null && galleryActivity.L2 != null) {
                    int iMax = Math.max(0, linearLayout.getHeight() - galleryActivity.L2.getHeight());
                    if (this.f) {
                        galleryActivity.L2.smoothScrollTo(0, iMax);
                    } else {
                        galleryActivity.L2.scrollTo(0, iMax);
                    }
                    galleryActivity.e.post(new ny(iMax, 0, galleryActivity));
                    break;
                }
                break;
            default:
                this.e.c1.setVisibility(this.f ? 4 : 0);
                break;
        }
    }
}
