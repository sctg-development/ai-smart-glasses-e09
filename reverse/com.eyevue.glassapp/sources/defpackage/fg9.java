package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class fg9 extends nq6<fg9, b> implements gg9 {
    private static final fg9 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile y0c<fg9> PARSER;
    private lf9<String, fah> fields_ = lf9.emptyMapField();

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

    public static final class b extends nq6.b<fg9, b> implements gg9 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearFields() {
            e();
            ((fg9) this.b).getMutableFieldsMap().clear();
            return this;
        }

        @Override // defpackage.gg9
        public boolean containsFields(String str) {
            str.getClass();
            return ((fg9) this.b).getFieldsMap().containsKey(str);
        }

        @Override // defpackage.gg9
        @Deprecated
        public Map<String, fah> getFields() {
            return getFieldsMap();
        }

        @Override // defpackage.gg9
        public int getFieldsCount() {
            return ((fg9) this.b).getFieldsMap().size();
        }

        @Override // defpackage.gg9
        public Map<String, fah> getFieldsMap() {
            return Collections.unmodifiableMap(((fg9) this.b).getFieldsMap());
        }

        @Override // defpackage.gg9
        public fah getFieldsOrDefault(String str, fah fahVar) {
            str.getClass();
            Map<String, fah> fieldsMap = ((fg9) this.b).getFieldsMap();
            return fieldsMap.containsKey(str) ? fieldsMap.get(str) : fahVar;
        }

        @Override // defpackage.gg9
        public fah getFieldsOrThrow(String str) {
            str.getClass();
            Map<String, fah> fieldsMap = ((fg9) this.b).getFieldsMap();
            if (fieldsMap.containsKey(str)) {
                return fieldsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public b putAllFields(Map<String, fah> map) {
            e();
            ((fg9) this.b).getMutableFieldsMap().putAll(map);
            return this;
        }

        public b putFields(String str, fah fahVar) {
            str.getClass();
            fahVar.getClass();
            e();
            ((fg9) this.b).getMutableFieldsMap().put(str, fahVar);
            return this;
        }

        public b removeFields(String str) {
            str.getClass();
            e();
            ((fg9) this.b).getMutableFieldsMap().remove(str);
            return this;
        }

        private b() {
            super(fg9.DEFAULT_INSTANCE);
        }
    }

    public static final class c {
        public static final hf9<String, fah> a = hf9.newDefaultInstance(kwh.b.L, "", kwh.b.N, fah.getDefaultInstance());

        private c() {
        }
    }

    static {
        fg9 fg9Var = new fg9();
        DEFAULT_INSTANCE = fg9Var;
        nq6.h0(fg9.class, fg9Var);
    }

    private fg9() {
    }

    public static fg9 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, fah> getMutableFieldsMap() {
        return internalGetMutableFields();
    }

    private lf9<String, fah> internalGetFields() {
        return this.fields_;
    }

    private lf9<String, fah> internalGetMutableFields() {
        if (!this.fields_.isMutable()) {
            this.fields_ = this.fields_.mutableCopy();
        }
        return this.fields_;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static fg9 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (fg9) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static fg9 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (fg9) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<fg9> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // defpackage.gg9
    public boolean containsFields(String str) {
        str.getClass();
        return internalGetFields().containsKey(str);
    }

    @Override // defpackage.gg9
    @Deprecated
    public Map<String, fah> getFields() {
        return getFieldsMap();
    }

    @Override // defpackage.gg9
    public int getFieldsCount() {
        return internalGetFields().size();
    }

    @Override // defpackage.gg9
    public Map<String, fah> getFieldsMap() {
        return Collections.unmodifiableMap(internalGetFields());
    }

    @Override // defpackage.gg9
    public fah getFieldsOrDefault(String str, fah fahVar) {
        str.getClass();
        lf9<String, fah> lf9VarInternalGetFields = internalGetFields();
        return lf9VarInternalGetFields.containsKey(str) ? lf9VarInternalGetFields.get(str) : fahVar;
    }

    @Override // defpackage.gg9
    public fah getFieldsOrThrow(String str) {
        str.getClass();
        lf9<String, fah> lf9VarInternalGetFields = internalGetFields();
        if (lf9VarInternalGetFields.containsKey(str)) {
            return lf9VarInternalGetFields.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new fg9();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<fg9> cVar = PARSER;
                if (cVar == null) {
                    synchronized (fg9.class) {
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

    public static b newBuilder(fg9 fg9Var) {
        return DEFAULT_INSTANCE.o(fg9Var);
    }

    public static fg9 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fg9) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fg9 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (fg9) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static fg9 parseFrom(ui1 ui1Var) throws j18 {
        return (fg9) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static fg9 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (fg9) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static fg9 parseFrom(byte[] bArr) throws j18 {
        return (fg9) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static fg9 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (fg9) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static fg9 parseFrom(InputStream inputStream) throws IOException {
        return (fg9) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static fg9 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fg9) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fg9 parseFrom(o42 o42Var) throws IOException {
        return (fg9) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static fg9 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (fg9) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
