package defpackage;

import android.util.Base64;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class vr3 implements lhc {
    public static final qqf<String> i = new qqf() { // from class: ur3
        @Override // defpackage.qqf
        public final Object get() {
            return vr3.generateDefaultSessionId();
        }
    };
    public static final Random j = new Random();
    public static final int k = 12;
    public final gcg.d a;
    public final gcg.b b;
    public final HashMap<String, a> c;
    public final qqf<String> d;
    public lhc.a e;
    public gcg f;

    @l1b
    public String g;
    public long h;

    public final class a {
        public final String a;
        public int b;
        public long c;
        public q8a.b d;
        public boolean e;
        public boolean f;

        public a(String str, @l1b int i, q8a.b bVar) {
            this.a = str;
            this.b = i;
            this.c = bVar == null ? -1L : bVar.d;
            if (bVar == null || !bVar.isAd()) {
                return;
            }
            this.d = bVar;
        }

        private int resolveWindowIndexToNewTimeline(gcg gcgVar, gcg gcgVar2, int i) {
            if (i >= gcgVar.getWindowCount()) {
                if (i < gcgVar2.getWindowCount()) {
                    return i;
                }
                return -1;
            }
            gcgVar.getWindow(i, vr3.this.a);
            for (int i2 = vr3.this.a.n; i2 <= vr3.this.a.o; i2++) {
                int indexOfPeriod = gcgVar2.getIndexOfPeriod(gcgVar.getUidOfPeriod(i2));
                if (indexOfPeriod != -1) {
                    return gcgVar2.getPeriod(indexOfPeriod, vr3.this.b).c;
                }
            }
            return -1;
        }

        public boolean belongsToSession(int i, @l1b q8a.b bVar) {
            if (bVar == null) {
                return i == this.b;
            }
            q8a.b bVar2 = this.d;
            if (bVar2 == null) {
                return !bVar.isAd() && bVar.d == this.c;
            }
            return bVar.d == bVar2.d && bVar.b == bVar2.b && bVar.c == bVar2.c;
        }

        public boolean isFinishedAtEventTime(zn.b bVar) {
            q8a.b bVar2 = bVar.d;
            if (bVar2 == null) {
                return this.b != bVar.c;
            }
            long j = this.c;
            if (j == -1) {
                return false;
            }
            if (bVar2.d > j) {
                return true;
            }
            if (this.d == null) {
                return false;
            }
            int indexOfPeriod = bVar.b.getIndexOfPeriod(bVar2.a);
            int indexOfPeriod2 = bVar.b.getIndexOfPeriod(this.d.a);
            q8a.b bVar3 = bVar.d;
            if (bVar3.d < this.d.d || indexOfPeriod < indexOfPeriod2) {
                return false;
            }
            if (indexOfPeriod > indexOfPeriod2) {
                return true;
            }
            if (!bVar3.isAd()) {
                int i = bVar.d.e;
                return i == -1 || i > this.d.b;
            }
            q8a.b bVar4 = bVar.d;
            int i2 = bVar4.b;
            int i3 = bVar4.c;
            q8a.b bVar5 = this.d;
            int i4 = bVar5.b;
            if (i2 <= i4) {
                return i2 == i4 && i3 > bVar5.c;
            }
            return true;
        }

        public void maybeSetWindowSequenceNumber(int i, @l1b q8a.b bVar) {
            if (this.c != -1 || i != this.b || bVar == null || bVar.d < vr3.this.getMinWindowSequenceNumber()) {
                return;
            }
            this.c = bVar.d;
        }

        public boolean tryResolvingToNewTimeline(gcg gcgVar, gcg gcgVar2) {
            int iResolveWindowIndexToNewTimeline = resolveWindowIndexToNewTimeline(gcgVar, gcgVar2, this.b);
            this.b = iResolveWindowIndexToNewTimeline;
            if (iResolveWindowIndexToNewTimeline == -1) {
                return false;
            }
            q8a.b bVar = this.d;
            return bVar == null || gcgVar2.getIndexOfPeriod(bVar.a) != -1;
        }
    }

    public vr3() {
        this(i);
    }

    private void clearCurrentSession(a aVar) {
        if (aVar.c != -1) {
            this.h = aVar.c;
        }
        this.g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateDefaultSessionId() {
        byte[] bArr = new byte[12];
        j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMinWindowSequenceNumber() {
        a aVar = this.c.get(this.g);
        return (aVar == null || aVar.c == -1) ? this.h + 1 : aVar.c;
    }

    private a getOrAddSession(int i2, @l1b q8a.b bVar) {
        a aVar = null;
        long j2 = Long.MAX_VALUE;
        for (a aVar2 : this.c.values()) {
            aVar2.maybeSetWindowSequenceNumber(i2, bVar);
            if (aVar2.belongsToSession(i2, bVar)) {
                long j3 = aVar2.c;
                if (j3 == -1 || j3 < j2) {
                    aVar = aVar2;
                    j2 = j3;
                } else if (j3 == j2 && ((a) x8h.castNonNull(aVar)).d != null && aVar2.d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.d.get();
        a aVar3 = new a(str, i2, bVar);
        this.c.put(str, aVar3);
        return aVar3;
    }

    @wmd({ServiceSpecificExtraArgs.CastExtraArgs.LISTENER})
    private void updateCurrentSession(zn.b bVar) {
        if (bVar.b.isEmpty()) {
            String str = this.g;
            if (str != null) {
                clearCurrentSession((a) r80.checkNotNull(this.c.get(str)));
                return;
            }
            return;
        }
        a aVar = this.c.get(this.g);
        a orAddSession = getOrAddSession(bVar.c, bVar.d);
        this.g = orAddSession.a;
        updateSessions(bVar);
        q8a.b bVar2 = bVar.d;
        if (bVar2 == null || !bVar2.isAd()) {
            return;
        }
        if (aVar != null && aVar.c == bVar.d.d && aVar.d != null && aVar.d.b == bVar.d.b && aVar.d.c == bVar.d.c) {
            return;
        }
        q8a.b bVar3 = bVar.d;
        this.e.onAdPlaybackStarted(bVar, getOrAddSession(bVar.c, new q8a.b(bVar3.a, bVar3.d)).a, orAddSession.a);
    }

    @Override // defpackage.lhc
    public synchronized boolean belongsToSession(zn.b bVar, String str) {
        a aVar = this.c.get(str);
        if (aVar == null) {
            return false;
        }
        aVar.maybeSetWindowSequenceNumber(bVar.c, bVar.d);
        return aVar.belongsToSession(bVar.c, bVar.d);
    }

    @Override // defpackage.lhc
    public synchronized void finishAllSessions(zn.b bVar) {
        lhc.a aVar;
        try {
            String str = this.g;
            if (str != null) {
                clearCurrentSession((a) r80.checkNotNull(this.c.get(str)));
            }
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.e && (aVar = this.e) != null) {
                    aVar.onSessionFinished(bVar, next.a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.lhc
    @l1b
    public synchronized String getActiveSessionId() {
        return this.g;
    }

    @Override // defpackage.lhc
    public synchronized String getSessionForMediaPeriodId(gcg gcgVar, q8a.b bVar) {
        return getOrAddSession(gcgVar.getPeriodByUid(bVar.a, this.b).c, bVar).a;
    }

    @Override // defpackage.lhc
    public void setListener(lhc.a aVar) {
        this.e = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    @Override // defpackage.lhc
    public synchronized void updateSessions(zn.b bVar) {
        zn.b bVar2;
        a aVar;
        r80.checkNotNull(this.e);
        if (bVar.b.isEmpty()) {
            return;
        }
        q8a.b bVar3 = bVar.d;
        if (bVar3 != null) {
            if (bVar3.d < getMinWindowSequenceNumber()) {
                return;
            }
            a aVar2 = this.c.get(this.g);
            if (aVar2 != null && aVar2.c == -1 && aVar2.b != bVar.c) {
                return;
            }
        }
        a orAddSession = getOrAddSession(bVar.c, bVar.d);
        if (this.g == null) {
            this.g = orAddSession.a;
        }
        q8a.b bVar4 = bVar.d;
        if (bVar4 != null && bVar4.isAd()) {
            q8a.b bVar5 = bVar.d;
            q8a.b bVar6 = new q8a.b(bVar5.a, bVar5.d, bVar5.b);
            a orAddSession2 = getOrAddSession(bVar.c, bVar6);
            if (!orAddSession2.e) {
                orAddSession2.e = true;
                bVar.b.getPeriodByUid(bVar.d.a, this.b);
                this.e.onSessionCreated(new zn.b(bVar.a, bVar.b, bVar.c, bVar6, Math.max(0L, x8h.usToMs(this.b.getAdGroupTimeUs(bVar.d.b)) + this.b.getPositionInWindowMs()), bVar.f, bVar.g, bVar.h, bVar.i, bVar.j), orAddSession2.a);
            }
        }
        if (orAddSession.e) {
            bVar2 = bVar;
            aVar = orAddSession;
        } else {
            aVar = orAddSession;
            aVar.e = true;
            bVar2 = bVar;
            this.e.onSessionCreated(bVar2, aVar.a);
        }
        if (aVar.a.equals(this.g) && !aVar.f) {
            aVar.f = true;
            this.e.onSessionActive(bVar2, aVar.a);
        }
    }

    @Override // defpackage.lhc
    public synchronized void updateSessionsWithDiscontinuity(zn.b bVar, int i2) {
        try {
            r80.checkNotNull(this.e);
            boolean z = i2 == 0;
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.isFinishedAtEventTime(bVar)) {
                    it.remove();
                    if (next.e) {
                        boolean zEquals = next.a.equals(this.g);
                        boolean z2 = z && zEquals && next.f;
                        if (zEquals) {
                            clearCurrentSession(next);
                        }
                        this.e.onSessionFinished(bVar, next.a, z2);
                    }
                }
            }
            updateCurrentSession(bVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.lhc
    public synchronized void updateSessionsWithTimelineChange(zn.b bVar) {
        try {
            r80.checkNotNull(this.e);
            gcg gcgVar = this.f;
            this.f = bVar.b;
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.tryResolvingToNewTimeline(gcgVar, this.f) || next.isFinishedAtEventTime(bVar)) {
                    it.remove();
                    if (next.e) {
                        if (next.a.equals(this.g)) {
                            clearCurrentSession(next);
                        }
                        this.e.onSessionFinished(bVar, next.a, false);
                    }
                }
            }
            updateCurrentSession(bVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public vr3(qqf<String> qqfVar) {
        this.d = qqfVar;
        this.a = new gcg.d();
        this.b = new gcg.b();
        this.c = new HashMap<>();
        this.f = gcg.a;
        this.h = -1L;
    }
}
