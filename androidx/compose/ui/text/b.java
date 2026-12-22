package androidx.compose.ui.text;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.cc0;
import defpackage.dc0;
import defpackage.ei;
import defpackage.ex;
import defpackage.g60;
import defpackage.hf1;
import defpackage.j7;
import defpackage.lr0;
import defpackage.q7;
import defpackage.s70;
import defpackage.te1;
import defpackage.x61;
import defpackage.zz0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends s70 implements ex {
    public static final b e = new b(1);

    @Override // defpackage.ex
    public final Object g(Object obj) {
        g60.t(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Object obj3 = null;
        AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
        g60.s(annotationType);
        Object obj4 = list.get(2);
        Integer num = obj4 != null ? (Integer) obj4 : null;
        g60.s(num);
        int iIntValue = num.intValue();
        Object obj5 = list.get(3);
        Integer num2 = obj5 != null ? (Integer) obj5 : null;
        g60.s(num2);
        int iIntValue2 = num2.intValue();
        Object obj6 = list.get(4);
        String str = obj6 != null ? (String) obj6 : null;
        g60.s(str);
        switch (annotationType.ordinal()) {
            case 0:
                Object obj7 = list.get(1);
                q7 q7Var = zz0.g;
                if (!g60.p(obj7, Boolean.FALSE) && obj7 != null) {
                    obj3 = (lr0) ((ex) q7Var.f).g(obj7);
                }
                g60.s(obj3);
                return new j7(obj3, iIntValue, iIntValue2, str);
            case 1:
                Object obj8 = list.get(1);
                q7 q7Var2 = zz0.h;
                if (!g60.p(obj8, Boolean.FALSE) && obj8 != null) {
                    obj3 = (x61) ((ex) q7Var2.f).g(obj8);
                }
                g60.s(obj3);
                return new j7(obj3, iIntValue, iIntValue2, str);
            case 2:
                Object obj9 = list.get(1);
                q7 q7Var3 = zz0.c;
                if (!g60.p(obj9, Boolean.FALSE) && obj9 != null) {
                    obj3 = (hf1) ((ex) q7Var3.f).g(obj9);
                }
                g60.s(obj3);
                return new j7(obj3, iIntValue, iIntValue2, str);
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                Object obj10 = list.get(1);
                q7 q7Var4 = zz0.d;
                if (!g60.p(obj10, Boolean.FALSE) && obj10 != null) {
                    obj3 = (te1) ((ex) q7Var4.f).g(obj10);
                }
                g60.s(obj3);
                return new j7(obj3, iIntValue, iIntValue2, str);
            case 4:
                Object obj11 = list.get(1);
                q7 q7Var5 = zz0.e;
                if (!g60.p(obj11, Boolean.FALSE) && obj11 != null) {
                    obj3 = (dc0) ((ex) q7Var5.f).g(obj11);
                }
                g60.s(obj3);
                return new j7(obj3, iIntValue, iIntValue2, str);
            case 5:
                Object obj12 = list.get(1);
                q7 q7Var6 = zz0.f;
                if (!g60.p(obj12, Boolean.FALSE) && obj12 != null) {
                    obj3 = (cc0) ((ex) q7Var6.f).g(obj12);
                }
                g60.s(obj3);
                return new j7(obj3, iIntValue, iIntValue2, str);
            case 6:
                Object obj13 = list.get(1);
                obj3 = obj13 != null ? (String) obj13 : null;
                g60.s(obj3);
                return new j7(obj3, iIntValue, iIntValue2, str);
            default:
                throw new ei();
        }
    }
}
