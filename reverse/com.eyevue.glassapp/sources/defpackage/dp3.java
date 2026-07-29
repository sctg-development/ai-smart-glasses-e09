package defpackage;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class dp3 implements oj4 {
    public static final String E = "DefaultDrmSession";
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 60;

    @l1b
    public byte[] A;
    public byte[] B;

    @l1b
    public o15.b C;

    @l1b
    public o15.h D;

    @l1b
    public final List<DrmInitData.SchemeData> f;
    public final o15 g;
    public final a h;
    public final b i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final HashMap<String, String> m;
    public final zz2<vj4.a> n;
    public final ez8 o;
    public final uic p;
    public final v0a q;
    public final UUID r;
    public final Looper s;
    public final e t;
    public int u;
    public int v;

    @l1b
    public HandlerThread w;

    @l1b
    public c x;

    @l1b
    public v83 y;

    @l1b
    public oj4.a z;

    public interface a {
        void onProvisionCompleted();

        void onProvisionError(Exception exc, boolean z);

        void provisionRequired(dp3 dp3Var);
    }

    public interface b {
        void onReferenceCountDecremented(dp3 dp3Var, int i);

        void onReferenceCountIncremented(dp3 dp3Var, int i);
    }

    @nrf({"HandlerLeak"})
    public class c extends Handler {

        @k07("this")
        public boolean a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean maybeRetryRequest(Message message, w0a w0aVar) {
            d dVar = (d) message.obj;
            if (!dVar.b) {
                return false;
            }
            int i = dVar.e + 1;
            dVar.e = i;
            if (i > dp3.this.o.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            long retryDelayMsFor = dp3.this.o.getRetryDelayMsFor(new ez8.d(new fz8(dVar.a, w0aVar.a, w0aVar.b, w0aVar.c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.c, w0aVar.d), new p1a(3), w0aVar.getCause() instanceof IOException ? (IOException) w0aVar.getCause() : new f(w0aVar.getCause()), dVar.e));
            if (retryDelayMsFor == ij1.b) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), retryDelayMsFor);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(int i, Object obj, boolean z) {
            obtainMessage(i, new d(fz8.getNewId(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objExecuteProvisionRequest;
            d dVar = (d) message.obj;
            try {
                int i = message.what;
                if (i == 1) {
                    objExecuteProvisionRequest = dp3.this.q.executeProvisionRequest(dp3.this.r, (o15.h) dVar.d);
                } else {
                    if (i != 2) {
                        throw new RuntimeException();
                    }
                    objExecuteProvisionRequest = dp3.this.q.executeKeyRequest(dp3.this.r, (o15.b) dVar.d);
                }
            } catch (w0a e) {
                boolean zMaybeRetryRequest = maybeRetryRequest(message, e);
                objExecuteProvisionRequest = e;
                if (zMaybeRetryRequest) {
                    return;
                }
            } catch (Exception e2) {
                q49.w(dp3.E, "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                objExecuteProvisionRequest = e2;
            }
            dp3.this.o.onLoadTaskConcluded(dVar.a);
            synchronized (this) {
                try {
                    if (!this.a) {
                        dp3.this.t.obtainMessage(message.what, Pair.create(dVar.d, objExecuteProvisionRequest)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public synchronized void release() {
            removeCallbacksAndMessages(null);
            this.a = true;
        }
    }

    public static final class d {
        public final long a;
        public final boolean b;
        public final long c;
        public final Object d;
        public int e;

        public d(long j, boolean z, long j2, Object obj) {
            this.a = j;
            this.b = z;
            this.c = j2;
            this.d = obj;
        }
    }

    @nrf({"HandlerLeak"})
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 1) {
                dp3.this.onProvisionResponse(obj, obj2);
            } else {
                if (i != 2) {
                    return;
                }
                dp3.this.onKeyResponse(obj, obj2);
            }
        }
    }

    public static final class f extends IOException {
        public f(@l1b Throwable th) {
            super(th);
        }
    }

    public dp3(UUID uuid, o15 o15Var, a aVar, b bVar, @l1b List<DrmInitData.SchemeData> list, int i, boolean z, boolean z2, @l1b byte[] bArr, HashMap<String, String> map, v0a v0aVar, Looper looper, ez8 ez8Var, uic uicVar) {
        if (i == 1 || i == 3) {
            r80.checkNotNull(bArr);
        }
        this.r = uuid;
        this.h = aVar;
        this.i = bVar;
        this.g = o15Var;
        this.j = i;
        this.k = z;
        this.l = z2;
        if (bArr != null) {
            this.B = bArr;
            this.f = null;
        } else {
            this.f = Collections.unmodifiableList((List) r80.checkNotNull(list));
        }
        this.m = map;
        this.q = v0aVar;
        this.n = new zz2<>();
        this.o = ez8Var;
        this.p = uicVar;
        this.u = 2;
        this.s = looper;
        this.t = new e(looper);
    }

    private void dispatchEvent(qu2<vj4.a> qu2Var) {
        Iterator<vj4.a> it = this.n.elementSet().iterator();
        while (it.hasNext()) {
            qu2Var.accept(it.next());
        }
    }

    @wmd({"sessionId"})
    private void doLicense(boolean z) {
        if (this.l) {
            return;
        }
        byte[] bArr = (byte[]) x8h.castNonNull(this.A);
        int i = this.j;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.B == null || restoreKeys()) {
                    postKeyRequest(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            r80.checkNotNull(this.B);
            r80.checkNotNull(this.A);
            postKeyRequest(this.B, 3, z);
            return;
        }
        if (this.B == null) {
            postKeyRequest(bArr, 1, z);
            return;
        }
        if (this.u == 4 || restoreKeys()) {
            long licenseDurationRemainingSec = getLicenseDurationRemainingSec();
            if (this.j != 0 || licenseDurationRemainingSec > 60) {
                if (licenseDurationRemainingSec <= 0) {
                    onError(new xf8(), 2);
                    return;
                } else {
                    this.u = 4;
                    dispatchEvent(new qu2() { // from class: cp3
                        @Override // defpackage.qu2
                        public final void accept(Object obj) {
                            ((vj4.a) obj).drmKeysRestored();
                        }
                    });
                    return;
                }
            }
            q49.d(E, "Offline license has expired or will expire soon. Remaining seconds: " + licenseDurationRemainingSec);
            postKeyRequest(bArr, 2, z);
        }
    }

    private long getLicenseDurationRemainingSec() {
        if (!ij1.n2.equals(this.r)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) r80.checkNotNull(jrh.getLicenseDurationRemainingSec(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @tu4(expression = {"sessionId"}, result = true)
    private boolean isOpen() {
        int i = this.u;
        return i == 3 || i == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onError$1(Throwable th, vj4.a aVar) {
        aVar.drmSessionManagerError((Exception) th);
    }

    private void onError(final Throwable th, int i) {
        this.z = new oj4.a(th, zj4.getErrorCodeForMediaDrmException(th, i));
        q49.e(E, "DRM session error", th);
        if (th instanceof Exception) {
            dispatchEvent(new qu2() { // from class: bp3
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    dp3.lambda$onError$1(th, (vj4.a) obj);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!zj4.isFailureToConstructResourceBusyException(th) && !zj4.isFailureToConstructNotProvisionedException(th)) {
                throw ((Error) th);
            }
        }
        if (this.u != 4) {
            this.u = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onKeyResponse(Object obj, Object obj2) {
        if (obj == this.C && isOpen()) {
            this.C = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                onKeysError((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.j == 3) {
                    this.g.provideKeyResponse((byte[]) x8h.castNonNull(this.B), bArr);
                    dispatchEvent(new qu2() { // from class: zo3
                        @Override // defpackage.qu2
                        public final void accept(Object obj3) {
                            ((vj4.a) obj3).drmKeysRemoved();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.g.provideKeyResponse(this.A, bArr);
                int i = this.j;
                if ((i == 2 || (i == 0 && this.B != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.B = bArrProvideKeyResponse;
                }
                this.u = 4;
                dispatchEvent(new qu2() { // from class: ap3
                    @Override // defpackage.qu2
                    public final void accept(Object obj3) {
                        ((vj4.a) obj3).drmKeysLoaded();
                    }
                });
            } catch (Exception e2) {
                e = e2;
                onKeysError(e, true);
            } catch (NoSuchMethodError e3) {
                e = e3;
                onKeysError(e, true);
            }
        }
    }

    private void onKeysError(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || zj4.isFailureToConstructNotProvisionedException(th)) {
            this.h.provisionRequired(this);
        } else {
            onError(th, z ? 1 : 2);
        }
    }

    private void onKeysRequired() {
        if (this.j == 0 && this.u == 4) {
            x8h.castNonNull(this.A);
            doLicense(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProvisionResponse(Object obj, Object obj2) {
        if (obj == this.D) {
            if (this.u == 2 || isOpen()) {
                this.D = null;
                if (obj2 instanceof Exception) {
                    this.h.onProvisionError((Exception) obj2, false);
                    return;
                }
                try {
                    this.g.provideProvisionResponse((byte[]) obj2);
                    this.h.onProvisionCompleted();
                } catch (Exception e2) {
                    this.h.onProvisionError(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    @tu4(expression = {"sessionId"}, result = true)
    private boolean openInternal() {
        if (isOpen()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.g.openSession();
            this.A = bArrOpenSession;
            this.g.setPlayerIdForSession(bArrOpenSession, this.p);
            this.y = this.g.createCryptoConfig(this.A);
            final int i = 3;
            this.u = 3;
            dispatchEvent(new qu2() { // from class: yo3
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    ((vj4.a) obj).drmSessionAcquired(i);
                }
            });
            r80.checkNotNull(this.A);
            return true;
        } catch (NotProvisionedException unused) {
            this.h.provisionRequired(this);
            return false;
        } catch (Exception e2) {
            e = e2;
            if (zj4.isFailureToConstructNotProvisionedException(e)) {
                this.h.provisionRequired(this);
                return false;
            }
            onError(e, 1);
            return false;
        } catch (NoSuchMethodError e3) {
            e = e3;
            if (zj4.isFailureToConstructNotProvisionedException(e)) {
                this.h.provisionRequired(this);
                return false;
            }
            onError(e, 1);
            return false;
        }
    }

    private void postKeyRequest(byte[] bArr, int i, boolean z) {
        try {
            this.C = this.g.getKeyRequest(bArr, this.f, i, this.m);
            ((c) x8h.castNonNull(this.x)).a(2, r80.checkNotNull(this.C), z);
        } catch (Exception | NoSuchMethodError e2) {
            onKeysError(e2, true);
        }
    }

    @wmd({"sessionId", "offlineLicenseKeySetId"})
    private boolean restoreKeys() {
        try {
            this.g.restoreKeys(this.A, this.B);
            return true;
        } catch (Exception | NoSuchMethodError e2) {
            onError(e2, 1);
            return false;
        }
    }

    private void verifyPlaybackThread() {
        if (Thread.currentThread() != this.s.getThread()) {
            q49.w(E, "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.s.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // defpackage.oj4
    public void acquire(@l1b vj4.a aVar) {
        verifyPlaybackThread();
        if (this.v < 0) {
            q49.e(E, "Session reference count less than zero: " + this.v);
            this.v = 0;
        }
        if (aVar != null) {
            this.n.add(aVar);
        }
        int i = this.v + 1;
        this.v = i;
        if (i == 1) {
            r80.checkState(this.u == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.w = handlerThread;
            handlerThread.start();
            this.x = new c(this.w.getLooper());
            if (openInternal()) {
                doLicense(true);
            }
        } else if (aVar != null && isOpen() && this.n.count(aVar) == 1) {
            aVar.drmSessionAcquired(this.u);
        }
        this.i.onReferenceCountIncremented(this, this.v);
    }

    @Override // defpackage.oj4
    @l1b
    public final v83 getCryptoConfig() {
        verifyPlaybackThread();
        return this.y;
    }

    @Override // defpackage.oj4
    @l1b
    public final oj4.a getError() {
        verifyPlaybackThread();
        if (this.u == 1) {
            return this.z;
        }
        return null;
    }

    @Override // defpackage.oj4
    @l1b
    public byte[] getOfflineLicenseKeySetId() {
        verifyPlaybackThread();
        return this.B;
    }

    @Override // defpackage.oj4
    public final UUID getSchemeUuid() {
        verifyPlaybackThread();
        return this.r;
    }

    @Override // defpackage.oj4
    public final int getState() {
        verifyPlaybackThread();
        return this.u;
    }

    public boolean hasSessionId(byte[] bArr) {
        verifyPlaybackThread();
        return Arrays.equals(this.A, bArr);
    }

    public void i(int i) {
        if (i != 2) {
            return;
        }
        onKeysRequired();
    }

    public void j() {
        if (openInternal()) {
            doLicense(true);
        }
    }

    public void k(Exception exc, boolean z) {
        onError(exc, z ? 1 : 3);
    }

    public void l() {
        this.D = this.g.getProvisionRequest();
        ((c) x8h.castNonNull(this.x)).a(1, r80.checkNotNull(this.D), true);
    }

    @Override // defpackage.oj4
    public boolean playClearSamplesWithoutKeys() {
        verifyPlaybackThread();
        return this.k;
    }

    @Override // defpackage.oj4
    @l1b
    public Map<String, String> queryKeyStatus() {
        verifyPlaybackThread();
        byte[] bArr = this.A;
        if (bArr == null) {
            return null;
        }
        return this.g.queryKeyStatus(bArr);
    }

    @Override // defpackage.oj4
    public void release(@l1b vj4.a aVar) {
        verifyPlaybackThread();
        int i = this.v;
        if (i <= 0) {
            q49.e(E, "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.v = i2;
        if (i2 == 0) {
            this.u = 0;
            ((e) x8h.castNonNull(this.t)).removeCallbacksAndMessages(null);
            ((c) x8h.castNonNull(this.x)).release();
            this.x = null;
            ((HandlerThread) x8h.castNonNull(this.w)).quit();
            this.w = null;
            this.y = null;
            this.z = null;
            this.C = null;
            this.D = null;
            byte[] bArr = this.A;
            if (bArr != null) {
                this.g.closeSession(bArr);
                this.A = null;
            }
        }
        if (aVar != null) {
            this.n.remove(aVar);
            if (this.n.count(aVar) == 0) {
                aVar.drmSessionReleased();
            }
        }
        this.i.onReferenceCountDecremented(this, this.v);
    }

    @Override // defpackage.oj4
    public boolean requiresSecureDecoder(String str) {
        verifyPlaybackThread();
        return this.g.requiresSecureDecoder((byte[]) r80.checkStateNotNull(this.A), str);
    }
}
