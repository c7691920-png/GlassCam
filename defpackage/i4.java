package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class i4 {
    public static final gk a = new gk(d2.M, t1.g);
    public static final d81 b = new d81(t1.h);
    public static final d81 c = new d81(t1.i);
    public static final d81 d = new d81(t1.j);
    public static final d81 e = new d81(t1.k);
    public static final d81 f = new d81(t1.l);

    public static final void a(AndroidComposeView androidComposeView, ri riVar, sj sjVar, int i) {
        int i2;
        LinkedHashMap linkedHashMap;
        boolean z;
        int i3 = 1;
        sjVar.V(1396852028);
        int i4 = (i & 6) == 0 ? (sjVar.h(androidComposeView) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= sjVar.h(riVar) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && sjVar.B()) {
            sjVar.P();
            i2 = 0;
        } else {
            Context context = androidComposeView.getContext();
            Object objK = sjVar.K();
            Object obj = nj.a;
            if (objK == obj) {
                objK = wk0.E(new Configuration(context.getResources().getConfiguration()), d2.M);
                sjVar.d0(objK);
            }
            gm0 gm0Var = (gm0) objK;
            Object objK2 = sjVar.K();
            if (objK2 == obj) {
                objK2 = new h2(i3, gm0Var);
                sjVar.d0(objK2);
            }
            androidComposeView.setConfigurationChangeObserver((ex) objK2);
            Object objK3 = sjVar.K();
            if (objK3 == obj) {
                objK3 = new v5();
                sjVar.d0(objK3);
            }
            v5 v5Var = (v5) objK3;
            w2 viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objK4 = sjVar.K();
            sz0 sz0Var = viewTreeOwners.b;
            if (objK4 == obj) {
                Object parent = androidComposeView.getParent();
                g60.t(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(2131034154);
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = iz0.class.getSimpleName() + ':' + strValueOf;
                rz0 rz0Var = (rz0) ((ComponentActivity) sz0Var).g.c;
                Bundle bundleA = rz0Var.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                        g60.t(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str2, parcelableArrayList);
                        bundleA = bundleA;
                    }
                } else {
                    linkedHashMap = null;
                }
                i1 i1Var = i1.y;
                d81 d81Var = kz0.a;
                jz0 jz0Var = new jz0(linkedHashMap, i1Var);
                try {
                    rz0Var.b(str, new hi(1, jz0Var));
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                Object uoVar = new uo(jz0Var, new vo(z, rz0Var, str));
                sjVar.d0(uoVar);
                objK4 = uoVar;
            }
            Object obj2 = (uo) objK4;
            ie1 ie1Var = ie1.a;
            boolean zH = sjVar.h(obj2);
            Object objK5 = sjVar.K();
            if (zH || objK5 == obj) {
                objK5 = new h2(2, obj2);
                sjVar.d0(objK5);
            }
            g60.b(ie1Var, (ex) objK5, sjVar);
            Configuration configuration = (Configuration) gm0Var.getValue();
            Object objK6 = sjVar.K();
            if (objK6 == obj) {
                objK6 = new m40();
                sjVar.d0(objK6);
            }
            m40 m40Var = (m40) objK6;
            Object objK7 = sjVar.K();
            Object obj3 = objK7;
            if (objK7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                sjVar.d0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objK8 = sjVar.K();
            if (objK8 == obj) {
                objK8 = new g4(configuration3, m40Var);
                sjVar.d0(objK8);
            }
            g4 g4Var = (g4) objK8;
            boolean zH2 = sjVar.h(context);
            Object objK9 = sjVar.K();
            if (zH2 || objK9 == obj) {
                objK9 = new f4(0, context, g4Var);
                sjVar.d0(objK9);
            }
            g60.b(m40Var, (ex) objK9, sjVar);
            Object objK10 = sjVar.K();
            if (objK10 == obj) {
                objK10 = new bx0();
                sjVar.d0(objK10);
            }
            bx0 bx0Var = (bx0) objK10;
            Object objK11 = sjVar.K();
            if (objK11 == obj) {
                objK11 = new h4(bx0Var);
                sjVar.d0(objK11);
            }
            h4 h4Var = (h4) objK11;
            boolean zH3 = sjVar.h(context);
            Object objK12 = sjVar.K();
            if (zH3 || objK12 == obj) {
                objK12 = new f4(1, context, h4Var);
                sjVar.d0(objK12);
            }
            g60.b(bx0Var, (ex) objK12, sjVar);
            bv0 bv0Var = dk.t;
            dv0[] dv0VarArr = {a.a((Configuration) gm0Var.getValue()), b.a(context), vd0.a.a(viewTreeOwners.a), e.a(sz0Var), kz0.a.a(obj2), f.a(androidComposeView.getView()), c.a(m40Var), d.a(bx0Var), bv0Var.a(Boolean.valueOf(((Boolean) sjVar.k(bv0Var)).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release()))};
            i2 = 0;
            vi1.c(dv0VarArr, wi0.W(1471621628, new c4(androidComposeView, v5Var, riVar, i2), sjVar), sjVar, 56);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new d4(androidComposeView, riVar, i, i2);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
