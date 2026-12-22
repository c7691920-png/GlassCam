package defpackage;

import androidx.compose.runtime.Recomposer$State;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class lv0 extends z81 implements gx {
    public w00 h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ov0 k;
    public final /* synthetic */ nv0 l;
    public final /* synthetic */ vk0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv0(ov0 ov0Var, nv0 nv0Var, vk0 vk0Var, hl hlVar) {
        super(2, hlVar);
        this.k = ov0Var;
        this.l = nv0Var;
        this.m = vk0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((lv0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        lv0 lv0Var = new lv0(this.k, this.l, this.m, hlVar);
        lv0Var.j = obj;
        return lv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x011b A[Catch: all -> 0x011e, TryCatch #6 {all -> 0x011e, blocks: (B:53:0x0117, B:55:0x011b, B:58:0x0120), top: B:102:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0141 A[Catch: all -> 0x0144, TryCatch #1 {all -> 0x0144, blocks: (B:69:0x013d, B:71:0x0141, B:74:0x0146), top: B:94:0x013d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        p71 p71Var;
        ls0 ls0Var;
        ks0 ks0Var;
        r60 r60Var;
        Throwable th;
        w00 w00Var;
        List listW;
        ov0 ov0Var;
        ov0 ov0Var2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.i;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            w00Var = this.h;
            r60Var = (r60) this.j;
            try {
                k2.B(obj);
                w00Var.a();
                ov0Var2 = this.k;
                synchronized (ov0Var2.b) {
                    try {
                        if (ov0Var2.c == r60Var) {
                            ov0Var2.c = null;
                        }
                        ov0Var2.t();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                p71 p71Var2 = ov0.v;
                it0.a(this.k.u);
                return ie1.a;
            } catch (Throwable th3) {
                th = th3;
                w00Var.a();
                ov0Var = this.k;
                synchronized (ov0Var.b) {
                    try {
                        if (ov0Var.c == r60Var) {
                            ov0Var.c = null;
                        }
                        ov0Var.t();
                        p71 p71Var3 = ov0.v;
                        it0.a(this.k.u);
                        throw th;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        k2.B(obj);
        r60 r60VarT = yi0.t(((wl) this.j).getCoroutineContext());
        ov0 ov0Var3 = this.k;
        synchronized (ov0Var3.b) {
            Throwable th5 = ov0Var3.d;
            if (th5 != null) {
                throw th5;
            }
            if (((Recomposer$State) ov0Var3.r.getValue()).compareTo(Recomposer$State.e) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (ov0Var3.c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            ov0Var3.c = r60VarT;
            ov0Var3.t();
        }
        n nVar = new n(4, this.k);
        p7 p7Var = x51.a;
        x51.f(yz0.u);
        synchronized (x51.b) {
            x51.g = lg.o0((List) x51.g, nVar);
        }
        w00 w00Var2 = new w00((gx) nVar);
        p71 p71Var4 = ov0.v;
        it0 it0Var = this.k.u;
        do {
            p71Var = ov0.v;
            ls0Var = (ls0) p71Var.getValue();
            ks0Var = (ks0) ls0Var;
            as0 as0Var = ks0Var.f;
            if (!as0Var.containsKey(it0Var)) {
                boolean zIsEmpty = ks0Var.isEmpty();
                d2 d2Var = d2.y;
                if (zIsEmpty) {
                    ks0Var = new ks0(it0Var, it0Var, as0Var.a(it0Var, new fc0(d2Var, d2Var)));
                } else {
                    Object obj2 = ks0Var.e;
                    Object obj3 = as0Var.get(obj2);
                    g60.s(obj3);
                    ks0Var = new ks0(ks0Var.d, it0Var, as0Var.a(obj2, new fc0(((fc0) obj3).a, it0Var)).a(it0Var, new fc0(obj2, d2Var)));
                }
            }
            if (ls0Var == ks0Var) {
                break;
            }
        } while (!p71Var.i(ls0Var, ks0Var));
        try {
            ov0 ov0Var4 = this.k;
            synchronized (ov0Var4.b) {
                listW = ov0Var4.w();
            }
            int size = listW.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((yj) listW.get(i2)).q();
            }
            kv0 kv0Var = new kv0(this.l, this.m, null);
            this.j = r60VarT;
            this.h = w00Var2;
            this.i = 1;
            if (wi0.x(kv0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            r60Var = r60VarT;
            w00Var = w00Var2;
            w00Var.a();
            ov0Var2 = this.k;
            synchronized (ov0Var2.b) {
                if (ov0Var2.c == r60Var) {
                    ov0Var2.c = null;
                }
                ov0Var2.t();
                p71 p71Var5 = ov0.v;
                it0.a(this.k.u);
                return ie1.a;
            }
        } catch (Throwable th6) {
            r60Var = r60VarT;
            th = th6;
            w00Var = w00Var2;
            w00Var.a();
            ov0Var = this.k;
            synchronized (ov0Var.b) {
                if (ov0Var.c == r60Var) {
                    ov0Var.c = null;
                }
                ov0Var.t();
            }
            p71 p71Var6 = ov0.v;
            it0.a(this.k.u);
            throw th;
        }
    }
}
