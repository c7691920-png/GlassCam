package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z5 implements cj0 {
    public final /* synthetic */ ViewFactoryHolder a;
    public final /* synthetic */ l80 b;

    public z5(ViewFactoryHolder viewFactoryHolder, l80 l80Var) {
        this.a = viewFactoryHolder;
        this.b = l80Var;
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        ViewFactoryHolder viewFactoryHolder = this.a;
        int childCount = viewFactoryHolder.getChildCount();
        rr rrVar = rr.d;
        if (childCount == 0) {
            return ej0Var.D(rk.j(j), rk.i(j), rrVar, i1.m);
        }
        if (rk.j(j) != 0) {
            viewFactoryHolder.getChildAt(0).setMinimumWidth(rk.j(j));
        }
        if (rk.i(j) != 0) {
            viewFactoryHolder.getChildAt(0).setMinimumHeight(rk.i(j));
        }
        int iJ = rk.j(j);
        int iH = rk.h(j);
        ViewGroup.LayoutParams layoutParams = viewFactoryHolder.getLayoutParams();
        g60.s(layoutParams);
        int iJ2 = AndroidViewHolder.j(viewFactoryHolder, iJ, iH, layoutParams.width);
        int i = rk.i(j);
        int iG = rk.g(j);
        ViewGroup.LayoutParams layoutParams2 = viewFactoryHolder.getLayoutParams();
        g60.s(layoutParams2);
        viewFactoryHolder.measure(iJ2, AndroidViewHolder.j(viewFactoryHolder, i, iG, layoutParams2.height));
        return ej0Var.D(viewFactoryHolder.getMeasuredWidth(), viewFactoryHolder.getMeasuredHeight(), rrVar, new x5(viewFactoryHolder, this.b, 1));
    }

    @Override // defpackage.cj0
    public final int c(e60 e60Var, List list, int i) {
        ViewFactoryHolder viewFactoryHolder = this.a;
        ViewGroup.LayoutParams layoutParams = viewFactoryHolder.getLayoutParams();
        g60.s(layoutParams);
        viewFactoryHolder.measure(AndroidViewHolder.j(viewFactoryHolder, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return viewFactoryHolder.getMeasuredHeight();
    }

    @Override // defpackage.cj0
    public final int d(e60 e60Var, List list, int i) {
        ViewFactoryHolder viewFactoryHolder = this.a;
        ViewGroup.LayoutParams layoutParams = viewFactoryHolder.getLayoutParams();
        g60.s(layoutParams);
        viewFactoryHolder.measure(AndroidViewHolder.j(viewFactoryHolder, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return viewFactoryHolder.getMeasuredHeight();
    }

    @Override // defpackage.cj0
    public final int g(e60 e60Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewFactoryHolder viewFactoryHolder = this.a;
        ViewGroup.LayoutParams layoutParams = viewFactoryHolder.getLayoutParams();
        g60.s(layoutParams);
        viewFactoryHolder.measure(iMakeMeasureSpec, AndroidViewHolder.j(viewFactoryHolder, 0, i, layoutParams.height));
        return viewFactoryHolder.getMeasuredWidth();
    }

    @Override // defpackage.cj0
    public final int h(e60 e60Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewFactoryHolder viewFactoryHolder = this.a;
        ViewGroup.LayoutParams layoutParams = viewFactoryHolder.getLayoutParams();
        g60.s(layoutParams);
        viewFactoryHolder.measure(iMakeMeasureSpec, AndroidViewHolder.j(viewFactoryHolder, 0, i, layoutParams.height));
        return viewFactoryHolder.getMeasuredWidth();
    }
}
