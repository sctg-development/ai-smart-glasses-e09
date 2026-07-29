package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class r75 {
    public static volatile boolean b = false;
    public static boolean c = true;
    public static final String d = "com.google.protobuf.Extension";
    public static volatile r75 e;
    public static final r75 f = new r75(true);
    public final Map<b, nq6.h<?, ?>> a;

    public static class a {
        public static final Class<?> a = a();

        private a() {
        }

        public static Class<?> a() {
            try {
                return Class.forName(r75.d);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    public static final class b {
        public final Object a;
        public final int b;

        public b(final Object object, final int number) {
            this.a = object;
            this.b = number;
        }

        public boolean equals(final Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    public r75() {
        this.a = new HashMap();
    }

    public static r75 getEmptyRegistry() {
        if (!c) {
            return f;
        }
        r75 r75VarCreateEmpty = e;
        if (r75VarCreateEmpty == null) {
            synchronized (r75.class) {
                try {
                    r75VarCreateEmpty = e;
                    if (r75VarCreateEmpty == null) {
                        r75VarCreateEmpty = o75.createEmpty();
                        e = r75VarCreateEmpty;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return r75VarCreateEmpty;
    }

    public static boolean isEagerlyParseMessageSets() {
        return b;
    }

    public static r75 newInstance() {
        return c ? o75.create() : new r75();
    }

    public static void setEagerlyParseMessageSets(boolean isEagerlyParse) {
        b = isEagerlyParse;
    }

    public final void add(final nq6.h<?, ?> extension) {
        this.a.put(new b(extension.getContainingTypeDefaultInstance(), extension.getNumber()), extension);
    }

    public <ContainingType extends mca> nq6.h<ContainingType, ?> findLiteExtensionByNumber(final ContainingType containingTypeDefaultInstance, final int fieldNumber) {
        return (nq6.h) this.a.get(new b(containingTypeDefaultInstance, fieldNumber));
    }

    public r75 getUnmodifiable() {
        return new r75(this);
    }

    public r75(r75 other) {
        if (other == f) {
            this.a = Collections.emptyMap();
        } else {
            this.a = Collections.unmodifiableMap(other.a);
        }
    }

    public final void add(m75<?, ?> extension) {
        if (nq6.h.class.isAssignableFrom(extension.getClass())) {
            add((nq6.h<?, ?>) extension);
        }
        if (c && o75.a(this)) {
            try {
                getClass().getMethod("add", a.a).invoke(this, extension);
            } catch (Exception e2) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", extension), e2);
            }
        }
    }

    public r75(boolean empty) {
        this.a = Collections.emptyMap();
    }
}
