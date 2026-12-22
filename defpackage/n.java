package defpackage;

import androidx.compose.runtime.Recomposer$State;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i, Object obj) {
        super(2);
        this.e = i;
        this.f = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [hx, java.lang.Object, s70] */
    /* JADX WARN: Type inference failed for: r0v49, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r3v6, types: [gx, s70] */
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        iz0 iz0Var;
        int i;
        int i2;
        Collection collectionN0;
        long j = -9187201950435737472L;
        char c = 7;
        nd ndVarT = null;
        switch (this.e) {
            case 0:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    ((AbstractComposeView) this.f).a(sjVar, 0);
                }
                return ie1.a;
            case 1:
                pk0 pk0Var = (pk0) obj;
                pk0 pk0VarY = (nk0) obj2;
                if (pk0VarY instanceof mj) {
                    ?? r0 = ((mj) pk0VarY).l;
                    od1.u(3, r0);
                    mk0 mk0Var = mk0.a;
                    sj sjVar2 = (sj) this.f;
                    pk0VarY = f60.y(sjVar2, (pk0) r0.e(mk0Var, sjVar2, 0));
                }
                return pk0Var.h(pk0VarY);
            case 2:
                dz0 dz0Var = (dz0) obj;
                List list = (List) ((s70) this.f).f(dz0Var, obj2);
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj3 = list.get(i3);
                    if (obj3 != null && (iz0Var = dz0Var.e) != null && !iz0Var.d(obj3)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                rd rdVar = (rd) obj;
                d30 d30Var = (d30) obj2;
                un0 un0Var = (un0) this.f;
                if (un0Var.o.E()) {
                    xq0 snapshotObserver = o80.a(un0Var.o).getSnapshotObserver();
                    gx0 gx0Var = un0.H;
                    snapshotObserver.a(un0Var, ra0.i, new u8(un0Var, rdVar, d30Var, 5));
                    un0Var.F = false;
                } else {
                    un0Var.F = true;
                }
                return ie1.a;
            case 4:
                Set set = (Set) obj;
                ov0 ov0Var = (ov0) this.f;
                synchronized (ov0Var.b) {
                    try {
                        if (((Recomposer$State) ov0Var.r.getValue()).compareTo(Recomposer$State.h) >= 0) {
                            em0 em0Var = ov0Var.g;
                            if (set instanceof d01) {
                                em0 em0Var2 = ((d01) set).d;
                                Object[] objArr = em0Var2.b;
                                long[] jArr = em0Var2.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j2 = jArr[i4];
                                        if ((((~j2) << c) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                                            for (int i6 = 0; i6 < i5; i6++) {
                                                if ((j2 & 255) < 128) {
                                                    Object obj4 = objArr[(i4 << 3) + i6];
                                                    if (!(obj4 instanceof v71) || ((v71) obj4).e(1)) {
                                                        em0Var.a(obj4);
                                                    }
                                                }
                                                j2 >>= 8;
                                            }
                                            i = 1;
                                            if (i5 == 8) {
                                            }
                                        } else {
                                            i = 1;
                                        }
                                        if (i4 != length) {
                                            i4 += i;
                                            c = 7;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set) {
                                    if (!(obj5 instanceof v71) || ((v71) obj5).e(1)) {
                                        em0Var.a(obj5);
                                    }
                                }
                            }
                            ndVarT = ov0Var.t();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (ndVarT != null) {
                    ((pd) ndVarT).o(ie1.a);
                }
                return ie1.a;
            case 5:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                g11 g11Var = (g11) this.f;
                yi0.y(g11Var.m0(), null, null, new e11(g11Var, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 6:
                Set set2 = (Set) obj;
                if (set2 instanceof d01) {
                    em0 em0Var3 = ((d01) set2).d;
                    Object[] objArr2 = em0Var3.b;
                    long[] jArr2 = em0Var3.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j3 = jArr2[i7];
                            if ((((~j3) << 7) & j3 & j) != j) {
                                int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                int i9 = 0;
                                while (true) {
                                    if (i9 < i8) {
                                        if ((j3 & 255) < 128) {
                                            Object obj6 = objArr2[(i7 << 3) + i9];
                                            if (!(obj6 instanceof v71) || ((v71) obj6).e(4)) {
                                            }
                                        }
                                        j3 >>= 8;
                                        i9++;
                                    } else {
                                        i2 = 1;
                                        if (i8 == 8) {
                                        }
                                    }
                                }
                            } else {
                                i2 = 1;
                            }
                            if (i7 != length2) {
                                i7 += i2;
                                j = -9187201950435737472L;
                            }
                        }
                        ((ab) this.f).n(set2);
                    }
                } else {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj7 : set3) {
                            if (!(obj7 instanceof v71) || ((v71) obj7).e(4)) {
                                ((ab) this.f).n(set2);
                            }
                        }
                    }
                }
                return ie1.a;
            case 7:
                Collection collection = (Set) obj;
                while (true) {
                    p61 p61Var = (p61) this.f;
                    AtomicReference atomicReference = p61Var.b;
                    Object obj8 = atomicReference.get();
                    if (obj8 == null) {
                        collectionN0 = collection;
                    } else if (obj8 instanceof Set) {
                        collectionN0 = mg.a0(obj8, collection);
                    } else {
                        if (!(obj8 instanceof List)) {
                            hm.w("Unexpected notification");
                            throw null;
                        }
                        collectionN0 = lg.n0((Collection) obj8, od1.L(collection));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj8, collectionN0)) {
                            if (p61.a(p61Var)) {
                                p61Var.a.g(new b(20, p61Var));
                            }
                            return ie1.a;
                        }
                    } while (atomicReference.get() == obj8);
                }
                break;
            case 8:
                return new s50(((j9) this.f).a(0L, ((z50) obj).a, (LayoutDirection) obj2));
            default:
                return new s50(vi1.d(((h9) this.f).a(0, (int) (((z50) obj).a >> 32), (LayoutDirection) obj2), 0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n(gx gxVar) {
        super(2);
        this.e = 2;
        this.f = (s70) gxVar;
    }
}
