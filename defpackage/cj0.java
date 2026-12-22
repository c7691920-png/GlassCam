package defpackage;

import androidx.compose.ui.layout.IntrinsicMinMax;
import androidx.compose.ui.layout.IntrinsicWidthHeight;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface cj0 {
    dj0 b(ej0 ej0Var, List list, long j);

    default int c(e60 e60Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ym((zi0) list.get(i2), IntrinsicMinMax.e, IntrinsicWidthHeight.e));
        }
        return b(new m60(e60Var, e60Var.getLayoutDirection()), arrayList, hm.b(i, 0, 13)).g();
    }

    default int d(e60 e60Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ym((zi0) list.get(i2), IntrinsicMinMax.d, IntrinsicWidthHeight.e));
        }
        return b(new m60(e60Var, e60Var.getLayoutDirection()), arrayList, hm.b(i, 0, 13)).g();
    }

    default int g(e60 e60Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ym((zi0) list.get(i2), IntrinsicMinMax.e, IntrinsicWidthHeight.d));
        }
        return b(new m60(e60Var, e60Var.getLayoutDirection()), arrayList, hm.b(0, i, 7)).f();
    }

    default int h(e60 e60Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ym((zi0) list.get(i2), IntrinsicMinMax.d, IntrinsicWidthHeight.d));
        }
        return b(new m60(e60Var, e60Var.getLayoutDirection()), arrayList, hm.b(0, i, 7)).f();
    }
}
