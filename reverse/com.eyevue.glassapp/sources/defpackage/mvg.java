package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public abstract class mvg {
    public final Set<Type> a = sne.newHashSet();

    public void a(Class<?> t) {
    }

    public void b(GenericArrayType t) {
    }

    public void c(ParameterizedType t) {
    }

    public void d(TypeVariable<?> t) {
    }

    public void e(WildcardType t) {
    }

    public final void visit(Type... types) {
        for (Type type : types) {
            if (type != null && this.a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        d((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        e((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        c((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        a((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            throw new AssertionError("Unknown type: " + type);
                        }
                        b((GenericArrayType) type);
                    }
                } catch (Throwable th) {
                    this.a.remove(type);
                    throw th;
                }
            }
        }
    }
}
