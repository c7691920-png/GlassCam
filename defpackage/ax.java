package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ax extends dx0 implements gx {
    public int f;
    public /* synthetic */ Object g;
    public final /* synthetic */ pl h;
    public final /* synthetic */ dx0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ax(pl plVar, gx gxVar, hl hlVar) {
        super(hlVar);
        this.h = plVar;
        this.i = (dx0) gxVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ax) h((hl) obj2, (e91) obj)).k(ie1.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [dx0, gx] */
    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ax axVar = new ax(this.h, this.i, hlVar);
        axVar.g = obj;
        return axVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [e91, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [e91, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [dx0, gx] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.b9
    public final java.lang.Object k(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r1 = r8.f
            pl r2 = r8.h
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.g
            e91 r1 = (defpackage.e91) r1
            defpackage.k2.B(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.g
            e91 r1 = (defpackage.e91) r1
            defpackage.k2.B(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L5e
        L2c:
            java.lang.Object r1 = r8.g
            e91 r1 = (defpackage.e91) r1
            defpackage.k2.B(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            defpackage.k2.B(r9)
            java.lang.Object r9 = r8.g
            e91 r9 = (defpackage.e91) r9
        L3b:
            boolean r1 = defpackage.yi0.w(r2)
            if (r1 == 0) goto L70
            dx0 r1 = r8.i     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.g = r9     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f = r5     // Catch: java.util.concurrent.CancellationException -> L5a
            java.lang.Object r1 = r1.f(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5a
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r1 = r9
        L4f:
            r8.g = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = defpackage.vi1.j(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            return r0
        L5a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5e:
            boolean r6 = defpackage.yi0.w(r2)
            if (r6 == 0) goto L6f
            r8.g = r1
            r8.f = r3
            java.lang.Object r9 = defpackage.vi1.j(r1, r8)
            if (r9 != r0) goto L28
            return r0
        L6f:
            throw r9
        L70:
            ie1 r9 = defpackage.ie1.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax.k(java.lang.Object):java.lang.Object");
    }
}
