package com.ellioxf.smoothcam.nativebridge;

import defpackage.es;
import defpackage.r;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static NativeBridge.ScStatus a(int i) {
        Object next;
        es esVar = NativeBridge.ScStatus.k;
        esVar.getClass();
        r rVar = new r(0, esVar);
        do {
            if (!rVar.hasNext()) {
                next = null;
                break;
            }
            next = rVar.next();
        } while (((NativeBridge.ScStatus) next).d != i);
        NativeBridge.ScStatus scStatus = (NativeBridge.ScStatus) next;
        return scStatus == null ? NativeBridge.ScStatus.UNKNOWN : scStatus;
    }
}
