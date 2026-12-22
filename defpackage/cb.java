package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class cb {
    public static final ye a = new ye(-1, null, null, 0);
    public static final int b = en0.D(32, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = en0.D(10000, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final jr d = new jr("BUFFERED", 1);
    public static final jr e = new jr("SHOULD_BUFFER", 1);
    public static final jr f = new jr("S_RESUMING_BY_RCV", 1);
    public static final jr g = new jr("RESUMING_BY_EB", 1);
    public static final jr h = new jr("POISONED", 1);
    public static final jr i = new jr("DONE_RCV", 1);
    public static final jr j = new jr("INTERRUPTED_SEND", 1);
    public static final jr k = new jr("INTERRUPTED_RCV", 1);
    public static final jr l = new jr("CHANNEL_CLOSED", 1);
    public static final jr m = new jr("SUSPEND", 1);
    public static final jr n = new jr("SUSPEND_NO_WAITER", 1);
    public static final jr o = new jr("FAILED", 1);
    public static final jr p = new jr("NO_RECEIVE_RESULT", 1);
    public static final jr q = new jr("CLOSE_HANDLER_CLOSED", 1);
    public static final jr r = new jr("CLOSE_HANDLER_INVOKED", 1);
    public static final jr s = new jr("NO_CLOSE_CAUSE", 1);

    public static final boolean a(nd ndVar, Object obj, hx hxVar) {
        jr jrVarY = ndVar.y(obj, hxVar);
        if (jrVarY == null) {
            return false;
        }
        ndVar.B(jrVarY);
        return true;
    }
}
