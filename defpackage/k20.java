package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;

/* JADX INFO: loaded from: classes.dex */
public final class k20 implements hx {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ String e;

    public k20(boolean z, String str) {
        this.d = z;
        this.e = str;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        sj sjVar = (sj) obj2;
        int iIntValue = ((Number) obj3).intValue();
        g60.v((a) obj, "$this$LiquidGlassSurface");
        if ((iIntValue & 17) == 16 && sjVar.B()) {
            sjVar.P();
        } else {
            hb1.b(this.e, b.b(mk0.a, 10, 7), this.d ? m51.e : sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).n, sjVar, 48, 0, 65528);
        }
        return ie1.a;
    }
}
