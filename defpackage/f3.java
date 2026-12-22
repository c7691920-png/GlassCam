package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f3 extends s70 implements ex {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(int i) {
        super(1);
        this.e = i;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        Boolean boolH = f60.H((sv) obj, this.e);
        return Boolean.valueOf(boolH != null ? boolH.booleanValue() : false);
    }
}
