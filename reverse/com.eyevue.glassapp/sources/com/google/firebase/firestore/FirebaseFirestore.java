package com.google.firebase.firestore;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.core.ActivityScope;
import com.google.firebase.firestore.f;
import com.google.firebase.firestore.g;
import defpackage.a07;
import defpackage.aw3;
import defpackage.ba0;
import defpackage.c7h;
import defpackage.ctc;
import defpackage.cz8;
import defpackage.d3d;
import defpackage.dqc;
import defpackage.fn6;
import defpackage.g7h;
import defpackage.hh3;
import defpackage.hk2;
import defpackage.hx7;
import defpackage.ih3;
import defpackage.iod;
import defpackage.j9h;
import defpackage.jl5;
import defpackage.kg5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l82;
import defpackage.mkh;
import defpackage.mmg;
import defpackage.n0e;
import defpackage.n80;
import defpackage.n83;
import defpackage.nl5;
import defpackage.nrf;
import defpackage.nz7;
import defpackage.o90;
import defpackage.o9c;
import defpackage.q05;
import defpackage.rc4;
import defpackage.rmg;
import defpackage.ro5;
import defpackage.sp5;
import defpackage.ss4;
import defpackage.tl5;
import defpackage.up5;
import defpackage.uu2;
import defpackage.vx4;
import defpackage.vx8;
import defpackage.x59;
import defpackage.yg5;
import defpackage.yh1;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseFirestore {
    public static final String o = "FirebaseFirestore";
    public final fn6<g, hk2> a;
    public final Context b;
    public final hh3 c;
    public final String d;
    public final n83<c7h> e;
    public final n83<String> f;
    public final jl5 g;
    public final g7h h;
    public final a i;

    @l1b
    public ss4 j;
    public final a07 m;

    @l1b
    public o9c n;
    public final up5 l = new up5(new fn6() { // from class: xm5
        @Override // defpackage.fn6
        public final Object apply(Object obj) {
            return this.a.newClient((ba0) obj);
        }
    });
    public g k = new g.b().build();

    public interface a {
        void remove(@kya String str);
    }

    @mkh
    public FirebaseFirestore(Context context, hh3 hh3Var, String str, n83<c7h> n83Var, n83<String> n83Var2, @kya fn6<g, hk2> fn6Var, @l1b jl5 jl5Var, a aVar, @l1b a07 a07Var) {
        this.b = (Context) dqc.checkNotNull(context);
        this.c = (hh3) dqc.checkNotNull((hh3) dqc.checkNotNull(hh3Var));
        this.h = new g7h(hh3Var);
        this.d = (String) dqc.checkNotNull(str);
        this.e = (n83) dqc.checkNotNull(n83Var);
        this.f = (n83) dqc.checkNotNull(n83Var2);
        this.a = (fn6) dqc.checkNotNull(fn6Var);
        this.g = jl5Var;
        this.i = aVar;
        this.m = a07Var;
    }

    @kya
    private static jl5 getDefaultFirebaseApp() {
        jl5 jl5Var = jl5.getInstance();
        if (jl5Var != null) {
            return jl5Var;
        }
        throw new IllegalStateException("You must call FirebaseApp.initializeApp first.");
    }

    @kya
    public static FirebaseFirestore getInstance() {
        return getInstance(getDefaultFirebaseApp(), "(default)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addSnapshotsInSyncListener$10(o90 o90Var, sp5 sp5Var) {
        o90Var.mute();
        sp5Var.removeSnapshotsInSyncListener(o90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ vx8 lambda$addSnapshotsInSyncListener$11(final o90 o90Var, Activity activity, final sp5 sp5Var) {
        sp5Var.addSnapshotsInSyncListener(o90Var);
        return ActivityScope.bind(activity, new vx8() { // from class: an5
            @Override // defpackage.vx8
            public final void remove() {
                FirebaseFirestore.lambda$addSnapshotsInSyncListener$10(o90Var, sp5Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addSnapshotsInSyncListener$9(Runnable runnable, Void r2, f fVar) {
        n80.hardAssert(fVar == null, "snapshots-in-sync listeners should never get errors.", new Object[0]);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$clearPersistence$4(Executor executor) {
        return Tasks.forException(new f("Persistence cannot be cleared while the firestore instance is running.", f.a.FAILED_PRECONDITION));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearPersistence$5(TaskCompletionSource taskCompletionSource) {
        try {
            n0e.clearPersistence(this.b, this.c, this.d);
            taskCompletionSource.setResult(null);
        } catch (f e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$getNamedQuery$7(String str, sp5 sp5Var) {
        return sp5Var.getNamedQuery(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ n lambda$getNamedQuery$8(Task task) throws Exception {
        d3d d3dVar = (d3d) task.getResult();
        if (d3dVar != null) {
            return new n(d3dVar, this);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$runTransaction$1(q.a aVar, mmg mmgVar) throws Exception {
        return aVar.apply(new q(mmgVar, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$runTransaction$2(Executor executor, final q.a aVar, final mmg mmgVar) {
        return Tasks.call(executor, new Callable() { // from class: wm5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$runTransaction$1(aVar, mmgVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$runTransaction$3(rmg rmgVar, fn6 fn6Var, sp5 sp5Var) {
        return sp5Var.transaction(rmgVar, fn6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$setIndexConfiguration$0(List list, sp5 sp5Var) {
        return sp5Var.configureFieldIndexes(list);
    }

    private g mergeEmulatorSettings(@kya g gVar, @l1b ss4 ss4Var) {
        if (ss4Var == null) {
            return gVar;
        }
        if (!g.g.equals(gVar.getHost())) {
            x59.warn(o, "Host has been set in FirebaseFirestoreSettings and useEmulator, emulator host will be used.", new Object[0]);
        }
        return new g.b(gVar).setHost(ss4Var.getHost() + j9h.c + ss4Var.getPort()).setSslEnabled(false).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public sp5 newClient(ba0 ba0Var) {
        sp5 sp5Var;
        synchronized (this.l) {
            sp5Var = new sp5(this.b, new ih3(this.c, this.d, this.k.getHost(), this.k.isSslEnabled()), this.e, this.f, ba0Var, this.m, this.a.apply(this.k));
        }
        return sp5Var;
    }

    @kya
    public static FirebaseFirestore r(@kya Context context, @kya jl5 jl5Var, @kya aw3<hx7> aw3Var, @kya aw3<nz7> aw3Var2, @kya String str, @kya a aVar, @l1b a07 a07Var) {
        String projectId = jl5Var.getOptions().getProjectId();
        if (projectId == null) {
            throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
        }
        return new FirebaseFirestore(context, hh3.forDatabase(projectId, str), jl5Var.getName(), new tl5(aw3Var), new nl5(aw3Var2), new fn6() { // from class: zm5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return hk2.defaultFactory((g) obj);
            }
        }, jl5Var, aVar, a07Var);
    }

    private <ResultT> Task<ResultT> runTransaction(final rmg rmgVar, final q.a<ResultT> aVar, final Executor executor) {
        this.l.c();
        final fn6 fn6Var = new fn6() { // from class: fn5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$runTransaction$2(executor, aVar, (mmg) obj);
            }
        };
        return (Task) this.l.b(new fn6() { // from class: gn5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return FirebaseFirestore.lambda$runTransaction$3(rmgVar, fn6Var, (sp5) obj);
            }
        });
    }

    @Keep
    public static void setClientLanguage(@kya String str) {
        ro5.setClientLanguage(str);
    }

    public static void setLoggingEnabled(boolean z) {
        if (z) {
            x59.setLogLevel(x59.b.DEBUG);
        } else {
            x59.setLogLevel(x59.b.WARN);
        }
    }

    @kya
    public vx8 addSnapshotsInSyncListener(@kya Runnable runnable) {
        return addSnapshotsInSyncListener(q05.b, runnable);
    }

    @kya
    public t batch() {
        this.l.c();
        return new t(this);
    }

    @kya
    public Task<Void> clearPersistence() {
        return (Task) this.l.d(new fn6() { // from class: dn5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.clearPersistence((Executor) obj);
            }
        }, new fn6() { // from class: en5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return FirebaseFirestore.lambda$clearPersistence$4((Executor) obj);
            }
        });
    }

    @kya
    public l82 collection(@kya String str) {
        dqc.checkNotNull(str, "Provided collection path must not be null.");
        this.l.c();
        return new l82(iod.fromString(str), this);
    }

    @kya
    public n collectionGroup(@kya String str) {
        dqc.checkNotNull(str, "Provided collection ID must not be null.");
        if (str.contains(rc4.b)) {
            throw new IllegalArgumentException(String.format("Invalid collectionId '%s'. Collection IDs must not contain '/'.", str));
        }
        this.l.c();
        return new n(new d3d(iod.b, str), this);
    }

    @kya
    public Task<Void> disableNetwork() {
        return (Task) this.l.b(new fn6() { // from class: ym5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return ((sp5) obj).disableNetwork();
            }
        });
    }

    @kya
    public c document(@kya String str) {
        dqc.checkNotNull(str, "Provided document path must not be null.");
        this.l.c();
        return c.j(iod.fromString(str), this);
    }

    @kya
    public Task<Void> enableNetwork() {
        return (Task) this.l.b(new fn6() { // from class: um5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return ((sp5) obj).enableNetwork();
            }
        });
    }

    @kya
    public jl5 getApp() {
        return this.g;
    }

    @kya
    public g getFirestoreSettings() {
        return this.k;
    }

    @kya
    @nrf({"TaskMainThread"})
    public Task<n> getNamedQuery(@kya final String str) {
        return ((Task) this.l.b(new fn6() { // from class: bn5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return FirebaseFirestore.lambda$getNamedQuery$7(str, (sp5) obj);
            }
        })).continueWith(new Continuation() { // from class: cn5
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$getNamedQuery$8(task);
            }
        });
    }

    @l1b
    public o9c getPersistentCacheIndexManager() {
        this.l.c();
        if (this.n == null && (this.k.isPersistenceEnabled() || (this.k.getCacheSettings() instanceof m))) {
            this.n = new o9c(this.l);
        }
        return this.n;
    }

    @kya
    public cz8 loadBundle(@kya final InputStream inputStream) {
        final cz8 cz8Var = new cz8();
        this.l.g(new uu2() { // from class: tm5
            @Override // defpackage.uu2
            public final void accept(Object obj) {
                ((sp5) obj).loadBundle(inputStream, cz8Var);
            }
        });
        return cz8Var;
    }

    public <T> T o(fn6<sp5, T> fn6Var) {
        return (T) this.l.b(fn6Var);
    }

    public hh3 p() {
        return this.c;
    }

    public g7h q() {
        return this.h;
    }

    @kya
    public Task<Void> runBatch(@kya t.a aVar) {
        t tVarBatch = batch();
        aVar.apply(tVarBatch);
        return tVarBatch.commit();
    }

    public void s(c cVar) {
        dqc.checkNotNull(cVar, "Provided DocumentReference must not be null.");
        if (cVar.getFirestore() != this) {
            throw new IllegalArgumentException("Provided document reference is from a different Cloud Firestore instance.");
        }
    }

    public void setFirestoreSettings(@kya g gVar) {
        dqc.checkNotNull(gVar, "Provided settings must not be null.");
        synchronized (this.c) {
            try {
                g gVarMergeEmulatorSettings = mergeEmulatorSettings(gVar, this.j);
                if (this.l.f() && !this.k.equals(gVarMergeEmulatorSettings)) {
                    throw new IllegalStateException("FirebaseFirestore has already been started and its settings can no longer be changed. You can only call setFirestoreSettings() before calling any other methods on a FirebaseFirestore object.");
                }
                this.k = gVarMergeEmulatorSettings;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ctc
    @kya
    @Deprecated
    public Task<Void> setIndexConfiguration(@kya String str) {
        this.l.c();
        dqc.checkState(this.k.isPersistenceEnabled(), "Cannot enable indexes when persistence is disabled");
        final ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("indexes")) {
                JSONArray jSONArray = jSONObject.getJSONArray("indexes");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String string = jSONObject2.getString("collectionGroup");
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("fields");
                    for (int i2 = 0; jSONArrayOptJSONArray != null && i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i2);
                        yg5 yg5VarFromServerFormat = yg5.fromServerFormat(jSONObject3.getString("fieldPath"));
                        if ("CONTAINS".equals(jSONObject3.optString("arrayConfig"))) {
                            arrayList2.add(kg5.c.create(yg5VarFromServerFormat, kg5.c.a.CONTAINS));
                        } else if ("ASCENDING".equals(jSONObject3.optString("order"))) {
                            arrayList2.add(kg5.c.create(yg5VarFromServerFormat, kg5.c.a.ASCENDING));
                        } else {
                            arrayList2.add(kg5.c.create(yg5VarFromServerFormat, kg5.c.a.DESCENDING));
                        }
                    }
                    arrayList.add(kg5.create(-1, string, arrayList2, kg5.d));
                }
            }
            return (Task) this.l.b(new fn6() { // from class: jn5
                @Override // defpackage.fn6
                public final Object apply(Object obj) {
                    return FirebaseFirestore.lambda$setIndexConfiguration$0(arrayList, (sp5) obj);
                }
            });
        } catch (JSONException e) {
            throw new IllegalArgumentException("Failed to parse index configuration", e);
        }
    }

    @kya
    public Task<Void> terminate() {
        this.i.remove(p().getDatabaseId());
        return this.l.h();
    }

    public void useEmulator(@kya String str, int i) {
        synchronized (this.l) {
            try {
                if (this.l.f()) {
                    throw new IllegalStateException("Cannot call useEmulator() after instance has already been initialized.");
                }
                ss4 ss4Var = new ss4(str, i);
                this.j = ss4Var;
                this.k = mergeEmulatorSettings(this.k, ss4Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @kya
    public Task<Void> waitForPendingWrites() {
        return (Task) this.l.b(new fn6() { // from class: sm5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return ((sp5) obj).waitForPendingWrites();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public Task<Void> clearPersistence(Executor executor) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        executor.execute(new Runnable() { // from class: vm5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$clearPersistence$5(taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    @kya
    public static FirebaseFirestore getInstance(@kya jl5 jl5Var) {
        return getInstance(jl5Var, "(default)");
    }

    @kya
    public vx8 addSnapshotsInSyncListener(@kya Activity activity, @kya Runnable runnable) {
        return addSnapshotsInSyncListener(q05.b, activity, runnable);
    }

    @kya
    public static FirebaseFirestore getInstance(@kya String str) {
        return getInstance(getDefaultFirebaseApp(), str);
    }

    @kya
    public vx8 addSnapshotsInSyncListener(@kya Executor executor, @kya Runnable runnable) {
        return addSnapshotsInSyncListener(executor, null, runnable);
    }

    @kya
    public cz8 loadBundle(@kya byte[] bArr) {
        return loadBundle(new ByteArrayInputStream(bArr));
    }

    private vx8 addSnapshotsInSyncListener(Executor executor, @l1b final Activity activity, @kya final Runnable runnable) {
        final o90 o90Var = new o90(executor, new vx4() { // from class: hn5
            @Override // defpackage.vx4
            public final void onEvent(Object obj, f fVar) {
                FirebaseFirestore.lambda$addSnapshotsInSyncListener$9(runnable, (Void) obj, fVar);
            }
        });
        return (vx8) this.l.b(new fn6() { // from class: in5
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return FirebaseFirestore.lambda$addSnapshotsInSyncListener$11(o90Var, activity, (sp5) obj);
            }
        });
    }

    @kya
    public static FirebaseFirestore getInstance(@kya jl5 jl5Var, @kya String str) {
        dqc.checkNotNull(jl5Var, "Provided FirebaseApp must not be null.");
        dqc.checkNotNull(str, "Provided database name must not be null.");
        i iVar = (i) jl5Var.get(i.class);
        dqc.checkNotNull(iVar, "Firestore component is not present.");
        return iVar.a(str);
    }

    @kya
    public cz8 loadBundle(@kya ByteBuffer byteBuffer) {
        return loadBundle(new yh1(byteBuffer));
    }

    @kya
    public <TResult> Task<TResult> runTransaction(@kya q.a<TResult> aVar) {
        return runTransaction(rmg.b, aVar);
    }

    @kya
    public <TResult> Task<TResult> runTransaction(@kya rmg rmgVar, @kya q.a<TResult> aVar) {
        dqc.checkNotNull(aVar, "Provided transaction update function must not be null.");
        return runTransaction(rmgVar, aVar, mmg.getDefaultExecutor());
    }
}
