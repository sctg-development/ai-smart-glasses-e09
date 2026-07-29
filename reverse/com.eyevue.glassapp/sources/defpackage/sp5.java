package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.a;
import com.google.firebase.firestore.f;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class sp5 {
    public static final String m = "FirestoreClient";
    public static final int n = 100;
    public final ih3 a;
    public final n83<c7h> b;
    public final n83<String> c;
    public final ba0 d;
    public final mg1 e;
    public k9c f;
    public j19 g;
    public ugd h;
    public wsf i;
    public cy4 j;

    @l1b
    public c6e k;

    @l1b
    public c6e l;

    public sp5(final Context context, ih3 ih3Var, n83<c7h> n83Var, n83<String> n83Var2, final ba0 ba0Var, @l1b final a07 a07Var, final hk2 hk2Var) {
        this.a = ih3Var;
        this.b = n83Var;
        this.c = n83Var2;
        this.d = ba0Var;
        this.e = new mg1(new lgd(ih3Var.getDatabaseId()));
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ba0Var.enqueueAndForget(new Runnable() { // from class: dp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0(taskCompletionSource, context, hk2Var, a07Var);
            }
        });
        n83Var.setChangeListener(new rx8() { // from class: fp5
            @Override // defpackage.rx8
            public final void onValue(Object obj) {
                this.a.lambda$new$2(atomicBoolean, taskCompletionSource, ba0Var, (c7h) obj);
            }
        });
        n83Var2.setChangeListener(new rx8() { // from class: gp5
            @Override // defpackage.rx8
            public final void onValue(Object obj) {
                sp5.lambda$new$3((String) obj);
            }
        });
    }

    private void initialize(Context context, c7h c7hVar, hk2 hk2Var, a07 a07Var) {
        x59.debug(m, "Initializing. user=%s", c7hVar.getUid());
        hk2Var.initialize(new hk2.a(context, this.d, this.a, c7hVar, 100, this.b, this.c, a07Var));
        this.f = hk2Var.getPersistence();
        this.l = hk2Var.getGarbageCollectionScheduler();
        this.g = hk2Var.getLocalStore();
        this.h = hk2Var.getRemoteStore();
        this.i = hk2Var.getSyncEngine();
        this.j = hk2Var.getEventManager();
        ln7 indexBackfiller = hk2Var.getIndexBackfiller();
        c6e c6eVar = this.l;
        if (c6eVar != null) {
            c6eVar.start();
        }
        if (indexBackfiller != null) {
            ln7.a scheduler = indexBackfiller.getScheduler();
            this.k = scheduler;
            scheduler.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSnapshotsInSyncListener$18(vx4 vx4Var) {
        this.j.addSnapshotsInSyncListener(vx4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureFieldIndexes$21(List list) {
        this.g.configureFieldIndexes(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteAllFieldIndexes$23() {
        this.g.deleteAllFieldIndexes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$disableNetwork$4() {
        this.h.disableNetwork();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enableNetwork$5() {
        this.h.enableNetwork();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ sa4 lambda$getDocumentFromLocalCache$10(Task task) throws Exception {
        sa4 sa4Var = (sa4) task.getResult();
        if (sa4Var.isFoundDocument()) {
            return sa4Var;
        }
        if (sa4Var.isNoDocument()) {
            return null;
        }
        throw new f("Failed to get document from cache. (However, this document may exist on the server. Run again without setting source to CACHE to attempt to retrieve the document from the server.)", f.a.UNAVAILABLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ sa4 lambda$getDocumentFromLocalCache$9(fb4 fb4Var) throws Exception {
        return this.g.readDocument(fb4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ sih lambda$getDocumentsFromLocalCache$11(d3d d3dVar) throws Exception {
        g4d g4dVarExecuteQuery = this.g.executeQuery(d3dVar, true);
        nfh nfhVar = new nfh(d3dVar, g4dVarExecuteQuery.getRemoteKeys());
        return nfhVar.applyChanges(nfhVar.computeDocChanges(g4dVarExecuteQuery.getDocuments())).getSnapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getNamedQuery$20(String str, TaskCompletionSource taskCompletionSource) {
        ksa namedQuery = this.g.getNamedQuery(str);
        if (namedQuery == null) {
            taskCompletionSource.setResult(null);
        } else {
            lxf target = namedQuery.getBundledQuery().getTarget();
            taskCompletionSource.setResult(new d3d(target.getPath(), target.getCollectionGroup(), target.getFilters(), target.getOrderBy(), target.getLimit(), namedQuery.getBundledQuery().getLimitType(), target.getStartAt(), target.getEndAt()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$listen$7(d4d d4dVar) {
        this.j.addQueryListener(d4dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadBundle$19(lg1 lg1Var, cz8 cz8Var) {
        this.i.loadBundle(lg1Var, cz8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(TaskCompletionSource taskCompletionSource, Context context, hk2 hk2Var, a07 a07Var) {
        try {
            initialize(context, (c7h) Tasks.await(taskCompletionSource.getTask()), hk2Var, a07Var);
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(c7h c7hVar) {
        n80.hardAssert(this.i != null, "SyncEngine not yet initialized", new Object[0]);
        x59.debug(m, "Credential changed. Current user: %s", c7hVar.getUid());
        this.i.handleCredentialChange(c7hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(AtomicBoolean atomicBoolean, TaskCompletionSource taskCompletionSource, ba0 ba0Var, final c7h c7hVar) {
        if (!atomicBoolean.compareAndSet(false, true)) {
            ba0Var.enqueueAndForget(new Runnable() { // from class: zo5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$1(c7hVar);
                }
            });
        } else {
            n80.hardAssert(!taskCompletionSource.getTask().isComplete(), "Already fulfilled first user task", new Object[0]);
            taskCompletionSource.setResult(c7hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$3(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeSnapshotsInSyncListener$24(vx4 vx4Var) {
        this.j.removeSnapshotsInSyncListener(vx4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runAggregateQuery$16(d3d d3dVar, List list, final TaskCompletionSource taskCompletionSource) {
        this.i.runAggregateQuery(d3dVar, list).addOnSuccessListener(new OnSuccessListener() { // from class: np5
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                taskCompletionSource.setResult((Map) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: op5
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                taskCompletionSource.setException(exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIndexAutoCreationEnabled$22(boolean z) {
        this.g.setIndexAutoCreationEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopListening$8(d4d d4dVar) {
        this.j.removeQueryListener(d4dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$terminate$6() {
        this.h.shutdown();
        this.f.shutdown();
        c6e c6eVar = this.l;
        if (c6eVar != null) {
            c6eVar.stop();
        }
        c6e c6eVar2 = this.k;
        if (c6eVar2 != null) {
            c6eVar2.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$transaction$13(rmg rmgVar, fn6 fn6Var) throws Exception {
        return this.i.transaction(this.d, rmgVar, fn6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$waitForPendingWrites$17(TaskCompletionSource taskCompletionSource) {
        this.i.registerPendingWritesTask(taskCompletionSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$write$12(List list, TaskCompletionSource taskCompletionSource) {
        this.i.writeMutations(list, taskCompletionSource);
    }

    private void verifyNotTerminated() {
        if (isTerminated()) {
            throw new IllegalStateException("The client has already been terminated");
        }
    }

    public void addSnapshotsInSyncListener(final vx4<Void> vx4Var) {
        verifyNotTerminated();
        this.d.enqueueAndForget(new Runnable() { // from class: xo5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addSnapshotsInSyncListener$18(vx4Var);
            }
        });
    }

    public Task<Void> configureFieldIndexes(final List<kg5> list) {
        verifyNotTerminated();
        return this.d.enqueue(new Runnable() { // from class: ap5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$configureFieldIndexes$21(list);
            }
        });
    }

    public void deleteAllFieldIndexes() {
        verifyNotTerminated();
        this.d.enqueueAndForget(new Runnable() { // from class: rp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$deleteAllFieldIndexes$23();
            }
        });
    }

    public Task<Void> disableNetwork() {
        verifyNotTerminated();
        return this.d.enqueue(new Runnable() { // from class: hp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$disableNetwork$4();
            }
        });
    }

    public Task<Void> enableNetwork() {
        verifyNotTerminated();
        return this.d.enqueue(new Runnable() { // from class: bp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$enableNetwork$5();
            }
        });
    }

    @nrf({"TaskMainThread"})
    public Task<sa4> getDocumentFromLocalCache(final fb4 fb4Var) {
        verifyNotTerminated();
        return this.d.enqueue(new Callable() { // from class: vo5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$getDocumentFromLocalCache$9(fb4Var);
            }
        }).continueWith(new Continuation() { // from class: wo5
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return sp5.lambda$getDocumentFromLocalCache$10(task);
            }
        });
    }

    public Task<sih> getDocumentsFromLocalCache(final d3d d3dVar) {
        verifyNotTerminated();
        return this.d.enqueue(new Callable() { // from class: to5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$getDocumentsFromLocalCache$11(d3dVar);
            }
        });
    }

    public Task<d3d> getNamedQuery(final String str) {
        verifyNotTerminated();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.enqueueAndForget(new Runnable() { // from class: lp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$getNamedQuery$20(str, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    public boolean isTerminated() {
        return this.d.isShuttingDown();
    }

    public d4d listen(d3d d3dVar, cy4.b bVar, vx4<sih> vx4Var) {
        verifyNotTerminated();
        final d4d d4dVar = new d4d(d3dVar, bVar, vx4Var);
        this.d.enqueueAndForget(new Runnable() { // from class: ip5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$listen$7(d4dVar);
            }
        });
        return d4dVar;
    }

    public void loadBundle(InputStream inputStream, final cz8 cz8Var) {
        verifyNotTerminated();
        final lg1 lg1Var = new lg1(this.e, inputStream);
        this.d.enqueueAndForget(new Runnable() { // from class: uo5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$loadBundle$19(lg1Var, cz8Var);
            }
        });
    }

    public void removeSnapshotsInSyncListener(final vx4<Void> vx4Var) {
        this.d.enqueueAndForget(new Runnable() { // from class: kp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$removeSnapshotsInSyncListener$24(vx4Var);
            }
        });
    }

    @nrf({"TaskMainThread"})
    public Task<Map<String, fah>> runAggregateQuery(final d3d d3dVar, final List<a> list) {
        verifyNotTerminated();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.enqueueAndForget(new Runnable() { // from class: jp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$runAggregateQuery$16(d3dVar, list, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    public void setIndexAutoCreationEnabled(final boolean z) {
        verifyNotTerminated();
        this.d.enqueueAndForget(new Runnable() { // from class: pp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setIndexAutoCreationEnabled$22(z);
            }
        });
    }

    public void stopListening(final d4d d4dVar) {
        this.d.enqueueAndForget(new Runnable() { // from class: mp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stopListening$8(d4dVar);
            }
        });
    }

    public Task<Void> terminate() {
        this.b.removeChangeListener();
        this.c.removeChangeListener();
        return this.d.enqueueAndInitiateShutdown(new Runnable() { // from class: cp5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$terminate$6();
            }
        });
    }

    public <TResult> Task<TResult> transaction(final rmg rmgVar, final fn6<mmg, Task<TResult>> fn6Var) {
        verifyNotTerminated();
        return ba0.callTask(this.d.getExecutor(), new Callable() { // from class: qp5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$transaction$13(rmgVar, fn6Var);
            }
        });
    }

    public Task<Void> waitForPendingWrites() {
        verifyNotTerminated();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.enqueueAndForget(new Runnable() { // from class: yo5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$waitForPendingWrites$17(taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    public Task<Void> write(final List<wqa> list) {
        verifyNotTerminated();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.enqueueAndForget(new Runnable() { // from class: ep5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$write$12(list, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }
}
