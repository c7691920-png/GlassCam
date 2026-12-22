package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import com.ellioxf.smoothcam.LiquidGlass$CameraOverlayView;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlass$HistogramPanel;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class jc0 {
    public static volatile boolean J = false;
    public static volatile boolean K = false;
    public Bitmap G;
    public LiquidGlass$CameraOverlayView I;
    public TextureView l;
    public View m;
    public ic0 n;
    public TextureView o;
    public Bitmap p;
    public Bitmap a = Bitmap.createBitmap(240, 426, Bitmap.Config.ARGB_8888);
    public long b = 28;
    public float c = 1.35f;
    public int d = 100;
    public int e = 16;
    public int f = 40;
    public int g = 10;
    public int h = 25;
    public final ArrayList i = new ArrayList();
    public final int[] j = new int[2];
    public final RectF k = new RectF();
    public final Canvas q = new Canvas();
    public final Matrix r = new Matrix();
    public final Matrix s = new Matrix();
    public final Matrix t = new Matrix();
    public final Paint u = new Paint(2);
    public final int[] v = new int[2];
    public final int[] w = new int[2];
    public final Rect x = new Rect();
    public volatile boolean y = false;
    public long z = 0;
    public long A = 0;
    public long B = 0;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public LiquidGlass$GlassMode F = LiquidGlass$GlassMode.d;
    public boolean H = false;

    public static boolean o() {
        return Build.VERSION.SDK_INT < 33 || J || K;
    }

    public final void a(TextureView textureView) {
        this.l = textureView;
    }

    public final boolean b(boolean z) {
        View view;
        Bitmap bitmap;
        if (!this.D && this.F != LiquidGlass$GlassMode.f && !this.y && (view = this.m) != null && view.getWidth() > 0 && view.getHeight() > 0 && (bitmap = this.a) != null && !bitmap.isRecycled()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (!z && jUptimeMillis - this.z < Math.max(28L, this.b)) {
                return false;
            }
            this.z = jUptimeMillis;
            this.y = true;
            try {
                if ((view.getWidth() > view.getHeight()) != (this.a.getWidth() > this.a.getHeight())) {
                    Bitmap bitmap2 = this.a;
                    this.a = Bitmap.createBitmap(bitmap2.getHeight(), bitmap2.getWidth(), Bitmap.Config.ARGB_8888);
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                }
                this.q.setBitmap(this.a);
                Canvas canvas = this.q;
                canvas.drawColor(this.E ? -1 : -16777216);
                canvas.save();
                canvas.scale(this.a.getWidth() / view.getWidth(), this.a.getHeight() / view.getHeight());
                canvas.clipRect(0, 0, view.getWidth(), view.getHeight());
                view.getLocationInWindow(this.j);
                ic0 ic0Var = this.n;
                if (ic0Var != null) {
                    ic0Var.b(canvas, view);
                } else {
                    view.draw(canvas);
                    c(canvas, view);
                }
                canvas.restore();
                this.k.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
                this.C = true;
                this.B++;
                for (int i = 0; i < this.i.size(); i++) {
                    LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = (LiquidGlass$LiquidGlassPanel) this.i.get(i);
                    if (liquidGlass$LiquidGlassPanel.isShown() && liquidGlass$LiquidGlassPanel.x) {
                        liquidGlass$LiquidGlassPanel.d();
                    }
                }
                this.y = false;
                return true;
            } catch (Throwable unused) {
                this.y = false;
            }
        }
        return false;
    }

    public final void c(Canvas canvas, View view) {
        float f;
        float f2;
        int[] iArr = this.v;
        int[] iArr2 = this.w;
        Rect rect = this.x;
        TextureView textureView = this.o;
        if (canvas == null || view == null || textureView == null || !textureView.isAvailable() || textureView.getAlpha() <= 0.04f || textureView.getWidth() <= 0 || textureView.getHeight() <= 0) {
            return;
        }
        try {
            int iMax = Math.max(64, Math.min(220, this.a.getWidth()));
            int iMax2 = Math.max(64, Math.min(220, this.a.getHeight()));
            Bitmap bitmap = this.p;
            if (bitmap == null || bitmap.isRecycled() || this.p.getWidth() != iMax || this.p.getHeight() != iMax2) {
                Bitmap bitmap2 = this.p;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    this.p.recycle();
                }
                this.p = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            }
            textureView.getBitmap(this.p);
            if (this.p.getPixel(iMax >> 1, iMax2 >> 1) == 0 && this.p.getPixel(iMax >> 2, iMax2 >> 2) == 0 && this.p.getPixel((iMax * 3) >> 2, (iMax2 * 3) >> 2) == 0) {
                return;
            }
            Matrix matrix = this.s;
            textureView.getTransform(matrix);
            Matrix matrix2 = this.t;
            matrix2.set(textureView.getMatrix());
            Matrix matrix3 = this.r;
            matrix3.reset();
            matrix3.postScale(textureView.getWidth() / iMax, textureView.getHeight() / iMax2);
            matrix3.postConcat(matrix);
            matrix3.postConcat(matrix2);
            Object parent = textureView.getParent();
            int width = view.getWidth();
            int height = view.getHeight();
            boolean z = parent instanceof View;
            int[] iArr3 = this.j;
            if (z) {
                View view2 = (View) parent;
                view2.getLocationInWindow(iArr2);
                view.getLocationInWindow(iArr3);
                f = iArr2[0] - iArr3[0];
                f2 = iArr2[1] - iArr3[1];
                width = view2.getWidth();
                height = view2.getHeight();
                matrix3.postTranslate(textureView.getLeft() + f, textureView.getTop() + f2);
            } else {
                textureView.getLocationInWindow(iArr);
                view.getLocationInWindow(iArr3);
                matrix3.postTranslate(iArr[0] - iArr3[0], iArr[1] - iArr3[1]);
                f = 0.0f;
                f2 = 0.0f;
            }
            Paint paint = this.u;
            paint.setAlpha(Math.round(Math.max(0.0f, Math.min(1.0f, textureView.getAlpha())) * 255.0f));
            canvas.save();
            canvas.clipRect(textureView.getLeft() + f, textureView.getTop() + f2, Math.min(width + f, textureView.getRight() + f), Math.min(height + f2, textureView.getBottom() + f2));
            if (textureView.getClipBounds(rect)) {
                canvas.clipRect(textureView.getLeft() + f + rect.left, textureView.getTop() + f2 + rect.top, f + textureView.getLeft() + rect.right, f2 + textureView.getTop() + rect.bottom);
            }
            canvas.drawBitmap(this.p, matrix3, paint);
            canvas.restore();
        } catch (Throwable unused) {
        }
    }

    public final int d() {
        return this.h;
    }

    public final int e() {
        return this.f;
    }

    public final void f(boolean z) {
        TextureView textureView;
        long jMax;
        Bitmap bitmap;
        if (!this.D && (textureView = this.l) != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.H && this.I != null && (bitmap = this.G) != null && jUptimeMillis - this.A >= 52) {
                this.A = jUptimeMillis;
                try {
                    textureView.getBitmap(bitmap);
                    this.I.d(this.G);
                } catch (Exception unused) {
                }
            }
            if (K) {
                jMax = Math.max(this.b, z ? 220L : 150L);
            } else {
                jMax = this.b;
                if (z) {
                    jMax = Math.max(jMax, 44L);
                }
            }
            if (jUptimeMillis - this.z < jMax) {
                return;
            }
            for (int i = 0; i < this.i.size(); i++) {
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = (LiquidGlass$LiquidGlassPanel) this.i.get(i);
                if (liquidGlass$LiquidGlassPanel.isShown() && liquidGlass$LiquidGlassPanel.getAlpha() > 0.01f) {
                    boolean z2 = liquidGlass$LiquidGlassPanel instanceof LiquidGlass$HistogramPanel;
                    LiquidGlass$GlassMode liquidGlass$GlassMode = LiquidGlass$GlassMode.f;
                    if (z2 || (this.F != liquidGlass$GlassMode && liquidGlass$LiquidGlassPanel.x)) {
                        this.z = jUptimeMillis;
                        try {
                            textureView.getBitmap(this.a);
                            if ((this.B & 7) == 0 || this.k.isEmpty()) {
                                textureView.getLocationInWindow(this.j);
                            }
                            if (this.k.isEmpty()) {
                                this.k.set(0.0f, 0.0f, textureView.getWidth(), textureView.getHeight());
                            }
                            this.C = true;
                            this.B++;
                            for (int i2 = 0; i2 < this.i.size(); i2++) {
                                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = (LiquidGlass$LiquidGlassPanel) this.i.get(i2);
                                if (liquidGlass$LiquidGlassPanel2.isShown() && liquidGlass$LiquidGlassPanel2.getAlpha() > 0.01f && ((liquidGlass$LiquidGlassPanel2 instanceof LiquidGlass$HistogramPanel) || (this.F != liquidGlass$GlassMode && liquidGlass$LiquidGlassPanel2.x))) {
                                    liquidGlass$LiquidGlassPanel2.d();
                                }
                            }
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void g(int i) {
        int i2 = 0;
        int iMax = Math.max(0, Math.min(100, i));
        if (iMax == this.e) {
            return;
        }
        this.e = iMax;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((LiquidGlass$LiquidGlassPanel) arrayList.get(i2)).e();
            i2++;
        }
    }

    public final void h(LiquidGlass$GlassMode liquidGlass$GlassMode) {
        if (this.F == liquidGlass$GlassMode) {
            return;
        }
        this.F = liquidGlass$GlassMode;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                return;
            }
            ((LiquidGlass$LiquidGlassPanel) arrayList.get(i)).e();
            i++;
        }
    }

    public final void i(int i) {
        int i2 = 0;
        int iMax = Math.max(0, Math.min(100, i));
        if (iMax == this.h) {
            return;
        }
        this.h = iMax;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((LiquidGlass$LiquidGlassPanel) arrayList.get(i2)).e();
            i2++;
        }
    }

    public final void j(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                return;
            }
            ((LiquidGlass$LiquidGlassPanel) arrayList.get(i)).e();
            i++;
        }
    }

    public final void k(int i) {
        Bitmap bitmap;
        int i2 = 0;
        int iMax = Math.max(0, Math.min(100, i));
        float f = iMax / 100.0f;
        int iD = z1.d(f, 204.0f, 36.0f);
        int iRound = Math.round(iD * 1.7777778f);
        float f2 = (0.67f * f) + 0.68f;
        if (iMax == this.d && (bitmap = this.a) != null && !bitmap.isRecycled() && this.a.getWidth() == iD && this.a.getHeight() == iRound && Math.abs(this.c - f2) < 0.005f) {
            return;
        }
        this.d = iMax;
        this.b = z1.d(f, 12.0f, 16.0f);
        this.c = f2;
        Bitmap bitmap2 = this.a;
        this.a = Bitmap.createBitmap(iD, iRound, Bitmap.Config.ARGB_8888);
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        this.C = false;
        this.B++;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((LiquidGlass$LiquidGlassPanel) arrayList.get(i2)).e();
            i2++;
        }
    }

    public final void l(int i) {
        int i2 = 0;
        int iMax = Math.max(0, Math.min(100, i));
        if (iMax == this.f) {
            return;
        }
        this.f = iMax;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((LiquidGlass$LiquidGlassPanel) arrayList.get(i2)).e();
            i2++;
        }
    }

    public final void m(int i) {
        int i2 = 0;
        int iMax = Math.max(0, Math.min(100, i));
        if (iMax == this.g) {
            return;
        }
        this.g = iMax;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((LiquidGlass$LiquidGlassPanel) arrayList.get(i2)).e();
            i2++;
        }
    }

    public final void n(Matrix matrix, int i, int i2) {
        RectF rectF = this.k;
        rectF.set(0.0f, 0.0f, i, i2);
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i3 >= arrayList.size()) {
                return;
            }
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = (LiquidGlass$LiquidGlassPanel) arrayList.get(i3);
            if (liquidGlass$LiquidGlassPanel.isShown()) {
                liquidGlass$LiquidGlassPanel.d();
            }
            i3++;
        }
    }
}
