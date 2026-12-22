package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ev f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d3(ev evVar, int i) {
        super(1);
        this.e = i;
        this.f = evVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                Boolean boolH = f60.H((sv) obj, this.f.a);
                return Boolean.valueOf(boolH != null ? boolH.booleanValue() : true);
            default:
                Boolean boolH2 = f60.H((sv) obj, this.f.a);
                return Boolean.valueOf(boolH2 != null ? boolH2.booleanValue() : true);
        }
    }
}
