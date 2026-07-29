package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SourceInformationGroupIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4151:1\n1#2:4152\n*E\n"})
public final class v9f implements Iterator<mn2>, cc8 {

    @dza
    public final d5f a;
    public final int b;

    @dza
    public final dz6 c;

    @dza
    public final w9f d;
    public final int e;
    public int f;

    public v9f(@dza d5f d5fVar, int i, @dza dz6 dz6Var, @dza w9f w9fVar) {
        this.a = d5fVar;
        this.b = i;
        this.c = dz6Var;
        this.d = w9fVar;
        this.e = d5fVar.getVersion$runtime_release();
    }

    @dza
    public final dz6 getGroup() {
        return this.c;
    }

    public final int getParent() {
        return this.b;
    }

    @dza
    public final w9f getPath() {
        return this.d;
    }

    @dza
    public final d5f getTable() {
        return this.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList<Object> groups = this.c.getGroups();
        return groups != null && this.f < groups.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @dza
    public mn2 next() {
        Object obj;
        ArrayList<Object> groups = this.c.getGroups();
        if (groups != null) {
            int i = this.f;
            this.f = i + 1;
            obj = groups.get(i);
        } else {
            obj = null;
        }
        if (obj instanceof ao) {
            return new e5f(this.a, ((ao) obj).getLocation$runtime_release(), this.e);
        }
        if (obj instanceof dz6) {
            return new x9f(this.a, this.b, (dz6) obj, new tfd(this.d, this.f - 1));
        }
        qm2.composeRuntimeError("Unexpected group information structure");
        throw new bg8();
    }
}
