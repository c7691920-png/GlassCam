package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class bs0 implements Iterator, e70 {
    public final kd1[] d;
    public int e;
    public boolean f = true;

    public bs0(jd1 jd1Var, kd1[] kd1VarArr) {
        this.d = kd1VarArr;
        kd1VarArr[0].a(jd1Var.d, Integer.bitCount(jd1Var.a) * 2, 0);
        this.e = 0;
        a();
    }

    public final void a() {
        int i = this.e;
        kd1[] kd1VarArr = this.d;
        kd1 kd1Var = kd1VarArr[i];
        if (kd1Var.f < kd1Var.e) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                kd1 kd1Var2 = kd1VarArr[i];
                int i2 = kd1Var2.f;
                Object[] objArr = kd1Var2.d;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    kd1Var2.f = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.e = iB;
                return;
            }
            if (i > 0) {
                kd1 kd1Var3 = kd1VarArr[i - 1];
                int i3 = kd1Var3.f;
                int length2 = kd1Var3.d.length;
                kd1Var3.f = i3 + 1;
            }
            kd1VarArr[i].a(jd1.e.d, 0, 0);
            i--;
        }
        this.f = false;
    }

    public final int b(int i) {
        kd1[] kd1VarArr = this.d;
        kd1 kd1Var = kd1VarArr[i];
        int i2 = kd1Var.f;
        if (i2 < kd1Var.e) {
            return i;
        }
        Object[] objArr = kd1Var.d;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        g60.t(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        jd1 jd1Var = (jd1) obj;
        if (i == 6) {
            kd1 kd1Var2 = kd1VarArr[i + 1];
            Object[] objArr2 = jd1Var.d;
            kd1Var2.a(objArr2, objArr2.length, 0);
        } else {
            kd1VarArr[i + 1].a(jd1Var.d, Integer.bitCount(jd1Var.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f) {
            throw new NoSuchElementException();
        }
        Object next = this.d[this.e].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
