package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wx implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;

    public /* synthetic */ wx(GalleryActivity galleryActivity, int i) {
        this.d = i;
        this.e = galleryActivity;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.d) {
            case 0:
                GalleryActivity galleryActivity = this.e;
                if (galleryActivity.l && galleryActivity.m) {
                    jc0 jc0Var = galleryActivity.h;
                    if (jc0Var.F != LiquidGlass$GlassMode.f) {
                        if (!jc0Var.b(false)) {
                            FrameLayout frameLayout = galleryActivity.A2;
                            if (frameLayout != null) {
                                frameLayout.postInvalidateOnAnimation();
                            }
                            break;
                        } else {
                            galleryActivity.m = false;
                            e00 e00Var = galleryActivity.D2;
                            if (e00Var != null) {
                                e00Var.a();
                            }
                            e00 e00Var2 = galleryActivity.C3;
                            if (e00Var2 != null && galleryActivity.H3) {
                                e00Var2.a();
                            }
                            e00 e00Var3 = galleryActivity.i3;
                            if (e00Var3 != null && galleryActivity.s3) {
                                e00Var3.a();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                GalleryActivity galleryActivity2 = this.e;
                if (galleryActivity2.s3 && galleryActivity2.m) {
                    jc0 jc0Var2 = galleryActivity2.h;
                    if (jc0Var2.F != LiquidGlass$GlassMode.f) {
                        if (!jc0Var2.b(false)) {
                            FrameLayout frameLayout2 = galleryActivity2.h3;
                            if (frameLayout2 != null) {
                                frameLayout2.postInvalidateOnAnimation();
                            }
                        } else {
                            galleryActivity2.m = false;
                            e00 e00Var4 = galleryActivity2.i3;
                            if (e00Var4 != null) {
                                e00Var4.a();
                            }
                            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = galleryActivity2.o3;
                            if (liquidGlass$LiquidGlassPanel != null) {
                                liquidGlass$LiquidGlassPanel.invalidate();
                            }
                            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = galleryActivity2.r3;
                            if (liquidGlass$LiquidGlassPanel2 != null) {
                                liquidGlass$LiquidGlassPanel2.invalidate();
                            }
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
