package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class cc4 extends nq6<cc4, b> implements dc4 {
    private static final cc4 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    public static final int FIELD_TRANSFORMS_FIELD_NUMBER = 2;
    private static volatile y0c<cc4> PARSER;
    private String document_ = "";
    private cx7.k<c> fieldTransforms_ = nq6.x();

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

    public static final class b extends nq6.b<cc4, b> implements dc4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllFieldTransforms(Iterable<? extends c> iterable) {
            e();
            ((cc4) this.b).addAllFieldTransforms(iterable);
            return this;
        }

        public b addFieldTransforms(c cVar) {
            e();
            ((cc4) this.b).addFieldTransforms(cVar);
            return this;
        }

        public b clearDocument() {
            e();
            ((cc4) this.b).clearDocument();
            return this;
        }

        public b clearFieldTransforms() {
            e();
            ((cc4) this.b).clearFieldTransforms();
            return this;
        }

        @Override // defpackage.dc4
        public String getDocument() {
            return ((cc4) this.b).getDocument();
        }

        @Override // defpackage.dc4
        public ui1 getDocumentBytes() {
            return ((cc4) this.b).getDocumentBytes();
        }

        @Override // defpackage.dc4
        public c getFieldTransforms(int i) {
            return ((cc4) this.b).getFieldTransforms(i);
        }

        @Override // defpackage.dc4
        public int getFieldTransformsCount() {
            return ((cc4) this.b).getFieldTransformsCount();
        }

        @Override // defpackage.dc4
        public List<c> getFieldTransformsList() {
            return Collections.unmodifiableList(((cc4) this.b).getFieldTransformsList());
        }

        public b removeFieldTransforms(int i) {
            e();
            ((cc4) this.b).removeFieldTransforms(i);
            return this;
        }

        public b setDocument(String str) {
            e();
            ((cc4) this.b).setDocument(str);
            return this;
        }

        public b setDocumentBytes(ui1 ui1Var) {
            e();
            ((cc4) this.b).setDocumentBytes(ui1Var);
            return this;
        }

        public b setFieldTransforms(int i, c cVar) {
            e();
            ((cc4) this.b).setFieldTransforms(i, cVar);
            return this;
        }

        private b() {
            super(cc4.DEFAULT_INSTANCE);
        }

        public b addFieldTransforms(int i, c cVar) {
            e();
            ((cc4) this.b).addFieldTransforms(i, cVar);
            return this;
        }

        public b setFieldTransforms(int i, c.a aVar) {
            e();
            ((cc4) this.b).setFieldTransforms(i, aVar.build());
            return this;
        }

        public b addFieldTransforms(c.a aVar) {
            e();
            ((cc4) this.b).addFieldTransforms(aVar.build());
            return this;
        }

        public b addFieldTransforms(int i, c.a aVar) {
            e();
            ((cc4) this.b).addFieldTransforms(i, aVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        public static final int APPEND_MISSING_ELEMENTS_FIELD_NUMBER = 6;
        private static final c DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 1;
        public static final int INCREMENT_FIELD_NUMBER = 3;
        public static final int MAXIMUM_FIELD_NUMBER = 4;
        public static final int MINIMUM_FIELD_NUMBER = 5;
        private static volatile y0c<c> PARSER = null;
        public static final int REMOVE_ALL_FROM_ARRAY_FIELD_NUMBER = 7;
        public static final int SET_TO_SERVER_VALUE_FIELD_NUMBER = 2;
        private Object transformType_;
        private int transformTypeCase_ = 0;
        private String fieldPath_ = "";

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearAppendMissingElements() {
                e();
                ((c) this.b).clearAppendMissingElements();
                return this;
            }

            public a clearFieldPath() {
                e();
                ((c) this.b).clearFieldPath();
                return this;
            }

            public a clearIncrement() {
                e();
                ((c) this.b).clearIncrement();
                return this;
            }

            public a clearMaximum() {
                e();
                ((c) this.b).clearMaximum();
                return this;
            }

            public a clearMinimum() {
                e();
                ((c) this.b).clearMinimum();
                return this;
            }

            public a clearRemoveAllFromArray() {
                e();
                ((c) this.b).clearRemoveAllFromArray();
                return this;
            }

            public a clearSetToServerValue() {
                e();
                ((c) this.b).clearSetToServerValue();
                return this;
            }

            public a clearTransformType() {
                e();
                ((c) this.b).clearTransformType();
                return this;
            }

            @Override // cc4.d
            public k70 getAppendMissingElements() {
                return ((c) this.b).getAppendMissingElements();
            }

            @Override // cc4.d
            public String getFieldPath() {
                return ((c) this.b).getFieldPath();
            }

            @Override // cc4.d
            public ui1 getFieldPathBytes() {
                return ((c) this.b).getFieldPathBytes();
            }

            @Override // cc4.d
            public fah getIncrement() {
                return ((c) this.b).getIncrement();
            }

            @Override // cc4.d
            public fah getMaximum() {
                return ((c) this.b).getMaximum();
            }

            @Override // cc4.d
            public fah getMinimum() {
                return ((c) this.b).getMinimum();
            }

            @Override // cc4.d
            public k70 getRemoveAllFromArray() {
                return ((c) this.b).getRemoveAllFromArray();
            }

            @Override // cc4.d
            public b getSetToServerValue() {
                return ((c) this.b).getSetToServerValue();
            }

            @Override // cc4.d
            public int getSetToServerValueValue() {
                return ((c) this.b).getSetToServerValueValue();
            }

            @Override // cc4.d
            public EnumC0220c getTransformTypeCase() {
                return ((c) this.b).getTransformTypeCase();
            }

            @Override // cc4.d
            public boolean hasAppendMissingElements() {
                return ((c) this.b).hasAppendMissingElements();
            }

            @Override // cc4.d
            public boolean hasIncrement() {
                return ((c) this.b).hasIncrement();
            }

            @Override // cc4.d
            public boolean hasMaximum() {
                return ((c) this.b).hasMaximum();
            }

            @Override // cc4.d
            public boolean hasMinimum() {
                return ((c) this.b).hasMinimum();
            }

            @Override // cc4.d
            public boolean hasRemoveAllFromArray() {
                return ((c) this.b).hasRemoveAllFromArray();
            }

            @Override // cc4.d
            public boolean hasSetToServerValue() {
                return ((c) this.b).hasSetToServerValue();
            }

            public a mergeAppendMissingElements(k70 k70Var) {
                e();
                ((c) this.b).mergeAppendMissingElements(k70Var);
                return this;
            }

            public a mergeIncrement(fah fahVar) {
                e();
                ((c) this.b).mergeIncrement(fahVar);
                return this;
            }

            public a mergeMaximum(fah fahVar) {
                e();
                ((c) this.b).mergeMaximum(fahVar);
                return this;
            }

            public a mergeMinimum(fah fahVar) {
                e();
                ((c) this.b).mergeMinimum(fahVar);
                return this;
            }

            public a mergeRemoveAllFromArray(k70 k70Var) {
                e();
                ((c) this.b).mergeRemoveAllFromArray(k70Var);
                return this;
            }

            public a setAppendMissingElements(k70 k70Var) {
                e();
                ((c) this.b).setAppendMissingElements(k70Var);
                return this;
            }

            public a setFieldPath(String str) {
                e();
                ((c) this.b).setFieldPath(str);
                return this;
            }

            public a setFieldPathBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setFieldPathBytes(ui1Var);
                return this;
            }

            public a setIncrement(fah fahVar) {
                e();
                ((c) this.b).setIncrement(fahVar);
                return this;
            }

            public a setMaximum(fah fahVar) {
                e();
                ((c) this.b).setMaximum(fahVar);
                return this;
            }

            public a setMinimum(fah fahVar) {
                e();
                ((c) this.b).setMinimum(fahVar);
                return this;
            }

            public a setRemoveAllFromArray(k70 k70Var) {
                e();
                ((c) this.b).setRemoveAllFromArray(k70Var);
                return this;
            }

            public a setSetToServerValue(b bVar) {
                e();
                ((c) this.b).setSetToServerValue(bVar);
                return this;
            }

            public a setSetToServerValueValue(int i) {
                e();
                ((c) this.b).setSetToServerValueValue(i);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            public a setAppendMissingElements(k70.b bVar) {
                e();
                ((c) this.b).setAppendMissingElements(bVar.build());
                return this;
            }

            public a setIncrement(fah.b bVar) {
                e();
                ((c) this.b).setIncrement(bVar.build());
                return this;
            }

            public a setMaximum(fah.b bVar) {
                e();
                ((c) this.b).setMaximum(bVar.build());
                return this;
            }

            public a setMinimum(fah.b bVar) {
                e();
                ((c) this.b).setMinimum(bVar.build());
                return this;
            }

            public a setRemoveAllFromArray(k70.b bVar) {
                e();
                ((c) this.b).setRemoveAllFromArray(bVar.build());
                return this;
            }
        }

        public enum b implements cx7.d {
            SERVER_VALUE_UNSPECIFIED(0),
            REQUEST_TIME(1),
            UNRECOGNIZED(-1);

            public static final int e = 0;
            public static final int f = 1;
            public static final cx7.e<b> m = new a();
            public final int a;

            public class a implements cx7.e<b> {
                @Override // cx7.e
                public b findValueByNumber(int i) {
                    return b.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: cc4$c$b$b, reason: collision with other inner class name */
            public static final class C0219b implements cx7.f {
                public static final cx7.f a = new C0219b();

                private C0219b() {
                }

                @Override // cx7.f
                public boolean isInRange(int i) {
                    return b.forNumber(i) != null;
                }
            }

            b(int i) {
                this.a = i;
            }

            public static b forNumber(int i) {
                if (i == 0) {
                    return SERVER_VALUE_UNSPECIFIED;
                }
                if (i != 1) {
                    return null;
                }
                return REQUEST_TIME;
            }

            public static cx7.e<b> internalGetValueMap() {
                return m;
            }

            public static cx7.f internalGetVerifier() {
                return C0219b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.a;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        /* JADX INFO: renamed from: cc4$c$c, reason: collision with other inner class name */
        public enum EnumC0220c {
            SET_TO_SERVER_VALUE(2),
            INCREMENT(3),
            MAXIMUM(4),
            MINIMUM(5),
            APPEND_MISSING_ELEMENTS(6),
            REMOVE_ALL_FROM_ARRAY(7),
            TRANSFORMTYPE_NOT_SET(0);

            public final int a;

            EnumC0220c(int i) {
                this.a = i;
            }

            public static EnumC0220c forNumber(int i) {
                if (i == 0) {
                    return TRANSFORMTYPE_NOT_SET;
                }
                switch (i) {
                    case 2:
                        return SET_TO_SERVER_VALUE;
                    case 3:
                        return INCREMENT;
                    case 4:
                        return MAXIMUM;
                    case 5:
                        return MINIMUM;
                    case 6:
                        return APPEND_MISSING_ELEMENTS;
                    case 7:
                        return REMOVE_ALL_FROM_ARRAY;
                    default:
                        return null;
                }
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static EnumC0220c valueOf(int i) {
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
        public void clearAppendMissingElements() {
            if (this.transformTypeCase_ == 6) {
                this.transformTypeCase_ = 0;
                this.transformType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFieldPath() {
            this.fieldPath_ = getDefaultInstance().getFieldPath();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIncrement() {
            if (this.transformTypeCase_ == 3) {
                this.transformTypeCase_ = 0;
                this.transformType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaximum() {
            if (this.transformTypeCase_ == 4) {
                this.transformTypeCase_ = 0;
                this.transformType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinimum() {
            if (this.transformTypeCase_ == 5) {
                this.transformTypeCase_ = 0;
                this.transformType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRemoveAllFromArray() {
            if (this.transformTypeCase_ == 7) {
                this.transformTypeCase_ = 0;
                this.transformType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSetToServerValue() {
            if (this.transformTypeCase_ == 2) {
                this.transformTypeCase_ = 0;
                this.transformType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTransformType() {
            this.transformTypeCase_ = 0;
            this.transformType_ = null;
        }

        public static c getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAppendMissingElements(k70 k70Var) {
            k70Var.getClass();
            if (this.transformTypeCase_ != 6 || this.transformType_ == k70.getDefaultInstance()) {
                this.transformType_ = k70Var;
            } else {
                this.transformType_ = k70.newBuilder((k70) this.transformType_).mergeFrom(k70Var).buildPartial();
            }
            this.transformTypeCase_ = 6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeIncrement(fah fahVar) {
            fahVar.getClass();
            if (this.transformTypeCase_ != 3 || this.transformType_ == fah.getDefaultInstance()) {
                this.transformType_ = fahVar;
            } else {
                this.transformType_ = fah.newBuilder((fah) this.transformType_).mergeFrom(fahVar).buildPartial();
            }
            this.transformTypeCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMaximum(fah fahVar) {
            fahVar.getClass();
            if (this.transformTypeCase_ != 4 || this.transformType_ == fah.getDefaultInstance()) {
                this.transformType_ = fahVar;
            } else {
                this.transformType_ = fah.newBuilder((fah) this.transformType_).mergeFrom(fahVar).buildPartial();
            }
            this.transformTypeCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMinimum(fah fahVar) {
            fahVar.getClass();
            if (this.transformTypeCase_ != 5 || this.transformType_ == fah.getDefaultInstance()) {
                this.transformType_ = fahVar;
            } else {
                this.transformType_ = fah.newBuilder((fah) this.transformType_).mergeFrom(fahVar).buildPartial();
            }
            this.transformTypeCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRemoveAllFromArray(k70 k70Var) {
            k70Var.getClass();
            if (this.transformTypeCase_ != 7 || this.transformType_ == k70.getDefaultInstance()) {
                this.transformType_ = k70Var;
            } else {
                this.transformType_ = k70.newBuilder((k70) this.transformType_).mergeFrom(k70Var).buildPartial();
            }
            this.transformTypeCase_ = 7;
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
        public void setAppendMissingElements(k70 k70Var) {
            k70Var.getClass();
            this.transformType_ = k70Var;
            this.transformTypeCase_ = 6;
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
        public void setIncrement(fah fahVar) {
            fahVar.getClass();
            this.transformType_ = fahVar;
            this.transformTypeCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaximum(fah fahVar) {
            fahVar.getClass();
            this.transformType_ = fahVar;
            this.transformTypeCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinimum(fah fahVar) {
            fahVar.getClass();
            this.transformType_ = fahVar;
            this.transformTypeCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRemoveAllFromArray(k70 k70Var) {
            k70Var.getClass();
            this.transformType_ = k70Var;
            this.transformTypeCase_ = 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSetToServerValue(b bVar) {
            this.transformType_ = Integer.valueOf(bVar.getNumber());
            this.transformTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSetToServerValueValue(int i) {
            this.transformTypeCase_ = 2;
            this.transformType_ = Integer.valueOf(i);
        }

        @Override // cc4.d
        public k70 getAppendMissingElements() {
            return this.transformTypeCase_ == 6 ? (k70) this.transformType_ : k70.getDefaultInstance();
        }

        @Override // cc4.d
        public String getFieldPath() {
            return this.fieldPath_;
        }

        @Override // cc4.d
        public ui1 getFieldPathBytes() {
            return ui1.copyFromUtf8(this.fieldPath_);
        }

        @Override // cc4.d
        public fah getIncrement() {
            return this.transformTypeCase_ == 3 ? (fah) this.transformType_ : fah.getDefaultInstance();
        }

        @Override // cc4.d
        public fah getMaximum() {
            return this.transformTypeCase_ == 4 ? (fah) this.transformType_ : fah.getDefaultInstance();
        }

        @Override // cc4.d
        public fah getMinimum() {
            return this.transformTypeCase_ == 5 ? (fah) this.transformType_ : fah.getDefaultInstance();
        }

        @Override // cc4.d
        public k70 getRemoveAllFromArray() {
            return this.transformTypeCase_ == 7 ? (k70) this.transformType_ : k70.getDefaultInstance();
        }

        @Override // cc4.d
        public b getSetToServerValue() {
            if (this.transformTypeCase_ != 2) {
                return b.SERVER_VALUE_UNSPECIFIED;
            }
            b bVarForNumber = b.forNumber(((Integer) this.transformType_).intValue());
            return bVarForNumber == null ? b.UNRECOGNIZED : bVarForNumber;
        }

        @Override // cc4.d
        public int getSetToServerValueValue() {
            if (this.transformTypeCase_ == 2) {
                return ((Integer) this.transformType_).intValue();
            }
            return 0;
        }

        @Override // cc4.d
        public EnumC0220c getTransformTypeCase() {
            return EnumC0220c.forNumber(this.transformTypeCase_);
        }

        @Override // cc4.d
        public boolean hasAppendMissingElements() {
            return this.transformTypeCase_ == 6;
        }

        @Override // cc4.d
        public boolean hasIncrement() {
            return this.transformTypeCase_ == 3;
        }

        @Override // cc4.d
        public boolean hasMaximum() {
            return this.transformTypeCase_ == 4;
        }

        @Override // cc4.d
        public boolean hasMinimum() {
            return this.transformTypeCase_ == 5;
        }

        @Override // cc4.d
        public boolean hasRemoveAllFromArray() {
            return this.transformTypeCase_ == 7;
        }

        @Override // cc4.d
        public boolean hasSetToServerValue() {
            return this.transformTypeCase_ == 2;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"transformType_", "transformTypeCase_", "fieldPath_", fah.class, fah.class, fah.class, k70.class, k70.class});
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
        k70 getAppendMissingElements();

        String getFieldPath();

        ui1 getFieldPathBytes();

        fah getIncrement();

        fah getMaximum();

        fah getMinimum();

        k70 getRemoveAllFromArray();

        c.b getSetToServerValue();

        int getSetToServerValueValue();

        c.EnumC0220c getTransformTypeCase();

        boolean hasAppendMissingElements();

        boolean hasIncrement();

        boolean hasMaximum();

        boolean hasMinimum();

        boolean hasRemoveAllFromArray();

        boolean hasSetToServerValue();
    }

    static {
        cc4 cc4Var = new cc4();
        DEFAULT_INSTANCE = cc4Var;
        nq6.h0(cc4.class, cc4Var);
    }

    private cc4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFieldTransforms(Iterable<? extends c> iterable) {
        ensureFieldTransformsIsMutable();
        e3.b(iterable, this.fieldTransforms_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFieldTransforms(c cVar) {
        cVar.getClass();
        ensureFieldTransformsIsMutable();
        this.fieldTransforms_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        this.document_ = getDefaultInstance().getDocument();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFieldTransforms() {
        this.fieldTransforms_ = nq6.x();
    }

    private void ensureFieldTransformsIsMutable() {
        cx7.k<c> kVar = this.fieldTransforms_;
        if (kVar.isModifiable()) {
            return;
        }
        this.fieldTransforms_ = nq6.P(kVar);
    }

    public static cc4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static cc4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (cc4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static cc4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (cc4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<cc4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFieldTransforms(int i) {
        ensureFieldTransformsIsMutable();
        this.fieldTransforms_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(String str) {
        str.getClass();
        this.document_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.document_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldTransforms(int i, c cVar) {
        cVar.getClass();
        ensureFieldTransformsIsMutable();
        this.fieldTransforms_.set(i, cVar);
    }

    @Override // defpackage.dc4
    public String getDocument() {
        return this.document_;
    }

    @Override // defpackage.dc4
    public ui1 getDocumentBytes() {
        return ui1.copyFromUtf8(this.document_);
    }

    @Override // defpackage.dc4
    public c getFieldTransforms(int i) {
        return this.fieldTransforms_.get(i);
    }

    @Override // defpackage.dc4
    public int getFieldTransformsCount() {
        return this.fieldTransforms_.size();
    }

    @Override // defpackage.dc4
    public List<c> getFieldTransformsList() {
        return this.fieldTransforms_;
    }

    public d getFieldTransformsOrBuilder(int i) {
        return this.fieldTransforms_.get(i);
    }

    public List<? extends d> getFieldTransformsOrBuilderList() {
        return this.fieldTransforms_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new cc4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"document_", "fieldTransforms_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<cc4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (cc4.class) {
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

    public static b newBuilder(cc4 cc4Var) {
        return DEFAULT_INSTANCE.o(cc4Var);
    }

    public static cc4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (cc4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static cc4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (cc4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static cc4 parseFrom(ui1 ui1Var) throws j18 {
        return (cc4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFieldTransforms(int i, c cVar) {
        cVar.getClass();
        ensureFieldTransformsIsMutable();
        this.fieldTransforms_.add(i, cVar);
    }

    public static cc4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (cc4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static cc4 parseFrom(byte[] bArr) throws j18 {
        return (cc4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static cc4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (cc4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static cc4 parseFrom(InputStream inputStream) throws IOException {
        return (cc4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static cc4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (cc4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static cc4 parseFrom(o42 o42Var) throws IOException {
        return (cc4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static cc4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (cc4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
