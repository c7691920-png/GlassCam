package androidx.compose.ui.window;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.gx;
import defpackage.iv0;
import defpackage.sj;
import defpackage.vj;
import defpackage.vt0;
import defpackage.y9;
import defpackage.z50;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class PopupLayout extends AbstractComposeView {
    public String l;
    public LayoutDirection m;

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void a(sj sjVar, int i) {
        int i2;
        sjVar.V(-857613600);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !sjVar.B()) {
            throw null;
        }
        sjVar.P();
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new y9(i, 4, this);
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        throw null;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void e(boolean z, int i, int i2, int i3, int i4) {
        super.e(z, i, i2, i3, i4);
        throw null;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void f(int i, int i2) {
        throw null;
    }

    public final boolean getCanCalculatePosition() {
        throw null;
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return null;
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.m;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final z50 m1getPopupContentSizebOM6tXw() {
        throw null;
    }

    public final vt0 getPositionProvider() {
        return null;
    }

    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.l;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        throw null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        throw null;
    }

    public final void setContent(vj vjVar, gx gxVar) {
        setParentCompositionContext(vjVar);
        throw null;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        this.m = layoutDirection;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m2setPopupContentSizefhxjrPA(z50 z50Var) {
        throw null;
    }

    public final void setPositionProvider(vt0 vt0Var) {
    }

    public final void setTestTag(String str) {
        this.l = str;
    }
}
