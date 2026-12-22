package defpackage;

import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c5 {
    public final g5 a;
    public final int b;
    public final long c;
    public final ib1 d;
    public final CharSequence e;
    public final Object f;

    /* JADX WARN: Code duplicated, block: B:104:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    public c5(g5 g5Var, int i, boolean z, long j) {
        int i2;
        int i3;
        q31[] q31VarArr;
        Object obj;
        vv0 vv0Var;
        float fG;
        this.a = g5Var;
        this.b = i;
        this.c = j;
        if (rk.i(j) != 0 || rk.j(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        vb1 vb1Var = g5Var.b;
        CharSequence charSequence = g5Var.h;
        CharSequence charSequence2 = charSequence;
        if (z) {
            charSequence2 = charSequence;
            if (!xb1.a(vb1Var.a.h, en0.o(0))) {
                charSequence2 = charSequence;
                if (!xb1.a(vb1Var.a.h, xb1.c)) {
                    lr0 lr0Var = vb1Var.b;
                    charSequence2 = charSequence;
                    if (!sa1.a(lr0Var.a, Integer.MIN_VALUE)) {
                        int i4 = lr0Var.a;
                        charSequence2 = charSequence;
                        if (!sa1.a(i4, 5)) {
                            charSequence2 = charSequence;
                            if (!sa1.a(i4, 4)) {
                                int length = charSequence.length();
                                charSequence2 = charSequence;
                                if (length != 0) {
                                    Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                                    spannableString.setSpan(new u40(), spannableString.length() - 1, spannableString.length() - 1, 33);
                                    charSequence2 = spannableString;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.e = charSequence2;
        int i5 = vb1Var.b.a;
        int i6 = sa1.a(i5, 1) ? 3 : sa1.a(i5, 2) ? 4 : sa1.a(i5, 3) ? 2 : (!sa1.a(i5, 5) && sa1.a(i5, 6)) ? 1 : 0;
        lr0 lr0Var2 = vb1Var.b;
        boolean zA = sa1.a(lr0Var2.a, 4);
        int i7 = wi0.C(lr0Var2.h, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i8 = lr0Var2.g;
        int i9 = i8 & 255;
        if (yi0.n(i9, 1)) {
            i2 = 0;
        } else if (yi0.n(i9, 2)) {
            i2 = 1;
        } else if (yi0.n(i9, 3)) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        int i10 = (i8 >> 8) & 255;
        if (od1.E(i10, 1)) {
            i3 = 0;
        } else if (od1.E(i10, 2)) {
            i3 = 1;
        } else if (od1.E(i10, 3)) {
            i3 = 2;
        } else if (od1.E(i10, 4)) {
            i3 = 3;
        } else {
            i3 = 0;
        }
        int i11 = (i8 >> 16) & 255;
        int i12 = (i11 != 1 && i11 == 2) ? 1 : 0;
        TextUtils.TruncateAt truncateAt = z ? TextUtils.TruncateAt.END : null;
        ib1 ib1VarA = a(i6, zA ? 1 : 0, truncateAt, i, i7, i2, i3, i12);
        if (!z || ib1VarA.a() <= rk.g(j) || i <= 1) {
            this.d = ib1VarA;
        } else {
            int iG = rk.g(j);
            int i13 = 0;
            while (true) {
                int i14 = ib1VarA.f;
                if (i13 >= i14) {
                    i13 = i14;
                    break;
                } else if (ib1VarA.d(i13) > iG) {
                    break;
                } else {
                    i13++;
                }
            }
            if (i13 >= 0 && i13 != this.b) {
                ib1VarA = a(i6, zA ? 1 : 0, truncateAt, i13 < 1 ? 1 : i13, i7, i2, i3, i12);
            }
            this.d = ib1VarA;
        }
        g5 g5Var2 = this.a;
        x61 x61Var = vb1Var.a;
        g5Var2.g.c(x61Var.a.g(), go0.a(c(), b()), x61Var.a.a());
        ib1 ib1Var = this.d;
        if (ib1Var.e.getText() instanceof Spanned) {
            Layout layout = ib1Var.e;
            CharSequence text = layout.getText();
            g60.t(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), q31.class) != spanned.length()) {
                CharSequence text2 = layout.getText();
                g60.t(text2, "null cannot be cast to non-null type android.text.Spanned");
                q31VarArr = (q31[]) ((Spanned) text2).getSpans(0, layout.getText().length(), q31.class);
            } else {
                q31VarArr = null;
            }
        } else {
            q31VarArr = null;
        }
        if (q31VarArr != null) {
            int i15 = 0;
            while (true) {
                if (!(i15 < q31VarArr.length)) {
                    break;
                }
                int i16 = i15 + 1;
                try {
                    q31VarArr[i15].c.setValue(new g41(go0.a(c(), b())));
                    i15 = i16;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
        }
        CharSequence charSequence3 = this.e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), ys0.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj2 : spans) {
                ys0 ys0Var = (ys0) obj2;
                int spanStart = spanned2.getSpanStart(ys0Var);
                int spanEnd = spanned2.getSpanEnd(ys0Var);
                int lineForOffset = this.d.e.getLineForOffset(spanStart);
                boolean z2 = lineForOffset >= this.b;
                boolean z3 = this.d.e.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.d.e.getEllipsisStart(lineForOffset);
                boolean z4 = spanEnd > this.d.e(lineForOffset);
                if (z3 || z4 || z2) {
                    vv0Var = null;
                } else {
                    int iOrdinal = (this.d.e.isRtlCharAt(spanStart) ? ResolvedTextDirection.e : ResolvedTextDirection.d).ordinal();
                    if (iOrdinal == 0) {
                        fG = this.d.g(spanStart, false);
                    } else {
                        if (iOrdinal != 1) {
                            throw new ei();
                        }
                        float fG2 = this.d.g(spanStart, false);
                        if (!ys0Var.d) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                        }
                        fG = fG2 - ys0Var.b;
                    }
                    if (!ys0Var.d) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                    }
                    float f = ys0Var.b + fG;
                    float fC = this.d.c(lineForOffset) - ys0Var.b();
                    vv0Var = new vv0(fG, fC, f, ys0Var.b() + fC);
                }
                arrayList.add(vv0Var);
            }
            obj = arrayList;
        } else {
            obj = qr.d;
        }
        this.f = obj;
    }

    public final ib1 a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        float fC = c();
        g5 g5Var = this.a;
        d5 d5Var = e5.a;
        gt0 gt0Var = g5Var.b.c;
        return new ib1(this.e, fC, g5Var.g, i, truncateAt, g5Var.l, false, i3, i5, i6, i7, i4, i2, g5Var.i);
    }

    public final float b() {
        return this.d.a();
    }

    public final float c() {
        return rk.h(this.c);
    }

    public final void d(rd rdVar) {
        Canvas canvasA = q2.a(rdVar);
        ib1 ib1Var = this.d;
        if (ib1Var.d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, c(), b());
        }
        if (canvasA.getClipBounds(ib1Var.o)) {
            int i = ib1Var.g;
            if (i != 0) {
                canvasA.translate(0.0f, i);
            }
            ua1 ua1Var = lb1.a;
            ua1Var.a = canvasA;
            ib1Var.e.draw(ua1Var);
            if (i != 0) {
                canvasA.translate(0.0f, (-1) * i);
            }
        }
        if (ib1Var.d) {
            canvasA.restore();
        }
    }

    public final void e(rd rdVar, long j, r31 r31Var, ya1 ya1Var, g60 g60Var, int i) {
        g5 g5Var = this.a;
        o5 o5Var = g5Var.g;
        int i2 = o5Var.c;
        o5Var.d(j);
        o5Var.f(r31Var);
        o5Var.g(ya1Var);
        o5Var.e(g60Var);
        o5Var.b(i);
        d(rdVar);
        g5Var.g.b(i2);
    }

    public final void f(rd rdVar, ta taVar, float f, r31 r31Var, ya1 ya1Var, g60 g60Var, int i) {
        o5 o5Var = this.a.g;
        int i2 = o5Var.c;
        o5Var.c(taVar, go0.a(c(), b()), f);
        o5Var.f(r31Var);
        o5Var.g(ya1Var);
        o5Var.e(g60Var);
        o5Var.b(i);
        d(rdVar);
        o5Var.b(i2);
    }
}
