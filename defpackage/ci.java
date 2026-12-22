package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ci implements hl {
    public static final ci e = new ci(0);
    public static final ci f = new ci(1);
    public final /* synthetic */ int d;

    public /* synthetic */ ci(int i) {
        this.d = i;
    }

    private final void a(Object obj) {
    }

    @Override // defpackage.hl
    public final pl m() {
        switch (this.d) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return or.d;
        }
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        switch (this.d) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.d) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }
}
