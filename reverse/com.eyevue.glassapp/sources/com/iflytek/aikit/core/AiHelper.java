package com.iflytek.aikit.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import defpackage.a59;
import defpackage.ag0;
import defpackage.cbf;
import defpackage.cd7;
import defpackage.dbf;
import defpackage.dj;
import defpackage.ecd;
import defpackage.eg0;
import defpackage.f5c;
import defpackage.g5c;
import defpackage.i5c;
import defpackage.j5c;
import defpackage.k42;
import defpackage.lv1;
import defpackage.m2i;
import defpackage.mk;
import defpackage.q1i;
import defpackage.rg3;
import defpackage.sk;
import defpackage.xk;
import defpackage.yk;
import defpackage.zk;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class AiHelper extends com.iflytek.aikit.core.c implements dj {
    public static final String i = "2.0";
    public static final String j = "AiHelper";
    public static final int k = 8305;
    public static Handler l;
    public SparseArray a;
    public int b;
    public AtomicBoolean c;
    public final ConcurrentHashMap<String, sk> d;
    public lv1 e;
    public final lv1 f;
    public zk g;
    public final zk h;

    public class a implements j5c.a {
        public int a = 0;
        public byte[] b = new byte[0];
        public final /* synthetic */ com.iflytek.aikit.core.a.C0267a c;
        public final /* synthetic */ String d;
        public final /* synthetic */ mk e;
        public final /* synthetic */ i5c.d f;

        public a(com.iflytek.aikit.core.a.C0267a c0267a, String str, mk mkVar, i5c.d dVar) {
            this.c = c0267a;
            this.d = str;
            this.e = mkVar;
            this.f = dVar;
        }

        @Override // j5c.a
        public void onDecibel(int i) {
            if (this.f.getDecibelListener() != null) {
                this.f.getDecibelListener().onDecibel(i);
            }
        }

        @Override // j5c.a
        public void onError(dbf dbfVar) {
            AiHelper.this.c.set(false);
            q1i.a(AiHelper.j, "record failure " + dbfVar.toString());
            if (this.f.getDecibelListener() != null) {
                this.f.getDecibelListener().onError(dbfVar.getErrorCode(), "record failure " + dbfVar.toString());
            }
        }

        @Override // j5c.a
        public void onRecordBuffer(byte[] bArr, int i, int i2) {
            int i3;
            if (this.a > 0) {
                this.c.dataStatus(rg3.CONTINUE);
                i3 = 1;
            } else {
                this.c.dataStatus(rg3.BEGIN);
                i3 = 0;
            }
            this.c.audio(this.d, bArr);
            this.c.param("status", i3);
            com.iflytek.aikit.core.a.C0267a c0267a = this.c;
            c0267a.desc("audio", c0267a);
            int iWrite = AiHelper.this.write(this.c.build(), this.e);
            if (iWrite == 0) {
                this.b = bArr;
                this.a++;
                return;
            }
            q1i.a(AiHelper.j, "write failure " + iWrite + "," + this.a);
            if (this.f.getDecibelListener() != null) {
                this.f.getDecibelListener().onError(iWrite, "write failure " + iWrite);
            }
        }

        @Override // j5c.a
        public void onRecordReleased() {
            if (this.e == null) {
                q1i.a(AiHelper.j, "end failure 8305");
                if (this.f.getDecibelListener() != null) {
                    this.f.getDecibelListener().onError(AiHelper.k, "end failure 8305");
                    return;
                }
                return;
            }
            q1i.a(AiHelper.j, "record onRecordReleased:" + this);
            this.c.dataStatus(rg3.END);
            this.c.audio(this.d, this.b);
            this.c.param("status", 2);
            com.iflytek.aikit.core.a.C0267a c0267a = this.c;
            c0267a.desc("audio", c0267a);
            int iWrite = AiHelper.this.write(this.c.build(), this.e);
            if (iWrite == 0) {
                q1i.d(AiHelper.j, "record " + this.a + " write成功:" + this);
                return;
            }
            q1i.a(AiHelper.j, "最后一帧 failure " + iWrite);
            if (this.f.getDecibelListener() != null) {
                this.f.getDecibelListener().onError(iWrite, "最后一帧 failure " + iWrite);
            }
        }

        @Override // j5c.a
        public void onRecordStarted(boolean z) {
            q1i.a(AiHelper.j, "record onRecordStarted:" + this);
        }
    }

    public class b implements m2i {
        public final /* synthetic */ String a;
        public final /* synthetic */ mk b;
        public final /* synthetic */ ecd.d c;
        public final /* synthetic */ String d;

        public b(String str, mk mkVar, ecd.d dVar, String str2) {
            this.a = str;
            this.b = mkVar;
            this.c = dVar;
            this.d = str2;
        }

        @Override // defpackage.m2i
        public void onBuffer(byte[] bArr, int i, int i2) {
            com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
            c0267aBuilder.dataStatus(rg3.BEGIN);
            c0267aBuilder.audio(this.a, bArr);
            int iWrite = AiHelper.this.write(c0267aBuilder.build(), this.b);
            if (iWrite != 0) {
                q1i.a(AiHelper.j, "write failure " + iWrite);
                if (this.c.getListener() != null) {
                    this.c.getListener().onError(AiHelper.k, "write failure " + iWrite);
                    return;
                }
                return;
            }
            int i3 = AiHelper.this.read(this.d, this.b);
            if (i3 != 0) {
                q1i.a(AiHelper.j, "read failure " + i3);
                if (this.c.getListener() != null) {
                    this.c.getListener().onError(i3, "read failure " + i3);
                }
            }
        }

        @Override // defpackage.m2i
        public void onDecibel(int i) {
            if (this.c.getListener() != null) {
                this.c.getListener().onDecibel(i);
            }
        }

        @Override // defpackage.m2i
        public void onError(cbf cbfVar) {
            AiHelper.this.c.set(false);
            q1i.a(AiHelper.j, "record failure " + cbfVar.toString());
            if (this.c.getListener() != null) {
                this.c.getListener().onError(cbfVar.getErrorCode(), "record failure " + cbfVar.toString());
            }
        }

        @Override // defpackage.m2i
        public void onRelease() {
            if (this.b == null) {
                q1i.a(AiHelper.j, "end failure 8305");
                if (this.c.getListener() != null) {
                    this.c.getListener().onError(AiHelper.k, "end failure 8305");
                    return;
                }
                return;
            }
            AiHelper.this.a.remove(this.b.getI());
            int iEnd = AiHelper.this.end(this.b);
            if (iEnd != 0) {
                q1i.a(AiHelper.j, "end failure " + iEnd);
                if (this.c.getListener() != null) {
                    this.c.getListener().onError(iEnd, "end failure " + iEnd);
                }
            }
        }

        @Override // defpackage.m2i
        public void onStart(boolean z) {
        }
    }

    public class c implements lv1 {
        public c() {
        }

        @Override // defpackage.lv1
        public void onChatError(defpackage.b bVar, int i, String str) {
            if (AiHelper.this.e != null) {
                AiHelper.this.e.onChatError(bVar, i, str);
            }
        }

        @Override // defpackage.lv1
        public void onChatOutput(defpackage.b bVar, String str, String str2, int i) {
            if (AiHelper.this.e != null) {
                AiHelper.this.e.onChatOutput(bVar, str, str2, i);
            }
        }

        @Override // defpackage.lv1
        public void onChatToken(defpackage.b bVar, int i, int i2, int i3) {
            if (AiHelper.this.e != null) {
                AiHelper.this.e.onChatToken(bVar, i, i2, i3);
            }
        }
    }

    public class d implements zk {
        public d() {
        }

        @Override // defpackage.zk
        public void onError(String str, int i, int i2, String str2, Object obj) {
            sk skVar = (sk) AiHelper.this.d.get(str);
            if (skVar != null) {
                skVar.onError(i, i2, str2, obj);
            } else if (AiHelper.this.g != null) {
                AiHelper.this.g.onError(str, i, i2, str2, obj);
            }
        }

        @Override // defpackage.zk
        public void onEvent(String str, int i, int i2, List<yk> list, Object obj) {
            sk skVar = (sk) AiHelper.this.d.get(str);
            if (skVar != null) {
                skVar.onEvent(i, i2, list, obj);
            } else if (AiHelper.this.g != null) {
                AiHelper.this.g.onEvent(str, i, i2, list, obj);
            }
        }

        @Override // defpackage.zk
        public void onResult(String str, int i, List<yk> list, Object obj) {
            sk skVar = (sk) AiHelper.this.d.get(str);
            if (skVar != null) {
                skVar.onResult(i, list, obj);
            } else if (AiHelper.this.g != null) {
                AiHelper.this.g.onResult(str, i, list, obj);
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AiHelper.this.delBuilder(this.a);
        }
    }

    public static class f {
        public static final AiHelper a = new AiHelper(null);

        private f() {
        }
    }

    static {
        try {
            System.loadLibrary("AIKIT");
        } catch (Exception e2) {
            q1i.b(j, "loadLibrary:" + e2.toString());
        }
        l = new Handler(Looper.getMainLooper());
    }

    private AiHelper() {
        this.a = new SparseArray();
        this.b = 0;
        this.c = new AtomicBoolean(false);
        this.d = new ConcurrentHashMap<>();
        this.e = null;
        this.f = new c();
        this.g = null;
        this.h = new d();
    }

    private int genUsrContextId(Object obj) {
        return genUsrContextId(obj, true);
    }

    public static AiHelper getInst() {
        return f.a;
    }

    public native int aiKitCodec(String str, String str2, int i2, String str3, int i3);

    public native int aikitAsyncChat(Object obj, String str, int i2, long j2);

    public native int aikitEnd(int i2, int i3);

    public native int aikitEndChat(int i2, int i3);

    public native int aikitEngineInit(String str, long j2);

    public native int aikitEngineInitNoParams(String str);

    public native int aikitEngineUnInit(String str);

    public native int aikitFreeAbility(String str);

    public native JniCallback.JniAuthTimer aikitGetAuthLeftTime(String str);

    public native String aikitGetVersion();

    public native int aikitLoadData(String str, long j2, int i2);

    public native int aikitLoadDataSpeakable(String str, long j2);

    public int aikitLoadDataSpeakable(String str, com.iflytek.aikit.core.a aVar) {
        return aikitLoadDataSpeakable(str, aVar.getHandle());
    }

    public native int aikitOneShot(String str, long j2, long j3, int i2);

    public native int aikitOneShotAsync(String str, long j2);

    public native JniCallback.JniOutput aikitOneShotSync(String str, long j2, int i2);

    public native int aikitPreProcess(String str, long j2);

    public native int aikitRead(String str, int i2);

    public native JniCallback.JniOutput aikitReadSync(String str, int i2);

    public native int aikitResolveDNS(String str);

    public native int aikitSetBoolConfig(String str, boolean z);

    public native int aikitSetConfig(String str, String str2);

    public native int aikitSetDoubleConfig(String str, double d2);

    public native int aikitSetIntConfig(String str, int i2);

    public native int aikitSetLogInfo(int i2, int i3, String str);

    public native int aikitSetLogLevel(int i2);

    public native int aikitSetLogMode(int i2);

    public native int aikitSetLogPath(String str);

    public native int aikitSetLongConfig(String str, long j2);

    public native int aikitSetMemoryMode(String str, int i2);

    public native int aikitSpecifyDataSet(String str, String str2, int[] iArr);

    public native int[] aikitStart(String str, long j2, int i2);

    public native int[] aikitStartChat(Object obj, int i2, long j2);

    public native int[] aikitStartNoParam(String str, int i2);

    public native int aikitUnLoadData(String str, String str2, int i2);

    public native int aikitUpdateParam(int i2, long j2);

    public native int aikitWrite(long j2, int i2, int i3);

    public native int aikitWriteChat(String str, int i2);

    public native int aikitWriteWithParam(long j2, long j3, int i2, int i3);

    public int asyncChat(com.iflytek.aikit.core.d dVar, String str, Object obj) {
        if (dVar == null) {
            return -1;
        }
        return aikitAsyncChat(dVar, str, genUsrContextId(obj), dVar.getParamListHandle());
    }

    public int codeC(String str, String str2, k42 k42Var, ag0 ag0Var, int i2) {
        return aiKitCodec(str, str2, k42Var.getValue(), ag0Var.getValue(), i2);
    }

    public native void delBuilder(long j2);

    public int end(defpackage.b bVar) {
        if (bVar == null) {
            return k;
        }
        this.a.remove(bVar.getUsrContextIndex());
        return aikitEndChat(bVar.getHandleId(), bVar.getUsrContextIndex());
    }

    @Override // defpackage.dj
    public int engineInit(String str) {
        return aikitEngineInitNoParams(str);
    }

    public int engineInitNoParams(String str) {
        return engineInit(str);
    }

    @Override // defpackage.dj
    public int engineUnInit(String str) {
        return aikitEngineUnInit(str);
    }

    public void f(int i2) {
        l.postDelayed(new e(i2), 2000L);
    }

    public int freeAbility(String str) {
        return aikitFreeAbility(str);
    }

    public Object g(int i2) {
        return this.a.get(i2);
    }

    public JniCallback.JniAuthTimer getAuthLeftTime(String str) {
        return aikitGetAuthLeftTime(str);
    }

    public lv1 getChatListener() {
        return this.f;
    }

    public native int getContextId(int i2);

    public String getDeviceID() {
        return Auth.d().f();
    }

    public String getLibraryPath(String str) {
        return JniCallback.gp(str);
    }

    public zk getListener() {
        return this.h;
    }

    public String getVersion() {
        return aikitGetVersion();
    }

    public native void header(long j2);

    public void initPlayer(Context context) {
        g5c.getInst().initPlayer(context);
    }

    public native void inputClear(long j2);

    @Override // defpackage.dj
    public int loadData(String str, com.iflytek.aikit.core.a aVar) {
        return aikitLoadData(str, aVar.getHandle(), 0);
    }

    public native void newBoolean(long j2, String str, boolean z);

    public native void newBuffer(long j2, String str, byte[] bArr, int i2, int i3, int i4);

    public native void newBuilder(long j2, String str, long j3);

    public native void newCustom(long j2, String str, byte[] bArr, int i2, int i3, int i4);

    public native void newDesc(long j2, String str, long j3);

    public native void newDirectBuffer(long j2, String str, ByteBuffer byteBuffer, int i2, int i3, int i4, int i5);

    public native void newDouble(long j2, String str, double d2);

    public native void newInteger(long j2, String str, int i2);

    @Override // defpackage.dj
    public int oneShot(String str, com.iflytek.aikit.core.a aVar, com.iflytek.aikit.core.a aVar2, Object obj) {
        return aikitOneShot(str, aVar.getHandle(), aVar2.getHandle(), genUsrContextId(obj));
    }

    @Override // defpackage.dj
    public int oneShotAsync(String str, com.iflytek.aikit.core.a aVar) {
        return aikitOneShotAsync(str, aVar.getHandle());
    }

    @Override // defpackage.dj
    public xk oneShotSync(String str, com.iflytek.aikit.core.a aVar, Object obj) {
        JniCallback.JniOutput jniOutputAikitOneShotSync = aikitOneShotSync(str, aVar.getHandle(), genUsrContextId(obj));
        if (jniOutputAikitOneShotSync == null) {
            return null;
        }
        xk xkVar = new xk();
        int i2 = jniOutputAikitOneShotSync.b;
        xkVar.a = i2;
        if (i2 == 0) {
            xkVar.b = jniOutputAikitOneShotSync.formatData();
        }
        return xkVar;
    }

    public native void paramClear(long j2);

    public native String paramToString(long j2);

    public void pausePlay() {
        g5c.getInst().pause();
    }

    @Override // defpackage.dj
    public int preProcess(String str, com.iflytek.aikit.core.a aVar) {
        return aikitPreProcess(str, aVar.getHandle());
    }

    public void rePercent(int i2) {
        g5c.getInst().resetPercent(i2);
    }

    @Override // defpackage.dj
    public int read(String str, mk mkVar) {
        return mkVar == null ? k : aikitRead(str, mkVar.getId());
    }

    @Override // defpackage.dj
    public xk readSync(String str, mk mkVar) {
        xk xkVar = new xk();
        if (mkVar == null) {
            xkVar.a = k;
            return xkVar;
        }
        JniCallback.JniOutput jniOutputAikitReadSync = aikitReadSync(str, mkVar.getId());
        if (jniOutputAikitReadSync.b == 0) {
            xkVar.b = jniOutputAikitReadSync.formatData();
        }
        return xkVar;
    }

    public mk record(String str, mk mkVar, i5c.d dVar, com.iflytek.aikit.core.a.C0267a c0267a, String str2, Object obj) {
        this.c.set(true);
        cd7.getInst().initPcmRecorder(dVar, new a(c0267a, str2, mkVar, dVar));
        return mkVar;
    }

    public void registerChatListener(lv1 lv1Var) {
        this.e = lv1Var;
    }

    @Override // com.iflytek.aikit.core.c
    public void registerListener(zk zkVar) {
        q1i.c("aikitLog", "AiHelper.registerListener：" + zkVar);
        this.g = zkVar;
    }

    public void resetBuffer(int i2) {
        g5c.getInst().resetBuffer(i2);
    }

    public int resolveDNS(String str) {
        return aikitResolveDNS(str);
    }

    public void resumePlay() {
        g5c.getInst().resume();
    }

    public native void service(long j2, String str);

    public native void serviceParam(long j2, String str, long j3);

    public int setAbilityUrl(String str, String str2) {
        try {
            return setConfig("AseUrl", new com.iflytek.aikit.core.b.C0268b().url(str2).build().toJson(str));
        } catch (Exception e2) {
            q1i.b(j, e2.toString());
            return 0;
        }
    }

    public int setConfig(String str, double d2) {
        return aikitSetDoubleConfig(str, d2);
    }

    public int setLogInfo(a59 a59Var, int i2, String str) {
        if (a59Var == null) {
            a59Var = a59.FATAL;
        }
        q1i.a(a59Var);
        return aikitSetLogInfo(a59Var.getValue(), i2, str);
    }

    public int setLogLevel(a59 a59Var) {
        if (a59Var == null) {
            a59Var = a59.FATAL;
        }
        q1i.a(a59Var);
        return aikitSetLogLevel(a59Var.getValue());
    }

    public int setLogMode(int i2) {
        return aikitSetLogMode(i2);
    }

    public int setLogPath(String str) {
        return aikitSetLogPath(str);
    }

    public int setMemoryMode(String str, int i2) {
        return aikitSetMemoryMode(str, i2);
    }

    @Override // defpackage.dj
    public int specifyDataSet(String str, String str2, int[] iArr) {
        return aikitSpecifyDataSet(str, str2, iArr);
    }

    public defpackage.b start(com.iflytek.aikit.core.d dVar, Object obj) {
        if (dVar == null) {
            return null;
        }
        long paramListHandle = dVar.getParamListHandle();
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartChat = aikitStartChat(dVar, iGenUsrContextId, paramListHandle);
        if (iArrAikitStartChat[0] != 0) {
            return null;
        }
        defpackage.b bVar = new defpackage.b(obj, "AIKit-Spark", iArrAikitStartChat[1]);
        bVar.setUsrContextIndex(iGenUsrContextId);
        return bVar;
    }

    public int startPlay(f5c.a aVar) {
        return g5c.getInst().startPlay(aVar);
    }

    public void stopPlay() {
        g5c.getInst().stop();
    }

    public void stopRecord() {
        if (this.c.get()) {
            this.c.set(false);
            ecd.getInst().stop();
        }
    }

    @Override // defpackage.dj
    public int unLoadData(String str, String str2, int i2) {
        return aikitUnLoadData(str, str2, i2);
    }

    public int updateParam(com.iflytek.aikit.core.a aVar, mk mkVar) {
        return mkVar == null ? k : aikitUpdateParam(mkVar.getId(), aVar.getHandle());
    }

    public int write(defpackage.b bVar, String str) {
        return bVar == null ? k : aikitWriteChat(str, bVar.getHandleId());
    }

    public void writeDateToPlayer(ArrayList<byte[]> arrayList, int i2, int i3) {
        g5c.getInst().write(arrayList, i2, i3);
    }

    public /* synthetic */ AiHelper(a aVar) {
        this();
    }

    private int genUsrContextId(Object obj, boolean z) {
        int i2;
        if (obj == null) {
            return 0;
        }
        synchronized (f.a) {
            if (z) {
                try {
                    this.b++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = this.b;
            this.a.put(i2, obj);
            if (this.a.size() > 10) {
                Log.w(j, "usr Context Map is increasing! " + this.a.size());
            }
        }
        return i2;
    }

    @Override // defpackage.dj
    public int end(mk mkVar) {
        if (this.c.get()) {
            this.c.set(false);
            ecd.getInst().stop();
            return 0;
        }
        if (mkVar == null) {
            return k;
        }
        int i2 = mkVar.getI();
        int iAikitEnd = aikitEnd(mkVar.getId(), mkVar.getI());
        this.a.remove(i2);
        return iAikitEnd;
    }

    @Override // defpackage.dj
    public int engineInit(String str, com.iflytek.aikit.core.a aVar) {
        return aikitEngineInit(str, aVar.getHandle());
    }

    @Override // defpackage.dj
    public int loadData(String str, com.iflytek.aikit.core.a aVar, Object obj) {
        return aikitLoadData(str, aVar.getHandle(), genUsrContextId(obj));
    }

    @Override // defpackage.dj
    public int oneShot(String str, com.iflytek.aikit.core.a aVar, Object obj) {
        return aikitOneShot(str, aVar.getHandle(), aVar.getHandle(), genUsrContextId(obj));
    }

    @Override // defpackage.dj
    public mk record(String str, mk mkVar, i5c.d dVar, String str2, Object obj) {
        return record(str, mkVar, ecd.genFrom(dVar), str2, obj);
    }

    public void registerListener(eg0 eg0Var) {
        Auth.d().b(eg0Var);
    }

    public int setConfig(String str, int i2) {
        return aikitSetIntConfig(str, i2);
    }

    @Override // defpackage.dj
    public mk start(String str, com.iflytek.aikit.core.a aVar, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStart = aikitStart(str, aVar == null ? -1L : aVar.getHandle(), iGenUsrContextId);
        return new mk(iArrAikitStart[0], iArrAikitStart[1], iGenUsrContextId);
    }

    @Override // defpackage.dj
    public int write(com.iflytek.aikit.core.a aVar, mk mkVar) {
        return mkVar == null ? k : aikitWrite(aVar.getHandle(), mkVar.getId(), 0);
    }

    public mk record(String str, mk mkVar, ecd.d dVar, String str2, Object obj) {
        this.c.set(true);
        ecd.getInst().init(dVar, new b(str2, mkVar, dVar, str));
        return mkVar;
    }

    public void registerListener(eg0 eg0Var, zk zkVar) {
        registerListener(eg0Var);
        registerListener(zkVar);
    }

    public int setConfig(String str, long j2) {
        return aikitSetLongConfig(str, j2);
    }

    @Override // defpackage.dj
    public mk start(String str, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartNoParam = aikitStartNoParam(str, iGenUsrContextId);
        return new mk(iArrAikitStartNoParam[0], iArrAikitStartNoParam[1], iGenUsrContextId);
    }

    public int write(com.iflytek.aikit.core.a aVar, mk mkVar, Object obj) {
        if (mkVar == null) {
            return k;
        }
        return aikitWrite(aVar.getHandle(), mkVar.getId(), genUsrContextId(obj, false));
    }

    public void registerListener(String str, sk skVar) {
        this.d.put(str, skVar);
    }

    public int setConfig(String str, String str2) {
        return aikitSetConfig(str, str2);
    }

    public int write(com.iflytek.aikit.core.a aVar, com.iflytek.aikit.core.a aVar2, mk mkVar) {
        return mkVar == null ? k : aikitWriteWithParam(aVar.getHandle(), aVar2.getHandle(), mkVar.getId(), 0);
    }

    public int setConfig(String str, boolean z) {
        return aikitSetBoolConfig(str, z);
    }

    public int write(com.iflytek.aikit.core.a aVar, com.iflytek.aikit.core.a aVar2, mk mkVar, Object obj) {
        if (mkVar == null) {
            return k;
        }
        return aikitWriteWithParam(aVar.getHandle(), aVar2.getHandle(), mkVar.getId(), genUsrContextId(obj, false));
    }
}
