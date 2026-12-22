package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t70 {
    public boolean a;
    public final Object b;
    public Serializable c;
    public Serializable d;

    public t70() {
        this.b = new Object();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.a = true;
    }

    public t70(List list, boolean z, String str, String str2) {
        this.b = list == null ? Collections.emptyList() : list;
        this.a = z;
        this.c = str == null ? "" : str;
        this.d = str2;
    }
}
