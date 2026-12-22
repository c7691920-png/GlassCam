package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.ui.platform.AbstractComposeView;
import defpackage.d6;
import defpackage.dn0;
import defpackage.ex;
import defpackage.i1;
import defpackage.iz0;
import defpackage.p7;
import defpackage.qj;
import defpackage.vq0;

/* JADX INFO: loaded from: classes.dex */
public final class ViewFactoryHolder<T extends View> extends AndroidViewHolder {
    public final View A;
    public final dn0 B;
    public p7 C;
    public ex D;
    public ex E;
    public ex F;

    public ViewFactoryHolder(Context context, ex exVar, qj qjVar, iz0 iz0Var, int i, vq0 vq0Var) {
        View view = (View) exVar.g(context);
        dn0 dn0Var = new dn0();
        super(context, qjVar, i, dn0Var, view, vq0Var);
        this.A = view;
        this.B = dn0Var;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objE = iz0Var != null ? iz0Var.e(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objE instanceof SparseArray ? (SparseArray) objE : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (iz0Var != null) {
            p7 p7VarA = iz0Var.a(strValueOf, new d6(this, 2));
            p7 p7Var = this.C;
            if (p7Var != null) {
                p7Var.y();
            }
            this.C = p7VarA;
        }
        i1 i1Var = i1.o;
        this.D = i1Var;
        this.E = i1Var;
        this.F = i1Var;
    }

    public final dn0 getDispatcher() {
        return this.B;
    }

    public final ex getReleaseBlock() {
        return this.F;
    }

    public final ex getResetBlock() {
        return this.E;
    }

    public /* bridge */ /* synthetic */ AbstractComposeView getSubCompositionView() {
        return null;
    }

    public final ex getUpdateBlock() {
        return this.D;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(ex exVar) {
        this.F = exVar;
        this.j = new d6(this, 3);
    }

    public final void setResetBlock(ex exVar) {
        this.E = exVar;
        this.i = new d6(this, 4);
    }

    public final void setUpdateBlock(ex exVar) {
        this.D = exVar;
        this.g = new d6(this, 5);
        this.h = true;
        this.q.a();
    }
}
