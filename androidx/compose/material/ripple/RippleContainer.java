package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import defpackage.g60;
import defpackage.mg;
import defpackage.q7;
import defpackage.yx0;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class RippleContainer extends ViewGroup {
    public final int d;
    public final ArrayList e;
    public final ArrayList f;
    public final q7 g;
    public int h;

    public RippleContainer(Context context) {
        super(context);
        this.d = 5;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f = arrayList2;
        this.g = new q7(15);
        setClipChildren(false);
        RippleHostView rippleHostView = new RippleHostView(context);
        addView(rippleHostView);
        arrayList.add(rippleHostView);
        arrayList2.add(rippleHostView);
        this.h = 1;
        setTag(2131034161, Boolean.TRUE);
    }

    public final RippleHostView a(yx0 yx0Var) {
        q7 q7Var = this.g;
        RippleHostView rippleHostView = (RippleHostView) ((LinkedHashMap) q7Var.e).get(yx0Var);
        if (rippleHostView != null) {
            return rippleHostView;
        }
        ArrayList arrayList = this.f;
        g60.v(arrayList, "<this>");
        RippleHostView rippleHostView2 = (RippleHostView) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) q7Var.e;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) q7Var.f;
        if (rippleHostView2 == null) {
            int i = this.h;
            ArrayList arrayList2 = this.e;
            if (i > mg.Z(arrayList2)) {
                rippleHostView2 = new RippleHostView(getContext());
                addView(rippleHostView2);
                arrayList2.add(rippleHostView2);
            } else {
                rippleHostView2 = (RippleHostView) arrayList2.get(this.h);
                yx0 yx0Var2 = (yx0) linkedHashMap2.get(rippleHostView2);
                if (yx0Var2 != null) {
                    yx0Var2.T();
                    RippleHostView rippleHostView3 = (RippleHostView) linkedHashMap.get(yx0Var2);
                    if (rippleHostView3 != null) {
                    }
                    linkedHashMap.remove(yx0Var2);
                    rippleHostView2.b();
                }
            }
            int i2 = this.h;
            if (i2 < this.d - 1) {
                this.h = i2 + 1;
            } else {
                this.h = 0;
            }
        }
        linkedHashMap.put(yx0Var, rippleHostView2);
        linkedHashMap2.put(rippleHostView2, yx0Var);
        return rippleHostView2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
