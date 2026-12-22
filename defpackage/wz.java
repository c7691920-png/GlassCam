package defpackage;

import android.widget.FrameLayout;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class wz extends FrameLayout {
    public final xz d;

    public wz(GalleryActivity galleryActivity, int i, int i2, int i3) {
        super(galleryActivity);
        xz xzVar = new xz(galleryActivity, i);
        this.d = xzVar;
        xzVar.a(i3);
        int iRound = Math.round(i2 * galleryActivity.getResources().getDisplayMetrics().density);
        addView(xzVar, new FrameLayout.LayoutParams(iRound, iRound, 17));
    }
}
