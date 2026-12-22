package androidx.compose.foundation.layout;

import defpackage.d2;
import defpackage.g60;
import defpackage.h9;
import defpackage.j9;
import defpackage.n;
import defpackage.pk0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final FillElement a;
    public static final FillElement b;
    public static final WrapContentElement c;
    public static final WrapContentElement d;
    public static final WrapContentElement e;
    public static final WrapContentElement f;

    static {
        Direction direction = Direction.e;
        a = new FillElement(direction, 1.0f);
        Direction direction2 = Direction.f;
        b = new FillElement(direction2, 1.0f);
        h9 h9Var = d2.q;
        c = new WrapContentElement(direction, false, new n(9, h9Var), h9Var);
        h9 h9Var2 = d2.p;
        d = new WrapContentElement(direction, false, new n(9, h9Var2), h9Var2);
        j9 j9Var = d2.i;
        e = new WrapContentElement(direction2, false, new n(8, j9Var), j9Var);
        j9 j9Var2 = d2.e;
        f = new WrapContentElement(direction2, false, new n(8, j9Var2), j9Var2);
    }

    public static pk0 a() {
        return b;
    }

    public static pk0 b(pk0 pk0Var) {
        return pk0Var.h(a);
    }

    public static final pk0 c(pk0 pk0Var, float f2) {
        return pk0Var.h(new SizeElement(Float.NaN, f2, Float.NaN, f2, true));
    }

    public static final pk0 d(pk0 pk0Var, float f2, float f3) {
        return pk0Var.h(new SizeElement(f2, f3, f2, f3, false));
    }

    public static pk0 e(pk0 pk0Var, float f2, float f3) {
        return pk0Var.h(new SizeElement(f2, f3, Float.NaN, Float.NaN, false));
    }

    public static final pk0 f(float f2) {
        return new SizeElement(f2, f2, f2, f2, true);
    }

    public static final pk0 g(pk0 pk0Var, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return pk0Var.h(new SizeElement(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2, true));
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
    public static pk0 h(pk0 pk0Var) {
        WrapContentElement wrapContentElement;
        j9 j9Var = d2.i;
        if (j9Var.equals(j9Var)) {
            wrapContentElement = e;
        } else {
            wrapContentElement = j9Var.equals(d2.e) ? f : new WrapContentElement(Direction.f, false, new n(8, j9Var), j9Var);
        }
        return pk0Var.h(wrapContentElement);
    }

    public static pk0 i(pk0 pk0Var) {
        WrapContentElement wrapContentElement;
        h9 h9Var = d2.q;
        if (g60.p(h9Var, h9Var)) {
            wrapContentElement = c;
        } else {
            wrapContentElement = g60.p(h9Var, d2.p) ? d : new WrapContentElement(Direction.e, false, new n(9, h9Var), h9Var);
        }
        return pk0Var.h(wrapContentElement);
    }
}
