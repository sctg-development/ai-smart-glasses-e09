package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class q75 {
    public static volatile boolean b = false;
    public static final String c = "androidx.datastore.preferences.protobuf.Extension";
    public static volatile q75 d;
    public static final q75 e = new q75(true);
    public final Map<b, mq6.h<?, ?>> a;

    public static class a {
        public static final Class<?> a = a();

        private a() {
        }

        public static Class<?> a() {
            try {
                return Class.forName(q75.c);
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

    public q75() {
        this.a = new HashMap();
    }

    public static q75 getEmptyRegistry() {
        if (ezc.d) {
            return e;
        }
        q75 q75VarCreateEmpty = d;
        if (q75VarCreateEmpty == null) {
            synchronized (q75.class) {
                try {
                    q75VarCreateEmpty = d;
                    if (q75VarCreateEmpty == null) {
                        q75VarCreateEmpty = p75.createEmpty();
                        d = q75VarCreateEmpty;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return q75VarCreateEmpty;
    }

    public static boolean isEagerlyParseMessageSets() {
        return b;
    }

    public static q75 newInstance() {
        return ezc.d ? new q75() : p75.create();
    }

    public static void setEagerlyParseMessageSets(boolean isEagerlyParse) {
        b = isEagerlyParse;
    }

    public final void add(final mq6.h<?, ?> extension) {
        this.a.put(new b(extension.getContainingTypeDefaultInstance(), extension.getNumber()), extension);
    }

    public <ContainingType extends lca> mq6.h<ContainingType, ?> findLiteExtensionByNumber(final ContainingType containingTypeDefaultInstance, final int fieldNumber) {
        return (mq6.h) this.a.get(new b(containingTypeDefaultInstance, fieldNumber));
    }

    public q75 getUnmodifiable() {
        return new q75(this);
    }

    public q75(q75 other) {
        if (other == e) {
            this.a = Collections.emptyMap();
        } else {
            this.a = Collections.unmodifiableMap(other.a);
        }
    }

    public final void add(n75<?, ?> extension) {
        if (mq6.h.class.isAssignableFrom(extension.getClass())) {
            add((mq6.h<?, ?>) extension);
        }
        if (ezc.d || !p75.a(this)) {
            return;
        }
        try {
            getClass().getMethod("add", a.a).invoke(this, extension);
        } catch (Exception e2) {
            throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", extension), e2);
        }
    }

    public q75(boolean empty) {
        this.a = Collections.emptyMap();
    }
}
