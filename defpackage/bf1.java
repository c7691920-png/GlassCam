package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bf1 implements ze1 {
    public final int d;

    public bf1(int i) {
        this.d = i;
    }

    @Override // defpackage.ye1
    public final h7 g(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return h7Var3;
    }

    @Override // defpackage.ze1
    public final int h() {
        return 0;
    }

    @Override // defpackage.ye1
    public final h7 i(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return j < ((long) this.d) * 1000000 ? h7Var : h7Var2;
    }

    @Override // defpackage.ze1
    public final int n() {
        return this.d;
    }
}
