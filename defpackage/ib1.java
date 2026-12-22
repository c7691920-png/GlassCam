package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class ib1 {
    public final TextPaint a;
    public final boolean b;
    public final boolean d;
    public final Layout e;
    public final int f;
    public final int g;
    public final int h;
    public final float i;
    public final float j;
    public final boolean k;
    public final Paint.FontMetricsInt l;
    public final int m;
    public final yb0[] n;
    public c80 p;
    public final boolean c = true;
    public final Rect o = new Rect();

    /* JADX WARN: Code duplicated, block: B:88:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01dd  */
    public ib1(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, e80 e80Var) {
        boolean z2;
        x71 x71Var;
        Layout layoutA;
        long j;
        yb0[] yb0VarArr;
        int i9;
        Paint.FontMetricsInt fontMetricsInt;
        boolean zA;
        BoringLayout boringLayoutA;
        this.a = textPaint;
        this.b = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = lb1.a(i2);
        Layout.Alignment alignment = ta1.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : ta1.b : ta1.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z3 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, d9.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = e80Var.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            x71 x71Var2 = vi1.h;
            if (metricsA == null || e80Var.b() > f || z3) {
                z2 = true;
                this.k = false;
                x71Var = x71Var2;
                layoutA = x71Var.a(new c81(charSequence, 0, charSequence.length(), textPaint, iCeil, textDirectionHeuristicA, alignment2, i3, truncateAt, (int) Math.ceil(d), 1.0f, 0.0f, i8, z, true, i4, i5, i6, i7, null, null));
            } else {
                this.k = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    z2 = true;
                    boringLayoutA = v9.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, true, truncateAt, iCeil);
                } else {
                    z2 = true;
                    boringLayoutA = w9.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
                }
                layoutA = boringLayoutA;
                x71Var = x71Var2;
            }
            this.e = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i3);
            this.f = iMin;
            int i10 = iMin - 1;
            this.d = iMin >= i3 && (layoutA.getEllipsisCount(i10) > 0 || layoutA.getLineEnd(i10) != charSequence.length());
            long j2 = lb1.b;
            if (z) {
                j = j2;
            } else {
                if (this.k) {
                    zA = Build.VERSION.SDK_INT >= 33 ? v9.c((BoringLayout) layoutA) : false;
                } else {
                    StaticLayout staticLayout = (StaticLayout) layoutA;
                    int i11 = Build.VERSION.SDK_INT;
                    zA = i11 >= 33 ? a81.a(staticLayout) : i11 >= 28 ? z2 : false;
                }
                if (zA) {
                    j = j2;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    Rect rectR = k2.r(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    int i12 = rectR.top;
                    int topPadding = i12 < lineAscent ? lineAscent - i12 : layoutA.getTopPadding();
                    rectR = iMin != 1 ? k2.r(paint, text, layoutA.getLineStart(i10), layoutA.getLineEnd(i10)) : rectR;
                    int lineDescent = layoutA.getLineDescent(i10);
                    int i13 = rectR.bottom;
                    int bottomPadding = i13 > lineDescent ? i13 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding == 0 && bottomPadding == 0) {
                        j = j2;
                    } else {
                        j = (((long) bottomPadding) & 4294967295L) | (((long) topPadding) << 32);
                    }
                }
            }
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text2 = layoutA.getText();
                g60.t(text2, "null cannot be cast to non-null type android.text.Spanned");
                if (eo0.h((Spanned) text2, yb0.class) || layoutA.getText().length() <= 0) {
                    CharSequence text3 = layoutA.getText();
                    g60.t(text3, "null cannot be cast to non-null type android.text.Spanned");
                    yb0VarArr = (yb0[]) ((Spanned) text3).getSpans(0, layoutA.getText().length(), yb0.class);
                } else {
                    yb0VarArr = null;
                }
            } else {
                yb0VarArr = null;
            }
            this.n = yb0VarArr;
            if (yb0VarArr != null) {
                int iMax = 0;
                int iMax2 = 0;
                for (yb0 yb0Var : yb0VarArr) {
                    int i14 = yb0Var.j;
                    iMax = i14 < 0 ? Math.max(iMax, Math.abs(i14)) : iMax;
                    int i15 = yb0Var.k;
                    if (i15 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i15));
                    }
                }
                j2 = (iMax == 0 && iMax2 == 0) ? lb1.b : (((long) iMax) << 32) | (((long) iMax2) & 4294967295L);
            }
            this.g = Math.max((int) (j >> 32), (int) (j2 >> 32));
            this.h = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
            TextPaint textPaint2 = this.a;
            yb0[] yb0VarArr2 = this.n;
            int i16 = this.f - 1;
            Layout layout = this.e;
            if (layout.getLineStart(i16) != layout.getLineEnd(i16) || yb0VarArr2 == null || yb0VarArr2.length == 0) {
                i9 = 0;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (yb0VarArr2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                yb0 yb0Var2 = yb0VarArr2[0];
                spannableString.setSpan(new yb0(yb0Var2.a, spannableString.length(), (i16 == 0 || !yb0Var2.d) ? yb0Var2.d : false, yb0Var2.d, yb0Var2.e), 0, spannableString.length(), 33);
                i9 = 0;
                StaticLayout staticLayoutA = x71Var.a(new c81(spannableString, 0, spannableString.length(), textPaint2, Integer.MAX_VALUE, textDirectionHeuristicA, z70.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 1.0f, 0.0f, 0, this.b, this.c, 0, 0, 0, 0, null, null));
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
                fontMetricsInt.top = staticLayoutA.getLineTop(0);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
            }
            this.m = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (d(i10) - f(i10))) : i9;
            this.l = fontMetricsInt;
            Layout layout2 = this.e;
            this.i = hm.K(layout2, i10, layout2.getPaint());
            Layout layout3 = this.e;
            this.j = hm.L(layout3, i10, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.e;
        return (z ? layout.getLineBottom(this.f - 1) : layout.getHeight()) + this.g + this.h + this.m;
    }

    public final c80 b() {
        c80 c80Var = this.p;
        if (c80Var != null) {
            return c80Var;
        }
        c80 c80Var2 = new c80(this.e);
        this.p = c80Var2;
        return c80Var2;
    }

    public final float c(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.g + ((i != this.f + (-1) || (fontMetricsInt = this.l) == null) ? this.e.getLineBaseline(i) : f(i) - fontMetricsInt.ascent);
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.f;
        int i3 = i2 - 1;
        Layout layout = this.e;
        if (i != i3 || (fontMetricsInt = this.l) == null) {
            return this.g + layout.getLineBottom(i) + (i == i2 + (-1) ? this.h : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int e(int i) {
        Layout layout = this.e;
        return layout.getEllipsisStart(i) == 0 ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final float f(int i) {
        return this.e.getLineTop(i) + (i == 0 ? 0 : this.g);
    }

    public final float g(int i, boolean z) {
        return (this.e.getLineForOffset(i) == this.f - 1 ? this.i + this.j : 0.0f) + b().e(i, true, z);
    }

    public final float h(int i, boolean z) {
        return (this.e.getLineForOffset(i) == this.f + (-1) ? this.i + this.j : 0.0f) + b().e(i, false, z);
    }
}
