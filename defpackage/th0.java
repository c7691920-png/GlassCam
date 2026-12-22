package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class th0 extends ScrollView {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ th0(Context context, int i, int i2) {
        super(context);
        this.d = i2;
        this.e = i;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.d) {
            case 0:
                int mode = View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i2);
                int iMin = this.e;
                if (mode != 0) {
                    iMin = Math.min(iMin, size);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE));
                break;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.e, Integer.MIN_VALUE));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.e, Integer.MIN_VALUE));
                break;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.e, Integer.MIN_VALUE));
                break;
        }
    }
}
