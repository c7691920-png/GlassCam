package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l01 implements wq0 {
    public final int d;
    public final ArrayList e;
    public Float f = null;
    public Float g = null;
    public g01 h = null;
    public g01 i = null;

    public l01(int i, ArrayList arrayList) {
        this.d = i;
        this.e = arrayList;
    }

    @Override // defpackage.wq0
    public final boolean M() {
        return this.e.contains(this);
    }
}
