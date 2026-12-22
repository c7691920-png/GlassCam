package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class lo0 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ po0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo0(po0 po0Var, int i) {
        super(1);
        this.e = i;
        this.f = po0Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                g60.v((t8) obj, "backEvent");
                b8 b8Var = this.f.b;
                ListIterator listIterator = b8Var.listIterator(b8Var.a());
                if (!listIterator.hasPrevious()) {
                    return ie1.a;
                }
                listIterator.previous().getClass();
                throw new ClassCastException();
            default:
                g60.v((t8) obj, "backEvent");
                b8 b8Var2 = this.f.b;
                ListIterator listIterator2 = b8Var2.listIterator(b8Var2.a());
                if (!listIterator2.hasPrevious()) {
                    return ie1.a;
                }
                listIterator2.previous().getClass();
                throw new ClassCastException();
        }
    }
}
