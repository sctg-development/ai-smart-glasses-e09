package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableGroup\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n1#1,4151:1\n158#2,8:4152\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableGroup\n*L\n3522#1:4152,8\n*E\n"})
public final class e5f implements mn2, Iterable<mn2>, cc8 {

    @dza
    public final d5f a;
    public final int b;
    public final int c;

    public e5f(@dza d5f d5fVar, int i, int i2) {
        this.a = d5fVar;
        this.b = i;
        this.c = i2;
    }

    private static final mn2 find$findAnchoredGroup(e5f e5fVar, ao aoVar) {
        int iAnchorIndex;
        int i;
        if (!e5fVar.a.ownsAnchor(aoVar) || (iAnchorIndex = e5fVar.a.anchorIndex(aoVar)) < (i = e5fVar.b) || iAnchorIndex - i >= f5f.groupSize(e5fVar.a.getGroups(), e5fVar.b)) {
            return null;
        }
        return new e5f(e5fVar.a, iAnchorIndex, e5fVar.c);
    }

    private static final mn2 find$findRelativeGroup(mn2 mn2Var, int i) {
        return (mn2) d92.firstOrNull(d92.drop(mn2Var.getCompositionGroups(), i));
    }

    private final void validateRead() {
        if (this.a.getVersion$runtime_release() != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // defpackage.ln2
    @k1b
    public mn2 find(@dza Object obj) {
        if (obj instanceof ao) {
            return find$findAnchoredGroup(this, (ao) obj);
        }
        if (obj instanceof y9f) {
            y9f y9fVar = (y9f) obj;
            mn2 mn2VarFind = find(y9fVar.getParentIdentity());
            if (mn2VarFind != null) {
                return find$findRelativeGroup(mn2VarFind, y9fVar.getIndex());
            }
        }
        return null;
    }

    @Override // defpackage.ln2
    @dza
    public Iterable<mn2> getCompositionGroups() {
        return this;
    }

    @Override // defpackage.mn2
    @dza
    public Iterable<Object> getData() {
        dz6 dz6VarSourceInformationOf = this.a.sourceInformationOf(this.b);
        return dz6VarSourceInformationOf != null ? new u9f(this.a, this.b, dz6VarSourceInformationOf) : new wf3(this.a, this.b);
    }

    public final int getGroup() {
        return this.b;
    }

    @Override // defpackage.mn2
    public int getGroupSize() {
        return f5f.groupSize(this.a.getGroups(), this.b);
    }

    @Override // defpackage.mn2
    @dza
    public Object getIdentity() {
        validateRead();
        c5f c5fVarOpenReader = this.a.openReader();
        try {
            return c5fVarOpenReader.anchor(this.b);
        } finally {
            c5fVarOpenReader.close();
        }
    }

    @Override // defpackage.mn2
    @dza
    public Object getKey() {
        if (!f5f.hasObjectKey(this.a.getGroups(), this.b)) {
            return Integer.valueOf(f5f.key(this.a.getGroups(), this.b));
        }
        Object obj = this.a.getSlots()[f5f.objectKeyIndex(this.a.getGroups(), this.b)];
        t08.checkNotNull(obj);
        return obj;
    }

    @Override // defpackage.mn2
    @k1b
    public Object getNode() {
        if (f5f.isNode(this.a.getGroups(), this.b)) {
            return this.a.getSlots()[f5f.nodeIndex(this.a.getGroups(), this.b)];
        }
        return null;
    }

    @Override // defpackage.mn2
    public int getSlotsSize() {
        int groupSize = this.b + getGroupSize();
        return (groupSize < this.a.getGroupsSize() ? f5f.dataAnchor(this.a.getGroups(), groupSize) : this.a.getSlotsSize()) - f5f.dataAnchor(this.a.getGroups(), this.b);
    }

    @Override // defpackage.mn2
    @k1b
    public String getSourceInfo() {
        if (f5f.hasAux(this.a.getGroups(), this.b)) {
            Object obj = this.a.getSlots()[f5f.auxIndex(this.a.getGroups(), this.b)];
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
        dz6 dz6VarSourceInformationOf = this.a.sourceInformationOf(this.b);
        if (dz6VarSourceInformationOf != null) {
            return dz6VarSourceInformationOf.getSourceInformation();
        }
        return null;
    }

    @dza
    public final d5f getTable() {
        return this.a;
    }

    public final int getVersion() {
        return this.c;
    }

    @Override // defpackage.ln2
    public boolean isEmpty() {
        return f5f.groupSize(this.a.getGroups(), this.b) == 0;
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<mn2> iterator() {
        validateRead();
        dz6 dz6VarSourceInformationOf = this.a.sourceInformationOf(this.b);
        if (dz6VarSourceInformationOf != null) {
            d5f d5fVar = this.a;
            int i = this.b;
            return new v9f(d5fVar, i, dz6VarSourceInformationOf, new fo(i));
        }
        d5f d5fVar2 = this.a;
        int i2 = this.b;
        return new bz6(d5fVar2, i2 + 1, i2 + f5f.groupSize(d5fVar2.getGroups(), this.b));
    }

    public /* synthetic */ e5f(d5f d5fVar, int i, int i2, int i3, oo3 oo3Var) {
        this(d5fVar, i, (i3 & 4) != 0 ? d5fVar.getVersion$runtime_release() : i2);
    }
}
