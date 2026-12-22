package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class db0 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ iz0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db0(iz0 iz0Var, int i) {
        super(1);
        this.e = i;
        this.f = iz0Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                iz0 iz0Var = this.f;
                return Boolean.valueOf(iz0Var != null ? iz0Var.d(obj) : true);
            default:
                return new eb0(this.f, (Map) obj);
        }
    }
}
