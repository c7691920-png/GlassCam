package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rj {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rj(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                ((sj) this.b).z--;
                break;
            default:
                ((o61) this.b).j--;
                break;
        }
    }

    public final void b() {
        switch (this.a) {
            case 0:
                ((sj) this.b).z++;
                break;
            default:
                ((o61) this.b).j++;
                break;
        }
    }
}
