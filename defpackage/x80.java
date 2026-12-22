package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class x80 implements dj0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dj0 b;
    public final /* synthetic */ b90 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ dj0 e;

    public /* synthetic */ x80(dj0 dj0Var, b90 b90Var, int i, dj0 dj0Var2, int i2) {
        this.a = i2;
        this.c = b90Var;
        this.d = i;
        this.e = dj0Var2;
        this.b = dj0Var;
    }

    @Override // defpackage.dj0
    public final Map a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.a();
    }

    @Override // defpackage.dj0
    public final void b() {
        boolean z;
        switch (this.a) {
            case 0:
                b90 b90Var = this.c;
                b90Var.h = this.d;
                this.e.b();
                Set setEntrySet = b90Var.o.entrySet();
                g60.v(setEntrySet, "<this>");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    o81 o81Var = (o81) entry.getValue();
                    int iJ = b90Var.p.j(key);
                    if (iJ < 0 || iJ >= b90Var.h) {
                        o81Var.a();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        it.remove();
                    }
                }
                break;
            default:
                b90 b90Var2 = this.c;
                b90Var2.g = this.d;
                this.e.b();
                b90Var2.a(b90Var2.g);
                break;
        }
    }

    @Override // defpackage.dj0
    public final ex c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.c();
    }

    @Override // defpackage.dj0
    public final int f() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.f();
    }

    @Override // defpackage.dj0
    public final int g() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.g();
    }
}
