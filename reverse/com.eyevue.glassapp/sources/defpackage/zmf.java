package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zmf extends mq6<zmf, b> implements enf {
    private static final zmf DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile z0c<zmf> PARSER;
    private mf9<String, eah> fields_ = mf9.emptyMapField();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[mq6.i.values().length];
            a = iArr;
            try {
                iArr[mq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[mq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[mq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[mq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[mq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[mq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[mq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends mq6.b<zmf, b> implements enf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearFields() {
            e();
            ((zmf) this.b).getMutableFieldsMap().clear();
            return this;
        }

        @Override // defpackage.enf
        public boolean containsFields(String key) {
            key.getClass();
            return ((zmf) this.b).getFieldsMap().containsKey(key);
        }

        @Override // defpackage.enf
        @Deprecated
        public Map<String, eah> getFields() {
            return getFieldsMap();
        }

        @Override // defpackage.enf
        public int getFieldsCount() {
            return ((zmf) this.b).getFieldsMap().size();
        }

        @Override // defpackage.enf
        public Map<String, eah> getFieldsMap() {
            return Collections.unmodifiableMap(((zmf) this.b).getFieldsMap());
        }

        @Override // defpackage.enf
        public eah getFieldsOrDefault(String key, eah defaultValue) {
            key.getClass();
            Map<String, eah> fieldsMap = ((zmf) this.b).getFieldsMap();
            return fieldsMap.containsKey(key) ? fieldsMap.get(key) : defaultValue;
        }

        @Override // defpackage.enf
        public eah getFieldsOrThrow(String key) {
            key.getClass();
            Map<String, eah> fieldsMap = ((zmf) this.b).getFieldsMap();
            if (fieldsMap.containsKey(key)) {
                return fieldsMap.get(key);
            }
            throw new IllegalArgumentException();
        }

        public b putAllFields(Map<String, eah> values) {
            e();
            ((zmf) this.b).getMutableFieldsMap().putAll(values);
            return this;
        }

        public b putFields(String key, eah value) {
            key.getClass();
            value.getClass();
            e();
            ((zmf) this.b).getMutableFieldsMap().put(key, value);
            return this;
        }

        public b removeFields(String key) {
            key.getClass();
            e();
            ((zmf) this.b).getMutableFieldsMap().remove(key);
            return this;
        }

        private b() {
            super(zmf.DEFAULT_INSTANCE);
        }
    }

    public static final class c {
        public static final gf9<String, eah> a = gf9.newDefaultInstance(jwh.b.L, "", jwh.b.N, eah.getDefaultInstance());

        private c() {
        }
    }

    static {
        zmf zmfVar = new zmf();
        DEFAULT_INSTANCE = zmfVar;
        mq6.g0(zmf.class, zmfVar);
    }

    private zmf() {
    }

    public static zmf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, eah> getMutableFieldsMap() {
        return internalGetMutableFields();
    }

    private mf9<String, eah> internalGetFields() {
        return this.fields_;
    }

    private mf9<String, eah> internalGetMutableFields() {
        if (!this.fields_.isMutable()) {
            this.fields_ = this.fields_.mutableCopy();
        }
        return this.fields_;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static zmf parseDelimitedFrom(InputStream input) throws IOException {
        return (zmf) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static zmf parseFrom(ByteBuffer data) throws i18 {
        return (zmf) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<zmf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // defpackage.enf
    public boolean containsFields(String key) {
        key.getClass();
        return internalGetFields().containsKey(key);
    }

    @Override // defpackage.enf
    @Deprecated
    public Map<String, eah> getFields() {
        return getFieldsMap();
    }

    @Override // defpackage.enf
    public int getFieldsCount() {
        return internalGetFields().size();
    }

    @Override // defpackage.enf
    public Map<String, eah> getFieldsMap() {
        return Collections.unmodifiableMap(internalGetFields());
    }

    @Override // defpackage.enf
    public eah getFieldsOrDefault(String key, eah defaultValue) {
        key.getClass();
        mf9<String, eah> mf9VarInternalGetFields = internalGetFields();
        return mf9VarInternalGetFields.containsKey(key) ? mf9VarInternalGetFields.get(key) : defaultValue;
    }

    @Override // defpackage.enf
    public eah getFieldsOrThrow(String key) {
        key.getClass();
        mf9<String, eah> mf9VarInternalGetFields = internalGetFields();
        if (mf9VarInternalGetFields.containsKey(key)) {
            return mf9VarInternalGetFields.get(key);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new zmf();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<zmf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (zmf.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new mq6.c<>(DEFAULT_INSTANCE);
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

    public static b newBuilder(zmf prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static zmf parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (zmf) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zmf parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (zmf) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zmf parseFrom(vi1 data) throws i18 {
        return (zmf) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static zmf parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (zmf) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zmf parseFrom(byte[] data) throws i18 {
        return (zmf) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static zmf parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (zmf) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zmf parseFrom(InputStream input) throws IOException {
        return (zmf) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static zmf parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (zmf) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zmf parseFrom(n42 input) throws IOException {
        return (zmf) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static zmf parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (zmf) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
