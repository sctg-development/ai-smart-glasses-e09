package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public abstract class pug<T> extends fug<T> {
    public final TypeVariable<?> a;

    public pug() {
        Type typeA = a();
        bqc.checkArgument(typeA instanceof TypeVariable, "%s should be a type variable.", typeA);
        this.a = (TypeVariable) typeA;
    }

    public final boolean equals(@tv1 Object o) {
        if (o instanceof pug) {
            return this.a.equals(((pug) o).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
