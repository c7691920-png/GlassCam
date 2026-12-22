package defpackage;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class g5 implements jr0 {
    public final String a;
    public final vb1 b;
    public final List c;
    public final List d;
    public final fw e;
    public final rn f;
    public final o5 g;
    public final CharSequence h;
    public final e80 i;
    public p7 j;
    public final boolean k;
    public final int l;

    /* JADX WARN: Code duplicated, block: B:11:0x0073  */
    /* JADX WARN: Code duplicated, block: B:14:0x007b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0449  */
    /* JADX WARN: Code duplicated, block: B:256:0x046c  */
    /* JADX WARN: Code duplicated, block: B:266:0x0493  */
    /* JADX WARN: Code duplicated, block: B:268:0x0497  */
    /* JADX WARN: Code duplicated, block: B:269:0x049a  */
    /* JADX WARN: Code duplicated, block: B:272:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:275:0x04be  */
    /* JADX WARN: Code duplicated, block: B:278:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:280:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:282:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:283:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:285:0x0502  */
    /* JADX WARN: Code duplicated, block: B:286:0x0509  */
    /* JADX WARN: Code duplicated, block: B:289:0x0512  */
    /* JADX WARN: Code duplicated, block: B:292:0x0519  */
    /* JADX WARN: Code duplicated, block: B:294:0x051f  */
    /* JADX WARN: Code duplicated, block: B:296:0x052b  */
    /* JADX WARN: Code duplicated, block: B:298:0x0534  */
    /* JADX WARN: Code duplicated, block: B:301:0x0542  */
    /* JADX WARN: Code duplicated, block: B:302:0x0545  */
    /* JADX WARN: Code duplicated, block: B:305:0x054b  */
    /* JADX WARN: Code duplicated, block: B:306:0x054e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0564  */
    /* JADX WARN: Code duplicated, block: B:312:0x0572  */
    /* JADX WARN: Code duplicated, block: B:314:0x0581  */
    /* JADX WARN: Code duplicated, block: B:317:0x0590  */
    /* JADX WARN: Code duplicated, block: B:338:0x0610  */
    /* JADX WARN: Code duplicated, block: B:341:0x0622  */
    /* JADX WARN: Code duplicated, block: B:349:0x063d  */
    /* JADX WARN: Code duplicated, block: B:355:0x0649  */
    /* JADX WARN: Code duplicated, block: B:365:0x0660  */
    /* JADX WARN: Code duplicated, block: B:371:0x066a  */
    /* JADX WARN: Code duplicated, block: B:374:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:376:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:379:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:381:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:383:0x06e4 A[LOOP:7: B:382:0x06e2->B:383:0x06e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:386:0x06f5 A[LOOP:8: B:385:0x06f3->B:386:0x06f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:389:0x0717  */
    /* JADX WARN: Code duplicated, block: B:391:0x071c  */
    /* JADX WARN: Code duplicated, block: B:393:0x0726  */
    /* JADX WARN: Code duplicated, block: B:395:0x072e  */
    /* JADX WARN: Code duplicated, block: B:396:0x0736  */
    /* JADX WARN: Code duplicated, block: B:398:0x073e  */
    /* JADX WARN: Code duplicated, block: B:409:0x0777  */
    /* JADX WARN: Code duplicated, block: B:414:0x078f  */
    /* JADX WARN: Code duplicated, block: B:422:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:476:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:478:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:498:0x094d  */
    /* JADX WARN: Code duplicated, block: B:502:0x095d  */
    /* JADX WARN: Code duplicated, block: B:504:0x096a  */
    /* JADX WARN: Code duplicated, block: B:506:0x0978 A[LOOP:6: B:505:0x0976->B:506:0x0978, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:509:0x0986  */
    /* JADX WARN: Code duplicated, block: B:513:0x099a  */
    /* JADX WARN: Instruction removed from duplicated block: B:504:0x096a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v93, types: [java.lang.Object, p7] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public g5(String str, vb1 vb1Var, List list, List list2, fw fwVar, rn rnVar) {
        Locale locale;
        int i;
        ?? r1;
        Spannable spannableString;
        xb0 xb0Var;
        long j;
        long jB;
        List list3;
        float fC;
        float f;
        eb1 eb1Var;
        ArrayList arrayList;
        int size;
        int i2;
        x61 x61Var;
        gw gwVar;
        boolean z;
        x61 x61Var2;
        v6 v6Var;
        int size2;
        int i3;
        Integer[] numArr;
        int i4;
        int size3;
        int i5;
        Integer[] numArr2;
        int iIntValue;
        int i6;
        Integer num;
        int iIntValue2;
        int size4;
        x61 x61VarC;
        int i7;
        ArrayList arrayList2;
        Integer[] numArr3;
        x61 x61Var3;
        int i8;
        int i9;
        int i10;
        int size5;
        int i11;
        boolean z2;
        List list4;
        j7 j7Var;
        int i12;
        int size6;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Object obj;
        x61 x61Var4;
        boolean z3;
        long j2;
        boolean zA;
        long j3;
        long j4;
        int length;
        int i21;
        boolean z4;
        boolean z5;
        ?? r2;
        ?? r3;
        me1 me1Var;
        int iMax;
        int iMin;
        vd1[] vd1VarArr;
        int i22;
        j7 j7Var2;
        xd0 xd0Var;
        Typeface typeface;
        int i23 = 0;
        this.a = str;
        this.b = vb1Var;
        List list5 = list;
        this.c = list5;
        this.d = list2;
        this.e = fwVar;
        this.f = rnVar;
        float density = rnVar.getDensity();
        o5 o5Var = new o5(1);
        ((TextPaint) o5Var).density = density;
        o5Var.b = ya1.b;
        o5Var.c = 3;
        o5Var.d = r31.d;
        this.g = o5Var;
        gt0 gt0Var = vb1Var.c;
        d1 d1Var = gr.a;
        d1 d1Var2 = gr.a;
        m71 m71VarV = (m71) d1Var2.e;
        if (m71VarV == null) {
            if (cr.k != null) {
                m71VarV = d1Var2.v();
                d1Var2.e = m71VarV;
            } else {
                m71VarV = yi0.d;
            }
        }
        this.k = ((Boolean) m71VarV.getValue()).booleanValue();
        int i24 = vb1Var.b.b;
        xd0 xd0Var2 = vb1Var.a.k;
        if (ab1.a(i24, 4)) {
            i = 2;
        } else if (ab1.a(i24, 5)) {
            i = 3;
        } else if (ab1.a(i24, 1)) {
            i = 0;
        } else if (ab1.a(i24, 2)) {
            i = 1;
        } else {
            if (!(ab1.a(i24, 3) ? true : ab1.a(i24, Integer.MIN_VALUE))) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((xd0Var2 == null || (locale = ((wd0) xd0Var2.d.get(0)).a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i = 2;
            } else {
                i = 3;
            }
        }
        this.l = i;
        f5 f5Var = new f5(i23, this);
        nb1 nb1Var = vb1Var.b.i;
        nb1Var = nb1Var == null ? nb1.c : nb1Var;
        o5Var.setFlags(nb1Var.b ? o5Var.getFlags() | 128 : o5Var.getFlags() & (-129));
        int i25 = nb1Var.a;
        if (i25 == 1) {
            o5Var.setFlags(o5Var.getFlags() | 64);
            o5Var.setHinting(0);
        } else if (i25 == 2) {
            o5Var.getFlags();
            o5Var.setHinting(1);
        } else if (i25 == 3) {
            o5Var.getFlags();
            o5Var.setHinting(0);
        } else {
            o5Var.getFlags();
        }
        x61 x61Var5 = vb1Var.a;
        boolean zIsEmpty = list.isEmpty();
        long jB2 = xb1.b(x61Var5.b);
        boolean zA2 = yb1.a(jB2, 4294967296L);
        long j5 = x61Var5.b;
        if (zA2) {
            o5Var.setTextSize(rnVar.L(j5));
        } else if (yb1.a(jB2, 8589934592L)) {
            o5Var.setTextSize(xb1.c(j5) * o5Var.getTextSize());
        }
        gw gwVar2 = x61Var5.f;
        if ((gwVar2 == null && x61Var5.d == null && x61Var5.c == null) ? false : true) {
            vw vwVar = x61Var5.c;
            vwVar = vwVar == null ? vw.f : vwVar;
            tw twVar = x61Var5.d;
            int i26 = twVar != null ? twVar.a : 0;
            uw uwVar = x61Var5.e;
            xd1 xd1VarB = ((hw) fwVar).b(gwVar2, vwVar, i26, uwVar != null ? uwVar.a : 1);
            if (xd1VarB instanceof xd1) {
                Object obj2 = xd1VarB.d;
                g60.t(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj2;
            } else {
                p7 p7Var = new p7(xd1VarB, this.j);
                this.j = p7Var;
                Object obj3 = p7Var.c;
                g60.t(obj3, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj3;
            }
            o5Var.setTypeface(typeface);
        }
        xd0 xd0Var3 = x61Var5.k;
        if (xd0Var3 != null) {
            xd0 xd0Var4 = xd0.f;
            p7 p7Var2 = at0.a;
            p7Var2.getClass();
            LocaleList localeList = LocaleList.getDefault();
            synchronized (((it0) p7Var2.c)) {
                try {
                    xd0Var = (xd0) p7Var2.b;
                    if (xd0Var == null || localeList != ((LocaleList) p7Var2.a)) {
                        int size7 = localeList.size();
                        ArrayList arrayList3 = new ArrayList(size7);
                        for (int i27 = 0; i27 < size7; i27++) {
                            arrayList3.add(new wd0(localeList.get(i27)));
                        }
                        xd0Var = new xd0(arrayList3);
                        p7Var2.a = localeList;
                        p7Var2.b = xd0Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!xd0Var3.equals(xd0Var)) {
                yd0.a.b(o5Var, xd0Var3);
            }
        }
        String str2 = x61Var5.g;
        if (str2 != null && !str2.equals("")) {
            o5Var.setFontFeatureSettings(str2);
        }
        db1 db1Var = x61Var5.j;
        if (db1Var != null && !db1Var.equals(db1.c)) {
            o5Var.setTextScaleX(o5Var.getTextScaleX() * db1Var.a);
            o5Var.setTextSkewX(o5Var.getTextSkewX() + db1Var.b);
        }
        cb1 cb1Var = x61Var5.a;
        o5Var.d(cb1Var.c());
        o5Var.c(cb1Var.g(), 9205357640488583168L, cb1Var.a());
        o5Var.f(x61Var5.n);
        o5Var.g(x61Var5.m);
        o5Var.e(x61Var5.o);
        long j6 = x61Var5.h;
        if (yb1.a(xb1.b(j6), 4294967296L) && xb1.c(j6) != 0.0f) {
            float textScaleX = o5Var.getTextScaleX() * o5Var.getTextSize();
            float fL = rnVar.L(j6);
            if (textScaleX != 0.0f) {
                o5Var.setLetterSpacing(fL / textScaleX);
            }
        } else if (yb1.a(xb1.b(j6), 8589934592L)) {
            o5Var.setLetterSpacing(xb1.c(j6));
        }
        boolean z6 = (zIsEmpty || !yb1.a(xb1.b(j6), 4294967296L) || xb1.c(j6) == 0.0f) ? false : true;
        long j7 = sg.g;
        long j8 = x61Var5.l;
        boolean z7 = (sg.c(j8, j7) || sg.c(j8, sg.f)) ? false : true;
        c9 c9Var = x61Var5.i;
        boolean z8 = (c9Var == null || Float.compare(c9Var.a, 0.0f) == 0) ? false : true;
        x61 x61Var6 = (z6 || z7 || z8) ? new x61(0L, 0L, (vw) null, (tw) null, (uw) null, (gw) null, (String) null, z6 ? j6 : xb1.c, z8 ? c9Var : null, (db1) null, (xd0) null, z7 ? j8 : j7, (ya1) null, (r31) null, 63103) : null;
        if (x61Var6 != null) {
            int size8 = list.size() + 1;
            ArrayList arrayList4 = new ArrayList(size8);
            int i28 = 0;
            while (i28 < size8) {
                if (i28 == 0) {
                    j7Var2 = new j7(0, this.a.length(), x61Var6);
                    i22 = 1;
                } else {
                    i22 = 1;
                    j7Var2 = (j7) this.c.get(i28 - 1);
                }
                arrayList4.add(j7Var2);
                i28 += i22;
            }
            list5 = arrayList4;
        }
        ?? r0 = this.a;
        float textSize = this.g.getTextSize();
        vb1 vb1Var2 = this.b;
        List list6 = this.d;
        rn rnVar2 = this.f;
        boolean z9 = this.k;
        d5 d5Var = e5.a;
        if (!z9) {
            r1 = r0;
        } else if (cr.k != null) {
            gt0 gt0Var2 = vb1Var2.c;
            if (gt0Var2 != null) {
                bt0 bt0Var = gt0Var2.a;
            }
            cr crVarA = cr.a();
            int length2 = r0.length();
            if (!(crVarA.b() == 1)) {
                throw new IllegalStateException("Not initialized yet");
            }
            if (length2 < 0) {
                throw new IllegalArgumentException("end cannot be negative");
            }
            if (!(length2 >= 0)) {
                throw new IllegalArgumentException("start should be <= than end");
            }
            if (!(r0.length() >= 0)) {
                throw new IllegalArgumentException("start should be < than charSequence length");
            }
            if (!(length2 <= r0.length())) {
                throw new IllegalArgumentException("end should be < than charSequence length");
            }
            if (r0.length() == 0 || length2 == 0) {
                r3 = r0;
            } else {
                ?? r7 = crVarA.e.b;
                r7.getClass();
                if (r0 instanceof Spannable) {
                    me1Var = new me1((Spannable) r0);
                } else if (!(r0 instanceof Spanned) || ((Spanned) r0).nextSpanTransition(-1, length2 + 1, vd1.class) > length2) {
                    me1Var = null;
                } else {
                    me1Var = new me1();
                    me1Var.a = false;
                    me1Var.b = new SpannableString(r0);
                }
                if (me1Var == null || (vd1VarArr = (vd1[]) me1Var.b.getSpans(0, length2, vd1.class)) == null || vd1VarArr.length <= 0) {
                    iMax = length2;
                    iMin = 0;
                } else {
                    int length3 = vd1VarArr.length;
                    iMax = length2;
                    int i29 = 0;
                    iMin = 0;
                    while (i29 < length3) {
                        int i30 = length3;
                        vd1 vd1Var = vd1VarArr[i29];
                        vd1[] vd1VarArr2 = vd1VarArr;
                        int spanStart = me1Var.b.getSpanStart(vd1Var);
                        int spanEnd = me1Var.b.getSpanEnd(vd1Var);
                        if (spanStart != iMax) {
                            me1Var.removeSpan(vd1Var);
                        }
                        iMin = Math.min(spanStart, iMin);
                        iMax = Math.max(spanEnd, iMax);
                        i29++;
                        vd1VarArr = vd1VarArr2;
                        length3 = i30;
                    }
                }
                if (iMin == iMax || iMin >= r0.length()) {
                    r3 = r0;
                } else {
                    me1 me1Var2 = (me1) r7.r(r0, iMin, iMax, Integer.MAX_VALUE, false, new q7(5, me1Var, (w4) r7.a));
                    if (me1Var2 != null) {
                        r3 = me1Var2.b;
                    } else {
                        r3 = r0;
                    }
                }
            }
            g60.s(r3);
            r1 = r3;
        } else {
            r1 = r0;
        }
        if (list5.isEmpty() && list6.isEmpty() && g60.p(vb1Var2.b.d, eb1.c)) {
            r2 = r1;
            if (!en0.q(vb1Var2.b.c)) {
                if (r1 instanceof Spannable) {
                    spannableString = (Spannable) r1;
                } else {
                    spannableString = new SpannableString(r1);
                }
                if (g60.p(vb1Var2.a.m, ya1.c)) {
                    spannableString.setSpan(e5.a, 0, r0.length(), 33);
                }
                lr0 lr0Var = vb1Var2.b;
                xb0Var = lr0Var.f;
                if (xb0Var == null) {
                }
                j = lr0Var.c;
                jB = xb1.b(j);
                list3 = list6;
                if (yb1.a(jB, 4294967296L)) {
                    if (rnVar2.p() > 1.05d) {
                        fC = (xb1.c(j) / xb1.c(rnVar2.X(textSize))) * textSize;
                    } else {
                        fC = rnVar2.L(j);
                    }
                } else if (yb1.a(jB, 8589934592L)) {
                    fC = xb1.c(j) * textSize;
                } else {
                    fC = Float.NaN;
                }
                f = fC;
                if (!Float.isNaN(f)) {
                    if (spannableString.length() != 0) {
                        length = spannableString.length() + 1;
                    } else {
                        if (spannableString.length() != 0) {
                            throw new NoSuchElementException("Char sequence is empty.");
                        }
                        if (spannableString.charAt(k81.q(spannableString)) == '\n') {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                    }
                    int i31 = length;
                    i21 = xb0Var.b;
                    if ((i21 & 1) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((i21 & 16) > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    spannableString.setSpan(new yb0(f, i31, z4, z5, xb0Var.a), 0, spannableString.length(), 33);
                }
                eb1Var = vb1Var2.b.d;
                if (eb1Var != null) {
                    long jO = en0.o(0);
                    j2 = eb1Var.a;
                    zA = xb1.a(j2, jO);
                    j3 = eb1Var.b;
                    if (zA) {
                        j4 = j3;
                        if (!xb1.a(j4, en0.o(0))) {
                        }
                    } else {
                        j4 = j3;
                    }
                    if (en0.q(j2)) {
                    }
                }
                arrayList = new ArrayList(list5.size());
                size = list5.size();
                for (i2 = 0; i2 < size; i2++) {
                    obj = list5.get(i2);
                    Object obj4 = ((j7) obj).a;
                    x61Var4 = (x61) obj4;
                    if (x61Var4.f != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        arrayList.add(obj);
                    } else {
                        arrayList.add(obj);
                    }
                }
                x61Var = vb1Var2.a;
                gwVar = x61Var.f;
                if (gwVar != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    x61Var2 = new x61(0L, 0L, x61Var.c, x61Var.d, x61Var.e, gwVar, (String) null, 0L, (c9) null, (db1) null, (xd0) null, 0L, (ya1) null, (r31) null, 65475);
                } else {
                    x61Var2 = new x61(0L, 0L, x61Var.c, x61Var.d, x61Var.e, gwVar, (String) null, 0L, (c9) null, (db1) null, (xd0) null, 0L, (ya1) null, (r31) null, 65475);
                }
                v6Var = new v6(3, spannableString, f5Var);
                if (arrayList.size() <= 1) {
                    size2 = arrayList.size();
                    i3 = size2 * 2;
                    numArr = new Integer[i3];
                    for (i4 = 0; i4 < i3; i4++) {
                        numArr[i4] = 0;
                    }
                    size3 = arrayList.size();
                    for (i5 = 0; i5 < size3; i5++) {
                        j7 j7Var3 = (j7) arrayList.get(i5);
                        numArr[i5] = Integer.valueOf(j7Var3.b);
                        numArr[i5 + size2] = Integer.valueOf(j7Var3.c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i3 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i6 = 0;
                    while (i6 < i3) {
                        num = numArr[i6];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList2 = arrayList;
                            numArr3 = numArr;
                            x61Var3 = x61Var2;
                            i8 = 1;
                        } else {
                            size4 = arrayList.size();
                            x61VarC = x61Var2;
                            i7 = 0;
                            while (i7 < size4) {
                                ArrayList arrayList5 = arrayList;
                                j7 j7Var4 = (j7) arrayList.get(i7);
                                Integer[] numArr4 = numArr;
                                i9 = j7Var4.b;
                                x61 x61Var7 = x61Var2;
                                i10 = j7Var4.c;
                                if (i9 == i10) {
                                }
                                i7++;
                                arrayList = arrayList5;
                                x61Var2 = x61Var7;
                                numArr = numArr4;
                            }
                            arrayList2 = arrayList;
                            numArr3 = numArr;
                            x61Var3 = x61Var2;
                            i8 = 1;
                            if (x61VarC != null) {
                                v6Var.e(x61VarC, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i6 += i8;
                        arrayList = arrayList2;
                        x61Var2 = x61Var3;
                        numArr = numArr3;
                    }
                } else if (!arrayList.isEmpty()) {
                    x61 x61Var8 = (x61) ((j7) arrayList.get(0)).a;
                    v6Var.e(x61Var2 != null ? x61Var2.c(x61Var8) : x61Var8, Integer.valueOf(((j7) arrayList.get(0)).b), Integer.valueOf(((j7) arrayList.get(0)).c));
                }
                size5 = list5.size();
                i11 = 0;
                z2 = false;
                while (i11 < size5) {
                    j7 j7Var5 = (j7) list5.get(i11);
                    i17 = j7Var5.b;
                    if (i17 >= 0) {
                        list3 = list3;
                    } else {
                        list3 = list3;
                    }
                    i11++;
                    list3 = list3;
                }
                list4 = list3;
                if (z2) {
                    size6 = list5.size();
                    i13 = 0;
                    while (i13 < size6) {
                        j7 j7Var6 = (j7) list5.get(i13);
                        i14 = j7Var6.b;
                        x61 x61Var9 = (x61) j7Var6.a;
                        i15 = i14 < 0 ? 1 : 1;
                        i13 += i15;
                    }
                }
                r2 = spannableString;
                if (list4.size() > 0) {
                    j7Var = (j7) list4.get(0);
                    if (j7Var.a == null) {
                        throw new ClassCastException();
                    }
                    for (Object obj5 : spannableString.getSpans(j7Var.b, j7Var.c, vd1.class)) {
                        spannableString.removeSpan((vd1) obj5);
                    }
                    throw null;
                }
            }
        } else {
            if (r1 instanceof Spannable) {
                spannableString = (Spannable) r1;
            } else {
                spannableString = new SpannableString(r1);
            }
            if (g60.p(vb1Var2.a.m, ya1.c)) {
                spannableString.setSpan(e5.a, 0, r0.length(), 33);
            }
            lr0 lr0Var2 = vb1Var2.b;
            xb0Var = lr0Var2.f;
            xb0Var = xb0Var == null ? xb0.c : xb0Var;
            j = lr0Var2.c;
            jB = xb1.b(j);
            list3 = list6;
            if (yb1.a(jB, 4294967296L)) {
                if (rnVar2.p() > 1.05d) {
                    fC = (xb1.c(j) / xb1.c(rnVar2.X(textSize))) * textSize;
                } else {
                    fC = rnVar2.L(j);
                }
            } else if (yb1.a(jB, 8589934592L)) {
                fC = xb1.c(j) * textSize;
            } else {
                fC = Float.NaN;
            }
            f = fC;
            if (!Float.isNaN(f)) {
                if (spannableString.length() != 0) {
                    length = spannableString.length() + 1;
                } else {
                    if (spannableString.length() != 0) {
                        throw new NoSuchElementException("Char sequence is empty.");
                    }
                    if (spannableString.charAt(k81.q(spannableString)) == '\n') {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                }
                int i32 = length;
                i21 = xb0Var.b;
                if ((i21 & 1) > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i21 & 16) > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                spannableString.setSpan(new yb0(f, i32, z4, z5, xb0Var.a), 0, spannableString.length(), 33);
            }
            eb1Var = vb1Var2.b.d;
            if (eb1Var != null) {
                long jO2 = en0.o(0);
                j2 = eb1Var.a;
                zA = xb1.a(j2, jO2);
                j3 = eb1Var.b;
                if (zA) {
                    j4 = j3;
                    if (!xb1.a(j4, en0.o(0))) {
                    }
                } else {
                    j4 = j3;
                }
                if (en0.q(j2) && !en0.q(j4)) {
                    long jB3 = xb1.b(j2);
                    float fL2 = yb1.a(jB3, 4294967296L) ? rnVar2.L(j2) : yb1.a(jB3, 8589934592L) ? xb1.c(j2) * textSize : 0.0f;
                    long jB4 = xb1.b(j4);
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fL2), (int) Math.ceil(yb1.a(jB4, 4294967296L) ? rnVar2.L(j4) : yb1.a(jB4, 8589934592L) ? textSize * xb1.c(j4) : 0.0f)), 0, spannableString.length(), 33);
                }
            }
            arrayList = new ArrayList(list5.size());
            size = list5.size();
            while (i2 < size) {
                obj = list5.get(i2);
                Object obj6 = ((j7) obj).a;
                x61Var4 = (x61) obj6;
                if (x61Var4.f != null && x61Var4.d == null && x61Var4.c == null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 || ((x61) obj6).e != null) {
                    arrayList.add(obj);
                }
            }
            x61Var = vb1Var2.a;
            gwVar = x61Var.f;
            if (gwVar != null && x61Var.d == null && x61Var.c == null) {
                z = false;
            } else {
                z = true;
            }
            if (z || x61Var.e != null) {
                x61Var2 = new x61(0L, 0L, x61Var.c, x61Var.d, x61Var.e, gwVar, (String) null, 0L, (c9) null, (db1) null, (xd0) null, 0L, (ya1) null, (r31) null, 65475);
            } else {
                x61Var2 = null;
            }
            v6Var = new v6(3, spannableString, f5Var);
            if (arrayList.size() <= 1) {
                size2 = arrayList.size();
                i3 = size2 * 2;
                numArr = new Integer[i3];
                while (i4 < i3) {
                    numArr[i4] = 0;
                }
                size3 = arrayList.size();
                while (i5 < size3) {
                    j7 j7Var7 = (j7) arrayList.get(i5);
                    numArr[i5] = Integer.valueOf(j7Var7.b);
                    numArr[i5 + size2] = Integer.valueOf(j7Var7.c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i3 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i6 = 0;
                while (i6 < i3) {
                    num = numArr[i6];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList2 = arrayList;
                        numArr3 = numArr;
                        x61Var3 = x61Var2;
                        i8 = 1;
                    } else {
                        size4 = arrayList.size();
                        x61VarC = x61Var2;
                        i7 = 0;
                        while (i7 < size4) {
                            ArrayList arrayList6 = arrayList;
                            j7 j7Var8 = (j7) arrayList.get(i7);
                            Integer[] numArr5 = numArr;
                            i9 = j7Var8.b;
                            x61 x61Var10 = x61Var2;
                            i10 = j7Var8.c;
                            if (i9 == i10 && l7.b(iIntValue, iIntValue2, i9, i10)) {
                                x61 x61Var11 = (x61) j7Var8.a;
                                x61VarC = x61VarC != null ? x61VarC.c(x61Var11) : x61Var11;
                            }
                            i7++;
                            arrayList = arrayList6;
                            x61Var2 = x61Var10;
                            numArr = numArr5;
                        }
                        arrayList2 = arrayList;
                        numArr3 = numArr;
                        x61Var3 = x61Var2;
                        i8 = 1;
                        if (x61VarC != null) {
                            v6Var.e(x61VarC, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i6 += i8;
                    arrayList = arrayList2;
                    x61Var2 = x61Var3;
                    numArr = numArr3;
                }
            } else if (!arrayList.isEmpty()) {
                x61 x61Var12 = (x61) ((j7) arrayList.get(0)).a;
                v6Var.e(x61Var2 != null ? x61Var2.c(x61Var12) : x61Var12, Integer.valueOf(((j7) arrayList.get(0)).b), Integer.valueOf(((j7) arrayList.get(0)).c));
            }
            size5 = list5.size();
            i11 = 0;
            z2 = false;
            while (i11 < size5) {
                j7 j7Var9 = (j7) list5.get(i11);
                i17 = j7Var9.b;
                if (i17 >= 0 || i17 >= spannableString.length() || (i18 = j7Var9.c) <= i17 || i18 > spannableString.length()) {
                    list3 = list3;
                } else {
                    x61 x61Var13 = (x61) j7Var9.a;
                    c9 c9Var2 = x61Var13.i;
                    int i33 = j7Var9.b;
                    int i34 = j7Var9.c;
                    if (c9Var2 != null) {
                        spannableString.setSpan(new d9(c9Var2.a, 0), i33, i34, 33);
                    }
                    cb1 cb1Var2 = x61Var13.a;
                    vn0.u(spannableString, cb1Var2.c(), i33, i34);
                    ta taVarG = cb1Var2.g();
                    float fA = cb1Var2.a();
                    if (taVarG != null) {
                        if (taVarG instanceof v61) {
                            vn0.u(spannableString, ((v61) taVarG).a, i33, i34);
                        } else {
                            spannableString.setSpan(new q31((p31) taVarG, fA), i33, i34, 33);
                        }
                    }
                    ya1 ya1Var = x61Var13.m;
                    if (ya1Var != null) {
                        int i35 = ya1Var.a;
                        spannableString.setSpan(new za1((i35 | 1) == i35, (i35 | 2) == i35), i33, i34, 33);
                    }
                    vn0.v(spannableString, x61Var13.b, rnVar2, i33, i34);
                    String str3 = x61Var13.g;
                    if (str3 != null) {
                        jw jwVar = new jw(0, str3);
                        i19 = 33;
                        spannableString.setSpan(jwVar, i33, i34, 33);
                    } else {
                        i19 = 33;
                    }
                    db1 db1Var2 = x61Var13.j;
                    if (db1Var2 != null) {
                        spannableString.setSpan(new ScaleXSpan(db1Var2.a), i33, i34, i19);
                        spannableString.setSpan(new d9(db1Var2.b, 1), i33, i34, i19);
                    }
                    xd0 xd0Var5 = x61Var13.k;
                    if (xd0Var5 != null) {
                        spannableString.setSpan(yd0.a.a(xd0Var5), i33, i34, i19);
                    }
                    long j9 = x61Var13.l;
                    if (j9 != 16) {
                        spannableString.setSpan(new BackgroundColorSpan(wi0.d0(j9)), i33, i34, 33);
                    }
                    r31 r31Var = x61Var13.n;
                    if (r31Var != null) {
                        int iD0 = wi0.d0(r31Var.a);
                        long j10 = r31Var.b;
                        float fD = io0.d(j10);
                        float fE = io0.e(j10);
                        float f2 = r31Var.c;
                        s31 s31Var = new s31(iD0, fD, fE, f2 == 0.0f ? Float.MIN_VALUE : f2);
                        i20 = 33;
                        spannableString.setSpan(s31Var, i33, i34, 33);
                    } else {
                        i20 = 33;
                    }
                    g60 g60Var = x61Var13.o;
                    if (g60Var != null) {
                        spannableString.setSpan(new oq(g60Var), i33, i34, i20);
                    }
                    if (yb1.a(xb1.b(x61Var13.h), 4294967296L) || yb1.a(xb1.b(x61Var13.h), 8589934592L)) {
                        z2 = true;
                    }
                }
                i11++;
                list3 = list3;
            }
            list4 = list3;
            if (z2) {
                size6 = list5.size();
                i13 = 0;
                while (i13 < size6) {
                    j7 j7Var10 = (j7) list5.get(i13);
                    i14 = j7Var10.b;
                    x61 x61Var14 = (x61) j7Var10.a;
                    if (i14 < 0 && i14 < spannableString.length() && (i16 = j7Var10.c) > i14) {
                        if (i16 > spannableString.length()) {
                            i15 = 1;
                        } else {
                            long j11 = x61Var14.h;
                            long jB5 = xb1.b(j11);
                            Object kb0Var = yb1.a(jB5, 4294967296L) ? new kb0(rnVar2.L(j11)) : yb1.a(jB5, 8589934592L) ? new jb0(xb1.c(j11)) : null;
                            if (kb0Var != null) {
                                spannableString.setSpan(kb0Var, i14, i16, 33);
                            }
                        }
                        i13 += i15;
                    }
                    i13 += i15;
                }
            }
            r2 = spannableString;
            if (list4.size() > 0) {
                j7Var = (j7) list4.get(0);
                if (j7Var.a == null) {
                    throw new ClassCastException();
                }
                while (i12 < r3) {
                    spannableString.removeSpan((vd1) obj5);
                }
                throw null;
            }
        }
        this.h = r2;
        this.i = new e80(r2, this.g, this.l);
    }

    @Override // defpackage.jr0
    public final float a() {
        e80 e80Var = this.i;
        if (!Float.isNaN(e80Var.e)) {
            return e80Var.e;
        }
        TextPaint textPaint = e80Var.b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = e80Var.a;
        lineInstance.setText(new ze(charSequence, charSequence.length()));
        PriorityQueue<er0> priorityQueue = new PriorityQueue(10, new i3(6));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new er0(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                er0 er0Var = (er0) priorityQueue.peek();
                if (er0Var != null && ((Number) er0Var.e).intValue() - ((Number) er0Var.d).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new er0(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        float fMax = 0.0f;
        for (er0 er0Var2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) er0Var2.d).intValue(), ((Number) er0Var2.e).intValue(), textPaint));
        }
        e80Var.e = fMax;
        return fMax;
    }

    @Override // defpackage.jr0
    public final boolean b() {
        p7 p7Var = this.j;
        if (!(p7Var != null ? p7Var.p() : false)) {
            if (this.k) {
                return false;
            }
            gt0 gt0Var = this.b.c;
            d1 d1Var = gr.a;
            d1 d1Var2 = gr.a;
            m71 m71VarV = (m71) d1Var2.e;
            if (m71VarV == null) {
                if (cr.k != null) {
                    m71VarV = d1Var2.v();
                    d1Var2.e = m71VarV;
                } else {
                    m71VarV = yi0.d;
                }
            }
            if (!((Boolean) m71VarV.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.jr0
    public final float c() {
        return this.i.b();
    }
}
