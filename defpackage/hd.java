package defpackage;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class hd extends z81 implements jx {
    public /* synthetic */ z8 h;
    public /* synthetic */ Surface i;
    public /* synthetic */ int j;
    public /* synthetic */ int k;
    public final /* synthetic */ hx l;
    public final /* synthetic */ cx m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(hx hxVar, cx cxVar, hl hlVar) {
        super(5, hlVar);
        this.l = hxVar;
        this.m = cxVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        z8 z8Var = this.h;
        Surface surface = this.i;
        int i = this.j;
        int i2 = this.k;
        this.l.e(surface, new Integer(i), new Integer(i2));
        z8Var.d.c = new l(2, this.m);
        return ie1.a;
    }
}
