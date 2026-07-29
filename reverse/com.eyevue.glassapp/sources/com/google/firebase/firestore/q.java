package com.google.firebase.firestore;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import defpackage.doa;
import defpackage.dqc;
import defpackage.e7h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mmg;
import defpackage.n80;
import defpackage.q05;
import defpackage.qne;
import defpackage.v8h;
import defpackage.zg5;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes5.dex */
public class q {
    public final mmg a;
    public final FirebaseFirestore b;

    public interface a<TResult> {
        @l1b
        TResult apply(@kya q qVar) throws f;
    }

    public q(mmg mmgVar, FirebaseFirestore firebaseFirestore) {
        this.a = (mmg) dqc.checkNotNull(mmgVar);
        this.b = (FirebaseFirestore) dqc.checkNotNull(firebaseFirestore);
    }

    private Task<d> getAsync(c cVar) {
        return this.a.lookup(Collections.singletonList(cVar.k())).continueWith(q05.c, new Continuation() { // from class: kmg
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$getAsync$0(task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ d lambda$getAsync$0(Task task) throws Exception {
        if (!task.isSuccessful()) {
            throw task.getException();
        }
        List list = (List) task.getResult();
        if (list.size() != 1) {
            throw n80.fail("Mismatch in docs returned from document lookup.", new Object[0]);
        }
        doa doaVar = (doa) list.get(0);
        if (doaVar.isFoundDocument()) {
            return d.a(this.b, doaVar, false, false);
        }
        if (doaVar.isNoDocument()) {
            return d.b(this.b, doaVar.getKey(), false);
        }
        throw n80.fail("BatchGetDocumentsRequest returned unexpected document type: " + doa.class.getCanonicalName(), new Object[0]);
    }

    @kya
    public q delete(@kya c cVar) {
        this.b.s(cVar);
        this.a.delete(cVar.k());
        return this;
    }

    @kya
    public d get(@kya c cVar) throws f {
        this.b.s(cVar);
        try {
            return (d) Tasks.await(getAsync(cVar));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e2) {
            if (e2.getCause() instanceof f) {
                throw ((f) e2.getCause());
            }
            throw new RuntimeException(e2.getCause());
        }
    }

    @kya
    public q set(@kya c cVar, @kya Object obj) {
        return set(cVar, obj, qne.c);
    }

    @kya
    public q update(@kya c cVar, @kya Map<String, Object> map) {
        return update(cVar, this.b.q().parseUpdateData(map));
    }

    @kya
    public q set(@kya c cVar, @kya Object obj, @kya qne qneVar) {
        this.b.s(cVar);
        dqc.checkNotNull(obj, "Provided data must not be null.");
        dqc.checkNotNull(qneVar, "Provided options must not be null.");
        this.a.set(cVar.k(), qneVar.a() ? this.b.q().parseMergeData(obj, qneVar.getFieldMask()) : this.b.q().parseSetData(obj));
        return this;
    }

    @kya
    public q update(@kya c cVar, @kya String str, @l1b Object obj, Object... objArr) {
        return update(cVar, this.b.q().parseUpdateData(v8h.collectUpdateArguments(1, str, obj, objArr)));
    }

    @kya
    public q update(@kya c cVar, @kya zg5 zg5Var, @l1b Object obj, Object... objArr) {
        return update(cVar, this.b.q().parseUpdateData(v8h.collectUpdateArguments(1, zg5Var, obj, objArr)));
    }

    private q update(@kya c cVar, @kya e7h.e eVar) {
        this.b.s(cVar);
        this.a.update(cVar.k(), eVar);
        return this;
    }
}
