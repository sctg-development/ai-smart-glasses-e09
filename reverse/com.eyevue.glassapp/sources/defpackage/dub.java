package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class dub extends as7 {

    @dza
    public final cub b;

    public dub(@dza cub cubVar) {
        super(null);
        this.b = cubVar;
    }

    @Override // defpackage.as7
    @dza
    public ysh calculateInsets(@dza ysh yshVar) {
        return jvh.add(jvh.asInsets(this.b), yshVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dub) {
            return t08.areEqual(((dub) obj).b, this.b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }
}
