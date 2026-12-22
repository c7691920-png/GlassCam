package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import com.ellioxf.smoothcam.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bp0 implements Runnable {
    public final /* synthetic */ b d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ GradientDrawable f;
    public final /* synthetic */ TextView g;
    public final /* synthetic */ GradientDrawable h;
    public final /* synthetic */ TextView i;

    public /* synthetic */ bp0(b bVar, boolean[] zArr, GradientDrawable gradientDrawable, TextView textView, GradientDrawable gradientDrawable2, TextView textView2) {
        this.d = bVar;
        this.e = zArr;
        this.f = gradientDrawable;
        this.g = textView;
        this.h = gradientDrawable2;
        this.i = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.d;
        boolean z = this.e[0];
        GradientDrawable gradientDrawable = this.f;
        TextView textView = this.g;
        TextView textView2 = this.i;
        GradientDrawable gradientDrawable2 = this.h;
        if (z) {
            gradientDrawable.setColor(-10742);
            gradientDrawable.setStroke(0, 0);
            textView.setText("✓");
            textView.setTextColor(-16053492);
            gradientDrawable2.setColor(-10742);
            textView2.setTextColor(-16053492);
        } else {
            gradientDrawable.setColor(352321535);
            gradientDrawable.setStroke(Math.max(1, ad0.f(bVar.a, 1.2f)), 1728053247);
            textView.setText("");
            gradientDrawable2.setColor(-14737630);
            textView2.setTextColor(-9737360);
        }
        textView.setBackground(gradientDrawable);
    }
}
