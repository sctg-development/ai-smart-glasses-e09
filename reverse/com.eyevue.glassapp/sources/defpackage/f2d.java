package defpackage;

import com.blankj.utilcode.util.f;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes5.dex */
public final class f2d<T> {
    public final Class<? extends Annotation> a;
    public final Class<T> b;

    public @interface a {
    }

    public f2d(Class<? extends Annotation> cls, Class<T> cls2) {
        this.a = cls;
        this.b = cls2;
    }

    @kya
    public static <T> f2d<T> qualified(Class<? extends Annotation> cls, Class<T> cls2) {
        return new f2d<>(cls, cls2);
    }

    @kya
    public static <T> f2d<T> unqualified(Class<T> cls) {
        return new f2d<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f2d.class != obj.getClass()) {
            return false;
        }
        f2d f2dVar = (f2d) obj;
        if (this.b.equals(f2dVar.b)) {
            return this.a.equals(f2dVar.a);
        }
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        if (this.a == a.class) {
            return this.b.getName();
        }
        return "@" + this.a.getName() + f.z + this.b.getName();
    }
}
