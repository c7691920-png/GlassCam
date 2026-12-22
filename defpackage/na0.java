package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class na0 extends av0 implements j70 {
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ na0(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.k = i2;
    }

    @Override // defpackage.cx
    public final Object a() {
        return get();
    }

    @Override // defpackage.jb
    public final c70 b() {
        bw0.a.getClass();
        return this;
    }

    @Override // defpackage.j70
    public final Object get() {
        switch (this.k) {
            case 0:
                return ((m71) this.e).getValue();
            default:
                return this.e.getClass().getSimpleName();
        }
    }
}
