package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l6 extends z81 implements gx {
    public ya h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ le k;
    public final /* synthetic */ j6 l;
    public final /* synthetic */ gm0 m;
    public final /* synthetic */ gm0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(le leVar, j6 j6Var, gm0 gm0Var, gm0 gm0Var2, hl hlVar) {
        super(2, hlVar);
        this.k = leVar;
        this.l = j6Var;
        this.m = gm0Var;
        this.n = gm0Var2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((l6) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        l6 l6Var = new l6(this.k, this.l, this.m, this.n, hlVar);
        l6Var.j = obj;
        return l6Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.b9
    public final java.lang.Object k(java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r1 = r14.i
            le r2 = r14.k
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            ya r1 = r14.h
            java.lang.Object r4 = r14.j
            wl r4 = (defpackage.wl) r4
            defpackage.k2.B(r15)
            goto L36
        L15:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1d:
            defpackage.k2.B(r15)
            java.lang.Object r15 = r14.j
            wl r15 = (defpackage.wl) r15
            ya r1 = r2.iterator()
            r4 = r15
        L29:
            r14.j = r4
            r14.h = r1
            r14.i = r3
            java.lang.Object r15 = r1.b(r14)
            if (r15 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L64
            java.lang.Object r15 = r1.c()
            java.lang.Object r5 = r2.j()
            boolean r6 = r5 instanceof defpackage.xe
            r7 = 0
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r5 = r7
        L4d:
            if (r5 != 0) goto L51
            r9 = r15
            goto L52
        L51:
            r9 = r5
        L52:
            k6 r15 = new k6
            gm0 r12 = r14.n
            gm0 r11 = r14.m
            j6 r10 = r14.l
            r13 = 0
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13)
            r5 = 3
            defpackage.yi0.y(r4, r7, r7, r15, r5)
            goto L29
        L64:
            ie1 r15 = defpackage.ie1.a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.k(java.lang.Object):java.lang.Object");
    }
}
