package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class hl0 {
    public static final long a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
        }
        if (i2 >= 0) {
            long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
            int i3 = ob1.c;
            return j;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }

    public static final int d(int i, List list) {
        byte b;
        int i2 = ((hr0) lg.m0(list)).c;
        if (i > ((hr0) lg.m0(list)).c) {
            throw new IllegalArgumentException(z1.n("Index ", i, " should be less or equal than last line's end ", i2).toString());
        }
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            hr0 hr0Var = (hr0) list.get(i4);
            if (hr0Var.b > i) {
                b = 1;
            } else {
                b = hr0Var.c <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i3 = i4 + 1;
            } else {
                if (b <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int e(int i, List list) {
        byte b;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            hr0 hr0Var = (hr0) list.get(i3);
            if (hr0Var.d > i) {
                b = 1;
            } else {
                b = hr0Var.e <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final String f(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final int g(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final void h(z11 z11Var) {
        g60.U(z11Var).B();
    }

    public static List i(h51 h51Var, int i, h51 h51Var2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean zB;
        int i2;
        int iQ = h51Var.q(i);
        int i3 = i + iQ;
        int iF = h51Var.f(h51Var.p(i), h51Var.b);
        int iF2 = h51Var.f(h51Var.p(i3), h51Var.b);
        int i4 = iF2 - iF;
        boolean z4 = i >= 0 && (h51Var.b[(h51Var.p(i) * 5) + 1] & 201326592) != 0;
        h51Var2.r(iQ);
        h51Var2.s(i4, h51Var2.t);
        if (h51Var.g < i3) {
            h51Var.u(i3);
        }
        if (h51Var.k < iF2) {
            h51Var.v(iF2, i3);
        }
        int[] iArr = h51Var2.b;
        int i5 = h51Var2.t;
        int i6 = i5 * 5;
        j8.X(i6, i * 5, i3 * 5, h51Var.b, iArr);
        Object[] objArr = h51Var2.c;
        int i7 = h51Var2.i;
        j8.Y(h51Var.c, objArr, i7, iF, iF2);
        int i8 = h51Var2.v;
        iArr[i6 + 2] = i8;
        int i9 = i5 - i;
        int i10 = i5 + iQ;
        int iF3 = i7 - h51Var2.f(i5, iArr);
        int i11 = h51Var2.m;
        int i12 = h51Var2.l;
        int length = objArr.length;
        boolean z5 = z4;
        int i13 = i11;
        int i14 = i5;
        while (i14 < i10) {
            if (i14 != i5) {
                int i15 = (i14 * 5) + 2;
                iArr[i15] = iArr[i15] + i9;
            }
            int i16 = i10;
            iArr[(i14 * 5) + 4] = h51.h(h51Var2.f(i14, iArr) + iF3, i13 < i14 ? 0 : h51Var2.k, i12, length);
            if (i14 == i13) {
                i13++;
            }
            i14++;
            i5 = i5;
            i10 = i16;
        }
        int i17 = i5;
        int i18 = i10;
        h51Var2.m = i13;
        int iJ = wk0.j(h51Var.d, i, h51Var.n());
        int iJ2 = wk0.j(h51Var.d, i3, h51Var.n());
        if (iJ < iJ2) {
            ArrayList arrayList = h51Var.d;
            ArrayList arrayList2 = new ArrayList(iJ2 - iJ);
            for (int i19 = iJ; i19 < iJ2; i19++) {
                j2 j2Var = (j2) arrayList.get(i19);
                j2Var.a += i9;
                arrayList2.add(j2Var);
            }
            h51Var2.d.addAll(wk0.j(h51Var2.d, h51Var2.t, h51Var2.n()), arrayList2);
            arrayList.subList(iJ, iJ2).clear();
            list = arrayList2;
        } else {
            list = qr.d;
        }
        if (!list.isEmpty()) {
            HashMap map = h51Var.e;
            HashMap map2 = h51Var2.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i20 = 0; i20 < size; i20++) {
                }
            }
        }
        int i21 = h51Var2.v;
        h51Var2.G(i8);
        int iX = h51Var.x(i, h51Var.b);
        if (!z3) {
            i2 = 1;
            zB = false;
        } else if (z) {
            boolean z6 = iX >= 0;
            if (z6) {
                h51Var.H();
                h51Var.a(iX - h51Var.t);
                h51Var.H();
            }
            h51Var.a(i - h51Var.t);
            boolean zA = h51Var.A();
            if (z6) {
                h51Var.D();
                h51Var.i();
                h51Var.D();
                h51Var.i();
            }
            zB = zA;
            i2 = 1;
        } else {
            zB = h51Var.B(i, iQ);
            i2 = 1;
            h51Var.C(iF, i4, i - 1);
        }
        if (zB) {
            hm.v("Unexpectedly removed anchors");
            throw null;
        }
        h51Var2.o += wk0.i(i17, iArr) ? i2 : wk0.k(i17, iArr);
        if (z2) {
            h51Var2.t = i18;
            h51Var2.i = i7 + i4;
        }
        if (z5) {
            h51Var2.L(i8);
        }
        return list;
    }

    public static final pk0 j(pk0 pk0Var) {
        return f60.m(pk0Var, new h1(3, 2));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v0 ??, still in use, count: 1, list:
          (r9v0 ?? I:java.lang.Object) from 0x0049: INVOKE (r13v0 ?? I:sj), (r9v0 ?? I:java.lang.Object) VIRTUAL call: sj.d0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final java.lang.Object k(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v0 ??, still in use, count: 1, list:
          (r9v0 ?? I:java.lang.Object) from 0x0049: INVOKE (r13v0 ?? I:sj), (r9v0 ?? I:java.lang.Object) VIRTUAL call: sj.d0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public static final pk0 l(pk0 pk0Var) {
        return f60.m(pk0Var, new h1(3, 3));
    }

    public static final er0 m(Object obj, Object obj2) {
        return new er0(obj, obj2);
    }

    public static final void n() {
        throw new UnsupportedOperationException();
    }
}
