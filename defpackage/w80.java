package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w80 implements r81 {
    public LayoutDirection d = LayoutDirection.e;
    public float e;
    public float f;
    public final /* synthetic */ b90 g;

    public w80(b90 b90Var) {
        this.g = b90Var;
    }

    @Override // defpackage.r81
    public final List A(Object obj, gx gxVar) {
        b90 b90Var = this.g;
        b90Var.b();
        l80 l80Var = b90Var.d;
        LayoutNode$LayoutState layoutNode$LayoutState = l80Var.C.c;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.d;
        LayoutNode$LayoutState layoutNode$LayoutState3 = LayoutNode$LayoutState.f;
        Object obj2 = null;
        if (!(layoutNode$LayoutState == layoutNode$LayoutState2 || layoutNode$LayoutState == layoutNode$LayoutState3 || layoutNode$LayoutState == LayoutNode$LayoutState.e || layoutNode$LayoutState == LayoutNode$LayoutState.g)) {
            g60.Z("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap map = b90Var.j;
        Object objJ = map.get(obj);
        if (objJ == null) {
            objJ = (l80) b90Var.m.remove(obj);
            if (objJ != null) {
                int i = b90Var.r;
                if (i <= 0) {
                    g60.Z("Check failed.");
                    throw null;
                }
                b90Var.r = i - 1;
            } else {
                objJ = b90Var.j(obj);
                if (objJ == null) {
                    int i2 = b90Var.g;
                    l80 l80Var2 = new l80(2, 0, true);
                    l80Var.o = true;
                    l80Var.x(i2, l80Var2);
                    l80Var.o = false;
                    objJ = l80Var2;
                }
            }
            map.put(obj, objJ);
        }
        l80 l80Var3 = (l80) objJ;
        List listP = l80Var.p();
        int i3 = b90Var.g;
        if (i3 >= 0) {
            im0 im0Var = (im0) listP;
            if (i3 < im0Var.d.f) {
                obj2 = im0Var.get(i3);
            }
        }
        if (obj2 != l80Var3) {
            int iJ = ((im0) l80Var.p()).d.j(l80Var3);
            int i4 = b90Var.g;
            if (iJ < i4) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i4 != iJ) {
                l80Var.o = true;
                l80Var.H(iJ, i4, 1);
                l80Var.o = false;
            }
        }
        b90Var.g++;
        b90Var.h(l80Var3, obj, gxVar);
        return (layoutNode$LayoutState == layoutNode$LayoutState2 || layoutNode$LayoutState == layoutNode$LayoutState3) ? l80Var3.m() : l80Var3.l();
    }

    @Override // defpackage.ej0
    public final dj0 O(int i, int i2, Map map, ex exVar) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new v80(i, i2, map, this, this.g, exVar);
        }
        g60.Z("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.e;
    }

    @Override // defpackage.e60
    public final LayoutDirection getLayoutDirection() {
        return this.d;
    }

    @Override // defpackage.rn
    public final float p() {
        return this.f;
    }

    @Override // defpackage.e60
    public final boolean z() {
        LayoutNode$LayoutState layoutNode$LayoutState = this.g.d.C.c;
        return layoutNode$LayoutState == LayoutNode$LayoutState.g || layoutNode$LayoutState == LayoutNode$LayoutState.e;
    }
}
