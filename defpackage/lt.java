package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lt implements Runnable {
    public final /* synthetic */ vt d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ TextView f;
    public final /* synthetic */ String[] g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ ut i;
    public final /* synthetic */ ut j;
    public final /* synthetic */ ut k;

    public /* synthetic */ lt(vt vtVar, int[] iArr, TextView textView, String[] strArr, ArrayList arrayList, ut utVar, ut utVar2, ut utVar3) {
        float[] fArr = rs.a;
        this.d = vtVar;
        this.e = iArr;
        this.f = textView;
        this.g = strArr;
        this.h = arrayList;
        this.i = utVar;
        this.j = utVar2;
        this.k = utVar3;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        int iE;
        float f;
        int i;
        float f2;
        float f3;
        vt vtVar = this.d;
        vtVar.getClass();
        int i2 = this.e[0];
        int i3 = rs.c[i2];
        String str = "HSL · " + this.g[i2];
        TextView textView = this.f;
        textView.setText(str);
        textView.setTextColor(i3);
        int i4 = 0;
        while (true) {
            qs qsVar = rs.d;
            float[] fArr = qsVar.s;
            float[] fArr2 = qsVar.r;
            float[] fArr3 = qsVar.q;
            if (i4 >= 6) {
                this.i.a(fArr3[i2], i3);
                this.j.a(fArr2[i2], i3);
                this.k.a(fArr[i2], i3);
                return;
            }
            View childAt = ((FrameLayout) this.h.get(i4)).getChildAt(0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            boolean z = true;
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(rs.c[i4]);
            boolean z2 = i4 == i2;
            if (Math.abs(fArr3[i4]) <= 0.5f && Math.abs(fArr2[i4]) <= 0.02f && Math.abs(fArr[i4]) <= 0.02f) {
                z = false;
            }
            if (z2) {
                f = 2.5f;
            } else {
                if (z) {
                    f = 1.5f;
                } else {
                    iE = 0;
                }
                if (z2) {
                    i = -1;
                } else {
                    i = -1426063361;
                }
                gradientDrawable.setStroke(iE, i);
                childAt.setBackground(gradientDrawable);
                f2 = 0.92f;
                if (z2) {
                    f3 = 1.18f;
                } else {
                    f3 = 0.92f;
                }
                childAt.setScaleX(f3);
                if (z2) {
                    f2 = 1.18f;
                }
                childAt.setScaleY(f2);
                i4++;
            }
            iE = vtVar.e(f);
            if (z2) {
                i = -1;
            } else {
                i = -1426063361;
            }
            gradientDrawable.setStroke(iE, i);
            childAt.setBackground(gradientDrawable);
            f2 = 0.92f;
            if (z2) {
                f3 = 1.18f;
            } else {
                f3 = 0.92f;
            }
            childAt.setScaleX(f3);
            if (z2) {
                f2 = 1.18f;
            }
            childAt.setScaleY(f2);
            i4++;
        }
    }
}
