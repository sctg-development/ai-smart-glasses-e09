package defpackage;

import com.google.firebase.firestore.g;
import com.google.firebase.firestore.j;
import com.google.firebase.firestore.l;

/* JADX INFO: loaded from: classes5.dex */
public class haa extends hk2 {

    public class b implements ugd.c {
        private b() {
        }

        @Override // ugd.c
        public cm7<fb4> getRemoteKeysForTarget(int i) {
            return haa.this.getSyncEngine().getRemoteKeysForTarget(i);
        }

        @Override // ugd.c
        public void handleOnlineStateChange(job jobVar) {
            haa.this.getSyncEngine().handleOnlineStateChange(jobVar);
        }

        @Override // ugd.c
        public void handleRejectedListen(int i, fhf fhfVar) {
            haa.this.getSyncEngine().handleRejectedListen(i, fhfVar);
        }

        @Override // ugd.c
        public void handleRejectedWrite(int i, fhf fhfVar) {
            haa.this.getSyncEngine().handleRejectedWrite(i, fhfVar);
        }

        @Override // ugd.c
        public void handleRemoteEvent(kgd kgdVar) {
            haa.this.getSyncEngine().handleRemoteEvent(kgdVar);
        }

        @Override // ugd.c
        public void handleSuccessfulWrite(yqa yqaVar) {
            haa.this.getSyncEngine().handleSuccessfulWrite(yqaVar);
        }
    }

    public haa(g gVar) {
        super(gVar);
    }

    private boolean isMemoryLruGcEnabled(g gVar) {
        if (gVar.getCacheSettings() == null || !(gVar.getCacheSettings() instanceof j)) {
            return false;
        }
        return ((j) gVar.getCacheSettings()).getGarbageCollectorSettings() instanceof l;
    }

    @Override // defpackage.hk2
    public cy4 a(hk2.a aVar) {
        return new cy4(getSyncEngine());
    }

    @Override // defpackage.hk2
    @l1b
    public c6e b(hk2.a aVar) {
        return null;
    }

    @Override // defpackage.hk2
    @l1b
    public ln7 c(hk2.a aVar) {
        return null;
    }

    @Override // defpackage.hk2
    public j19 d(hk2.a aVar) {
        return new j19(getPersistence(), new g3d(), aVar.d);
    }

    @Override // defpackage.hk2
    public k9c e(hk2.a aVar) {
        if (!isMemoryLruGcEnabled(this.a)) {
            return taa.createEagerGcMemoryPersistence();
        }
        return taa.createLruGcMemoryPersistence(nc9.b.WithCacheSizeBytes(this.a.getCacheSizeBytes()), new n09(getRemoteSerializer()));
    }

    @Override // defpackage.hk2
    public ugd f(hk2.a aVar) {
        return new ugd(aVar.c.getDatabaseId(), new b(), getLocalStore(), getDatastore(), aVar.b, h());
    }

    @Override // defpackage.hk2
    public wsf g(hk2.a aVar) {
        return new wsf(getLocalStore(), getRemoteStore(), aVar.d, aVar.e);
    }
}
