package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xr0 extends AbstractMap implements Map, h70 {
    public w4 d = new w4(24, false);
    public jd1 e;
    public Object f;
    public int g;
    public int h;
    public yr0 i;

    public xr0(yr0 yr0Var) {
        this.e = yr0Var.d;
        this.h = yr0Var.e;
        this.i = yr0Var;
    }

    public final yr0 a() {
        jd1 jd1Var = this.e;
        yr0 yr0Var = this.i;
        if (jd1Var != yr0Var.d) {
            this.d = new w4(24, false);
            yr0Var = new yr0(this.e, this.h);
        }
        this.i = yr0Var;
        return yr0Var;
    }

    public final boolean b(Object obj) {
        return this.e.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.e.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.e = jd1.e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof bv0) {
            return b((bv0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ue1) {
            return super.containsValue((ue1) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.f = null;
        jd1 jd1VarN = this.e.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (jd1VarN == null) {
            jd1VarN = jd1.e;
        }
        this.e = jd1VarN;
        return this.f;
    }

    public final void e(int i) {
        this.h = i;
        this.g++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new ds0(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof bv0) {
            return (ue1) c((bv0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof bv0) ? obj2 : (ue1) super.getOrDefault((bv0) obj, (ue1) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new ds0(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f = null;
        this.e = this.e.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        as0 as0VarA = null;
        as0 as0Var = map instanceof as0 ? (as0) map : null;
        if (as0Var == null) {
            xr0 xr0Var = map instanceof xr0 ? (xr0) map : null;
            if (xr0Var != null) {
                as0VarA = xr0Var.a();
            }
        } else {
            as0VarA = as0Var;
        }
        if (as0VarA == null) {
            super.putAll(map);
            return;
        }
        qn qnVar = new qn();
        qnVar.a = 0;
        int i = this.h;
        jd1 jd1Var = this.e;
        jd1 jd1Var2 = as0VarA.d;
        g60.t(jd1Var2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.e = jd1Var.m(jd1Var2, 0, qnVar, this);
        int i2 = (as0VarA.e + i) - qnVar.a;
        if (i != i2) {
            e(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.h;
        jd1 jd1VarO = this.e.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (jd1VarO == null) {
            jd1VarO = jd1.e;
        }
        this.e = jd1VarO;
        return i != this.h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new gs0(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof bv0) {
            return (ue1) d((bv0) obj);
        }
        return null;
    }
}
