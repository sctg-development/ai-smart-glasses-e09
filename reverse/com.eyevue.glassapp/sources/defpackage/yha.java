package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class yha extends nq6<yha, b> implements zha {
    public static final int CONSUMER_DESTINATIONS_FIELD_NUMBER = 2;
    private static final yha DEFAULT_INSTANCE;
    private static volatile y0c<yha> PARSER = null;
    public static final int PRODUCER_DESTINATIONS_FIELD_NUMBER = 1;
    private cx7.k<c> producerDestinations_ = nq6.x();
    private cx7.k<c> consumerDestinations_ = nq6.x();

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

    public static final class b extends nq6.b<yha, b> implements zha {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllConsumerDestinations(Iterable<? extends c> iterable) {
            e();
            ((yha) this.b).addAllConsumerDestinations(iterable);
            return this;
        }

        public b addAllProducerDestinations(Iterable<? extends c> iterable) {
            e();
            ((yha) this.b).addAllProducerDestinations(iterable);
            return this;
        }

        public b addConsumerDestinations(c cVar) {
            e();
            ((yha) this.b).addConsumerDestinations(cVar);
            return this;
        }

        public b addProducerDestinations(c cVar) {
            e();
            ((yha) this.b).addProducerDestinations(cVar);
            return this;
        }

        public b clearConsumerDestinations() {
            e();
            ((yha) this.b).clearConsumerDestinations();
            return this;
        }

        public b clearProducerDestinations() {
            e();
            ((yha) this.b).clearProducerDestinations();
            return this;
        }

        @Override // defpackage.zha
        public c getConsumerDestinations(int i) {
            return ((yha) this.b).getConsumerDestinations(i);
        }

        @Override // defpackage.zha
        public int getConsumerDestinationsCount() {
            return ((yha) this.b).getConsumerDestinationsCount();
        }

        @Override // defpackage.zha
        public List<c> getConsumerDestinationsList() {
            return Collections.unmodifiableList(((yha) this.b).getConsumerDestinationsList());
        }

        @Override // defpackage.zha
        public c getProducerDestinations(int i) {
            return ((yha) this.b).getProducerDestinations(i);
        }

        @Override // defpackage.zha
        public int getProducerDestinationsCount() {
            return ((yha) this.b).getProducerDestinationsCount();
        }

        @Override // defpackage.zha
        public List<c> getProducerDestinationsList() {
            return Collections.unmodifiableList(((yha) this.b).getProducerDestinationsList());
        }

        public b removeConsumerDestinations(int i) {
            e();
            ((yha) this.b).removeConsumerDestinations(i);
            return this;
        }

        public b removeProducerDestinations(int i) {
            e();
            ((yha) this.b).removeProducerDestinations(i);
            return this;
        }

        public b setConsumerDestinations(int i, c cVar) {
            e();
            ((yha) this.b).setConsumerDestinations(i, cVar);
            return this;
        }

        public b setProducerDestinations(int i, c cVar) {
            e();
            ((yha) this.b).setProducerDestinations(i, cVar);
            return this;
        }

        private b() {
            super(yha.DEFAULT_INSTANCE);
        }

        public b addConsumerDestinations(int i, c cVar) {
            e();
            ((yha) this.b).addConsumerDestinations(i, cVar);
            return this;
        }

        public b addProducerDestinations(int i, c cVar) {
            e();
            ((yha) this.b).addProducerDestinations(i, cVar);
            return this;
        }

        public b setConsumerDestinations(int i, c.a aVar) {
            e();
            ((yha) this.b).setConsumerDestinations(i, aVar.build());
            return this;
        }

        public b setProducerDestinations(int i, c.a aVar) {
            e();
            ((yha) this.b).setProducerDestinations(i, aVar.build());
            return this;
        }

        public b addConsumerDestinations(c.a aVar) {
            e();
            ((yha) this.b).addConsumerDestinations(aVar.build());
            return this;
        }

        public b addProducerDestinations(c.a aVar) {
            e();
            ((yha) this.b).addProducerDestinations(aVar.build());
            return this;
        }

        public b addConsumerDestinations(int i, c.a aVar) {
            e();
            ((yha) this.b).addConsumerDestinations(i, aVar.build());
            return this;
        }

        public b addProducerDestinations(int i, c.a aVar) {
            e();
            ((yha) this.b).addProducerDestinations(i, aVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int METRICS_FIELD_NUMBER = 2;
        public static final int MONITORED_RESOURCE_FIELD_NUMBER = 1;
        private static volatile y0c<c> PARSER;
        private String monitoredResource_ = "";
        private cx7.k<String> metrics_ = nq6.x();

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllMetrics(Iterable<String> iterable) {
                e();
                ((c) this.b).addAllMetrics(iterable);
                return this;
            }

            public a addMetrics(String str) {
                e();
                ((c) this.b).addMetrics(str);
                return this;
            }

            public a addMetricsBytes(ui1 ui1Var) {
                e();
                ((c) this.b).addMetricsBytes(ui1Var);
                return this;
            }

            public a clearMetrics() {
                e();
                ((c) this.b).clearMetrics();
                return this;
            }

            public a clearMonitoredResource() {
                e();
                ((c) this.b).clearMonitoredResource();
                return this;
            }

            @Override // yha.d
            public String getMetrics(int i) {
                return ((c) this.b).getMetrics(i);
            }

            @Override // yha.d
            public ui1 getMetricsBytes(int i) {
                return ((c) this.b).getMetricsBytes(i);
            }

            @Override // yha.d
            public int getMetricsCount() {
                return ((c) this.b).getMetricsCount();
            }

            @Override // yha.d
            public List<String> getMetricsList() {
                return Collections.unmodifiableList(((c) this.b).getMetricsList());
            }

            @Override // yha.d
            public String getMonitoredResource() {
                return ((c) this.b).getMonitoredResource();
            }

            @Override // yha.d
            public ui1 getMonitoredResourceBytes() {
                return ((c) this.b).getMonitoredResourceBytes();
            }

            public a setMetrics(int i, String str) {
                e();
                ((c) this.b).setMetrics(i, str);
                return this;
            }

            public a setMonitoredResource(String str) {
                e();
                ((c) this.b).setMonitoredResource(str);
                return this;
            }

            public a setMonitoredResourceBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setMonitoredResourceBytes(ui1Var);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            nq6.h0(c.class, cVar);
        }

        private c() {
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

        public static c getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static c parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (c) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (c) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<c> parser() {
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

        @Override // yha.d
        public String getMetrics(int i) {
            return this.metrics_.get(i);
        }

        @Override // yha.d
        public ui1 getMetricsBytes(int i) {
            return ui1.copyFromUtf8(this.metrics_.get(i));
        }

        @Override // yha.d
        public int getMetricsCount() {
            return this.metrics_.size();
        }

        @Override // yha.d
        public List<String> getMetricsList() {
            return this.metrics_;
        }

        @Override // yha.d
        public String getMonitoredResource() {
            return this.monitoredResource_;
        }

        @Override // yha.d
        public ui1 getMonitoredResourceBytes() {
            return ui1.copyFromUtf8(this.monitoredResource_);
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002Ț", new Object[]{"monitoredResource_", "metrics_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<c> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (c.class) {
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

        public static a newBuilder(c cVar) {
            return DEFAULT_INSTANCE.o(cVar);
        }

        public static c parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (c) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static c parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (c) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static c parseFrom(ui1 ui1Var) throws j18 {
            return (c) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static c parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (c) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static c parseFrom(byte[] bArr) throws j18 {
            return (c) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static c parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (c) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static c parseFrom(InputStream inputStream) throws IOException {
            return (c) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (c) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static c parseFrom(o42 o42Var) throws IOException {
            return (c) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static c parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (c) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface d extends nca {
        String getMetrics(int i);

        ui1 getMetricsBytes(int i);

        int getMetricsCount();

        List<String> getMetricsList();

        String getMonitoredResource();

        ui1 getMonitoredResourceBytes();
    }

    static {
        yha yhaVar = new yha();
        DEFAULT_INSTANCE = yhaVar;
        nq6.h0(yha.class, yhaVar);
    }

    private yha() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllConsumerDestinations(Iterable<? extends c> iterable) {
        ensureConsumerDestinationsIsMutable();
        e3.b(iterable, this.consumerDestinations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllProducerDestinations(Iterable<? extends c> iterable) {
        ensureProducerDestinationsIsMutable();
        e3.b(iterable, this.producerDestinations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConsumerDestinations(c cVar) {
        cVar.getClass();
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProducerDestinations(c cVar) {
        cVar.getClass();
        ensureProducerDestinationsIsMutable();
        this.producerDestinations_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConsumerDestinations() {
        this.consumerDestinations_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProducerDestinations() {
        this.producerDestinations_ = nq6.x();
    }

    private void ensureConsumerDestinationsIsMutable() {
        cx7.k<c> kVar = this.consumerDestinations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.consumerDestinations_ = nq6.P(kVar);
    }

    private void ensureProducerDestinationsIsMutable() {
        cx7.k<c> kVar = this.producerDestinations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.producerDestinations_ = nq6.P(kVar);
    }

    public static yha getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static yha parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (yha) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static yha parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (yha) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<yha> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeConsumerDestinations(int i) {
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeProducerDestinations(int i) {
        ensureProducerDestinationsIsMutable();
        this.producerDestinations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConsumerDestinations(int i, c cVar) {
        cVar.getClass();
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.set(i, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProducerDestinations(int i, c cVar) {
        cVar.getClass();
        ensureProducerDestinationsIsMutable();
        this.producerDestinations_.set(i, cVar);
    }

    @Override // defpackage.zha
    public c getConsumerDestinations(int i) {
        return this.consumerDestinations_.get(i);
    }

    @Override // defpackage.zha
    public int getConsumerDestinationsCount() {
        return this.consumerDestinations_.size();
    }

    @Override // defpackage.zha
    public List<c> getConsumerDestinationsList() {
        return this.consumerDestinations_;
    }

    public d getConsumerDestinationsOrBuilder(int i) {
        return this.consumerDestinations_.get(i);
    }

    public List<? extends d> getConsumerDestinationsOrBuilderList() {
        return this.consumerDestinations_;
    }

    @Override // defpackage.zha
    public c getProducerDestinations(int i) {
        return this.producerDestinations_.get(i);
    }

    @Override // defpackage.zha
    public int getProducerDestinationsCount() {
        return this.producerDestinations_.size();
    }

    @Override // defpackage.zha
    public List<c> getProducerDestinationsList() {
        return this.producerDestinations_;
    }

    public d getProducerDestinationsOrBuilder(int i) {
        return this.producerDestinations_.get(i);
    }

    public List<? extends d> getProducerDestinationsOrBuilderList() {
        return this.producerDestinations_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new yha();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"producerDestinations_", c.class, "consumerDestinations_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<yha> cVar = PARSER;
                if (cVar == null) {
                    synchronized (yha.class) {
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

    public static b newBuilder(yha yhaVar) {
        return DEFAULT_INSTANCE.o(yhaVar);
    }

    public static yha parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yha) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yha parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (yha) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static yha parseFrom(ui1 ui1Var) throws j18 {
        return (yha) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConsumerDestinations(int i, c cVar) {
        cVar.getClass();
        ensureConsumerDestinationsIsMutable();
        this.consumerDestinations_.add(i, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProducerDestinations(int i, c cVar) {
        cVar.getClass();
        ensureProducerDestinationsIsMutable();
        this.producerDestinations_.add(i, cVar);
    }

    public static yha parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (yha) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static yha parseFrom(byte[] bArr) throws j18 {
        return (yha) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static yha parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (yha) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static yha parseFrom(InputStream inputStream) throws IOException {
        return (yha) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static yha parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yha) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yha parseFrom(o42 o42Var) throws IOException {
        return (yha) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static yha parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (yha) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
