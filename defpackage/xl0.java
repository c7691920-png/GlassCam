package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xl0 extends yl0 implements k70, ex {
    public xl0(String str, String str2) {
        super(ib.d, h21.class, str, str2, 1);
    }

    @Override // defpackage.jb
    public final c70 b() {
        bw0.a.getClass();
        return this;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        j();
        throw null;
    }

    public final void j() {
        if (this.j) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        c70 c70VarI = i();
        if (c70VarI == this) {
            throw new yl("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((xl0) ((k70) c70VarI)).j();
    }
}
