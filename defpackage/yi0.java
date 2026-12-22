package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EdgeEffect;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public abstract class yi0 {
    public static final int[] a = {100, 101, 102, 103};
    public static final int[] b = new int[0];
    public static final Object[] c = new Object[0];
    public static final p40 d = new p40(false);
    public static final StackTraceElement[] e = new StackTraceElement[0];
    public static final it0 f = new it0(8);
    public static final Object g = new Object();

    public static final Object A(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static hk0 B(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    hk0 hk0Var = new hk0();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    hk0Var.b = byteBufferDuplicate;
                    hk0Var.a = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    hk0Var.c = i6;
                    hk0Var.d = hk0Var.b.getShort(i6);
                    return hk0Var;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static int C(float f2) {
        if (Float.isNaN(f2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f2);
    }

    public static long D(double d2) {
        if (Double.isNaN(d2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d2);
    }

    public static final Object E(ti0 ti0Var, gx gxVar) throws Throwable {
        js jsVarA;
        pl plVarR;
        Thread threadCurrentThread = Thread.currentThread();
        d2 d2Var = d2.s;
        jl jlVar = (jl) ti0Var.c(d2Var);
        or orVar = or.d;
        if (jlVar == null) {
            jsVarA = ac1.a();
            plVarR = r(orVar, g60.R(ti0Var, jsVarA), true);
            fn fnVar = mo.a;
            if (plVarR != fnVar && plVarR.c(d2Var) == null) {
                plVarR = plVarR.u(fnVar);
            }
        } else {
            if (jlVar instanceof js) {
            }
            jsVarA = (js) ac1.a.get();
            plVarR = r(orVar, ti0Var, true);
            fn fnVar2 = mo.a;
            if (plVarR != fnVar2 && plVarR.c(d2Var) == null) {
                plVarR = plVarR.u(fnVar2);
            }
        }
        n9 n9Var = new n9(plVarR, threadCurrentThread, jsVarA);
        n9Var.h0(CoroutineStart.d, n9Var, gxVar);
        js jsVar = n9Var.h;
        if (jsVar != null) {
            int i = js.i;
            jsVar.w(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jY = jsVar != null ? jsVar.y() : Long.MAX_VALUE;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a70.d;
                if (!(atomicReferenceFieldUpdater.get(n9Var) instanceof s40)) {
                    if (jsVar != null) {
                        int i2 = js.i;
                        jsVar.m(false);
                    }
                    Object objT = f60.T(atomicReferenceFieldUpdater.get(n9Var));
                    di diVar = objT instanceof di ? (di) objT : null;
                    if (diVar == null) {
                        return objT;
                    }
                    throw diVar.a;
                }
                LockSupport.parkNanos(n9Var, jY);
            } catch (Throwable th) {
                if (jsVar != null) {
                    int i3 = js.i;
                    jsVar.m(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        n9Var.A(interruptedException);
        throw interruptedException;
    }

    public static final void F(e1 e1Var, b21 b21Var) {
        Object obj = b21Var.i().d.get(f21.f);
        if (obj == null) {
            obj = null;
        }
        kg kgVar = (kg) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = e1Var.a;
        if (kgVar != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(kgVar.a, kgVar.b, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object obj2 = b21Var.i().d.get(f21.e);
        if ((obj2 != null ? obj2 : null) != null) {
            List listH = b21.h(b21Var, true, 4);
            int size = listH.size();
            for (int i = 0; i < size; i++) {
                b21 b21Var2 = (b21) listH.get(i);
                if (b21Var2.i().d.containsKey(f21.x)) {
                    arrayList.add(b21Var2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zE = e(arrayList);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zE ? 1 : arrayList.size(), zE ? arrayList.size() : 1, false, 0));
    }

    public static final fe1 G(hl hlVar, pl plVar, Object obj) {
        fe1 fe1Var = null;
        if (!(hlVar instanceof xl)) {
            return null;
        }
        if (plVar.c(ge1.d) != null) {
            xl xlVarI = (xl) hlVar;
            while (!(xlVarI instanceof jo) && (xlVarI = xlVarI.i()) != null) {
                if (xlVarI instanceof fe1) {
                    fe1Var = (fe1) xlVarI;
                    break;
                }
            }
            if (fe1Var != null) {
                fe1Var.j0(plVar, obj);
            }
        }
        return fe1Var;
    }

    public static final Object H(pl plVar, gx gxVar, il ilVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        pl plVarM = ilVar.m();
        pl plVarU = !((Boolean) plVar.s(Boolean.FALSE, new dd(5))).booleanValue() ? plVarM.u(plVar) : r(plVarM, plVar, false);
        k(plVarU);
        if (plVarU == plVarM) {
            f01 f01Var = new f01(ilVar, plVarU);
            return eo0.n(f01Var, f01Var, gxVar);
        }
        d2 d2Var = d2.s;
        if (g60.p(plVarU.c(d2Var), plVarM.c(d2Var))) {
            fe1 fe1Var = new fe1(plVarU, ilVar);
            pl plVar2 = fe1Var.f;
            Object objU = f60.U(plVar2, null);
            try {
                return eo0.n(fe1Var, fe1Var, gxVar);
            } finally {
                f60.K(plVar2, objU);
            }
        }
        jo joVar = new jo(ilVar, plVarU);
        try {
            wi0.Z(f60.t(f60.o(joVar, joVar, gxVar)), ie1.a);
            do {
                atomicIntegerFieldUpdater = jo.h;
                int i = atomicIntegerFieldUpdater.get(joVar);
                if (i != 0) {
                    if (i != 2) {
                        throw new IllegalStateException("Already suspended");
                    }
                    Object objT = f60.T(a70.d.get(joVar));
                    if (objT instanceof di) {
                        throw ((di) objT).a;
                    }
                    return objT;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(joVar, 0, 1));
            return CoroutineSingletons.d;
        } catch (Throwable th) {
            joVar.o(k2.m(th));
            throw th;
        }
    }

    public static final tn a(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        qw qwVarA = rw.a(f2);
        if (qwVarA == null) {
            qwVarA = new zb0(f2);
        }
        return new tn(f3, f2, qwVarA);
    }

    public static sn b() {
        return new sn(1.0f, 1.0f);
    }

    public static final h5 c() {
        return new h5(new Path());
    }

    public static final int d(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [qr] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean e(ArrayList arrayList) {
        ?? arrayList2;
        long j;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = qr.d;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int iZ = mg.Z(arrayList);
            int i = 0;
            while (i < iZ) {
                i++;
                Object obj2 = arrayList.get(i);
                b21 b21Var = (b21) obj2;
                b21 b21Var2 = (b21) obj;
                arrayList2.add(new io0(wk0.a(Math.abs(io0.d(b21Var2.e().a()) - io0.d(b21Var.e().a())), Math.abs(io0.e(b21Var2.e().a()) - io0.e(b21Var.e().a())))));
                obj = obj2;
            }
        }
        if (arrayList2.size() == 1) {
            j = ((io0) lg.i0(arrayList2)).a;
        } else {
            if (arrayList2.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objI0 = lg.i0(arrayList2);
            int iZ2 = mg.Z(arrayList2);
            if (1 <= iZ2) {
                int i2 = 1;
                while (true) {
                    objI0 = new io0(io0.h(((io0) objI0).a, ((io0) arrayList2.get(i2)).a));
                    if (i2 == iZ2) {
                        break;
                    }
                    i2++;
                }
            }
            j = ((io0) objI0).a;
        }
        return io0.e(j) < io0.d(j);
    }

    public static void f(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i > i2) {
                throw new IllegalArgumentException(z1.n("fromIndex: ", i, " > toIndex: ", i2));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
    }

    public static final hw g(Context context) {
        d2 d2Var = new d2(29);
        context.getApplicationContext();
        return new hw(d2Var, new v4(Build.VERSION.SDK_INT >= 31 ? ww.a.a(context) : 0));
    }

    public static boolean h(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = h(file2) && z;
        }
        return z;
    }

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
    public static final void i(nq nqVar, d30 d30Var) {
        boolean z;
        float f2;
        rd rdVarH = nqVar.V().h();
        d30 d30Var2 = (d30) nqVar.V().b;
        if (d30Var.r) {
            return;
        }
        d30Var.a();
        e30 e30Var = d30Var.a;
        if (!e30Var.k()) {
            try {
                d30Var.e();
            } catch (Throwable unused) {
            }
        }
        boolean z2 = e30Var.y() > 0.0f;
        if (z2) {
            rdVarH.m();
        }
        Canvas canvasA = q2.a(rdVarH);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            canvasA.save();
            long j = d30Var.s;
            float f3 = (int) (j >> 32);
            float f4 = (int) (j & 4294967295L);
            long j2 = d30Var.t;
            float f5 = f3 + ((int) (j2 >> 32));
            float f6 = f4 + ((int) (j2 & 4294967295L));
            float fA = e30Var.a();
            int iD = e30Var.D();
            if (fA < 1.0f || !hm.E(iD, 3) || g60.E(e30Var.K(), 1)) {
                a5 a5VarF = d30Var.o;
                if (a5VarF == null) {
                    a5VarF = g60.f();
                    d30Var.o = a5VarF;
                }
                a5VarF.c(fA);
                a5VarF.d(iD);
                a5VarF.f(null);
                canvasA.saveLayer(f3, f4, f5, f6, a5VarF.a);
                f2 = f4;
            } else {
                canvasA.save();
                f2 = f4;
            }
            canvasA.translate(f3, f2);
            canvasA.concat(e30Var.q());
        }
        boolean z3 = !zIsHardwareAccelerated && d30Var.v;
        if (z3) {
            rdVarH.f();
            oq0 oq0VarC = d30Var.c();
            if (oq0VarC instanceof mq0) {
                rd.d(rdVarH, oq0VarC.a());
            } else if (oq0VarC instanceof nq0) {
                h5 h5VarC = d30Var.m;
                if (h5VarC != null) {
                    h5VarC.a.rewind();
                } else {
                    h5VarC = c();
                    d30Var.m = h5VarC;
                }
                tr0.a(h5VarC, ((nq0) oq0VarC).a);
                rdVarH.k(h5VarC, 1);
            } else if (oq0VarC instanceof lq0) {
                rdVarH.k(((lq0) oq0VarC).a, 1);
            }
        }
        if (d30Var2 != null) {
            ef efVar = d30Var2.q;
            if (!efVar.a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            em0 em0Var = (em0) efVar.d;
            if (em0Var != null) {
                em0Var.a(d30Var);
            } else if (((d30) efVar.b) != null) {
                int i = b01.a;
                em0 em0Var2 = new em0();
                d30 d30Var3 = (d30) efVar.b;
                g60.s(d30Var3);
                em0Var2.a(d30Var3);
                em0Var2.a(d30Var);
                efVar.d = em0Var2;
                efVar.b = null;
            } else {
                efVar.b = d30Var;
            }
            em0 em0Var3 = (em0) efVar.e;
            if (em0Var3 != null) {
                z = !em0Var3.j(d30Var);
            } else if (((d30) efVar.c) != d30Var) {
                z = true;
            } else {
                efVar.c = null;
                z = false;
            }
            if (z) {
                d30Var.p++;
            }
        }
        e30Var.I(rdVarH);
        if (z3) {
            rdVarH.a();
        }
        if (z2) {
            rdVarH.h();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasA.restore();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:24:0x0052, B:28:0x0067, B:30:0x006f, B:20:0x0047, B:23:0x004e), top: B:47:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [ru0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [gv0] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [gv0] */
    /* JADX WARN: Type inference failed for: r8v3, types: [gv0] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0081 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.tu r7, defpackage.ru0 r8, boolean r9, defpackage.il r10) {
        /*
            boolean r0 = r10 instanceof defpackage.uu
            if (r0 == 0) goto L13
            r0 = r10
            uu r0 = (defpackage.uu) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            uu r0 = new uu
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.j
            ya r7 = r0.i
            gv0 r8 = r0.h
            tu r2 = r0.g
            defpackage.k2.B(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L52
        L35:
            r7 = move-exception
            goto L8c
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.j
            ya r7 = r0.i
            gv0 r8 = r0.h
            tu r2 = r0.g
            defpackage.k2.B(r10)     // Catch: java.lang.Throwable -> L35
            goto L67
        L4b:
            defpackage.k2.B(r10)
            ya r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L52:
            r0.g = r7     // Catch: java.lang.Throwable -> L35
            r0.h = r8     // Catch: java.lang.Throwable -> L35
            r0.i = r10     // Catch: java.lang.Throwable -> L35
            r0.j = r9     // Catch: java.lang.Throwable -> L35
            r0.l = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L63
            return r1
        L63:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L67:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L84
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.g = r2     // Catch: java.lang.Throwable -> L35
            r0.h = r8     // Catch: java.lang.Throwable -> L35
            r0.i = r7     // Catch: java.lang.Throwable -> L35
            r0.j = r9     // Catch: java.lang.Throwable -> L35
            r0.l = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.b(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L84:
            if (r9 == 0) goto L89
            r8.a(r3)
        L89:
            ie1 r7 = defpackage.ie1.a
            return r7
        L8c:
            throw r7     // Catch: java.lang.Throwable -> L8d
        L8d:
            r10 = move-exception
            if (r9 == 0) goto La6
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L97
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L97:
            if (r3 != 0) goto La3
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La3:
            r8.a(r3)
        La6:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi0.j(tu, ru0, boolean, il):java.lang.Object");
    }

    public static final void k(pl plVar) {
        r60 r60Var = (r60) plVar.c(d2.B);
        if (r60Var != null && !r60Var.b()) {
            throw r60Var.g();
        }
    }

    public static final boolean l(int i, int i2) {
        return i == i2;
    }

    public static final boolean m(int i, int i2) {
        return i == i2;
    }

    public static final boolean n(int i, int i2) {
        return i == i2;
    }

    public static String o(List list, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final long p(long j, boolean z, int i, float f2) {
        int iH = ((z || wk0.w(i, 2)) && rk.d(j)) ? rk.h(j) : Integer.MAX_VALUE;
        if (rk.j(j) != iH) {
            iH = vn0.n(eo0.b(f2), rk.j(j), iH);
        }
        int iG = rk.g(j);
        int iMin = Math.min(0, 262142);
        int iMin2 = iH == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(iH, 262142);
        int iJ = hm.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return hm.a(iMin, iMin2, Math.min(iJ, 0), iG != Integer.MAX_VALUE ? Math.min(iJ, iG) : Integer.MAX_VALUE);
    }

    public static final int q(int i, ma0 ma0Var, Object obj) {
        int iC;
        return (obj == null || ma0Var.d() == 0 || (i < ma0Var.d() && obj.equals(ma0Var.e(i))) || (iC = ma0Var.c(obj)) == -1) ? i : iC;
    }

    public static final pl r(pl plVar, pl plVar2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) plVar.s(bool, new dd(5))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) plVar2.s(bool, new dd(5))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return plVar.u(plVar2);
        }
        or orVar = or.d;
        pl plVar3 = (pl) plVar.s(orVar, new dd(3));
        Object objS = plVar2;
        if (zBooleanValue2) {
            objS = plVar2.s(orVar, new dd(4));
        }
        return plVar3.u((pl) objS);
    }

    public static float s(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return tq.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final r60 t(pl plVar) {
        r60 r60Var = (r60) plVar.c(d2.B);
        if (r60Var != null) {
            return r60Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + plVar).toString());
    }

    public static boolean u(CameraCharacteristics cameraCharacteristics) {
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            return false;
        }
        for (int i : iArr) {
            if (i == 18) {
                DynamicRangeProfiles dynamicRangeProfilesH = w0.h(cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES));
                return dynamicRangeProfilesH != null && dynamicRangeProfilesH.getSupportedProfiles().contains(2L);
            }
        }
        return false;
    }

    public static final to v(r60 r60Var, boolean z, w60 w60Var) {
        if (r60Var instanceof a70) {
            return ((a70) r60Var).R(z, w60Var);
        }
        return r60Var.p(w60Var.k(), z, new a3(1, w60Var, w60.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 3));
    }

    public static final boolean w(pl plVar) {
        r60 r60Var = (r60) plVar.c(d2.B);
        if (r60Var != null) {
            return r60Var.b();
        }
        return true;
    }

    public static final boolean x(int i, float f2, float f3, float f4) {
        if ((1 <= i && i < 7) || f3 >= 10.5f || f3 <= 0.01f) {
            return true;
        }
        if (f2 <= 0.0f || f2 >= 4.0f) {
            return f4 > 12.0f && f2 > 0.0f && f2 < f4 * 0.12f && i < 8;
        }
        return true;
    }

    public static g71 y(wl wlVar, pl plVar, CoroutineStart coroutineStart, gx gxVar, int i) {
        if ((i & 1) != 0) {
            plVar = or.d;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.d;
        }
        pl plVarR = r(wlVar.getCoroutineContext(), plVar, true);
        fn fnVar = mo.a;
        if (plVarR != fnVar && plVarR.c(d2.s) == null) {
            plVarR = plVarR.u(fnVar);
        }
        coroutineStart.getClass();
        g71 fb0Var = coroutineStart == CoroutineStart.e ? new fb0(plVarR, gxVar) : new g71(plVarR, true);
        fb0Var.h0(coroutineStart, fb0Var, gxVar);
        return fb0Var;
    }

    public static float z(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return tq.c(edgeEffect, f2, f3);
        }
        sq.a(edgeEffect, f2, f3);
        return f2;
    }
}
