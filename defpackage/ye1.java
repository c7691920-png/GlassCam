package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ye1 {
    boolean a();

    long b(h7 h7Var, h7 h7Var2, h7 h7Var3);

    h7 g(long j, h7 h7Var, h7 h7Var2, h7 h7Var3);

    h7 i(long j, h7 h7Var, h7 h7Var2, h7 h7Var3);

    default h7 j(h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return g(b(h7Var, h7Var2, h7Var3), h7Var, h7Var2, h7Var3);
    }
}
