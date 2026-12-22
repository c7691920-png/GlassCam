package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextPaint;
import android.util.SparseArray;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p7 {
    public static volatile p7 d;
    public static final Object e = new Object();
    public Object a;
    public Object b;
    public Object c;

    public /* synthetic */ p7(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public static p7 l(Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        p7 p7Var = new p7();
                        p7Var.c = context.getApplicationContext();
                        p7Var.b = new HashSet();
                        p7Var.a = new HashMap();
                        d = p7Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public void a(long j, List list, boolean z) {
        long[] jArr;
        boolean z2;
        long[] jArr2;
        boolean z3;
        int i;
        on0 on0Var;
        Object objB;
        vl0 vl0Var;
        Object obj;
        fa faVar = (fa) this.b;
        ql0 ql0Var = (ql0) this.c;
        int i2 = 0;
        ql0Var.e = 0;
        long[] jArr3 = ql0Var.a;
        char c = 7;
        if (jArr3 != a01.a) {
            j8.d0(jArr3);
            long[] jArr4 = ql0Var.a;
            int i3 = ql0Var.d;
            int i4 = i3 >> 3;
            long j2 = 255 << ((i3 & 7) << 3);
            jArr4[i4] = (jArr4[i4] & (~j2)) | j2;
        }
        j8.c0(ql0Var.c, 0, ql0Var.d);
        ql0Var.f = a01.c(ql0Var.d) - ql0Var.e;
        int size = list.size();
        boolean z4 = true;
        fa faVar2 = faVar;
        int i5 = 0;
        boolean z5 = true;
        while (i5 < size) {
            ok0 ok0Var = (ok0) list.get(i5);
            if (z5) {
                lm0 lm0Var = faVar2.a;
                int i6 = lm0Var.f;
                if (i6 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = lm0Var.d;
                int i7 = i2;
                while (true) {
                    obj = objArr[i7];
                    if (g60.p(((on0) obj).b, ok0Var)) {
                        break;
                    }
                    int i8 = i7 + 1;
                    if (i8 >= i6) {
                        obj = null;
                        break;
                    }
                    i7 = i8;
                }
                on0Var = (on0) obj;
                if (on0Var != null) {
                    on0Var.h = true;
                    on0Var.c.a(j);
                    Object objB2 = ql0Var.b(j);
                    vl0 vl0Var2 = objB2;
                    if (objB2 == null) {
                        vl0 vl0Var3 = new vl0();
                        ql0Var.d(j, vl0Var3);
                        vl0Var2 = vl0Var3;
                    }
                    vl0Var2.a(on0Var);
                } else {
                    z5 = false;
                    on0Var = new on0(ok0Var);
                    on0Var.c.a(j);
                    objB = ql0Var.b(j);
                    vl0Var = objB;
                    if (objB == null) {
                        vl0 vl0Var4 = new vl0();
                        ql0Var.d(j, vl0Var4);
                        vl0Var = vl0Var4;
                    }
                    vl0Var.a(on0Var);
                    faVar2.a.b(on0Var);
                }
            } else {
                on0Var = new on0(ok0Var);
                on0Var.c.a(j);
                objB = ql0Var.b(j);
                vl0Var = objB;
                if (objB == null) {
                    vl0 vl0Var5 = new vl0();
                    ql0Var.d(j, vl0Var5);
                    vl0Var = vl0Var5;
                }
                vl0Var.a(on0Var);
                faVar2.a.b(on0Var);
            }
            faVar2 = on0Var;
            i5++;
            i2 = 0;
        }
        if (!z) {
            return;
        }
        long[] jArr5 = ql0Var.b;
        Object[] objArr2 = ql0Var.c;
        long[] jArr6 = ql0Var.a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            long j3 = jArr6[i9];
            if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i9 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((j3 & 255) < 128) {
                        int i13 = (i9 << 3) + i12;
                        long j4 = jArr5[i13];
                        vl0 vl0Var6 = (vl0) objArr2[i13];
                        lm0 lm0Var2 = faVar.a;
                        int i14 = lm0Var2.f;
                        if (i14 > 0) {
                            Object[] objArr3 = lm0Var2.d;
                            int i15 = 0;
                            while (true) {
                                ((on0) objArr3[i15]).i(j4, vl0Var6);
                                jArr2 = jArr5;
                                z3 = true;
                                int i16 = i15 + 1;
                                if (i16 >= i14) {
                                    break;
                                }
                                i15 = i16;
                                jArr5 = jArr2;
                            }
                        } else {
                            jArr2 = jArr5;
                            z3 = true;
                        }
                        i = 8;
                    } else {
                        jArr2 = jArr5;
                        z3 = z4;
                        i = i10;
                    }
                    j3 >>= i;
                    i12++;
                    z4 = z3;
                    i10 = i;
                    jArr5 = jArr2;
                }
                jArr = jArr5;
                z2 = z4;
                if (i11 != i10) {
                    return;
                }
            } else {
                jArr = jArr5;
                z2 = z4;
            }
            if (i9 == length) {
                return;
            }
            i9++;
            z4 = z2;
            jArr5 = jArr;
            c = 7;
        }
    }

    public void b() {
        ((ArrayList) this.b).clear();
        this.c = (l80) this.a;
        ((l80) this.a).K();
    }

    public void c(Bundle bundle) {
        HashSet hashSet;
        String string = ((Context) this.c).getString(2131296256);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = (HashSet) this.b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b50.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    e((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new ei(e2);
            }
        }
    }

    public boolean d(uv uvVar, boolean z) {
        boolean z2;
        boolean z3;
        fa faVar = (fa) this.b;
        if (!faVar.a((ee0) uvVar.b, (a80) this.a, uvVar, z)) {
            return false;
        }
        lm0 lm0Var = faVar.a;
        int i = lm0Var.f;
        if (i > 0) {
            Object[] objArr = lm0Var.d;
            int i2 = 0;
            z2 = false;
            do {
                z2 = ((on0) objArr[i2]).h(uvVar, z) || z2;
                i2++;
            } while (i2 < i);
        } else {
            z2 = false;
        }
        int i3 = lm0Var.f;
        if (i3 > 0) {
            Object[] objArr2 = lm0Var.d;
            int i4 = 0;
            z3 = false;
            do {
                z3 = ((on0) objArr2[i4]).g(uvVar) || z3;
                i4++;
            } while (i4 < i3);
        } else {
            z3 = false;
        }
        faVar.c(uvVar);
        return z3 || z2;
    }

    public Object e(Class cls, HashSet hashSet) {
        Object objB;
        if (eo0.i()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = (HashMap) this.a;
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b50 b50Var = (b50) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = b50Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            e(cls2, hashSet);
                        }
                    }
                }
                objB = b50Var.b((Context) this.c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new ei(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public void f(Object obj) {
        ((ArrayList) this.b).add(this.c);
        this.c = obj;
    }

    public Object g() {
        long id = Thread.currentThread().getId();
        if (id == u1.a) {
            return this.c;
        }
        bc1 bc1Var = (bc1) ((AtomicReference) this.a).get();
        int iA = bc1Var.a(id);
        if (iA >= 0) {
            return bc1Var.c[iA];
        }
        return null;
    }

    public rd h() {
        return ((yd) this.c).d.c;
    }

    public Object i() {
        return this.c;
    }

    public rn j() {
        return ((yd) this.c).d.a;
    }

    public d30 k() {
        return (d30) this.b;
    }

    public LayoutDirection m() {
        return ((yd) this.c).d.b;
    }

    public long n() {
        return ((yd) this.c).d.d;
    }

    public boolean o(CharSequence charSequence, int i, int i2, ud1 ud1Var) {
        if ((ud1Var.c & 3) == 0) {
            wm wmVar = (wm) this.c;
            gk0 gk0VarC = ud1Var.c();
            int iA = gk0VarC.a(8);
            if (iA != 0) {
                gk0VarC.b.getShort(iA + gk0VarC.a);
            }
            wmVar.getClass();
            ThreadLocal threadLocal = wm.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = wmVar.a;
            String string = sb.toString();
            int i3 = dr0.a;
            boolean zA = cr0.a(textPaint, string);
            int i4 = ud1Var.c & 4;
            ud1Var.c = zA ? i4 | 2 : i4 | 1;
        }
        return (ud1Var.c & 3) == 2;
    }

    public boolean p() {
        p7 p7Var;
        return ((xd1) this.a).d != this.c || ((p7Var = (p7) this.b) != null && p7Var.p());
    }

    public void q() {
        AndroidComposeView androidComposeView = ((l80) this.a).l;
        if (androidComposeView != null) {
            androidComposeView.v();
        }
    }

    public Object r(CharSequence charSequence, int i, int i2, int i3, boolean z, ir irVar) {
        int i4;
        char c;
        kr krVar = new kr((ik0) ((mw) this.b).g);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        boolean zB = true;
        int i5 = 0;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zB) {
                    SparseArray sparseArray = ((ik0) krVar.f).a;
                    ik0 ik0Var = sparseArray == null ? null : (ik0) sparseArray.get(iCodePointAt);
                    if (krVar.b == 2) {
                        if (ik0Var != null) {
                            krVar.f = ik0Var;
                            krVar.d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                krVar.d();
                            } else if (iCodePointAt != 65039) {
                                ik0 ik0Var2 = (ik0) krVar.f;
                                if (ik0Var2.b != null) {
                                    if (krVar.d != 1) {
                                        krVar.g = ik0Var2;
                                        krVar.d();
                                    } else if (krVar.e()) {
                                        krVar.g = (ik0) krVar.f;
                                        krVar.d();
                                    } else {
                                        krVar.d();
                                    }
                                    c = 3;
                                } else {
                                    krVar.d();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (ik0Var == null) {
                        krVar.d();
                        c = 1;
                    } else {
                        krVar.b = 2;
                        krVar.f = ik0Var;
                        krVar.d = 1;
                        c = 2;
                    }
                    krVar.c = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && o(charSequence, i4, iCharCount, ((ik0) krVar.g).b)) {
                            break;
                        }
                        zB = irVar.b(charSequence, i4, iCharCount, ((ik0) krVar.g).b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (krVar.b == 2 && ((ik0) krVar.f).b != null && ((krVar.d > 1 || krVar.e()) && i5 < i3 && zB && (z || !o(charSequence, i4, iCharCount, ((ik0) krVar.f).b)))) {
            irVar.b(charSequence, i4, iCharCount, ((ik0) krVar.f).b);
        }
        return irVar.a();
    }

    public void s(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == u1.a) {
            this.c = obj;
            return;
        }
        synchronized (this.b) {
            bc1 bc1Var = (bc1) ((AtomicReference) this.a).get();
            int iA = bc1Var.a(id);
            if (iA < 0) {
                ((AtomicReference) this.a).set(bc1Var.b(id, obj));
            } else {
                bc1Var.c[iA] = obj;
            }
        }
    }

    public void t(rd rdVar) {
        ((yd) this.c).d.c = rdVar;
    }

    public void u(rn rnVar) {
        ((yd) this.c).d.a = rnVar;
    }

    public void v(d30 d30Var) {
        this.b = d30Var;
    }

    public void w(LayoutDirection layoutDirection) {
        ((yd) this.c).d.b = layoutDirection;
    }

    public void x(long j) {
        ((yd) this.c).d.d = j;
    }

    public void y() {
        jz0 jz0Var = (jz0) this.a;
        LinkedHashMap linkedHashMap = jz0Var.c;
        String str = (String) this.b;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((s70) this.c);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        jz0Var.c.put(str, list);
    }

    public void z() {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty()) {
            k2.A("empty stack");
            throw null;
        }
        this.c = arrayList.remove(arrayList.size() - 1);
    }

    public p7(int i) {
        switch (i) {
            case 9:
                this.a = new AtomicReference(g60.m);
                this.b = new Object();
                break;
            case 10:
            default:
                this.c = new it0(18);
                break;
            case 11:
                this.a = new WeakHashMap();
                this.b = new WeakHashMap();
                this.c = new WeakHashMap();
                break;
        }
    }

    public p7(xd1 xd1Var, p7 p7Var) {
        this.a = xd1Var;
        this.b = p7Var;
        this.c = xd1Var.d;
    }

    public p7(l80 l80Var) {
        this.a = l80Var;
        this.b = new ArrayList();
        this.c = l80Var;
    }
}
