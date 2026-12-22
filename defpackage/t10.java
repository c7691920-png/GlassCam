package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class t10 extends View {
    public final /* synthetic */ int d = 0;
    public final Paint e;
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ KeyEvent.Callback i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t10(c20 c20Var, GalleryActivity galleryActivity, int i, String str, boolean z) {
        super(galleryActivity);
        this.i = c20Var;
        this.f = i;
        this.g = str;
        this.h = z;
        this.e = new Paint(1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        switch (this.d) {
            case 0:
                int width = getWidth();
                int height = getHeight();
                if (width > 4 && height > 4) {
                    c20 c20Var = (c20) this.i;
                    int iQ = c20Var.q(2.5f);
                    canvas.save();
                    float f = iQ;
                    canvas.translate(f, f);
                    int i2 = iQ * 2;
                    wg1.h(canvas, width - i2, height - i2, this.f, c20Var.l, this.g, c20Var.p.A);
                    canvas.restore();
                    Paint paint = this.e;
                    paint.setStyle(Paint.Style.STROKE);
                    boolean z = this.h;
                    paint.setStrokeWidth(z ? c20Var.q(2.2f) : Math.max(1.0f, c20Var.q(0.8f)));
                    if (z) {
                        i = c20Var.l | (-16777216);
                    } else {
                        i = c20Var.i ? 872415231 : 855638016;
                    }
                    paint.setColor(i);
                    float fMin = Math.min(width, height) * 0.11f;
                    canvas.drawRoundRect(new RectF(c20Var.q(1.2f), c20Var.q(1.2f), width - c20Var.q(1.2f), height - c20Var.q(1.2f)), fMin, fMin, paint);
                    break;
                }
                break;
            default:
                int width2 = getWidth();
                int height2 = getHeight();
                if (width2 > 4 && height2 > 4) {
                    MainActivity mainActivity = (MainActivity) this.i;
                    int iA = MainActivity.a(mainActivity, 2.5f);
                    canvas.save();
                    float f2 = iA;
                    canvas.translate(f2, f2);
                    int i3 = iA * 2;
                    wg1.h(canvas, width2 - i3, height2 - i3, this.f, mainActivity.d, this.g, mainActivity.X4);
                    canvas.restore();
                    Paint paint2 = this.e;
                    paint2.setStyle(Paint.Style.STROKE);
                    boolean z2 = this.h;
                    paint2.setStrokeWidth(z2 ? MainActivity.a(mainActivity, 2.2f) : Math.max(1.0f, MainActivity.a(mainActivity, 0.8f)));
                    paint2.setColor(z2 ? mainActivity.d | (-16777216) : 872415231);
                    float fMin2 = Math.min(width2, height2) * 0.11f;
                    canvas.drawRoundRect(new RectF(MainActivity.a(mainActivity, 1.2f), MainActivity.a(mainActivity, 1.2f), width2 - MainActivity.a(mainActivity, 1.2f), height2 - MainActivity.a(mainActivity, 1.2f)), fMin2, fMin2, paint2);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t10(MainActivity mainActivity, MainActivity mainActivity2, int i, String str, boolean z) {
        super(mainActivity2);
        this.i = mainActivity;
        this.f = i;
        this.g = str;
        this.h = z;
        this.e = new Paint(1);
    }
}
