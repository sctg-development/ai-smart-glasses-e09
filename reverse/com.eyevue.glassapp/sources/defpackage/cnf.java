package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class cnf extends nq6<cnf, b> implements dnf {
    private static final cnf DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile y0c<cnf> PARSER;
    private lf9<String, gah> fields_ = lf9.emptyMapField();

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

    public static final class b extends nq6.b<cnf, b> implements dnf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearFields() {
            e();
            ((cnf) this.b).getMutableFieldsMap().clear();
            return this;
        }

        @Override // defpackage.dnf
        public boolean containsFields(String key) {
            key.getClass();
            return ((cnf) this.b).getFieldsMap().containsKey(key);
        }

        @Override // defpackage.dnf
        @Deprecated
        public Map<String, gah> getFields() {
            return getFieldsMap();
        }

        @Override // defpackage.dnf
        public int getFieldsCount() {
            return ((cnf) this.b).getFieldsMap().size();
        }

        @Override // defpackage.dnf
        public Map<String, gah> getFieldsMap() {
            return Collections.unmodifiableMap(((cnf) this.b).getFieldsMap());
        }

        @Override // defpackage.dnf
        public gah getFieldsOrDefault(String key, gah defaultValue) {
            key.getClass();
            Map<String, gah> fieldsMap = ((cnf) this.b).getFieldsMap();
            return fieldsMap.containsKey(key) ? fieldsMap.get(key) : defaultValue;
        }

        @Override // defpackage.dnf
        public gah getFieldsOrThrow(String key) {
            key.getClass();
            Map<String, gah> fieldsMap = ((cnf) this.b).getFieldsMap();
            if (fieldsMap.containsKey(key)) {
                return fieldsMap.get(key);
            }
            throw new IllegalArgumentException();
        }

        public b putAllFields(Map<String, gah> values) {
            e();
            ((cnf) this.b).getMutableFieldsMap().putAll(values);
            return this;
        }

        public b putFields(String key, gah value) {
            key.getClass();
            value.getClass();
            e();
            ((cnf) this.b).getMutableFieldsMap().put(key, value);
            return this;
        }

        public b removeFields(String key) {
            key.getClass();
            e();
            ((cnf) this.b).getMutableFieldsMap().remove(key);
            return this;
        }

        private b() {
            super(cnf.DEFAULT_INSTANCE);
        }
    }

    public static final class c {
        public static final hf9<String, gah> a = hf9.newDefaultInstance(kwh.b.L, "", kwh.b.N, gah.getDefaultInstance());

        private c() {
        }
    }

    static {
        cnf cnfVar = new cnf();
        DEFAULT_INSTANCE = cnfVar;
        nq6.h0(cnf.class, cnfVar);
    }

    private cnf() {
    }

    public static cnf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, gah> getMutableFieldsMap() {
        return internalGetMutableFields();
    }

    private lf9<String, gah> internalGetFields() {
        return this.fields_;
    }

    private lf9<String, gah> internalGetMutableFields() {
        if (!this.fields_.isMutable()) {
            this.fields_ = this.fields_.mutableCopy();
        }
        return this.fields_;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static cnf parseDelimitedFrom(InputStream input) throws IOException {
        return (cnf) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static cnf parseFrom(ByteBuffer data) throws j18 {
        return (cnf) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<cnf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // defpackage.dnf
    public boolean containsFields(String key) {
        key.getClass();
        return internalGetFields().containsKey(key);
    }

    @Override // defpackage.dnf
    @Deprecated
    public Map<String, gah> getFields() {
        return getFieldsMap();
    }

    @Override // defpackage.dnf
    public int getFieldsCount() {
        return internalGetFields().size();
    }

    @Override // defpackage.dnf
    public Map<String, gah> getFieldsMap() {
        return Collections.unmodifiableMap(internalGetFields());
    }

    @Override // defpackage.dnf
    public gah getFieldsOrDefault(String key, gah defaultValue) {
        key.getClass();
        lf9<String, gah> lf9VarInternalGetFields = internalGetFields();
        return lf9VarInternalGetFields.containsKey(key) ? lf9VarInternalGetFields.get(key) : defaultValue;
    }

    @Override // defpackage.dnf
    public gah getFieldsOrThrow(String key) {
        key.getClass();
        lf9<String, gah> lf9VarInternalGetFields = internalGetFields();
        if (lf9VarInternalGetFields.containsKey(key)) {
            return lf9VarInternalGetFields.get(key);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new cnf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<cnf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (cnf.class) {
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

    public static b newBuilder(cnf prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static cnf parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (cnf) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static cnf parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (cnf) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static cnf parseFrom(ui1 data) throws j18 {
        return (cnf) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static cnf parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (cnf) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static cnf parseFrom(byte[] data) throws j18 {
        return (cnf) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static cnf parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (cnf) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static cnf parseFrom(InputStream input) throws IOException {
        return (cnf) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static cnf parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (cnf) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static cnf parseFrom(o42 input) throws IOException {
        return (cnf) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static cnf parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (cnf) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
