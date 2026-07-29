package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class tz0 extends nq6<tz0, d> implements uz0 {
    public static final int CONSUMER_DESTINATIONS_FIELD_NUMBER = 8;
    private static final tz0 DEFAULT_INSTANCE;
    private static volatile y0c<tz0> PARSER;
    private cx7.k<b> consumerDestinations_ = nq6.x();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[nq6.i.values().length];
            a = iArr;
            try {
                iArr[nq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[nq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[nq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[nq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[nq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[nq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[nq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends nq6<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int METRICS_FIELD_NUMBER = 2;
        public static final int MONITORED_RESOURCE_FIELD_NUMBER = 1;
        private static volatile y0c<b> PARSER;
        private String monitoredResource_ = "";
        private cx7.k<String> metrics_ = nq6.x();

        public static final class a extends nq6.b<b, a> implements c {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllMetrics(Iterable<String> iterable) {
                e();
                ((b) this.b).addAllMetrics(iterable);
                return this;
            }

            public a addMetrics(String str) {
                e();
                ((b) this.b).addMetrics(str);
                return this;
            }

            public a addMetricsBytes(ui1 ui1Var) {
                e();
                ((b) this.b).addMetricsBytes(ui1Var);
                return this;
            }

            public a clearMetrics() {
                e();
                ((b) this.b).clearMetrics();
                return this;
            }

            public a clearMonitoredResource() {
                e();
                ((b) this.b).clearMonitoredResource();
                return this;
            }

            @Override // tz0.c
            public String getMetrics(int i) {
                return ((b) this.b).getMetrics(i);
            }

            @Override // tz0.c
            public ui1 getMetricsBytes(int i) {
                return ((b) this.b).getMetricsBytes(i);
            }

            @Override // tz0.c
            public int getMetricsCount() {
                return ((b) this.b).getMetricsCount();
            }

            @Override // tz0.c
            public List<String> getMetricsList() {
                return Collections.unmodifiableList(((b) this.b).getMetricsList());
            }

            @Override // tz0.c
            public String getMonitoredResource() {
                return ((b) this.b).getMonitoredResource();
            }

            @Override // tz0.c
            public ui1 getMonitoredResourceBytes() {
                return ((b) this.b).getMonitoredResourceBytes();
            }

            public a setMetrics(int i, String str) {
                e();
                ((b) this.b).setMetrics(i, str);
                return this;
            }

            public a setMonitoredResource(String str) {
                e();
                ((b) this.b).setMonitoredResource(str);
                return this;
            }

            public a setMonitoredResourceBytes(ui1 ui1Var) {
                e();
                ((b) this.b).setMonitoredResourceBytes(ui1Var);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            nq6.h0(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMetrics(Iterable<String> iterable) {
            ensureMetricsIsMutable();
            e3.b(iterable, this.metrics_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMetrics(String str) {
            str.getClass();
            ensureMetricsIsMutable();
            this.metrics_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMetricsBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            ensureMetricsIsMutable();
            this.metrics_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMetrics() {
            this.metrics_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMonitoredResource() {
            this.monitoredResource_ = getDefaultInstance().getMonitoredResource();
        }

        private void ensureMetricsIsMutable() {
            cx7.k<String> kVar = this.metrics_;
            if (kVar.isModifiable()) {
                return;
            }
            this.metrics_ = nq6.P(kVar);
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static b parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (b) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (b) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<b> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetrics(int i, String str) {
            str.getClass();
            ensureMetricsIsMutable();
            this.metrics_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMonitoredResource(String str) {
            str.getClass();
            this.monitoredResource_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMonitoredResourceBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.monitoredResource_ = ui1Var.toStringUtf8();
        }

        @Override // tz0.c
        public String getMetrics(int i) {
            return this.metrics_.get(i);
        }

        @Override // tz0.c
        public ui1 getMetricsBytes(int i) {
            return ui1.copyFromUtf8(this.metrics_.get(i));
        }

        @Override // tz0.c
        public int getMetricsCount() {
            return this.metrics_.size();
        }

        @Override // tz0.c
        public List<String> getMetricsList() {
            return this.metrics_;
        }

        @Override // tz0.c
        public String getMonitoredResource() {
            return this.monitoredResource_;
        }

        @Override // tz0.c
        public ui1 getMonitoredResourceBytes() {
            return ui1.copyFromUtf8(this.monitoredResource_);
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002Ț", new Object[]{"monitoredResource_", "metrics_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<b> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (b.class) {
                            try {
                                cVar = PARSER;
                                if (cVar == null) {
                                    cVar = new nq6.c<>(DEFAULT_INSTANCE);
                                    PARSER = cVar;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(b bVar) {
            return DEFAULT_INSTANCE.o(bVar);
        }

        public static b parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (b) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static b parseFrom(ui1 ui1Var) throws j18 {
            return (b) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static b parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (b) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static b parseFrom(byte[] bArr) throws j18 {
            return (b) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static b parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (b) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static b parseFrom(InputStream inputStream) throws IOException {
            return (b) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b parseFrom(o42 o42Var) throws IOException {
            return (b) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static b parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (b) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface c extends nca {
        String getMetrics(int i);

        ui1 getMetricsBytes(int i);

        int getMetricsCount();

        List<String> getMetricsList();

        String getMonitoredResource();

        ui1 getMonitoredResourceBytes();
    }

    public static final class d extends nq6.b<tz0, d> implements uz0 {
        public /* synthetic */ d(a aVar) {
            this();
        }

        public d addAllConsumerDestinations(Iterable<? extends b> iterable) {
            e();
            ((tz0) this.b).addAllConsumerDestinations(iterable);
            return this;
        }

        public d addConsumerDestinations(b bVar) {
            e();
            ((tz0) this.b).addConsumerDestinations(bVar);
            return this;
        }

        public d clearConsumerDestinations() {
            e();
            ((tz0) this.b).clearConsumerDestinations();
            return this;
        }

        @Override // defpackage.uz0
        public b getConsumerDestinations(int i) {
            return ((tz0) this.b).getConsumerDestinations(i);
        }

        @Override // defpackage.uz0
        public int getConsumerDestinationsCount() {
            return ((tz0) this.b).getConsumerDestinationsCount();
        }

        @Override // defpackage.uz0
        public List<b> getConsumerDestinationsList() {
            return Collections.unmodifiableList(((tz0) this.b).getConsumerDestinationsList());
        }

        public d removeConsumerDestinations(int i) {
            e();
            ((tz0) this.b).removeConsumerDestinations(i);
            return this;
        }

        public d setConsumerDestinations(int i, b bVar) {
            e();
            ((tz0) this.b).setConsumerDestinations(i, bVar);
            return this;
        }

        private d() {
            super(tz0.DEFAULT_INSTANCE);
        }

        public d addConsumerDestinations(int i, b bVar) {
            e();
            ((tz0) this.b).addConsumerDestinations(i, bVar);
            return this;
        }

        public d setConsumerDestinations(int i, b.a aVar) {
            e();
            ((tz0) this.b).setConsumerDestinations(i, aVar.build());
            return this;
        }

        public d addConsumerDestinations(b.a aVar) {
            e();
            ((tz0) this.b).addConsumerDestinations(aVar.build());
            return this;
        }

        public d addConsumerDestinations(int i, b.a aVar) {
            e();
            ((tz0) this.b).addConsumerDestinations(i, aVar.build());
            return this;
        }
    }

    static {
        tz0 tz0Var = new tz0();
        DEFAULT_INSTANCE = tz0Var;
        nq6.h0(tz0.class, tz0Var);
    }

    private tz0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllConsumerDestinations(Iterable<? extends b> iterable) {
        ensureConsumerDestinationsIsMutable();
        e3.b(iterable, this.consumerDestinations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConsumerDestinations(b bVar) {
        bVar.getClass();
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConsumerDestinations() {
        this.consumerDestinations_ = nq6.x();
    }

    private void ensureConsumerDestinationsIsMutable() {
        cx7.k<b> kVar = this.consumerDestinations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.consumerDestinations_ = nq6.P(kVar);
    }

    public static tz0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static d newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static tz0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (tz0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static tz0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (tz0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<tz0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeConsumerDestinations(int i) {
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConsumerDestinations(int i, b bVar) {
        bVar.getClass();
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.set(i, bVar);
    }

    @Override // defpackage.uz0
    public b getConsumerDestinations(int i) {
        return this.consumerDestinations_.get(i);
    }

    @Override // defpackage.uz0
    public int getConsumerDestinationsCount() {
        return this.consumerDestinations_.size();
    }

    @Override // defpackage.uz0
    public List<b> getConsumerDestinationsList() {
        return this.consumerDestinations_;
    }

    public c getConsumerDestinationsOrBuilder(int i) {
        return this.consumerDestinations_.get(i);
    }

    public List<? extends c> getConsumerDestinationsOrBuilderList() {
        return this.consumerDestinations_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new tz0();
            case 2:
                return new d(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", new Object[]{"consumerDestinations_", b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<tz0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (tz0.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new nq6.c<>(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static d newBuilder(tz0 tz0Var) {
        return DEFAULT_INSTANCE.o(tz0Var);
    }

    public static tz0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tz0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tz0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (tz0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static tz0 parseFrom(ui1 ui1Var) throws j18 {
        return (tz0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConsumerDestinations(int i, b bVar) {
        bVar.getClass();
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.add(i, bVar);
    }

    public static tz0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (tz0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static tz0 parseFrom(byte[] bArr) throws j18 {
        return (tz0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static tz0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (tz0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static tz0 parseFrom(InputStream inputStream) throws IOException {
        return (tz0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static tz0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tz0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tz0 parseFrom(o42 o42Var) throws IOException {
        return (tz0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static tz0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (tz0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
