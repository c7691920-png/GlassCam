package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hi implements qz0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hi(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.qz0
    public final Bundle a() {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                int i = ComponentActivity.u;
                Bundle bundle = new Bundle();
                ni niVar = ((ComponentActivity) obj).k;
                niVar.getClass();
                LinkedHashMap linkedHashMap = niVar.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(niVar.c));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(niVar.f));
                return bundle;
            default:
                Map mapB = ((jz0) obj).b();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : ((LinkedHashMap) mapB).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
        }
    }
}
