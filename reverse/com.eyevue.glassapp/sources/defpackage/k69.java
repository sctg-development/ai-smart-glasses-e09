package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class k69 extends nq6<k69, b> implements p69 {
    public static final int CONSUMER_DESTINATIONS_FIELD_NUMBER = 2;
    private static final k69 DEFAULT_INSTANCE;
    private static volatile y0c<k69> PARSER = null;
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

    public static final class b extends nq6.b<k69, b> implements p69 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllConsumerDestinations(Iterable<? extends c> iterable) {
            e();
            ((k69) this.b).addAllConsumerDestinations(iterable);
            return this;
        }

        public b addAllProducerDestinations(Iterable<? extends c> iterable) {
            e();
            ((k69) this.b).addAllProducerDestinations(iterable);
            return this;
        }

        public b addConsumerDestinations(c cVar) {
            e();
            ((k69) this.b).addConsumerDestinations(cVar);
            return this;
        }

        public b addProducerDestinations(c cVar) {
            e();
            ((k69) this.b).addProducerDestinations(cVar);
            return this;
        }

        public b clearConsumerDestinations() {
            e();
            ((k69) this.b).clearConsumerDestinations();
            return this;
        }

        public b clearProducerDestinations() {
            e();
            ((k69) this.b).clearProducerDestinations();
            return this;
        }

        @Override // defpackage.p69
        public c getConsumerDestinations(int i) {
            return ((k69) this.b).getConsumerDestinations(i);
        }

        @Override // defpackage.p69
        public int getConsumerDestinationsCount() {
            return ((k69) this.b).getConsumerDestinationsCount();
        }

        @Override // defpackage.p69
        public List<c> getConsumerDestinationsList() {
            return Collections.unmodifiableList(((k69) this.b).getConsumerDestinationsList());
        }

        @Override // defpackage.p69
        public c getProducerDestinations(int i) {
            return ((k69) this.b).getProducerDestinations(i);
        }

        @Override // defpackage.p69
        public int getProducerDestinationsCount() {
            return ((k69) this.b).getProducerDestinationsCount();
        }

        @Override // defpackage.p69
        public List<c> getProducerDestinationsList() {
            return Collections.unmodifiableList(((k69) this.b).getProducerDestinationsList());
        }

        public b removeConsumerDestinations(int i) {
            e();
            ((k69) this.b).removeConsumerDestinations(i);
            return this;
        }

        public b removeProducerDestinations(int i) {
            e();
            ((k69) this.b).removeProducerDestinations(i);
            return this;
        }

        public b setConsumerDestinations(int i, c cVar) {
            e();
            ((k69) this.b).setConsumerDestinations(i, cVar);
            return this;
        }

        public b setProducerDestinations(int i, c cVar) {
            e();
            ((k69) this.b).setProducerDestinations(i, cVar);
            return this;
        }

        private b() {
            super(k69.DEFAULT_INSTANCE);
        }

        public b addConsumerDestinations(int i, c cVar) {
            e();
            ((k69) this.b).addConsumerDestinations(i, cVar);
            return this;
        }

        public b addProducerDestinations(int i, c cVar) {
            e();
            ((k69) this.b).addProducerDestinations(i, cVar);
            return this;
        }

        public b setConsumerDestinations(int i, c.a aVar) {
            e();
            ((k69) this.b).setConsumerDestinations(i, aVar.build());
            return this;
        }

        public b setProducerDestinations(int i, c.a aVar) {
            e();
            ((k69) this.b).setProducerDestinations(i, aVar.build());
            return this;
        }

        public b addConsumerDestinations(c.a aVar) {
            e();
            ((k69) this.b).addConsumerDestinations(aVar.build());
            return this;
        }

        public b addProducerDestinations(c.a aVar) {
            e();
            ((k69) this.b).addProducerDestinations(aVar.build());
            return this;
        }

        public b addConsumerDestinations(int i, c.a aVar) {
            e();
            ((k69) this.b).addConsumerDestinations(i, aVar.build());
            return this;
        }

        public b addProducerDestinations(int i, c.a aVar) {
            e();
            ((k69) this.b).addProducerDestinations(i, aVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int LOGS_FIELD_NUMBER = 1;
        public static final int MONITORED_RESOURCE_FIELD_NUMBER = 3;
        private static volatile y0c<c> PARSER;
        private String monitoredResource_ = "";
        private cx7.k<String> logs_ = nq6.x();

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllLogs(Iterable<String> iterable) {
                e();
                ((c) this.b).addAllLogs(iterable);
                return this;
            }

            public a addLogs(String str) {
                e();
                ((c) this.b).addLogs(str);
                return this;
            }

            public a addLogsBytes(ui1 ui1Var) {
                e();
                ((c) this.b).addLogsBytes(ui1Var);
                return this;
            }

            public a clearLogs() {
                e();
                ((c) this.b).clearLogs();
                return this;
            }

            public a clearMonitoredResource() {
                e();
                ((c) this.b).clearMonitoredResource();
                return this;
            }

            @Override // k69.d
            public String getLogs(int i) {
                return ((c) this.b).getLogs(i);
            }

            @Override // k69.d
            public ui1 getLogsBytes(int i) {
                return ((c) this.b).getLogsBytes(i);
            }

            @Override // k69.d
            public int getLogsCount() {
                return ((c) this.b).getLogsCount();
            }

            @Override // k69.d
            public List<String> getLogsList() {
                return Collections.unmodifiableList(((c) this.b).getLogsList());
            }

            @Override // k69.d
            public String getMonitoredResource() {
                return ((c) this.b).getMonitoredResource();
            }

            @Override // k69.d
            public ui1 getMonitoredResourceBytes() {
                return ((c) this.b).getMonitoredResourceBytes();
            }

            public a setLogs(int i, String str) {
                e();
                ((c) this.b).setLogs(i, str);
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
        public void addAllLogs(Iterable<String> iterable) {
            ensureLogsIsMutable();
            e3.b(iterable, this.logs_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLogs(String str) {
            str.getClass();
            ensureLogsIsMutable();
            this.logs_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLogsBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            ensureLogsIsMutable();
            this.logs_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLogs() {
            this.logs_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMonitoredResource() {
            this.monitoredResource_ = getDefaultInstance().getMonitoredResource();
        }

        private void ensureLogsIsMutable() {
            cx7.k<String> kVar = this.logs_;
            if (kVar.isModifiable()) {
                return;
            }
            this.logs_ = nq6.P(kVar);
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
        public void setLogs(int i, String str) {
            str.getClass();
            ensureLogsIsMutable();
            this.logs_.set(i, str);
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

        @Override // k69.d
        public String getLogs(int i) {
            return this.logs_.get(i);
        }

        @Override // k69.d
        public ui1 getLogsBytes(int i) {
            return ui1.copyFromUtf8(this.logs_.get(i));
        }

        @Override // k69.d
        public int getLogsCount() {
            return this.logs_.size();
        }

        @Override // k69.d
        public List<String> getLogsList() {
            return this.logs_;
        }

        @Override // k69.d
        public String getMonitoredResource() {
            return this.monitoredResource_;
        }

        @Override // k69.d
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0001\u0000\u0001Ț\u0003Ȉ", new Object[]{"logs_", "monitoredResource_"});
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
        String getLogs(int i);

        ui1 getLogsBytes(int i);

        int getLogsCount();

        List<String> getLogsList();

        String getMonitoredResource();

        ui1 getMonitoredResourceBytes();
    }

    static {
        k69 k69Var = new k69();
        DEFAULT_INSTANCE = k69Var;
        nq6.h0(k69.class, k69Var);
    }

    private k69() {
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

    public static k69 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static k69 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (k69) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static k69 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (k69) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<k69> parser() {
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

    @Override // defpackage.p69
    public c getConsumerDestinations(int i) {
        return this.consumerDestinations_.get(i);
    }

    @Override // defpackage.p69
    public int getConsumerDestinationsCount() {
        return this.consumerDestinations_.size();
    }

    @Override // defpackage.p69
    public List<c> getConsumerDestinationsList() {
        return this.consumerDestinations_;
    }

    public d getConsumerDestinationsOrBuilder(int i) {
        return this.consumerDestinations_.get(i);
    }

    public List<? extends d> getConsumerDestinationsOrBuilderList() {
        return this.consumerDestinations_;
    }

    @Override // defpackage.p69
    public c getProducerDestinations(int i) {
        return this.producerDestinations_.get(i);
    }

    @Override // defpackage.p69
    public int getProducerDestinationsCount() {
        return this.producerDestinations_.size();
    }

    @Override // defpackage.p69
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
                return new k69();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"producerDestinations_", c.class, "consumerDestinations_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<k69> cVar = PARSER;
                if (cVar == null) {
                    synchronized (k69.class) {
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

    public static b newBuilder(k69 k69Var) {
        return DEFAULT_INSTANCE.o(k69Var);
    }

    public static k69 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (k69) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static k69 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (k69) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static k69 parseFrom(ui1 ui1Var) throws j18 {
        return (k69) nq6.U(DEFAULT_INSTANCE, ui1Var);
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

    public static k69 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (k69) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static k69 parseFrom(byte[] bArr) throws j18 {
        return (k69) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static k69 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (k69) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static k69 parseFrom(InputStream inputStream) throws IOException {
        return (k69) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static k69 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (k69) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static k69 parseFrom(o42 o42Var) throws IOException {
        return (k69) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static k69 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (k69) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
