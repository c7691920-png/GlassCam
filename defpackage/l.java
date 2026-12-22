package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements ex {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v5 java.lang.Object, still in use, count: 2, list:
          (r4v5 java.lang.Object) from 0x0036: PHI (r4 I:??) = (r4v1 java.lang.Object), (r4v5 java.lang.Object) binds: [B:11:0x0035, B:40:0x0036] A[DONT_GENERATE, DONT_INLINE]
          (r4v5 java.lang.Object) from 0x002e: CHECK_CAST (com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter) (r4v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.ex
    public final java.lang.Object g(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.d
            switch(r0) {
                case 0: goto L99;
                case 1: goto L5d;
                case 2: goto L51;
                default: goto L5;
            }
        L5:
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r0 = r9.intValue()
            java.lang.Object r9 = r8.e
            cd r9 = (defpackage.cd) r9
            p71 r1 = r9.a
        L11:
            java.lang.Object r9 = r1.getValue()
            r2 = r9
            l20 r2 = (defpackage.l20) r2
            w4 r3 = com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter.e
            r3.getClass()
            es r3 = com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter.l
            java.util.Iterator r3 = r3.iterator()
        L23:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L35
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter r5 = (com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter) r5
            int r5 = r5.d
            if (r5 != r0) goto L23
            goto L36
        L35:
            r4 = 0
        L36:
            com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter r4 = (com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter) r4
            if (r4 != 0) goto L3e
            com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter r3 = com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter.ALL
            r6 = r3
            goto L3f
        L3e:
            r6 = r4
        L3f:
            r5 = 0
            r7 = 479(0x1df, float:6.71E-43)
            r3 = 0
            r4 = 0
            l20 r2 = defpackage.l20.a(r2, r3, r4, r5, r6, r7)
            boolean r9 = r1.i(r9, r2)
            if (r9 == 0) goto L11
            ie1 r9 = defpackage.ie1.a
            return r9
        L51:
            android.view.Surface r9 = (android.view.Surface) r9
            java.lang.Object r9 = r8.e
            cx r9 = (defpackage.cx) r9
            r9.a()
            ie1 r9 = defpackage.ie1.a
            return r9
        L5d:
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.String r0 = "it"
            defpackage.g60.v(r9, r0)
            java.lang.Object r0 = r8.e
            w r0 = (defpackage.w) r0
            r0.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Object r2 = r9.getKey()
            java.lang.String r3 = "(this Map)"
            if (r2 != r0) goto L7a
            r2 = r3
            goto L7e
        L7a:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        L7e:
            r1.append(r2)
            r2 = 61
            r1.append(r2)
            java.lang.Object r9 = r9.getValue()
            if (r9 != r0) goto L8d
            goto L91
        L8d:
            java.lang.String r3 = java.lang.String.valueOf(r9)
        L91:
            r1.append(r3)
            java.lang.String r9 = r1.toString()
            return r9
        L99:
            java.lang.Object r0 = r8.e
            m r0 = (defpackage.m) r0
            if (r9 != r0) goto La2
            java.lang.String r9 = "(this Collection)"
            goto La6
        La2:
            java.lang.String r9 = java.lang.String.valueOf(r9)
        La6:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l.g(java.lang.Object):java.lang.Object");
    }
}
