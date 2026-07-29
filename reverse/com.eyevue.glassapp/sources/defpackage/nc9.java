package defpackage;

import android.util.SparseArray;
import java.util.Comparator;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class nc9 {
    public static final long c;
    public static final long d;
    public final jc9 a;
    public final b b;

    public class a implements c6e {
        public final ba0 a;
        public final j19 b;
        public boolean c = false;

        @l1b
        public ba0.b d;

        public a(ba0 ba0Var, j19 j19Var) {
            this.a = ba0Var;
            this.b = j19Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$scheduleGC$0() {
            this.b.collectGarbage(nc9.this);
            this.c = true;
            scheduleGC();
        }

        private void scheduleGC() {
            this.d = this.a.enqueueAfterDelay(ba0.d.GARBAGE_COLLECTION, this.c ? nc9.d : nc9.c, new Runnable() { // from class: mc9
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$scheduleGC$0();
                }
            });
        }

        @Override // defpackage.c6e
        public void start() {
            if (nc9.this.b.a != -1) {
                scheduleGC();
            }
        }

        @Override // defpackage.c6e
        public void stop() {
            ba0.b bVar = this.d;
            if (bVar != null) {
                bVar.cancel();
            }
        }
    }

    public static class b {
        public static final long d = -1;
        public static final long e = 104857600;
        public static final int f = 10;
        public static final int g = 1000;
        public long a;
        public int b;
        public final int c;

        public b(long j, int i, int i2) {
            this.a = j;
            this.b = i;
            this.c = i2;
        }

        public static b Default() {
            return new b(104857600L, 10, 1000);
        }

        public static b Disabled() {
            return new b(-1L, 0, 0);
        }

        public static b WithCacheSizeBytes(long j) {
            return new b(j, 10, 1000);
        }
    }

    public static class c {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public c(boolean z, int i, int i2, int i3) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }

        public static c a() {
            return new c(false, 0, 0, 0);
        }

        public int getDocumentsRemoved() {
            return this.d;
        }

        public int getSequenceNumbersCollected() {
            return this.b;
        }

        public int getTargetsRemoved() {
            return this.c;
        }

        public boolean hasRun() {
            return this.a;
        }
    }

    public static class d {
        public static final Comparator<Long> c = new Comparator() { // from class: oc9
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return nc9.d.lambda$static$0((Long) obj, (Long) obj2);
            }
        };
        public final PriorityQueue<Long> a;
        public final int b;

        public d(int i) {
            this.b = i;
            this.a = new PriorityQueue<>(i, c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$static$0(Long l, Long l2) {
            return l2.compareTo(l);
        }

        public void b(Long l) {
            if (this.a.size() < this.b) {
                this.a.add(l);
                return;
            }
            if (l.longValue() < this.a.peek().longValue()) {
                this.a.poll();
                this.a.add(l);
            }
        }

        public long c() {
            return this.a.peek().longValue();
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        c = timeUnit.toMillis(1L);
        d = timeUnit.toMillis(5L);
    }

    public nc9(jc9 jc9Var, b bVar) {
        this.a = jc9Var;
        this.b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getNthSequenceNumber$0(d dVar, wxf wxfVar) {
        dVar.b(Long.valueOf(wxfVar.getSequenceNumber()));
    }

    private c runGarbageCollection(SparseArray<?> sparseArray) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iE = e(this.b.b);
        if (iE > this.b.c) {
            x59.debug("LruGarbageCollector", "Capping sequence numbers to collect down to the maximum of " + this.b.c + " from " + iE, new Object[0]);
            iE = this.b.c;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long jH = h(iE);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        int iJ = j(jH, sparseArray);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        int i = i(jH);
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        if (x59.isDebugEnabled()) {
            StringBuilder sb = new StringBuilder();
            sb.append("LRU Garbage Collection:\n\tCounted targets in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms\n");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "\tDetermined least recently used %d sequence numbers in %dms\n", Integer.valueOf(iE), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2)));
            x59.debug("LruGarbageCollector", ((sb.toString() + String.format(locale, "\tRemoved %d targets in %dms\n", Integer.valueOf(iJ), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3))) + String.format(locale, "\tRemoved %d documents in %dms\n", Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis4))) + String.format(locale, "Total Duration: %dms", Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis)), new Object[0]);
        }
        return new c(true, iE, iJ, i);
    }

    public int e(int i) {
        return (int) ((i / 100.0f) * this.a.getSequenceNumberCount());
    }

    public c f(SparseArray<?> sparseArray) {
        if (this.b.a == -1) {
            x59.debug("LruGarbageCollector", "Garbage collection skipped; disabled", new Object[0]);
            return c.a();
        }
        long jG = g();
        if (jG >= this.b.a) {
            return runGarbageCollection(sparseArray);
        }
        x59.debug("LruGarbageCollector", "Garbage collection skipped; Cache size " + jG + " is lower than threshold " + this.b.a, new Object[0]);
        return c.a();
    }

    public long g() {
        return this.a.getByteSize();
    }

    public long h(int i) {
        if (i == 0) {
            return -1L;
        }
        final d dVar = new d(i);
        this.a.forEachTarget(new ru2() { // from class: kc9
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                nc9.lambda$getNthSequenceNumber$0(dVar, (wxf) obj);
            }
        });
        this.a.forEachOrphanedDocumentSequenceNumber(new ru2() { // from class: lc9
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                dVar.b((Long) obj);
            }
        });
        return dVar.c();
    }

    public int i(long j) {
        return this.a.removeOrphanedDocuments(j);
    }

    public int j(long j, SparseArray<?> sparseArray) {
        return this.a.removeTargets(j, sparseArray);
    }

    public a newScheduler(ba0 ba0Var, j19 j19Var) {
        return new a(ba0Var, j19Var);
    }

    public nc9 withNewThreshold(long j) {
        b bVar = this.b;
        bVar.a = j;
        bVar.b = 100;
        return this;
    }
}
