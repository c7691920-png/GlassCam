package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class mo0 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ po0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo0(po0 po0Var, int i) {
        super(0);
        this.e = i;
        this.f = po0Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                this.f.a();
                return ie1.a;
            case 1:
                b8 b8Var = this.f.b;
                ListIterator listIterator = b8Var.listIterator(b8Var.a());
                if (!listIterator.hasPrevious()) {
                    return ie1.a;
                }
                listIterator.previous().getClass();
                throw new ClassCastException();
            default:
                this.f.a();
                return ie1.a;
        }
    }
}
