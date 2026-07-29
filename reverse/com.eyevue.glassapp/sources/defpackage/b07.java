package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class b07 {
    public static final long A;
    public static final long B = Long.MAX_VALUE;
    public static final long C;
    public static final long D;
    public static final long E = Long.MAX_VALUE;
    public static final m0d F;
    public static final m0d G;
    public static final String H = "pick_first";
    public static final bm1.c<Boolean> I;
    public static final f22 J;
    public static final dre.d<Executor> K;
    public static final dre.d<ScheduledExecutorService> L;
    public static final qqf<vhf> M;
    public static final bda.i<String> e;
    public static final bda.i<byte[]> f;
    public static final bda.i<String> g;
    public static final bda.i<byte[]> h;
    public static final bda.i<String> i;
    public static final bda.i<String> j;
    public static final bda.i<String> k;
    public static final bda.i<String> l;
    public static final int m = 80;
    public static final int n = 443;
    public static final String o = "application/grpc";
    public static final String p = "POST";
    public static final String q = "trailers";
    public static final String s = "grpc-encoding";
    public static final String t = "grpc-accept-encoding";
    public static final String u = "content-encoding";
    public static final String v = "accept-encoding";
    public static final int w = 4194304;
    public static final int x = 8192;
    public static final dcf y;
    public static final String z = "1.62.2";
    public static final Logger a = Logger.getLogger(b07.class.getName());
    public static final Set<fhf.b> b = Collections.unmodifiableSet(EnumSet.of(fhf.b.OK, fhf.b.INVALID_ARGUMENT, fhf.b.NOT_FOUND, fhf.b.ALREADY_EXISTS, fhf.b.FAILED_PRECONDITION, fhf.b.ABORTED, fhf.b.OUT_OF_RANGE, fhf.b.DATA_LOSS));
    public static final Charset c = Charset.forName("US-ASCII");
    public static final String r = "grpc-timeout";
    public static final bda.i<Long> d = bda.i.of(r, new k());

    public class a implements m0d {
        @Override // defpackage.m0d
        @i1b
        public l0d proxyFor(SocketAddress socketAddress) {
            return null;
        }
    }

    public class b extends f22 {
    }

    public class c implements dre.d<Executor> {
        public static final String a = "grpc-default-executor";

        public String toString() {
            return a;
        }

        @Override // dre.d
        public void close(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // dre.d
        public Executor create() {
            return Executors.newCachedThreadPool(b07.getThreadFactory("grpc-default-executor-%d", true));
        }
    }

    public class d implements dre.d<ScheduledExecutorService> {
        @Override // dre.d
        public void close(ScheduledExecutorService scheduledExecutorService) {
            scheduledExecutorService.shutdown();
        }

        @Override // dre.d
        public ScheduledExecutorService create() {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, b07.getThreadFactory("grpc-timer-%d", true));
            try {
                scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
            return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
        }
    }

    public class e implements qqf<vhf> {
        @Override // defpackage.qqf
        public vhf get() {
            return vhf.createUnstarted();
        }
    }

    public class f implements g22 {
        public final /* synthetic */ f22.a a;
        public final /* synthetic */ g22 b;

        public f(f22.a aVar, g22 g22Var) {
            this.a = aVar;
            this.b = g22Var;
        }

        @Override // defpackage.hz7
        public jy7 getLogId() {
            return this.b.getLogId();
        }

        @Override // defpackage.ey7
        public lx8<kx7.l> getStats() {
            return this.b.getStats();
        }

        @Override // defpackage.g22
        public d22 newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) {
            f22 f22VarNewClientStreamTracer = this.a.newClientStreamTracer(f22.b.newBuilder().setCallOptions(bm1Var).build(), bdaVar);
            bqc.checkState(f22VarArr[f22VarArr.length - 1] == b07.J, "lb tracer already assigned");
            f22VarArr[f22VarArr.length - 1] = f22VarNewClientStreamTracer;
            return this.b.newStream(heaVar, bdaVar, bm1Var, f22VarArr);
        }

        @Override // defpackage.g22
        public void ping(g22.a aVar, Executor executor) {
            this.b.ping(aVar, executor);
        }
    }

    public static final class g implements my7.a<byte[]> {
        private g() {
        }

        public /* synthetic */ g(a aVar) {
            this();
        }

        @Override // bda.m
        public byte[] parseAsciiString(byte[] bArr) {
            return bArr;
        }

        @Override // bda.m
        public byte[] toAsciiString(byte[] bArr) {
            return bArr;
        }
    }

    public static class h {
        public static final char[] a = "0123456789ABCDEF".toCharArray();
        public static final Set<Character> b = Collections.unmodifiableSet(new HashSet(Arrays.asList('-', '_', Character.valueOf(jo7.c), '~')));
        public static final Set<Character> c = Collections.unmodifiableSet(new HashSet(Arrays.asList('!', Character.valueOf(rwg.c), '&', '\'', '(', ')', '*', '+', Character.valueOf(g2.g), Character.valueOf(tqh.l), '=')));
        public static final Set<Character> d = Collections.unmodifiableSet(new HashSet(Arrays.asList(':', Character.valueOf(g2.k), Character.valueOf(g2.l), '@')));

        public static String encodeAuthority(String str) {
            bqc.checkNotNull(str, "authority");
            int length = str.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (shouldEscape(str.charAt(i2))) {
                    i++;
                }
            }
            if (i == 0) {
                return str;
            }
            StringBuilder sb = new StringBuilder((i * 2) + length);
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if (shouldEscape(cCharAt)) {
                    sb.append('%');
                    char[] cArr = a;
                    sb.append(cArr[cCharAt >>> 4]);
                    sb.append(cArr[cCharAt & 15]);
                } else {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }

        private static boolean shouldEscape(char c2) {
            if (c2 > 127) {
                return false;
            }
            if ((c2 < 'a' || c2 > 'z') && (c2 < 'A' || c2 > 'Z')) {
                return ((c2 >= '0' && c2 <= '9') || b.contains(Character.valueOf(c2)) || c.contains(Character.valueOf(c2)) || d.contains(Character.valueOf(c2))) ? false : true;
            }
            return false;
        }
    }

    @ak7
    public static final class i {
        public final String a;
        public final String b;

        public /* synthetic */ i(String str, String str2, a aVar) {
            this(str, str2);
        }

        public String getImplementationVersion() {
            return this.b;
        }

        public String getUserAgent() {
            return this.a;
        }

        public String toString() {
            return this.a + com.blankj.utilcode.util.f.z + this.b;
        }

        private i(String str, String str2) {
            this.a = (String) bqc.checkNotNull(str, "userAgentName");
            this.b = (String) bqc.checkNotNull(str2, "implementationVersion");
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class j {
        public static final j C;
        public static final j F;
        public static final j H;
        public static final j L;
        public static final j M;
        public static final j N;
        public static final j Q;
        public static final j X;
        public static final j Y;
        public static final j[] Z;
        public static final j c;
        public static final j d;
        public static final j e;
        public static final j f;
        public static final /* synthetic */ j[] g1;
        public static final j m;
        public final int a;
        public final fhf b;

        static {
            fhf fhfVar = fhf.t;
            j jVar = new j("NO_ERROR", 0, 0, fhfVar);
            c = jVar;
            fhf fhfVar2 = fhf.s;
            j jVar2 = new j("PROTOCOL_ERROR", 1, 1, fhfVar2);
            d = jVar2;
            j jVar3 = new j("INTERNAL_ERROR", 2, 2, fhfVar2);
            e = jVar3;
            j jVar4 = new j("FLOW_CONTROL_ERROR", 3, 3, fhfVar2);
            f = jVar4;
            j jVar5 = new j("SETTINGS_TIMEOUT", 4, 4, fhfVar2);
            m = jVar5;
            j jVar6 = new j("STREAM_CLOSED", 5, 5, fhfVar2);
            C = jVar6;
            j jVar7 = new j("FRAME_SIZE_ERROR", 6, 6, fhfVar2);
            F = jVar7;
            j jVar8 = new j("REFUSED_STREAM", 7, 7, fhfVar);
            H = jVar8;
            j jVar9 = new j("CANCEL", 8, 8, fhf.f);
            L = jVar9;
            j jVar10 = new j("COMPRESSION_ERROR", 9, 9, fhfVar2);
            M = jVar10;
            j jVar11 = new j("CONNECT_ERROR", 10, 10, fhfVar2);
            N = jVar11;
            j jVar12 = new j("ENHANCE_YOUR_CALM", 11, 11, fhf.n.withDescription("Bandwidth exhausted"));
            Q = jVar12;
            j jVar13 = new j("INADEQUATE_SECURITY", 12, 12, fhf.l.withDescription("Permission denied as protocol is not secure enough to call"));
            X = jVar13;
            j jVar14 = new j("HTTP_1_1_REQUIRED", 13, 13, fhf.g);
            Y = jVar14;
            g1 = new j[]{jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14};
            Z = buildHttp2CodeMap();
        }

        private j(String str, int i, int i2, fhf fhfVar) {
            super(str, i);
            this.a = i2;
            String str2 = "HTTP/2 error code: " + name();
            if (fhfVar.getDescription() != null) {
                str2 = str2 + " (" + fhfVar.getDescription() + wja.d;
            }
            this.b = fhfVar.withDescription(str2);
        }

        private static j[] buildHttp2CodeMap() {
            j[] jVarArrValues = values();
            j[] jVarArr = new j[((int) jVarArrValues[jVarArrValues.length - 1].code()) + 1];
            for (j jVar : jVarArrValues) {
                jVarArr[(int) jVar.code()] = jVar;
            }
            return jVarArr;
        }

        public static j forCode(long j) {
            j[] jVarArr = Z;
            if (j >= jVarArr.length || j < 0) {
                return null;
            }
            return jVarArr[(int) j];
        }

        public static fhf statusForCode(long j) {
            j jVarForCode = forCode(j);
            if (jVarForCode != null) {
                return jVarForCode.status();
            }
            return fhf.fromCodeValue(e.status().getCode().value()).withDescription("Unrecognized HTTP/2 error code: " + j);
        }

        public static j valueOf(String str) {
            return (j) Enum.valueOf(j.class, str);
        }

        public static j[] values() {
            return (j[]) g1.clone();
        }

        public long code() {
            return this.a;
        }

        public fhf status() {
            return this.b;
        }
    }

    @nkh
    public static class k implements bda.e<Long> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // bda.e
        public Long parseAsciiString(String str) {
            bqc.checkArgument(str.length() > 0, "empty timeout");
            bqc.checkArgument(str.length() <= 9, "bad timeout format");
            long j = Long.parseLong(str.substring(0, str.length() - 1));
            char cCharAt = str.charAt(str.length() - 1);
            if (cCharAt == 'H') {
                return Long.valueOf(TimeUnit.HOURS.toNanos(j));
            }
            if (cCharAt == 'M') {
                return Long.valueOf(TimeUnit.MINUTES.toNanos(j));
            }
            if (cCharAt == 'S') {
                return Long.valueOf(TimeUnit.SECONDS.toNanos(j));
            }
            if (cCharAt == 'u') {
                return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j));
            }
            if (cCharAt == 'm') {
                return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
            }
            if (cCharAt == 'n') {
                return Long.valueOf(j);
            }
            throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(cCharAt)));
        }

        @Override // bda.e
        public String toAsciiString(Long l) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (l.longValue() < 0) {
                throw new IllegalArgumentException("Timeout too small");
            }
            if (l.longValue() < 100000000) {
                return l + "n";
            }
            if (l.longValue() < 100000000000L) {
                return timeUnit.toMicros(l.longValue()) + tqh.x;
            }
            if (l.longValue() < 100000000000000L) {
                return timeUnit.toMillis(l.longValue()) + "m";
            }
            if (l.longValue() < 100000000000000000L) {
                return timeUnit.toSeconds(l.longValue()) + b15.R4;
            }
            if (l.longValue() < 6000000000000000000L) {
                return timeUnit.toMinutes(l.longValue()) + "M";
            }
            return timeUnit.toHours(l.longValue()) + "H";
        }
    }

    static {
        bda.e<String> eVar = bda.f;
        e = bda.i.of(s, eVar);
        a aVar = null;
        f = my7.keyOf(t, new g(aVar));
        g = bda.i.of(u, eVar);
        h = my7.keyOf(v, new g(aVar));
        i = bda.i.of("content-length", eVar);
        j = bda.i.of("content-type", eVar);
        k = bda.i.of("te", eVar);
        l = bda.i.of("user-agent", eVar);
        y = dcf.on(g2.g).trimResults();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        A = timeUnit.toNanos(20L);
        C = TimeUnit.HOURS.toNanos(2L);
        D = timeUnit.toNanos(20L);
        F = new n0d();
        G = new a();
        I = bm1.c.create("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        J = new b();
        K = new c();
        L = new d();
        M = new e();
    }

    private b07() {
    }

    public static String authorityFromHostAndPort(String str, int i2) {
        try {
            return new URI(null, null, str, i2, null, null, null).getAuthority();
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException("Invalid host or port: " + str + com.blankj.utilcode.util.f.z + i2, e2);
        }
    }

    public static URI authorityToUri(String str) {
        bqc.checkNotNull(str, "authority");
        try {
            return new URI(null, str, null, null, null);
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException("Invalid authority: " + str, e2);
        }
    }

    public static void b(pif.a aVar) {
        while (true) {
            InputStream next = aVar.next();
            if (next == null) {
                return;
            } else {
                closeQuietly(next);
            }
        }
    }

    @i1b
    public static g22 c(xy8.g gVar, boolean z2) {
        xy8.j subchannel = gVar.getSubchannel();
        g22 g22VarObtainActiveTransport = subchannel != null ? ((tqg) subchannel.getInternalSubchannel()).obtainActiveTransport() : null;
        if (g22VarObtainActiveTransport != null) {
            f22.a streamTracerFactory = gVar.getStreamTracerFactory();
            return streamTracerFactory == null ? g22VarObtainActiveTransport : new f(streamTracerFactory, g22VarObtainActiveTransport);
        }
        if (!gVar.getStatus().isOk()) {
            if (gVar.isDrop()) {
                return new ge5(replaceInappropriateControlPlaneStatus(gVar.getStatus()), e22.a.DROPPED);
            }
            if (!z2) {
                return new ge5(replaceInappropriateControlPlaneStatus(gVar.getStatus()), e22.a.PROCESSED);
            }
        }
        return null;
    }

    public static String checkAuthority(String str) {
        bqc.checkArgument(authorityToUri(str).getAuthority().indexOf(64) == -1, "Userinfo must not be present on authority: '%s'", str);
        return str;
    }

    public static void closeQuietly(@i1b Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e2) {
            a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    public static <T> boolean d(Iterable<T> iterable, T t2) {
        if (iterable instanceof Collection) {
            try {
                return ((Collection) iterable).contains(t2);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            if (v3b.equal(it.next(), t2)) {
                return true;
            }
        }
        return false;
    }

    public static void exhaust(InputStream inputStream) throws IOException {
        while (inputStream.read(new byte[256]) != -1) {
        }
    }

    public static f22[] getClientStreamTracers(bm1 bm1Var, bda bdaVar, int i2, boolean z2) {
        List<f22.a> streamTracerFactories = bm1Var.getStreamTracerFactories();
        int size = streamTracerFactories.size();
        f22[] f22VarArr = new f22[size + 1];
        f22.b bVarBuild = f22.b.newBuilder().setCallOptions(bm1Var).setPreviousAttempts(i2).setIsTransparentRetry(z2).build();
        for (int i3 = 0; i3 < streamTracerFactories.size(); i3++) {
            f22VarArr[i3] = streamTracerFactories.get(i3).newClientStreamTracer(bVarBuild, bdaVar);
        }
        f22VarArr[size] = J;
        return f22VarArr;
    }

    public static boolean getFlag(String str, boolean z2) {
        String property = System.getenv(str);
        if (property == null) {
            property = System.getProperty(str);
        }
        if (z2) {
            return hlf.isNullOrEmpty(property) || Boolean.parseBoolean(property);
        }
        return !hlf.isNullOrEmpty(property) && Boolean.parseBoolean(property);
    }

    public static i getGrpcBuildVersion() {
        return new i("gRPC Java", z, null);
    }

    public static String getGrpcUserAgent(String str, @i1b String str2) {
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append("grpc-java-");
        sb.append(str);
        sb.append(tqh.j);
        sb.append(z);
        return sb.toString();
    }

    public static String getHost(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", null).invoke(inetSocketAddress, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static ThreadFactory getThreadFactory(String str, boolean z2) {
        return new n8g().setDaemon(z2).setNameFormat(str).build();
    }

    private static fhf.b httpStatusToGrpcCode(int i2) {
        if (i2 >= 100 && i2 < 200) {
            return fhf.b.INTERNAL;
        }
        if (i2 != 400) {
            if (i2 == 401) {
                return fhf.b.UNAUTHENTICATED;
            }
            if (i2 == 403) {
                return fhf.b.PERMISSION_DENIED;
            }
            if (i2 == 404) {
                return fhf.b.UNIMPLEMENTED;
            }
            if (i2 != 429) {
                if (i2 != 431) {
                    switch (i2) {
                        case 502:
                        case 503:
                        case 504:
                            break;
                        default:
                            return fhf.b.UNKNOWN;
                    }
                }
            }
            return fhf.b.UNAVAILABLE;
        }
        return fhf.b.INTERNAL;
    }

    public static fhf httpStatusToGrpcStatus(int i2) {
        return httpStatusToGrpcCode(i2).toStatus().withDescription("HTTP status code " + i2);
    }

    public static boolean isGrpcContentType(String str) {
        if (str == null || 16 > str.length()) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if (!lowerCase.startsWith(o)) {
            return false;
        }
        if (lowerCase.length() == 16) {
            return true;
        }
        char cCharAt = lowerCase.charAt(16);
        return cCharAt == '+' || cCharAt == ';';
    }

    public static fhf replaceInappropriateControlPlaneStatus(fhf fhfVar) {
        bqc.checkArgument(fhfVar != null);
        if (!b.contains(fhfVar.getCode())) {
            return fhfVar;
        }
        return fhf.s.withDescription("Inappropriate status code from control plane: " + fhfVar.getCode() + com.blankj.utilcode.util.f.z + fhfVar.getDescription()).withCause(fhfVar.getCause());
    }

    public static boolean shouldBeCountedForInUse(bm1 bm1Var) {
        return !Boolean.TRUE.equals(bm1Var.getOption(I));
    }
}
