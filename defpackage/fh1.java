package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fh1 extends WindowInsetsAnimation$Callback {
    public final l50 a;
    public ArrayList b;
    public final HashMap c;

    public fh1(l50 l50Var) {
        super(l50Var.e);
        this.c = new HashMap();
        this.a = l50Var;
    }

    public final ih1 a(WindowInsetsAnimation windowInsetsAnimation) {
        ih1 ih1Var = (ih1) this.c.get(windowInsetsAnimation);
        if (ih1Var == null) {
            ih1Var = new ih1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                ih1Var.a = new gh1(windowInsetsAnimation);
            }
            this.c.put(windowInsetsAnimation, ih1Var);
        }
        return ih1Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.c.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        l50 l50Var = this.a;
        a(windowInsetsAnimation);
        l50Var.g = true;
        l50Var.h = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.b = arrayList2;
            Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationL = x0.l(list.get(size));
            ih1 ih1VarA = a(windowInsetsAnimationL);
            ih1VarA.a.c(windowInsetsAnimationL.getFraction());
            this.b.add(ih1VarA);
        }
        l50 l50Var = this.a;
        wh1 wh1VarB = wh1.b(null, windowInsets);
        xh1 xh1Var = l50Var.f;
        xh1.a(xh1Var, wh1VarB);
        if (xh1Var.r) {
            wh1VarB = wh1.b;
        }
        return wh1VarB.a();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        l50 l50Var = this.a;
        a(windowInsetsAnimation);
        k50 k50VarC = k50.c(bounds.getLowerBound());
        k50 k50VarC2 = k50.c(bounds.getUpperBound());
        l50Var.g = false;
        x0.o();
        return x0.j(k50VarC.d(), k50VarC2.d());
    }
}
