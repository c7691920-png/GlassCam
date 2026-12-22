package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class hi1 extends z81 implements gx {
    public ya h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ContentResolver k;
    public final /* synthetic */ Uri l;
    public final /* synthetic */ ii1 m;
    public final /* synthetic */ ab n;
    public final /* synthetic */ Context o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi1(ContentResolver contentResolver, Uri uri, ii1 ii1Var, ab abVar, Context context, hl hlVar) {
        super(2, hlVar);
        this.k = contentResolver;
        this.l = uri;
        this.m = ii1Var;
        this.n = abVar;
        this.o = context;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((hi1) h((hl) obj2, (tu) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ab abVar = this.n;
        hi1 hi1Var = new hi1(this.k, this.l, this.m, abVar, this.o, hlVar);
        hi1Var.j = obj;
        return hi1Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.b9
    public final java.lang.Object k(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r1 = r10.i
            ii1 r2 = r10.m
            r3 = 2
            r4 = 1
            android.content.ContentResolver r5 = r10.k
            if (r1 == 0) goto L30
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            ya r1 = r10.h
            java.lang.Object r6 = r10.j
            tu r6 = (defpackage.tu) r6
            defpackage.k2.B(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r11 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            ya r1 = r10.h
            java.lang.Object r6 = r10.j
            tu r6 = (defpackage.tu) r6
            defpackage.k2.B(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            defpackage.k2.B(r11)
            java.lang.Object r11 = r10.j
            tu r11 = (defpackage.tu) r11
            android.net.Uri r1 = r10.l
            r6 = 0
            r5.registerContentObserver(r1, r6, r2)
            ab r1 = r10.n     // Catch: java.lang.Throwable -> L1c
            ya r6 = new ya     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.j = r11     // Catch: java.lang.Throwable -> L1c
            r10.h = r6     // Catch: java.lang.Throwable -> L1c
            r10.i = r4     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            return r0
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.o     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.j = r6     // Catch: java.lang.Throwable -> L1c
            r10.h = r1     // Catch: java.lang.Throwable -> L1c
            r10.i = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.b(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
            return r0
        L80:
            r5.unregisterContentObserver(r2)
            ie1 r11 = defpackage.ie1.a
            return r11
        L86:
            r5.unregisterContentObserver(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi1.k(java.lang.Object):java.lang.Object");
    }
}
