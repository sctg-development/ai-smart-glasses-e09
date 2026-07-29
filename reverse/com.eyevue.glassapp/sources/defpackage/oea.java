package defpackage;

import java.lang.reflect.Method;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public enum oea {
    NAME_ASCENDING(nea.b),
    JVM(null),
    DEFAULT(nea.a);

    public final Comparator<Method> a;

    oea(Comparator comparator) {
        this.a = comparator;
    }

    public Comparator<Method> getComparator() {
        return this.a;
    }
}
