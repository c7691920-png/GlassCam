package defpackage;

import android.util.Log;
import androidx.compose.ui.platform.AndroidComposeView;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ra0 extends s70 implements ex {
    public final /* synthetic */ int e;
    public static final ra0 f = new ra0(1, 0);
    public static final ra0 g = new ra0(1, 1);
    public static final ra0 h = new ra0(1, 2);
    public static final ra0 i = new ra0(1, 3);
    public static final ra0 j = new ra0(1, 4);
    public static final ra0 k = new ra0(1, 5);
    public static final ra0 l = new ra0(1, 6);
    public static final ra0 m = new ra0(1, 7);
    public static final ra0 n = new ra0(1, 8);
    public static final ra0 o = new ra0(1, 9);
    public static final ra0 p = new ra0(1, 10);
    public static final ra0 q = new ra0(1, 11);
    public static final ra0 r = new ra0(1, 12);
    public static final ra0 s = new ra0(1, 13);
    public static final ra0 t = new ra0(1, 14);
    public static final ra0 u = new ra0(1, 15);
    public static final ra0 v = new ra0(1, 16);
    public static final ra0 w = new ra0(1, 17);
    public static final ra0 x = new ra0(1, 18);
    public static final ra0 y = new ra0(1, 19);
    public static final ra0 z = new ra0(1, 20);
    public static final ra0 A = new ra0(1, 21);
    public static final ra0 B = new ra0(1, 22);
    public static final ra0 C = new ra0(1, 23);
    public static final ra0 D = new ra0(1, 24);
    public static final ra0 E = new ra0(1, 25);
    public static final ra0 F = new ra0(1, 26);
    public static final ra0 G = new ra0(1, 27);
    public static final ra0 H = new ra0(1, 28);
    public static final ra0 I = new ra0(1, 29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra0(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    /* JADX WARN: Type inference failed for: r3v51, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r5v12, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r6v13, types: [ex, s70] */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        List list = null;
        eb1Var = null;
        eb1 eb1Var = null;
        mb1Var = null;
        mb1 mb1Var = null;
        mb1Var = null;
        mb1 mb1Var2 = null;
        list = null;
        ie1 ie1Var = ie1.a;
        int i2 = 0;
        switch (this.e) {
            case 0:
                return ie1Var;
            case 1:
                List list2 = (List) obj;
                return new za0(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
            case 2:
                xs0 xs0Var = (xs0) obj;
                if (xs0Var.M()) {
                    xs0Var.e.W(xs0Var);
                }
                return ie1Var;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                uq0 uq0Var = ((un0) obj).G;
                if (uq0Var != null) {
                    uq0Var.invalidate();
                }
                return ie1Var;
            case 4:
                un0 un0Var = (un0) obj;
                if (un0Var.M()) {
                    x70 x70Var = un0Var.C;
                    if (x70Var == null) {
                        un0Var.U0(true);
                    } else {
                        x70 x70Var2 = un0.I;
                        x70Var2.getClass();
                        x70Var2.a = x70Var.a;
                        x70Var2.b = x70Var.b;
                        x70Var2.c = x70Var.c;
                        x70Var2.d = x70Var.d;
                        x70Var2.e = x70Var.e;
                        x70Var2.f = x70Var.f;
                        x70Var2.g = x70Var.g;
                        x70Var2.h = x70Var.h;
                        x70Var2.i = x70Var.i;
                        un0Var.U0(true);
                        if (x70Var2.a != x70Var.a || x70Var2.b != x70Var.b || x70Var2.c != x70Var.c || x70Var2.d != x70Var.d || x70Var2.e != x70Var.e || x70Var2.f != x70Var.f || x70Var2.g != x70Var.g || x70Var2.h != x70Var.h || x70Var2.i != x70Var.i) {
                            l80 l80Var = un0Var.o;
                            s80 s80Var = l80Var.C;
                            if (s80Var.n > 0) {
                                if (s80Var.m || s80Var.l) {
                                    l80Var.Q(false);
                                }
                                s80Var.r.a0();
                            }
                            AndroidComposeView androidComposeView = l80Var.l;
                            if (androidComposeView != null) {
                                ((lm0) androidComposeView.K.e.e).b(l80Var);
                                l80Var.K = true;
                                androidComposeView.D(null);
                            }
                        }
                    }
                }
                return ie1Var;
            case 5:
                ho0 ho0Var = (ho0) obj;
                if (ho0Var.M()) {
                    ho0Var.d.f0();
                }
                return ie1Var;
            case 6:
                g60.t(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                return Boolean.valueOf(!((wq0) obj).M());
            case 7:
                l80 l80Var2 = (l80) obj;
                if (l80Var2.D()) {
                    l80Var2.Q(false);
                }
                return ie1Var;
            case 8:
                l80 l80Var3 = (l80) obj;
                if (l80Var3.D()) {
                    l80Var3.Q(false);
                }
                return ie1Var;
            case 9:
                l80 l80Var4 = (l80) obj;
                if (l80Var4.D()) {
                    l80Var4.O(false);
                }
                return ie1Var;
            case 10:
                l80 l80Var5 = (l80) obj;
                if (l80Var5.D()) {
                    l80Var5.O(false);
                }
                return ie1Var;
            case 11:
                l80 l80Var6 = (l80) obj;
                if (l80Var6.D()) {
                    l80.P(l80Var6, false, 7);
                }
                return ie1Var;
            case 12:
                l80 l80Var7 = (l80) obj;
                if (l80Var7.D()) {
                    l80.R(l80Var7, false, 7);
                }
                return ie1Var;
            case 13:
                l80 l80Var8 = (l80) obj;
                if (l80Var8.D()) {
                    l80Var8.B();
                }
                return ie1Var;
            case 14:
                return ie1Var;
            case 15:
                return ie1Var;
            case 16:
                return new hz0((Map) obj);
            case 17:
                return obj;
            case 18:
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj2 = list3.get(1);
                q7 q7Var = zz0.a;
                Boolean bool = Boolean.FALSE;
                List list4 = (g60.p(obj2, bool) || obj2 == null) ? null : (List) ((ex) q7Var.f).g(obj2);
                Object obj3 = list3.get(2);
                List list5 = (g60.p(obj3, bool) || obj3 == null) ? null : (List) ((ex) q7Var.f).g(obj3);
                Object obj4 = list3.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                g60.s(str);
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                if (list5 == null || list5.isEmpty()) {
                    list5 = null;
                }
                Object obj5 = list3.get(3);
                if (!g60.p(obj5, bool) && obj5 != null) {
                    list = (List) ((ex) q7Var.f).g(obj5);
                }
                return new k7(str, list4, list5, list);
            case 19:
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                ArrayList arrayList = new ArrayList(list6.size());
                int size = list6.size();
                while (i2 < size) {
                    Object obj6 = list6.get(i2);
                    j7 j7Var = (g60.p(obj6, Boolean.FALSE) || obj6 == null) ? null : (j7) ((ex) zz0.b.f).g(obj6);
                    g60.s(j7Var);
                    arrayList.add(j7Var);
                    i2++;
                }
                return arrayList;
            case 20:
                g60.t(obj, "null cannot be cast to non-null type kotlin.Float");
                return new c9(((Float) obj).floatValue());
            case 21:
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list7 = (List) obj;
                Object obj7 = list7.get(0);
                String str2 = obj7 != null ? (String) obj7 : null;
                g60.s(str2);
                Object obj8 = list7.get(1);
                q7 q7Var2 = zz0.i;
                if (!g60.p(obj8, Boolean.FALSE) && obj8 != null) {
                    mb1Var2 = (mb1) ((ex) q7Var2.f).g(obj8);
                }
                return new cc0(str2, mb1Var2);
            case 22:
                if (g60.p(obj, Boolean.FALSE)) {
                    return new sg(sg.g);
                }
                g60.t(obj, "null cannot be cast to non-null type kotlin.Int");
                return new sg(wi0.d(((Integer) obj).intValue()));
            case 23:
                g60.t(obj, "null cannot be cast to non-null type kotlin.Int");
                return new vw(((Integer) obj).intValue());
            case 24:
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list8 = (List) obj;
                Object obj9 = list8.get(0);
                String str3 = obj9 != null ? (String) obj9 : null;
                g60.s(str3);
                Object obj10 = list8.get(1);
                q7 q7Var3 = zz0.i;
                if (!g60.p(obj10, Boolean.FALSE) && obj10 != null) {
                    mb1Var = (mb1) ((ex) q7Var3.f).g(obj10);
                }
                return new dc0(str3, mb1Var);
            case 25:
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i2 < size2) {
                    Object obj11 = list9.get(i2);
                    wd0 wd0Var = (g60.p(obj11, Boolean.FALSE) || obj11 == null) ? null : (wd0) ((ex) zz0.t.f).g(obj11);
                    g60.s(wd0Var);
                    arrayList2.add(wd0Var);
                    i2++;
                }
                return new xd0(arrayList2);
            case 26:
                g60.t(obj, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) obj;
                at0.a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag(str4);
                if (g60.p(localeForLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str4 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new wd0(localeForLanguageTag);
            case 27:
                if (g60.p(obj, Boolean.FALSE)) {
                    return new io0(9205357640488583168L);
                }
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj12 = list10.get(0);
                Float f2 = obj12 != null ? (Float) obj12 : null;
                g60.s(f2);
                float fFloatValue = f2.floatValue();
                Object obj13 = list10.get(1);
                Float f3 = obj13 != null ? (Float) obj13 : null;
                g60.s(f3);
                return new io0(wk0.a(fFloatValue, f3.floatValue()));
            case 28:
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj14 = list11.get(0);
                sa1 sa1Var = obj14 != null ? (sa1) obj14 : null;
                g60.s(sa1Var);
                Object obj15 = list11.get(1);
                ab1 ab1Var = obj15 != null ? (ab1) obj15 : null;
                g60.s(ab1Var);
                Object obj16 = list11.get(2);
                yb1[] yb1VarArr = xb1.b;
                xz0 xz0Var = zz0.q;
                Boolean bool2 = Boolean.FALSE;
                xb1 xb1Var = ((g60.p(obj16, bool2) && xz0Var == null) || obj16 == null) ? null : (xb1) xz0Var.e.g(obj16);
                g60.s(xb1Var);
                Object obj17 = list11.get(3);
                eb1 eb1Var2 = eb1.c;
                q7 q7Var4 = zz0.l;
                if (!g60.p(obj17, bool2) && obj17 != null) {
                    eb1Var = (eb1) ((ex) q7Var4.f).g(obj17);
                }
                return new lr0(sa1Var.a, ab1Var.a, xb1Var.a, eb1Var, null, null, 0, Integer.MIN_VALUE, null);
            default:
                g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                Object obj18 = list12.get(0);
                int i3 = sg.h;
                xz0 xz0Var2 = zz0.p;
                Boolean bool3 = Boolean.FALSE;
                sg sgVar = ((g60.p(obj18, bool3) && xz0Var2 == null) || obj18 == null) ? null : (sg) xz0Var2.e.g(obj18);
                g60.s(sgVar);
                Object obj19 = list12.get(1);
                xz0 xz0Var3 = zz0.r;
                io0 io0Var = ((g60.p(obj19, bool3) && xz0Var3 == null) || obj19 == null) ? null : (io0) xz0Var3.e.g(obj19);
                g60.s(io0Var);
                Object obj20 = list12.get(2);
                Float f4 = obj20 != null ? (Float) obj20 : null;
                g60.s(f4);
                return new r31(sgVar.a, io0Var.a, f4.floatValue());
        }
    }
}
