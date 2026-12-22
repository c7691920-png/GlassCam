package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class bi {
    public final Object a;
    public final ld b;
    public final hx c;
    public final Object d;
    public final Throwable e;

    public bi(Object obj, ld ldVar, hx hxVar, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ldVar;
        this.c = hxVar;
        this.d = obj2;
        this.e = th;
    }

    public static bi a(bi biVar, ld ldVar, CancellationException cancellationException, int i) {
        Object obj = biVar.a;
        if ((i & 2) != 0) {
            ldVar = biVar.b;
        }
        ld ldVar2 = ldVar;
        hx hxVar = biVar.c;
        Object obj2 = biVar.d;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = biVar.e;
        }
        biVar.getClass();
        return new bi(obj, ldVar2, hxVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bi)) {
            return false;
        }
        bi biVar = (bi) obj;
        return g60.p(this.a, biVar.a) && g60.p(this.b, biVar.b) && g60.p(this.c, biVar.c) && g60.p(this.d, biVar.d) && g60.p(this.e, biVar.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ld ldVar = this.b;
        int iHashCode2 = (iHashCode + (ldVar == null ? 0 : ldVar.hashCode())) * 31;
        hx hxVar = this.c;
        int iHashCode3 = (iHashCode2 + (hxVar == null ? 0 : hxVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ bi(Object obj, ld ldVar, hx hxVar, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : ldVar, (i & 4) != 0 ? null : hxVar, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
