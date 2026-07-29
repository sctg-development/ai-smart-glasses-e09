package com.google.firebase.firestore;

import defpackage.dqc;
import defpackage.f7f;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qda;
import defpackage.sa4;
import defpackage.sih;
import defpackage.ua4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class p implements Iterable<o> {
    public final n a;
    public final sih b;
    public final FirebaseFirestore c;
    public List<ua4> d;
    public qda e;
    public final f7f f;

    public class a implements Iterator<o> {
        public final Iterator<sa4> a;

        public a(Iterator<sa4> it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("QuerySnapshot does not support remove().");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public o next() {
            return p.this.convertDocument(this.a.next());
        }
    }

    public p(n nVar, sih sihVar, FirebaseFirestore firebaseFirestore) {
        this.a = (n) dqc.checkNotNull(nVar);
        this.b = (sih) dqc.checkNotNull(sihVar);
        this.c = (FirebaseFirestore) dqc.checkNotNull(firebaseFirestore);
        this.f = new f7f(sihVar.hasPendingWrites(), sihVar.isFromCache());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o convertDocument(sa4 sa4Var) {
        return o.d(this.c, sa4Var, this.b.isFromCache(), this.b.getMutatedKeys().contains(sa4Var.getKey()));
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.c.equals(pVar.c) && this.a.equals(pVar.a) && this.b.equals(pVar.b) && this.f.equals(pVar.f);
    }

    @kya
    public List<ua4> getDocumentChanges() {
        return getDocumentChanges(qda.EXCLUDE);
    }

    @kya
    public List<d> getDocuments() {
        ArrayList arrayList = new ArrayList(this.b.getDocuments().size());
        Iterator<sa4> it = this.b.getDocuments().iterator();
        while (it.hasNext()) {
            arrayList.add(convertDocument(it.next()));
        }
        return arrayList;
    }

    @kya
    public f7f getMetadata() {
        return this.f;
    }

    @kya
    public n getQuery() {
        return this.a;
    }

    public int hashCode() {
        return (((((this.c.hashCode() * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.f.hashCode();
    }

    public boolean isEmpty() {
        return this.b.getDocuments().isEmpty();
    }

    @Override // java.lang.Iterable
    @kya
    public Iterator<o> iterator() {
        return new a(this.b.getDocuments().iterator());
    }

    public int size() {
        return this.b.getDocuments().size();
    }

    @kya
    public <T> List<T> toObjects(@kya Class<T> cls) {
        return toObjects(cls, d.a.d);
    }

    @kya
    public List<ua4> getDocumentChanges(@kya qda qdaVar) {
        if (qda.INCLUDE.equals(qdaVar) && this.b.excludesMetadataChanges()) {
            throw new IllegalArgumentException("To include metadata changes with your document changes, you must also pass MetadataChanges.INCLUDE to addSnapshotListener().");
        }
        if (this.d == null || this.e != qdaVar) {
            this.d = Collections.unmodifiableList(ua4.a(this.c, qdaVar, this.b));
            this.e = qdaVar;
        }
        return this.d;
    }

    @kya
    public <T> List<T> toObjects(@kya Class<T> cls, @kya d.a aVar) {
        dqc.checkNotNull(cls, "Provided POJO type must not be null.");
        ArrayList arrayList = new ArrayList();
        Iterator<o> it = iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toObject(cls, aVar));
        }
        return arrayList;
    }
}
