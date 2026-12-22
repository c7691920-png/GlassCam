package kotlinx.coroutines.flow;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SharingCommand {
    public static final SharingCommand d;
    public static final SharingCommand e;
    public static final SharingCommand f;
    public static final /* synthetic */ SharingCommand[] g;

    static {
        SharingCommand sharingCommand = new SharingCommand("START", 0);
        d = sharingCommand;
        SharingCommand sharingCommand2 = new SharingCommand("STOP", 1);
        e = sharingCommand2;
        SharingCommand sharingCommand3 = new SharingCommand("STOP_AND_RESET_REPLAY_CACHE", 2);
        f = sharingCommand3;
        g = new SharingCommand[]{sharingCommand, sharingCommand2, sharingCommand3};
    }

    public static SharingCommand valueOf(String str) {
        return (SharingCommand) Enum.valueOf(SharingCommand.class, str);
    }

    public static SharingCommand[] values() {
        return (SharingCommand[]) g.clone();
    }
}
