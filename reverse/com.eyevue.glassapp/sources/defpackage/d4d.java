package defpackage;

import com.google.firebase.firestore.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class d4d {
    public final d3d a;
    public final cy4.b b;
    public final vx4<sih> c;
    public boolean d = false;
    public job e = job.UNKNOWN;

    @l1b
    public sih f;

    public d4d(d3d d3dVar, cy4.b bVar, vx4<sih> vx4Var) {
        this.a = d3dVar;
        this.c = vx4Var;
        this.b = bVar;
    }

    private void raiseInitialEvent(sih sihVar) {
        n80.hardAssert(!this.d, "Trying to raise initial event for second time", new Object[0]);
        sih sihVarFromInitialDocuments = sih.fromInitialDocuments(sihVar.getQuery(), sihVar.getDocuments(), sihVar.getMutatedKeys(), sihVar.isFromCache(), sihVar.excludesMetadataChanges(), sihVar.hasCachedResults());
        this.d = true;
        this.c.onEvent(sihVarFromInitialDocuments, null);
    }

    private boolean shouldRaiseEvent(sih sihVar) {
        if (!sihVar.getChanges().isEmpty()) {
            return true;
        }
        sih sihVar2 = this.f;
        boolean z = (sihVar2 == null || sihVar2.hasPendingWrites() == sihVar.hasPendingWrites()) ? false : true;
        if (sihVar.didSyncStateChange() || z) {
            return this.b.b;
        }
        return false;
    }

    private boolean shouldRaiseInitialEvent(sih sihVar, job jobVar) {
        n80.hardAssert(!this.d, "Determining whether to raise first event but already had first event.", new Object[0]);
        if (!sihVar.isFromCache() || !listensToRemoteStore()) {
            return true;
        }
        job jobVar2 = job.OFFLINE;
        boolean zEquals = jobVar.equals(jobVar2);
        if (!this.b.c || zEquals) {
            return !sihVar.getDocuments().isEmpty() || sihVar.hasCachedResults() || jobVar.equals(jobVar2);
        }
        n80.hardAssert(sihVar.isFromCache(), "Waiting for sync, but snapshot is not from cache", new Object[0]);
        return false;
    }

    public d3d getQuery() {
        return this.a;
    }

    public boolean listensToRemoteStore() {
        cy4.b bVar = this.b;
        if (bVar != null) {
            return !bVar.d.equals(kx8.CACHE);
        }
        return true;
    }

    public void onError(f fVar) {
        this.c.onEvent(null, fVar);
    }

    public boolean onOnlineStateChanged(job jobVar) {
        this.e = jobVar;
        sih sihVar = this.f;
        if (sihVar == null || this.d || !shouldRaiseInitialEvent(sihVar, jobVar)) {
            return false;
        }
        raiseInitialEvent(this.f);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    public boolean onViewSnapshot(sih sihVar) {
        boolean z = true;
        n80.hardAssert(!sihVar.getChanges().isEmpty() || sihVar.didSyncStateChange(), "We got a new snapshot with no changes?", new Object[0]);
        if (!this.b.a) {
            ArrayList arrayList = new ArrayList();
            for (fc4 fc4Var : sihVar.getChanges()) {
                if (fc4Var.getType() != fc4.a.METADATA) {
                    arrayList.add(fc4Var);
                }
            }
            sihVar = new sih(sihVar.getQuery(), sihVar.getDocuments(), sihVar.getOldDocuments(), arrayList, sihVar.isFromCache(), sihVar.getMutatedKeys(), sihVar.didSyncStateChange(), true, sihVar.hasCachedResults());
        }
        if (this.d) {
            if (shouldRaiseEvent(sihVar)) {
                this.c.onEvent(sihVar, null);
            } else {
                z = false;
            }
        } else if (shouldRaiseInitialEvent(sihVar, this.e)) {
            raiseInitialEvent(sihVar);
        } else {
            z = false;
        }
        this.f = sihVar;
        return z;
    }
}
