package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class nz extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;

    public /* synthetic */ nz(GalleryActivity galleryActivity, int i) {
        this.a = i;
        this.b = galleryActivity;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        GalleryActivity galleryActivity = this.b;
        switch (this.a) {
            case 0:
                int width = view.getWidth();
                int height = view.getHeight();
                int[] iArr = GalleryActivity.f4;
                outline.setRoundRect(0, 0, width, height, galleryActivity.q(20.0f));
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), galleryActivity.q(galleryActivity.N3));
                break;
            default:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), galleryActivity.q(galleryActivity.r0));
                break;
        }
    }
}
