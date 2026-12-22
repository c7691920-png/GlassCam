package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import defpackage.g60;
import defpackage.q2;
import defpackage.rd;

/* JADX INFO: loaded from: classes.dex */
public class DrawChildContainer extends ViewGroup {
    public boolean d;

    public DrawChildContainer(Context context) {
        super(context);
        setClipChildren(false);
        setTag(2131034161, Boolean.TRUE);
    }

    public final void a(rd rdVar, ViewLayer viewLayer, long j) {
        super.drawChild(q2.a(rdVar), viewLayer, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            g60.t(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((ViewLayer) childAt).k) {
                this.d = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.d = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.d) {
            return super.getChildCount();
        }
        return 0;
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
