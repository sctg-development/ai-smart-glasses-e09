package androidx.media3.exoplayer.dash;

import android.os.Handler;
import android.os.Message;
import defpackage.ada;
import defpackage.b15;
import defpackage.b1c;
import defpackage.bx1;
import defpackage.dy4;
import defpackage.eg3;
import defpackage.ey4;
import defpackage.f4h;
import defpackage.gn;
import defpackage.ij1;
import defpackage.ke3;
import defpackage.l1b;
import defpackage.o0c;
import defpackage.rgg;
import defpackage.tda;
import defpackage.te6;
import defpackage.x2e;
import defpackage.x8h;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class d implements Handler.Callback {
    public static final int L = 1;
    public boolean C;
    public boolean F;
    public boolean H;
    public final gn a;
    public final b b;
    public ke3 f;
    public long m;
    public final TreeMap<Long, Long> e = new TreeMap<>();
    public final Handler d = x8h.createHandlerForCurrentLooper(this);
    public final ey4 c = new ey4();

    public static final class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    public interface b {
        void onDashManifestPublishTimeExpired(long j);

        void onDashManifestRefreshRequested();
    }

    public final class c implements rgg {
        public final x2e d;
        public final te6 e = new te6();
        public final tda f = new tda();
        public long g = ij1.b;

        public c(gn gnVar) {
            this.d = x2e.createWithoutDrm(gnVar);
        }

        @l1b
        private tda dequeueSample() {
            this.f.clear();
            if (this.d.read(this.e, this.f, 0, false) != -4) {
                return null;
            }
            this.f.flip();
            return this.f;
        }

        private void onManifestExpiredMessageEncountered(long j, long j2) {
            d.this.d.sendMessage(d.this.d.obtainMessage(1, new a(j, j2)));
        }

        private void parseAndDiscardSamples() {
            while (this.d.isReady(false)) {
                tda tdaVarDequeueSample = dequeueSample();
                if (tdaVarDequeueSample != null) {
                    long j = tdaVarDequeueSample.f;
                    ada adaVarDecode = d.this.c.decode(tdaVarDequeueSample);
                    if (adaVarDecode != null) {
                        dy4 dy4Var = (dy4) adaVarDecode.get(0);
                        if (d.isPlayerEmsgEvent(dy4Var.a, dy4Var.b)) {
                            parsePlayerEmsgEvent(j, dy4Var);
                        }
                    }
                }
            }
            this.d.discardToRead();
        }

        private void parsePlayerEmsgEvent(long j, dy4 dy4Var) {
            long manifestPublishTimeMsInEmsg = d.getManifestPublishTimeMsInEmsg(dy4Var);
            if (manifestPublishTimeMsInEmsg == ij1.b) {
                return;
            }
            onManifestExpiredMessageEncountered(j, manifestPublishTimeMsInEmsg);
        }

        @Override // defpackage.rgg
        public void format(androidx.media3.common.a aVar) {
            this.d.format(aVar);
        }

        public boolean maybeRefreshManifestBeforeLoadingNextChunk(long j) {
            return d.this.e(j);
        }

        public void onChunkLoadCompleted(bx1 bx1Var) {
            long j = this.g;
            if (j == ij1.b || bx1Var.h > j) {
                this.g = bx1Var.h;
            }
            d.this.f(bx1Var);
        }

        public boolean onChunkLoadError(bx1 bx1Var) {
            long j = this.g;
            return d.this.g(j != ij1.b && j < bx1Var.g);
        }

        public void release() {
            this.d.release();
        }

        @Override // defpackage.rgg
        public int sampleData(eg3 eg3Var, int i, boolean z, int i2) throws IOException {
            return this.d.sampleData(eg3Var, i, z);
        }

        @Override // defpackage.rgg
        public void sampleMetadata(long j, int i, int i2, int i3, @l1b rgg.a aVar) {
            this.d.sampleMetadata(j, i, i2, i3, aVar);
            parseAndDiscardSamples();
        }

        @Override // defpackage.rgg
        public void sampleData(o0c o0cVar, int i, int i2) {
            this.d.sampleData(o0cVar, i);
        }
    }

    public d(ke3 ke3Var, b bVar, gn gnVar) {
        this.f = ke3Var;
        this.b = bVar;
        this.a = gnVar;
    }

    @l1b
    private Map.Entry<Long, Long> ceilingExpiryEntryForPublishTime(long j) {
        return this.e.ceilingEntry(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getManifestPublishTimeMsInEmsg(dy4 dy4Var) {
        try {
            return x8h.parseXsDateTime(x8h.fromUtf8Bytes(dy4Var.e));
        } catch (b1c unused) {
            return ij1.b;
        }
    }

    private void handleManifestExpiredMessage(long j, long j2) {
        Long l = this.e.get(Long.valueOf(j2));
        if (l == null) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPlayerEmsgEvent(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || b15.Y4.equals(str2) || b15.Z4.equals(str2));
    }

    private void maybeNotifyDashManifestRefreshNeeded() {
        if (this.C) {
            this.F = true;
            this.C = false;
            this.b.onDashManifestRefreshRequested();
        }
    }

    private void notifyManifestPublishTimeExpired() {
        this.b.onDashManifestPublishTimeExpired(this.m);
    }

    private void removePreviouslyExpiredManifestPublishTimeValues() {
        Iterator<Map.Entry<Long, Long>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f.h) {
                it.remove();
            }
        }
    }

    public boolean e(long j) {
        ke3 ke3Var = this.f;
        boolean z = false;
        if (!ke3Var.d) {
            return false;
        }
        if (this.F) {
            return true;
        }
        Map.Entry<Long, Long> entryCeilingExpiryEntryForPublishTime = ceilingExpiryEntryForPublishTime(ke3Var.h);
        if (entryCeilingExpiryEntryForPublishTime != null && entryCeilingExpiryEntryForPublishTime.getValue().longValue() < j) {
            this.m = entryCeilingExpiryEntryForPublishTime.getKey().longValue();
            notifyManifestPublishTimeExpired();
            z = true;
        }
        if (z) {
            maybeNotifyDashManifestRefreshNeeded();
        }
        return z;
    }

    public void f(bx1 bx1Var) {
        this.C = true;
    }

    public boolean g(boolean z) {
        if (!this.f.d) {
            return false;
        }
        if (this.F) {
            return true;
        }
        if (!z) {
            return false;
        }
        maybeNotifyDashManifestRefreshNeeded();
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.H) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        handleManifestExpiredMessage(aVar.a, aVar.b);
        return true;
    }

    public c newPlayerTrackEmsgHandler() {
        return new c(this.a);
    }

    public void release() {
        this.H = true;
        this.d.removeCallbacksAndMessages(null);
    }

    public void updateManifest(ke3 ke3Var) {
        this.F = false;
        this.m = ij1.b;
        this.f = ke3Var;
        removePreviouslyExpiredManifestPublishTimeValues();
    }
}
