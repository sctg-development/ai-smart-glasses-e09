package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class aj extends nq6<aj, c> implements bj {
    public static final int AGGREGATE_FIELDS_FIELD_NUMBER = 2;
    private static final aj DEFAULT_INSTANCE;
    private static volatile y0c<aj> PARSER;
    private lf9<String, fah> aggregateFields_ = lf9.emptyMapField();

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

    public static final class b {
        public static final hf9<String, fah> a = hf9.newDefaultInstance(kwh.b.L, "", kwh.b.N, fah.getDefaultInstance());

        private b() {
        }
    }

    public static final class c extends nq6.b<aj, c> implements bj {
        public /* synthetic */ c(a aVar) {
            this();
        }

        public c clearAggregateFields() {
            e();
            ((aj) this.b).getMutableAggregateFieldsMap().clear();
            return this;
        }

        @Override // defpackage.bj
        public boolean containsAggregateFields(String str) {
            str.getClass();
            return ((aj) this.b).getAggregateFieldsMap().containsKey(str);
        }

        @Override // defpackage.bj
        @Deprecated
        public Map<String, fah> getAggregateFields() {
            return getAggregateFieldsMap();
        }

        @Override // defpackage.bj
        public int getAggregateFieldsCount() {
            return ((aj) this.b).getAggregateFieldsMap().size();
        }

        @Override // defpackage.bj
        public Map<String, fah> getAggregateFieldsMap() {
            return Collections.unmodifiableMap(((aj) this.b).getAggregateFieldsMap());
        }

        @Override // defpackage.bj
        public fah getAggregateFieldsOrDefault(String str, fah fahVar) {
            str.getClass();
            Map<String, fah> aggregateFieldsMap = ((aj) this.b).getAggregateFieldsMap();
            return aggregateFieldsMap.containsKey(str) ? aggregateFieldsMap.get(str) : fahVar;
        }

        @Override // defpackage.bj
        public fah getAggregateFieldsOrThrow(String str) {
            str.getClass();
            Map<String, fah> aggregateFieldsMap = ((aj) this.b).getAggregateFieldsMap();
            if (aggregateFieldsMap.containsKey(str)) {
                return aggregateFieldsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public c putAggregateFields(String str, fah fahVar) {
            str.getClass();
            fahVar.getClass();
            e();
            ((aj) this.b).getMutableAggregateFieldsMap().put(str, fahVar);
            return this;
        }

        public c putAllAggregateFields(Map<String, fah> map) {
            e();
            ((aj) this.b).getMutableAggregateFieldsMap().putAll(map);
            return this;
        }

        public c removeAggregateFields(String str) {
            str.getClass();
            e();
            ((aj) this.b).getMutableAggregateFieldsMap().remove(str);
            return this;
        }

        private c() {
            super(aj.DEFAULT_INSTANCE);
        }
    }

    static {
        aj ajVar = new aj();
        DEFAULT_INSTANCE = ajVar;
        nq6.h0(aj.class, ajVar);
    }

    private aj() {
    }

    public static aj getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, fah> getMutableAggregateFieldsMap() {
        return internalGetMutableAggregateFields();
    }

    private lf9<String, fah> internalGetAggregateFields() {
        return this.aggregateFields_;
    }

    private lf9<String, fah> internalGetMutableAggregateFields() {
        if (!this.aggregateFields_.isMutable()) {
            this.aggregateFields_ = this.aggregateFields_.mutableCopy();
        }
        return this.aggregateFields_;
    }

    public static c newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static aj parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (aj) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static aj parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (aj) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<aj> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // defpackage.bj
    public boolean containsAggregateFields(String str) {
        str.getClass();
        return internalGetAggregateFields().containsKey(str);
    }

    @Override // defpackage.bj
    @Deprecated
    public Map<String, fah> getAggregateFields() {
        return getAggregateFieldsMap();
    }

    @Override // defpackage.bj
    public int getAggregateFieldsCount() {
        return internalGetAggregateFields().size();
    }

    @Override // defpackage.bj
    public Map<String, fah> getAggregateFieldsMap() {
        return Collections.unmodifiableMap(internalGetAggregateFields());
    }

    @Override // defpackage.bj
    public fah getAggregateFieldsOrDefault(String str, fah fahVar) {
        str.getClass();
        lf9<String, fah> lf9VarInternalGetAggregateFields = internalGetAggregateFields();
        return lf9VarInternalGetAggregateFields.containsKey(str) ? lf9VarInternalGetAggregateFields.get(str) : fahVar;
    }

    @Override // defpackage.bj
    public fah getAggregateFieldsOrThrow(String str) {
        str.getClass();
        lf9<String, fah> lf9VarInternalGetAggregateFields = internalGetAggregateFields();
        if (lf9VarInternalGetAggregateFields.containsKey(str)) {
            return lf9VarInternalGetAggregateFields.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new aj();
            case 2:
                return new c(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"aggregateFields_", b.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<aj> cVar = PARSER;
                if (cVar == null) {
                    synchronized (aj.class) {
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

    public static c newBuilder(aj ajVar) {
        return DEFAULT_INSTANCE.o(ajVar);
    }

    public static aj parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (aj) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static aj parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (aj) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static aj parseFrom(ui1 ui1Var) throws j18 {
        return (aj) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static aj parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (aj) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static aj parseFrom(byte[] bArr) throws j18 {
        return (aj) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static aj parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (aj) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static aj parseFrom(InputStream inputStream) throws IOException {
        return (aj) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static aj parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (aj) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static aj parseFrom(o42 o42Var) throws IOException {
        return (aj) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static aj parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (aj) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
