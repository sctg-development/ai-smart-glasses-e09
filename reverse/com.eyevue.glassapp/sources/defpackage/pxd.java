package defpackage;

import com.google.firebase.firestore.g;

/* JADX INFO: loaded from: classes5.dex */
public class pxd extends haa {
    public pxd(g gVar) {
        super(gVar);
    }

    @Override // defpackage.haa, defpackage.hk2
    public c6e b(hk2.a aVar) {
        return ((n0e) getPersistence()).getReferenceDelegate().getGarbageCollector().newScheduler(aVar.b, getLocalStore());
    }

    @Override // defpackage.haa, defpackage.hk2
    public ln7 c(hk2.a aVar) {
        return new ln7(getPersistence(), aVar.b, getLocalStore());
    }

    @Override // defpackage.haa, defpackage.hk2
    public k9c e(hk2.a aVar) {
        return new n0e(aVar.a, aVar.c.getPersistenceKey(), aVar.c.getDatabaseId(), new n09(getRemoteSerializer()), nc9.b.WithCacheSizeBytes(this.a.getCacheSizeBytes()));
    }
}
