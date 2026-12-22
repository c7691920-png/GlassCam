package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;

/* JADX INFO: loaded from: classes.dex */
public final class lb0 {
    public static Lifecycle$Event a(Lifecycle$State lifecycle$State) {
        g60.v(lifecycle$State, "state");
        int iOrdinal = lifecycle$State.ordinal();
        if (iOrdinal == 1) {
            return Lifecycle$Event.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return Lifecycle$Event.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Lifecycle$Event.ON_RESUME;
    }
}
