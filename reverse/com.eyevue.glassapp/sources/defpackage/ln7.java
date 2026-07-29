package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ln7 {
    public static final String f = "IndexBackfiller";
    public static final long g = TimeUnit.SECONDS.toMillis(15);
    public static final long h = TimeUnit.MINUTES.toMillis(1);
    public static final int i = 50;
    public final a a;
    public final k9c b;
    public final qqf<qn7> c;
    public final qqf<e09> d;
    public int e;

    public class a implements c6e {

        @l1b
        public ba0.b a;
        public final ba0 b;

        public a(ba0 ba0Var) {
            this.b = ba0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$scheduleBackfill$0() {
            x59.debug(ln7.f, "Documents written: %s", Integer.valueOf(ln7.this.backfill()));
            scheduleBackfill(ln7.h);
        }

        private void scheduleBackfill(long j) {
            this.a = this.b.enqueueAfterDelay(ba0.d.INDEX_BACKFILL, j, new Runnable() { // from class: kn7
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$scheduleBackfill$0();
                }
            });
        }

        @Override // defpackage.c6e
        public void start() {
            scheduleBackfill(ln7.g);
        }

        @Override // defpackage.c6e
        public void stop() {
            ba0.b bVar = this.a;
            if (bVar != null) {
                bVar.cancel();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ln7(k9c k9cVar, ba0 ba0Var, final j19 j19Var) {
        this(k9cVar, ba0Var, new qqf() { // from class: hn7
            @Override // defpackage.qqf
            public final Object get() {
                return j19Var.getIndexManagerForCurrentUser();
            }
        }, new qqf() { // from class: in7
            @Override // defpackage.qqf
            public final Object get() {
                return j19Var.getLocalDocumentsForCurrentUser();
            }
        });
        Objects.requireNonNull(j19Var);
    }

    private kg5.a getNewOffset(kg5.a aVar, d09 d09Var) {
        Iterator<Map.Entry<fb4, sa4>> it = d09Var.getDocuments().iterator();
        kg5.a aVar2 = aVar;
        while (it.hasNext()) {
            kg5.a aVarFromDocument = kg5.a.fromDocument(it.next().getValue());
            if (aVarFromDocument.compareTo(aVar2) > 0) {
                aVar2 = aVarFromDocument;
            }
        }
        return kg5.a.create(aVar2.getReadTime(), aVar2.getDocumentKey(), Math.max(d09Var.getBatchId(), aVar.getLargestBatchId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$backfill$0() {
        return Integer.valueOf(writeIndexEntries());
    }

    private int writeEntriesForCollectionGroup(String str, int i2) {
        qn7 qn7Var = this.c.get();
        e09 e09Var = this.d.get();
        kg5.a minOffset = qn7Var.getMinOffset(str);
        d09 d09VarH = e09Var.h(str, minOffset, i2);
        qn7Var.updateIndexEntries(d09VarH.getDocuments());
        kg5.a newOffset = getNewOffset(minOffset, d09VarH);
        x59.debug(f, "Updating offset: %s", newOffset);
        qn7Var.updateCollectionGroup(str, newOffset);
        return d09VarH.getDocuments().size();
    }

    private int writeIndexEntries() {
        qn7 qn7Var = this.c.get();
        HashSet hashSet = new HashSet();
        int iWriteEntriesForCollectionGroup = this.e;
        while (iWriteEntriesForCollectionGroup > 0) {
            String nextCollectionGroupToUpdate = qn7Var.getNextCollectionGroupToUpdate();
            if (nextCollectionGroupToUpdate == null || hashSet.contains(nextCollectionGroupToUpdate)) {
                break;
            }
            x59.debug(f, "Processing collection: %s", nextCollectionGroupToUpdate);
            iWriteEntriesForCollectionGroup -= writeEntriesForCollectionGroup(nextCollectionGroupToUpdate, iWriteEntriesForCollectionGroup);
            hashSet.add(nextCollectionGroupToUpdate);
        }
        return this.e - iWriteEntriesForCollectionGroup;
    }

    public int backfill() {
        return ((Integer) this.b.i("Backfill Indexes", new rqf() { // from class: jn7
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$backfill$0();
            }
        })).intValue();
    }

    @mkh
    public void d(int i2) {
        this.e = i2;
    }

    public a getScheduler() {
        return this.a;
    }

    public ln7(k9c k9cVar, ba0 ba0Var, qqf<qn7> qqfVar, qqf<e09> qqfVar2) {
        this.e = 50;
        this.b = k9cVar;
        this.a = new a(ba0Var);
        this.c = qqfVar;
        this.d = qqfVar2;
    }
}
