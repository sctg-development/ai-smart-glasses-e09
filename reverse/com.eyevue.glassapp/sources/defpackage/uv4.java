package defpackage;

import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: loaded from: classes7.dex */
public final class uv4<E extends Enum<E>> implements Serializable {

    @dza
    public static final a b = new a(null);
    private static final long serialVersionUID = 0;

    @dza
    public final Class<E> a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public uv4(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "entries");
        Class<E> cls = (Class<E>) eArr.getClass().getComponentType();
        t08.checkNotNull(cls);
        this.a = cls;
    }

    private final Object readResolve() {
        E[] enumConstants = this.a.getEnumConstants();
        t08.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
        return sv4.enumEntries(enumConstants);
    }
}
