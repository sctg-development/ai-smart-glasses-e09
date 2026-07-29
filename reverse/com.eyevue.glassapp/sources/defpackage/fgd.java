package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class fgd {
    public yz6 a;
    public lgd b;
    public ro5 c;
    public ph3 d;
    public ws2 e;

    public ws2 a(hk2.a aVar) {
        return new kr(aVar.a);
    }

    public ph3 b(hk2.a aVar) {
        return new ph3(aVar.b, getRemoteSerializer(), getFirestoreChannel());
    }

    public ro5 c(hk2.a aVar) {
        return new ro5(aVar.b, aVar.f, aVar.g, aVar.c.getDatabaseId(), aVar.h, getGrpcCallProvider());
    }

    public yz6 d(hk2.a aVar) {
        return new yz6(aVar.b, aVar.a, aVar.c, new no5(aVar.f, aVar.g));
    }

    public lgd e(hk2.a aVar) {
        return new lgd(aVar.c.getDatabaseId());
    }

    public ws2 getConnectivityMonitor() {
        return (ws2) n80.hardAssertNonNull(this.e, "connectivityMonitor not initialized yet", new Object[0]);
    }

    public ph3 getDatastore() {
        return (ph3) n80.hardAssertNonNull(this.d, "datastore not initialized yet", new Object[0]);
    }

    public ro5 getFirestoreChannel() {
        return (ro5) n80.hardAssertNonNull(this.c, "firestoreChannel not initialized yet", new Object[0]);
    }

    public yz6 getGrpcCallProvider() {
        return (yz6) n80.hardAssertNonNull(this.a, "grpcCallProvider not initialized yet", new Object[0]);
    }

    public lgd getRemoteSerializer() {
        return (lgd) n80.hardAssertNonNull(this.b, "remoteSerializer not initialized yet", new Object[0]);
    }

    public void initialize(hk2.a aVar) {
        this.b = e(aVar);
        this.a = d(aVar);
        this.c = c(aVar);
        this.d = b(aVar);
        this.e = a(aVar);
    }
}
