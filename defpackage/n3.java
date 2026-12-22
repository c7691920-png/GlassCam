package defpackage;

import android.R;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class n3 {
    public static final void a(e1 e1Var, b21 b21Var) {
        if (g60.k(b21Var)) {
            i21 i21Var = w11.v;
            LinkedHashMap linkedHashMap = b21Var.d.d;
            Object obj = linkedHashMap.get(i21Var);
            if (obj == null) {
                obj = null;
            }
            k0 k0Var = (k0) obj;
            if (k0Var != null) {
                e1Var.a(new y0(null, R.id.accessibilityActionPageUp, k0Var.a, null));
            }
            Object obj2 = linkedHashMap.get(w11.x);
            if (obj2 == null) {
                obj2 = null;
            }
            k0 k0Var2 = (k0) obj2;
            if (k0Var2 != null) {
                e1Var.a(new y0(null, R.id.accessibilityActionPageDown, k0Var2.a, null));
            }
            Object obj3 = linkedHashMap.get(w11.w);
            if (obj3 == null) {
                obj3 = null;
            }
            k0 k0Var3 = (k0) obj3;
            if (k0Var3 != null) {
                e1Var.a(new y0(null, R.id.accessibilityActionPageLeft, k0Var3.a, null));
            }
            Object obj4 = linkedHashMap.get(w11.y);
            if (obj4 == null) {
                obj4 = null;
            }
            k0 k0Var4 = (k0) obj4;
            if (k0Var4 != null) {
                e1Var.a(new y0(null, R.id.accessibilityActionPageRight, k0Var4.a, null));
            }
        }
    }
}
