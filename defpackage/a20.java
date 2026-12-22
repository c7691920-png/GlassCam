package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class a20 extends View {
    public final /* synthetic */ int d = 0;
    public final Paint e;
    public int f;
    public float g;
    public float h;
    public boolean i;
    public float j;
    public Object k;
    public Object l;

    public a20(MainActivity mainActivity) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = 0;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = false;
        this.j = 0.0f;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        switch (this.d) {
            case 1:
                ValueAnimator valueAnimator = (ValueAnimator) this.k;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = (ValueAnimator) this.l;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                super.onDetachedFromWindow();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        Paint paint;
        switch (this.d) {
            case 0:
                int width = getWidth();
                int height = getHeight();
                if (width > 0 && height > 0) {
                    float f2 = getResources().getDisplayMetrics().density;
                    float f3 = width;
                    float f4 = f3 * 0.5f;
                    float f5 = f2 * 10.0f;
                    float f6 = (-this.g) * 16.0f * f5;
                    Paint paint2 = this.e;
                    paint2.setStrokeWidth(1.5f * f2);
                    for (int i = -24; i <= 24; i++) {
                        float f7 = (i * f5) + f4 + f6;
                        float f8 = 8.0f * f2;
                        if (f7 >= f8 && f7 <= f3 - f8) {
                            float fMin = Math.min(1.0f, Math.min(f7, f3 - f7) / (44.0f * f2));
                            boolean z = i % 5 == 0;
                            paint2.setColor((Math.round((z ? 210 : 88) * fMin) << 24) | (this.i ? 16777215 : 1316379));
                            float f9 = height * (z ? 0.36f : 0.28f);
                            float f10 = (height * 0.54f) - (f9 * 0.5f);
                            canvas.drawLine(f7, f10, f7, f10 + f9, paint2);
                        }
                    }
                    Paint paint3 = (Paint) this.l;
                    paint3.setStrokeWidth(f2 * 2.2f);
                    float f11 = height;
                    canvas.drawLine(f4, f11 * 0.16f, f4, f11 * 0.78f, paint3);
                    break;
                }
                break;
            default:
                float fMin2 = Math.min(getWidth(), getHeight()) / 96.0f;
                float f12 = fMin2 * 48.0f;
                float f13 = fMin2 * 44.0f;
                float f14 = f12 - f13;
                float f15 = f12 + f13;
                RectF rectF = new RectF(f14, f14, f15, f15);
                Paint paint4 = this.e;
                Paint.Style style = Paint.Style.STROKE;
                paint4.setStyle(style);
                paint4.setStrokeWidth(1.6f * fMin2);
                paint4.setColor(-14474458);
                canvas.drawCircle(f12, f12, f13, paint4);
                paint4.setColor(-855309);
                canvas.drawArc(rectF, -90.0f, this.g * 360.0f, false, paint4);
                if (this.i) {
                    paint4.setStrokeWidth(2.1f * fMin2);
                    Path path = new Path();
                    path.moveTo(32.0f * fMin2, 49.5f * fMin2);
                    path.lineTo(43.0f * fMin2, 60.5f * fMin2);
                    path.lineTo(64.0f * fMin2, fMin2 * 38.5f);
                    Path path2 = new Path();
                    PathMeasure pathMeasure = new PathMeasure(path, false);
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * this.j, path2, true);
                    canvas.drawPath(path2, paint4);
                } else {
                    float f16 = this.h;
                    float f17 = 1.0f;
                    if (f16 < 0.14f) {
                        f = f16 / 0.14f;
                    } else if (f16 > 0.86f) {
                        f16 = 1.0f - f16;
                        f = f16 / 0.14f;
                    } else {
                        f = 1.0f;
                    }
                    int iF = z1.f(f, 255.0f, 255, 0);
                    int i2 = (iF << 24) | 15921907;
                    float f18 = fMin2 * 1.5f;
                    paint4.setStrokeWidth(f18);
                    paint4.setColor(i2);
                    float fSin = 0.5f + (((float) Math.sin(((double) this.h) * 3.141592653589793d * 2.0d)) * 0.5f);
                    int i3 = this.f;
                    if (i3 == 0) {
                        int i4 = 0;
                        float f19 = fMin2 * 32.0f;
                        float f20 = fMin2 * 64.0f;
                        float f21 = 4.0f * fMin2;
                        canvas.drawRoundRect(new RectF(f19, f19, f20, f20), f21, f21, paint4);
                        for (int i5 = 3; i4 < i5; i5 = 3) {
                            float f22 = ((i4 * 8) + 40) * fMin2;
                            float f23 = fMin2 * 26.0f;
                            canvas.drawLine(f22, f23, f22, f19, paint4);
                            float f24 = fMin2 * 70.0f;
                            canvas.drawLine(f22, f20, f22, f24, paint4);
                            canvas.drawLine(f23, f22, f19, f22, paint4);
                            canvas.drawLine(f20, f22, f24, f22, paint4);
                            i4++;
                            f18 = f18;
                            f17 = f17;
                        }
                        float f25 = f18;
                        paint4.setStyle(Paint.Style.FILL);
                        int iRound = Math.round(((fSin * 210.0f) + 45.0f) * f);
                        int iRound2 = Math.round((((f17 - fSin) * 210.0f) + 45.0f) * f);
                        paint4.setColor((iRound << 24) | 15921907);
                        float f26 = fMin2 * 38.0f;
                        float f27 = fMin2 * 46.0f;
                        canvas.drawRoundRect(new RectF(f26, f26, f27, f27), f25, f25, paint4);
                        float f28 = 50.0f * fMin2;
                        float f29 = fMin2 * 58.0f;
                        canvas.drawRoundRect(new RectF(f28, f28, f29, f29), f25, f25, paint4);
                        paint4.setColor((iRound2 << 24) | 15921907);
                        canvas.drawRoundRect(new RectF(f28, f26, f29, f27), f25, f25, paint4);
                        canvas.drawRoundRect(new RectF(f26, f28, f27, f29), f25, f25, paint4);
                    } else if (i3 == 1) {
                        canvas.drawCircle(f12, f12, 12.0f * fMin2 * (1.0f - (((float) Math.sin((((double) this.h) * 3.141592653589793d) * 2.0d)) * 0.18f)), paint4);
                        paint4.setStyle(Paint.Style.FILL);
                        canvas.drawCircle(f12, f12, fMin2 * 4.0f, paint4);
                        for (int i6 = 0; i6 < 6; i6++) {
                            paint4.setColor((Math.round((Math.max(0.2f, Math.min(1.0f, (this.h - (i6 * 0.11f)) * 5.0f)) * f) * 255.0f) << 24) | 15921907);
                            double d = (((double) i6) * 3.141592653589793d) / 3.0d;
                            canvas.drawCircle(((float) ((Math.cos(d) * 26.0d) + 48.0d)) * fMin2, ((float) ((Math.sin(d) * 26.0d) + 48.0d)) * fMin2, 2.2f * fMin2, paint4);
                        }
                    } else if (i3 == 2) {
                        Path path3 = new Path();
                        float f30 = fMin2 * 28.0f;
                        path3.moveTo(f12, f30);
                        float f31 = 64.0f * fMin2;
                        path3.lineTo(68.0f * fMin2, f31);
                        path3.lineTo(f30, f31);
                        path3.close();
                        if (this.h > 0.35f) {
                            paint4.setStyle(Paint.Style.FILL);
                            paint4.setColor((Math.round((Math.min(1.0f, (this.h - 0.35f) * 2.5f) * f) * 38.0f) << 24) | 15921907);
                            canvas.drawPath(path3, paint4);
                        }
                        paint4.setStyle(style);
                        paint4.setColor(i2);
                        Path path4 = new Path();
                        PathMeasure pathMeasure2 = new PathMeasure(path3, false);
                        pathMeasure2.getSegment(0.0f, Math.min(1.0f, this.h * 1.8f) * pathMeasure2.getLength(), path4, true);
                        canvas.drawPath(path4, paint4);
                        float fMin3 = ((Math.min(1.0f, Math.max(0.0f, (this.h - 0.2f) / 0.7f)) * 36.0f) + 28.0f) * fMin2;
                        canvas.drawLine(z1.c(fMin2, 1.0f, fMin2, 26.0f, paint4), fMin3, fMin2 * 70.0f, fMin3, paint4);
                    } else if (i3 != 3) {
                        float fMax = Math.max(0.0f, 1.0f - (this.h * 1.5f));
                        if (fMax > 0.02f) {
                            paint = paint4;
                            paint.setColor((Math.round(iF * fMax) << 24) | 15921907);
                            Path path5 = new Path();
                            path5.moveTo(fMin2 * 22.0f, f12);
                            float f32 = fMin2 * 39.0f;
                            path5.lineTo(fMin2 * 28.0f, f32);
                            path5.lineTo(34.0f * fMin2, fMin2 * 56.0f);
                            path5.lineTo(fMin2 * 40.0f, 37.0f * fMin2);
                            path5.lineTo(fMin2 * 46.0f, 57.0f * fMin2);
                            path5.lineTo(52.0f * fMin2, f32);
                            path5.lineTo(fMin2 * 58.0f, 54.0f * fMin2);
                            path5.lineTo(64.0f * fMin2, f13);
                            path5.lineTo(fMin2 * 74.0f, f12);
                            canvas.drawPath(path5, paint);
                        } else {
                            paint = paint4;
                        }
                        float fMax2 = Math.max(0.0f, Math.min(1.0f, (this.h - 0.35f) / 0.55f));
                        if (fMax2 > 0.0f) {
                            paint.setColor(i2);
                            Path path6 = new Path();
                            path6.moveTo(fMin2 * 22.0f, f12);
                            Paint paint5 = paint;
                            path6.cubicTo(fMin2 * 40.0f, fMin2 * 43.0f, fMin2 * 56.0f, fMin2 * 53.0f, fMin2 * 74.0f, f12);
                            Path path7 = new Path();
                            PathMeasure pathMeasure3 = new PathMeasure(path6, false);
                            pathMeasure3.getSegment(0.0f, pathMeasure3.getLength() * fMax2, path7, true);
                            canvas.drawPath(path7, paint5);
                        }
                    } else {
                        paint4.setColor((Math.round(iF * 0.3f) << 24) | 15921907);
                        float f33 = fMin2 * 18.0f;
                        float f34 = fMin2 * 38.0f;
                        float f35 = fMin2 * 58.0f;
                        canvas.drawLine(f33, f34, f33, f35, paint4);
                        float f36 = fMin2 * 78.0f;
                        canvas.drawLine(f36, f34, f36, f35, paint4);
                        paint4.setColor(i2);
                        float fCos = (float) (Math.cos(((double) this.h) * 3.141592653589793d * 3.2d) * Math.exp(((double) this.h) * (-3.2d)) * (-24.0d));
                        canvas.save();
                        canvas.rotate(fCos, f12, f12);
                        canvas.drawLine(fMin2 * 22.0f, f12, fMin2 * 74.0f, f12, paint4);
                        canvas.restore();
                        paint4.setStyle(Paint.Style.FILL);
                        canvas.drawCircle(f12, f12, fMin2 * 3.0f, paint4);
                    }
                }
                break;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.d) {
            case 0:
                float f = getResources().getDisplayMetrics().density;
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.h = motionEvent.getX();
                    float f2 = this.g;
                    this.j = f2;
                    this.f = Math.round(f2 * 16.0f);
                    q10 q10Var = (q10) this.k;
                    if (q10Var != null) {
                        q10Var.a.x();
                    }
                } else if (actionMasked == 2) {
                    float fMax = Math.max(-1.0f, Math.min(1.0f, this.j - ((motionEvent.getX() - this.h) / (f * 160.0f))));
                    this.g = fMax;
                    int iRound = Math.round(fMax * 16.0f);
                    if (iRound != this.f) {
                        this.f = iRound;
                        yh.m(this, 0);
                    }
                    q10 q10Var2 = (q10) this.k;
                    if (q10Var2 != null) {
                        float f3 = this.g;
                        c20 c20Var = q10Var2.a;
                        c20Var.getClass();
                        float fMax2 = Math.max(-1.0f, Math.min(1.0f, f3));
                        int i = c20Var.s;
                        if (i == 0) {
                            int i2 = c20Var.t;
                            if (i2 == 0) {
                                c20Var.p.a = fMax2;
                            } else if (i2 == 1) {
                                c20Var.p.b = fMax2;
                            } else if (i2 == 2) {
                                c20Var.p.c = fMax2;
                            } else if (i2 == 3) {
                                c20Var.p.d = fMax2;
                            } else if (i2 == 4) {
                                c20Var.p.e = fMax2;
                            }
                            int iRound2 = Math.round(fMax2 * 100.0f);
                            String[] strArr = {m20.e("Brightness"), m20.e("Contrast"), m20.e("Saturation"), m20.e("Exposure"), m20.e("Warmth")};
                            TextView textView = c20Var.i1;
                            StringBuilder sb = new StringBuilder();
                            sb.append(strArr[c20Var.t]);
                            String string = "";
                            if (iRound2 != 0) {
                                StringBuilder sb2 = new StringBuilder(" ");
                                sb2.append(iRound2 > 0 ? "+" : "");
                                sb2.append(iRound2);
                                string = sb2.toString();
                            }
                            sb.append(string);
                            textView.setText(sb.toString());
                        } else if (i == 1) {
                            c20Var.p.g = Math.max(0.0f, Math.min(1.0f, (fMax2 + 1.0f) * 0.5f));
                            TextView textView2 = c20Var.i1;
                            v10 v10Var = c20Var.p;
                            textView2.setText(v10Var.f == 0 ? m20.e("Original") : m20.a("Intensity %d%%", Integer.valueOf(Math.round(v10Var.g * 100.0f))));
                        } else {
                            if (c20Var.A) {
                                c20Var.u = 0;
                            }
                            int i3 = c20Var.u;
                            if (i3 == 0) {
                                float f4 = fMax2 * 45.0f;
                                c20Var.p.j = f4;
                                c20Var.i1.setText(m20.a("Straighten %.0f°", Float.valueOf(f4)));
                            } else if (i3 == 1) {
                                float f5 = fMax2 * 30.0f;
                                c20Var.p.k = f5;
                                c20Var.i1.setText(m20.a("Vertical %.0f", Float.valueOf(f5)));
                            } else {
                                float f6 = fMax2 * 30.0f;
                                c20Var.p.l = f6;
                                c20Var.i1.setText(m20.a("Horizontal %.0f", Float.valueOf(f6)));
                            }
                        }
                        c20Var.v();
                    }
                    invalidate();
                }
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public a20(Activity activity) {
        super(activity);
        this.g = 0.0f;
        this.i = false;
        this.f = 0;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.l = paint2;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(-1656832);
        paint2.setStrokeCap(cap);
    }
}
