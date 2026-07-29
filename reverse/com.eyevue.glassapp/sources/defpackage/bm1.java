package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@aw1
@ak7
public final class bm1 {
    public static final bm1 k;

    @i1b
    public final ii3 a;

    @i1b
    public final Executor b;

    @i1b
    public final String c;

    @i1b
    public final zl1 d;

    @i1b
    public final String e;
    public final Object[][] f;
    public final List<f22.a> g;

    @i1b
    public final Boolean h;

    @i1b
    public final Integer i;

    @i1b
    public final Integer j;

    public static class b {
        public ii3 a;
        public Executor b;
        public String c;
        public zl1 d;
        public String e;
        public Object[][] f;
        public List<f22.a> g;
        public Boolean h;
        public Integer i;
        public Integer j;

        /* JADX INFO: Access modifiers changed from: private */
        public bm1 build() {
            return new bm1(this);
        }
    }

    public static final class c<T> {
        public final String a;
        public final T b;

        private c(String str, T t) {
            this.a = str;
            this.b = t;
        }

        public static <T> c<T> create(String str) {
            bqc.checkNotNull(str, "debugString");
            return new c<>(str, null);
        }

        public static <T> c<T> createWithDefault(String str, T t) {
            bqc.checkNotNull(str, "debugString");
            return new c<>(str, t);
        }

        @h55("https://github.com/grpc/grpc-java/issues/1869")
        @Deprecated
        public static <T> c<T> of(String str, T t) {
            bqc.checkNotNull(str, "debugString");
            return new c<>(str, t);
        }

        public T getDefault() {
            return this.b;
        }

        public String toString() {
            return this.a;
        }
    }

    static {
        b bVar = new b();
        bVar.f = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        bVar.g = Collections.emptyList();
        k = bVar.build();
    }

    private static b toBuilder(bm1 bm1Var) {
        b bVar = new b();
        bVar.a = bm1Var.a;
        bVar.b = bm1Var.b;
        bVar.c = bm1Var.c;
        bVar.d = bm1Var.d;
        bVar.e = bm1Var.e;
        bVar.f = bm1Var.f;
        bVar.g = bm1Var.g;
        bVar.h = bm1Var.h;
        bVar.i = bm1Var.i;
        bVar.j = bm1Var.j;
        return bVar;
    }

    public Boolean a() {
        return this.h;
    }

    @h55("https://github.com/grpc/grpc-java/issues/1767")
    @i1b
    public String getAuthority() {
        return this.c;
    }

    @i1b
    public String getCompressor() {
        return this.e;
    }

    @i1b
    public zl1 getCredentials() {
        return this.d;
    }

    @i1b
    public ii3 getDeadline() {
        return this.a;
    }

    @i1b
    public Executor getExecutor() {
        return this.b;
    }

    @h55("https://github.com/grpc/grpc-java/issues/2563")
    @i1b
    public Integer getMaxInboundMessageSize() {
        return this.i;
    }

    @h55("https://github.com/grpc/grpc-java/issues/2563")
    @i1b
    public Integer getMaxOutboundMessageSize() {
        return this.j;
    }

    @h55("https://github.com/grpc/grpc-java/issues/1869")
    public <T> T getOption(c<T> cVar) {
        bqc.checkNotNull(cVar, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.f;
            if (i >= objArr.length) {
                return (T) cVar.b;
            }
            if (cVar.equals(objArr[i][0])) {
                return (T) this.f[i][1];
            }
            i++;
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/2861")
    public List<f22.a> getStreamTracerFactories() {
        return this.g;
    }

    public boolean isWaitForReady() {
        return Boolean.TRUE.equals(this.h);
    }

    public String toString() {
        tia.b bVarAdd = tia.toStringHelper(this).add("deadline", this.a).add("authority", this.c).add("callCredentials", this.d);
        Executor executor = this.b;
        return bVarAdd.add("executor", executor != null ? executor.getClass() : null).add("compressorName", this.e).add("customOptions", Arrays.deepToString(this.f)).add("waitForReady", isWaitForReady()).add("maxInboundMessageSize", this.i).add("maxOutboundMessageSize", this.j).add("streamTracerFactories", this.g).toString();
    }

    @h55("https://github.com/grpc/grpc-java/issues/1767")
    public bm1 withAuthority(@i1b String str) {
        b builder = toBuilder(this);
        builder.c = str;
        return builder.build();
    }

    public bm1 withCallCredentials(@i1b zl1 zl1Var) {
        b builder = toBuilder(this);
        builder.d = zl1Var;
        return builder.build();
    }

    public bm1 withCompression(@i1b String str) {
        b builder = toBuilder(this);
        builder.e = str;
        return builder.build();
    }

    public bm1 withDeadline(@i1b ii3 ii3Var) {
        b builder = toBuilder(this);
        builder.a = ii3Var;
        return builder.build();
    }

    public bm1 withDeadlineAfter(long j, TimeUnit timeUnit) {
        return withDeadline(ii3.after(j, timeUnit));
    }

    public bm1 withExecutor(@i1b Executor executor) {
        b builder = toBuilder(this);
        builder.b = executor;
        return builder.build();
    }

    @h55("https://github.com/grpc/grpc-java/issues/2563")
    public bm1 withMaxInboundMessageSize(int i) {
        bqc.checkArgument(i >= 0, "invalid maxsize %s", i);
        b builder = toBuilder(this);
        builder.i = Integer.valueOf(i);
        return builder.build();
    }

    @h55("https://github.com/grpc/grpc-java/issues/2563")
    public bm1 withMaxOutboundMessageSize(int i) {
        bqc.checkArgument(i >= 0, "invalid maxsize %s", i);
        b builder = toBuilder(this);
        builder.j = Integer.valueOf(i);
        return builder.build();
    }

    public <T> bm1 withOption(c<T> cVar, T t) {
        bqc.checkNotNull(cVar, "key");
        bqc.checkNotNull(t, "value");
        b builder = toBuilder(this);
        int i = 0;
        while (true) {
            Object[][] objArr = this.f;
            if (i >= objArr.length) {
                i = -1;
                break;
            }
            if (cVar.equals(objArr[i][0])) {
                break;
            }
            i++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.f.length + (i == -1 ? 1 : 0), 2);
        builder.f = objArr2;
        Object[][] objArr3 = this.f;
        System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
        if (i == -1) {
            builder.f[this.f.length] = new Object[]{cVar, t};
        } else {
            builder.f[i] = new Object[]{cVar, t};
        }
        return builder.build();
    }

    @h55("https://github.com/grpc/grpc-java/issues/2861")
    public bm1 withStreamTracerFactory(f22.a aVar) {
        ArrayList arrayList = new ArrayList(this.g.size() + 1);
        arrayList.addAll(this.g);
        arrayList.add(aVar);
        b builder = toBuilder(this);
        builder.g = Collections.unmodifiableList(arrayList);
        return builder.build();
    }

    public bm1 withWaitForReady() {
        b builder = toBuilder(this);
        builder.h = Boolean.TRUE;
        return builder.build();
    }

    public bm1 withoutWaitForReady() {
        b builder = toBuilder(this);
        builder.h = Boolean.FALSE;
        return builder.build();
    }

    private bm1(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
    }
}
