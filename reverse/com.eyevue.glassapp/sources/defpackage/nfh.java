package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class nfh {
    public final d3d a;
    public boolean c;
    public bc4 d;
    public cm7<fb4> e;
    public sih.a b = sih.a.NONE;
    public cm7<fb4> f = fb4.emptyKeySet();
    public cm7<fb4> g = fb4.emptyKeySet();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fc4.a.values().length];
            a = iArr;
            try {
                iArr[fc4.a.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fc4.a.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[fc4.a.METADATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[fc4.a.REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class b {
        public final bc4 a;
        public final gc4 b;
        public final boolean c;
        public final cm7<fb4> d;

        public /* synthetic */ b(bc4 bc4Var, gc4 gc4Var, cm7 cm7Var, boolean z, a aVar) {
            this(bc4Var, gc4Var, cm7Var, z);
        }

        public boolean needsRefill() {
            return this.c;
        }

        private b(bc4 bc4Var, gc4 gc4Var, cm7<fb4> cm7Var, boolean z) {
            this.a = bc4Var;
            this.b = gc4Var;
            this.d = cm7Var;
            this.c = z;
        }
    }

    public nfh(d3d d3dVar, cm7<fb4> cm7Var) {
        this.a = d3dVar;
        this.d = bc4.emptySet(d3dVar.comparator());
        this.e = cm7Var;
    }

    private void applyTargetChange(uxf uxfVar) {
        if (uxfVar != null) {
            Iterator<fb4> it = uxfVar.getAddedDocuments().iterator();
            while (it.hasNext()) {
                this.e = this.e.insert(it.next());
            }
            for (fb4 fb4Var : uxfVar.getModifiedDocuments()) {
                n80.hardAssert(this.e.contains(fb4Var), "Modified document %s not found in view.", fb4Var);
            }
            Iterator<fb4> it2 = uxfVar.getRemovedDocuments().iterator();
            while (it2.hasNext()) {
                this.e = this.e.remove(it2.next());
            }
            this.c = uxfVar.isCurrent();
        }
    }

    private static int changeTypeOrder(fc4 fc4Var) {
        int i = a.a[fc4Var.getType().ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                if (i == 4) {
                    return 0;
                }
                throw new IllegalArgumentException("Unknown change type: " + fc4Var.getType());
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$applyChanges$0(Comparator comparator, fc4 fc4Var, fc4 fc4Var2) {
        int iCompare = Integer.compare(changeTypeOrder(fc4Var), changeTypeOrder(fc4Var2));
        return iCompare != 0 ? iCompare : comparator.compare(fc4Var.getDocument(), fc4Var2.getDocument());
    }

    private boolean shouldBeLimboDoc(fb4 fb4Var) {
        sa4 document;
        return (this.e.contains(fb4Var) || (document = this.d.getDocument(fb4Var)) == null || document.hasLocalMutations()) ? false : true;
    }

    private boolean shouldWaitForSyncedDocument(sa4 sa4Var, sa4 sa4Var2) {
        return sa4Var.hasLocalMutations() && sa4Var2.hasCommittedMutations() && !sa4Var2.hasLocalMutations();
    }

    private List<vs8> updateLimboDocuments() {
        if (!this.c) {
            return Collections.emptyList();
        }
        cm7<fb4> cm7Var = this.f;
        this.f = fb4.emptyKeySet();
        for (sa4 sa4Var : this.d) {
            if (shouldBeLimboDoc(sa4Var.getKey())) {
                this.f = this.f.insert(sa4Var.getKey());
            }
        }
        ArrayList arrayList = new ArrayList(cm7Var.size() + this.f.size());
        for (fb4 fb4Var : cm7Var) {
            if (!this.f.contains(fb4Var)) {
                arrayList.add(new vs8(vs8.a.REMOVED, fb4Var));
            }
        }
        for (fb4 fb4Var2 : this.f) {
            if (!cm7Var.contains(fb4Var2)) {
                arrayList.add(new vs8(vs8.a.ADDED, fb4Var2));
            }
        }
        return arrayList;
    }

    public tfh applyChanges(b bVar) {
        return applyChanges(bVar, null);
    }

    public tfh applyOnlineStateChange(job jobVar) {
        if (!this.c || jobVar != job.OFFLINE) {
            return new tfh(null, Collections.emptyList());
        }
        this.c = false;
        return applyChanges(new b(this.d, new gc4(), this.g, false, null));
    }

    public cm7<fb4> b() {
        return this.f;
    }

    public cm7<fb4> c() {
        return this.e;
    }

    public b computeDocChanges(tl7<fb4, sa4> tl7Var) {
        return computeDocChanges(tl7Var, null);
    }

    public sih.a getSyncState() {
        return this.b;
    }

    public tfh applyChanges(b bVar, uxf uxfVar) {
        return applyChanges(bVar, uxfVar, false);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:67:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0135 A[PHI: r17
      0x0135: PHI (r17v4 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>) = 
      (r17v0 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
      (r17v0 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
      (r17v5 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
      (r17v5 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
     binds: [B:73:0x0131, B:74:0x0133, B:61:0x0104, B:58:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0137 A[PHI: r17
      0x0137: PHI (r17v1 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>) = 
      (r17v0 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
      (r17v0 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
      (r17v5 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
      (r17v5 java.util.Iterator<java.util.Map$Entry<fb4, sa4>>)
     binds: [B:70:0x0124, B:71:0x0126, B:63:0x0107, B:54:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x013c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0146  */
    /* JADX WARN: Code duplicated, block: B:83:0x0150  */
    /* JADX WARN: Code duplicated, block: B:84:0x0159  */
    public b computeDocChanges(tl7<fb4, sa4> tl7Var, @l1b b bVar) {
        bc4 bc4Var;
        boolean z;
        Iterator<Map.Entry<fb4, sa4>> it;
        boolean z2;
        cm7<fb4> cm7VarRemove;
        gc4 gc4Var = bVar != null ? bVar.b : new gc4();
        bc4 bc4Var2 = bVar != null ? bVar.a : this.d;
        cm7<fb4> cm7VarRemove2 = bVar != null ? bVar.d : this.g;
        sa4 lastDocument = (this.a.getLimitType().equals(d3d.a.LIMIT_TO_FIRST) && ((long) bc4Var2.size()) == this.a.getLimit()) ? bc4Var2.getLastDocument() : null;
        sa4 firstDocument = (this.a.getLimitType().equals(d3d.a.LIMIT_TO_LAST) && ((long) bc4Var2.size()) == this.a.getLimit()) ? bc4Var2.getFirstDocument() : null;
        Comparator<sa4> comparator = this.a.comparator();
        Iterator<Map.Entry<fb4, sa4>> it2 = tl7Var.iterator();
        bc4 bc4VarRemove = bc4Var2;
        boolean z3 = false;
        while (it2.hasNext()) {
            Map.Entry<fb4, sa4> next = it2.next();
            fb4 key = next.getKey();
            sa4 document = bc4Var2.getDocument(key);
            sa4 value = this.a.matches(next.getValue()) ? next.getValue() : null;
            boolean z4 = document != null && this.g.contains(document.getKey());
            if (value != null) {
                if (value.hasLocalMutations()) {
                    bc4Var = bc4Var2;
                } else {
                    bc4Var = bc4Var2;
                    if (!this.g.contains(value.getKey()) || !value.hasCommittedMutations()) {
                    }
                    if (document != null || value == null) {
                        it = it2;
                        if (document != null && value != null) {
                            gc4Var.addChange(fc4.create(fc4.a.ADDED, value));
                        } else if (document == null && value == null) {
                            gc4Var.addChange(fc4.create(fc4.a.REMOVED, document));
                            if (lastDocument != null || firstDocument != null) {
                                z3 = true;
                            }
                        } else {
                            z2 = false;
                        }
                        z2 = true;
                    } else {
                        it = it2;
                        if (document.getData().equals(value.getData())) {
                            if (z4 != z) {
                                gc4Var.addChange(fc4.create(fc4.a.METADATA, value));
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else if (shouldWaitForSyncedDocument(document, value)) {
                            z2 = false;
                        } else {
                            gc4Var.addChange(fc4.create(fc4.a.MODIFIED, value));
                            if ((lastDocument != null && comparator.compare(value, lastDocument) > 0) || (firstDocument != null && comparator.compare(value, firstDocument) < 0)) {
                                z3 = true;
                            }
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (value != null) {
                            bc4VarRemove = bc4VarRemove.add(value);
                            if (value.hasLocalMutations()) {
                                cm7VarRemove = cm7VarRemove2.insert(value.getKey());
                            } else {
                                cm7VarRemove = cm7VarRemove2.remove(value.getKey());
                            }
                        } else {
                            bc4VarRemove = bc4VarRemove.remove(key);
                            cm7VarRemove = cm7VarRemove2.remove(key);
                        }
                        cm7VarRemove2 = cm7VarRemove;
                    }
                    bc4Var2 = bc4Var;
                    it2 = it;
                }
                z = true;
                if (document != null) {
                    it = it2;
                    if (document != null) {
                        if (document == null) {
                        }
                        z2 = false;
                    } else {
                        if (document == null) {
                        }
                        z2 = false;
                    }
                } else {
                    it = it2;
                    if (document != null) {
                        if (document == null) {
                        }
                        z2 = false;
                    } else {
                        if (document == null) {
                        }
                        z2 = false;
                    }
                }
                if (z2) {
                    if (value != null) {
                        bc4VarRemove = bc4VarRemove.add(value);
                        if (value.hasLocalMutations()) {
                            cm7VarRemove = cm7VarRemove2.insert(value.getKey());
                        } else {
                            cm7VarRemove = cm7VarRemove2.remove(value.getKey());
                        }
                    } else {
                        bc4VarRemove = bc4VarRemove.remove(key);
                        cm7VarRemove = cm7VarRemove2.remove(key);
                    }
                    cm7VarRemove2 = cm7VarRemove;
                }
                bc4Var2 = bc4Var;
                it2 = it;
            } else {
                bc4Var = bc4Var2;
            }
            z = false;
            if (document != null) {
                it = it2;
                if (document != null) {
                    if (document == null) {
                    }
                    z2 = false;
                } else {
                    if (document == null) {
                    }
                    z2 = false;
                }
            } else {
                it = it2;
                if (document != null) {
                    if (document == null) {
                    }
                    z2 = false;
                } else {
                    if (document == null) {
                    }
                    z2 = false;
                }
            }
            if (z2) {
                if (value != null) {
                    bc4VarRemove = bc4VarRemove.add(value);
                    if (value.hasLocalMutations()) {
                        cm7VarRemove = cm7VarRemove2.insert(value.getKey());
                    } else {
                        cm7VarRemove = cm7VarRemove2.remove(value.getKey());
                    }
                } else {
                    bc4VarRemove = bc4VarRemove.remove(key);
                    cm7VarRemove = cm7VarRemove2.remove(key);
                }
                cm7VarRemove2 = cm7VarRemove;
            }
            bc4Var2 = bc4Var;
            it2 = it;
        }
        if (this.a.hasLimit()) {
            long size = bc4VarRemove.size();
            long limit = this.a.getLimit();
            while (true) {
                size -= limit;
                if (size <= 0) {
                    break;
                }
                sa4 lastDocument2 = this.a.getLimitType().equals(d3d.a.LIMIT_TO_FIRST) ? bc4VarRemove.getLastDocument() : bc4VarRemove.getFirstDocument();
                bc4VarRemove = bc4VarRemove.remove(lastDocument2.getKey());
                cm7VarRemove2 = cm7VarRemove2.remove(lastDocument2.getKey());
                gc4Var.addChange(fc4.create(fc4.a.REMOVED, lastDocument2));
                limit = 1;
            }
        }
        cm7<fb4> cm7Var = cm7VarRemove2;
        bc4 bc4Var3 = bc4VarRemove;
        n80.hardAssert(!z3 || bVar == null, "View was refilled using docs that themselves needed refilling.", new Object[0]);
        return new b(bc4Var3, gc4Var, cm7Var, z3, null);
    }

    public tfh applyChanges(b bVar, uxf uxfVar, boolean z) {
        sih sihVar;
        n80.hardAssert(!bVar.c, "Cannot apply changes that need a refill", new Object[0]);
        bc4 bc4Var = this.d;
        this.d = bVar.a;
        this.g = bVar.d;
        List<fc4> listA = bVar.b.a();
        final Comparator<sa4> comparator = this.a.comparator();
        Collections.sort(listA, new Comparator() { // from class: mfh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return nfh.lambda$applyChanges$0(comparator, (fc4) obj, (fc4) obj2);
            }
        });
        applyTargetChange(uxfVar);
        List<vs8> listEmptyList = z ? Collections.emptyList() : updateLimboDocuments();
        sih.a aVar = (this.f.size() == 0 && this.c && !z) ? sih.a.SYNCED : sih.a.LOCAL;
        boolean z2 = aVar != this.b;
        this.b = aVar;
        if (listA.size() != 0 || z2) {
            sihVar = new sih(this.a, bVar.a, bc4Var, listA, aVar == sih.a.LOCAL, bVar.d, z2, false, (uxfVar == null || uxfVar.getResumeToken().isEmpty()) ? false : true);
        } else {
            sihVar = null;
        }
        return new tfh(sihVar, listEmptyList);
    }
}
