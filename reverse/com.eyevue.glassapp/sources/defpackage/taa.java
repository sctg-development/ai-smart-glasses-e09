package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class taa extends k9c {
    public kdd j;
    public boolean k;
    public final naa c = new naa();
    public final Map<c7h, raa> d = new HashMap();
    public final oaa f = new oaa();
    public final waa g = new waa(this);
    public final daa h = new daa();
    public final uaa i = new uaa();
    public final Map<c7h, kaa> e = new HashMap();

    private taa() {
    }

    public static taa createEagerGcMemoryPersistence() {
        taa taaVar = new taa();
        taaVar.setReferenceDelegate(new laa(taaVar));
        return taaVar;
    }

    public static taa createLruGcMemoryPersistence(nc9.b bVar, n09 n09Var) {
        taa taaVar = new taa();
        taaVar.setReferenceDelegate(new qaa(taaVar, bVar, n09Var));
        return taaVar;
    }

    private void setReferenceDelegate(kdd kddVar) {
        this.j = kddVar;
    }

    @Override // defpackage.k9c
    public vf1 a() {
        return this.h;
    }

    @Override // defpackage.k9c
    public jb4 b(c7h c7hVar) {
        kaa kaaVar = this.e.get(c7hVar);
        if (kaaVar != null) {
            return kaaVar;
        }
        kaa kaaVar2 = new kaa();
        this.e.put(c7hVar, kaaVar2);
        return kaaVar2;
    }

    @Override // defpackage.k9c
    public jv6 c() {
        return this.c;
    }

    @Override // defpackage.k9c
    public cra e(c7h c7hVar, qn7 qn7Var) {
        raa raaVar = this.d.get(c7hVar);
        if (raaVar != null) {
            return raaVar;
        }
        raa raaVar2 = new raa(this, c7hVar);
        this.d.put(c7hVar, raaVar2);
        return raaVar2;
    }

    @Override // defpackage.k9c
    public vsb f() {
        return new saa();
    }

    @Override // defpackage.k9c
    public kdd getReferenceDelegate() {
        return this.j;
    }

    @Override // defpackage.k9c
    public <T> T i(String str, rqf<T> rqfVar) {
        this.j.onTransactionStarted();
        try {
            return rqfVar.get();
        } finally {
            this.j.onTransactionCommitted();
        }
    }

    @Override // defpackage.k9c
    public boolean isStarted() {
        return this.k;
    }

    @Override // defpackage.k9c
    public void j(String str, Runnable runnable) {
        this.j.onTransactionStarted();
        try {
            runnable.run();
        } finally {
            this.j.onTransactionCommitted();
        }
    }

    @Override // defpackage.k9c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public oaa d(c7h c7hVar) {
        return this.f;
    }

    public Iterable<raa> l() {
        return this.d.values();
    }

    @Override // defpackage.k9c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public uaa g() {
        return this.i;
    }

    @Override // defpackage.k9c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public waa h() {
        return this.g;
    }

    @Override // defpackage.k9c
    public void shutdown() {
        n80.hardAssert(this.k, "MemoryPersistence shutdown without start", new Object[0]);
        this.k = false;
    }

    @Override // defpackage.k9c
    public void start() {
        n80.hardAssert(!this.k, "MemoryPersistence double-started!", new Object[0]);
        this.k = true;
    }
}
