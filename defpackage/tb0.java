package defpackage;

import android.os.Looper;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class tb0 {
    public final boolean a;
    public yt b;
    public Lifecycle$State c;
    public final WeakReference d;
    public int e;
    public boolean f;
    public boolean g;
    public final ArrayList h;
    public final p71 i;

    public tb0(rb0 rb0Var) {
        new AtomicReference(null);
        this.a = true;
        this.b = new yt();
        Lifecycle$State lifecycle$State = Lifecycle$State.e;
        this.c = lifecycle$State;
        this.h = new ArrayList();
        this.d = new WeakReference(rb0Var);
        this.i = od1.n(lifecycle$State);
    }

    public final void a(qb0 qb0Var) {
        pb0 enVar;
        rb0 rb0Var;
        ArrayList arrayList = this.h;
        int i = 0;
        g60.v(qb0Var, "observer");
        c("addObserver");
        Lifecycle$State lifecycle$State = this.c;
        Lifecycle$State lifecycle$State2 = Lifecycle$State.d;
        if (lifecycle$State != lifecycle$State2) {
            lifecycle$State2 = Lifecycle$State.e;
        }
        sb0 sb0Var = new sb0();
        HashMap map = ub0.a;
        boolean z = qb0Var instanceof pb0;
        boolean z2 = qb0Var instanceof cn;
        Object obj = null;
        if (z && z2) {
            enVar = new en((cn) qb0Var, (pb0) qb0Var);
        } else if (z2) {
            enVar = new en((cn) qb0Var, (pb0) null);
        } else if (z) {
            enVar = (pb0) qb0Var;
        } else {
            Class<?> cls = qb0Var.getClass();
            if (ub0.c(cls) == 2) {
                Object obj2 = ub0.b.get(cls);
                g60.s(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    ub0.a((Constructor) list.get(0), qb0Var);
                    throw null;
                }
                int size = list.size();
                q20[] q20VarArr = new q20[size];
                if (size > 0) {
                    ub0.a((Constructor) list.get(0), qb0Var);
                    throw null;
                }
                enVar = new tj(i, q20VarArr);
            } else {
                enVar = new en(qb0Var);
            }
        }
        sb0Var.b = enVar;
        sb0Var.a = lifecycle$State2;
        yt ytVar = this.b;
        zy0 zy0VarA = ytVar.a(qb0Var);
        if (zy0VarA != null) {
            obj = zy0VarA.e;
        } else {
            HashMap map2 = ytVar.h;
            zy0 zy0Var = new zy0(qb0Var, sb0Var);
            ytVar.g++;
            zy0 zy0Var2 = ytVar.e;
            if (zy0Var2 == null) {
                ytVar.d = zy0Var;
                ytVar.e = zy0Var;
            } else {
                zy0Var2.f = zy0Var;
                zy0Var.g = zy0Var2;
                ytVar.e = zy0Var;
            }
            map2.put(qb0Var, zy0Var);
        }
        if (((sb0) obj) == null && (rb0Var = (rb0) this.d.get()) != null) {
            i = (this.e != 0 || this.f) ? 1 : 0;
            Lifecycle$State lifecycle$StateB = b(qb0Var);
            this.e++;
            while (sb0Var.a.compareTo(lifecycle$StateB) < 0 && this.b.h.containsKey(qb0Var)) {
                arrayList.add(sb0Var.a);
                lb0 lb0Var = Lifecycle$Event.Companion;
                Lifecycle$State lifecycle$State3 = sb0Var.a;
                lb0Var.getClass();
                Lifecycle$Event lifecycle$EventA = lb0.a(lifecycle$State3);
                if (lifecycle$EventA == null) {
                    throw new IllegalStateException("no event up from " + sb0Var.a);
                }
                sb0Var.a(rb0Var, lifecycle$EventA);
                arrayList.remove(arrayList.size() - 1);
                lifecycle$StateB = b(qb0Var);
            }
            if (i == 0) {
                g();
            }
            this.e--;
        }
    }

    public final Lifecycle$State b(qb0 qb0Var) {
        sb0 sb0Var;
        HashMap map = this.b.h;
        zy0 zy0Var = map.containsKey(qb0Var) ? ((zy0) map.get(qb0Var)).g : null;
        Lifecycle$State lifecycle$State = (zy0Var == null || (sb0Var = (sb0) zy0Var.e) == null) ? null : sb0Var.a;
        ArrayList arrayList = this.h;
        Lifecycle$State lifecycle$State2 = arrayList.isEmpty() ? null : (Lifecycle$State) r71.c(1, arrayList);
        Lifecycle$State lifecycle$State3 = this.c;
        g60.v(lifecycle$State3, "state1");
        if (lifecycle$State == null || lifecycle$State.compareTo(lifecycle$State3) >= 0) {
            lifecycle$State = lifecycle$State3;
        }
        return (lifecycle$State2 == null || lifecycle$State2.compareTo(lifecycle$State) >= 0) ? lifecycle$State : lifecycle$State2;
    }

    public final void c(String str) {
        s7 s7Var;
        if (this.a) {
            if (s7.b != null) {
                s7Var = s7.b;
            } else {
                synchronized (s7.class) {
                    try {
                        if (s7.b == null) {
                            s7.b = new s7(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                s7Var = s7.b;
            }
            ((s7) s7Var.a).getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    public final void d(Lifecycle$Event lifecycle$Event) {
        g60.v(lifecycle$Event, "event");
        c("handleLifecycleEvent");
        e(lifecycle$Event.a());
    }

    public final void e(Lifecycle$State lifecycle$State) {
        Lifecycle$State lifecycle$State2 = this.c;
        if (lifecycle$State2 == lifecycle$State) {
            return;
        }
        Lifecycle$State lifecycle$State3 = Lifecycle$State.e;
        Lifecycle$State lifecycle$State4 = Lifecycle$State.d;
        if (lifecycle$State2 == lifecycle$State3 && lifecycle$State == lifecycle$State4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + lifecycle$State + ", but was " + this.c + " in component " + this.d.get()).toString());
        }
        this.c = lifecycle$State;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        g();
        this.f = false;
        if (this.c == lifecycle$State4) {
            this.b = new yt();
        }
    }

    public final void f(qb0 qb0Var) {
        g60.v(qb0Var, "observer");
        c("removeObserver");
        this.b.b(qb0Var);
    }

    public final void g() {
        Lifecycle$Event lifecycle$Event;
        rb0 rb0Var = (rb0) this.d.get();
        if (rb0Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            yt ytVar = this.b;
            if (ytVar.g != 0) {
                zy0 zy0Var = ytVar.d;
                g60.s(zy0Var);
                Lifecycle$State lifecycle$State = ((sb0) zy0Var.e).a;
                zy0 zy0Var2 = this.b.e;
                g60.s(zy0Var2);
                Lifecycle$State lifecycle$State2 = ((sb0) zy0Var2.e).a;
                if (lifecycle$State == lifecycle$State2 && this.c == lifecycle$State2) {
                    break;
                }
                this.g = false;
                Lifecycle$State lifecycle$State3 = this.c;
                zy0 zy0Var3 = this.b.d;
                g60.s(zy0Var3);
                if (lifecycle$State3.compareTo(((sb0) zy0Var3.e).a) < 0) {
                    yt ytVar2 = this.b;
                    yy0 yy0Var = new yy0(ytVar2.e, ytVar2.d, 1);
                    ytVar2.f.put(yy0Var, Boolean.FALSE);
                    while (yy0Var.hasNext() && !this.g) {
                        Map.Entry entry = (Map.Entry) yy0Var.next();
                        g60.u(entry, "next()");
                        qb0 qb0Var = (qb0) entry.getKey();
                        sb0 sb0Var = (sb0) entry.getValue();
                        while (sb0Var.a.compareTo(this.c) > 0 && !this.g && this.b.h.containsKey(qb0Var)) {
                            lb0 lb0Var = Lifecycle$Event.Companion;
                            Lifecycle$State lifecycle$State4 = sb0Var.a;
                            lb0Var.getClass();
                            g60.v(lifecycle$State4, "state");
                            int iOrdinal = lifecycle$State4.ordinal();
                            if (iOrdinal == 2) {
                                lifecycle$Event = Lifecycle$Event.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                lifecycle$Event = iOrdinal != 4 ? null : Lifecycle$Event.ON_PAUSE;
                            } else {
                                lifecycle$Event = Lifecycle$Event.ON_STOP;
                            }
                            if (lifecycle$Event == null) {
                                throw new IllegalStateException("no event down from " + sb0Var.a);
                            }
                            this.h.add(lifecycle$Event.a());
                            sb0Var.a(rb0Var, lifecycle$Event);
                            ArrayList arrayList = this.h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                zy0 zy0Var4 = this.b.e;
                if (!this.g && zy0Var4 != null && this.c.compareTo(((sb0) zy0Var4.e).a) > 0) {
                    yt ytVar3 = this.b;
                    ytVar3.getClass();
                    az0 az0Var = new az0(ytVar3);
                    ytVar3.f.put(az0Var, Boolean.FALSE);
                    while (az0Var.hasNext() && !this.g) {
                        Map.Entry entry2 = (Map.Entry) az0Var.next();
                        qb0 qb0Var2 = (qb0) entry2.getKey();
                        sb0 sb0Var2 = (sb0) entry2.getValue();
                        while (sb0Var2.a.compareTo(this.c) < 0 && !this.g && this.b.h.containsKey(qb0Var2)) {
                            this.h.add(sb0Var2.a);
                            lb0 lb0Var2 = Lifecycle$Event.Companion;
                            Lifecycle$State lifecycle$State5 = sb0Var2.a;
                            lb0Var2.getClass();
                            Lifecycle$Event lifecycle$EventA = lb0.a(lifecycle$State5);
                            if (lifecycle$EventA == null) {
                                throw new IllegalStateException("no event up from " + sb0Var2.a);
                            }
                            sb0Var2.a(rb0Var, lifecycle$EventA);
                            ArrayList arrayList2 = this.h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.g = false;
        Object obj = this.c;
        p71 p71Var = this.i;
        p71Var.getClass();
        if (obj == null) {
            obj = wi0.f;
        }
        p71Var.j(null, obj);
    }
}
