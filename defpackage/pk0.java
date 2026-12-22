package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface pk0 {
    boolean c(ex exVar);

    Object f(Object obj, gx gxVar);

    default pk0 h(pk0 pk0Var) {
        return pk0Var == mk0.a ? this : new lh(this, pk0Var);
    }
}
