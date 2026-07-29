package com.google.firebase.firestore;

import android.app.Activity;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.c;
import com.google.firebase.firestore.core.ActivityScope;
import com.google.firebase.firestore.d;
import com.google.firebase.firestore.f;
import defpackage.cy4;
import defpackage.d3d;
import defpackage.d4d;
import defpackage.dqc;
import defpackage.dy3;
import defpackage.e7h;
import defpackage.fb4;
import defpackage.fn6;
import defpackage.i9f;
import defpackage.iod;
import defpackage.kx8;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l82;
import defpackage.n80;
import defpackage.o90;
import defpackage.q05;
import defpackage.qda;
import defpackage.qne;
import defpackage.sa4;
import defpackage.sih;
import defpackage.sp5;
import defpackage.tpc;
import defpackage.v8h;
import defpackage.vx4;
import defpackage.vx8;
import defpackage.y6f;
import defpackage.zg5;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public final fb4 a;
    public final FirebaseFirestore b;

    public c(fb4 fb4Var, FirebaseFirestore firebaseFirestore) {
        this.a = (fb4) dqc.checkNotNull(fb4Var);
        this.b = firebaseFirestore;
    }

    private vx8 addSnapshotListenerInternal(Executor executor, final cy4.b bVar, @l1b final Activity activity, final vx4<d> vx4Var) {
        final o90 o90Var = new o90(executor, new vx4() { // from class: tb4
            @Override // defpackage.vx4
            public final void onEvent(Object obj, f fVar) {
                this.a.lambda$addSnapshotListenerInternal$6(vx4Var, (sih) obj, fVar);
            }
        });
        final d3d d3dVarAsQuery = asQuery();
        return (vx8) this.b.o(new fn6() { // from class: ub4
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return c.lambda$addSnapshotListenerInternal$8(d3dVarAsQuery, bVar, o90Var, activity, (sp5) obj);
            }
        });
    }

    private d3d asQuery() {
        return d3d.atPath(this.a.getPath());
    }

    @kya
    private Task<d> getViaSnapshotListener(final i9f i9fVar) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        cy4.b bVar = new cy4.b();
        bVar.a = true;
        bVar.b = true;
        bVar.c = true;
        taskCompletionSource2.setResult(addSnapshotListenerInternal(q05.c, bVar, null, new vx4() { // from class: vb4
            @Override // defpackage.vx4
            public final void onEvent(Object obj, f fVar) {
                c.lambda$getViaSnapshotListener$5(taskCompletionSource, taskCompletionSource2, i9fVar, (d) obj, fVar);
            }
        }));
        return taskCompletionSource.getTask();
    }

    private static cy4.b internalOptions(qda qdaVar) {
        return internalOptions(qdaVar, kx8.DEFAULT);
    }

    public static c j(iod iodVar, FirebaseFirestore firebaseFirestore) {
        if (iodVar.length() % 2 == 0) {
            return new c(fb4.fromPath(iodVar), firebaseFirestore);
        }
        throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + iodVar.canonicalString() + " has " + iodVar.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSnapshotListenerInternal$6(vx4 vx4Var, sih sihVar, f fVar) {
        if (fVar != null) {
            vx4Var.onEvent(null, fVar);
            return;
        }
        n80.hardAssert(sihVar != null, "Got event without value or error set", new Object[0]);
        n80.hardAssert(sihVar.getDocuments().size() <= 1, "Too many documents returned on a document query", new Object[0]);
        sa4 document = sihVar.getDocuments().getDocument(this.a);
        vx4Var.onEvent(document != null ? d.a(this.b, document, sihVar.isFromCache(), sihVar.getMutatedKeys().contains(document.getKey())) : d.b(this.b, this.a, sihVar.isFromCache()), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addSnapshotListenerInternal$7(o90 o90Var, sp5 sp5Var, d4d d4dVar) {
        o90Var.mute();
        sp5Var.stopListening(d4dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ vx8 lambda$addSnapshotListenerInternal$8(d3d d3dVar, cy4.b bVar, final o90 o90Var, Activity activity, final sp5 sp5Var) {
        final d4d d4dVarListen = sp5Var.listen(d3dVar, bVar, o90Var);
        return ActivityScope.bind(activity, new vx8() { // from class: wb4
            @Override // defpackage.vx8
            public final void remove() {
                c.lambda$addSnapshotListenerInternal$7(o90Var, sp5Var, d4dVarListen);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$delete$2(List list, sp5 sp5Var) {
        return sp5Var.write(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$get$3(sp5 sp5Var) {
        return sp5Var.getDocumentFromLocalCache(this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ d lambda$get$4(Task task) throws Exception {
        sa4 sa4Var = (sa4) task.getResult();
        return new d(this.b, this.a, sa4Var, true, sa4Var != null && sa4Var.hasLocalMutations());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getViaSnapshotListener$5(TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, i9f i9fVar, d dVar, f fVar) {
        if (fVar != null) {
            taskCompletionSource.setException(fVar);
            return;
        }
        try {
            ((vx8) Tasks.await(taskCompletionSource2.getTask())).remove();
            if (!dVar.exists() && dVar.getMetadata().isFromCache()) {
                taskCompletionSource.setException(new f("Failed to get document because the client is offline.", f.a.UNAVAILABLE));
            } else if (dVar.exists() && dVar.getMetadata().isFromCache() && i9fVar == i9f.SERVER) {
                taskCompletionSource.setException(new f("Failed to get document from server. (However, this document does exist in the local cache. Run again without setting source to SERVER to retrieve the cached document.)", f.a.UNAVAILABLE));
            } else {
                taskCompletionSource.setResult(dVar);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw n80.fail(e, "Failed to register a listener for a single document", new Object[0]);
        } catch (ExecutionException e2) {
            throw n80.fail(e2, "Failed to register a listener for a single document", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$set$0(List list, sp5 sp5Var) {
        return sp5Var.write(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$update$1(List list, sp5 sp5Var) {
        return sp5Var.write(list);
    }

    @kya
    public vx8 addSnapshotListener(@kya vx4<d> vx4Var) {
        return addSnapshotListener(qda.EXCLUDE, vx4Var);
    }

    @kya
    public l82 collection(@kya String str) {
        dqc.checkNotNull(str, "Provided collection path must not be null.");
        return new l82(this.a.getPath().append(iod.fromString(str)), this.b);
    }

    @kya
    public Task<Void> delete() {
        final List listSingletonList = Collections.singletonList(new dy3(this.a, tpc.c));
        return ((Task) this.b.o(new fn6() { // from class: nb4
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return c.lambda$delete$2(listSingletonList, (sp5) obj);
            }
        })).continueWith(q05.c, v8h.voidErrorTransformer());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a.equals(cVar.a) && this.b.equals(cVar.b);
    }

    @kya
    public Task<d> get() {
        return get(i9f.DEFAULT);
    }

    @kya
    public FirebaseFirestore getFirestore() {
        return this.b;
    }

    @kya
    public String getId() {
        return this.a.getDocumentId();
    }

    @kya
    public l82 getParent() {
        return new l82(this.a.getCollectionPath(), this.b);
    }

    @kya
    public String getPath() {
        return this.a.getPath().canonicalString();
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public fb4 k() {
        return this.a;
    }

    @kya
    public Task<Void> set(@kya Object obj) {
        return set(obj, qne.c);
    }

    @kya
    public Task<Void> update(@kya Map<String, Object> map) {
        return update(this.b.q().parseUpdateData(map));
    }

    private static cy4.b internalOptions(qda qdaVar, kx8 kx8Var) {
        cy4.b bVar = new cy4.b();
        qda qdaVar2 = qda.INCLUDE;
        bVar.a = qdaVar == qdaVar2;
        bVar.b = qdaVar == qdaVar2;
        bVar.c = false;
        bVar.d = kx8Var;
        return bVar;
    }

    @kya
    public vx8 addSnapshotListener(@kya Executor executor, @kya vx4<d> vx4Var) {
        return addSnapshotListener(executor, qda.EXCLUDE, vx4Var);
    }

    @kya
    public Task<d> get(@kya i9f i9fVar) {
        return i9fVar == i9f.CACHE ? ((Task) this.b.o(new fn6() { // from class: rb4
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$get$3((sp5) obj);
            }
        })).continueWith(q05.c, new Continuation() { // from class: sb4
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$get$4(task);
            }
        }) : getViaSnapshotListener(i9fVar);
    }

    @kya
    public Task<Void> set(@kya Object obj, @kya qne qneVar) {
        dqc.checkNotNull(obj, "Provided data must not be null.");
        dqc.checkNotNull(qneVar, "Provided options must not be null.");
        final List listSingletonList = Collections.singletonList((qneVar.a() ? this.b.q().parseMergeData(obj, qneVar.getFieldMask()) : this.b.q().parseSetData(obj)).toMutation(this.a, tpc.c));
        return ((Task) this.b.o(new fn6() { // from class: pb4
            @Override // defpackage.fn6
            public final Object apply(Object obj2) {
                return c.lambda$set$0(listSingletonList, (sp5) obj2);
            }
        })).continueWith(q05.c, v8h.voidErrorTransformer());
    }

    @kya
    public vx8 addSnapshotListener(@kya Activity activity, @kya vx4<d> vx4Var) {
        return addSnapshotListener(activity, qda.EXCLUDE, vx4Var);
    }

    @kya
    public Task<Void> update(@kya String str, @l1b Object obj, Object... objArr) {
        return update(this.b.q().parseUpdateData(v8h.collectUpdateArguments(1, str, obj, objArr)));
    }

    @kya
    public vx8 addSnapshotListener(@kya qda qdaVar, @kya vx4<d> vx4Var) {
        return addSnapshotListener(q05.b, qdaVar, vx4Var);
    }

    @kya
    public vx8 addSnapshotListener(@kya Executor executor, @kya qda qdaVar, @kya vx4<d> vx4Var) {
        dqc.checkNotNull(executor, "Provided executor must not be null.");
        dqc.checkNotNull(qdaVar, "Provided MetadataChanges value must not be null.");
        dqc.checkNotNull(vx4Var, "Provided EventListener must not be null.");
        return addSnapshotListenerInternal(executor, internalOptions(qdaVar), null, vx4Var);
    }

    @kya
    public Task<Void> update(@kya zg5 zg5Var, @l1b Object obj, Object... objArr) {
        return update(this.b.q().parseUpdateData(v8h.collectUpdateArguments(1, zg5Var, obj, objArr)));
    }

    @kya
    public vx8 addSnapshotListener(@kya Activity activity, @kya qda qdaVar, @kya vx4<d> vx4Var) {
        dqc.checkNotNull(activity, "Provided activity must not be null.");
        dqc.checkNotNull(qdaVar, "Provided MetadataChanges value must not be null.");
        dqc.checkNotNull(vx4Var, "Provided EventListener must not be null.");
        return addSnapshotListenerInternal(q05.b, internalOptions(qdaVar), activity, vx4Var);
    }

    private Task<Void> update(@kya e7h.e eVar) {
        final List listSingletonList = Collections.singletonList(eVar.toMutation(this.a, tpc.exists(true)));
        return ((Task) this.b.o(new fn6() { // from class: qb4
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return c.lambda$update$1(listSingletonList, (sp5) obj);
            }
        })).continueWith(q05.c, v8h.voidErrorTransformer());
    }

    @kya
    public vx8 addSnapshotListener(@kya y6f y6fVar, @kya vx4<d> vx4Var) {
        dqc.checkNotNull(y6fVar, "Provided options value must not be null.");
        dqc.checkNotNull(vx4Var, "Provided EventListener must not be null.");
        return addSnapshotListenerInternal(y6fVar.getExecutor(), internalOptions(y6fVar.getMetadataChanges(), y6fVar.getSource()), y6fVar.getActivity(), vx4Var);
    }
}
