package defpackage;

import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vx implements ic0, vc0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;

    public /* synthetic */ vx(GalleryActivity galleryActivity, int i) {
        this.a = i;
        this.b = galleryActivity;
    }

    @Override // defpackage.vc0
    public void a(int i) {
        GalleryActivity galleryActivity = this.b;
        TextView textView = galleryActivity.V0;
        if (textView != null) {
            textView.setText(GalleryActivity.v(i));
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - galleryActivity.a1 >= 95) {
            galleryActivity.a1 = jUptimeMillis;
            galleryActivity.i0(i);
        }
    }

    @Override // defpackage.ic0
    public void b(Canvas canvas, View view) {
        switch (this.a) {
            case 0:
                GalleryActivity galleryActivity = this.b;
                if (!galleryActivity.H3 || galleryActivity.u3 == null || galleryActivity.v3 == null) {
                    g00 g00Var = galleryActivity.C2;
                    if (g00Var != null) {
                        g00Var.draw(canvas);
                    }
                } else {
                    canvas.save();
                    canvas.translate(galleryActivity.u3.getTranslationX() + galleryActivity.u3.getLeft(), galleryActivity.u3.getTranslationY() + galleryActivity.u3.getTop());
                    canvas.scale(galleryActivity.u3.getScaleX(), galleryActivity.u3.getScaleY(), galleryActivity.u3.getPivotX(), galleryActivity.u3.getPivotY());
                    galleryActivity.v3.draw(canvas);
                    canvas.restore();
                }
                break;
            default:
                GalleryActivity galleryActivity2 = this.b;
                if (galleryActivity2.K != null) {
                    canvas.save();
                    canvas.translate(galleryActivity2.K.getTranslationX() + galleryActivity2.K.getLeft(), galleryActivity2.K.getTranslationY() + galleryActivity2.K.getTop());
                    m00 m00Var = galleryActivity2.L;
                    if (m00Var != null && m00Var.getVisibility() == 0 && galleryActivity2.L.getAlpha() > 0.02f) {
                        canvas.save();
                        canvas.translate(galleryActivity2.L.getTranslationX() + galleryActivity2.L.getLeft(), galleryActivity2.L.getTranslationY() + galleryActivity2.L.getTop());
                        galleryActivity2.L.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                    galleryActivity2.i.c(canvas, view);
                }
                HorizontalScrollView horizontalScrollView = galleryActivity2.c1;
                if (horizontalScrollView != null && galleryActivity2.b1 != null && !galleryActivity2.I1 && horizontalScrollView.getVisibility() == 0 && galleryActivity2.c1.getAlpha() > 0.04f) {
                    canvas.save();
                    canvas.translate(galleryActivity2.c1.getLeft() + galleryActivity2.b1.getLeft(), galleryActivity2.c1.getTop() + galleryActivity2.b1.getTop());
                    galleryActivity2.c1.draw(canvas);
                    canvas.restore();
                }
                FrameLayout frameLayout = galleryActivity2.o1;
                if (frameLayout != null && frameLayout.getVisibility() == 0 && galleryActivity2.p1 != null) {
                    canvas.save();
                    canvas.translate(galleryActivity2.o1.getLeft(), galleryActivity2.o1.getTop());
                    galleryActivity2.o1.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    public void c(int i, int i2) {
        GalleryActivity galleryActivity = this.b;
        switch (this.a) {
            case 1:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.I(i, i2);
                galleryActivity.g0(false);
                break;
            case 2:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
            default:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
            case 4:
                int[] iArr4 = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
        }
    }
}
