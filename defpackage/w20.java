package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w20 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w20(int i, Object obj) {
        super(1);
        this.e = i;
        this.f = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                ?? r0 = this.f;
                int size = r0.size();
                for (int i = 0; i < size; i++) {
                    ((ex) r0.get(i)).g(obj);
                }
                return ie1.a;
            default:
                ((Number) obj).intValue();
                return this.f;
        }
    }
}
