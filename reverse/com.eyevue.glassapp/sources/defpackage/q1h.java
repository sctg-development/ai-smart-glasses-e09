package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class q1h extends as7 {

    @dza
    public final ysh b;

    public q1h(@dza ysh yshVar) {
        super(null);
        this.b = yshVar;
    }

    @Override // defpackage.as7
    @dza
    public ysh calculateInsets(@dza ysh yshVar) {
        return jvh.union(this.b, yshVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q1h) {
            return t08.areEqual(((q1h) obj).b, this.b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }
}
