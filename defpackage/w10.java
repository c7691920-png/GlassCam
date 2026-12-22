package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w10 extends View {
    public Bitmap d;
    public Bitmap e;
    public Bitmap f;
    public boolean g;
    public int h;
    public int i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final RectF p;
    public final RectF q;
    public int r;
    public float s;
    public float t;
    public float u;
    public z10 v;
    public final /* synthetic */ c20 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w10(c20 c20Var, Activity activity) {
        super(activity);
        this.w = c20Var;
        this.g = false;
        this.h = 0;
        this.i = 0;
        this.j = new Paint(3);
        Paint paint = new Paint();
        this.k = paint;
        Paint paint2 = new Paint(1);
        this.l = paint2;
        Paint paint3 = new Paint(1);
        this.m = paint3;
        Paint paint4 = new Paint(1);
        this.n = paint4;
        Paint paint5 = new Paint(1);
        this.o = paint5;
        this.p = new RectF();
        this.q = new RectF();
        this.r = -1;
        this.u = 1.0f;
        paint.setColor(-2013265920);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(c20Var.r(1.2f));
        paint2.setColor(-855638017);
        paint3.setStyle(style);
        paint3.setStrokeWidth(c20Var.r(3.2f));
        paint3.setStrokeCap(Paint.Cap.SQUARE);
        paint4.setStyle(style);
        paint4.setStrokeWidth(c20Var.r(0.8f));
        paint4.setColor(1895825407);
        paint5.setStyle(style);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
    }

    public final void a(Bitmap bitmap) {
        this.d = bitmap;
        invalidate();
    }

    public final void b(Bitmap bitmap, boolean z) {
        Bitmap bitmap2;
        if (this.g && (bitmap2 = this.e) != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
            this.e.recycle();
        }
        this.e = bitmap;
        this.g = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int height;
        float f;
        Bitmap bitmap;
        Bitmap bitmap2;
        int width2 = getWidth();
        int height2 = getHeight();
        Bitmap bitmap3 = this.d;
        boolean z = (bitmap3 == null || bitmap3.isRecycled()) ? false : true;
        c20 c20Var = this.w;
        boolean z2 = (!c20Var.A || c20Var.j0 || (bitmap2 = this.e) == null || bitmap2.isRecycled()) ? false : true;
        boolean z3 = c20Var.A && ((this.h > 0 && this.i > 0) || z2);
        if (width2 <= 0 || height2 <= 0) {
            return;
        }
        if (z || z3) {
            float f2 = width2;
            float fR = c20Var.r(14.0f) * 2.0f;
            float fMax = Math.max(1.0f, f2 - fR);
            float f3 = height2;
            float fMax2 = Math.max(1.0f, f3 - fR);
            boolean z4 = c20Var.A;
            Paint paint = this.j;
            RectF rectF = this.p;
            Bitmap bitmap4 = null;
            if (!z4 && c20Var.p.w && c20Var.s != 2 && (bitmap = this.f) != null && !bitmap.isRecycled()) {
                float width3 = this.f.getWidth();
                float height3 = this.f.getHeight();
                float fMin = Math.min(fMax / Math.max(1.0f, width3), fMax2 / Math.max(1.0f, height3));
                float f4 = width3 * fMin;
                float f5 = height3 * fMin;
                float f6 = (f2 - f4) * 0.5f;
                float f7 = (f3 - f5) * 0.5f;
                rectF.set(f6, f7, f4 + f6, f5 + f7);
                paint.setColorFilter(null);
                Matrix matrix = new Matrix();
                matrix.postScale(fMin, fMin);
                matrix.postTranslate(f6, f7);
                canvas.drawBitmap(this.f, matrix, paint);
                return;
            }
            if (z) {
                bitmap4 = this.d;
            } else if (z2) {
                bitmap4 = this.e;
            }
            if (z) {
                width = this.d.getWidth();
            } else {
                width = this.h;
                if (width <= 0) {
                    width = bitmap4 != null ? bitmap4.getWidth() : 1;
                }
            }
            float f8 = width;
            if (z) {
                height = this.d.getHeight();
            } else {
                height = this.i;
                if (height <= 0) {
                    height = bitmap4 != null ? bitmap4.getHeight() : 1;
                }
            }
            float f9 = height;
            int i = c20Var.p.h % 2;
            float f10 = i == 1 ? f9 : f8;
            if (i != 1) {
                f8 = f9;
            }
            float fMin2 = Math.min(fMax / f10, fMax2 / f8);
            float f11 = f10 * fMin2;
            float f12 = f8 * fMin2;
            float f13 = (f2 - f11) * 0.5f;
            float f14 = (f3 - f12) * 0.5f;
            rectF.set(f13, f14, f13 + f11, f14 + f12);
            paint.setColorFilter(new ColorMatrixColorFilter(c20.l(c20Var.p)));
            canvas.save();
            RectF rectF2 = this.q;
            v10 v10Var = c20Var.p;
            rectF2.set((v10Var.m * f11) + f13, (v10Var.n * f12) + f14, (v10Var.o * f11) + f13, (v10Var.p * f12) + f14);
            if (bitmap4 != null) {
                if (c20Var.s != 2) {
                    canvas.clipRect(rectF2);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.save();
                canvas.translate(f13, f14);
                v10 v10Var2 = c20Var.p;
                f = f12;
                c20.g(canvas, f11, f12, v10Var2.j, v10Var2.k, v10Var2.l);
                Matrix matrix2 = new Matrix();
                float width4 = bitmap4.getWidth();
                float height4 = bitmap4.getHeight();
                if (c20Var.p.i) {
                    matrix2.postScale(-1.0f, 1.0f, width4 * 0.5f, height4 * 0.5f);
                }
                int i2 = c20Var.p.h;
                if (i2 != 0) {
                    matrix2.postRotate(i2 * 90.0f, width4 * 0.5f, height4 * 0.5f);
                }
                RectF rectF3 = new RectF(0.0f, 0.0f, width4, height4);
                matrix2.mapRect(rectF3);
                matrix2.postTranslate(-rectF3.left, -rectF3.top);
                matrix2.postScale(f11 / Math.max(1.0f, rectF3.width()), f / Math.max(1.0f, rectF3.height()));
                canvas.drawBitmap(bitmap4, matrix2, paint);
                canvas.restore();
            } else {
                f = f12;
            }
            for (z10 z10Var : c20Var.r) {
                if (z10Var.c.size() >= 2) {
                    Paint paint2 = this.o;
                    paint2.setColor(z10Var.a);
                    paint2.setStrokeWidth(Math.max(3.0f, Math.min(f11, f) * z10Var.b));
                    Path path = new Path();
                    ArrayList arrayList = z10Var.c;
                    PointF pointF = (PointF) arrayList.get(0);
                    path.moveTo((pointF.x * f11) + f13, (pointF.y * f) + f14);
                    for (int i3 = 1; i3 < arrayList.size(); i3++) {
                        PointF pointF2 = (PointF) arrayList.get(i3);
                        path.lineTo((pointF2.x * f11) + f13, (pointF2.y * f) + f14);
                    }
                    canvas.drawPath(path, paint2);
                }
            }
            canvas.restore();
            if (c20Var.s != 2 || c20Var.w) {
                return;
            }
            float f15 = rectF.left;
            float f16 = rectF.top;
            float f17 = rectF.right;
            float f18 = rectF2.top;
            Paint paint3 = this.k;
            canvas.drawRect(f15, f16, f17, f18, paint3);
            canvas.drawRect(rectF.left, rectF2.bottom, rectF.right, rectF.bottom, paint3);
            canvas.drawRect(rectF.left, rectF2.top, rectF2.left, rectF2.bottom, paint3);
            canvas.drawRect(rectF2.right, rectF2.top, rectF.right, rectF2.bottom, paint3);
            canvas.drawRect(rectF2, this.l);
            if (this.r >= 0) {
                float fWidth = rectF2.width() / 3.0f;
                float fHeight = rectF2.height() / 3.0f;
                float f19 = rectF2.left + fWidth;
                float f20 = rectF2.top;
                float f21 = rectF2.bottom;
                Paint paint4 = this.n;
                canvas.drawLine(f19, f20, f19, f21, paint4);
                float f22 = (fWidth * 2.0f) + rectF2.left;
                canvas.drawLine(f22, rectF2.top, f22, rectF2.bottom, paint4);
                float f23 = rectF2.left;
                float f24 = rectF2.top + fHeight;
                canvas.drawLine(f23, f24, rectF2.right, f24, paint4);
                float f25 = rectF2.left;
                float f26 = (fHeight * 2.0f) + rectF2.top;
                canvas.drawLine(f25, f26, rectF2.right, f26, paint4);
            }
            Paint paint5 = this.m;
            paint5.setColor(c20Var.i ? -1 : -16777216);
            float fMin3 = Math.min(c20Var.r(18.0f), Math.min(rectF2.width(), rectF2.height()) * 0.25f);
            float f27 = rectF2.left;
            float f28 = rectF2.top;
            float f29 = rectF2.right;
            float f30 = rectF2.bottom;
            float f31 = f27 + fMin3;
            canvas.drawLine(f27, f28, f31, f28, paint5);
            float f32 = f28 + fMin3;
            canvas.drawLine(f27, f28, f27, f32, paint5);
            float f33 = f29 - fMin3;
            canvas.drawLine(f33, f28, f29, f28, paint5);
            canvas.drawLine(f29, f28, f29, f32, paint5);
            float f34 = f30 - fMin3;
            canvas.drawLine(f27, f34, f27, f30, paint5);
            canvas.drawLine(f27, f30, f31, f30, paint5);
            canvas.drawLine(f33, f30, f29, f30, paint5);
            canvas.drawLine(f29, f34, f29, f30, paint5);
            float f35 = (f27 + f29) * 0.5f;
            float f36 = (f28 + f30) * 0.5f;
            float f37 = fMin3 * 0.5f;
            float f38 = f35 - f37;
            float f39 = f35 + f37;
            canvas.drawLine(f38, f28, f39, f28, paint5);
            canvas.drawLine(f38, f30, f39, f30, paint5);
            float f40 = f36 - f37;
            float f41 = f37 + f36;
            canvas.drawLine(f27, f40, f27, f41, paint5);
            canvas.drawLine(f29, f40, f29, f41, paint5);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF = this.p;
        if (rectF.isEmpty()) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        c20 c20Var = this.w;
        if (c20Var.w) {
            float fMax = Math.max(0.0f, Math.min(1.0f, (x - rectF.left) / Math.max(1.0f, rectF.width())));
            float fMax2 = Math.max(0.0f, Math.min(1.0f, (y - rectF.top) / Math.max(1.0f, rectF.height())));
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                z10 z10Var = new z10(c20Var.x);
                this.v = z10Var;
                z10Var.c.add(new PointF(fMax, fMax2));
                c20Var.r.add(this.v);
                invalidate();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    z10 z10Var2 = this.v;
                    if (z10Var2 != null) {
                        z10Var2.c.add(new PointF(fMax, fMax2));
                        invalidate();
                    }
                    return true;
                }
                if (actionMasked != 3) {
                    return true;
                }
            }
            this.v = null;
            c20Var.R();
            return true;
        }
        if (c20Var.s != 2) {
            return false;
        }
        float fR = c20Var.r(32.0f);
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.r = -1;
            RectF rectF2 = this.q;
            double d = fR;
            if (Math.hypot(x - rectF2.left, y - rectF2.top) < d) {
                this.r = 0;
            } else if (Math.hypot(x - rectF2.right, y - rectF2.top) < d) {
                this.r = 1;
            } else if (Math.hypot(x - rectF2.left, y - rectF2.bottom) < d) {
                this.r = 2;
            } else if (Math.hypot(x - rectF2.right, y - rectF2.bottom) < d) {
                this.r = 3;
            } else if (rectF2.contains(x, y)) {
                this.r = 4;
            }
            if (this.r < 0) {
                return false;
            }
            c20Var.x();
            v10 v10Var = c20Var.p;
            this.u = (v10Var.o - v10Var.m) / Math.max(0.01f, v10Var.p - v10Var.n);
            this.s = x;
            this.t = y;
            invalidate();
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 2) {
                if (this.r < 0) {
                    return false;
                }
                float fMax3 = (x - this.s) / Math.max(1.0f, rectF.width());
                float fMax4 = (y - this.t) / Math.max(1.0f, rectF.height());
                this.s = x;
                this.t = y;
                int i = this.r;
                if (i == 4) {
                    v10 v10Var2 = c20Var.p;
                    float f = v10Var2.o;
                    float f2 = v10Var2.m;
                    float f3 = f - f2;
                    float f4 = v10Var2.p - v10Var2.n;
                    float fMax5 = Math.max(0.0f, Math.min(1.0f - f3, f2 + fMax3));
                    float fMax6 = Math.max(0.0f, Math.min(1.0f - f4, c20Var.p.n + fMax4));
                    v10 v10Var3 = c20Var.p;
                    v10Var3.m = fMax5;
                    v10Var3.o = fMax5 + f3;
                    v10Var3.n = fMax6;
                    v10Var3.p = fMax6 + f4;
                } else {
                    if (i == 0 || i == 2) {
                        v10 v10Var4 = c20Var.p;
                        v10Var4.m = Math.max(0.0f, Math.min(v10Var4.o - 0.14f, v10Var4.m + fMax3));
                    }
                    int i2 = this.r;
                    if (i2 == 1 || i2 == 3) {
                        v10 v10Var5 = c20Var.p;
                        v10Var5.o = Math.min(1.0f, Math.max(v10Var5.m + 0.14f, v10Var5.o + fMax3));
                    }
                    int i3 = this.r;
                    if (i3 == 0 || i3 == 1) {
                        v10 v10Var6 = c20Var.p;
                        v10Var6.n = Math.max(0.0f, Math.min(v10Var6.p - 0.14f, v10Var6.n + fMax4));
                    }
                    int i4 = this.r;
                    if (i4 == 2 || i4 == 3) {
                        v10 v10Var7 = c20Var.p;
                        v10Var7.p = Math.min(1.0f, Math.max(v10Var7.n + 0.14f, v10Var7.p + fMax4));
                    }
                    if (c20Var.v) {
                        float f5 = this.u;
                        if (f5 > 0.0f) {
                            v10 v10Var8 = c20Var.p;
                            float fMax7 = Math.max(0.14f, (v10Var8.o - v10Var8.m) / f5);
                            int i5 = this.r;
                            if (i5 == 0 || i5 == 1) {
                                float f6 = c20Var.p.p;
                                if (f6 - fMax7 < 0.0f) {
                                    float fMax8 = Math.max(0.14f, this.u * f6);
                                    if (this.r == 0) {
                                        v10 v10Var9 = c20Var.p;
                                        v10Var9.m = v10Var9.o - fMax8;
                                    } else {
                                        v10 v10Var10 = c20Var.p;
                                        v10Var10.o = v10Var10.m + fMax8;
                                    }
                                    fMax7 = f6;
                                }
                                v10 v10Var11 = c20Var.p;
                                v10Var11.n = Math.max(0.0f, v10Var11.p - fMax7);
                            } else {
                                float f7 = c20Var.p.n;
                                if (f7 + fMax7 > 1.0f) {
                                    fMax7 = 1.0f - f7;
                                    float fMax9 = Math.max(0.14f, this.u * fMax7);
                                    if (this.r == 2) {
                                        v10 v10Var12 = c20Var.p;
                                        v10Var12.m = v10Var12.o - fMax9;
                                    } else {
                                        v10 v10Var13 = c20Var.p;
                                        v10Var13.o = v10Var13.m + fMax9;
                                    }
                                }
                                v10 v10Var14 = c20Var.p;
                                v10Var14.p = Math.min(1.0f, v10Var14.n + fMax7);
                            }
                        }
                    }
                }
                c20Var.v();
                return true;
            }
            if (actionMasked2 != 3) {
                return true;
            }
        }
        this.r = -1;
        invalidate();
        return true;
    }
}
