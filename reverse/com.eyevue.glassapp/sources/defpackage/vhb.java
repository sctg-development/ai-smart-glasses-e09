package defpackage;

import android.net.Uri;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class vhb {
    public static final androidx.media3.common.a f = new androidx.media3.common.a.b().setDrmInitData(new DrmInitData(new DrmInitData.SchemeData[0])).build();
    public final ConditionVariable a;
    public final ep3 b;
    public final HandlerThread c;
    public final Handler d;
    public final vj4.a e;

    public class a implements vj4 {
        public a() {
        }

        @Override // defpackage.vj4
        public void onDrmKeysLoaded(int i, @l1b q8a.b bVar) {
            vhb.this.a.open();
        }

        @Override // defpackage.vj4
        public void onDrmKeysRemoved(int i, @l1b q8a.b bVar) {
            vhb.this.a.open();
        }

        @Override // defpackage.vj4
        public void onDrmKeysRestored(int i, @l1b q8a.b bVar) {
            vhb.this.a.open();
        }

        @Override // defpackage.vj4
        public void onDrmSessionManagerError(int i, @l1b q8a.b bVar, Exception exc) {
            vhb.this.a.open();
        }
    }

    public vhb(ep3 ep3Var, vj4.a aVar) {
        this.b = ep3Var;
        this.e = aVar;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:OfflineLicenseHelper");
        this.c = handlerThread;
        handlerThread.start();
        this.d = new Handler(handlerThread.getLooper());
        this.a = new ConditionVariable();
        aVar.addEventListener(new Handler(handlerThread.getLooper()), new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private oj4 acquireFirstSessionOnHandlerThread(final int i, @l1b final byte[] bArr, final androidx.media3.common.a aVar) throws oj4.a {
        r80.checkNotNull(aVar.s);
        final xne xneVarCreate = xne.create();
        this.a.close();
        this.d.post(new Runnable() { // from class: rhb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$acquireFirstSessionOnHandlerThread$2(i, bArr, xneVarCreate, aVar);
            }
        });
        try {
            final oj4 oj4Var = (oj4) xneVarCreate.get();
            this.a.block();
            final xne xneVarCreate2 = xne.create();
            this.d.post(new Runnable() { // from class: shb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$acquireFirstSessionOnHandlerThread$3(oj4Var, xneVarCreate2);
                }
            });
            try {
                if (xneVarCreate2.get() == 0) {
                    return oj4Var;
                }
                throw ((oj4.a) xneVarCreate2.get());
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } catch (InterruptedException | ExecutionException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private byte[] acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(int i, @l1b byte[] bArr, androidx.media3.common.a aVar) throws oj4.a {
        final oj4 oj4VarAcquireFirstSessionOnHandlerThread = acquireFirstSessionOnHandlerThread(i, bArr, aVar);
        final xne xneVarCreate = xne.create();
        this.d.post(new Runnable() { // from class: uhb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread$1(xneVarCreate, oj4VarAcquireFirstSessionOnHandlerThread);
            }
        });
        try {
            try {
                byte[] bArr2 = (byte[]) r80.checkNotNull((byte[]) xneVarCreate.get());
                releaseManagerOnHandlerThread();
                return bArr2;
            } catch (Throwable th) {
                releaseManagerOnHandlerThread();
                throw th;
            }
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acquireFirstSessionOnHandlerThread$2(int i, byte[] bArr, xne xneVar, androidx.media3.common.a aVar) {
        try {
            this.b.setPlayer((Looper) r80.checkNotNull(Looper.myLooper()), uic.d);
            this.b.prepare();
            try {
                this.b.setMode(i, bArr);
                xneVar.set((oj4) r80.checkNotNull(this.b.acquireSession(this.e, aVar)));
            } catch (Throwable th) {
                this.b.release();
                throw th;
            }
        } catch (Throwable th2) {
            xneVar.setException(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acquireFirstSessionOnHandlerThread$3(oj4 oj4Var, xne xneVar) {
        try {
            oj4.a error = oj4Var.getError();
            if (oj4Var.getState() == 1) {
                oj4Var.release(this.e);
                this.b.release();
            }
            xneVar.set(error);
        } catch (Throwable th) {
            xneVar.setException(th);
            oj4Var.release(this.e);
            this.b.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread$1(xne xneVar, oj4 oj4Var) {
        try {
            xneVar.set(oj4Var.getOfflineLicenseKeySetId());
        } catch (Throwable th) {
            try {
                xneVar.setException(th);
            } finally {
                oj4Var.release(this.e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLicenseDurationRemainingSec$0(xne xneVar, oj4 oj4Var) {
        try {
            xneVar.set((Pair) r80.checkNotNull(jrh.getLicenseDurationRemainingSec(oj4Var)));
        } catch (Throwable th) {
            try {
                xneVar.setException(th);
            } finally {
                oj4Var.release(this.e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseManagerOnHandlerThread$4(xne xneVar) {
        try {
            this.b.release();
            xneVar.set(null);
        } catch (Throwable th) {
            xneVar.setException(th);
        }
    }

    public static vhb newWidevineInstance(h1a.f fVar, hg3.a aVar, vj4.a aVar2) {
        r80.checkArgument(fVar.a.equals(ij1.n2));
        return newWidevineInstance(((Uri) r80.checkNotNull(fVar.c)).toString(), fVar.h, fVar.e, aVar, null, aVar2);
    }

    private void releaseManagerOnHandlerThread() {
        final xne xneVarCreate = xne.create();
        this.d.post(new Runnable() { // from class: thb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$releaseManagerOnHandlerThread$4(xneVarCreate);
            }
        });
        try {
            xneVarCreate.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public synchronized byte[] downloadLicense(androidx.media3.common.a aVar) throws oj4.a {
        r80.checkArgument(aVar.s != null);
        return acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(2, null, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized Pair<Long, Long> getLicenseDurationRemainingSec(byte[] bArr) throws oj4.a {
        Pair<Long, Long> pair;
        r80.checkNotNull(bArr);
        try {
            final oj4 oj4VarAcquireFirstSessionOnHandlerThread = acquireFirstSessionOnHandlerThread(1, bArr, f);
            final xne xneVarCreate = xne.create();
            this.d.post(new Runnable() { // from class: qhb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$getLicenseDurationRemainingSec$0(xneVarCreate, oj4VarAcquireFirstSessionOnHandlerThread);
                }
            });
            try {
                try {
                    pair = (Pair) xneVarCreate.get();
                    releaseManagerOnHandlerThread();
                } catch (Throwable th) {
                    releaseManagerOnHandlerThread();
                    throw th;
                }
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } catch (oj4.a e2) {
            if (e2.getCause() instanceof xf8) {
                return Pair.create(0L, 0L);
            }
            throw e2;
        }
        return pair;
    }

    public void release() {
        this.c.quit();
    }

    public synchronized void releaseLicense(byte[] bArr) throws oj4.a {
        r80.checkNotNull(bArr);
        acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(3, bArr, f);
    }

    public synchronized byte[] renewLicense(byte[] bArr) throws oj4.a {
        r80.checkNotNull(bArr);
        return acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(2, bArr, f);
    }

    public static vhb newWidevineInstance(String str, hg3.a aVar, vj4.a aVar2) {
        return newWidevineInstance(str, false, aVar, aVar2);
    }

    public static vhb newWidevineInstance(String str, boolean z, hg3.a aVar, vj4.a aVar2) {
        return newWidevineInstance(str, z, aVar, null, aVar2);
    }

    public static vhb newWidevineInstance(String str, boolean z, hg3.a aVar, @l1b Map<String, String> map, vj4.a aVar2) {
        return newWidevineInstance(str, z, null, aVar, map, aVar2);
    }

    private static vhb newWidevineInstance(String str, boolean z, @l1b Map<String, String> map, hg3.a aVar, @l1b Map<String, String> map2, vj4.a aVar2) {
        nb7 nb7Var = new nb7(str, z, aVar);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                nb7Var.setKeyRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return new vhb(new ep3.b().setKeyRequestParameters(map2).build(nb7Var), aVar2);
    }
}
