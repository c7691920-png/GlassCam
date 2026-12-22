package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cm0 extends dx0 implements gx {
    public r20 f;
    public em0 g;
    public long[] h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ em0 p;
    public final /* synthetic */ r20 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm0(em0 em0Var, r20 r20Var, hl hlVar) {
        super(hlVar);
        this.p = em0Var;
        this.q = r20Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((cm0) h((hl) obj2, (r21) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        cm0 cm0Var = new cm0(this.p, this.q, hlVar);
        cm0Var.o = obj;
        return cm0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.b9
    public final java.lang.Object k(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r2 = r0.n
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            int r2 = r0.l
            int r6 = r0.k
            long r7 = r0.m
            int r9 = r0.j
            int r10 = r0.i
            long[] r11 = r0.h
            em0 r12 = r0.g
            r20 r13 = r0.f
            java.lang.Object r14 = r0.o
            r21 r14 = (defpackage.r21) r14
            defpackage.k2.B(r22)
            goto L91
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            defpackage.k2.B(r22)
            java.lang.Object r2 = r0.o
            r21 r2 = (defpackage.r21) r2
            em0 r6 = r0.p
            long[] r7 = r6.a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La1
            r20 r9 = r0.q
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9c
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r2 >= r6) goto L94
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L91
            int r4 = r9 << 3
            int r4 = r4 + r2
            r13.e = r4
            java.lang.Object[] r5 = r12.b
            r4 = r5[r4]
            r0.o = r14
            r0.f = r13
            r0.g = r12
            r0.h = r11
            r0.i = r10
            r0.j = r9
            r0.m = r7
            r0.k = r6
            r0.l = r2
            r0.n = r3
            r14.b(r4, r0)
            return r1
        L91:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L65
        L94:
            if (r6 != r5) goto La1
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        L9c:
            if (r10 == r8) goto La1
            int r10 = r10 + 1
            goto L42
        La1:
            ie1 r1 = defpackage.ie1.a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm0.k(java.lang.Object):java.lang.Object");
    }
}
