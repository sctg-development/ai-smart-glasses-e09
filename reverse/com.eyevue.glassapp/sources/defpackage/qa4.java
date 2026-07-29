package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class qa4 extends nq6<qa4, b> implements ib4 {
    public static final int CREATE_TIME_FIELD_NUMBER = 3;
    private static final qa4 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<qa4> PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private scg createTime_;
    private lf9<String, fah> fields_ = lf9.emptyMapField();
    private String name_ = "";
    private scg updateTime_;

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

    public static final class b extends nq6.b<qa4, b> implements ib4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCreateTime() {
            e();
            ((qa4) this.b).clearCreateTime();
            return this;
        }

        public b clearFields() {
            e();
            ((qa4) this.b).getMutableFieldsMap().clear();
            return this;
        }

        public b clearName() {
            e();
            ((qa4) this.b).clearName();
            return this;
        }

        public b clearUpdateTime() {
            e();
            ((qa4) this.b).clearUpdateTime();
            return this;
        }

        @Override // defpackage.ib4
        public boolean containsFields(String str) {
            str.getClass();
            return ((qa4) this.b).getFieldsMap().containsKey(str);
        }

        @Override // defpackage.ib4
        public scg getCreateTime() {
            return ((qa4) this.b).getCreateTime();
        }

        @Override // defpackage.ib4
        @Deprecated
        public Map<String, fah> getFields() {
            return getFieldsMap();
        }

        @Override // defpackage.ib4
        public int getFieldsCount() {
            return ((qa4) this.b).getFieldsMap().size();
        }

        @Override // defpackage.ib4
        public Map<String, fah> getFieldsMap() {
            return Collections.unmodifiableMap(((qa4) this.b).getFieldsMap());
        }

        @Override // defpackage.ib4
        public fah getFieldsOrDefault(String str, fah fahVar) {
            str.getClass();
            Map<String, fah> fieldsMap = ((qa4) this.b).getFieldsMap();
            return fieldsMap.containsKey(str) ? fieldsMap.get(str) : fahVar;
        }

        @Override // defpackage.ib4
        public fah getFieldsOrThrow(String str) {
            str.getClass();
            Map<String, fah> fieldsMap = ((qa4) this.b).getFieldsMap();
            if (fieldsMap.containsKey(str)) {
                return fieldsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.ib4
        public String getName() {
            return ((qa4) this.b).getName();
        }

        @Override // defpackage.ib4
        public ui1 getNameBytes() {
            return ((qa4) this.b).getNameBytes();
        }

        @Override // defpackage.ib4
        public scg getUpdateTime() {
            return ((qa4) this.b).getUpdateTime();
        }

        @Override // defpackage.ib4
        public boolean hasCreateTime() {
            return ((qa4) this.b).hasCreateTime();
        }

        @Override // defpackage.ib4
        public boolean hasUpdateTime() {
            return ((qa4) this.b).hasUpdateTime();
        }

        public b mergeCreateTime(scg scgVar) {
            e();
            ((qa4) this.b).mergeCreateTime(scgVar);
            return this;
        }

        public b mergeUpdateTime(scg scgVar) {
            e();
            ((qa4) this.b).mergeUpdateTime(scgVar);
            return this;
        }

        public b putAllFields(Map<String, fah> map) {
            e();
            ((qa4) this.b).getMutableFieldsMap().putAll(map);
            return this;
        }

        public b putFields(String str, fah fahVar) {
            str.getClass();
            fahVar.getClass();
            e();
            ((qa4) this.b).getMutableFieldsMap().put(str, fahVar);
            return this;
        }

        public b removeFields(String str) {
            str.getClass();
            e();
            ((qa4) this.b).getMutableFieldsMap().remove(str);
            return this;
        }

        public b setCreateTime(scg scgVar) {
            e();
            ((qa4) this.b).setCreateTime(scgVar);
            return this;
        }

        public b setName(String str) {
            e();
            ((qa4) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((qa4) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setUpdateTime(scg scgVar) {
            e();
            ((qa4) this.b).setUpdateTime(scgVar);
            return this;
        }

        private b() {
            super(qa4.DEFAULT_INSTANCE);
        }

        public b setCreateTime(scg.b bVar) {
            e();
            ((qa4) this.b).setCreateTime(bVar.build());
            return this;
        }

        public b setUpdateTime(scg.b bVar) {
            e();
            ((qa4) this.b).setUpdateTime(bVar.build());
            return this;
        }
    }

    public static final class c {
        public static final hf9<String, fah> a = hf9.newDefaultInstance(kwh.b.L, "", kwh.b.N, fah.getDefaultInstance());

        private c() {
        }
    }

    static {
        qa4 qa4Var = new qa4();
        DEFAULT_INSTANCE = qa4Var;
        nq6.h0(qa4.class, qa4Var);
    }

    private qa4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCreateTime() {
        this.createTime_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateTime() {
        this.updateTime_ = null;
        this.bitField0_ &= -3;
    }

    public static qa4 getDefaultInstance() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCreateTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.createTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.createTime_ = scgVar;
        } else {
            this.createTime_ = scg.newBuilder(this.createTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUpdateTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.updateTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.updateTime_ = scgVar;
        } else {
            this.updateTime_ = scg.newBuilder(this.updateTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static qa4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (qa4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static qa4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (qa4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<qa4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreateTime(scg scgVar) {
        scgVar.getClass();
        this.createTime_ = scgVar;
        this.bitField0_ |= 1;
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
    public void setUpdateTime(scg scgVar) {
        scgVar.getClass();
        this.updateTime_ = scgVar;
        this.bitField0_ |= 2;
    }

    @Override // defpackage.ib4
    public boolean containsFields(String str) {
        str.getClass();
        return internalGetFields().containsKey(str);
    }

    @Override // defpackage.ib4
    public scg getCreateTime() {
        scg scgVar = this.createTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.ib4
    @Deprecated
    public Map<String, fah> getFields() {
        return getFieldsMap();
    }

    @Override // defpackage.ib4
    public int getFieldsCount() {
        return internalGetFields().size();
    }

    @Override // defpackage.ib4
    public Map<String, fah> getFieldsMap() {
        return Collections.unmodifiableMap(internalGetFields());
    }

    @Override // defpackage.ib4
    public fah getFieldsOrDefault(String str, fah fahVar) {
        str.getClass();
        lf9<String, fah> lf9VarInternalGetFields = internalGetFields();
        return lf9VarInternalGetFields.containsKey(str) ? lf9VarInternalGetFields.get(str) : fahVar;
    }

    @Override // defpackage.ib4
    public fah getFieldsOrThrow(String str) {
        str.getClass();
        lf9<String, fah> lf9VarInternalGetFields = internalGetFields();
        if (lf9VarInternalGetFields.containsKey(str)) {
            return lf9VarInternalGetFields.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ib4
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.ib4
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.ib4
    public scg getUpdateTime() {
        scg scgVar = this.updateTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.ib4
    public boolean hasCreateTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.ib4
    public boolean hasUpdateTime() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new qa4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u00022\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "name_", "fields_", c.a, "createTime_", "updateTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<qa4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (qa4.class) {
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

    public static b newBuilder(qa4 qa4Var) {
        return DEFAULT_INSTANCE.o(qa4Var);
    }

    public static qa4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (qa4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static qa4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (qa4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static qa4 parseFrom(ui1 ui1Var) throws j18 {
        return (qa4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static qa4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (qa4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static qa4 parseFrom(byte[] bArr) throws j18 {
        return (qa4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static qa4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (qa4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static qa4 parseFrom(InputStream inputStream) throws IOException {
        return (qa4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static qa4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (qa4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static qa4 parseFrom(o42 o42Var) throws IOException {
        return (qa4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static qa4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (qa4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
