package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class x9f implements mn2, Iterable<mn2>, cc8 {

    @dza
    public final d5f a;
    public final int b;

    @dza
    public final dz6 c;

    @dza
    public final w9f d;

    @dza
    public final Object e;

    @dza
    public final Iterable<mn2> f = this;

    public x9f(@dza d5f d5fVar, int i, @dza dz6 dz6Var, @dza w9f w9fVar) {
        this.a = d5fVar;
        this.b = i;
        this.c = dz6Var;
        this.d = w9fVar;
        this.e = Integer.valueOf(dz6Var.getKey());
    }

    @Override // defpackage.ln2
    @dza
    public Iterable<mn2> getCompositionGroups() {
        return this.f;
    }

    @Override // defpackage.mn2
    @dza
    public Iterable<Object> getData() {
        return new u9f(this.a, this.b, this.c);
    }

    @Override // defpackage.mn2
    @dza
    public Object getIdentity() {
        return this.d.getIdentity(this.a);
    }

    @dza
    public final w9f getIdentityPath() {
        return this.d;
    }

    @Override // defpackage.mn2
    @dza
    public Object getKey() {
        return this.e;
    }

    @Override // defpackage.mn2
    @k1b
    public Object getNode() {
        return null;
    }

    public final int getParent() {
        return this.b;
    }

    @Override // defpackage.mn2
    @k1b
    public String getSourceInfo() {
        return this.c.getSourceInformation();
    }

    @dza
    public final dz6 getSourceInformation() {
        return this.c;
    }

    @dza
    public final d5f getTable() {
        return this.a;
    }

    @Override // defpackage.ln2
    public boolean isEmpty() {
        ArrayList<Object> groups = this.c.getGroups();
        boolean z = false;
        if (groups != null && !groups.isEmpty()) {
            z = true;
        }
        return !z;
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<mn2> iterator() {
        return new v9f(this.a, this.b, this.c, this.d);
    }
}
