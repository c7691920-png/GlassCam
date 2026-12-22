package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ee extends z81 implements gx {
    public final /* synthetic */ Runnable h;
    public final /* synthetic */ ie i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(Runnable runnable, ie ieVar, String str, hl hlVar) {
        super(2, hlVar);
        this.h = runnable;
        this.i = ieVar;
        this.j = str;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ee eeVar = (ee) h((hl) obj2, (wl) obj);
        ie1 ie1Var = ie1.a;
        eeVar.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ee(this.h, this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        Object value;
        be beVar;
        int i;
        Object value2;
        be beVar2;
        String message;
        p71 p71Var;
        Object value3;
        be beVar3;
        int i2;
        Object value4;
        be beVar4;
        int i3;
        ie ieVar = this.i;
        k2.B(obj);
        try {
            this.h.run();
            p71 p71Var2 = ieVar.h;
            do {
                value4 = p71Var2.getValue();
                beVar4 = (be) value4;
                i3 = beVar4.a - 1;
                if (i3 < 0) {
                    i3 = 0;
                }
            } while (!p71Var2.i(value4, be.a(beVar4, i3, 0, 0, null, 30)));
        } catch (Throwable th) {
            try {
                p71 p71Var3 = ieVar.h;
                String str = this.j;
                do {
                    value2 = p71Var3.getValue();
                    beVar2 = (be) value2;
                    message = th.getMessage();
                    if (message == null) {
                        message = th.getClass().getSimpleName();
                    }
                } while (!p71Var3.i(value2, be.a(beVar2, 0, 0, 0, str + ": " + message, 15)));
                do {
                    p71Var = ieVar.h;
                    value3 = p71Var.getValue();
                    beVar3 = (be) value3;
                    i2 = beVar3.a - 1;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                } while (!p71Var.i(value3, be.a(beVar3, i2, 0, 0, null, 30)));
            } catch (Throwable th2) {
                p71 p71Var4 = ieVar.h;
                do {
                    value = p71Var4.getValue();
                    beVar = (be) value;
                    i = beVar.a - 1;
                    if (i < 0) {
                        i = 0;
                    }
                } while (!p71Var4.i(value, be.a(beVar, i, 0, 0, null, 30)));
                throw th2;
            }
        }
        return ie1.a;
    }
}
