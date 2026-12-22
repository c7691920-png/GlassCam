package defpackage;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class x71 implements b81 {
    @Override // defpackage.b81
    public StaticLayout a(c81 c81Var) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(c81Var.a, c81Var.b, c81Var.c, c81Var.d, c81Var.e);
        builderObtain.setTextDirection(c81Var.f);
        builderObtain.setAlignment(c81Var.g);
        builderObtain.setMaxLines(c81Var.h);
        builderObtain.setEllipsize(c81Var.i);
        builderObtain.setEllipsizedWidth(c81Var.j);
        builderObtain.setLineSpacing(c81Var.l, c81Var.k);
        builderObtain.setIncludePad(c81Var.n);
        builderObtain.setBreakStrategy(c81Var.p);
        builderObtain.setHyphenationFrequency(c81Var.s);
        builderObtain.setIndents(c81Var.t, c81Var.u);
        int i = Build.VERSION.SDK_INT;
        y71.a(builderObtain, c81Var.m);
        if (i >= 28) {
            z71.a(builderObtain, c81Var.o);
        }
        if (i >= 33) {
            a81.b(builderObtain, c81Var.q, c81Var.r);
        }
        return builderObtain.build();
    }
}
