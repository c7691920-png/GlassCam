package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class jb implements c70, Serializable {
    public transient c70 d;
    public final Object e;
    public final Class f;
    public final String g;
    public final String h;
    public final boolean i;

    public jb(Object obj, Class cls, String str, String str2, boolean z) {
        this.e = obj;
        this.f = cls;
        this.g = str;
        this.h = str2;
        this.i = z;
    }

    public abstract c70 b();

    public final xf h() {
        Class cls = this.f;
        if (!this.i) {
            return bw0.a(cls);
        }
        bw0.a.getClass();
        return new yq0(cls);
    }
}
