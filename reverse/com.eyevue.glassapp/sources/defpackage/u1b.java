package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class u1b<T> implements tc8<T> {

    @dza
    public final tc8<T> a;

    @dza
    public final hhe b;

    public u1b(@dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "serializer");
        this.a = tc8Var;
        this.b = new ihe(tc8Var.getDescriptor());
    }

    @Override // defpackage.t04
    @k1b
    public T deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return vj3Var.decodeNotNullMark() ? (T) vj3Var.decodeSerializableValue(this.a) : (T) vj3Var.decodeNull();
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && u1b.class == obj.getClass() && t08.areEqual(this.a, ((u1b) obj).a);
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @k1b T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        if (t == null) {
            et4Var.encodeNull();
        } else {
            et4Var.encodeNotNullMark();
            et4Var.encodeSerializableValue(this.a, t);
        }
    }
}
