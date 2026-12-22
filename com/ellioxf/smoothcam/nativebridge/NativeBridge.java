package com.ellioxf.smoothcam.nativebridge;

import android.view.Surface;
import defpackage.es;
import defpackage.g60;
import defpackage.mm;
import defpackage.wm0;
import defpackage.xm0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class NativeBridge implements AutoCloseable {
    public static final int $stable = 8;
    public static final a Companion = new a();
    public static final int ENGINE_CAPS_BYTES = 32;
    public static final int FRAME_FLAG_FLIP_X = 1;
    public static final int FRAME_FLAG_RENDER_ENCODER = 4;
    public static final int FRAME_FLAG_RENDER_PREVIEW = 2;
    public static final int FRAME_FLAG_USE_LOOKAHEAD = 8;
    public static final int FRAME_META_BYTES = 144;
    public static final int FRAME_RESULT_BYTES = 48;
    public static final int MAX_SENSOR_BATCH = 64;
    public static final int SENSOR_SAMPLE_BYTES = 32;
    public static final int SENSOR_TYPE_ACCEL = 2;
    public static final int SENSOR_TYPE_GAME_ROT_VEC = 3;
    public static final int SENSOR_TYPE_GRAVITY = 4;
    public static final int SENSOR_TYPE_GYRO = 1;
    private static final boolean isLibraryLoaded;
    private final ByteBuffer capsBuf;
    private final ByteBuffer frameMetaBuf;
    private final ByteBuffer frameResultBuf;
    private final AtomicLong handle;
    private final ByteBuffer sensorBatchBuf;

    public enum AiModelKind {
        /* JADX INFO: Fake field, exist only in values array */
        DEPTH_ANYTHING_V2(0),
        /* JADX INFO: Fake field, exist only in values array */
        MIDAS_SMALL(1),
        /* JADX INFO: Fake field, exist only in values array */
        SELFIE_MULTICLASS(2),
        /* JADX INFO: Fake field, exist only in values array */
        COMPOSE_SCORER(3);

        public final int d;

        AiModelKind(int i) {
            this.d = i;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.ellioxf.smoothcam.nativebridge.NativeBridge$ScStatus[], still in use, count: 1, list:
  (r0v1 com.ellioxf.smoothcam.nativebridge.NativeBridge$ScStatus[]) from 0x0063: CONSTRUCTOR (r0v1 com.ellioxf.smoothcam.nativebridge.NativeBridge$ScStatus[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: es.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class ScStatus {
        OK(0),
        /* JADX INFO: Fake field, exist only in values array */
        ERR_NULL_ARG(-1),
        ERR_INVALID_ARG(-2),
        /* JADX INFO: Fake field, exist only in values array */
        ERR_INIT_FAILED(-3),
        /* JADX INFO: Fake field, exist only in values array */
        ERR_GPU_ERROR(-4),
        /* JADX INFO: Fake field, exist only in values array */
        ERR_OUT_OF_MEMORY(-5),
        ERR_NOT_READY(-6),
        /* JADX INFO: Fake field, exist only in values array */
        ERR_PANIC(-99),
        UNKNOWN(Integer.MIN_VALUE);

        public static final c e = new c();
        public static final /* synthetic */ es k;
        public final int d;

        static {
            k = new es(new ScStatus[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
        }

        public ScStatus(int i) {
            super(str, i);
            this.d = i;
        }

        public static ScStatus valueOf(String str) {
            return (ScStatus) Enum.valueOf(ScStatus.class, str);
        }

        public static ScStatus[] values() {
            return (ScStatus[]) j.clone();
        }
    }

    static {
        boolean z = false;
        try {
            System.loadLibrary("smoothcam_native");
            z = true;
        } catch (SecurityException | UnsatisfiedLinkError unused) {
        }
        isLibraryLoaded = z;
    }

    public /* synthetic */ NativeBridge(long j, mm mmVar) {
        this(j);
    }

    public static final NativeBridge createSession(int i, int i2, boolean z, int i3, boolean z2) {
        Companion.getClass();
        mm mmVar = null;
        if (!isLibraryLoaded) {
            return null;
        }
        long jNativeCreateSession = nativeCreateSession(i, i2, z, i3, z2);
        if (jNativeCreateSession > 0) {
            return new NativeBridge(jNativeCreateSession, mmVar);
        }
        return null;
    }

    public static final boolean isLibraryLoaded() {
        Companion.getClass();
        return isLibraryLoaded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeAttachSurface(long j, boolean z, Surface surface);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeConfigureEis(long j, float f, int i, int i2, float f2, boolean z, int i3, boolean z2, boolean z3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativeCreateSession(int i, int i2, boolean z, int i3, boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeDestroySession(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeIngestSensorBatch(long j, ByteBuffer byteBuffer, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeLoadAiModel(long j, int i, ByteBuffer byteBuffer, int i2, boolean z, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeQueryCapabilities(long j, ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeRunDepthSync(long j, int i, ByteBuffer byteBuffer, int i2, int i3, ByteBuffer byteBuffer2, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeStartNdkSensors(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeStopNdkSensors(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeSubmitFrame(long j, ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeUploadLutCube(long j, ByteBuffer byteBuffer, int i, String str);

    public final ScStatus attachSurface(boolean z, Surface surface) {
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        c cVar = ScStatus.e;
        Companion.getClass();
        int iNativeAttachSurface = nativeAttachSurface(j, z, surface);
        cVar.getClass();
        return c.a(iNativeAttachSurface);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long andSet = this.handle.getAndSet(0L);
        if (andSet > 0) {
            Companion.getClass();
            nativeDestroySession(andSet);
        }
    }

    public final ScStatus configureEis(float f, int i, int i2, float f2, boolean z, int i3, boolean z2, boolean z3) {
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        c cVar = ScStatus.e;
        Companion.getClass();
        int iNativeConfigureEis = nativeConfigureEis(j, f, i, i2, f2, z, i3, z2, z3);
        cVar.getClass();
        return c.a(iNativeConfigureEis);
    }

    public final ScStatus ingestSensorBatch(List<Object> list) {
        g60.v(list, "samples");
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        if (list.isEmpty()) {
            return ScStatus.OK;
        }
        int iMin = Math.min(list.size(), 64);
        a aVar = Companion;
        ByteBuffer byteBuffer = this.sensorBatchBuf;
        aVar.getClass();
        g60.v(byteBuffer, "dst");
        byteBuffer.clear();
        if (iMin > 0) {
            list.get(0).getClass();
            throw new ClassCastException();
        }
        byteBuffer.flip();
        c cVar = ScStatus.e;
        int iNativeIngestSensorBatch = nativeIngestSensorBatch(j, this.sensorBatchBuf, iMin);
        cVar.getClass();
        return c.a(iNativeIngestSensorBatch);
    }

    public final boolean isOpen() {
        return this.handle.get() > 0;
    }

    public final ScStatus loadAiModel(AiModelKind aiModelKind, ByteBuffer byteBuffer, int i, boolean z, int i2) {
        g60.v(aiModelKind, "kind");
        g60.v(byteBuffer, "directModelBuffer");
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        if (!byteBuffer.isDirect()) {
            return ScStatus.ERR_INVALID_ARG;
        }
        c cVar = ScStatus.e;
        Companion.getClass();
        int iNativeLoadAiModel = nativeLoadAiModel(j, aiModelKind.d, byteBuffer, i, z, i2);
        cVar.getClass();
        return c.a(iNativeLoadAiModel);
    }

    public final wm0 queryCapabilities() {
        long j = this.handle.get();
        if (j <= 0) {
            return null;
        }
        c cVar = ScStatus.e;
        a aVar = Companion;
        ByteBuffer byteBuffer = this.capsBuf;
        aVar.getClass();
        int iNativeQueryCapabilities = nativeQueryCapabilities(j, byteBuffer);
        cVar.getClass();
        if (c.a(iNativeQueryCapabilities) != ScStatus.OK) {
            return null;
        }
        ByteBuffer byteBuffer2 = this.capsBuf;
        g60.v(byteBuffer2, "src");
        byteBuffer2.position(0);
        return new wm0(byteBuffer2.getInt(), byteBuffer2.getInt(), byteBuffer2.getInt(), byteBuffer2.get() != 0, byteBuffer2.get() != 0, byteBuffer2.get() != 0, byteBuffer2.get() != 0, byteBuffer2.getInt(), byteBuffer2.getFloat(), byteBuffer2.getLong());
    }

    public final ScStatus runDepthSync(AiModelKind aiModelKind, ByteBuffer byteBuffer, int i, int i2, ByteBuffer byteBuffer2, int[] iArr) {
        g60.v(aiModelKind, "depthKind");
        g60.v(byteBuffer, "directArgbIn");
        g60.v(byteBuffer2, "directDepthOut");
        g60.v(iArr, "outDims2");
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        c cVar = ScStatus.e;
        Companion.getClass();
        int iNativeRunDepthSync = nativeRunDepthSync(j, aiModelKind.d, byteBuffer, i, i2, byteBuffer2, iArr);
        cVar.getClass();
        return c.a(iNativeRunDepthSync);
    }

    public final ScStatus startNdkSensors() {
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        c cVar = ScStatus.e;
        Companion.getClass();
        int iNativeStartNdkSensors = nativeStartNdkSensors(j);
        cVar.getClass();
        return c.a(iNativeStartNdkSensors);
    }

    public final ScStatus stopNdkSensors() {
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        c cVar = ScStatus.e;
        Companion.getClass();
        int iNativeStopNdkSensors = nativeStopNdkSensors(j);
        cVar.getClass();
        return c.a(iNativeStopNdkSensors);
    }

    public final ScStatus submitFrame(xm0 xm0Var, b bVar) {
        g60.v(xm0Var, "meta");
        throw null;
    }

    public final ScStatus uploadLutCube(byte[] bArr, String str) {
        g60.v(bArr, "cubeUtf8");
        g60.v(str, "name");
        long j = this.handle.get();
        if (j <= 0) {
            return ScStatus.ERR_NOT_READY;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArr.length).order(ByteOrder.nativeOrder());
        byteBufferOrder.put(bArr).flip();
        c cVar = ScStatus.e;
        a aVar = Companion;
        int length = bArr.length;
        aVar.getClass();
        int iNativeUploadLutCube = nativeUploadLutCube(j, byteBufferOrder, length, str);
        cVar.getClass();
        return c.a(iNativeUploadLutCube);
    }

    private NativeBridge(long j) {
        this.handle = new AtomicLong(j);
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(FRAME_META_BYTES).order(ByteOrder.nativeOrder());
        g60.u(byteBufferOrder, "order(...)");
        this.frameMetaBuf = byteBufferOrder;
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder());
        g60.u(byteBufferOrder2, "order(...)");
        this.frameResultBuf = byteBufferOrder2;
        ByteBuffer byteBufferOrder3 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
        g60.u(byteBufferOrder3, "order(...)");
        this.capsBuf = byteBufferOrder3;
        ByteBuffer byteBufferOrder4 = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
        g60.u(byteBufferOrder4, "order(...)");
        this.sensorBatchBuf = byteBufferOrder4;
    }
}
