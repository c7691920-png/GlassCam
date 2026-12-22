package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class fu implements q21 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ fu(Object obj, ex exVar, int i) {
        this.a = i;
        this.b = obj;
        this.c = exVar;
    }

    @Override // defpackage.q21
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new eu(this);
            case 1:
                return new r20(this);
            default:
                return new sc1(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fu(q21 q21Var, ex exVar) {
        this.a = 2;
        this.b = q21Var;
        this.c = (s70) exVar;
    }
}
