package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;

/* JADX INFO: loaded from: classes.dex */
public final class sb0 {
    public Lifecycle$State a;
    public pb0 b;

    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        Lifecycle$State lifecycle$StateA = lifecycle$Event.a();
        Lifecycle$State lifecycle$State = this.a;
        g60.v(lifecycle$State, "state1");
        if (lifecycle$StateA.compareTo(lifecycle$State) < 0) {
            lifecycle$State = lifecycle$StateA;
        }
        this.a = lifecycle$State;
        this.b.a(rb0Var, lifecycle$Event);
        this.a = lifecycle$StateA;
    }
}
