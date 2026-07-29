package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class jy7 {
    public static final AtomicLong d = new AtomicLong();
    public final String a;

    @i1b
    public final String b;
    public final long c;

    public jy7(String str, String str2, long j) {
        bqc.checkNotNull(str, "typeName");
        bqc.checkArgument(!str.isEmpty(), "empty type");
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public static long a() {
        return d.incrementAndGet();
    }

    public static jy7 allocate(Class<?> cls, @i1b String str) {
        return allocate(getClassName(cls), str);
    }

    private static String getClassName(Class<?> cls) {
        String simpleName = ((Class) bqc.checkNotNull(cls, "type")).getSimpleName();
        return !simpleName.isEmpty() ? simpleName : cls.getName().substring(cls.getPackage().getName().length() + 1);
    }

    @i1b
    public String getDetails() {
        return this.b;
    }

    public long getId() {
        return this.c;
    }

    public String getTypeName() {
        return this.a;
    }

    public String shortName() {
        return this.a + "<" + this.c + ">";
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(shortName());
        if (this.b != null) {
            sb.append(": (");
            sb.append(this.b);
            sb.append(')');
        }
        return sb.toString();
    }

    public static jy7 allocate(String str, @i1b String str2) {
        return new jy7(str, str2, a());
    }
}
