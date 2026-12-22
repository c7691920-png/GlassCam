package kotlinx.coroutines.internal;

import defpackage.ti0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface MainDispatcherFactory {
    ti0 createDispatcher(List list);

    int getLoadPriority();

    String hintOnError();
}
