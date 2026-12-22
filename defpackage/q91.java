package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q91 extends dx0 implements gx {
    public long f;
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ ot0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q91(ot0 ot0Var, hl hlVar) {
        super(hlVar);
        this.i = ot0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((q91) h((hl) obj2, (e91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        q91 q91Var = new q91(this.i, hlVar);
        q91Var.h = obj;
        return q91Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.b9
    public final java.lang.Object k(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r1 = r7.g
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f
            java.lang.Object r1 = r7.h
            e91 r1 = (defpackage.e91) r1
            defpackage.k2.B(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            defpackage.k2.B(r8)
            java.lang.Object r8 = r7.h
            e91 r8 = (defpackage.e91) r8
            ot0 r1 = r7.i
            long r3 = r1.b
            ag1 r1 = r8.b()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.h = r1
            r7.f = r3
            r7.g = r2
            r8 = 3
            java.lang.Object r8 = defpackage.na1.c(r1, r7, r8)
            if (r8 != r0) goto L40
            return r0
        L40:
            ot0 r8 = (defpackage.ot0) r8
            long r5 = r8.b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q91.k(java.lang.Object):java.lang.Object");
    }
}
