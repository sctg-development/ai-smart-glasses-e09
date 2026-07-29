package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@g17
@mp4
public final class dk1 {
    public static final dcf o = dcf.on(g2.g).trimResults();
    public static final dcf p = dcf.on('=').trimResults();
    public static final uk7<String, m> q;

    @tv1
    @nkh
    public Integer a;

    @tv1
    @nkh
    public Long b;

    @tv1
    @nkh
    public Long c;

    @tv1
    @nkh
    public Integer d;

    @tv1
    @nkh
    public zz8.t e;

    @tv1
    @nkh
    public zz8.t f;

    @tv1
    @nkh
    public Boolean g;

    @nkh
    public long h;

    @tv1
    @nkh
    public TimeUnit i;

    @nkh
    public long j;

    @tv1
    @nkh
    public TimeUnit k;

    @nkh
    public long l;

    @tv1
    @nkh
    public TimeUnit m;
    public final String n;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zz8.t.values().length];
            a = iArr;
            try {
                iArr[zz8.t.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[zz8.t.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class b extends d {
        @Override // dk1.d
        public void a(dk1 spec, long duration, TimeUnit unit) {
            bqc.checkArgument(spec.k == null, "expireAfterAccess already set");
            spec.j = duration;
            spec.k = unit;
        }
    }

    public static class c extends f {
        @Override // dk1.f
        public void a(dk1 spec, int value) {
            Integer num = spec.d;
            bqc.checkArgument(num == null, "concurrency level was already set to %s", num);
            spec.d = Integer.valueOf(value);
        }
    }

    public static abstract class d implements m {
        public abstract void a(dk1 spec, long duration, TimeUnit unit);

        @Override // dk1.m
        public void parse(dk1 spec, String key, @tv1 String value) {
            TimeUnit timeUnit;
            if (hlf.isNullOrEmpty(value)) {
                throw new IllegalArgumentException("value of key " + key + " omitted");
            }
            try {
                char cCharAt = value.charAt(value.length() - 1);
                if (cCharAt == 'd') {
                    timeUnit = TimeUnit.DAYS;
                } else if (cCharAt == 'h') {
                    timeUnit = TimeUnit.HOURS;
                } else if (cCharAt == 'm') {
                    timeUnit = TimeUnit.MINUTES;
                } else {
                    if (cCharAt != 's') {
                        throw new IllegalArgumentException(dk1.format("key %s invalid unit: was %s, must end with one of [dhms]", key, value));
                    }
                    timeUnit = TimeUnit.SECONDS;
                }
                a(spec, Long.parseLong(value.substring(0, value.length() - 1)), timeUnit);
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(dk1.format("key %s value set to %s, must be integer", key, value));
            }
        }
    }

    public static class e extends f {
        @Override // dk1.f
        public void a(dk1 spec, int value) {
            Integer num = spec.a;
            bqc.checkArgument(num == null, "initial capacity was already set to %s", num);
            spec.a = Integer.valueOf(value);
        }
    }

    public static abstract class f implements m {
        public abstract void a(dk1 spec, int value);

        @Override // dk1.m
        public void parse(dk1 spec, String key, String value) {
            if (!hlf.isNullOrEmpty(value)) {
                try {
                    a(spec, Integer.parseInt(value));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(dk1.format("key %s value set to %s, must be integer", key, value), e);
                }
            } else {
                throw new IllegalArgumentException("value of key " + key + " omitted");
            }
        }
    }

    public static class g implements m {
        public final zz8.t a;

        public g(zz8.t strength) {
            this.a = strength;
        }

        @Override // dk1.m
        public void parse(dk1 spec, String key, @tv1 String value) {
            bqc.checkArgument(value == null, "key %s does not take values", key);
            zz8.t tVar = spec.e;
            bqc.checkArgument(tVar == null, "%s was already set to %s", key, tVar);
            spec.e = this.a;
        }
    }

    public static abstract class h implements m {
        public abstract void a(dk1 spec, long value);

        @Override // dk1.m
        public void parse(dk1 spec, String key, String value) {
            if (!hlf.isNullOrEmpty(value)) {
                try {
                    a(spec, Long.parseLong(value));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(dk1.format("key %s value set to %s, must be integer", key, value), e);
                }
            } else {
                throw new IllegalArgumentException("value of key " + key + " omitted");
            }
        }
    }

    public static class i extends h {
        @Override // dk1.h
        public void a(dk1 spec, long value) {
            Long l = spec.b;
            bqc.checkArgument(l == null, "maximum size was already set to %s", l);
            Long l2 = spec.c;
            bqc.checkArgument(l2 == null, "maximum weight was already set to %s", l2);
            spec.b = Long.valueOf(value);
        }
    }

    public static class j extends h {
        @Override // dk1.h
        public void a(dk1 spec, long value) {
            Long l = spec.c;
            bqc.checkArgument(l == null, "maximum weight was already set to %s", l);
            Long l2 = spec.b;
            bqc.checkArgument(l2 == null, "maximum size was already set to %s", l2);
            spec.c = Long.valueOf(value);
        }
    }

    public static class k implements m {
        @Override // dk1.m
        public void parse(dk1 spec, String key, @tv1 String value) {
            bqc.checkArgument(value == null, "recordStats does not take values");
            bqc.checkArgument(spec.g == null, "recordStats already set");
            spec.g = Boolean.TRUE;
        }
    }

    public static class l extends d {
        @Override // dk1.d
        public void a(dk1 spec, long duration, TimeUnit unit) {
            bqc.checkArgument(spec.m == null, "refreshAfterWrite already set");
            spec.l = duration;
            spec.m = unit;
        }
    }

    public interface m {
        void parse(dk1 spec, String key, @tv1 String value);
    }

    public static class n implements m {
        public final zz8.t a;

        public n(zz8.t strength) {
            this.a = strength;
        }

        @Override // dk1.m
        public void parse(dk1 spec, String key, @tv1 String value) {
            bqc.checkArgument(value == null, "key %s does not take values", key);
            zz8.t tVar = spec.f;
            bqc.checkArgument(tVar == null, "%s was already set to %s", key, tVar);
            spec.f = this.a;
        }
    }

    public static class o extends d {
        @Override // dk1.d
        public void a(dk1 spec, long duration, TimeUnit unit) {
            bqc.checkArgument(spec.i == null, "expireAfterWrite already set");
            spec.h = duration;
            spec.i = unit;
        }
    }

    static {
        uk7.d dVarPut = uk7.builder().put("initialCapacity", new e()).put("maximumSize", new i()).put("maximumWeight", new j()).put("concurrencyLevel", new c());
        zz8.t tVar = zz8.t.c;
        q = dVarPut.put("weakKeys", new g(tVar)).put("softValues", new n(zz8.t.b)).put("weakValues", new n(tVar)).put("recordStats", new k()).put("expireAfterAccess", new b()).put("expireAfterWrite", new o()).put("refreshAfterWrite", new l()).put("refreshInterval", new l()).buildOrThrow();
    }

    private dk1(String specification) {
        this.n = specification;
    }

    public static dk1 disableCaching() {
        return parse("maximumSize=0");
    }

    @tv1
    private static Long durationInNanos(long duration, @tv1 TimeUnit unit) {
        if (unit == null) {
            return null;
        }
        return Long.valueOf(unit.toNanos(duration));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String format(String format, Object... args) {
        return String.format(Locale.ROOT, format, args);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static dk1 parse(String cacheBuilderSpecification) {
        dk1 dk1Var = new dk1(cacheBuilderSpecification);
        if (!cacheBuilderSpecification.isEmpty()) {
            for (String str : o.split(cacheBuilderSpecification)) {
                qk7 qk7VarCopyOf = qk7.copyOf(p.split(str));
                bqc.checkArgument(!qk7VarCopyOf.isEmpty(), "blank key-value pair");
                bqc.checkArgument(qk7VarCopyOf.size() <= 2, "key-value pair %s with more than one equals sign", str);
                String str2 = (String) qk7VarCopyOf.get(0);
                m mVar = q.get(str2);
                bqc.checkArgument(mVar != null, "unknown key %s", str2);
                mVar.parse(dk1Var, str2, qk7VarCopyOf.size() == 1 ? null : (String) qk7VarCopyOf.get(1));
            }
        }
        return dk1Var;
    }

    public ck1<Object, Object> b() {
        ck1<Object, Object> ck1VarNewBuilder = ck1.newBuilder();
        Integer num = this.a;
        if (num != null) {
            ck1VarNewBuilder.initialCapacity(num.intValue());
        }
        Long l2 = this.b;
        if (l2 != null) {
            ck1VarNewBuilder.maximumSize(l2.longValue());
        }
        Long l3 = this.c;
        if (l3 != null) {
            ck1VarNewBuilder.maximumWeight(l3.longValue());
        }
        Integer num2 = this.d;
        if (num2 != null) {
            ck1VarNewBuilder.concurrencyLevel(num2.intValue());
        }
        zz8.t tVar = this.e;
        if (tVar != null) {
            if (a.a[tVar.ordinal()] != 1) {
                throw new AssertionError();
            }
            ck1VarNewBuilder.weakKeys();
        }
        zz8.t tVar2 = this.f;
        if (tVar2 != null) {
            int i2 = a.a[tVar2.ordinal()];
            if (i2 == 1) {
                ck1VarNewBuilder.weakValues();
            } else {
                if (i2 != 2) {
                    throw new AssertionError();
                }
                ck1VarNewBuilder.softValues();
            }
        }
        Boolean bool = this.g;
        if (bool != null && bool.booleanValue()) {
            ck1VarNewBuilder.recordStats();
        }
        TimeUnit timeUnit = this.i;
        if (timeUnit != null) {
            ck1VarNewBuilder.expireAfterWrite(this.h, timeUnit);
        }
        TimeUnit timeUnit2 = this.k;
        if (timeUnit2 != null) {
            ck1VarNewBuilder.expireAfterAccess(this.j, timeUnit2);
        }
        TimeUnit timeUnit3 = this.m;
        if (timeUnit3 != null) {
            ck1VarNewBuilder.refreshAfterWrite(this.l, timeUnit3);
        }
        return ck1VarNewBuilder;
    }

    public boolean equals(@tv1 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dk1)) {
            return false;
        }
        dk1 dk1Var = (dk1) obj;
        return v3b.equal(this.a, dk1Var.a) && v3b.equal(this.b, dk1Var.b) && v3b.equal(this.c, dk1Var.c) && v3b.equal(this.d, dk1Var.d) && v3b.equal(this.e, dk1Var.e) && v3b.equal(this.f, dk1Var.f) && v3b.equal(this.g, dk1Var.g) && v3b.equal(durationInNanos(this.h, this.i), durationInNanos(dk1Var.h, dk1Var.i)) && v3b.equal(durationInNanos(this.j, this.k), durationInNanos(dk1Var.j, dk1Var.k)) && v3b.equal(durationInNanos(this.l, this.m), durationInNanos(dk1Var.l, dk1Var.m));
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b, this.c, this.d, this.e, this.f, this.g, durationInNanos(this.h, this.i), durationInNanos(this.j, this.k), durationInNanos(this.l, this.m));
    }

    public String toParsableString() {
        return this.n;
    }

    public String toString() {
        return tia.toStringHelper(this).addValue(toParsableString()).toString();
    }
}
