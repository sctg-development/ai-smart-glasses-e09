package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class gn7 extends nq6<gn7, b> implements rn7 {
    private static final gn7 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<gn7> PARSER = null;
    public static final int QUERY_SCOPE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 4;
    private int queryScope_;
    private int state_;
    private String name_ = "";
    private cx7.k<c> fields_ = nq6.x();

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

    public static final class b extends nq6.b<gn7, b> implements rn7 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllFields(Iterable<? extends c> iterable) {
            e();
            ((gn7) this.b).addAllFields(iterable);
            return this;
        }

        public b addFields(c cVar) {
            e();
            ((gn7) this.b).addFields(cVar);
            return this;
        }

        public b clearFields() {
            e();
            ((gn7) this.b).clearFields();
            return this;
        }

        public b clearName() {
            e();
            ((gn7) this.b).clearName();
            return this;
        }

        public b clearQueryScope() {
            e();
            ((gn7) this.b).clearQueryScope();
            return this;
        }

        public b clearState() {
            e();
            ((gn7) this.b).clearState();
            return this;
        }

        @Override // defpackage.rn7
        public c getFields(int i) {
            return ((gn7) this.b).getFields(i);
        }

        @Override // defpackage.rn7
        public int getFieldsCount() {
            return ((gn7) this.b).getFieldsCount();
        }

        @Override // defpackage.rn7
        public List<c> getFieldsList() {
            return Collections.unmodifiableList(((gn7) this.b).getFieldsList());
        }

        @Override // defpackage.rn7
        public String getName() {
            return ((gn7) this.b).getName();
        }

        @Override // defpackage.rn7
        public ui1 getNameBytes() {
            return ((gn7) this.b).getNameBytes();
        }

        @Override // defpackage.rn7
        public e getQueryScope() {
            return ((gn7) this.b).getQueryScope();
        }

        @Override // defpackage.rn7
        public int getQueryScopeValue() {
            return ((gn7) this.b).getQueryScopeValue();
        }

        @Override // defpackage.rn7
        public f getState() {
            return ((gn7) this.b).getState();
        }

        @Override // defpackage.rn7
        public int getStateValue() {
            return ((gn7) this.b).getStateValue();
        }

        public b removeFields(int i) {
            e();
            ((gn7) this.b).removeFields(i);
            return this;
        }

        public b setFields(int i, c cVar) {
            e();
            ((gn7) this.b).setFields(i, cVar);
            return this;
        }

        public b setName(String str) {
            e();
            ((gn7) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((gn7) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setQueryScope(e eVar) {
            e();
            ((gn7) this.b).setQueryScope(eVar);
            return this;
        }

        public b setQueryScopeValue(int i) {
            e();
            ((gn7) this.b).setQueryScopeValue(i);
            return this;
        }

        public b setState(f fVar) {
            e();
            ((gn7) this.b).setState(fVar);
            return this;
        }

        public b setStateValue(int i) {
            e();
            ((gn7) this.b).setStateValue(i);
            return this;
        }

        private b() {
            super(gn7.DEFAULT_INSTANCE);
        }

        public b addFields(int i, c cVar) {
            e();
            ((gn7) this.b).addFields(i, cVar);
            return this;
        }

        public b setFields(int i, c.b bVar) {
            e();
            ((gn7) this.b).setFields(i, bVar.build());
            return this;
        }

        public b addFields(c.b bVar) {
            e();
            ((gn7) this.b).addFields(bVar.build());
            return this;
        }

        public b addFields(int i, c.b bVar) {
            e();
            ((gn7) this.b).addFields(i, bVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, b> implements d {
        public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
        private static final c DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 1;
        public static final int ORDER_FIELD_NUMBER = 2;
        private static volatile y0c<c> PARSER;
        private Object valueMode_;
        private int valueModeCase_ = 0;
        private String fieldPath_ = "";

        public enum a implements cx7.d {
            ARRAY_CONFIG_UNSPECIFIED(0),
            CONTAINS(1),
            UNRECOGNIZED(-1);

            public static final int e = 0;
            public static final int f = 1;
            public static final cx7.e<a> m = new C0376a();
            public final int a;

            /* JADX INFO: renamed from: gn7$c$a$a, reason: collision with other inner class name */
            public class C0376a implements cx7.e<a> {
                @Override // cx7.e
                public a findValueByNumber(int i) {
                    return a.forNumber(i);
                }
            }

            public static final class b implements cx7.f {
                public static final cx7.f a = new b();

                private b() {
                }

                @Override // cx7.f
                public boolean isInRange(int i) {
                    return a.forNumber(i) != null;
                }
            }

            a(int i) {
                this.a = i;
            }

            public static a forNumber(int i) {
                if (i == 0) {
                    return ARRAY_CONFIG_UNSPECIFIED;
                }
                if (i != 1) {
                    return null;
                }
                return CONTAINS;
            }

            public static cx7.e<a> internalGetValueMap() {
                return m;
            }

            public static cx7.f internalGetVerifier() {
                return b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.a;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static a valueOf(int i) {
                return forNumber(i);
            }
        }

        public static final class b extends nq6.b<c, b> implements d {
            public /* synthetic */ b(a aVar) {
                this();
            }

            public b clearArrayConfig() {
                e();
                ((c) this.b).clearArrayConfig();
                return this;
            }

            public b clearFieldPath() {
                e();
                ((c) this.b).clearFieldPath();
                return this;
            }

            public b clearOrder() {
                e();
                ((c) this.b).clearOrder();
                return this;
            }

            public b clearValueMode() {
                e();
                ((c) this.b).clearValueMode();
                return this;
            }

            @Override // gn7.d
            public a getArrayConfig() {
                return ((c) this.b).getArrayConfig();
            }

            @Override // gn7.d
            public int getArrayConfigValue() {
                return ((c) this.b).getArrayConfigValue();
            }

            @Override // gn7.d
            public String getFieldPath() {
                return ((c) this.b).getFieldPath();
            }

            @Override // gn7.d
            public ui1 getFieldPathBytes() {
                return ((c) this.b).getFieldPathBytes();
            }

            @Override // gn7.d
            public EnumC0377c getOrder() {
                return ((c) this.b).getOrder();
            }

            @Override // gn7.d
            public int getOrderValue() {
                return ((c) this.b).getOrderValue();
            }

            @Override // gn7.d
            public d getValueModeCase() {
                return ((c) this.b).getValueModeCase();
            }

            @Override // gn7.d
            public boolean hasArrayConfig() {
                return ((c) this.b).hasArrayConfig();
            }

            @Override // gn7.d
            public boolean hasOrder() {
                return ((c) this.b).hasOrder();
            }

            public b setArrayConfig(a aVar) {
                e();
                ((c) this.b).setArrayConfig(aVar);
                return this;
            }

            public b setArrayConfigValue(int i) {
                e();
                ((c) this.b).setArrayConfigValue(i);
                return this;
            }

            public b setFieldPath(String str) {
                e();
                ((c) this.b).setFieldPath(str);
                return this;
            }

            public b setFieldPathBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setFieldPathBytes(ui1Var);
                return this;
            }

            public b setOrder(EnumC0377c enumC0377c) {
                e();
                ((c) this.b).setOrder(enumC0377c);
                return this;
            }

            public b setOrderValue(int i) {
                e();
                ((c) this.b).setOrderValue(i);
                return this;
            }

            private b() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: renamed from: gn7$c$c, reason: collision with other inner class name */
        public enum EnumC0377c implements cx7.d {
            ORDER_UNSPECIFIED(0),
            ASCENDING(1),
            DESCENDING(2),
            UNRECOGNIZED(-1);

            public static final int C = 2;
            public static final cx7.e<EnumC0377c> F = new a();
            public static final int f = 0;
            public static final int m = 1;
            public final int a;

            /* JADX INFO: renamed from: gn7$c$c$a */
            public class a implements cx7.e<EnumC0377c> {
                @Override // cx7.e
                public EnumC0377c findValueByNumber(int i) {
                    return EnumC0377c.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: gn7$c$c$b */
            public static final class b implements cx7.f {
                public static final cx7.f a = new b();

                private b() {
                }

                @Override // cx7.f
                public boolean isInRange(int i) {
                    return EnumC0377c.forNumber(i) != null;
                }
            }

            EnumC0377c(int i) {
                this.a = i;
            }

            public static EnumC0377c forNumber(int i) {
                if (i == 0) {
                    return ORDER_UNSPECIFIED;
                }
                if (i == 1) {
                    return ASCENDING;
                }
                if (i != 2) {
                    return null;
                }
                return DESCENDING;
            }

            public static cx7.e<EnumC0377c> internalGetValueMap() {
                return F;
            }

            public static cx7.f internalGetVerifier() {
                return b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.a;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static EnumC0377c valueOf(int i) {
                return forNumber(i);
            }
        }

        public enum d {
            ORDER(2),
            ARRAY_CONFIG(3),
            VALUEMODE_NOT_SET(0);

            public final int a;

            d(int i) {
                this.a = i;
            }

            public static d forNumber(int i) {
                if (i == 0) {
                    return VALUEMODE_NOT_SET;
                }
                if (i == 2) {
                    return ORDER;
                }
                if (i != 3) {
                    return null;
                }
                return ARRAY_CONFIG;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static d valueOf(int i) {
                return forNumber(i);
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
        public void clearArrayConfig() {
            if (this.valueModeCase_ == 3) {
                this.valueModeCase_ = 0;
                this.valueMode_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFieldPath() {
            this.fieldPath_ = getDefaultInstance().getFieldPath();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrder() {
            if (this.valueModeCase_ == 2) {
                this.valueModeCase_ = 0;
                this.valueMode_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValueMode() {
            this.valueModeCase_ = 0;
            this.valueMode_ = null;
        }

        public static c getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static b newBuilder() {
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
        public void setArrayConfig(a aVar) {
            this.valueMode_ = Integer.valueOf(aVar.getNumber());
            this.valueModeCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setArrayConfigValue(int i) {
            this.valueModeCase_ = 3;
            this.valueMode_ = Integer.valueOf(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldPath(String str) {
            str.getClass();
            this.fieldPath_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldPathBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.fieldPath_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrder(EnumC0377c enumC0377c) {
            this.valueMode_ = Integer.valueOf(enumC0377c.getNumber());
            this.valueModeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderValue(int i) {
            this.valueModeCase_ = 2;
            this.valueMode_ = Integer.valueOf(i);
        }

        @Override // gn7.d
        public a getArrayConfig() {
            if (this.valueModeCase_ != 3) {
                return a.ARRAY_CONFIG_UNSPECIFIED;
            }
            a aVarForNumber = a.forNumber(((Integer) this.valueMode_).intValue());
            return aVarForNumber == null ? a.UNRECOGNIZED : aVarForNumber;
        }

        @Override // gn7.d
        public int getArrayConfigValue() {
            if (this.valueModeCase_ == 3) {
                return ((Integer) this.valueMode_).intValue();
            }
            return 0;
        }

        @Override // gn7.d
        public String getFieldPath() {
            return this.fieldPath_;
        }

        @Override // gn7.d
        public ui1 getFieldPathBytes() {
            return ui1.copyFromUtf8(this.fieldPath_);
        }

        @Override // gn7.d
        public EnumC0377c getOrder() {
            if (this.valueModeCase_ != 2) {
                return EnumC0377c.ORDER_UNSPECIFIED;
            }
            EnumC0377c enumC0377cForNumber = EnumC0377c.forNumber(((Integer) this.valueMode_).intValue());
            return enumC0377cForNumber == null ? EnumC0377c.UNRECOGNIZED : enumC0377cForNumber;
        }

        @Override // gn7.d
        public int getOrderValue() {
            if (this.valueModeCase_ == 2) {
                return ((Integer) this.valueMode_).intValue();
            }
            return 0;
        }

        @Override // gn7.d
        public d getValueModeCase() {
            return d.forNumber(this.valueModeCase_);
        }

        @Override // gn7.d
        public boolean hasArrayConfig() {
            return this.valueModeCase_ == 3;
        }

        @Override // gn7.d
        public boolean hasOrder() {
            return this.valueModeCase_ == 2;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new b(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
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

        public static b newBuilder(c cVar) {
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
        c.a getArrayConfig();

        int getArrayConfigValue();

        String getFieldPath();

        ui1 getFieldPathBytes();

        c.EnumC0377c getOrder();

        int getOrderValue();

        c.d getValueModeCase();

        boolean hasArrayConfig();

        boolean hasOrder();
    }

    public enum e implements cx7.d {
        QUERY_SCOPE_UNSPECIFIED(0),
        COLLECTION(1),
        COLLECTION_GROUP(2),
        UNRECOGNIZED(-1);

        public static final int C = 2;
        public static final cx7.e<e> F = new a();
        public static final int f = 0;
        public static final int m = 1;
        public final int a;

        public class a implements cx7.e<e> {
            @Override // cx7.e
            public e findValueByNumber(int i) {
                return e.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return e.forNumber(i) != null;
            }
        }

        e(int i) {
            this.a = i;
        }

        public static e forNumber(int i) {
            if (i == 0) {
                return QUERY_SCOPE_UNSPECIFIED;
            }
            if (i == 1) {
                return COLLECTION;
            }
            if (i != 2) {
                return null;
            }
            return COLLECTION_GROUP;
        }

        public static cx7.e<e> internalGetValueMap() {
            return F;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static e valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum f implements cx7.d {
        STATE_UNSPECIFIED(0),
        CREATING(1),
        READY(2),
        NEEDS_REPAIR(3),
        UNRECOGNIZED(-1);

        public static final int C = 1;
        public static final int F = 2;
        public static final int H = 3;
        public static final cx7.e<f> L = new a();
        public static final int m = 0;
        public final int a;

        public class a implements cx7.e<f> {
            @Override // cx7.e
            public f findValueByNumber(int i) {
                return f.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return f.forNumber(i) != null;
            }
        }

        f(int i) {
            this.a = i;
        }

        public static f forNumber(int i) {
            if (i == 0) {
                return STATE_UNSPECIFIED;
            }
            if (i == 1) {
                return CREATING;
            }
            if (i == 2) {
                return READY;
            }
            if (i != 3) {
                return null;
            }
            return NEEDS_REPAIR;
        }

        public static cx7.e<f> internalGetValueMap() {
            return L;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static f valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        gn7 gn7Var = new gn7();
        DEFAULT_INSTANCE = gn7Var;
        nq6.h0(gn7.class, gn7Var);
    }

    private gn7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFields(Iterable<? extends c> iterable) {
        ensureFieldsIsMutable();
        e3.b(iterable, this.fields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(c cVar) {
        cVar.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFields() {
        this.fields_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQueryScope() {
        this.queryScope_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    private void ensureFieldsIsMutable() {
        cx7.k<c> kVar = this.fields_;
        if (kVar.isModifiable()) {
            return;
        }
        this.fields_ = nq6.P(kVar);
    }

    public static gn7 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static gn7 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (gn7) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static gn7 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (gn7) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<gn7> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFields(int i) {
        ensureFieldsIsMutable();
        this.fields_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFields(int i, c cVar) {
        cVar.getClass();
        ensureFieldsIsMutable();
        this.fields_.set(i, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.name_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQueryScope(e eVar) {
        this.queryScope_ = eVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQueryScopeValue(int i) {
        this.queryScope_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(f fVar) {
        this.state_ = fVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateValue(int i) {
        this.state_ = i;
    }

    @Override // defpackage.rn7
    public c getFields(int i) {
        return this.fields_.get(i);
    }

    @Override // defpackage.rn7
    public int getFieldsCount() {
        return this.fields_.size();
    }

    @Override // defpackage.rn7
    public List<c> getFieldsList() {
        return this.fields_;
    }

    public d getFieldsOrBuilder(int i) {
        return this.fields_.get(i);
    }

    public List<? extends d> getFieldsOrBuilderList() {
        return this.fields_;
    }

    @Override // defpackage.rn7
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.rn7
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.rn7
    public e getQueryScope() {
        e eVarForNumber = e.forNumber(this.queryScope_);
        return eVarForNumber == null ? e.UNRECOGNIZED : eVarForNumber;
    }

    @Override // defpackage.rn7
    public int getQueryScopeValue() {
        return this.queryScope_;
    }

    @Override // defpackage.rn7
    public f getState() {
        f fVarForNumber = f.forNumber(this.state_);
        return fVarForNumber == null ? f.UNRECOGNIZED : fVarForNumber;
    }

    @Override // defpackage.rn7
    public int getStateValue() {
        return this.state_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new gn7();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0003\u001b\u0004\f", new Object[]{"name_", "queryScope_", "fields_", c.class, "state_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<gn7> cVar = PARSER;
                if (cVar == null) {
                    synchronized (gn7.class) {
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

    public static b newBuilder(gn7 gn7Var) {
        return DEFAULT_INSTANCE.o(gn7Var);
    }

    public static gn7 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gn7) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gn7 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (gn7) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static gn7 parseFrom(ui1 ui1Var) throws j18 {
        return (gn7) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(int i, c cVar) {
        cVar.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(i, cVar);
    }

    public static gn7 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (gn7) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static gn7 parseFrom(byte[] bArr) throws j18 {
        return (gn7) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static gn7 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (gn7) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static gn7 parseFrom(InputStream inputStream) throws IOException {
        return (gn7) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static gn7 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gn7) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gn7 parseFrom(o42 o42Var) throws IOException {
        return (gn7) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static gn7 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (gn7) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
