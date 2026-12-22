package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xa implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xa(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        switch (this.d) {
            case 0:
                k2.i((ex) this.e, this.f, (pl) obj3);
                break;
            case 1:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = um0.g;
                tm0 tm0Var = (tm0) this.f;
                Object obj4 = tm0Var.e;
                um0 um0Var = (um0) this.e;
                atomicReferenceFieldUpdater.set(um0Var, obj4);
                um0Var.d(tm0Var.e);
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                gm0 gm0Var = (gm0) this.f;
                ((cd) this.e).b(((bd) gm0Var.getValue()).u, zBooleanValue, iIntValue, iIntValue2, ((bd) gm0Var.getValue()).y, ((bd) gm0Var.getValue()).z, ((bd) gm0Var.getValue()).A);
                break;
        }
        return ie1.a;
    }
}
