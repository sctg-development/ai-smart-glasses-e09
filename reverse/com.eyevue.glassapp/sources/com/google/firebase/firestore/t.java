package com.google.firebase.firestore;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import defpackage.dqc;
import defpackage.dy3;
import defpackage.e7h;
import defpackage.fn6;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qne;
import defpackage.sp5;
import defpackage.tpc;
import defpackage.v8h;
import defpackage.wqa;
import defpackage.zg5;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class t {
    public final FirebaseFirestore a;
    public final ArrayList<wqa> b = new ArrayList<>();
    public boolean c = false;

    public interface a {
        void apply(@kya t tVar);
    }

    public t(FirebaseFirestore firebaseFirestore) {
        this.a = (FirebaseFirestore) dqc.checkNotNull(firebaseFirestore);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$commit$0(sp5 sp5Var) {
        return sp5Var.write(this.b);
    }

    private void verifyNotCommitted() {
        if (this.c) {
            throw new IllegalStateException("A write batch can no longer be used after commit() has been called.");
        }
    }

    @kya
    public Task<Void> commit() {
        verifyNotCommitted();
        this.c = true;
        return !this.b.isEmpty() ? (Task) this.a.o(new fn6() { // from class: azh
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$commit$0((sp5) obj);
            }
        }) : Tasks.forResult(null);
    }

    @kya
    public t delete(@kya c cVar) {
        this.a.s(cVar);
        verifyNotCommitted();
        this.b.add(new dy3(cVar.k(), tpc.c));
        return this;
    }

    @kya
    public t set(@kya c cVar, @kya Object obj) {
        return set(cVar, obj, qne.c);
    }

    @kya
    public t update(@kya c cVar, @kya Map<String, Object> map) {
        return update(cVar, this.a.q().parseUpdateData(map));
    }

    @kya
    public t set(@kya c cVar, @kya Object obj, @kya qne qneVar) {
        this.a.s(cVar);
        dqc.checkNotNull(obj, "Provided data must not be null.");
        dqc.checkNotNull(qneVar, "Provided options must not be null.");
        verifyNotCommitted();
        this.b.add((qneVar.a() ? this.a.q().parseMergeData(obj, qneVar.getFieldMask()) : this.a.q().parseSetData(obj)).toMutation(cVar.k(), tpc.c));
        return this;
    }

    @kya
    public t update(@kya c cVar, @kya String str, @l1b Object obj, Object... objArr) {
        return update(cVar, this.a.q().parseUpdateData(v8h.collectUpdateArguments(1, str, obj, objArr)));
    }

    @kya
    public t update(@kya c cVar, @kya zg5 zg5Var, @l1b Object obj, Object... objArr) {
        return update(cVar, this.a.q().parseUpdateData(v8h.collectUpdateArguments(1, zg5Var, obj, objArr)));
    }

    private t update(@kya c cVar, @kya e7h.e eVar) {
        this.a.s(cVar);
        verifyNotCommitted();
        this.b.add(eVar.toMutation(cVar.k(), tpc.exists(true)));
        return this;
    }
}
