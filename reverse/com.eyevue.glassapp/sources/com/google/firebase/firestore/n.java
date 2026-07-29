package com.google.firebase.firestore;

import android.app.Activity;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.core.ActivityScope;
import com.google.firebase.firestore.f;
import com.google.firebase.firestore.n;
import com.google.firebase.firestore.p;
import defpackage.ale;
import defpackage.bn2;
import defpackage.cy4;
import defpackage.d3d;
import defpackage.d4d;
import defpackage.dqc;
import defpackage.fah;
import defpackage.fb4;
import defpackage.fn6;
import defpackage.hg5;
import defpackage.i9f;
import defpackage.iod;
import defpackage.k70;
import defpackage.kx8;
import defpackage.kya;
import defpackage.l1b;
import defpackage.n80;
import defpackage.na1;
import defpackage.o90;
import defpackage.q05;
import defpackage.qda;
import defpackage.rc4;
import defpackage.rqb;
import defpackage.sa4;
import defpackage.sih;
import defpackage.sp5;
import defpackage.tj5;
import defpackage.v8h;
import defpackage.vx4;
import defpackage.vx8;
import defpackage.wah;
import defpackage.y6f;
import defpackage.yg5;
import defpackage.yi;
import defpackage.zg5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class n {
    public final d3d a;
    public final FirebaseFirestore b;

    public class a extends ArrayList<com.google.firebase.firestore.a> {
        public final /* synthetic */ com.google.firebase.firestore.a a;

        public a(com.google.firebase.firestore.a aVar) {
            this.a = aVar;
            add(aVar);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[hg5.b.values().length];
            a = iArr;
            try {
                iArr[hg5.b.NOT_EQUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[hg5.b.ARRAY_CONTAINS_ANY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[hg5.b.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[hg5.b.NOT_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum c {
        ASCENDING,
        DESCENDING
    }

    public n(d3d d3dVar, FirebaseFirestore firebaseFirestore) {
        this.a = (d3d) dqc.checkNotNull(d3dVar);
        this.b = (FirebaseFirestore) dqc.checkNotNull(firebaseFirestore);
    }

    private vx8 addSnapshotListenerInternal(Executor executor, final cy4.b bVar, @l1b final Activity activity, final vx4<p> vx4Var) {
        validateHasExplicitOrderByForLimitToLast();
        final o90 o90Var = new o90(executor, new vx4() { // from class: x2d
            @Override // defpackage.vx4
            public final void onEvent(Object obj, f fVar) {
                this.a.lambda$addSnapshotListenerInternal$3(vx4Var, (sih) obj, fVar);
            }
        });
        return (vx8) this.b.o(new fn6() { // from class: y2d
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$addSnapshotListenerInternal$5(bVar, o90Var, activity, (sp5) obj);
            }
        });
    }

    private na1 boundFromDocumentSnapshot(String str, d dVar, boolean z) {
        dqc.checkNotNull(dVar, "Provided snapshot must not be null.");
        if (!dVar.exists()) {
            throw new IllegalArgumentException("Can't use a DocumentSnapshot for a document that doesn't exist for " + str + "().");
        }
        sa4 sa4VarC = dVar.c();
        ArrayList arrayList = new ArrayList();
        for (rqb rqbVar : this.a.getNormalizedOrderBy()) {
            if (rqbVar.getField().equals(yg5.b)) {
                arrayList.add(wah.refValue(this.b.p(), sa4VarC.getKey()));
            } else {
                fah field = sa4VarC.getField(rqbVar.getField());
                if (ale.isServerTimestamp(field)) {
                    throw new IllegalArgumentException("Invalid query. You are trying to start or end a query using a document for which the field '" + rqbVar.getField() + "' is an uncommitted server timestamp. (Since the value of this field is unknown, you cannot start/end a query with it.)");
                }
                if (field == null) {
                    throw new IllegalArgumentException("Invalid query. You are trying to start or end a query using a document for which the field '" + rqbVar.getField() + "' (used as the orderBy) does not exist.");
                }
                arrayList.add(field);
            }
        }
        return new na1(arrayList, z);
    }

    private na1 boundFromFields(String str, Object[] objArr, boolean z) {
        List<rqb> explicitOrderBy = this.a.getExplicitOrderBy();
        if (objArr.length > explicitOrderBy.size()) {
            throw new IllegalArgumentException("Too many arguments provided to " + str + "(). The number of arguments must be less than or equal to the number of orderBy() clauses.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (!explicitOrderBy.get(i).getField().equals(yg5.b)) {
                arrayList.add(this.b.q().parseQueryValue(obj));
            } else {
                if (!(obj instanceof String)) {
                    throw new IllegalArgumentException("Invalid query. Expected a string for document ID in " + str + "(), but got " + obj + ".");
                }
                String str2 = (String) obj;
                if (!this.a.isCollectionGroupQuery() && str2.contains(rc4.b)) {
                    throw new IllegalArgumentException("Invalid query. When querying a collection and ordering by FieldPath.documentId(), the value passed to " + str + "() must be a plain document ID, but '" + str2 + "' contains a slash.");
                }
                iod iodVarAppend = this.a.getPath().append(iod.fromString(str2));
                if (!fb4.isDocumentKey(iodVarAppend)) {
                    throw new IllegalArgumentException("Invalid query. When querying a collection group and ordering by FieldPath.documentId(), the value passed to " + str + "() must result in a valid document path, but '" + iodVarAppend + "' is not because it contains an odd number of segments.");
                }
                arrayList.add(wah.refValue(this.b.p(), fb4.fromPath(iodVarAppend)));
            }
        }
        return new na1(arrayList, z);
    }

    private List<hg5.b> conflictingOps(hg5.b bVar) {
        int i = b.a[bVar.ordinal()];
        if (i == 1) {
            return Arrays.asList(hg5.b.NOT_EQUAL, hg5.b.NOT_IN);
        }
        if (i == 2 || i == 3) {
            return Arrays.asList(hg5.b.NOT_IN);
        }
        return i != 4 ? new ArrayList() : Arrays.asList(hg5.b.ARRAY_CONTAINS_ANY, hg5.b.IN, hg5.b.NOT_IN, hg5.b.NOT_EQUAL);
    }

    @l1b
    private hg5.b findOpInsideFilters(List<tj5> list, List<hg5.b> list2) {
        Iterator<tj5> it = list.iterator();
        while (it.hasNext()) {
            for (hg5 hg5Var : it.next().getFlattenedFilters()) {
                if (list2.contains(hg5Var.getOperator())) {
                    return hg5Var.getOperator();
                }
            }
        }
        return null;
    }

    private Task<p> getViaSnapshotListener(final i9f i9fVar) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        cy4.b bVar = new cy4.b();
        bVar.a = true;
        bVar.b = true;
        bVar.c = true;
        taskCompletionSource2.setResult(addSnapshotListenerInternal(q05.c, bVar, null, new vx4() { // from class: z2d
            @Override // defpackage.vx4
            public final void onEvent(Object obj, f fVar) {
                n.lambda$getViaSnapshotListener$2(taskCompletionSource, taskCompletionSource2, i9fVar, (p) obj, fVar);
            }
        }));
        return taskCompletionSource.getTask();
    }

    private static cy4.b internalOptions(qda qdaVar) {
        return internalOptions(qdaVar, kx8.DEFAULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSnapshotListenerInternal$3(vx4 vx4Var, sih sihVar, f fVar) {
        if (fVar != null) {
            vx4Var.onEvent(null, fVar);
        } else {
            n80.hardAssert(sihVar != null, "Got event without value or error set", new Object[0]);
            vx4Var.onEvent(new p(this, sihVar, this.b), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addSnapshotListenerInternal$4(o90 o90Var, sp5 sp5Var, d4d d4dVar) {
        o90Var.mute();
        sp5Var.stopListening(d4dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ vx8 lambda$addSnapshotListenerInternal$5(cy4.b bVar, final o90 o90Var, Activity activity, final sp5 sp5Var) {
        final d4d d4dVarListen = sp5Var.listen(this.a, bVar, o90Var);
        return ActivityScope.bind(activity, new vx8() { // from class: c3d
            @Override // defpackage.vx8
            public final void remove() {
                n.lambda$addSnapshotListenerInternal$4(o90Var, sp5Var, d4dVarListen);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$get$0(sp5 sp5Var) {
        return sp5Var.getDocumentsFromLocalCache(this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p lambda$get$1(Task task) throws Exception {
        return new p(new n(this.a, this.b), (sih) task.getResult(), this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getViaSnapshotListener$2(TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, i9f i9fVar, p pVar, f fVar) {
        if (fVar != null) {
            taskCompletionSource.setException(fVar);
            return;
        }
        try {
            ((vx8) Tasks.await(taskCompletionSource2.getTask())).remove();
            if (pVar.getMetadata().isFromCache() && i9fVar == i9f.SERVER) {
                taskCompletionSource.setException(new f("Failed to get documents from server. (However, these documents may exist in the local cache. Run again without setting source to SERVER to retrieve the cached documents.)", f.a.UNAVAILABLE));
            } else {
                taskCompletionSource.setResult(pVar);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw n80.fail(e, "Failed to register a listener for a query result", new Object[0]);
        } catch (ExecutionException e2) {
            throw n80.fail(e2, "Failed to register a listener for a query result", new Object[0]);
        }
    }

    private tj5 parseCompositeFilter(e.a aVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<e> it = aVar.getFilters().iterator();
        while (it.hasNext()) {
            tj5 filter = parseFilter(it.next());
            if (!filter.getFilters().isEmpty()) {
                arrayList.add(filter);
            }
        }
        return arrayList.size() == 1 ? (tj5) arrayList.get(0) : new bn2(arrayList, aVar.getOperator());
    }

    private fah parseDocumentIdValue(Object obj) {
        if (!(obj instanceof String)) {
            if (obj instanceof com.google.firebase.firestore.c) {
                return wah.refValue(getFirestore().p(), ((com.google.firebase.firestore.c) obj).k());
            }
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid String or DocumentReference, but it was of type: " + v8h.typeName(obj));
        }
        String str = (String) obj;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid document ID, but it was an empty string.");
        }
        if (!this.a.isCollectionGroupQuery() && str.contains(rc4.b)) {
            throw new IllegalArgumentException("Invalid query. When querying a collection by FieldPath.documentId() you must provide a plain document ID, but '" + str + "' contains a '/' character.");
        }
        iod iodVarAppend = this.a.getPath().append(iod.fromString(str));
        if (fb4.isDocumentKey(iodVarAppend)) {
            return wah.refValue(getFirestore().p(), fb4.fromPath(iodVarAppend));
        }
        throw new IllegalArgumentException("Invalid query. When querying a collection group by FieldPath.documentId(), the value provided must result in a valid document path, but '" + iodVarAppend + "' is not because it has an odd number of segments (" + iodVarAppend.length() + ").");
    }

    private hg5 parseFieldFilter(e.b bVar) {
        fah queryValue;
        zg5 field = bVar.getField();
        hg5.b operator = bVar.getOperator();
        Object value = bVar.getValue();
        dqc.checkNotNull(field, "Provided field path must not be null.");
        dqc.checkNotNull(operator, "Provided op must not be null.");
        if (!field.b().isKeyField()) {
            hg5.b bVar2 = hg5.b.IN;
            if (operator == bVar2 || operator == hg5.b.NOT_IN || operator == hg5.b.ARRAY_CONTAINS_ANY) {
                validateDisjunctiveFilterElements(value, operator);
            }
            queryValue = this.b.q().parseQueryValue(value, operator == bVar2 || operator == hg5.b.NOT_IN);
        } else {
            if (operator == hg5.b.ARRAY_CONTAINS || operator == hg5.b.ARRAY_CONTAINS_ANY) {
                throw new IllegalArgumentException("Invalid query. You can't perform '" + operator.toString() + "' queries on FieldPath.documentId().");
            }
            if (operator == hg5.b.IN || operator == hg5.b.NOT_IN) {
                validateDisjunctiveFilterElements(value, operator);
                k70.b bVarNewBuilder = k70.newBuilder();
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    bVarNewBuilder.addValues(parseDocumentIdValue(it.next()));
                }
                queryValue = fah.newBuilder().setArrayValue(bVarNewBuilder).build();
            } else {
                queryValue = parseDocumentIdValue(value);
            }
        }
        return hg5.create(field.b(), operator, queryValue);
    }

    private tj5 parseFilter(e eVar) {
        boolean z = eVar instanceof e.b;
        n80.hardAssert(z || (eVar instanceof e.a), "Parsing is only supported for Filter.UnaryFilter and Filter.CompositeFilter.", new Object[0]);
        return z ? parseFieldFilter((e.b) eVar) : parseCompositeFilter((e.a) eVar);
    }

    private void validateDisjunctiveFilterElements(Object obj, hg5.b bVar) {
        if (!(obj instanceof List) || ((List) obj).size() == 0) {
            throw new IllegalArgumentException("Invalid Query. A non-empty array is required for '" + bVar.toString() + "' filters.");
        }
    }

    private void validateHasExplicitOrderByForLimitToLast() {
        if (this.a.getLimitType().equals(d3d.a.LIMIT_TO_LAST) && this.a.getExplicitOrderBy().isEmpty()) {
            throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
        }
    }

    private void validateNewFieldFilter(d3d d3dVar, hg5 hg5Var) {
        hg5.b operator = hg5Var.getOperator();
        hg5.b bVarFindOpInsideFilters = findOpInsideFilters(d3dVar.getFilters(), conflictingOps(operator));
        if (bVarFindOpInsideFilters != null) {
            if (bVarFindOpInsideFilters == operator) {
                throw new IllegalArgumentException("Invalid Query. You cannot use more than one '" + operator.toString() + "' filter.");
            }
            throw new IllegalArgumentException("Invalid Query. You cannot use '" + operator.toString() + "' filters with '" + bVarFindOpInsideFilters.toString() + "' filters.");
        }
    }

    private void validateNewFilter(tj5 tj5Var) {
        d3d d3dVarFilter = this.a;
        for (hg5 hg5Var : tj5Var.getFlattenedFilters()) {
            validateNewFieldFilter(d3dVarFilter, hg5Var);
            d3dVarFilter = d3dVarFilter.filter(hg5Var);
        }
    }

    @kya
    public vx8 addSnapshotListener(@kya vx4<p> vx4Var) {
        return addSnapshotListener(qda.EXCLUDE, vx4Var);
    }

    @kya
    public yi aggregate(@kya com.google.firebase.firestore.a aVar, @kya com.google.firebase.firestore.a... aVarArr) {
        a aVar2 = new a(aVar);
        aVar2.addAll(Arrays.asList(aVarArr));
        return new yi(this, aVar2);
    }

    @kya
    public yi count() {
        return new yi(this, Collections.singletonList(com.google.firebase.firestore.a.count()));
    }

    @kya
    public n endAt(@kya d dVar) {
        return new n(this.a.endAt(boundFromDocumentSnapshot("endAt", dVar, true)), this.b);
    }

    @kya
    public n endBefore(@kya d dVar) {
        return new n(this.a.endAt(boundFromDocumentSnapshot("endBefore", dVar, false)), this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.a.equals(nVar.a) && this.b.equals(nVar.b);
    }

    @kya
    public Task<p> get() {
        return get(i9f.DEFAULT);
    }

    @kya
    public FirebaseFirestore getFirestore() {
        return this.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @kya
    public n limit(long j) {
        if (j > 0) {
            return new n(this.a.limitToFirst(j), this.b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limit (" + j + ") is invalid. Limit must be positive.");
    }

    @kya
    public n limitToLast(long j) {
        if (j > 0) {
            return new n(this.a.limitToLast(j), this.b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limitToLast (" + j + ") is invalid. Limit must be positive.");
    }

    @kya
    public n orderBy(@kya String str) {
        return orderBy(zg5.a(str), c.ASCENDING);
    }

    @kya
    public n startAfter(@kya d dVar) {
        return new n(this.a.startAt(boundFromDocumentSnapshot("startAfter", dVar, false)), this.b);
    }

    @kya
    public n startAt(@kya d dVar) {
        return new n(this.a.startAt(boundFromDocumentSnapshot("startAt", dVar, true)), this.b);
    }

    @kya
    public n where(@kya e eVar) {
        tj5 filter = parseFilter(eVar);
        if (filter.getFilters().isEmpty()) {
            return this;
        }
        validateNewFilter(filter);
        return new n(this.a.filter(filter), this.b);
    }

    @kya
    public n whereArrayContains(@kya String str, @kya Object obj) {
        return where(e.arrayContains(str, obj));
    }

    @kya
    public n whereArrayContainsAny(@kya String str, @kya List<? extends Object> list) {
        return where(e.arrayContainsAny(str, list));
    }

    @kya
    public n whereEqualTo(@kya String str, @l1b Object obj) {
        return where(e.equalTo(str, obj));
    }

    @kya
    public n whereGreaterThan(@kya String str, @kya Object obj) {
        return where(e.greaterThan(str, obj));
    }

    @kya
    public n whereGreaterThanOrEqualTo(@kya String str, @kya Object obj) {
        return where(e.greaterThanOrEqualTo(str, obj));
    }

    @kya
    public n whereIn(@kya String str, @kya List<? extends Object> list) {
        return where(e.inArray(str, list));
    }

    @kya
    public n whereLessThan(@kya String str, @kya Object obj) {
        return where(e.lessThan(str, obj));
    }

    @kya
    public n whereLessThanOrEqualTo(@kya String str, @kya Object obj) {
        return where(e.lessThanOrEqualTo(str, obj));
    }

    @kya
    public n whereNotEqualTo(@kya String str, @l1b Object obj) {
        return where(e.notEqualTo(str, obj));
    }

    @kya
    public n whereNotIn(@kya String str, @kya List<? extends Object> list) {
        return where(e.notInArray(str, list));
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
    public vx8 addSnapshotListener(@kya Executor executor, @kya vx4<p> vx4Var) {
        return addSnapshotListener(executor, qda.EXCLUDE, vx4Var);
    }

    @kya
    public Task<p> get(@kya i9f i9fVar) {
        validateHasExplicitOrderByForLimitToLast();
        return i9fVar == i9f.CACHE ? ((Task) this.b.o(new fn6() { // from class: a3d
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$get$0((sp5) obj);
            }
        })).continueWith(q05.c, new Continuation() { // from class: b3d
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$get$1(task);
            }
        }) : getViaSnapshotListener(i9fVar);
    }

    @kya
    public n orderBy(@kya zg5 zg5Var) {
        dqc.checkNotNull(zg5Var, "Provided field path must not be null.");
        return orderBy(zg5Var.b(), c.ASCENDING);
    }

    @kya
    public n whereArrayContains(@kya zg5 zg5Var, @kya Object obj) {
        return where(e.arrayContains(zg5Var, obj));
    }

    @kya
    public n whereArrayContainsAny(@kya zg5 zg5Var, @kya List<? extends Object> list) {
        return where(e.arrayContainsAny(zg5Var, list));
    }

    @kya
    public n whereEqualTo(@kya zg5 zg5Var, @l1b Object obj) {
        return where(e.equalTo(zg5Var, obj));
    }

    @kya
    public n whereGreaterThan(@kya zg5 zg5Var, @kya Object obj) {
        return where(e.greaterThan(zg5Var, obj));
    }

    @kya
    public n whereGreaterThanOrEqualTo(@kya zg5 zg5Var, @kya Object obj) {
        return where(e.greaterThanOrEqualTo(zg5Var, obj));
    }

    @kya
    public n whereIn(@kya zg5 zg5Var, @kya List<? extends Object> list) {
        return where(e.inArray(zg5Var, list));
    }

    @kya
    public n whereLessThan(@kya zg5 zg5Var, @kya Object obj) {
        return where(e.lessThan(zg5Var, obj));
    }

    @kya
    public n whereLessThanOrEqualTo(@kya zg5 zg5Var, @kya Object obj) {
        return where(e.lessThanOrEqualTo(zg5Var, obj));
    }

    @kya
    public n whereNotEqualTo(@kya zg5 zg5Var, @l1b Object obj) {
        return where(e.notEqualTo(zg5Var, obj));
    }

    @kya
    public n whereNotIn(@kya zg5 zg5Var, @kya List<? extends Object> list) {
        return where(e.notInArray(zg5Var, list));
    }

    @kya
    public vx8 addSnapshotListener(@kya Activity activity, @kya vx4<p> vx4Var) {
        return addSnapshotListener(activity, qda.EXCLUDE, vx4Var);
    }

    @kya
    public n endAt(Object... objArr) {
        return new n(this.a.endAt(boundFromFields("endAt", objArr, true)), this.b);
    }

    @kya
    public n endBefore(Object... objArr) {
        return new n(this.a.endAt(boundFromFields("endBefore", objArr, false)), this.b);
    }

    @kya
    public n startAfter(Object... objArr) {
        return new n(this.a.startAt(boundFromFields("startAfter", objArr, false)), this.b);
    }

    @kya
    public n startAt(Object... objArr) {
        return new n(this.a.startAt(boundFromFields("startAt", objArr, true)), this.b);
    }

    @kya
    public vx8 addSnapshotListener(@kya qda qdaVar, @kya vx4<p> vx4Var) {
        return addSnapshotListener(q05.b, qdaVar, vx4Var);
    }

    @kya
    public n orderBy(@kya String str, @kya c cVar) {
        return orderBy(zg5.a(str), cVar);
    }

    @kya
    public vx8 addSnapshotListener(@kya Executor executor, @kya qda qdaVar, @kya vx4<p> vx4Var) {
        dqc.checkNotNull(executor, "Provided executor must not be null.");
        dqc.checkNotNull(qdaVar, "Provided MetadataChanges value must not be null.");
        dqc.checkNotNull(vx4Var, "Provided EventListener must not be null.");
        return addSnapshotListenerInternal(executor, internalOptions(qdaVar), null, vx4Var);
    }

    @kya
    public n orderBy(@kya zg5 zg5Var, @kya c cVar) {
        dqc.checkNotNull(zg5Var, "Provided field path must not be null.");
        return orderBy(zg5Var.b(), cVar);
    }

    private n orderBy(@kya yg5 yg5Var, @kya c cVar) {
        rqb.a aVar;
        dqc.checkNotNull(cVar, "Provided direction must not be null.");
        if (this.a.getStartAt() == null) {
            if (this.a.getEndAt() == null) {
                if (cVar == c.ASCENDING) {
                    aVar = rqb.a.ASCENDING;
                } else {
                    aVar = rqb.a.DESCENDING;
                }
                return new n(this.a.orderBy(rqb.getInstance(aVar, yg5Var)), this.b);
            }
            throw new IllegalArgumentException("Invalid query. You must not call Query.endAt() or Query.endBefore() before calling Query.orderBy().");
        }
        throw new IllegalArgumentException("Invalid query. You must not call Query.startAt() or Query.startAfter() before calling Query.orderBy().");
    }

    @kya
    public vx8 addSnapshotListener(@kya Activity activity, @kya qda qdaVar, @kya vx4<p> vx4Var) {
        dqc.checkNotNull(activity, "Provided activity must not be null.");
        dqc.checkNotNull(qdaVar, "Provided MetadataChanges value must not be null.");
        dqc.checkNotNull(vx4Var, "Provided EventListener must not be null.");
        return addSnapshotListenerInternal(q05.b, internalOptions(qdaVar), activity, vx4Var);
    }

    @kya
    public vx8 addSnapshotListener(@kya y6f y6fVar, @kya vx4<p> vx4Var) {
        dqc.checkNotNull(y6fVar, "Provided options value must not be null.");
        dqc.checkNotNull(vx4Var, "Provided EventListener must not be null.");
        return addSnapshotListenerInternal(y6fVar.getExecutor(), internalOptions(y6fVar.getMetadataChanges(), y6fVar.getSource()), y6fVar.getActivity(), vx4Var);
    }
}
