package defpackage;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.DrmInitData;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ep3 implements wj4 {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 3;
    public static final int E = 3;
    public static final long F = 300000;
    public static final String G = "DefaultDrmSessionMgr";
    public static final String z = "PRCustomData";
    public final UUID b;
    public final o15.g c;
    public final v0a d;
    public final HashMap<String, String> e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final h i;
    public final ez8 j;
    public final i k;
    public final long l;
    public final List<dp3> m;
    public final Set<g> n;
    public final Set<dp3> o;
    public int p;

    @l1b
    public o15 q;

    @l1b
    public dp3 r;

    @l1b
    public dp3 s;
    public Looper t;
    public Handler u;
    public int v;

    @l1b
    public byte[] w;
    public uic x;

    @l1b
    public volatile d y;

    public static final class b {
        public boolean d;
        public final HashMap<String, String> a = new HashMap<>();
        public UUID b = ij1.n2;
        public o15.g c = ck6.k;
        public int[] e = new int[0];
        public boolean f = true;
        public ez8 g = new vq3();
        public long h = 300000;

        public ep3 build(v0a v0aVar) {
            return new ep3(this.b, this.c, v0aVar, this.a, this.d, this.e, this.f, this.g, this.h);
        }

        @vn1
        public b setKeyRequestParameters(@l1b Map<String, String> map) {
            this.a.clear();
            if (map != null) {
                this.a.putAll(map);
            }
            return this;
        }

        @vn1
        public b setLoadErrorHandlingPolicy(ez8 ez8Var) {
            this.g = (ez8) r80.checkNotNull(ez8Var);
            return this;
        }

        @vn1
        public b setMultiSession(boolean z) {
            this.d = z;
            return this;
        }

        @vn1
        public b setPlayClearSamplesWithoutKeys(boolean z) {
            this.f = z;
            return this;
        }

        @vn1
        public b setSessionKeepaliveMs(long j) {
            r80.checkArgument(j > 0 || j == ij1.b);
            this.h = j;
            return this;
        }

        @vn1
        public b setUseDrmSessionsForClearContent(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                r80.checkArgument(z);
            }
            this.e = (int[]) iArr.clone();
            return this;
        }

        @vn1
        public b setUuidAndExoMediaDrmProvider(UUID uuid, o15.g gVar) {
            this.b = (UUID) r80.checkNotNull(uuid);
            this.c = (o15.g) r80.checkNotNull(gVar);
            return this;
        }
    }

    public class c implements o15.d {
        private c() {
        }

        @Override // o15.d
        public void onEvent(o15 o15Var, @l1b byte[] bArr, int i, int i2, @l1b byte[] bArr2) {
            ((d) r80.checkNotNull(ep3.this.y)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    @nrf({"HandlerLeak"})
    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (dp3 dp3Var : ep3.this.m) {
                if (dp3Var.hasSessionId(bArr)) {
                    dp3Var.i(message.what);
                    return;
                }
            }
        }
    }

    public static final class e extends Exception {
        private e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public class g implements wj4.b {

        @l1b
        public final vj4.a b;

        @l1b
        public oj4 c;
        public boolean d;

        public g(vj4.a aVar) {
            this.b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$acquire$0(androidx.media3.common.a aVar) {
            if (ep3.this.p == 0 || this.d) {
                return;
            }
            ep3 ep3Var = ep3.this;
            this.c = ep3Var.acquireSession((Looper) r80.checkNotNull(ep3Var.t), this.b, aVar, false);
            ep3.this.n.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$release$1() {
            if (this.d) {
                return;
            }
            oj4 oj4Var = this.c;
            if (oj4Var != null) {
                oj4Var.release(this.b);
            }
            ep3.this.n.remove(this);
            this.d = true;
        }

        public void acquire(final androidx.media3.common.a aVar) {
            ((Handler) r80.checkNotNull(ep3.this.u)).post(new Runnable() { // from class: fp3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$acquire$0(aVar);
                }
            });
        }

        @Override // wj4.b
        public void release() {
            x8h.postOrRun((Handler) r80.checkNotNull(ep3.this.u), new Runnable() { // from class: gp3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$release$1();
                }
            });
        }
    }

    public class h implements dp3.a {
        public final Set<dp3> a = new HashSet();

        @l1b
        public dp3 b;

        public h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dp3.a
        public void onProvisionCompleted() {
            this.b = null;
            qk7 qk7VarCopyOf = qk7.copyOf((Collection) this.a);
            this.a.clear();
            i3h it = qk7VarCopyOf.iterator();
            while (it.hasNext()) {
                ((dp3) it.next()).j();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dp3.a
        public void onProvisionError(Exception exc, boolean z) {
            this.b = null;
            qk7 qk7VarCopyOf = qk7.copyOf((Collection) this.a);
            this.a.clear();
            i3h it = qk7VarCopyOf.iterator();
            while (it.hasNext()) {
                ((dp3) it.next()).k(exc, z);
            }
        }

        public void onSessionFullyReleased(dp3 dp3Var) {
            this.a.remove(dp3Var);
            if (this.b == dp3Var) {
                this.b = null;
                if (this.a.isEmpty()) {
                    return;
                }
                dp3 next = this.a.iterator().next();
                this.b = next;
                next.l();
            }
        }

        @Override // dp3.a
        public void provisionRequired(dp3 dp3Var) {
            this.a.add(dp3Var);
            if (this.b != null) {
                return;
            }
            this.b = dp3Var;
            dp3Var.l();
        }
    }

    public class i implements dp3.b {
        private i() {
        }

        @Override // dp3.b
        public void onReferenceCountDecremented(final dp3 dp3Var, int i) {
            if (i == 1 && ep3.this.p > 0 && ep3.this.l != ij1.b) {
                ep3.this.o.add(dp3Var);
                ((Handler) r80.checkNotNull(ep3.this.u)).postAtTime(new Runnable() { // from class: hp3
                    @Override // java.lang.Runnable
                    public final void run() {
                        dp3Var.release(null);
                    }
                }, dp3Var, SystemClock.uptimeMillis() + ep3.this.l);
            } else if (i == 0) {
                ep3.this.m.remove(dp3Var);
                if (ep3.this.r == dp3Var) {
                    ep3.this.r = null;
                }
                if (ep3.this.s == dp3Var) {
                    ep3.this.s = null;
                }
                ep3.this.i.onSessionFullyReleased(dp3Var);
                if (ep3.this.l != ij1.b) {
                    ((Handler) r80.checkNotNull(ep3.this.u)).removeCallbacksAndMessages(dp3Var);
                    ep3.this.o.remove(dp3Var);
                }
            }
            ep3.this.maybeReleaseMediaDrm();
        }

        @Override // dp3.b
        public void onReferenceCountIncremented(dp3 dp3Var, int i) {
            if (ep3.this.l != ij1.b) {
                ep3.this.o.remove(dp3Var);
                ((Handler) r80.checkNotNull(ep3.this.u)).removeCallbacksAndMessages(dp3Var);
            }
        }
    }

    private static boolean acquisitionFailedIndicatingResourceShortage(oj4 oj4Var) {
        if (oj4Var.getState() != 1) {
            return false;
        }
        Throwable cause = ((oj4.a) r80.checkNotNull(oj4Var.getError())).getCause();
        return (cause instanceof ResourceBusyException) || zj4.isFailureToConstructResourceBusyException(cause);
    }

    private boolean canAcquireSession(DrmInitData drmInitData) {
        if (this.w != null) {
            return true;
        }
        if (getSchemeDatas(drmInitData, this.b, true).isEmpty()) {
            if (drmInitData.d != 1 || !drmInitData.get(0).matches(ij1.l2)) {
                return false;
            }
            q49.w(G, "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.b);
        }
        String str = drmInitData.c;
        if (str == null || "cenc".equals(str) || ij1.j2.equals(str)) {
            return true;
        }
        return (ij1.h2.equals(str) || ij1.i2.equals(str)) ? false : true;
    }

    private dp3 createAndAcquireSession(@l1b List<DrmInitData.SchemeData> list, boolean z2, @l1b vj4.a aVar) {
        r80.checkNotNull(this.q);
        dp3 dp3Var = new dp3(this.b, this.q, this.i, this.k, list, this.v, this.h | z2, z2, this.w, this.e, this.d, (Looper) r80.checkNotNull(this.t), this.j, (uic) r80.checkNotNull(this.x));
        dp3Var.acquire(aVar);
        if (this.l != ij1.b) {
            dp3Var.acquire(null);
        }
        return dp3Var;
    }

    private dp3 createAndAcquireSessionWithRetry(@l1b List<DrmInitData.SchemeData> list, boolean z2, @l1b vj4.a aVar, boolean z3) {
        dp3 dp3VarCreateAndAcquireSession = createAndAcquireSession(list, z2, aVar);
        if (acquisitionFailedIndicatingResourceShortage(dp3VarCreateAndAcquireSession) && !this.o.isEmpty()) {
            releaseAllKeepaliveSessions();
            undoAcquisition(dp3VarCreateAndAcquireSession, aVar);
            dp3VarCreateAndAcquireSession = createAndAcquireSession(list, z2, aVar);
        }
        if (!acquisitionFailedIndicatingResourceShortage(dp3VarCreateAndAcquireSession) || !z3 || this.n.isEmpty()) {
            return dp3VarCreateAndAcquireSession;
        }
        releaseAllPreacquiredSessions();
        if (!this.o.isEmpty()) {
            releaseAllKeepaliveSessions();
        }
        undoAcquisition(dp3VarCreateAndAcquireSession, aVar);
        return createAndAcquireSession(list, z2, aVar);
    }

    private static List<DrmInitData.SchemeData> getSchemeDatas(DrmInitData drmInitData, UUID uuid, boolean z2) {
        ArrayList arrayList = new ArrayList(drmInitData.d);
        for (int i2 = 0; i2 < drmInitData.d; i2++) {
            DrmInitData.SchemeData schemeData = drmInitData.get(i2);
            if ((schemeData.matches(uuid) || (ij1.m2.equals(uuid) && schemeData.matches(ij1.l2))) && (schemeData.e != null || z2)) {
                arrayList.add(schemeData);
            }
        }
        return arrayList;
    }

    @su4({"this.playbackLooper", "this.playbackHandler"})
    private synchronized void initPlaybackLooper(Looper looper) {
        try {
            Looper looper2 = this.t;
            if (looper2 == null) {
                this.t = looper;
                this.u = new Handler(looper);
            } else {
                r80.checkState(looper2 == looper);
                r80.checkNotNull(this.u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @l1b
    private oj4 maybeAcquirePlaceholderSession(int i2, boolean z2) {
        o15 o15Var = (o15) r80.checkNotNull(this.q);
        if ((o15Var.getCryptoType() == 2 && nj6.d) || x8h.linearSearch(this.g, i2) == -1 || o15Var.getCryptoType() == 1) {
            return null;
        }
        dp3 dp3Var = this.r;
        if (dp3Var == null) {
            dp3 dp3VarCreateAndAcquireSessionWithRetry = createAndAcquireSessionWithRetry(qk7.of(), true, null, z2);
            this.m.add(dp3VarCreateAndAcquireSessionWithRetry);
            this.r = dp3VarCreateAndAcquireSessionWithRetry;
        } else {
            dp3Var.acquire(null);
        }
        return this.r;
    }

    private void maybeCreateMediaDrmHandler(Looper looper) {
        if (this.y == null) {
            this.y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeReleaseMediaDrm() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            ((o15) r80.checkNotNull(this.q)).release();
            this.q = null;
        }
    }

    private void releaseAllKeepaliveSessions() {
        i3h it = ml7.copyOf((Collection) this.o).iterator();
        while (it.hasNext()) {
            ((oj4) it.next()).release(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void releaseAllPreacquiredSessions() {
        i3h it = ml7.copyOf((Collection) this.n).iterator();
        while (it.hasNext()) {
            ((g) it.next()).release();
        }
    }

    private void undoAcquisition(oj4 oj4Var, @l1b vj4.a aVar) {
        oj4Var.release(aVar);
        if (this.l != ij1.b) {
            oj4Var.release(null);
        }
    }

    private void verifyPlaybackThread(boolean z2) {
        if (z2 && this.t == null) {
            q49.w(G, "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) r80.checkNotNull(this.t)).getThread()) {
            q49.w(G, "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // defpackage.wj4
    @l1b
    public oj4 acquireSession(@l1b vj4.a aVar, androidx.media3.common.a aVar2) {
        verifyPlaybackThread(false);
        r80.checkState(this.p > 0);
        r80.checkStateNotNull(this.t);
        return acquireSession(this.t, aVar, aVar2, true);
    }

    @Override // defpackage.wj4
    public int getCryptoType(androidx.media3.common.a aVar) {
        verifyPlaybackThread(false);
        int cryptoType = ((o15) r80.checkNotNull(this.q)).getCryptoType();
        DrmInitData drmInitData = aVar.s;
        if (drmInitData != null) {
            if (canAcquireSession(drmInitData)) {
                return cryptoType;
            }
            return 1;
        }
        if (x8h.linearSearch(this.g, hfa.getTrackType(aVar.o)) != -1) {
            return cryptoType;
        }
        return 0;
    }

    @Override // defpackage.wj4
    public wj4.b preacquireSession(@l1b vj4.a aVar, androidx.media3.common.a aVar2) {
        r80.checkState(this.p > 0);
        r80.checkStateNotNull(this.t);
        g gVar = new g(aVar);
        gVar.acquire(aVar2);
        return gVar;
    }

    @Override // defpackage.wj4
    public final void prepare() {
        verifyPlaybackThread(true);
        int i2 = this.p;
        this.p = i2 + 1;
        if (i2 != 0) {
            return;
        }
        if (this.q == null) {
            o15 o15VarAcquireExoMediaDrm = this.c.acquireExoMediaDrm(this.b);
            this.q = o15VarAcquireExoMediaDrm;
            o15VarAcquireExoMediaDrm.setOnEventListener(new c());
        } else if (this.l != ij1.b) {
            for (int i3 = 0; i3 < this.m.size(); i3++) {
                this.m.get(i3).acquire(null);
            }
        }
    }

    @Override // defpackage.wj4
    public final void release() {
        verifyPlaybackThread(true);
        int i2 = this.p - 1;
        this.p = i2;
        if (i2 != 0) {
            return;
        }
        if (this.l != ij1.b) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((dp3) arrayList.get(i3)).release(null);
            }
        }
        releaseAllPreacquiredSessions();
        maybeReleaseMediaDrm();
    }

    public void setMode(int i2, @l1b byte[] bArr) {
        r80.checkState(this.m.isEmpty());
        if (i2 == 1 || i2 == 3) {
            r80.checkNotNull(bArr);
        }
        this.v = i2;
        this.w = bArr;
    }

    @Override // defpackage.wj4
    public void setPlayer(Looper looper, uic uicVar) {
        initPlaybackLooper(looper);
        this.x = uicVar;
    }

    private ep3(UUID uuid, o15.g gVar, v0a v0aVar, HashMap<String, String> map, boolean z2, int[] iArr, boolean z3, ez8 ez8Var, long j) {
        r80.checkNotNull(uuid);
        r80.checkArgument(!ij1.l2.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.b = uuid;
        this.c = gVar;
        this.d = v0aVar;
        this.e = map;
        this.f = z2;
        this.g = iArr;
        this.h = z3;
        this.j = ez8Var;
        this.i = new h();
        this.k = new i();
        this.v = 0;
        this.m = new ArrayList();
        this.n = sne.newIdentityHashSet();
        this.o = sne.newIdentityHashSet();
        this.l = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @l1b
    public oj4 acquireSession(Looper looper, @l1b vj4.a aVar, androidx.media3.common.a aVar2, boolean z2) {
        List<DrmInitData.SchemeData> schemeDatas;
        maybeCreateMediaDrmHandler(looper);
        DrmInitData drmInitData = aVar2.s;
        if (drmInitData == null) {
            return maybeAcquirePlaceholderSession(hfa.getTrackType(aVar2.o), z2);
        }
        dp3 dp3VarCreateAndAcquireSessionWithRetry = null;
        Object[] objArr = 0;
        if (this.w == null) {
            schemeDatas = getSchemeDatas((DrmInitData) r80.checkNotNull(drmInitData), this.b, false);
            if (schemeDatas.isEmpty()) {
                e eVar = new e(this.b);
                q49.e(G, "DRM error", eVar);
                if (aVar != null) {
                    aVar.drmSessionManagerError(eVar);
                }
                return new dx4(new oj4.a(eVar, hhc.L1));
            }
        } else {
            schemeDatas = null;
        }
        if (!this.f) {
            dp3VarCreateAndAcquireSessionWithRetry = this.s;
        } else {
            for (dp3 dp3Var : this.m) {
                if (Objects.equals(dp3Var.f, schemeDatas)) {
                    dp3VarCreateAndAcquireSessionWithRetry = dp3Var;
                    break;
                }
            }
        }
        if (dp3VarCreateAndAcquireSessionWithRetry == null) {
            dp3VarCreateAndAcquireSessionWithRetry = createAndAcquireSessionWithRetry(schemeDatas, false, aVar, z2);
            if (!this.f) {
                this.s = dp3VarCreateAndAcquireSessionWithRetry;
            }
            this.m.add(dp3VarCreateAndAcquireSessionWithRetry);
        } else {
            dp3VarCreateAndAcquireSessionWithRetry.acquire(aVar);
        }
        return dp3VarCreateAndAcquireSessionWithRetry;
    }
}
