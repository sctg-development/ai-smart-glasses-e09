package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class m04 {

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

    public interface a0 extends nq6.f<z, z.a> {
        boolean getDeprecated();

        boolean getMapEntry();

        boolean getMessageSetWireFormat();

        boolean getNoStandardDescriptorAccessor();

        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();

        boolean hasDeprecated();

        boolean hasMapEntry();

        boolean hasMessageSetWireFormat();

        boolean hasNoStandardDescriptorAccessor();
    }

    public static final class b extends nq6<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int ENUM_TYPE_FIELD_NUMBER = 4;
        public static final int EXTENSION_FIELD_NUMBER = 6;
        public static final int EXTENSION_RANGE_FIELD_NUMBER = 5;
        public static final int FIELD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NESTED_TYPE_FIELD_NUMBER = 3;
        public static final int ONEOF_DECL_FIELD_NUMBER = 8;
        public static final int OPTIONS_FIELD_NUMBER = 7;
        private static volatile y0c<b> PARSER = null;
        public static final int RESERVED_NAME_FIELD_NUMBER = 10;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 9;
        private int bitField0_;
        private z options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private cx7.k<n> field_ = nq6.x();
        private cx7.k<n> extension_ = nq6.x();
        private cx7.k<b> nestedType_ = nq6.x();
        private cx7.k<d> enumType_ = nq6.x();
        private cx7.k<C0517b> extensionRange_ = nq6.x();
        private cx7.k<f0> oneofDecl_ = nq6.x();
        private cx7.k<d> reservedRange_ = nq6.x();
        private cx7.k<String> reservedName_ = nq6.x();

        public static final class a extends nq6.b<b, a> implements c {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllEnumType(Iterable<? extends d> iterable) {
                e();
                ((b) this.b).addAllEnumType(iterable);
                return this;
            }

            public a addAllExtension(Iterable<? extends n> iterable) {
                e();
                ((b) this.b).addAllExtension(iterable);
                return this;
            }

            public a addAllExtensionRange(Iterable<? extends C0517b> iterable) {
                e();
                ((b) this.b).addAllExtensionRange(iterable);
                return this;
            }

            public a addAllField(Iterable<? extends n> iterable) {
                e();
                ((b) this.b).addAllField(iterable);
                return this;
            }

            public a addAllNestedType(Iterable<? extends b> iterable) {
                e();
                ((b) this.b).addAllNestedType(iterable);
                return this;
            }

            public a addAllOneofDecl(Iterable<? extends f0> iterable) {
                e();
                ((b) this.b).addAllOneofDecl(iterable);
                return this;
            }

            public a addAllReservedName(Iterable<String> iterable) {
                e();
                ((b) this.b).addAllReservedName(iterable);
                return this;
            }

            public a addAllReservedRange(Iterable<? extends d> iterable) {
                e();
                ((b) this.b).addAllReservedRange(iterable);
                return this;
            }

            public a addEnumType(d dVar) {
                e();
                ((b) this.b).addEnumType(dVar);
                return this;
            }

            public a addExtension(n nVar) {
                e();
                ((b) this.b).addExtension(nVar);
                return this;
            }

            public a addExtensionRange(C0517b c0517b) {
                e();
                ((b) this.b).addExtensionRange(c0517b);
                return this;
            }

            public a addField(n nVar) {
                e();
                ((b) this.b).addField(nVar);
                return this;
            }

            public a addNestedType(b bVar) {
                e();
                ((b) this.b).addNestedType(bVar);
                return this;
            }

            public a addOneofDecl(f0 f0Var) {
                e();
                ((b) this.b).addOneofDecl(f0Var);
                return this;
            }

            public a addReservedName(String str) {
                e();
                ((b) this.b).addReservedName(str);
                return this;
            }

            public a addReservedNameBytes(ui1 ui1Var) {
                e();
                ((b) this.b).addReservedNameBytes(ui1Var);
                return this;
            }

            public a addReservedRange(d dVar) {
                e();
                ((b) this.b).addReservedRange(dVar);
                return this;
            }

            public a clearEnumType() {
                e();
                ((b) this.b).clearEnumType();
                return this;
            }

            public a clearExtension() {
                e();
                ((b) this.b).clearExtension();
                return this;
            }

            public a clearExtensionRange() {
                e();
                ((b) this.b).clearExtensionRange();
                return this;
            }

            public a clearField() {
                e();
                ((b) this.b).clearField();
                return this;
            }

            public a clearName() {
                e();
                ((b) this.b).clearName();
                return this;
            }

            public a clearNestedType() {
                e();
                ((b) this.b).clearNestedType();
                return this;
            }

            public a clearOneofDecl() {
                e();
                ((b) this.b).clearOneofDecl();
                return this;
            }

            public a clearOptions() {
                e();
                ((b) this.b).clearOptions();
                return this;
            }

            public a clearReservedName() {
                e();
                ((b) this.b).clearReservedName();
                return this;
            }

            public a clearReservedRange() {
                e();
                ((b) this.b).clearReservedRange();
                return this;
            }

            @Override // m04.c
            public d getEnumType(int i) {
                return ((b) this.b).getEnumType(i);
            }

            @Override // m04.c
            public int getEnumTypeCount() {
                return ((b) this.b).getEnumTypeCount();
            }

            @Override // m04.c
            public List<d> getEnumTypeList() {
                return Collections.unmodifiableList(((b) this.b).getEnumTypeList());
            }

            @Override // m04.c
            public n getExtension(int i) {
                return ((b) this.b).getExtension(i);
            }

            @Override // m04.c
            public int getExtensionCount() {
                return ((b) this.b).getExtensionCount();
            }

            @Override // m04.c
            public List<n> getExtensionList() {
                return Collections.unmodifiableList(((b) this.b).getExtensionList());
            }

            @Override // m04.c
            public C0517b getExtensionRange(int i) {
                return ((b) this.b).getExtensionRange(i);
            }

            @Override // m04.c
            public int getExtensionRangeCount() {
                return ((b) this.b).getExtensionRangeCount();
            }

            @Override // m04.c
            public List<C0517b> getExtensionRangeList() {
                return Collections.unmodifiableList(((b) this.b).getExtensionRangeList());
            }

            @Override // m04.c
            public n getField(int i) {
                return ((b) this.b).getField(i);
            }

            @Override // m04.c
            public int getFieldCount() {
                return ((b) this.b).getFieldCount();
            }

            @Override // m04.c
            public List<n> getFieldList() {
                return Collections.unmodifiableList(((b) this.b).getFieldList());
            }

            @Override // m04.c
            public String getName() {
                return ((b) this.b).getName();
            }

            @Override // m04.c
            public ui1 getNameBytes() {
                return ((b) this.b).getNameBytes();
            }

            @Override // m04.c
            public b getNestedType(int i) {
                return ((b) this.b).getNestedType(i);
            }

            @Override // m04.c
            public int getNestedTypeCount() {
                return ((b) this.b).getNestedTypeCount();
            }

            @Override // m04.c
            public List<b> getNestedTypeList() {
                return Collections.unmodifiableList(((b) this.b).getNestedTypeList());
            }

            @Override // m04.c
            public f0 getOneofDecl(int i) {
                return ((b) this.b).getOneofDecl(i);
            }

            @Override // m04.c
            public int getOneofDeclCount() {
                return ((b) this.b).getOneofDeclCount();
            }

            @Override // m04.c
            public List<f0> getOneofDeclList() {
                return Collections.unmodifiableList(((b) this.b).getOneofDeclList());
            }

            @Override // m04.c
            public z getOptions() {
                return ((b) this.b).getOptions();
            }

            @Override // m04.c
            public String getReservedName(int i) {
                return ((b) this.b).getReservedName(i);
            }

            @Override // m04.c
            public ui1 getReservedNameBytes(int i) {
                return ((b) this.b).getReservedNameBytes(i);
            }

            @Override // m04.c
            public int getReservedNameCount() {
                return ((b) this.b).getReservedNameCount();
            }

            @Override // m04.c
            public List<String> getReservedNameList() {
                return Collections.unmodifiableList(((b) this.b).getReservedNameList());
            }

            @Override // m04.c
            public d getReservedRange(int i) {
                return ((b) this.b).getReservedRange(i);
            }

            @Override // m04.c
            public int getReservedRangeCount() {
                return ((b) this.b).getReservedRangeCount();
            }

            @Override // m04.c
            public List<d> getReservedRangeList() {
                return Collections.unmodifiableList(((b) this.b).getReservedRangeList());
            }

            @Override // m04.c
            public boolean hasName() {
                return ((b) this.b).hasName();
            }

            @Override // m04.c
            public boolean hasOptions() {
                return ((b) this.b).hasOptions();
            }

            public a mergeOptions(z zVar) {
                e();
                ((b) this.b).mergeOptions(zVar);
                return this;
            }

            public a removeEnumType(int i) {
                e();
                ((b) this.b).removeEnumType(i);
                return this;
            }

            public a removeExtension(int i) {
                e();
                ((b) this.b).removeExtension(i);
                return this;
            }

            public a removeExtensionRange(int i) {
                e();
                ((b) this.b).removeExtensionRange(i);
                return this;
            }

            public a removeField(int i) {
                e();
                ((b) this.b).removeField(i);
                return this;
            }

            public a removeNestedType(int i) {
                e();
                ((b) this.b).removeNestedType(i);
                return this;
            }

            public a removeOneofDecl(int i) {
                e();
                ((b) this.b).removeOneofDecl(i);
                return this;
            }

            public a removeReservedRange(int i) {
                e();
                ((b) this.b).removeReservedRange(i);
                return this;
            }

            public a setEnumType(int i, d dVar) {
                e();
                ((b) this.b).setEnumType(i, dVar);
                return this;
            }

            public a setExtension(int i, n nVar) {
                e();
                ((b) this.b).setExtension(i, nVar);
                return this;
            }

            public a setExtensionRange(int i, C0517b c0517b) {
                e();
                ((b) this.b).setExtensionRange(i, c0517b);
                return this;
            }

            public a setField(int i, n nVar) {
                e();
                ((b) this.b).setField(i, nVar);
                return this;
            }

            public a setName(String str) {
                e();
                ((b) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((b) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setNestedType(int i, b bVar) {
                e();
                ((b) this.b).setNestedType(i, bVar);
                return this;
            }

            public a setOneofDecl(int i, f0 f0Var) {
                e();
                ((b) this.b).setOneofDecl(i, f0Var);
                return this;
            }

            public a setOptions(z zVar) {
                e();
                ((b) this.b).setOptions(zVar);
                return this;
            }

            public a setReservedName(int i, String str) {
                e();
                ((b) this.b).setReservedName(i, str);
                return this;
            }

            public a setReservedRange(int i, d dVar) {
                e();
                ((b) this.b).setReservedRange(i, dVar);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }

            public a addEnumType(int i, d dVar) {
                e();
                ((b) this.b).addEnumType(i, dVar);
                return this;
            }

            public a addExtension(int i, n nVar) {
                e();
                ((b) this.b).addExtension(i, nVar);
                return this;
            }

            public a addExtensionRange(int i, C0517b c0517b) {
                e();
                ((b) this.b).addExtensionRange(i, c0517b);
                return this;
            }

            public a addField(int i, n nVar) {
                e();
                ((b) this.b).addField(i, nVar);
                return this;
            }

            public a addNestedType(int i, b bVar) {
                e();
                ((b) this.b).addNestedType(i, bVar);
                return this;
            }

            public a addOneofDecl(int i, f0 f0Var) {
                e();
                ((b) this.b).addOneofDecl(i, f0Var);
                return this;
            }

            public a addReservedRange(int i, d dVar) {
                e();
                ((b) this.b).addReservedRange(i, dVar);
                return this;
            }

            public a setEnumType(int i, d.a aVar) {
                e();
                ((b) this.b).setEnumType(i, aVar.build());
                return this;
            }

            public a setExtension(int i, n.a aVar) {
                e();
                ((b) this.b).setExtension(i, aVar.build());
                return this;
            }

            public a setExtensionRange(int i, C0517b.a aVar) {
                e();
                ((b) this.b).setExtensionRange(i, aVar.build());
                return this;
            }

            public a setField(int i, n.a aVar) {
                e();
                ((b) this.b).setField(i, aVar.build());
                return this;
            }

            public a setNestedType(int i, a aVar) {
                e();
                ((b) this.b).setNestedType(i, aVar.build());
                return this;
            }

            public a setOneofDecl(int i, f0.a aVar) {
                e();
                ((b) this.b).setOneofDecl(i, aVar.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(z.a aVar) {
                e();
                ((b) this.b).setOptions((z) aVar.build());
                return this;
            }

            public a setReservedRange(int i, d.a aVar) {
                e();
                ((b) this.b).setReservedRange(i, aVar.build());
                return this;
            }

            public a addEnumType(d.a aVar) {
                e();
                ((b) this.b).addEnumType(aVar.build());
                return this;
            }

            public a addExtension(n.a aVar) {
                e();
                ((b) this.b).addExtension(aVar.build());
                return this;
            }

            public a addExtensionRange(C0517b.a aVar) {
                e();
                ((b) this.b).addExtensionRange(aVar.build());
                return this;
            }

            public a addField(n.a aVar) {
                e();
                ((b) this.b).addField(aVar.build());
                return this;
            }

            public a addNestedType(a aVar) {
                e();
                ((b) this.b).addNestedType(aVar.build());
                return this;
            }

            public a addOneofDecl(f0.a aVar) {
                e();
                ((b) this.b).addOneofDecl(aVar.build());
                return this;
            }

            public a addReservedRange(d.a aVar) {
                e();
                ((b) this.b).addReservedRange(aVar.build());
                return this;
            }

            public a addEnumType(int i, d.a aVar) {
                e();
                ((b) this.b).addEnumType(i, aVar.build());
                return this;
            }

            public a addExtension(int i, n.a aVar) {
                e();
                ((b) this.b).addExtension(i, aVar.build());
                return this;
            }

            public a addExtensionRange(int i, C0517b.a aVar) {
                e();
                ((b) this.b).addExtensionRange(i, aVar.build());
                return this;
            }

            public a addField(int i, n.a aVar) {
                e();
                ((b) this.b).addField(i, aVar.build());
                return this;
            }

            public a addNestedType(int i, a aVar) {
                e();
                ((b) this.b).addNestedType(i, aVar.build());
                return this;
            }

            public a addOneofDecl(int i, f0.a aVar) {
                e();
                ((b) this.b).addOneofDecl(i, aVar.build());
                return this;
            }

            public a addReservedRange(int i, d.a aVar) {
                e();
                ((b) this.b).addReservedRange(i, aVar.build());
                return this;
            }
        }

        /* JADX INFO: renamed from: m04$b$b, reason: collision with other inner class name */
        public static final class C0517b extends nq6<C0517b, a> implements c {
            private static final C0517b DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            public static final int OPTIONS_FIELD_NUMBER = 3;
            private static volatile y0c<C0517b> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private byte memoizedIsInitialized = 2;
            private l options_;
            private int start_;

            /* JADX INFO: renamed from: m04$b$b$a */
            public static final class a extends nq6.b<C0517b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEnd() {
                    e();
                    ((C0517b) this.b).clearEnd();
                    return this;
                }

                public a clearOptions() {
                    e();
                    ((C0517b) this.b).clearOptions();
                    return this;
                }

                public a clearStart() {
                    e();
                    ((C0517b) this.b).clearStart();
                    return this;
                }

                @Override // m04.b.c
                public int getEnd() {
                    return ((C0517b) this.b).getEnd();
                }

                @Override // m04.b.c
                public l getOptions() {
                    return ((C0517b) this.b).getOptions();
                }

                @Override // m04.b.c
                public int getStart() {
                    return ((C0517b) this.b).getStart();
                }

                @Override // m04.b.c
                public boolean hasEnd() {
                    return ((C0517b) this.b).hasEnd();
                }

                @Override // m04.b.c
                public boolean hasOptions() {
                    return ((C0517b) this.b).hasOptions();
                }

                @Override // m04.b.c
                public boolean hasStart() {
                    return ((C0517b) this.b).hasStart();
                }

                public a mergeOptions(l lVar) {
                    e();
                    ((C0517b) this.b).mergeOptions(lVar);
                    return this;
                }

                public a setEnd(int i) {
                    e();
                    ((C0517b) this.b).setEnd(i);
                    return this;
                }

                public a setOptions(l lVar) {
                    e();
                    ((C0517b) this.b).setOptions(lVar);
                    return this;
                }

                public a setStart(int i) {
                    e();
                    ((C0517b) this.b).setStart(i);
                    return this;
                }

                private a() {
                    super(C0517b.DEFAULT_INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a setOptions(l.a aVar) {
                    e();
                    ((C0517b) this.b).setOptions((l) aVar.build());
                    return this;
                }
            }

            static {
                C0517b c0517b = new C0517b();
                DEFAULT_INSTANCE = c0517b;
                nq6.h0(C0517b.class, c0517b);
            }

            private C0517b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnd() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearOptions() {
                this.options_ = null;
                this.bitField0_ &= -5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearStart() {
                this.bitField0_ &= -2;
                this.start_ = 0;
            }

            public static C0517b getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void mergeOptions(l lVar) {
                lVar.getClass();
                l lVar2 = this.options_;
                if (lVar2 == null || lVar2 == l.getDefaultInstance()) {
                    this.options_ = lVar;
                } else {
                    this.options_ = ((l.a) l.newBuilder(this.options_).mergeFrom(lVar)).buildPartial();
                }
                this.bitField0_ |= 4;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static C0517b parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (C0517b) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static C0517b parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (C0517b) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<C0517b> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnd(int i) {
                this.bitField0_ |= 2;
                this.end_ = i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setOptions(l lVar) {
                lVar.getClass();
                this.options_ = lVar;
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setStart(int i) {
                this.bitField0_ |= 1;
                this.start_ = i;
            }

            @Override // m04.b.c
            public int getEnd() {
                return this.end_;
            }

            @Override // m04.b.c
            public l getOptions() {
                l lVar = this.options_;
                return lVar == null ? l.getDefaultInstance() : lVar;
            }

            @Override // m04.b.c
            public int getStart() {
                return this.start_;
            }

            @Override // m04.b.c
            public boolean hasEnd() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // m04.b.c
            public boolean hasOptions() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // m04.b.c
            public boolean hasStart() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new C0517b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001င\u0000\u0002င\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "start_", "end_", "options_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<C0517b> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (C0517b.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            public static a newBuilder(C0517b c0517b) {
                return DEFAULT_INSTANCE.o(c0517b);
            }

            public static C0517b parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (C0517b) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static C0517b parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (C0517b) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static C0517b parseFrom(ui1 ui1Var) throws j18 {
                return (C0517b) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static C0517b parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (C0517b) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static C0517b parseFrom(byte[] bArr) throws j18 {
                return (C0517b) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static C0517b parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (C0517b) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static C0517b parseFrom(InputStream inputStream) throws IOException {
                return (C0517b) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static C0517b parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (C0517b) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static C0517b parseFrom(o42 o42Var) throws IOException {
                return (C0517b) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static C0517b parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (C0517b) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface c extends nca {
            int getEnd();

            l getOptions();

            int getStart();

            boolean hasEnd();

            boolean hasOptions();

            boolean hasStart();
        }

        public static final class d extends nq6<d, a> implements e {
            private static final d DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            private static volatile y0c<d> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private int start_;

            public static final class a extends nq6.b<d, a> implements e {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEnd() {
                    e();
                    ((d) this.b).clearEnd();
                    return this;
                }

                public a clearStart() {
                    e();
                    ((d) this.b).clearStart();
                    return this;
                }

                @Override // m04.b.e
                public int getEnd() {
                    return ((d) this.b).getEnd();
                }

                @Override // m04.b.e
                public int getStart() {
                    return ((d) this.b).getStart();
                }

                @Override // m04.b.e
                public boolean hasEnd() {
                    return ((d) this.b).hasEnd();
                }

                @Override // m04.b.e
                public boolean hasStart() {
                    return ((d) this.b).hasStart();
                }

                public a setEnd(int i) {
                    e();
                    ((d) this.b).setEnd(i);
                    return this;
                }

                public a setStart(int i) {
                    e();
                    ((d) this.b).setStart(i);
                    return this;
                }

                private a() {
                    super(d.DEFAULT_INSTANCE);
                }
            }

            static {
                d dVar = new d();
                DEFAULT_INSTANCE = dVar;
                nq6.h0(d.class, dVar);
            }

            private d() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnd() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearStart() {
                this.bitField0_ &= -2;
                this.start_ = 0;
            }

            public static d getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static d parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (d) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static d parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<d> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnd(int i) {
                this.bitField0_ |= 2;
                this.end_ = i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setStart(int i) {
                this.bitField0_ |= 1;
                this.start_ = i;
            }

            @Override // m04.b.e
            public int getEnd() {
                return this.end_;
            }

            @Override // m04.b.e
            public int getStart() {
                return this.start_;
            }

            @Override // m04.b.e
            public boolean hasEnd() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // m04.b.e
            public boolean hasStart() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new d();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "start_", "end_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<d> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (d.class) {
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

            public static a newBuilder(d dVar) {
                return DEFAULT_INSTANCE.o(dVar);
            }

            public static d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static d parseFrom(ui1 ui1Var) throws j18 {
                return (d) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static d parseFrom(byte[] bArr) throws j18 {
                return (d) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static d parseFrom(InputStream inputStream) throws IOException {
                return (d) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static d parseFrom(o42 o42Var) throws IOException {
                return (d) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface e extends nca {
            int getEnd();

            int getStart();

            boolean hasEnd();

            boolean hasStart();
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            nq6.h0(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEnumType(Iterable<? extends d> iterable) {
            ensureEnumTypeIsMutable();
            e3.b(iterable, this.enumType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExtension(Iterable<? extends n> iterable) {
            ensureExtensionIsMutable();
            e3.b(iterable, this.extension_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExtensionRange(Iterable<? extends C0517b> iterable) {
            ensureExtensionRangeIsMutable();
            e3.b(iterable, this.extensionRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllField(Iterable<? extends n> iterable) {
            ensureFieldIsMutable();
            e3.b(iterable, this.field_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllNestedType(Iterable<? extends b> iterable) {
            ensureNestedTypeIsMutable();
            e3.b(iterable, this.nestedType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllOneofDecl(Iterable<? extends f0> iterable) {
            ensureOneofDeclIsMutable();
            e3.b(iterable, this.oneofDecl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedName(Iterable<String> iterable) {
            ensureReservedNameIsMutable();
            e3.b(iterable, this.reservedName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedRange(Iterable<? extends d> iterable) {
            ensureReservedRangeIsMutable();
            e3.b(iterable, this.reservedRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(d dVar) {
            dVar.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(n nVar) {
            nVar.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtensionRange(C0517b c0517b) {
            c0517b.getClass();
            ensureExtensionRangeIsMutable();
            this.extensionRange_.add(c0517b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addField(n nVar) {
            nVar.getClass();
            ensureFieldIsMutable();
            this.field_.add(nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addNestedType(b bVar) {
            bVar.getClass();
            ensureNestedTypeIsMutable();
            this.nestedType_.add(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOneofDecl(f0 f0Var) {
            f0Var.getClass();
            ensureOneofDeclIsMutable();
            this.oneofDecl_.add(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedName(String str) {
            str.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedNameBytes(ui1 ui1Var) {
            ensureReservedNameIsMutable();
            this.reservedName_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(d dVar) {
            dVar.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnumType() {
            this.enumType_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtension() {
            this.extension_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtensionRange() {
            this.extensionRange_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearField() {
            this.field_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNestedType() {
            this.nestedType_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOneofDecl() {
            this.oneofDecl_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedName() {
            this.reservedName_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedRange() {
            this.reservedRange_ = nq6.x();
        }

        private void ensureEnumTypeIsMutable() {
            cx7.k<d> kVar = this.enumType_;
            if (kVar.isModifiable()) {
                return;
            }
            this.enumType_ = nq6.P(kVar);
        }

        private void ensureExtensionIsMutable() {
            cx7.k<n> kVar = this.extension_;
            if (kVar.isModifiable()) {
                return;
            }
            this.extension_ = nq6.P(kVar);
        }

        private void ensureExtensionRangeIsMutable() {
            cx7.k<C0517b> kVar = this.extensionRange_;
            if (kVar.isModifiable()) {
                return;
            }
            this.extensionRange_ = nq6.P(kVar);
        }

        private void ensureFieldIsMutable() {
            cx7.k<n> kVar = this.field_;
            if (kVar.isModifiable()) {
                return;
            }
            this.field_ = nq6.P(kVar);
        }

        private void ensureNestedTypeIsMutable() {
            cx7.k<b> kVar = this.nestedType_;
            if (kVar.isModifiable()) {
                return;
            }
            this.nestedType_ = nq6.P(kVar);
        }

        private void ensureOneofDeclIsMutable() {
            cx7.k<f0> kVar = this.oneofDecl_;
            if (kVar.isModifiable()) {
                return;
            }
            this.oneofDecl_ = nq6.P(kVar);
        }

        private void ensureReservedNameIsMutable() {
            cx7.k<String> kVar = this.reservedName_;
            if (kVar.isModifiable()) {
                return;
            }
            this.reservedName_ = nq6.P(kVar);
        }

        private void ensureReservedRangeIsMutable() {
            cx7.k<d> kVar = this.reservedRange_;
            if (kVar.isModifiable()) {
                return;
            }
            this.reservedRange_ = nq6.P(kVar);
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(z zVar) {
            zVar.getClass();
            z zVar2 = this.options_;
            if (zVar2 == null || zVar2 == z.getDefaultInstance()) {
                this.options_ = zVar;
            } else {
                this.options_ = ((z.a) z.newBuilder(this.options_).mergeFrom(zVar)).buildPartial();
            }
            this.bitField0_ |= 2;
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
        public void removeEnumType(int i) {
            ensureEnumTypeIsMutable();
            this.enumType_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeExtension(int i) {
            ensureExtensionIsMutable();
            this.extension_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeExtensionRange(int i) {
            ensureExtensionRangeIsMutable();
            this.extensionRange_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeField(int i) {
            ensureFieldIsMutable();
            this.field_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeNestedType(int i) {
            ensureNestedTypeIsMutable();
            this.nestedType_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeOneofDecl(int i) {
            ensureOneofDeclIsMutable();
            this.oneofDecl_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeReservedRange(int i) {
            ensureReservedRangeIsMutable();
            this.reservedRange_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnumType(int i, d dVar) {
            dVar.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.set(i, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtension(int i, n nVar) {
            nVar.getClass();
            ensureExtensionIsMutable();
            this.extension_.set(i, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtensionRange(int i, C0517b c0517b) {
            c0517b.getClass();
            ensureExtensionRangeIsMutable();
            this.extensionRange_.set(i, c0517b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setField(int i, n nVar) {
            nVar.getClass();
            ensureFieldIsMutable();
            this.field_.set(i, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNestedType(int i, b bVar) {
            bVar.getClass();
            ensureNestedTypeIsMutable();
            this.nestedType_.set(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOneofDecl(int i, f0 f0Var) {
            f0Var.getClass();
            ensureOneofDeclIsMutable();
            this.oneofDecl_.set(i, f0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(z zVar) {
            zVar.getClass();
            this.options_ = zVar;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedName(int i, String str) {
            str.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedRange(int i, d dVar) {
            dVar.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.set(i, dVar);
        }

        @Override // m04.c
        public d getEnumType(int i) {
            return this.enumType_.get(i);
        }

        @Override // m04.c
        public int getEnumTypeCount() {
            return this.enumType_.size();
        }

        @Override // m04.c
        public List<d> getEnumTypeList() {
            return this.enumType_;
        }

        public e getEnumTypeOrBuilder(int i) {
            return this.enumType_.get(i);
        }

        public List<? extends e> getEnumTypeOrBuilderList() {
            return this.enumType_;
        }

        @Override // m04.c
        public n getExtension(int i) {
            return this.extension_.get(i);
        }

        @Override // m04.c
        public int getExtensionCount() {
            return this.extension_.size();
        }

        @Override // m04.c
        public List<n> getExtensionList() {
            return this.extension_;
        }

        public o getExtensionOrBuilder(int i) {
            return this.extension_.get(i);
        }

        public List<? extends o> getExtensionOrBuilderList() {
            return this.extension_;
        }

        @Override // m04.c
        public C0517b getExtensionRange(int i) {
            return this.extensionRange_.get(i);
        }

        @Override // m04.c
        public int getExtensionRangeCount() {
            return this.extensionRange_.size();
        }

        @Override // m04.c
        public List<C0517b> getExtensionRangeList() {
            return this.extensionRange_;
        }

        public c getExtensionRangeOrBuilder(int i) {
            return this.extensionRange_.get(i);
        }

        public List<? extends c> getExtensionRangeOrBuilderList() {
            return this.extensionRange_;
        }

        @Override // m04.c
        public n getField(int i) {
            return this.field_.get(i);
        }

        @Override // m04.c
        public int getFieldCount() {
            return this.field_.size();
        }

        @Override // m04.c
        public List<n> getFieldList() {
            return this.field_;
        }

        public o getFieldOrBuilder(int i) {
            return this.field_.get(i);
        }

        public List<? extends o> getFieldOrBuilderList() {
            return this.field_;
        }

        @Override // m04.c
        public String getName() {
            return this.name_;
        }

        @Override // m04.c
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.c
        public b getNestedType(int i) {
            return this.nestedType_.get(i);
        }

        @Override // m04.c
        public int getNestedTypeCount() {
            return this.nestedType_.size();
        }

        @Override // m04.c
        public List<b> getNestedTypeList() {
            return this.nestedType_;
        }

        public c getNestedTypeOrBuilder(int i) {
            return this.nestedType_.get(i);
        }

        public List<? extends c> getNestedTypeOrBuilderList() {
            return this.nestedType_;
        }

        @Override // m04.c
        public f0 getOneofDecl(int i) {
            return this.oneofDecl_.get(i);
        }

        @Override // m04.c
        public int getOneofDeclCount() {
            return this.oneofDecl_.size();
        }

        @Override // m04.c
        public List<f0> getOneofDeclList() {
            return this.oneofDecl_;
        }

        public g0 getOneofDeclOrBuilder(int i) {
            return this.oneofDecl_.get(i);
        }

        public List<? extends g0> getOneofDeclOrBuilderList() {
            return this.oneofDecl_;
        }

        @Override // m04.c
        public z getOptions() {
            z zVar = this.options_;
            return zVar == null ? z.getDefaultInstance() : zVar;
        }

        @Override // m04.c
        public String getReservedName(int i) {
            return this.reservedName_.get(i);
        }

        @Override // m04.c
        public ui1 getReservedNameBytes(int i) {
            return ui1.copyFromUtf8(this.reservedName_.get(i));
        }

        @Override // m04.c
        public int getReservedNameCount() {
            return this.reservedName_.size();
        }

        @Override // m04.c
        public List<String> getReservedNameList() {
            return this.reservedName_;
        }

        @Override // m04.c
        public d getReservedRange(int i) {
            return this.reservedRange_.get(i);
        }

        @Override // m04.c
        public int getReservedRangeCount() {
            return this.reservedRange_.size();
        }

        @Override // m04.c
        public List<d> getReservedRangeList() {
            return this.reservedRange_;
        }

        public e getReservedRangeOrBuilder(int i) {
            return this.reservedRange_.get(i);
        }

        public List<? extends e> getReservedRangeOrBuilderList() {
            return this.reservedRange_;
        }

        @Override // m04.c
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.c
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\n\u0000\u0001\u0001\n\n\u0000\b\u0007\u0001ဈ\u0000\u0002Л\u0003Л\u0004Л\u0005Л\u0006Л\u0007ᐉ\u0001\bЛ\t\u001b\n\u001a", new Object[]{"bitField0_", "name_", "field_", n.class, "nestedType_", b.class, "enumType_", d.class, "extensionRange_", C0517b.class, "extension_", n.class, "options_", "oneofDecl_", f0.class, "reservedRange_", d.class, "reservedName_"});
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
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

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(int i, d dVar) {
            dVar.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(i, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(int i, n nVar) {
            nVar.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(i, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtensionRange(int i, C0517b c0517b) {
            c0517b.getClass();
            ensureExtensionRangeIsMutable();
            this.extensionRange_.add(i, c0517b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addField(int i, n nVar) {
            nVar.getClass();
            ensureFieldIsMutable();
            this.field_.add(i, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addNestedType(int i, b bVar) {
            bVar.getClass();
            ensureNestedTypeIsMutable();
            this.nestedType_.add(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOneofDecl(int i, f0 f0Var) {
            f0Var.getClass();
            ensureOneofDeclIsMutable();
            this.oneofDecl_.add(i, f0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(int i, d dVar) {
            dVar.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(i, dVar);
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

    public static final class b0 extends nq6<b0, a> implements c0 {
        public static final int CLIENT_STREAMING_FIELD_NUMBER = 5;
        private static final b0 DEFAULT_INSTANCE;
        public static final int INPUT_TYPE_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 4;
        public static final int OUTPUT_TYPE_FIELD_NUMBER = 3;
        private static volatile y0c<b0> PARSER = null;
        public static final int SERVER_STREAMING_FIELD_NUMBER = 6;
        private int bitField0_;
        private boolean clientStreaming_;
        private d0 options_;
        private boolean serverStreaming_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private String inputType_ = "";
        private String outputType_ = "";

        public static final class a extends nq6.b<b0, a> implements c0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearClientStreaming() {
                e();
                ((b0) this.b).clearClientStreaming();
                return this;
            }

            public a clearInputType() {
                e();
                ((b0) this.b).clearInputType();
                return this;
            }

            public a clearName() {
                e();
                ((b0) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((b0) this.b).clearOptions();
                return this;
            }

            public a clearOutputType() {
                e();
                ((b0) this.b).clearOutputType();
                return this;
            }

            public a clearServerStreaming() {
                e();
                ((b0) this.b).clearServerStreaming();
                return this;
            }

            @Override // m04.c0
            public boolean getClientStreaming() {
                return ((b0) this.b).getClientStreaming();
            }

            @Override // m04.c0
            public String getInputType() {
                return ((b0) this.b).getInputType();
            }

            @Override // m04.c0
            public ui1 getInputTypeBytes() {
                return ((b0) this.b).getInputTypeBytes();
            }

            @Override // m04.c0
            public String getName() {
                return ((b0) this.b).getName();
            }

            @Override // m04.c0
            public ui1 getNameBytes() {
                return ((b0) this.b).getNameBytes();
            }

            @Override // m04.c0
            public d0 getOptions() {
                return ((b0) this.b).getOptions();
            }

            @Override // m04.c0
            public String getOutputType() {
                return ((b0) this.b).getOutputType();
            }

            @Override // m04.c0
            public ui1 getOutputTypeBytes() {
                return ((b0) this.b).getOutputTypeBytes();
            }

            @Override // m04.c0
            public boolean getServerStreaming() {
                return ((b0) this.b).getServerStreaming();
            }

            @Override // m04.c0
            public boolean hasClientStreaming() {
                return ((b0) this.b).hasClientStreaming();
            }

            @Override // m04.c0
            public boolean hasInputType() {
                return ((b0) this.b).hasInputType();
            }

            @Override // m04.c0
            public boolean hasName() {
                return ((b0) this.b).hasName();
            }

            @Override // m04.c0
            public boolean hasOptions() {
                return ((b0) this.b).hasOptions();
            }

            @Override // m04.c0
            public boolean hasOutputType() {
                return ((b0) this.b).hasOutputType();
            }

            @Override // m04.c0
            public boolean hasServerStreaming() {
                return ((b0) this.b).hasServerStreaming();
            }

            public a mergeOptions(d0 d0Var) {
                e();
                ((b0) this.b).mergeOptions(d0Var);
                return this;
            }

            public a setClientStreaming(boolean z) {
                e();
                ((b0) this.b).setClientStreaming(z);
                return this;
            }

            public a setInputType(String str) {
                e();
                ((b0) this.b).setInputType(str);
                return this;
            }

            public a setInputTypeBytes(ui1 ui1Var) {
                e();
                ((b0) this.b).setInputTypeBytes(ui1Var);
                return this;
            }

            public a setName(String str) {
                e();
                ((b0) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((b0) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setOptions(d0 d0Var) {
                e();
                ((b0) this.b).setOptions(d0Var);
                return this;
            }

            public a setOutputType(String str) {
                e();
                ((b0) this.b).setOutputType(str);
                return this;
            }

            public a setOutputTypeBytes(ui1 ui1Var) {
                e();
                ((b0) this.b).setOutputTypeBytes(ui1Var);
                return this;
            }

            public a setServerStreaming(boolean z) {
                e();
                ((b0) this.b).setServerStreaming(z);
                return this;
            }

            private a() {
                super(b0.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(d0.a aVar) {
                e();
                ((b0) this.b).setOptions((d0) aVar.build());
                return this;
            }
        }

        static {
            b0 b0Var = new b0();
            DEFAULT_INSTANCE = b0Var;
            nq6.h0(b0.class, b0Var);
        }

        private b0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientStreaming() {
            this.bitField0_ &= -17;
            this.clientStreaming_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInputType() {
            this.bitField0_ &= -3;
            this.inputType_ = getDefaultInstance().getInputType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutputType() {
            this.bitField0_ &= -5;
            this.outputType_ = getDefaultInstance().getOutputType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearServerStreaming() {
            this.bitField0_ &= -33;
            this.serverStreaming_ = false;
        }

        public static b0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(d0 d0Var) {
            d0Var.getClass();
            d0 d0Var2 = this.options_;
            if (d0Var2 == null || d0Var2 == d0.getDefaultInstance()) {
                this.options_ = d0Var;
            } else {
                this.options_ = ((d0.a) d0.newBuilder(this.options_).mergeFrom(d0Var)).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static b0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (b0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static b0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (b0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<b0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientStreaming(boolean z) {
            this.bitField0_ |= 16;
            this.clientStreaming_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputType(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.inputType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputTypeBytes(ui1 ui1Var) {
            this.inputType_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(d0 d0Var) {
            d0Var.getClass();
            this.options_ = d0Var;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputType(String str) {
            str.getClass();
            this.bitField0_ |= 4;
            this.outputType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputTypeBytes(ui1 ui1Var) {
            this.outputType_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setServerStreaming(boolean z) {
            this.bitField0_ |= 32;
            this.serverStreaming_ = z;
        }

        @Override // m04.c0
        public boolean getClientStreaming() {
            return this.clientStreaming_;
        }

        @Override // m04.c0
        public String getInputType() {
            return this.inputType_;
        }

        @Override // m04.c0
        public ui1 getInputTypeBytes() {
            return ui1.copyFromUtf8(this.inputType_);
        }

        @Override // m04.c0
        public String getName() {
            return this.name_;
        }

        @Override // m04.c0
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.c0
        public d0 getOptions() {
            d0 d0Var = this.options_;
            return d0Var == null ? d0.getDefaultInstance() : d0Var;
        }

        @Override // m04.c0
        public String getOutputType() {
            return this.outputType_;
        }

        @Override // m04.c0
        public ui1 getOutputTypeBytes() {
            return ui1.copyFromUtf8(this.outputType_);
        }

        @Override // m04.c0
        public boolean getServerStreaming() {
            return this.serverStreaming_;
        }

        @Override // m04.c0
        public boolean hasClientStreaming() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // m04.c0
        public boolean hasInputType() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // m04.c0
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.c0
        public boolean hasOptions() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // m04.c0
        public boolean hasOutputType() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // m04.c0
        public boolean hasServerStreaming() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new b0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ᐉ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"bitField0_", "name_", "inputType_", "outputType_", "options_", "clientStreaming_", "serverStreaming_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<b0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (b0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(b0 b0Var) {
            return DEFAULT_INSTANCE.o(b0Var);
        }

        public static b0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (b0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static b0 parseFrom(ui1 ui1Var) throws j18 {
            return (b0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static b0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (b0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static b0 parseFrom(byte[] bArr) throws j18 {
            return (b0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static b0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (b0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static b0 parseFrom(InputStream inputStream) throws IOException {
            return (b0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static b0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b0 parseFrom(o42 o42Var) throws IOException {
            return (b0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static b0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (b0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface c extends nca {
        d getEnumType(int i);

        int getEnumTypeCount();

        List<d> getEnumTypeList();

        n getExtension(int i);

        int getExtensionCount();

        List<n> getExtensionList();

        b.C0517b getExtensionRange(int i);

        int getExtensionRangeCount();

        List<b.C0517b> getExtensionRangeList();

        n getField(int i);

        int getFieldCount();

        List<n> getFieldList();

        String getName();

        ui1 getNameBytes();

        b getNestedType(int i);

        int getNestedTypeCount();

        List<b> getNestedTypeList();

        f0 getOneofDecl(int i);

        int getOneofDeclCount();

        List<f0> getOneofDeclList();

        z getOptions();

        String getReservedName(int i);

        ui1 getReservedNameBytes(int i);

        int getReservedNameCount();

        List<String> getReservedNameList();

        b.d getReservedRange(int i);

        int getReservedRangeCount();

        List<b.d> getReservedRangeList();

        boolean hasName();

        boolean hasOptions();
    }

    public interface c0 extends nca {
        boolean getClientStreaming();

        String getInputType();

        ui1 getInputTypeBytes();

        String getName();

        ui1 getNameBytes();

        d0 getOptions();

        String getOutputType();

        ui1 getOutputTypeBytes();

        boolean getServerStreaming();

        boolean hasClientStreaming();

        boolean hasInputType();

        boolean hasName();

        boolean hasOptions();

        boolean hasOutputType();

        boolean hasServerStreaming();
    }

    public static final class d extends nq6<d, a> implements e {
        private static final d DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile y0c<d> PARSER = null;
        public static final int RESERVED_NAME_FIELD_NUMBER = 5;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 4;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int bitField0_;
        private f options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private cx7.k<h> value_ = nq6.x();
        private cx7.k<b> reservedRange_ = nq6.x();
        private cx7.k<String> reservedName_ = nq6.x();

        public static final class a extends nq6.b<d, a> implements e {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllReservedName(Iterable<String> iterable) {
                e();
                ((d) this.b).addAllReservedName(iterable);
                return this;
            }

            public a addAllReservedRange(Iterable<? extends b> iterable) {
                e();
                ((d) this.b).addAllReservedRange(iterable);
                return this;
            }

            public a addAllValue(Iterable<? extends h> iterable) {
                e();
                ((d) this.b).addAllValue(iterable);
                return this;
            }

            public a addReservedName(String str) {
                e();
                ((d) this.b).addReservedName(str);
                return this;
            }

            public a addReservedNameBytes(ui1 ui1Var) {
                e();
                ((d) this.b).addReservedNameBytes(ui1Var);
                return this;
            }

            public a addReservedRange(b bVar) {
                e();
                ((d) this.b).addReservedRange(bVar);
                return this;
            }

            public a addValue(h hVar) {
                e();
                ((d) this.b).addValue(hVar);
                return this;
            }

            public a clearName() {
                e();
                ((d) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((d) this.b).clearOptions();
                return this;
            }

            public a clearReservedName() {
                e();
                ((d) this.b).clearReservedName();
                return this;
            }

            public a clearReservedRange() {
                e();
                ((d) this.b).clearReservedRange();
                return this;
            }

            public a clearValue() {
                e();
                ((d) this.b).clearValue();
                return this;
            }

            @Override // m04.e
            public String getName() {
                return ((d) this.b).getName();
            }

            @Override // m04.e
            public ui1 getNameBytes() {
                return ((d) this.b).getNameBytes();
            }

            @Override // m04.e
            public f getOptions() {
                return ((d) this.b).getOptions();
            }

            @Override // m04.e
            public String getReservedName(int i) {
                return ((d) this.b).getReservedName(i);
            }

            @Override // m04.e
            public ui1 getReservedNameBytes(int i) {
                return ((d) this.b).getReservedNameBytes(i);
            }

            @Override // m04.e
            public int getReservedNameCount() {
                return ((d) this.b).getReservedNameCount();
            }

            @Override // m04.e
            public List<String> getReservedNameList() {
                return Collections.unmodifiableList(((d) this.b).getReservedNameList());
            }

            @Override // m04.e
            public b getReservedRange(int i) {
                return ((d) this.b).getReservedRange(i);
            }

            @Override // m04.e
            public int getReservedRangeCount() {
                return ((d) this.b).getReservedRangeCount();
            }

            @Override // m04.e
            public List<b> getReservedRangeList() {
                return Collections.unmodifiableList(((d) this.b).getReservedRangeList());
            }

            @Override // m04.e
            public h getValue(int i) {
                return ((d) this.b).getValue(i);
            }

            @Override // m04.e
            public int getValueCount() {
                return ((d) this.b).getValueCount();
            }

            @Override // m04.e
            public List<h> getValueList() {
                return Collections.unmodifiableList(((d) this.b).getValueList());
            }

            @Override // m04.e
            public boolean hasName() {
                return ((d) this.b).hasName();
            }

            @Override // m04.e
            public boolean hasOptions() {
                return ((d) this.b).hasOptions();
            }

            public a mergeOptions(f fVar) {
                e();
                ((d) this.b).mergeOptions(fVar);
                return this;
            }

            public a removeReservedRange(int i) {
                e();
                ((d) this.b).removeReservedRange(i);
                return this;
            }

            public a removeValue(int i) {
                e();
                ((d) this.b).removeValue(i);
                return this;
            }

            public a setName(String str) {
                e();
                ((d) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((d) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setOptions(f fVar) {
                e();
                ((d) this.b).setOptions(fVar);
                return this;
            }

            public a setReservedName(int i, String str) {
                e();
                ((d) this.b).setReservedName(i, str);
                return this;
            }

            public a setReservedRange(int i, b bVar) {
                e();
                ((d) this.b).setReservedRange(i, bVar);
                return this;
            }

            public a setValue(int i, h hVar) {
                e();
                ((d) this.b).setValue(i, hVar);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }

            public a addReservedRange(int i, b bVar) {
                e();
                ((d) this.b).addReservedRange(i, bVar);
                return this;
            }

            public a addValue(int i, h hVar) {
                e();
                ((d) this.b).addValue(i, hVar);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(f.a aVar) {
                e();
                ((d) this.b).setOptions((f) aVar.build());
                return this;
            }

            public a setReservedRange(int i, b.a aVar) {
                e();
                ((d) this.b).setReservedRange(i, aVar.build());
                return this;
            }

            public a setValue(int i, h.a aVar) {
                e();
                ((d) this.b).setValue(i, aVar.build());
                return this;
            }

            public a addReservedRange(b.a aVar) {
                e();
                ((d) this.b).addReservedRange(aVar.build());
                return this;
            }

            public a addValue(h.a aVar) {
                e();
                ((d) this.b).addValue(aVar.build());
                return this;
            }

            public a addReservedRange(int i, b.a aVar) {
                e();
                ((d) this.b).addReservedRange(i, aVar.build());
                return this;
            }

            public a addValue(int i, h.a aVar) {
                e();
                ((d) this.b).addValue(i, aVar.build());
                return this;
            }
        }

        public static final class b extends nq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            private static volatile y0c<b> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private int start_;

            public static final class a extends nq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEnd() {
                    e();
                    ((b) this.b).clearEnd();
                    return this;
                }

                public a clearStart() {
                    e();
                    ((b) this.b).clearStart();
                    return this;
                }

                @Override // m04.d.c
                public int getEnd() {
                    return ((b) this.b).getEnd();
                }

                @Override // m04.d.c
                public int getStart() {
                    return ((b) this.b).getStart();
                }

                @Override // m04.d.c
                public boolean hasEnd() {
                    return ((b) this.b).hasEnd();
                }

                @Override // m04.d.c
                public boolean hasStart() {
                    return ((b) this.b).hasStart();
                }

                public a setEnd(int i) {
                    e();
                    ((b) this.b).setEnd(i);
                    return this;
                }

                public a setStart(int i) {
                    e();
                    ((b) this.b).setStart(i);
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
            public void clearEnd() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearStart() {
                this.bitField0_ &= -2;
                this.start_ = 0;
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
            public void setEnd(int i) {
                this.bitField0_ |= 2;
                this.end_ = i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setStart(int i) {
                this.bitField0_ |= 1;
                this.start_ = i;
            }

            @Override // m04.d.c
            public int getEnd() {
                return this.end_;
            }

            @Override // m04.d.c
            public int getStart() {
                return this.start_;
            }

            @Override // m04.d.c
            public boolean hasEnd() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // m04.d.c
            public boolean hasStart() {
                return (this.bitField0_ & 1) != 0;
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
                        return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "start_", "end_"});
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
            int getEnd();

            int getStart();

            boolean hasEnd();

            boolean hasStart();
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            nq6.h0(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedName(Iterable<String> iterable) {
            ensureReservedNameIsMutable();
            e3.b(iterable, this.reservedName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedRange(Iterable<? extends b> iterable) {
            ensureReservedRangeIsMutable();
            e3.b(iterable, this.reservedRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllValue(Iterable<? extends h> iterable) {
            ensureValueIsMutable();
            e3.b(iterable, this.value_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedName(String str) {
            str.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedNameBytes(ui1 ui1Var) {
            ensureReservedNameIsMutable();
            this.reservedName_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(b bVar) {
            bVar.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(h hVar) {
            hVar.getClass();
            ensureValueIsMutable();
            this.value_.add(hVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedName() {
            this.reservedName_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedRange() {
            this.reservedRange_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = nq6.x();
        }

        private void ensureReservedNameIsMutable() {
            cx7.k<String> kVar = this.reservedName_;
            if (kVar.isModifiable()) {
                return;
            }
            this.reservedName_ = nq6.P(kVar);
        }

        private void ensureReservedRangeIsMutable() {
            cx7.k<b> kVar = this.reservedRange_;
            if (kVar.isModifiable()) {
                return;
            }
            this.reservedRange_ = nq6.P(kVar);
        }

        private void ensureValueIsMutable() {
            cx7.k<h> kVar = this.value_;
            if (kVar.isModifiable()) {
                return;
            }
            this.value_ = nq6.P(kVar);
        }

        public static d getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(f fVar) {
            fVar.getClass();
            f fVar2 = this.options_;
            if (fVar2 == null || fVar2 == f.getDefaultInstance()) {
                this.options_ = fVar;
            } else {
                this.options_ = ((f.a) f.newBuilder(this.options_).mergeFrom(fVar)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static d parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (d) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<d> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeReservedRange(int i) {
            ensureReservedRangeIsMutable();
            this.reservedRange_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeValue(int i) {
            ensureValueIsMutable();
            this.value_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(f fVar) {
            fVar.getClass();
            this.options_ = fVar;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedName(int i, String str) {
            str.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedRange(int i, b bVar) {
            bVar.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.set(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(int i, h hVar) {
            hVar.getClass();
            ensureValueIsMutable();
            this.value_.set(i, hVar);
        }

        @Override // m04.e
        public String getName() {
            return this.name_;
        }

        @Override // m04.e
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.e
        public f getOptions() {
            f fVar = this.options_;
            return fVar == null ? f.getDefaultInstance() : fVar;
        }

        @Override // m04.e
        public String getReservedName(int i) {
            return this.reservedName_.get(i);
        }

        @Override // m04.e
        public ui1 getReservedNameBytes(int i) {
            return ui1.copyFromUtf8(this.reservedName_.get(i));
        }

        @Override // m04.e
        public int getReservedNameCount() {
            return this.reservedName_.size();
        }

        @Override // m04.e
        public List<String> getReservedNameList() {
            return this.reservedName_;
        }

        @Override // m04.e
        public b getReservedRange(int i) {
            return this.reservedRange_.get(i);
        }

        @Override // m04.e
        public int getReservedRangeCount() {
            return this.reservedRange_.size();
        }

        @Override // m04.e
        public List<b> getReservedRangeList() {
            return this.reservedRange_;
        }

        public c getReservedRangeOrBuilder(int i) {
            return this.reservedRange_.get(i);
        }

        public List<? extends c> getReservedRangeOrBuilderList() {
            return this.reservedRange_;
        }

        @Override // m04.e
        public h getValue(int i) {
            return this.value_.get(i);
        }

        @Override // m04.e
        public int getValueCount() {
            return this.value_.size();
        }

        @Override // m04.e
        public List<h> getValueList() {
            return this.value_;
        }

        public i getValueOrBuilder(int i) {
            return this.value_.get(i);
        }

        public List<? extends i> getValueOrBuilderList() {
            return this.value_;
        }

        @Override // m04.e
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.e
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001\u0004\u001b\u0005\u001a", new Object[]{"bitField0_", "name_", "value_", h.class, "options_", "reservedRange_", b.class, "reservedName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<d> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (d.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(d dVar) {
            return DEFAULT_INSTANCE.o(dVar);
        }

        public static d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static d parseFrom(ui1 ui1Var) throws j18 {
            return (d) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(int i, b bVar) {
            bVar.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(int i, h hVar) {
            hVar.getClass();
            ensureValueIsMutable();
            this.value_.add(i, hVar);
        }

        public static d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static d parseFrom(byte[] bArr) throws j18 {
            return (d) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static d parseFrom(InputStream inputStream) throws IOException {
            return (d) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d parseFrom(o42 o42Var) throws IOException {
            return (d) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public static final class d0 extends nq6.e<d0, a> implements e0 {
        private static final d0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        public static final int IDEMPOTENCY_LEVEL_FIELD_NUMBER = 34;
        private static volatile y0c<d0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private int idempotencyLevel_;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<d0, a> implements e0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((d0) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((d0) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearDeprecated() {
                e();
                ((d0) this.b).clearDeprecated();
                return this;
            }

            public a clearIdempotencyLevel() {
                e();
                ((d0) this.b).clearIdempotencyLevel();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((d0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.e0
            public boolean getDeprecated() {
                return ((d0) this.b).getDeprecated();
            }

            @Override // m04.e0
            public b getIdempotencyLevel() {
                return ((d0) this.b).getIdempotencyLevel();
            }

            @Override // m04.e0
            public p0 getUninterpretedOption(int i) {
                return ((d0) this.b).getUninterpretedOption(i);
            }

            @Override // m04.e0
            public int getUninterpretedOptionCount() {
                return ((d0) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.e0
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((d0) this.b).getUninterpretedOptionList());
            }

            @Override // m04.e0
            public boolean hasDeprecated() {
                return ((d0) this.b).hasDeprecated();
            }

            @Override // m04.e0
            public boolean hasIdempotencyLevel() {
                return ((d0) this.b).hasIdempotencyLevel();
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((d0) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setDeprecated(boolean z) {
                e();
                ((d0) this.b).setDeprecated(z);
                return this;
            }

            public a setIdempotencyLevel(b bVar) {
                e();
                ((d0) this.b).setIdempotencyLevel(bVar);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((d0) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(d0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((d0) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((d0) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((d0) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((d0) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        public enum b implements cx7.d {
            IDEMPOTENCY_UNKNOWN(0),
            NO_SIDE_EFFECTS(1),
            IDEMPOTENT(2);

            public static final cx7.e<b> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements cx7.e<b> {
                @Override // cx7.e
                public b findValueByNumber(int i) {
                    return b.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: m04$d0$b$b, reason: collision with other inner class name */
            public static final class C0518b implements cx7.f {
                public static final cx7.f a = new C0518b();

                private C0518b() {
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
                    return IDEMPOTENCY_UNKNOWN;
                }
                if (i == 1) {
                    return NO_SIDE_EFFECTS;
                }
                if (i != 2) {
                    return null;
                }
                return IDEMPOTENT;
            }

            public static cx7.e<b> internalGetValueMap() {
                return C;
            }

            public static cx7.f internalGetVerifier() {
                return C0518b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            d0 d0Var = new d0();
            DEFAULT_INSTANCE = d0Var;
            nq6.h0(d0.class, d0Var);
        }

        private d0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -2;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIdempotencyLevel() {
            this.bitField0_ &= -3;
            this.idempotencyLevel_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static d0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static d0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (d0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static d0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (d0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<d0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean z) {
            this.bitField0_ |= 1;
            this.deprecated_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdempotencyLevel(b bVar) {
            this.idempotencyLevel_ = bVar.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.e0
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // m04.e0
        public b getIdempotencyLevel() {
            b bVarForNumber = b.forNumber(this.idempotencyLevel_);
            return bVarForNumber == null ? b.IDEMPOTENCY_UNKNOWN : bVarForNumber;
        }

        @Override // m04.e0
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.e0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.e0
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // m04.e0
        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.e0
        public boolean hasIdempotencyLevel() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new d0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001!ϧ\u0003\u0000\u0001\u0001!ဇ\u0000\"᠌\u0001ϧЛ", new Object[]{"bitField0_", "deprecated_", "idempotencyLevel_", b.internalGetVerifier(), "uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<d0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (d0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(d0 d0Var) {
            return (a) DEFAULT_INSTANCE.o(d0Var);
        }

        public static d0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (d0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static d0 parseFrom(ui1 ui1Var) throws j18 {
            return (d0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static d0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (d0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static d0 parseFrom(byte[] bArr) throws j18 {
            return (d0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static d0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (d0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static d0 parseFrom(InputStream inputStream) throws IOException {
            return (d0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static d0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d0 parseFrom(o42 o42Var) throws IOException {
            return (d0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static d0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (d0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface e extends nca {
        String getName();

        ui1 getNameBytes();

        f getOptions();

        String getReservedName(int i);

        ui1 getReservedNameBytes(int i);

        int getReservedNameCount();

        List<String> getReservedNameList();

        d.b getReservedRange(int i);

        int getReservedRangeCount();

        List<d.b> getReservedRangeList();

        h getValue(int i);

        int getValueCount();

        List<h> getValueList();

        boolean hasName();

        boolean hasOptions();
    }

    public interface e0 extends nq6.f<d0, d0.a> {
        boolean getDeprecated();

        d0.b getIdempotencyLevel();

        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();

        boolean hasDeprecated();

        boolean hasIdempotencyLevel();
    }

    public static final class f extends nq6.e<f, a> implements g {
        public static final int ALLOW_ALIAS_FIELD_NUMBER = 2;
        private static final f DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        private static volatile y0c<f> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private boolean allowAlias_;
        private int bitField0_;
        private boolean deprecated_;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<f, a> implements g {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((f) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((f) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearAllowAlias() {
                e();
                ((f) this.b).clearAllowAlias();
                return this;
            }

            public a clearDeprecated() {
                e();
                ((f) this.b).clearDeprecated();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((f) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.g
            public boolean getAllowAlias() {
                return ((f) this.b).getAllowAlias();
            }

            @Override // m04.g
            public boolean getDeprecated() {
                return ((f) this.b).getDeprecated();
            }

            @Override // m04.g
            public p0 getUninterpretedOption(int i) {
                return ((f) this.b).getUninterpretedOption(i);
            }

            @Override // m04.g
            public int getUninterpretedOptionCount() {
                return ((f) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.g
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((f) this.b).getUninterpretedOptionList());
            }

            @Override // m04.g
            public boolean hasAllowAlias() {
                return ((f) this.b).hasAllowAlias();
            }

            @Override // m04.g
            public boolean hasDeprecated() {
                return ((f) this.b).hasDeprecated();
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((f) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setAllowAlias(boolean z) {
                e();
                ((f) this.b).setAllowAlias(z);
                return this;
            }

            public a setDeprecated(boolean z) {
                e();
                ((f) this.b).setDeprecated(z);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((f) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(f.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((f) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((f) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((f) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((f) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        static {
            f fVar = new f();
            DEFAULT_INSTANCE = fVar;
            nq6.h0(f.class, fVar);
        }

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAllowAlias() {
            this.bitField0_ &= -2;
            this.allowAlias_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -3;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static f getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static f parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (f) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static f parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (f) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<f> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAllowAlias(boolean z) {
            this.bitField0_ |= 1;
            this.allowAlias_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean z) {
            this.bitField0_ |= 2;
            this.deprecated_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.g
        public boolean getAllowAlias() {
            return this.allowAlias_;
        }

        @Override // m04.g
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // m04.g
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.g
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.g
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // m04.g
        public boolean hasAllowAlias() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.g
        public boolean hasDeprecated() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0002ϧ\u0003\u0000\u0001\u0001\u0002ဇ\u0000\u0003ဇ\u0001ϧЛ", new Object[]{"bitField0_", "allowAlias_", "deprecated_", "uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<f> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (f.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(f fVar) {
            return (a) DEFAULT_INSTANCE.o(fVar);
        }

        public static f parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (f) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static f parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (f) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static f parseFrom(ui1 ui1Var) throws j18 {
            return (f) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static f parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (f) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static f parseFrom(byte[] bArr) throws j18 {
            return (f) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static f parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (f) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static f parseFrom(InputStream inputStream) throws IOException {
            return (f) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static f parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (f) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static f parseFrom(o42 o42Var) throws IOException {
            return (f) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static f parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (f) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public static final class f0 extends nq6<f0, a> implements g0 {
        private static final f0 DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 2;
        private static volatile y0c<f0> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private h0 options_;

        public static final class a extends nq6.b<f0, a> implements g0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearName() {
                e();
                ((f0) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((f0) this.b).clearOptions();
                return this;
            }

            @Override // m04.g0
            public String getName() {
                return ((f0) this.b).getName();
            }

            @Override // m04.g0
            public ui1 getNameBytes() {
                return ((f0) this.b).getNameBytes();
            }

            @Override // m04.g0
            public h0 getOptions() {
                return ((f0) this.b).getOptions();
            }

            @Override // m04.g0
            public boolean hasName() {
                return ((f0) this.b).hasName();
            }

            @Override // m04.g0
            public boolean hasOptions() {
                return ((f0) this.b).hasOptions();
            }

            public a mergeOptions(h0 h0Var) {
                e();
                ((f0) this.b).mergeOptions(h0Var);
                return this;
            }

            public a setName(String str) {
                e();
                ((f0) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((f0) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setOptions(h0 h0Var) {
                e();
                ((f0) this.b).setOptions(h0Var);
                return this;
            }

            private a() {
                super(f0.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(h0.a aVar) {
                e();
                ((f0) this.b).setOptions((h0) aVar.build());
                return this;
            }
        }

        static {
            f0 f0Var = new f0();
            DEFAULT_INSTANCE = f0Var;
            nq6.h0(f0.class, f0Var);
        }

        private f0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        public static f0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(h0 h0Var) {
            h0Var.getClass();
            h0 h0Var2 = this.options_;
            if (h0Var2 == null || h0Var2 == h0.getDefaultInstance()) {
                this.options_ = h0Var;
            } else {
                this.options_ = ((h0.a) h0.newBuilder(this.options_).mergeFrom(h0Var)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static f0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (f0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static f0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (f0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<f0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(h0 h0Var) {
            h0Var.getClass();
            this.options_ = h0Var;
            this.bitField0_ |= 2;
        }

        @Override // m04.g0
        public String getName() {
            return this.name_;
        }

        @Override // m04.g0
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.g0
        public h0 getOptions() {
            h0 h0Var = this.options_;
            return h0Var == null ? h0.getDefaultInstance() : h0Var;
        }

        @Override // m04.g0
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.g0
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new f0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001", new Object[]{"bitField0_", "name_", "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<f0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (f0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(f0 f0Var) {
            return DEFAULT_INSTANCE.o(f0Var);
        }

        public static f0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (f0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static f0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (f0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static f0 parseFrom(ui1 ui1Var) throws j18 {
            return (f0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static f0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (f0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static f0 parseFrom(byte[] bArr) throws j18 {
            return (f0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static f0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (f0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static f0 parseFrom(InputStream inputStream) throws IOException {
            return (f0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static f0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (f0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static f0 parseFrom(o42 o42Var) throws IOException {
            return (f0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static f0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (f0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface g extends nq6.f<f, f.a> {
        boolean getAllowAlias();

        boolean getDeprecated();

        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();

        boolean hasAllowAlias();

        boolean hasDeprecated();
    }

    public interface g0 extends nca {
        String getName();

        ui1 getNameBytes();

        h0 getOptions();

        boolean hasName();

        boolean hasOptions();
    }

    public static final class h extends nq6<h, a> implements i {
        private static final h DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile y0c<h> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private int number_;
        private j options_;

        public static final class a extends nq6.b<h, a> implements i {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearName() {
                e();
                ((h) this.b).clearName();
                return this;
            }

            public a clearNumber() {
                e();
                ((h) this.b).clearNumber();
                return this;
            }

            public a clearOptions() {
                e();
                ((h) this.b).clearOptions();
                return this;
            }

            @Override // m04.i
            public String getName() {
                return ((h) this.b).getName();
            }

            @Override // m04.i
            public ui1 getNameBytes() {
                return ((h) this.b).getNameBytes();
            }

            @Override // m04.i
            public int getNumber() {
                return ((h) this.b).getNumber();
            }

            @Override // m04.i
            public j getOptions() {
                return ((h) this.b).getOptions();
            }

            @Override // m04.i
            public boolean hasName() {
                return ((h) this.b).hasName();
            }

            @Override // m04.i
            public boolean hasNumber() {
                return ((h) this.b).hasNumber();
            }

            @Override // m04.i
            public boolean hasOptions() {
                return ((h) this.b).hasOptions();
            }

            public a mergeOptions(j jVar) {
                e();
                ((h) this.b).mergeOptions(jVar);
                return this;
            }

            public a setName(String str) {
                e();
                ((h) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((h) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setNumber(int i) {
                e();
                ((h) this.b).setNumber(i);
                return this;
            }

            public a setOptions(j jVar) {
                e();
                ((h) this.b).setOptions(jVar);
                return this;
            }

            private a() {
                super(h.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(j.a aVar) {
                e();
                ((h) this.b).setOptions((j) aVar.build());
                return this;
            }
        }

        static {
            h hVar = new h();
            DEFAULT_INSTANCE = hVar;
            nq6.h0(h.class, hVar);
        }

        private h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumber() {
            this.bitField0_ &= -3;
            this.number_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -5;
        }

        public static h getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(j jVar) {
            jVar.getClass();
            j jVar2 = this.options_;
            if (jVar2 == null || jVar2 == j.getDefaultInstance()) {
                this.options_ = jVar;
            } else {
                this.options_ = ((j.a) j.newBuilder(this.options_).mergeFrom(jVar)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static h parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (h) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static h parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (h) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<h> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumber(int i) {
            this.bitField0_ |= 2;
            this.number_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(j jVar) {
            jVar.getClass();
            this.options_ = jVar;
            this.bitField0_ |= 4;
        }

        @Override // m04.i
        public String getName() {
            return this.name_;
        }

        @Override // m04.i
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.i
        public int getNumber() {
            return this.number_;
        }

        @Override // m04.i
        public j getOptions() {
            j jVar = this.options_;
            return jVar == null ? j.getDefaultInstance() : jVar;
        }

        @Override // m04.i
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.i
        public boolean hasNumber() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // m04.i
        public boolean hasOptions() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new h();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002င\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "name_", "number_", "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<h> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (h.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(h hVar) {
            return DEFAULT_INSTANCE.o(hVar);
        }

        public static h parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (h) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static h parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (h) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static h parseFrom(ui1 ui1Var) throws j18 {
            return (h) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static h parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (h) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static h parseFrom(byte[] bArr) throws j18 {
            return (h) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static h parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (h) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static h parseFrom(InputStream inputStream) throws IOException {
            return (h) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static h parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (h) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static h parseFrom(o42 o42Var) throws IOException {
            return (h) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static h parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (h) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public static final class h0 extends nq6.e<h0, a> implements i0 {
        private static final h0 DEFAULT_INSTANCE;
        private static volatile y0c<h0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<h0, a> implements i0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((h0) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((h0) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((h0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.i0
            public p0 getUninterpretedOption(int i) {
                return ((h0) this.b).getUninterpretedOption(i);
            }

            @Override // m04.i0
            public int getUninterpretedOptionCount() {
                return ((h0) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.i0
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((h0) this.b).getUninterpretedOptionList());
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((h0) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((h0) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(h0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((h0) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((h0) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((h0) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((h0) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        static {
            h0 h0Var = new h0();
            DEFAULT_INSTANCE = h0Var;
            nq6.h0(h0.class, h0Var);
        }

        private h0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static h0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static h0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (h0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static h0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (h0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<h0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.i0
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.i0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.i0
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new h0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000ϧϧ\u0001\u0000\u0001\u0001ϧЛ", new Object[]{"uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<h0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (h0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(h0 h0Var) {
            return (a) DEFAULT_INSTANCE.o(h0Var);
        }

        public static h0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (h0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static h0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (h0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static h0 parseFrom(ui1 ui1Var) throws j18 {
            return (h0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static h0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (h0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static h0 parseFrom(byte[] bArr) throws j18 {
            return (h0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static h0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (h0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static h0 parseFrom(InputStream inputStream) throws IOException {
            return (h0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static h0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (h0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static h0 parseFrom(o42 o42Var) throws IOException {
            return (h0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static h0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (h0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface i extends nca {
        String getName();

        ui1 getNameBytes();

        int getNumber();

        j getOptions();

        boolean hasName();

        boolean hasNumber();

        boolean hasOptions();
    }

    public interface i0 extends nq6.f<h0, h0.a> {
        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();
    }

    public static final class j extends nq6.e<j, a> implements k {
        private static final j DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 1;
        private static volatile y0c<j> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<j, a> implements k {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((j) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((j) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearDeprecated() {
                e();
                ((j) this.b).clearDeprecated();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((j) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.k
            public boolean getDeprecated() {
                return ((j) this.b).getDeprecated();
            }

            @Override // m04.k
            public p0 getUninterpretedOption(int i) {
                return ((j) this.b).getUninterpretedOption(i);
            }

            @Override // m04.k
            public int getUninterpretedOptionCount() {
                return ((j) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.k
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((j) this.b).getUninterpretedOptionList());
            }

            @Override // m04.k
            public boolean hasDeprecated() {
                return ((j) this.b).hasDeprecated();
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((j) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setDeprecated(boolean z) {
                e();
                ((j) this.b).setDeprecated(z);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((j) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(j.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((j) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((j) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((j) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((j) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        static {
            j jVar = new j();
            DEFAULT_INSTANCE = jVar;
            nq6.h0(j.class, jVar);
        }

        private j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -2;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static j getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static j parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (j) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static j parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (j) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<j> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean z) {
            this.bitField0_ |= 1;
            this.deprecated_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.k
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // m04.k
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.k
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.k
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // m04.k
        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new j();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001ϧ\u0002\u0000\u0001\u0001\u0001ဇ\u0000ϧЛ", new Object[]{"bitField0_", "deprecated_", "uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<j> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (j.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(j jVar) {
            return (a) DEFAULT_INSTANCE.o(jVar);
        }

        public static j parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (j) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static j parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (j) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static j parseFrom(ui1 ui1Var) throws j18 {
            return (j) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static j parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (j) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static j parseFrom(byte[] bArr) throws j18 {
            return (j) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static j parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (j) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static j parseFrom(InputStream inputStream) throws IOException {
            return (j) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static j parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (j) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static j parseFrom(o42 o42Var) throws IOException {
            return (j) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static j parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (j) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public static final class j0 extends nq6<j0, a> implements k0 {
        private static final j0 DEFAULT_INSTANCE;
        public static final int METHOD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile y0c<j0> PARSER;
        private int bitField0_;
        private l0 options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private cx7.k<b0> method_ = nq6.x();

        public static final class a extends nq6.b<j0, a> implements k0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllMethod(Iterable<? extends b0> iterable) {
                e();
                ((j0) this.b).addAllMethod(iterable);
                return this;
            }

            public a addMethod(b0 b0Var) {
                e();
                ((j0) this.b).addMethod(b0Var);
                return this;
            }

            public a clearMethod() {
                e();
                ((j0) this.b).clearMethod();
                return this;
            }

            public a clearName() {
                e();
                ((j0) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((j0) this.b).clearOptions();
                return this;
            }

            @Override // m04.k0
            public b0 getMethod(int i) {
                return ((j0) this.b).getMethod(i);
            }

            @Override // m04.k0
            public int getMethodCount() {
                return ((j0) this.b).getMethodCount();
            }

            @Override // m04.k0
            public List<b0> getMethodList() {
                return Collections.unmodifiableList(((j0) this.b).getMethodList());
            }

            @Override // m04.k0
            public String getName() {
                return ((j0) this.b).getName();
            }

            @Override // m04.k0
            public ui1 getNameBytes() {
                return ((j0) this.b).getNameBytes();
            }

            @Override // m04.k0
            public l0 getOptions() {
                return ((j0) this.b).getOptions();
            }

            @Override // m04.k0
            public boolean hasName() {
                return ((j0) this.b).hasName();
            }

            @Override // m04.k0
            public boolean hasOptions() {
                return ((j0) this.b).hasOptions();
            }

            public a mergeOptions(l0 l0Var) {
                e();
                ((j0) this.b).mergeOptions(l0Var);
                return this;
            }

            public a removeMethod(int i) {
                e();
                ((j0) this.b).removeMethod(i);
                return this;
            }

            public a setMethod(int i, b0 b0Var) {
                e();
                ((j0) this.b).setMethod(i, b0Var);
                return this;
            }

            public a setName(String str) {
                e();
                ((j0) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((j0) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setOptions(l0 l0Var) {
                e();
                ((j0) this.b).setOptions(l0Var);
                return this;
            }

            private a() {
                super(j0.DEFAULT_INSTANCE);
            }

            public a addMethod(int i, b0 b0Var) {
                e();
                ((j0) this.b).addMethod(i, b0Var);
                return this;
            }

            public a setMethod(int i, b0.a aVar) {
                e();
                ((j0) this.b).setMethod(i, aVar.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(l0.a aVar) {
                e();
                ((j0) this.b).setOptions((l0) aVar.build());
                return this;
            }

            public a addMethod(b0.a aVar) {
                e();
                ((j0) this.b).addMethod(aVar.build());
                return this;
            }

            public a addMethod(int i, b0.a aVar) {
                e();
                ((j0) this.b).addMethod(i, aVar.build());
                return this;
            }
        }

        static {
            j0 j0Var = new j0();
            DEFAULT_INSTANCE = j0Var;
            nq6.h0(j0.class, j0Var);
        }

        private j0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMethod(Iterable<? extends b0> iterable) {
            ensureMethodIsMutable();
            e3.b(iterable, this.method_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMethod(b0 b0Var) {
            b0Var.getClass();
            ensureMethodIsMutable();
            this.method_.add(b0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMethod() {
            this.method_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        private void ensureMethodIsMutable() {
            cx7.k<b0> kVar = this.method_;
            if (kVar.isModifiable()) {
                return;
            }
            this.method_ = nq6.P(kVar);
        }

        public static j0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(l0 l0Var) {
            l0Var.getClass();
            l0 l0Var2 = this.options_;
            if (l0Var2 == null || l0Var2 == l0.getDefaultInstance()) {
                this.options_ = l0Var;
            } else {
                this.options_ = ((l0.a) l0.newBuilder(this.options_).mergeFrom(l0Var)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static j0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (j0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static j0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (j0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<j0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMethod(int i) {
            ensureMethodIsMutable();
            this.method_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethod(int i, b0 b0Var) {
            b0Var.getClass();
            ensureMethodIsMutable();
            this.method_.set(i, b0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(l0 l0Var) {
            l0Var.getClass();
            this.options_ = l0Var;
            this.bitField0_ |= 2;
        }

        @Override // m04.k0
        public b0 getMethod(int i) {
            return this.method_.get(i);
        }

        @Override // m04.k0
        public int getMethodCount() {
            return this.method_.size();
        }

        @Override // m04.k0
        public List<b0> getMethodList() {
            return this.method_;
        }

        public c0 getMethodOrBuilder(int i) {
            return this.method_.get(i);
        }

        public List<? extends c0> getMethodOrBuilderList() {
            return this.method_;
        }

        @Override // m04.k0
        public String getName() {
            return this.name_;
        }

        @Override // m04.k0
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.k0
        public l0 getOptions() {
            l0 l0Var = this.options_;
            return l0Var == null ? l0.getDefaultInstance() : l0Var;
        }

        @Override // m04.k0
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.k0
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new j0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001", new Object[]{"bitField0_", "name_", "method_", b0.class, "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<j0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (j0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(j0 j0Var) {
            return DEFAULT_INSTANCE.o(j0Var);
        }

        public static j0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (j0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static j0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (j0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static j0 parseFrom(ui1 ui1Var) throws j18 {
            return (j0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMethod(int i, b0 b0Var) {
            b0Var.getClass();
            ensureMethodIsMutable();
            this.method_.add(i, b0Var);
        }

        public static j0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (j0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static j0 parseFrom(byte[] bArr) throws j18 {
            return (j0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static j0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (j0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static j0 parseFrom(InputStream inputStream) throws IOException {
            return (j0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static j0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (j0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static j0 parseFrom(o42 o42Var) throws IOException {
            return (j0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static j0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (j0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface k extends nq6.f<j, j.a> {
        boolean getDeprecated();

        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();

        boolean hasDeprecated();
    }

    public interface k0 extends nca {
        b0 getMethod(int i);

        int getMethodCount();

        List<b0> getMethodList();

        String getName();

        ui1 getNameBytes();

        l0 getOptions();

        boolean hasName();

        boolean hasOptions();
    }

    public static final class l extends nq6.e<l, a> implements m {
        private static final l DEFAULT_INSTANCE;
        private static volatile y0c<l> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<l, a> implements m {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((l) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((l) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((l) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.m
            public p0 getUninterpretedOption(int i) {
                return ((l) this.b).getUninterpretedOption(i);
            }

            @Override // m04.m
            public int getUninterpretedOptionCount() {
                return ((l) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.m
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((l) this.b).getUninterpretedOptionList());
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((l) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((l) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(l.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((l) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((l) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((l) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((l) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        static {
            l lVar = new l();
            DEFAULT_INSTANCE = lVar;
            nq6.h0(l.class, lVar);
        }

        private l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static l getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static l parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (l) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static l parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (l) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<l> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.m
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.m
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.m
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new l();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000ϧϧ\u0001\u0000\u0001\u0001ϧЛ", new Object[]{"uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<l> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (l.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(l lVar) {
            return (a) DEFAULT_INSTANCE.o(lVar);
        }

        public static l parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (l) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static l parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (l) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static l parseFrom(ui1 ui1Var) throws j18 {
            return (l) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static l parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (l) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static l parseFrom(byte[] bArr) throws j18 {
            return (l) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static l parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (l) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static l parseFrom(InputStream inputStream) throws IOException {
            return (l) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static l parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (l) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static l parseFrom(o42 o42Var) throws IOException {
            return (l) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static l parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (l) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public static final class l0 extends nq6.e<l0, a> implements m0 {
        private static final l0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        private static volatile y0c<l0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<l0, a> implements m0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((l0) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((l0) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearDeprecated() {
                e();
                ((l0) this.b).clearDeprecated();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((l0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.m0
            public boolean getDeprecated() {
                return ((l0) this.b).getDeprecated();
            }

            @Override // m04.m0
            public p0 getUninterpretedOption(int i) {
                return ((l0) this.b).getUninterpretedOption(i);
            }

            @Override // m04.m0
            public int getUninterpretedOptionCount() {
                return ((l0) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.m0
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((l0) this.b).getUninterpretedOptionList());
            }

            @Override // m04.m0
            public boolean hasDeprecated() {
                return ((l0) this.b).hasDeprecated();
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((l0) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setDeprecated(boolean z) {
                e();
                ((l0) this.b).setDeprecated(z);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((l0) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(l0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((l0) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((l0) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((l0) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((l0) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        static {
            l0 l0Var = new l0();
            DEFAULT_INSTANCE = l0Var;
            nq6.h0(l0.class, l0Var);
        }

        private l0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -2;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static l0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static l0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (l0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static l0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (l0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<l0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean z) {
            this.bitField0_ |= 1;
            this.deprecated_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.m0
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // m04.m0
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.m0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.m0
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // m04.m0
        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new l0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001!ϧ\u0002\u0000\u0001\u0001!ဇ\u0000ϧЛ", new Object[]{"bitField0_", "deprecated_", "uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<l0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (l0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(l0 l0Var) {
            return (a) DEFAULT_INSTANCE.o(l0Var);
        }

        public static l0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (l0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static l0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (l0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static l0 parseFrom(ui1 ui1Var) throws j18 {
            return (l0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static l0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (l0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static l0 parseFrom(byte[] bArr) throws j18 {
            return (l0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static l0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (l0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static l0 parseFrom(InputStream inputStream) throws IOException {
            return (l0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static l0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (l0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static l0 parseFrom(o42 o42Var) throws IOException {
            return (l0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static l0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (l0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface m extends nq6.f<l, l.a> {
        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();
    }

    public interface m0 extends nq6.f<l0, l0.a> {
        boolean getDeprecated();

        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();

        boolean hasDeprecated();
    }

    public static final class n extends nq6<n, a> implements o {
        private static final n DEFAULT_INSTANCE;
        public static final int DEFAULT_VALUE_FIELD_NUMBER = 7;
        public static final int EXTENDEE_FIELD_NUMBER = 2;
        public static final int JSON_NAME_FIELD_NUMBER = 10;
        public static final int LABEL_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 3;
        public static final int ONEOF_INDEX_FIELD_NUMBER = 9;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        private static volatile y0c<n> PARSER = null;
        public static final int PROTO3_OPTIONAL_FIELD_NUMBER = 17;
        public static final int TYPE_FIELD_NUMBER = 5;
        public static final int TYPE_NAME_FIELD_NUMBER = 6;
        private int bitField0_;
        private int number_;
        private int oneofIndex_;
        private p options_;
        private boolean proto3Optional_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private int label_ = 1;
        private int type_ = 1;
        private String typeName_ = "";
        private String extendee_ = "";
        private String defaultValue_ = "";
        private String jsonName_ = "";

        public static final class a extends nq6.b<n, a> implements o {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearDefaultValue() {
                e();
                ((n) this.b).clearDefaultValue();
                return this;
            }

            public a clearExtendee() {
                e();
                ((n) this.b).clearExtendee();
                return this;
            }

            public a clearJsonName() {
                e();
                ((n) this.b).clearJsonName();
                return this;
            }

            public a clearLabel() {
                e();
                ((n) this.b).clearLabel();
                return this;
            }

            public a clearName() {
                e();
                ((n) this.b).clearName();
                return this;
            }

            public a clearNumber() {
                e();
                ((n) this.b).clearNumber();
                return this;
            }

            public a clearOneofIndex() {
                e();
                ((n) this.b).clearOneofIndex();
                return this;
            }

            public a clearOptions() {
                e();
                ((n) this.b).clearOptions();
                return this;
            }

            public a clearProto3Optional() {
                e();
                ((n) this.b).clearProto3Optional();
                return this;
            }

            public a clearType() {
                e();
                ((n) this.b).clearType();
                return this;
            }

            public a clearTypeName() {
                e();
                ((n) this.b).clearTypeName();
                return this;
            }

            @Override // m04.o
            public String getDefaultValue() {
                return ((n) this.b).getDefaultValue();
            }

            @Override // m04.o
            public ui1 getDefaultValueBytes() {
                return ((n) this.b).getDefaultValueBytes();
            }

            @Override // m04.o
            public String getExtendee() {
                return ((n) this.b).getExtendee();
            }

            @Override // m04.o
            public ui1 getExtendeeBytes() {
                return ((n) this.b).getExtendeeBytes();
            }

            @Override // m04.o
            public String getJsonName() {
                return ((n) this.b).getJsonName();
            }

            @Override // m04.o
            public ui1 getJsonNameBytes() {
                return ((n) this.b).getJsonNameBytes();
            }

            @Override // m04.o
            public b getLabel() {
                return ((n) this.b).getLabel();
            }

            @Override // m04.o
            public String getName() {
                return ((n) this.b).getName();
            }

            @Override // m04.o
            public ui1 getNameBytes() {
                return ((n) this.b).getNameBytes();
            }

            @Override // m04.o
            public int getNumber() {
                return ((n) this.b).getNumber();
            }

            @Override // m04.o
            public int getOneofIndex() {
                return ((n) this.b).getOneofIndex();
            }

            @Override // m04.o
            public p getOptions() {
                return ((n) this.b).getOptions();
            }

            @Override // m04.o
            public boolean getProto3Optional() {
                return ((n) this.b).getProto3Optional();
            }

            @Override // m04.o
            public c getType() {
                return ((n) this.b).getType();
            }

            @Override // m04.o
            public String getTypeName() {
                return ((n) this.b).getTypeName();
            }

            @Override // m04.o
            public ui1 getTypeNameBytes() {
                return ((n) this.b).getTypeNameBytes();
            }

            @Override // m04.o
            public boolean hasDefaultValue() {
                return ((n) this.b).hasDefaultValue();
            }

            @Override // m04.o
            public boolean hasExtendee() {
                return ((n) this.b).hasExtendee();
            }

            @Override // m04.o
            public boolean hasJsonName() {
                return ((n) this.b).hasJsonName();
            }

            @Override // m04.o
            public boolean hasLabel() {
                return ((n) this.b).hasLabel();
            }

            @Override // m04.o
            public boolean hasName() {
                return ((n) this.b).hasName();
            }

            @Override // m04.o
            public boolean hasNumber() {
                return ((n) this.b).hasNumber();
            }

            @Override // m04.o
            public boolean hasOneofIndex() {
                return ((n) this.b).hasOneofIndex();
            }

            @Override // m04.o
            public boolean hasOptions() {
                return ((n) this.b).hasOptions();
            }

            @Override // m04.o
            public boolean hasProto3Optional() {
                return ((n) this.b).hasProto3Optional();
            }

            @Override // m04.o
            public boolean hasType() {
                return ((n) this.b).hasType();
            }

            @Override // m04.o
            public boolean hasTypeName() {
                return ((n) this.b).hasTypeName();
            }

            public a mergeOptions(p pVar) {
                e();
                ((n) this.b).mergeOptions(pVar);
                return this;
            }

            public a setDefaultValue(String str) {
                e();
                ((n) this.b).setDefaultValue(str);
                return this;
            }

            public a setDefaultValueBytes(ui1 ui1Var) {
                e();
                ((n) this.b).setDefaultValueBytes(ui1Var);
                return this;
            }

            public a setExtendee(String str) {
                e();
                ((n) this.b).setExtendee(str);
                return this;
            }

            public a setExtendeeBytes(ui1 ui1Var) {
                e();
                ((n) this.b).setExtendeeBytes(ui1Var);
                return this;
            }

            public a setJsonName(String str) {
                e();
                ((n) this.b).setJsonName(str);
                return this;
            }

            public a setJsonNameBytes(ui1 ui1Var) {
                e();
                ((n) this.b).setJsonNameBytes(ui1Var);
                return this;
            }

            public a setLabel(b bVar) {
                e();
                ((n) this.b).setLabel(bVar);
                return this;
            }

            public a setName(String str) {
                e();
                ((n) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((n) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setNumber(int i) {
                e();
                ((n) this.b).setNumber(i);
                return this;
            }

            public a setOneofIndex(int i) {
                e();
                ((n) this.b).setOneofIndex(i);
                return this;
            }

            public a setOptions(p pVar) {
                e();
                ((n) this.b).setOptions(pVar);
                return this;
            }

            public a setProto3Optional(boolean z) {
                e();
                ((n) this.b).setProto3Optional(z);
                return this;
            }

            public a setType(c cVar) {
                e();
                ((n) this.b).setType(cVar);
                return this;
            }

            public a setTypeName(String str) {
                e();
                ((n) this.b).setTypeName(str);
                return this;
            }

            public a setTypeNameBytes(ui1 ui1Var) {
                e();
                ((n) this.b).setTypeNameBytes(ui1Var);
                return this;
            }

            private a() {
                super(n.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(p.a aVar) {
                e();
                ((n) this.b).setOptions((p) aVar.build());
                return this;
            }
        }

        public enum b implements cx7.d {
            LABEL_OPTIONAL(1),
            LABEL_REQUIRED(2),
            LABEL_REPEATED(3);

            public static final cx7.e<b> C = new a();
            public static final int e = 1;
            public static final int f = 2;
            public static final int m = 3;
            public final int a;

            public class a implements cx7.e<b> {
                @Override // cx7.e
                public b findValueByNumber(int i) {
                    return b.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: m04$n$b$b, reason: collision with other inner class name */
            public static final class C0519b implements cx7.f {
                public static final cx7.f a = new C0519b();

                private C0519b() {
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
                if (i == 1) {
                    return LABEL_OPTIONAL;
                }
                if (i == 2) {
                    return LABEL_REQUIRED;
                }
                if (i != 3) {
                    return null;
                }
                return LABEL_REPEATED;
            }

            public static cx7.e<b> internalGetValueMap() {
                return C;
            }

            public static cx7.f internalGetVerifier() {
                return C0519b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        public enum c implements cx7.d {
            TYPE_DOUBLE(1),
            TYPE_FLOAT(2),
            TYPE_INT64(3),
            TYPE_UINT64(4),
            TYPE_INT32(5),
            TYPE_FIXED64(6),
            TYPE_FIXED32(7),
            TYPE_BOOL(8),
            TYPE_STRING(9),
            TYPE_GROUP(10),
            TYPE_MESSAGE(11),
            TYPE_BYTES(12),
            TYPE_UINT32(13),
            TYPE_ENUM(14),
            TYPE_SFIXED32(15),
            TYPE_SFIXED64(16),
            TYPE_SINT32(17),
            TYPE_SINT64(18);

            public static final cx7.e<c> A1 = new a();
            public static final int i1 = 1;
            public static final int j1 = 2;
            public static final int k1 = 3;
            public static final int l1 = 4;
            public static final int m1 = 5;
            public static final int n1 = 6;
            public static final int o1 = 7;
            public static final int p1 = 8;
            public static final int q1 = 9;
            public static final int r1 = 10;
            public static final int s1 = 11;
            public static final int t1 = 12;
            public static final int u1 = 13;
            public static final int v1 = 14;
            public static final int w1 = 15;
            public static final int x1 = 16;
            public static final int y1 = 17;
            public static final int z1 = 18;
            public final int a;

            public class a implements cx7.e<c> {
                @Override // cx7.e
                public c findValueByNumber(int i) {
                    return c.forNumber(i);
                }
            }

            public static final class b implements cx7.f {
                public static final cx7.f a = new b();

                private b() {
                }

                @Override // cx7.f
                public boolean isInRange(int i) {
                    return c.forNumber(i) != null;
                }
            }

            c(int i) {
                this.a = i;
            }

            public static c forNumber(int i) {
                switch (i) {
                    case 1:
                        return TYPE_DOUBLE;
                    case 2:
                        return TYPE_FLOAT;
                    case 3:
                        return TYPE_INT64;
                    case 4:
                        return TYPE_UINT64;
                    case 5:
                        return TYPE_INT32;
                    case 6:
                        return TYPE_FIXED64;
                    case 7:
                        return TYPE_FIXED32;
                    case 8:
                        return TYPE_BOOL;
                    case 9:
                        return TYPE_STRING;
                    case 10:
                        return TYPE_GROUP;
                    case 11:
                        return TYPE_MESSAGE;
                    case 12:
                        return TYPE_BYTES;
                    case 13:
                        return TYPE_UINT32;
                    case 14:
                        return TYPE_ENUM;
                    case 15:
                        return TYPE_SFIXED32;
                    case 16:
                        return TYPE_SFIXED64;
                    case 17:
                        return TYPE_SINT32;
                    case 18:
                        return TYPE_SINT64;
                    default:
                        return null;
                }
            }

            public static cx7.e<c> internalGetValueMap() {
                return A1;
            }

            public static cx7.f internalGetVerifier() {
                return b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static c valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            n nVar = new n();
            DEFAULT_INSTANCE = nVar;
            nq6.h0(n.class, nVar);
        }

        private n() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDefaultValue() {
            this.bitField0_ &= -65;
            this.defaultValue_ = getDefaultInstance().getDefaultValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtendee() {
            this.bitField0_ &= -33;
            this.extendee_ = getDefaultInstance().getExtendee();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJsonName() {
            this.bitField0_ &= -257;
            this.jsonName_ = getDefaultInstance().getJsonName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLabel() {
            this.bitField0_ &= -5;
            this.label_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumber() {
            this.bitField0_ &= -3;
            this.number_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOneofIndex() {
            this.bitField0_ &= -129;
            this.oneofIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -513;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProto3Optional() {
            this.bitField0_ &= -1025;
            this.proto3Optional_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.bitField0_ &= -9;
            this.type_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTypeName() {
            this.bitField0_ &= -17;
            this.typeName_ = getDefaultInstance().getTypeName();
        }

        public static n getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(p pVar) {
            pVar.getClass();
            p pVar2 = this.options_;
            if (pVar2 == null || pVar2 == p.getDefaultInstance()) {
                this.options_ = pVar;
            } else {
                this.options_ = ((p.a) p.newBuilder(this.options_).mergeFrom(pVar)).buildPartial();
            }
            this.bitField0_ |= 512;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static n parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (n) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static n parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (n) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<n> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultValue(String str) {
            str.getClass();
            this.bitField0_ |= 64;
            this.defaultValue_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultValueBytes(ui1 ui1Var) {
            this.defaultValue_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtendee(String str) {
            str.getClass();
            this.bitField0_ |= 32;
            this.extendee_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtendeeBytes(ui1 ui1Var) {
            this.extendee_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJsonName(String str) {
            str.getClass();
            this.bitField0_ |= 256;
            this.jsonName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJsonNameBytes(ui1 ui1Var) {
            this.jsonName_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLabel(b bVar) {
            this.label_ = bVar.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumber(int i) {
            this.bitField0_ |= 2;
            this.number_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOneofIndex(int i) {
            this.bitField0_ |= 128;
            this.oneofIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(p pVar) {
            pVar.getClass();
            this.options_ = pVar;
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto3Optional(boolean z) {
            this.bitField0_ |= 1024;
            this.proto3Optional_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(c cVar) {
            this.type_ = cVar.getNumber();
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeName(String str) {
            str.getClass();
            this.bitField0_ |= 16;
            this.typeName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeNameBytes(ui1 ui1Var) {
            this.typeName_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 16;
        }

        @Override // m04.o
        public String getDefaultValue() {
            return this.defaultValue_;
        }

        @Override // m04.o
        public ui1 getDefaultValueBytes() {
            return ui1.copyFromUtf8(this.defaultValue_);
        }

        @Override // m04.o
        public String getExtendee() {
            return this.extendee_;
        }

        @Override // m04.o
        public ui1 getExtendeeBytes() {
            return ui1.copyFromUtf8(this.extendee_);
        }

        @Override // m04.o
        public String getJsonName() {
            return this.jsonName_;
        }

        @Override // m04.o
        public ui1 getJsonNameBytes() {
            return ui1.copyFromUtf8(this.jsonName_);
        }

        @Override // m04.o
        public b getLabel() {
            b bVarForNumber = b.forNumber(this.label_);
            return bVarForNumber == null ? b.LABEL_OPTIONAL : bVarForNumber;
        }

        @Override // m04.o
        public String getName() {
            return this.name_;
        }

        @Override // m04.o
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.o
        public int getNumber() {
            return this.number_;
        }

        @Override // m04.o
        public int getOneofIndex() {
            return this.oneofIndex_;
        }

        @Override // m04.o
        public p getOptions() {
            p pVar = this.options_;
            return pVar == null ? p.getDefaultInstance() : pVar;
        }

        @Override // m04.o
        public boolean getProto3Optional() {
            return this.proto3Optional_;
        }

        @Override // m04.o
        public c getType() {
            c cVarForNumber = c.forNumber(this.type_);
            return cVarForNumber == null ? c.TYPE_DOUBLE : cVarForNumber;
        }

        @Override // m04.o
        public String getTypeName() {
            return this.typeName_;
        }

        @Override // m04.o
        public ui1 getTypeNameBytes() {
            return ui1.copyFromUtf8(this.typeName_);
        }

        @Override // m04.o
        public boolean hasDefaultValue() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // m04.o
        public boolean hasExtendee() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // m04.o
        public boolean hasJsonName() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // m04.o
        public boolean hasLabel() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // m04.o
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.o
        public boolean hasNumber() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // m04.o
        public boolean hasOneofIndex() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // m04.o
        public boolean hasOptions() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // m04.o
        public boolean hasProto3Optional() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // m04.o
        public boolean hasType() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // m04.o
        public boolean hasTypeName() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new n();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u000b\u0000\u0001\u0001\u0011\u000b\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0005\u0003င\u0001\u0004᠌\u0002\u0005᠌\u0003\u0006ဈ\u0004\u0007ဈ\u0006\bᐉ\t\tင\u0007\nဈ\b\u0011ဇ\n", new Object[]{"bitField0_", "name_", "extendee_", "number_", "label_", b.internalGetVerifier(), "type_", c.internalGetVerifier(), "typeName_", "defaultValue_", "options_", "oneofIndex_", "jsonName_", "proto3Optional_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<n> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (n.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(n nVar) {
            return DEFAULT_INSTANCE.o(nVar);
        }

        public static n parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (n) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static n parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (n) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static n parseFrom(ui1 ui1Var) throws j18 {
            return (n) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static n parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (n) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static n parseFrom(byte[] bArr) throws j18 {
            return (n) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static n parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (n) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static n parseFrom(InputStream inputStream) throws IOException {
            return (n) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static n parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (n) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static n parseFrom(o42 o42Var) throws IOException {
            return (n) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static n parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (n) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public static final class n0 extends nq6<n0, a> implements o0 {
        private static final n0 DEFAULT_INSTANCE;
        public static final int LOCATION_FIELD_NUMBER = 1;
        private static volatile y0c<n0> PARSER;
        private cx7.k<b> location_ = nq6.x();

        public static final class a extends nq6.b<n0, a> implements o0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllLocation(Iterable<? extends b> iterable) {
                e();
                ((n0) this.b).addAllLocation(iterable);
                return this;
            }

            public a addLocation(b bVar) {
                e();
                ((n0) this.b).addLocation(bVar);
                return this;
            }

            public a clearLocation() {
                e();
                ((n0) this.b).clearLocation();
                return this;
            }

            @Override // m04.o0
            public b getLocation(int i) {
                return ((n0) this.b).getLocation(i);
            }

            @Override // m04.o0
            public int getLocationCount() {
                return ((n0) this.b).getLocationCount();
            }

            @Override // m04.o0
            public List<b> getLocationList() {
                return Collections.unmodifiableList(((n0) this.b).getLocationList());
            }

            public a removeLocation(int i) {
                e();
                ((n0) this.b).removeLocation(i);
                return this;
            }

            public a setLocation(int i, b bVar) {
                e();
                ((n0) this.b).setLocation(i, bVar);
                return this;
            }

            private a() {
                super(n0.DEFAULT_INSTANCE);
            }

            public a addLocation(int i, b bVar) {
                e();
                ((n0) this.b).addLocation(i, bVar);
                return this;
            }

            public a setLocation(int i, b.a aVar) {
                e();
                ((n0) this.b).setLocation(i, aVar.build());
                return this;
            }

            public a addLocation(b.a aVar) {
                e();
                ((n0) this.b).addLocation(aVar.build());
                return this;
            }

            public a addLocation(int i, b.a aVar) {
                e();
                ((n0) this.b).addLocation(i, aVar.build());
                return this;
            }
        }

        public static final class b extends nq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int LEADING_COMMENTS_FIELD_NUMBER = 3;
            public static final int LEADING_DETACHED_COMMENTS_FIELD_NUMBER = 6;
            private static volatile y0c<b> PARSER = null;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SPAN_FIELD_NUMBER = 2;
            public static final int TRAILING_COMMENTS_FIELD_NUMBER = 4;
            private int bitField0_;
            private int pathMemoizedSerializedSize = -1;
            private int spanMemoizedSerializedSize = -1;
            private cx7.h path_ = nq6.v();
            private cx7.h span_ = nq6.v();
            private String leadingComments_ = "";
            private String trailingComments_ = "";
            private cx7.k<String> leadingDetachedComments_ = nq6.x();

            public static final class a extends nq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a addAllLeadingDetachedComments(Iterable<String> iterable) {
                    e();
                    ((b) this.b).addAllLeadingDetachedComments(iterable);
                    return this;
                }

                public a addAllPath(Iterable<? extends Integer> iterable) {
                    e();
                    ((b) this.b).addAllPath(iterable);
                    return this;
                }

                public a addAllSpan(Iterable<? extends Integer> iterable) {
                    e();
                    ((b) this.b).addAllSpan(iterable);
                    return this;
                }

                public a addLeadingDetachedComments(String str) {
                    e();
                    ((b) this.b).addLeadingDetachedComments(str);
                    return this;
                }

                public a addLeadingDetachedCommentsBytes(ui1 ui1Var) {
                    e();
                    ((b) this.b).addLeadingDetachedCommentsBytes(ui1Var);
                    return this;
                }

                public a addPath(int i) {
                    e();
                    ((b) this.b).addPath(i);
                    return this;
                }

                public a addSpan(int i) {
                    e();
                    ((b) this.b).addSpan(i);
                    return this;
                }

                public a clearLeadingComments() {
                    e();
                    ((b) this.b).clearLeadingComments();
                    return this;
                }

                public a clearLeadingDetachedComments() {
                    e();
                    ((b) this.b).clearLeadingDetachedComments();
                    return this;
                }

                public a clearPath() {
                    e();
                    ((b) this.b).clearPath();
                    return this;
                }

                public a clearSpan() {
                    e();
                    ((b) this.b).clearSpan();
                    return this;
                }

                public a clearTrailingComments() {
                    e();
                    ((b) this.b).clearTrailingComments();
                    return this;
                }

                @Override // m04.n0.c
                public String getLeadingComments() {
                    return ((b) this.b).getLeadingComments();
                }

                @Override // m04.n0.c
                public ui1 getLeadingCommentsBytes() {
                    return ((b) this.b).getLeadingCommentsBytes();
                }

                @Override // m04.n0.c
                public String getLeadingDetachedComments(int i) {
                    return ((b) this.b).getLeadingDetachedComments(i);
                }

                @Override // m04.n0.c
                public ui1 getLeadingDetachedCommentsBytes(int i) {
                    return ((b) this.b).getLeadingDetachedCommentsBytes(i);
                }

                @Override // m04.n0.c
                public int getLeadingDetachedCommentsCount() {
                    return ((b) this.b).getLeadingDetachedCommentsCount();
                }

                @Override // m04.n0.c
                public List<String> getLeadingDetachedCommentsList() {
                    return Collections.unmodifiableList(((b) this.b).getLeadingDetachedCommentsList());
                }

                @Override // m04.n0.c
                public int getPath(int i) {
                    return ((b) this.b).getPath(i);
                }

                @Override // m04.n0.c
                public int getPathCount() {
                    return ((b) this.b).getPathCount();
                }

                @Override // m04.n0.c
                public List<Integer> getPathList() {
                    return Collections.unmodifiableList(((b) this.b).getPathList());
                }

                @Override // m04.n0.c
                public int getSpan(int i) {
                    return ((b) this.b).getSpan(i);
                }

                @Override // m04.n0.c
                public int getSpanCount() {
                    return ((b) this.b).getSpanCount();
                }

                @Override // m04.n0.c
                public List<Integer> getSpanList() {
                    return Collections.unmodifiableList(((b) this.b).getSpanList());
                }

                @Override // m04.n0.c
                public String getTrailingComments() {
                    return ((b) this.b).getTrailingComments();
                }

                @Override // m04.n0.c
                public ui1 getTrailingCommentsBytes() {
                    return ((b) this.b).getTrailingCommentsBytes();
                }

                @Override // m04.n0.c
                public boolean hasLeadingComments() {
                    return ((b) this.b).hasLeadingComments();
                }

                @Override // m04.n0.c
                public boolean hasTrailingComments() {
                    return ((b) this.b).hasTrailingComments();
                }

                public a setLeadingComments(String str) {
                    e();
                    ((b) this.b).setLeadingComments(str);
                    return this;
                }

                public a setLeadingCommentsBytes(ui1 ui1Var) {
                    e();
                    ((b) this.b).setLeadingCommentsBytes(ui1Var);
                    return this;
                }

                public a setLeadingDetachedComments(int i, String str) {
                    e();
                    ((b) this.b).setLeadingDetachedComments(i, str);
                    return this;
                }

                public a setPath(int i, int i2) {
                    e();
                    ((b) this.b).setPath(i, i2);
                    return this;
                }

                public a setSpan(int i, int i2) {
                    e();
                    ((b) this.b).setSpan(i, i2);
                    return this;
                }

                public a setTrailingComments(String str) {
                    e();
                    ((b) this.b).setTrailingComments(str);
                    return this;
                }

                public a setTrailingCommentsBytes(ui1 ui1Var) {
                    e();
                    ((b) this.b).setTrailingCommentsBytes(ui1Var);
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
            public void addAllLeadingDetachedComments(Iterable<String> iterable) {
                ensureLeadingDetachedCommentsIsMutable();
                e3.b(iterable, this.leadingDetachedComments_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllPath(Iterable<? extends Integer> iterable) {
                ensurePathIsMutable();
                e3.b(iterable, this.path_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllSpan(Iterable<? extends Integer> iterable) {
                ensureSpanIsMutable();
                e3.b(iterable, this.span_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addLeadingDetachedComments(String str) {
                str.getClass();
                ensureLeadingDetachedCommentsIsMutable();
                this.leadingDetachedComments_.add(str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addLeadingDetachedCommentsBytes(ui1 ui1Var) {
                ensureLeadingDetachedCommentsIsMutable();
                this.leadingDetachedComments_.add(ui1Var.toStringUtf8());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addPath(int i) {
                ensurePathIsMutable();
                this.path_.addInt(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addSpan(int i) {
                ensureSpanIsMutable();
                this.span_.addInt(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearLeadingComments() {
                this.bitField0_ &= -2;
                this.leadingComments_ = getDefaultInstance().getLeadingComments();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearLeadingDetachedComments() {
                this.leadingDetachedComments_ = nq6.x();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearPath() {
                this.path_ = nq6.v();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearSpan() {
                this.span_ = nq6.v();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearTrailingComments() {
                this.bitField0_ &= -3;
                this.trailingComments_ = getDefaultInstance().getTrailingComments();
            }

            private void ensureLeadingDetachedCommentsIsMutable() {
                cx7.k<String> kVar = this.leadingDetachedComments_;
                if (kVar.isModifiable()) {
                    return;
                }
                this.leadingDetachedComments_ = nq6.P(kVar);
            }

            private void ensurePathIsMutable() {
                cx7.h hVar = this.path_;
                if (hVar.isModifiable()) {
                    return;
                }
                this.path_ = nq6.N(hVar);
            }

            private void ensureSpanIsMutable() {
                cx7.h hVar = this.span_;
                if (hVar.isModifiable()) {
                    return;
                }
                this.span_ = nq6.N(hVar);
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
            public void setLeadingComments(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.leadingComments_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setLeadingCommentsBytes(ui1 ui1Var) {
                this.leadingComments_ = ui1Var.toStringUtf8();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setLeadingDetachedComments(int i, String str) {
                str.getClass();
                ensureLeadingDetachedCommentsIsMutable();
                this.leadingDetachedComments_.set(i, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPath(int i, int i2) {
                ensurePathIsMutable();
                this.path_.setInt(i, i2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSpan(int i, int i2) {
                ensureSpanIsMutable();
                this.span_.setInt(i, i2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTrailingComments(String str) {
                str.getClass();
                this.bitField0_ |= 2;
                this.trailingComments_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTrailingCommentsBytes(ui1 ui1Var) {
                this.trailingComments_ = ui1Var.toStringUtf8();
                this.bitField0_ |= 2;
            }

            @Override // m04.n0.c
            public String getLeadingComments() {
                return this.leadingComments_;
            }

            @Override // m04.n0.c
            public ui1 getLeadingCommentsBytes() {
                return ui1.copyFromUtf8(this.leadingComments_);
            }

            @Override // m04.n0.c
            public String getLeadingDetachedComments(int i) {
                return this.leadingDetachedComments_.get(i);
            }

            @Override // m04.n0.c
            public ui1 getLeadingDetachedCommentsBytes(int i) {
                return ui1.copyFromUtf8(this.leadingDetachedComments_.get(i));
            }

            @Override // m04.n0.c
            public int getLeadingDetachedCommentsCount() {
                return this.leadingDetachedComments_.size();
            }

            @Override // m04.n0.c
            public List<String> getLeadingDetachedCommentsList() {
                return this.leadingDetachedComments_;
            }

            @Override // m04.n0.c
            public int getPath(int i) {
                return this.path_.getInt(i);
            }

            @Override // m04.n0.c
            public int getPathCount() {
                return this.path_.size();
            }

            @Override // m04.n0.c
            public List<Integer> getPathList() {
                return this.path_;
            }

            @Override // m04.n0.c
            public int getSpan(int i) {
                return this.span_.getInt(i);
            }

            @Override // m04.n0.c
            public int getSpanCount() {
                return this.span_.size();
            }

            @Override // m04.n0.c
            public List<Integer> getSpanList() {
                return this.span_;
            }

            @Override // m04.n0.c
            public String getTrailingComments() {
                return this.trailingComments_;
            }

            @Override // m04.n0.c
            public ui1 getTrailingCommentsBytes() {
                return ui1.copyFromUtf8(this.trailingComments_);
            }

            @Override // m04.n0.c
            public boolean hasLeadingComments() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // m04.n0.c
            public boolean hasTrailingComments() {
                return (this.bitField0_ & 2) != 0;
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
                        return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001'\u0002'\u0003ဈ\u0000\u0004ဈ\u0001\u0006\u001a", new Object[]{"bitField0_", "path_", "span_", "leadingComments_", "trailingComments_", "leadingDetachedComments_"});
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
            String getLeadingComments();

            ui1 getLeadingCommentsBytes();

            String getLeadingDetachedComments(int i);

            ui1 getLeadingDetachedCommentsBytes(int i);

            int getLeadingDetachedCommentsCount();

            List<String> getLeadingDetachedCommentsList();

            int getPath(int i);

            int getPathCount();

            List<Integer> getPathList();

            int getSpan(int i);

            int getSpanCount();

            List<Integer> getSpanList();

            String getTrailingComments();

            ui1 getTrailingCommentsBytes();

            boolean hasLeadingComments();

            boolean hasTrailingComments();
        }

        static {
            n0 n0Var = new n0();
            DEFAULT_INSTANCE = n0Var;
            nq6.h0(n0.class, n0Var);
        }

        private n0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLocation(Iterable<? extends b> iterable) {
            ensureLocationIsMutable();
            e3.b(iterable, this.location_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocation(b bVar) {
            bVar.getClass();
            ensureLocationIsMutable();
            this.location_.add(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLocation() {
            this.location_ = nq6.x();
        }

        private void ensureLocationIsMutable() {
            cx7.k<b> kVar = this.location_;
            if (kVar.isModifiable()) {
                return;
            }
            this.location_ = nq6.P(kVar);
        }

        public static n0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static n0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (n0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static n0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (n0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<n0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeLocation(int i) {
            ensureLocationIsMutable();
            this.location_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocation(int i, b bVar) {
            bVar.getClass();
            ensureLocationIsMutable();
            this.location_.set(i, bVar);
        }

        @Override // m04.o0
        public b getLocation(int i) {
            return this.location_.get(i);
        }

        @Override // m04.o0
        public int getLocationCount() {
            return this.location_.size();
        }

        @Override // m04.o0
        public List<b> getLocationList() {
            return this.location_;
        }

        public c getLocationOrBuilder(int i) {
            return this.location_.get(i);
        }

        public List<? extends c> getLocationOrBuilderList() {
            return this.location_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new n0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"location_", b.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<n0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (n0.class) {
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

        public static a newBuilder(n0 n0Var) {
            return DEFAULT_INSTANCE.o(n0Var);
        }

        public static n0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (n0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static n0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (n0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static n0 parseFrom(ui1 ui1Var) throws j18 {
            return (n0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocation(int i, b bVar) {
            bVar.getClass();
            ensureLocationIsMutable();
            this.location_.add(i, bVar);
        }

        public static n0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (n0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static n0 parseFrom(byte[] bArr) throws j18 {
            return (n0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static n0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (n0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static n0 parseFrom(InputStream inputStream) throws IOException {
            return (n0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static n0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (n0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static n0 parseFrom(o42 o42Var) throws IOException {
            return (n0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static n0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (n0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface o extends nca {
        String getDefaultValue();

        ui1 getDefaultValueBytes();

        String getExtendee();

        ui1 getExtendeeBytes();

        String getJsonName();

        ui1 getJsonNameBytes();

        n.b getLabel();

        String getName();

        ui1 getNameBytes();

        int getNumber();

        int getOneofIndex();

        p getOptions();

        boolean getProto3Optional();

        n.c getType();

        String getTypeName();

        ui1 getTypeNameBytes();

        boolean hasDefaultValue();

        boolean hasExtendee();

        boolean hasJsonName();

        boolean hasLabel();

        boolean hasName();

        boolean hasNumber();

        boolean hasOneofIndex();

        boolean hasOptions();

        boolean hasProto3Optional();

        boolean hasType();

        boolean hasTypeName();
    }

    public interface o0 extends nca {
        n0.b getLocation(int i);

        int getLocationCount();

        List<n0.b> getLocationList();
    }

    public static final class p extends nq6.e<p, a> implements q {
        public static final int CTYPE_FIELD_NUMBER = 1;
        private static final p DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int JSTYPE_FIELD_NUMBER = 6;
        public static final int LAZY_FIELD_NUMBER = 5;
        public static final int PACKED_FIELD_NUMBER = 2;
        private static volatile y0c<p> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        public static final int WEAK_FIELD_NUMBER = 10;
        private int bitField0_;
        private int ctype_;
        private boolean deprecated_;
        private int jstype_;
        private boolean lazy_;
        private boolean packed_;
        private boolean weak_;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<p, a> implements q {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((p) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((p) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearCtype() {
                e();
                ((p) this.b).clearCtype();
                return this;
            }

            public a clearDeprecated() {
                e();
                ((p) this.b).clearDeprecated();
                return this;
            }

            public a clearJstype() {
                e();
                ((p) this.b).clearJstype();
                return this;
            }

            public a clearLazy() {
                e();
                ((p) this.b).clearLazy();
                return this;
            }

            public a clearPacked() {
                e();
                ((p) this.b).clearPacked();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((p) this.b).clearUninterpretedOption();
                return this;
            }

            public a clearWeak() {
                e();
                ((p) this.b).clearWeak();
                return this;
            }

            @Override // m04.q
            public b getCtype() {
                return ((p) this.b).getCtype();
            }

            @Override // m04.q
            public boolean getDeprecated() {
                return ((p) this.b).getDeprecated();
            }

            @Override // m04.q
            public c getJstype() {
                return ((p) this.b).getJstype();
            }

            @Override // m04.q
            public boolean getLazy() {
                return ((p) this.b).getLazy();
            }

            @Override // m04.q
            public boolean getPacked() {
                return ((p) this.b).getPacked();
            }

            @Override // m04.q
            public p0 getUninterpretedOption(int i) {
                return ((p) this.b).getUninterpretedOption(i);
            }

            @Override // m04.q
            public int getUninterpretedOptionCount() {
                return ((p) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.q
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((p) this.b).getUninterpretedOptionList());
            }

            @Override // m04.q
            public boolean getWeak() {
                return ((p) this.b).getWeak();
            }

            @Override // m04.q
            public boolean hasCtype() {
                return ((p) this.b).hasCtype();
            }

            @Override // m04.q
            public boolean hasDeprecated() {
                return ((p) this.b).hasDeprecated();
            }

            @Override // m04.q
            public boolean hasJstype() {
                return ((p) this.b).hasJstype();
            }

            @Override // m04.q
            public boolean hasLazy() {
                return ((p) this.b).hasLazy();
            }

            @Override // m04.q
            public boolean hasPacked() {
                return ((p) this.b).hasPacked();
            }

            @Override // m04.q
            public boolean hasWeak() {
                return ((p) this.b).hasWeak();
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((p) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setCtype(b bVar) {
                e();
                ((p) this.b).setCtype(bVar);
                return this;
            }

            public a setDeprecated(boolean z) {
                e();
                ((p) this.b).setDeprecated(z);
                return this;
            }

            public a setJstype(c cVar) {
                e();
                ((p) this.b).setJstype(cVar);
                return this;
            }

            public a setLazy(boolean z) {
                e();
                ((p) this.b).setLazy(z);
                return this;
            }

            public a setPacked(boolean z) {
                e();
                ((p) this.b).setPacked(z);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((p) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            public a setWeak(boolean z) {
                e();
                ((p) this.b).setWeak(z);
                return this;
            }

            private a() {
                super(p.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((p) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((p) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((p) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((p) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        public enum b implements cx7.d {
            STRING(0),
            CORD(1),
            STRING_PIECE(2);

            public static final cx7.e<b> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements cx7.e<b> {
                @Override // cx7.e
                public b findValueByNumber(int i) {
                    return b.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: m04$p$b$b, reason: collision with other inner class name */
            public static final class C0520b implements cx7.f {
                public static final cx7.f a = new C0520b();

                private C0520b() {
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
                    return STRING;
                }
                if (i == 1) {
                    return CORD;
                }
                if (i != 2) {
                    return null;
                }
                return STRING_PIECE;
            }

            public static cx7.e<b> internalGetValueMap() {
                return C;
            }

            public static cx7.f internalGetVerifier() {
                return C0520b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        public enum c implements cx7.d {
            JS_NORMAL(0),
            JS_STRING(1),
            JS_NUMBER(2);

            public static final cx7.e<c> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements cx7.e<c> {
                @Override // cx7.e
                public c findValueByNumber(int i) {
                    return c.forNumber(i);
                }
            }

            public static final class b implements cx7.f {
                public static final cx7.f a = new b();

                private b() {
                }

                @Override // cx7.f
                public boolean isInRange(int i) {
                    return c.forNumber(i) != null;
                }
            }

            c(int i) {
                this.a = i;
            }

            public static c forNumber(int i) {
                if (i == 0) {
                    return JS_NORMAL;
                }
                if (i == 1) {
                    return JS_STRING;
                }
                if (i != 2) {
                    return null;
                }
                return JS_NUMBER;
            }

            public static cx7.e<c> internalGetValueMap() {
                return C;
            }

            public static cx7.f internalGetVerifier() {
                return b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static c valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            p pVar = new p();
            DEFAULT_INSTANCE = pVar;
            nq6.h0(p.class, pVar);
        }

        private p() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCtype() {
            this.bitField0_ &= -2;
            this.ctype_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -17;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJstype() {
            this.bitField0_ &= -5;
            this.jstype_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLazy() {
            this.bitField0_ &= -9;
            this.lazy_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPacked() {
            this.bitField0_ &= -3;
            this.packed_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWeak() {
            this.bitField0_ &= -33;
            this.weak_ = false;
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static p getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static p parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (p) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static p parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (p) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<p> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCtype(b bVar) {
            this.ctype_ = bVar.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean z) {
            this.bitField0_ |= 16;
            this.deprecated_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJstype(c cVar) {
            this.jstype_ = cVar.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLazy(boolean z) {
            this.bitField0_ |= 8;
            this.lazy_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPacked(boolean z) {
            this.bitField0_ |= 2;
            this.packed_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWeak(boolean z) {
            this.bitField0_ |= 32;
            this.weak_ = z;
        }

        @Override // m04.q
        public b getCtype() {
            b bVarForNumber = b.forNumber(this.ctype_);
            return bVarForNumber == null ? b.STRING : bVarForNumber;
        }

        @Override // m04.q
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // m04.q
        public c getJstype() {
            c cVarForNumber = c.forNumber(this.jstype_);
            return cVarForNumber == null ? c.JS_NORMAL : cVarForNumber;
        }

        @Override // m04.q
        public boolean getLazy() {
            return this.lazy_;
        }

        @Override // m04.q
        public boolean getPacked() {
            return this.packed_;
        }

        @Override // m04.q
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.q
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.q
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // m04.q
        public boolean getWeak() {
            return this.weak_;
        }

        @Override // m04.q
        public boolean hasCtype() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.q
        public boolean hasDeprecated() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // m04.q
        public boolean hasJstype() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // m04.q
        public boolean hasLazy() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // m04.q
        public boolean hasPacked() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // m04.q
        public boolean hasWeak() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new p();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001ϧ\u0007\u0000\u0001\u0001\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0004\u0005ဇ\u0003\u0006᠌\u0002\nဇ\u0005ϧЛ", new Object[]{"bitField0_", "ctype_", b.internalGetVerifier(), "packed_", "deprecated_", "lazy_", "jstype_", c.internalGetVerifier(), "weak_", "uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<p> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (p.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(p pVar) {
            return (a) DEFAULT_INSTANCE.o(pVar);
        }

        public static p parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (p) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static p parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (p) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static p parseFrom(ui1 ui1Var) throws j18 {
            return (p) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static p parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (p) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static p parseFrom(byte[] bArr) throws j18 {
            return (p) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static p parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (p) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static p parseFrom(InputStream inputStream) throws IOException {
            return (p) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static p parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (p) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static p parseFrom(o42 o42Var) throws IOException {
            return (p) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static p parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (p) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public static final class p0 extends nq6<p0, a> implements q0 {
        public static final int AGGREGATE_VALUE_FIELD_NUMBER = 8;
        private static final p0 DEFAULT_INSTANCE;
        public static final int DOUBLE_VALUE_FIELD_NUMBER = 6;
        public static final int IDENTIFIER_VALUE_FIELD_NUMBER = 3;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int NEGATIVE_INT_VALUE_FIELD_NUMBER = 5;
        private static volatile y0c<p0> PARSER = null;
        public static final int POSITIVE_INT_VALUE_FIELD_NUMBER = 4;
        public static final int STRING_VALUE_FIELD_NUMBER = 7;
        private int bitField0_;
        private double doubleValue_;
        private long negativeIntValue_;
        private long positiveIntValue_;
        private byte memoizedIsInitialized = 2;
        private cx7.k<b> name_ = nq6.x();
        private String identifierValue_ = "";
        private ui1 stringValue_ = ui1.e;
        private String aggregateValue_ = "";

        public static final class a extends nq6.b<p0, a> implements q0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllName(Iterable<? extends b> iterable) {
                e();
                ((p0) this.b).addAllName(iterable);
                return this;
            }

            public a addName(b bVar) {
                e();
                ((p0) this.b).addName(bVar);
                return this;
            }

            public a clearAggregateValue() {
                e();
                ((p0) this.b).clearAggregateValue();
                return this;
            }

            public a clearDoubleValue() {
                e();
                ((p0) this.b).clearDoubleValue();
                return this;
            }

            public a clearIdentifierValue() {
                e();
                ((p0) this.b).clearIdentifierValue();
                return this;
            }

            public a clearName() {
                e();
                ((p0) this.b).clearName();
                return this;
            }

            public a clearNegativeIntValue() {
                e();
                ((p0) this.b).clearNegativeIntValue();
                return this;
            }

            public a clearPositiveIntValue() {
                e();
                ((p0) this.b).clearPositiveIntValue();
                return this;
            }

            public a clearStringValue() {
                e();
                ((p0) this.b).clearStringValue();
                return this;
            }

            @Override // m04.q0
            public String getAggregateValue() {
                return ((p0) this.b).getAggregateValue();
            }

            @Override // m04.q0
            public ui1 getAggregateValueBytes() {
                return ((p0) this.b).getAggregateValueBytes();
            }

            @Override // m04.q0
            public double getDoubleValue() {
                return ((p0) this.b).getDoubleValue();
            }

            @Override // m04.q0
            public String getIdentifierValue() {
                return ((p0) this.b).getIdentifierValue();
            }

            @Override // m04.q0
            public ui1 getIdentifierValueBytes() {
                return ((p0) this.b).getIdentifierValueBytes();
            }

            @Override // m04.q0
            public b getName(int i) {
                return ((p0) this.b).getName(i);
            }

            @Override // m04.q0
            public int getNameCount() {
                return ((p0) this.b).getNameCount();
            }

            @Override // m04.q0
            public List<b> getNameList() {
                return Collections.unmodifiableList(((p0) this.b).getNameList());
            }

            @Override // m04.q0
            public long getNegativeIntValue() {
                return ((p0) this.b).getNegativeIntValue();
            }

            @Override // m04.q0
            public long getPositiveIntValue() {
                return ((p0) this.b).getPositiveIntValue();
            }

            @Override // m04.q0
            public ui1 getStringValue() {
                return ((p0) this.b).getStringValue();
            }

            @Override // m04.q0
            public boolean hasAggregateValue() {
                return ((p0) this.b).hasAggregateValue();
            }

            @Override // m04.q0
            public boolean hasDoubleValue() {
                return ((p0) this.b).hasDoubleValue();
            }

            @Override // m04.q0
            public boolean hasIdentifierValue() {
                return ((p0) this.b).hasIdentifierValue();
            }

            @Override // m04.q0
            public boolean hasNegativeIntValue() {
                return ((p0) this.b).hasNegativeIntValue();
            }

            @Override // m04.q0
            public boolean hasPositiveIntValue() {
                return ((p0) this.b).hasPositiveIntValue();
            }

            @Override // m04.q0
            public boolean hasStringValue() {
                return ((p0) this.b).hasStringValue();
            }

            public a removeName(int i) {
                e();
                ((p0) this.b).removeName(i);
                return this;
            }

            public a setAggregateValue(String str) {
                e();
                ((p0) this.b).setAggregateValue(str);
                return this;
            }

            public a setAggregateValueBytes(ui1 ui1Var) {
                e();
                ((p0) this.b).setAggregateValueBytes(ui1Var);
                return this;
            }

            public a setDoubleValue(double d) {
                e();
                ((p0) this.b).setDoubleValue(d);
                return this;
            }

            public a setIdentifierValue(String str) {
                e();
                ((p0) this.b).setIdentifierValue(str);
                return this;
            }

            public a setIdentifierValueBytes(ui1 ui1Var) {
                e();
                ((p0) this.b).setIdentifierValueBytes(ui1Var);
                return this;
            }

            public a setName(int i, b bVar) {
                e();
                ((p0) this.b).setName(i, bVar);
                return this;
            }

            public a setNegativeIntValue(long j) {
                e();
                ((p0) this.b).setNegativeIntValue(j);
                return this;
            }

            public a setPositiveIntValue(long j) {
                e();
                ((p0) this.b).setPositiveIntValue(j);
                return this;
            }

            public a setStringValue(ui1 ui1Var) {
                e();
                ((p0) this.b).setStringValue(ui1Var);
                return this;
            }

            private a() {
                super(p0.DEFAULT_INSTANCE);
            }

            public a addName(int i, b bVar) {
                e();
                ((p0) this.b).addName(i, bVar);
                return this;
            }

            public a setName(int i, b.a aVar) {
                e();
                ((p0) this.b).setName(i, aVar.build());
                return this;
            }

            public a addName(b.a aVar) {
                e();
                ((p0) this.b).addName(aVar.build());
                return this;
            }

            public a addName(int i, b.a aVar) {
                e();
                ((p0) this.b).addName(i, aVar.build());
                return this;
            }
        }

        public static final class b extends nq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int IS_EXTENSION_FIELD_NUMBER = 2;
            public static final int NAME_PART_FIELD_NUMBER = 1;
            private static volatile y0c<b> PARSER;
            private int bitField0_;
            private boolean isExtension_;
            private byte memoizedIsInitialized = 2;
            private String namePart_ = "";

            public static final class a extends nq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearIsExtension() {
                    e();
                    ((b) this.b).clearIsExtension();
                    return this;
                }

                public a clearNamePart() {
                    e();
                    ((b) this.b).clearNamePart();
                    return this;
                }

                @Override // m04.p0.c
                public boolean getIsExtension() {
                    return ((b) this.b).getIsExtension();
                }

                @Override // m04.p0.c
                public String getNamePart() {
                    return ((b) this.b).getNamePart();
                }

                @Override // m04.p0.c
                public ui1 getNamePartBytes() {
                    return ((b) this.b).getNamePartBytes();
                }

                @Override // m04.p0.c
                public boolean hasIsExtension() {
                    return ((b) this.b).hasIsExtension();
                }

                @Override // m04.p0.c
                public boolean hasNamePart() {
                    return ((b) this.b).hasNamePart();
                }

                public a setIsExtension(boolean z) {
                    e();
                    ((b) this.b).setIsExtension(z);
                    return this;
                }

                public a setNamePart(String str) {
                    e();
                    ((b) this.b).setNamePart(str);
                    return this;
                }

                public a setNamePartBytes(ui1 ui1Var) {
                    e();
                    ((b) this.b).setNamePartBytes(ui1Var);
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
            public void clearIsExtension() {
                this.bitField0_ &= -3;
                this.isExtension_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearNamePart() {
                this.bitField0_ &= -2;
                this.namePart_ = getDefaultInstance().getNamePart();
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
            public void setIsExtension(boolean z) {
                this.bitField0_ |= 2;
                this.isExtension_ = z;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNamePart(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.namePart_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNamePartBytes(ui1 ui1Var) {
                this.namePart_ = ui1Var.toStringUtf8();
                this.bitField0_ |= 1;
            }

            @Override // m04.p0.c
            public boolean getIsExtension() {
                return this.isExtension_;
            }

            @Override // m04.p0.c
            public String getNamePart() {
                return this.namePart_;
            }

            @Override // m04.p0.c
            public ui1 getNamePartBytes() {
                return ui1.copyFromUtf8(this.namePart_);
            }

            @Override // m04.p0.c
            public boolean hasIsExtension() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // m04.p0.c
            public boolean hasNamePart() {
                return (this.bitField0_ & 1) != 0;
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
                        return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"bitField0_", "namePart_", "isExtension_"});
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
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
            boolean getIsExtension();

            String getNamePart();

            ui1 getNamePartBytes();

            boolean hasIsExtension();

            boolean hasNamePart();
        }

        static {
            p0 p0Var = new p0();
            DEFAULT_INSTANCE = p0Var;
            nq6.h0(p0.class, p0Var);
        }

        private p0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllName(Iterable<? extends b> iterable) {
            ensureNameIsMutable();
            e3.b(iterable, this.name_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addName(b bVar) {
            bVar.getClass();
            ensureNameIsMutable();
            this.name_.add(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAggregateValue() {
            this.bitField0_ &= -33;
            this.aggregateValue_ = getDefaultInstance().getAggregateValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDoubleValue() {
            this.bitField0_ &= -9;
            this.doubleValue_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIdentifierValue() {
            this.bitField0_ &= -2;
            this.identifierValue_ = getDefaultInstance().getIdentifierValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.name_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNegativeIntValue() {
            this.bitField0_ &= -5;
            this.negativeIntValue_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositiveIntValue() {
            this.bitField0_ &= -3;
            this.positiveIntValue_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStringValue() {
            this.bitField0_ &= -17;
            this.stringValue_ = getDefaultInstance().getStringValue();
        }

        private void ensureNameIsMutable() {
            cx7.k<b> kVar = this.name_;
            if (kVar.isModifiable()) {
                return;
            }
            this.name_ = nq6.P(kVar);
        }

        public static p0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static p0 parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (p0) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static p0 parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (p0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<p0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeName(int i) {
            ensureNameIsMutable();
            this.name_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAggregateValue(String str) {
            str.getClass();
            this.bitField0_ |= 32;
            this.aggregateValue_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAggregateValueBytes(ui1 ui1Var) {
            this.aggregateValue_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDoubleValue(double d) {
            this.bitField0_ |= 8;
            this.doubleValue_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdentifierValue(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.identifierValue_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdentifierValueBytes(ui1 ui1Var) {
            this.identifierValue_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(int i, b bVar) {
            bVar.getClass();
            ensureNameIsMutable();
            this.name_.set(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNegativeIntValue(long j) {
            this.bitField0_ |= 4;
            this.negativeIntValue_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositiveIntValue(long j) {
            this.bitField0_ |= 2;
            this.positiveIntValue_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValue(ui1 ui1Var) {
            ui1Var.getClass();
            this.bitField0_ |= 16;
            this.stringValue_ = ui1Var;
        }

        @Override // m04.q0
        public String getAggregateValue() {
            return this.aggregateValue_;
        }

        @Override // m04.q0
        public ui1 getAggregateValueBytes() {
            return ui1.copyFromUtf8(this.aggregateValue_);
        }

        @Override // m04.q0
        public double getDoubleValue() {
            return this.doubleValue_;
        }

        @Override // m04.q0
        public String getIdentifierValue() {
            return this.identifierValue_;
        }

        @Override // m04.q0
        public ui1 getIdentifierValueBytes() {
            return ui1.copyFromUtf8(this.identifierValue_);
        }

        @Override // m04.q0
        public b getName(int i) {
            return this.name_.get(i);
        }

        @Override // m04.q0
        public int getNameCount() {
            return this.name_.size();
        }

        @Override // m04.q0
        public List<b> getNameList() {
            return this.name_;
        }

        public c getNameOrBuilder(int i) {
            return this.name_.get(i);
        }

        public List<? extends c> getNameOrBuilderList() {
            return this.name_;
        }

        @Override // m04.q0
        public long getNegativeIntValue() {
            return this.negativeIntValue_;
        }

        @Override // m04.q0
        public long getPositiveIntValue() {
            return this.positiveIntValue_;
        }

        @Override // m04.q0
        public ui1 getStringValue() {
            return this.stringValue_;
        }

        @Override // m04.q0
        public boolean hasAggregateValue() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // m04.q0
        public boolean hasDoubleValue() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // m04.q0
        public boolean hasIdentifierValue() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.q0
        public boolean hasNegativeIntValue() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // m04.q0
        public boolean hasPositiveIntValue() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // m04.q0
        public boolean hasStringValue() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new p0();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"bitField0_", "name_", b.class, "identifierValue_", "positiveIntValue_", "negativeIntValue_", "doubleValue_", "stringValue_", "aggregateValue_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<p0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (p0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(p0 p0Var) {
            return DEFAULT_INSTANCE.o(p0Var);
        }

        public static p0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (p0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static p0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (p0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static p0 parseFrom(ui1 ui1Var) throws j18 {
            return (p0) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addName(int i, b bVar) {
            bVar.getClass();
            ensureNameIsMutable();
            this.name_.add(i, bVar);
        }

        public static p0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (p0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static p0 parseFrom(byte[] bArr) throws j18 {
            return (p0) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static p0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (p0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static p0 parseFrom(InputStream inputStream) throws IOException {
            return (p0) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static p0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (p0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static p0 parseFrom(o42 o42Var) throws IOException {
            return (p0) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static p0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (p0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface q extends nq6.f<p, p.a> {
        p.b getCtype();

        boolean getDeprecated();

        p.c getJstype();

        boolean getLazy();

        boolean getPacked();

        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();

        boolean getWeak();

        boolean hasCtype();

        boolean hasDeprecated();

        boolean hasJstype();

        boolean hasLazy();

        boolean hasPacked();

        boolean hasWeak();
    }

    public interface q0 extends nca {
        String getAggregateValue();

        ui1 getAggregateValueBytes();

        double getDoubleValue();

        String getIdentifierValue();

        ui1 getIdentifierValueBytes();

        p0.b getName(int i);

        int getNameCount();

        List<p0.b> getNameList();

        long getNegativeIntValue();

        long getPositiveIntValue();

        ui1 getStringValue();

        boolean hasAggregateValue();

        boolean hasDoubleValue();

        boolean hasIdentifierValue();

        boolean hasNegativeIntValue();

        boolean hasPositiveIntValue();

        boolean hasStringValue();
    }

    public static final class r extends nq6<r, a> implements s {
        private static final r DEFAULT_INSTANCE;
        public static final int DEPENDENCY_FIELD_NUMBER = 3;
        public static final int ENUM_TYPE_FIELD_NUMBER = 5;
        public static final int EXTENSION_FIELD_NUMBER = 7;
        public static final int MESSAGE_TYPE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        public static final int PACKAGE_FIELD_NUMBER = 2;
        private static volatile y0c<r> PARSER = null;
        public static final int PUBLIC_DEPENDENCY_FIELD_NUMBER = 10;
        public static final int SERVICE_FIELD_NUMBER = 6;
        public static final int SOURCE_CODE_INFO_FIELD_NUMBER = 9;
        public static final int SYNTAX_FIELD_NUMBER = 12;
        public static final int WEAK_DEPENDENCY_FIELD_NUMBER = 11;
        private int bitField0_;
        private v options_;
        private n0 sourceCodeInfo_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private String package_ = "";
        private cx7.k<String> dependency_ = nq6.x();
        private cx7.h publicDependency_ = nq6.v();
        private cx7.h weakDependency_ = nq6.v();
        private cx7.k<b> messageType_ = nq6.x();
        private cx7.k<d> enumType_ = nq6.x();
        private cx7.k<j0> service_ = nq6.x();
        private cx7.k<n> extension_ = nq6.x();
        private String syntax_ = "";

        public static final class a extends nq6.b<r, a> implements s {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllDependency(Iterable<String> iterable) {
                e();
                ((r) this.b).addAllDependency(iterable);
                return this;
            }

            public a addAllEnumType(Iterable<? extends d> iterable) {
                e();
                ((r) this.b).addAllEnumType(iterable);
                return this;
            }

            public a addAllExtension(Iterable<? extends n> iterable) {
                e();
                ((r) this.b).addAllExtension(iterable);
                return this;
            }

            public a addAllMessageType(Iterable<? extends b> iterable) {
                e();
                ((r) this.b).addAllMessageType(iterable);
                return this;
            }

            public a addAllPublicDependency(Iterable<? extends Integer> iterable) {
                e();
                ((r) this.b).addAllPublicDependency(iterable);
                return this;
            }

            public a addAllService(Iterable<? extends j0> iterable) {
                e();
                ((r) this.b).addAllService(iterable);
                return this;
            }

            public a addAllWeakDependency(Iterable<? extends Integer> iterable) {
                e();
                ((r) this.b).addAllWeakDependency(iterable);
                return this;
            }

            public a addDependency(String str) {
                e();
                ((r) this.b).addDependency(str);
                return this;
            }

            public a addDependencyBytes(ui1 ui1Var) {
                e();
                ((r) this.b).addDependencyBytes(ui1Var);
                return this;
            }

            public a addEnumType(d dVar) {
                e();
                ((r) this.b).addEnumType(dVar);
                return this;
            }

            public a addExtension(n nVar) {
                e();
                ((r) this.b).addExtension(nVar);
                return this;
            }

            public a addMessageType(b bVar) {
                e();
                ((r) this.b).addMessageType(bVar);
                return this;
            }

            public a addPublicDependency(int i) {
                e();
                ((r) this.b).addPublicDependency(i);
                return this;
            }

            public a addService(j0 j0Var) {
                e();
                ((r) this.b).addService(j0Var);
                return this;
            }

            public a addWeakDependency(int i) {
                e();
                ((r) this.b).addWeakDependency(i);
                return this;
            }

            public a clearDependency() {
                e();
                ((r) this.b).clearDependency();
                return this;
            }

            public a clearEnumType() {
                e();
                ((r) this.b).clearEnumType();
                return this;
            }

            public a clearExtension() {
                e();
                ((r) this.b).clearExtension();
                return this;
            }

            public a clearMessageType() {
                e();
                ((r) this.b).clearMessageType();
                return this;
            }

            public a clearName() {
                e();
                ((r) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((r) this.b).clearOptions();
                return this;
            }

            public a clearPackage() {
                e();
                ((r) this.b).clearPackage();
                return this;
            }

            public a clearPublicDependency() {
                e();
                ((r) this.b).clearPublicDependency();
                return this;
            }

            public a clearService() {
                e();
                ((r) this.b).clearService();
                return this;
            }

            public a clearSourceCodeInfo() {
                e();
                ((r) this.b).clearSourceCodeInfo();
                return this;
            }

            public a clearSyntax() {
                e();
                ((r) this.b).clearSyntax();
                return this;
            }

            public a clearWeakDependency() {
                e();
                ((r) this.b).clearWeakDependency();
                return this;
            }

            @Override // m04.s
            public String getDependency(int i) {
                return ((r) this.b).getDependency(i);
            }

            @Override // m04.s
            public ui1 getDependencyBytes(int i) {
                return ((r) this.b).getDependencyBytes(i);
            }

            @Override // m04.s
            public int getDependencyCount() {
                return ((r) this.b).getDependencyCount();
            }

            @Override // m04.s
            public List<String> getDependencyList() {
                return Collections.unmodifiableList(((r) this.b).getDependencyList());
            }

            @Override // m04.s
            public d getEnumType(int i) {
                return ((r) this.b).getEnumType(i);
            }

            @Override // m04.s
            public int getEnumTypeCount() {
                return ((r) this.b).getEnumTypeCount();
            }

            @Override // m04.s
            public List<d> getEnumTypeList() {
                return Collections.unmodifiableList(((r) this.b).getEnumTypeList());
            }

            @Override // m04.s
            public n getExtension(int i) {
                return ((r) this.b).getExtension(i);
            }

            @Override // m04.s
            public int getExtensionCount() {
                return ((r) this.b).getExtensionCount();
            }

            @Override // m04.s
            public List<n> getExtensionList() {
                return Collections.unmodifiableList(((r) this.b).getExtensionList());
            }

            @Override // m04.s
            public b getMessageType(int i) {
                return ((r) this.b).getMessageType(i);
            }

            @Override // m04.s
            public int getMessageTypeCount() {
                return ((r) this.b).getMessageTypeCount();
            }

            @Override // m04.s
            public List<b> getMessageTypeList() {
                return Collections.unmodifiableList(((r) this.b).getMessageTypeList());
            }

            @Override // m04.s
            public String getName() {
                return ((r) this.b).getName();
            }

            @Override // m04.s
            public ui1 getNameBytes() {
                return ((r) this.b).getNameBytes();
            }

            @Override // m04.s
            public v getOptions() {
                return ((r) this.b).getOptions();
            }

            @Override // m04.s
            public String getPackage() {
                return ((r) this.b).getPackage();
            }

            @Override // m04.s
            public ui1 getPackageBytes() {
                return ((r) this.b).getPackageBytes();
            }

            @Override // m04.s
            public int getPublicDependency(int i) {
                return ((r) this.b).getPublicDependency(i);
            }

            @Override // m04.s
            public int getPublicDependencyCount() {
                return ((r) this.b).getPublicDependencyCount();
            }

            @Override // m04.s
            public List<Integer> getPublicDependencyList() {
                return Collections.unmodifiableList(((r) this.b).getPublicDependencyList());
            }

            @Override // m04.s
            public j0 getService(int i) {
                return ((r) this.b).getService(i);
            }

            @Override // m04.s
            public int getServiceCount() {
                return ((r) this.b).getServiceCount();
            }

            @Override // m04.s
            public List<j0> getServiceList() {
                return Collections.unmodifiableList(((r) this.b).getServiceList());
            }

            @Override // m04.s
            public n0 getSourceCodeInfo() {
                return ((r) this.b).getSourceCodeInfo();
            }

            @Override // m04.s
            public String getSyntax() {
                return ((r) this.b).getSyntax();
            }

            @Override // m04.s
            public ui1 getSyntaxBytes() {
                return ((r) this.b).getSyntaxBytes();
            }

            @Override // m04.s
            public int getWeakDependency(int i) {
                return ((r) this.b).getWeakDependency(i);
            }

            @Override // m04.s
            public int getWeakDependencyCount() {
                return ((r) this.b).getWeakDependencyCount();
            }

            @Override // m04.s
            public List<Integer> getWeakDependencyList() {
                return Collections.unmodifiableList(((r) this.b).getWeakDependencyList());
            }

            @Override // m04.s
            public boolean hasName() {
                return ((r) this.b).hasName();
            }

            @Override // m04.s
            public boolean hasOptions() {
                return ((r) this.b).hasOptions();
            }

            @Override // m04.s
            public boolean hasPackage() {
                return ((r) this.b).hasPackage();
            }

            @Override // m04.s
            public boolean hasSourceCodeInfo() {
                return ((r) this.b).hasSourceCodeInfo();
            }

            @Override // m04.s
            public boolean hasSyntax() {
                return ((r) this.b).hasSyntax();
            }

            public a mergeOptions(v vVar) {
                e();
                ((r) this.b).mergeOptions(vVar);
                return this;
            }

            public a mergeSourceCodeInfo(n0 n0Var) {
                e();
                ((r) this.b).mergeSourceCodeInfo(n0Var);
                return this;
            }

            public a removeEnumType(int i) {
                e();
                ((r) this.b).removeEnumType(i);
                return this;
            }

            public a removeExtension(int i) {
                e();
                ((r) this.b).removeExtension(i);
                return this;
            }

            public a removeMessageType(int i) {
                e();
                ((r) this.b).removeMessageType(i);
                return this;
            }

            public a removeService(int i) {
                e();
                ((r) this.b).removeService(i);
                return this;
            }

            public a setDependency(int i, String str) {
                e();
                ((r) this.b).setDependency(i, str);
                return this;
            }

            public a setEnumType(int i, d dVar) {
                e();
                ((r) this.b).setEnumType(i, dVar);
                return this;
            }

            public a setExtension(int i, n nVar) {
                e();
                ((r) this.b).setExtension(i, nVar);
                return this;
            }

            public a setMessageType(int i, b bVar) {
                e();
                ((r) this.b).setMessageType(i, bVar);
                return this;
            }

            public a setName(String str) {
                e();
                ((r) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((r) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setOptions(v vVar) {
                e();
                ((r) this.b).setOptions(vVar);
                return this;
            }

            public a setPackage(String str) {
                e();
                ((r) this.b).setPackage(str);
                return this;
            }

            public a setPackageBytes(ui1 ui1Var) {
                e();
                ((r) this.b).setPackageBytes(ui1Var);
                return this;
            }

            public a setPublicDependency(int i, int i2) {
                e();
                ((r) this.b).setPublicDependency(i, i2);
                return this;
            }

            public a setService(int i, j0 j0Var) {
                e();
                ((r) this.b).setService(i, j0Var);
                return this;
            }

            public a setSourceCodeInfo(n0 n0Var) {
                e();
                ((r) this.b).setSourceCodeInfo(n0Var);
                return this;
            }

            public a setSyntax(String str) {
                e();
                ((r) this.b).setSyntax(str);
                return this;
            }

            public a setSyntaxBytes(ui1 ui1Var) {
                e();
                ((r) this.b).setSyntaxBytes(ui1Var);
                return this;
            }

            public a setWeakDependency(int i, int i2) {
                e();
                ((r) this.b).setWeakDependency(i, i2);
                return this;
            }

            private a() {
                super(r.DEFAULT_INSTANCE);
            }

            public a addEnumType(int i, d dVar) {
                e();
                ((r) this.b).addEnumType(i, dVar);
                return this;
            }

            public a addExtension(int i, n nVar) {
                e();
                ((r) this.b).addExtension(i, nVar);
                return this;
            }

            public a addMessageType(int i, b bVar) {
                e();
                ((r) this.b).addMessageType(i, bVar);
                return this;
            }

            public a addService(int i, j0 j0Var) {
                e();
                ((r) this.b).addService(i, j0Var);
                return this;
            }

            public a setEnumType(int i, d.a aVar) {
                e();
                ((r) this.b).setEnumType(i, aVar.build());
                return this;
            }

            public a setExtension(int i, n.a aVar) {
                e();
                ((r) this.b).setExtension(i, aVar.build());
                return this;
            }

            public a setMessageType(int i, b.a aVar) {
                e();
                ((r) this.b).setMessageType(i, aVar.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(v.a aVar) {
                e();
                ((r) this.b).setOptions((v) aVar.build());
                return this;
            }

            public a setService(int i, j0.a aVar) {
                e();
                ((r) this.b).setService(i, aVar.build());
                return this;
            }

            public a setSourceCodeInfo(n0.a aVar) {
                e();
                ((r) this.b).setSourceCodeInfo(aVar.build());
                return this;
            }

            public a addEnumType(d.a aVar) {
                e();
                ((r) this.b).addEnumType(aVar.build());
                return this;
            }

            public a addExtension(n.a aVar) {
                e();
                ((r) this.b).addExtension(aVar.build());
                return this;
            }

            public a addMessageType(b.a aVar) {
                e();
                ((r) this.b).addMessageType(aVar.build());
                return this;
            }

            public a addService(j0.a aVar) {
                e();
                ((r) this.b).addService(aVar.build());
                return this;
            }

            public a addEnumType(int i, d.a aVar) {
                e();
                ((r) this.b).addEnumType(i, aVar.build());
                return this;
            }

            public a addExtension(int i, n.a aVar) {
                e();
                ((r) this.b).addExtension(i, aVar.build());
                return this;
            }

            public a addMessageType(int i, b.a aVar) {
                e();
                ((r) this.b).addMessageType(i, aVar.build());
                return this;
            }

            public a addService(int i, j0.a aVar) {
                e();
                ((r) this.b).addService(i, aVar.build());
                return this;
            }
        }

        static {
            r rVar = new r();
            DEFAULT_INSTANCE = rVar;
            nq6.h0(r.class, rVar);
        }

        private r() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDependency(Iterable<String> iterable) {
            ensureDependencyIsMutable();
            e3.b(iterable, this.dependency_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEnumType(Iterable<? extends d> iterable) {
            ensureEnumTypeIsMutable();
            e3.b(iterable, this.enumType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExtension(Iterable<? extends n> iterable) {
            ensureExtensionIsMutable();
            e3.b(iterable, this.extension_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMessageType(Iterable<? extends b> iterable) {
            ensureMessageTypeIsMutable();
            e3.b(iterable, this.messageType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPublicDependency(Iterable<? extends Integer> iterable) {
            ensurePublicDependencyIsMutable();
            e3.b(iterable, this.publicDependency_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllService(Iterable<? extends j0> iterable) {
            ensureServiceIsMutable();
            e3.b(iterable, this.service_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWeakDependency(Iterable<? extends Integer> iterable) {
            ensureWeakDependencyIsMutable();
            e3.b(iterable, this.weakDependency_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDependency(String str) {
            str.getClass();
            ensureDependencyIsMutable();
            this.dependency_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDependencyBytes(ui1 ui1Var) {
            ensureDependencyIsMutable();
            this.dependency_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(d dVar) {
            dVar.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(n nVar) {
            nVar.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMessageType(b bVar) {
            bVar.getClass();
            ensureMessageTypeIsMutable();
            this.messageType_.add(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPublicDependency(int i) {
            ensurePublicDependencyIsMutable();
            this.publicDependency_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addService(j0 j0Var) {
            j0Var.getClass();
            ensureServiceIsMutable();
            this.service_.add(j0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWeakDependency(int i) {
            ensureWeakDependencyIsMutable();
            this.weakDependency_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDependency() {
            this.dependency_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnumType() {
            this.enumType_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtension() {
            this.extension_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessageType() {
            this.messageType_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackage() {
            this.bitField0_ &= -3;
            this.package_ = getDefaultInstance().getPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPublicDependency() {
            this.publicDependency_ = nq6.v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearService() {
            this.service_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSourceCodeInfo() {
            this.sourceCodeInfo_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyntax() {
            this.bitField0_ &= -17;
            this.syntax_ = getDefaultInstance().getSyntax();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWeakDependency() {
            this.weakDependency_ = nq6.v();
        }

        private void ensureDependencyIsMutable() {
            cx7.k<String> kVar = this.dependency_;
            if (kVar.isModifiable()) {
                return;
            }
            this.dependency_ = nq6.P(kVar);
        }

        private void ensureEnumTypeIsMutable() {
            cx7.k<d> kVar = this.enumType_;
            if (kVar.isModifiable()) {
                return;
            }
            this.enumType_ = nq6.P(kVar);
        }

        private void ensureExtensionIsMutable() {
            cx7.k<n> kVar = this.extension_;
            if (kVar.isModifiable()) {
                return;
            }
            this.extension_ = nq6.P(kVar);
        }

        private void ensureMessageTypeIsMutable() {
            cx7.k<b> kVar = this.messageType_;
            if (kVar.isModifiable()) {
                return;
            }
            this.messageType_ = nq6.P(kVar);
        }

        private void ensurePublicDependencyIsMutable() {
            cx7.h hVar = this.publicDependency_;
            if (hVar.isModifiable()) {
                return;
            }
            this.publicDependency_ = nq6.N(hVar);
        }

        private void ensureServiceIsMutable() {
            cx7.k<j0> kVar = this.service_;
            if (kVar.isModifiable()) {
                return;
            }
            this.service_ = nq6.P(kVar);
        }

        private void ensureWeakDependencyIsMutable() {
            cx7.h hVar = this.weakDependency_;
            if (hVar.isModifiable()) {
                return;
            }
            this.weakDependency_ = nq6.N(hVar);
        }

        public static r getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(v vVar) {
            vVar.getClass();
            v vVar2 = this.options_;
            if (vVar2 == null || vVar2 == v.getDefaultInstance()) {
                this.options_ = vVar;
            } else {
                this.options_ = ((v.a) v.newBuilder(this.options_).mergeFrom(vVar)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSourceCodeInfo(n0 n0Var) {
            n0Var.getClass();
            n0 n0Var2 = this.sourceCodeInfo_;
            if (n0Var2 == null || n0Var2 == n0.getDefaultInstance()) {
                this.sourceCodeInfo_ = n0Var;
            } else {
                this.sourceCodeInfo_ = n0.newBuilder(this.sourceCodeInfo_).mergeFrom(n0Var).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static r parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (r) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static r parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (r) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<r> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEnumType(int i) {
            ensureEnumTypeIsMutable();
            this.enumType_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeExtension(int i) {
            ensureExtensionIsMutable();
            this.extension_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMessageType(int i) {
            ensureMessageTypeIsMutable();
            this.messageType_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeService(int i) {
            ensureServiceIsMutable();
            this.service_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDependency(int i, String str) {
            str.getClass();
            ensureDependencyIsMutable();
            this.dependency_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnumType(int i, d dVar) {
            dVar.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.set(i, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtension(int i, n nVar) {
            nVar.getClass();
            ensureExtensionIsMutable();
            this.extension_.set(i, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageType(int i, b bVar) {
            bVar.getClass();
            ensureMessageTypeIsMutable();
            this.messageType_.set(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ui1 ui1Var) {
            this.name_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(v vVar) {
            vVar.getClass();
            this.options_ = vVar;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackage(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.package_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackageBytes(ui1 ui1Var) {
            this.package_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPublicDependency(int i, int i2) {
            ensurePublicDependencyIsMutable();
            this.publicDependency_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setService(int i, j0 j0Var) {
            j0Var.getClass();
            ensureServiceIsMutable();
            this.service_.set(i, j0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceCodeInfo(n0 n0Var) {
            n0Var.getClass();
            this.sourceCodeInfo_ = n0Var;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyntax(String str) {
            str.getClass();
            this.bitField0_ |= 16;
            this.syntax_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyntaxBytes(ui1 ui1Var) {
            this.syntax_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWeakDependency(int i, int i2) {
            ensureWeakDependencyIsMutable();
            this.weakDependency_.setInt(i, i2);
        }

        @Override // m04.s
        public String getDependency(int i) {
            return this.dependency_.get(i);
        }

        @Override // m04.s
        public ui1 getDependencyBytes(int i) {
            return ui1.copyFromUtf8(this.dependency_.get(i));
        }

        @Override // m04.s
        public int getDependencyCount() {
            return this.dependency_.size();
        }

        @Override // m04.s
        public List<String> getDependencyList() {
            return this.dependency_;
        }

        @Override // m04.s
        public d getEnumType(int i) {
            return this.enumType_.get(i);
        }

        @Override // m04.s
        public int getEnumTypeCount() {
            return this.enumType_.size();
        }

        @Override // m04.s
        public List<d> getEnumTypeList() {
            return this.enumType_;
        }

        public e getEnumTypeOrBuilder(int i) {
            return this.enumType_.get(i);
        }

        public List<? extends e> getEnumTypeOrBuilderList() {
            return this.enumType_;
        }

        @Override // m04.s
        public n getExtension(int i) {
            return this.extension_.get(i);
        }

        @Override // m04.s
        public int getExtensionCount() {
            return this.extension_.size();
        }

        @Override // m04.s
        public List<n> getExtensionList() {
            return this.extension_;
        }

        public o getExtensionOrBuilder(int i) {
            return this.extension_.get(i);
        }

        public List<? extends o> getExtensionOrBuilderList() {
            return this.extension_;
        }

        @Override // m04.s
        public b getMessageType(int i) {
            return this.messageType_.get(i);
        }

        @Override // m04.s
        public int getMessageTypeCount() {
            return this.messageType_.size();
        }

        @Override // m04.s
        public List<b> getMessageTypeList() {
            return this.messageType_;
        }

        public c getMessageTypeOrBuilder(int i) {
            return this.messageType_.get(i);
        }

        public List<? extends c> getMessageTypeOrBuilderList() {
            return this.messageType_;
        }

        @Override // m04.s
        public String getName() {
            return this.name_;
        }

        @Override // m04.s
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // m04.s
        public v getOptions() {
            v vVar = this.options_;
            return vVar == null ? v.getDefaultInstance() : vVar;
        }

        @Override // m04.s
        public String getPackage() {
            return this.package_;
        }

        @Override // m04.s
        public ui1 getPackageBytes() {
            return ui1.copyFromUtf8(this.package_);
        }

        @Override // m04.s
        public int getPublicDependency(int i) {
            return this.publicDependency_.getInt(i);
        }

        @Override // m04.s
        public int getPublicDependencyCount() {
            return this.publicDependency_.size();
        }

        @Override // m04.s
        public List<Integer> getPublicDependencyList() {
            return this.publicDependency_;
        }

        @Override // m04.s
        public j0 getService(int i) {
            return this.service_.get(i);
        }

        @Override // m04.s
        public int getServiceCount() {
            return this.service_.size();
        }

        @Override // m04.s
        public List<j0> getServiceList() {
            return this.service_;
        }

        public k0 getServiceOrBuilder(int i) {
            return this.service_.get(i);
        }

        public List<? extends k0> getServiceOrBuilderList() {
            return this.service_;
        }

        @Override // m04.s
        public n0 getSourceCodeInfo() {
            n0 n0Var = this.sourceCodeInfo_;
            return n0Var == null ? n0.getDefaultInstance() : n0Var;
        }

        @Override // m04.s
        public String getSyntax() {
            return this.syntax_;
        }

        @Override // m04.s
        public ui1 getSyntaxBytes() {
            return ui1.copyFromUtf8(this.syntax_);
        }

        @Override // m04.s
        public int getWeakDependency(int i) {
            return this.weakDependency_.getInt(i);
        }

        @Override // m04.s
        public int getWeakDependencyCount() {
            return this.weakDependency_.size();
        }

        @Override // m04.s
        public List<Integer> getWeakDependencyList() {
            return this.weakDependency_;
        }

        @Override // m04.s
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.s
        public boolean hasOptions() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // m04.s
        public boolean hasPackage() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // m04.s
        public boolean hasSourceCodeInfo() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // m04.s
        public boolean hasSyntax() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new r();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0007\u0005\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004Л\u0005Л\u0006Л\u0007Л\bᐉ\u0002\tဉ\u0003\n\u0016\u000b\u0016\fဈ\u0004", new Object[]{"bitField0_", "name_", "package_", "dependency_", "messageType_", b.class, "enumType_", d.class, "service_", j0.class, "extension_", n.class, "options_", "sourceCodeInfo_", "publicDependency_", "weakDependency_", "syntax_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<r> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (r.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(r rVar) {
            return DEFAULT_INSTANCE.o(rVar);
        }

        public static r parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (r) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static r parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (r) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static r parseFrom(ui1 ui1Var) throws j18 {
            return (r) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(int i, d dVar) {
            dVar.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(i, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(int i, n nVar) {
            nVar.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(i, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMessageType(int i, b bVar) {
            bVar.getClass();
            ensureMessageTypeIsMutable();
            this.messageType_.add(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addService(int i, j0 j0Var) {
            j0Var.getClass();
            ensureServiceIsMutable();
            this.service_.add(i, j0Var);
        }

        public static r parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (r) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static r parseFrom(byte[] bArr) throws j18 {
            return (r) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static r parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (r) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static r parseFrom(InputStream inputStream) throws IOException {
            return (r) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static r parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (r) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static r parseFrom(o42 o42Var) throws IOException {
            return (r) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static r parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (r) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface s extends nca {
        String getDependency(int i);

        ui1 getDependencyBytes(int i);

        int getDependencyCount();

        List<String> getDependencyList();

        d getEnumType(int i);

        int getEnumTypeCount();

        List<d> getEnumTypeList();

        n getExtension(int i);

        int getExtensionCount();

        List<n> getExtensionList();

        b getMessageType(int i);

        int getMessageTypeCount();

        List<b> getMessageTypeList();

        String getName();

        ui1 getNameBytes();

        v getOptions();

        String getPackage();

        ui1 getPackageBytes();

        int getPublicDependency(int i);

        int getPublicDependencyCount();

        List<Integer> getPublicDependencyList();

        j0 getService(int i);

        int getServiceCount();

        List<j0> getServiceList();

        n0 getSourceCodeInfo();

        String getSyntax();

        ui1 getSyntaxBytes();

        int getWeakDependency(int i);

        int getWeakDependencyCount();

        List<Integer> getWeakDependencyList();

        boolean hasName();

        boolean hasOptions();

        boolean hasPackage();

        boolean hasSourceCodeInfo();

        boolean hasSyntax();
    }

    public static final class t extends nq6<t, a> implements u {
        private static final t DEFAULT_INSTANCE;
        public static final int FILE_FIELD_NUMBER = 1;
        private static volatile y0c<t> PARSER;
        private byte memoizedIsInitialized = 2;
        private cx7.k<r> file_ = nq6.x();

        public static final class a extends nq6.b<t, a> implements u {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllFile(Iterable<? extends r> iterable) {
                e();
                ((t) this.b).addAllFile(iterable);
                return this;
            }

            public a addFile(r rVar) {
                e();
                ((t) this.b).addFile(rVar);
                return this;
            }

            public a clearFile() {
                e();
                ((t) this.b).clearFile();
                return this;
            }

            @Override // m04.u
            public r getFile(int i) {
                return ((t) this.b).getFile(i);
            }

            @Override // m04.u
            public int getFileCount() {
                return ((t) this.b).getFileCount();
            }

            @Override // m04.u
            public List<r> getFileList() {
                return Collections.unmodifiableList(((t) this.b).getFileList());
            }

            public a removeFile(int i) {
                e();
                ((t) this.b).removeFile(i);
                return this;
            }

            public a setFile(int i, r rVar) {
                e();
                ((t) this.b).setFile(i, rVar);
                return this;
            }

            private a() {
                super(t.DEFAULT_INSTANCE);
            }

            public a addFile(int i, r rVar) {
                e();
                ((t) this.b).addFile(i, rVar);
                return this;
            }

            public a setFile(int i, r.a aVar) {
                e();
                ((t) this.b).setFile(i, aVar.build());
                return this;
            }

            public a addFile(r.a aVar) {
                e();
                ((t) this.b).addFile(aVar.build());
                return this;
            }

            public a addFile(int i, r.a aVar) {
                e();
                ((t) this.b).addFile(i, aVar.build());
                return this;
            }
        }

        static {
            t tVar = new t();
            DEFAULT_INSTANCE = tVar;
            nq6.h0(t.class, tVar);
        }

        private t() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllFile(Iterable<? extends r> iterable) {
            ensureFileIsMutable();
            e3.b(iterable, this.file_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFile(r rVar) {
            rVar.getClass();
            ensureFileIsMutable();
            this.file_.add(rVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFile() {
            this.file_ = nq6.x();
        }

        private void ensureFileIsMutable() {
            cx7.k<r> kVar = this.file_;
            if (kVar.isModifiable()) {
                return;
            }
            this.file_ = nq6.P(kVar);
        }

        public static t getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static t parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (t) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static t parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (t) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<t> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeFile(int i) {
            ensureFileIsMutable();
            this.file_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFile(int i, r rVar) {
            rVar.getClass();
            ensureFileIsMutable();
            this.file_.set(i, rVar);
        }

        @Override // m04.u
        public r getFile(int i) {
            return this.file_.get(i);
        }

        @Override // m04.u
        public int getFileCount() {
            return this.file_.size();
        }

        @Override // m04.u
        public List<r> getFileList() {
            return this.file_;
        }

        public s getFileOrBuilder(int i) {
            return this.file_.get(i);
        }

        public List<? extends s> getFileOrBuilderList() {
            return this.file_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new t();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"file_", r.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<t> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (t.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(t tVar) {
            return DEFAULT_INSTANCE.o(tVar);
        }

        public static t parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (t) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static t parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (t) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static t parseFrom(ui1 ui1Var) throws j18 {
            return (t) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFile(int i, r rVar) {
            rVar.getClass();
            ensureFileIsMutable();
            this.file_.add(i, rVar);
        }

        public static t parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (t) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static t parseFrom(byte[] bArr) throws j18 {
            return (t) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static t parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (t) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static t parseFrom(InputStream inputStream) throws IOException {
            return (t) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static t parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (t) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static t parseFrom(o42 o42Var) throws IOException {
            return (t) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static t parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (t) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface u extends nca {
        r getFile(int i);

        int getFileCount();

        List<r> getFileList();
    }

    public static final class v extends nq6.e<v, a> implements w {
        public static final int CC_ENABLE_ARENAS_FIELD_NUMBER = 31;
        public static final int CC_GENERIC_SERVICES_FIELD_NUMBER = 16;
        public static final int CSHARP_NAMESPACE_FIELD_NUMBER = 37;
        private static final v DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 23;
        public static final int GO_PACKAGE_FIELD_NUMBER = 11;
        public static final int JAVA_GENERATE_EQUALS_AND_HASH_FIELD_NUMBER = 20;
        public static final int JAVA_GENERIC_SERVICES_FIELD_NUMBER = 17;
        public static final int JAVA_MULTIPLE_FILES_FIELD_NUMBER = 10;
        public static final int JAVA_OUTER_CLASSNAME_FIELD_NUMBER = 8;
        public static final int JAVA_PACKAGE_FIELD_NUMBER = 1;
        public static final int JAVA_STRING_CHECK_UTF8_FIELD_NUMBER = 27;
        public static final int OBJC_CLASS_PREFIX_FIELD_NUMBER = 36;
        public static final int OPTIMIZE_FOR_FIELD_NUMBER = 9;
        private static volatile y0c<v> PARSER = null;
        public static final int PHP_CLASS_PREFIX_FIELD_NUMBER = 40;
        public static final int PHP_GENERIC_SERVICES_FIELD_NUMBER = 42;
        public static final int PHP_METADATA_NAMESPACE_FIELD_NUMBER = 44;
        public static final int PHP_NAMESPACE_FIELD_NUMBER = 41;
        public static final int PY_GENERIC_SERVICES_FIELD_NUMBER = 18;
        public static final int RUBY_PACKAGE_FIELD_NUMBER = 45;
        public static final int SWIFT_PREFIX_FIELD_NUMBER = 39;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean ccGenericServices_;
        private boolean deprecated_;
        private boolean javaGenerateEqualsAndHash_;
        private boolean javaGenericServices_;
        private boolean javaMultipleFiles_;
        private boolean javaStringCheckUtf8_;
        private boolean phpGenericServices_;
        private boolean pyGenericServices_;
        private byte memoizedIsInitialized = 2;
        private String javaPackage_ = "";
        private String javaOuterClassname_ = "";
        private int optimizeFor_ = 1;
        private String goPackage_ = "";
        private boolean ccEnableArenas_ = true;
        private String objcClassPrefix_ = "";
        private String csharpNamespace_ = "";
        private String swiftPrefix_ = "";
        private String phpClassPrefix_ = "";
        private String phpNamespace_ = "";
        private String phpMetadataNamespace_ = "";
        private String rubyPackage_ = "";
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<v, a> implements w {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((v) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((v) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearCcEnableArenas() {
                e();
                ((v) this.b).clearCcEnableArenas();
                return this;
            }

            public a clearCcGenericServices() {
                e();
                ((v) this.b).clearCcGenericServices();
                return this;
            }

            public a clearCsharpNamespace() {
                e();
                ((v) this.b).clearCsharpNamespace();
                return this;
            }

            public a clearDeprecated() {
                e();
                ((v) this.b).clearDeprecated();
                return this;
            }

            public a clearGoPackage() {
                e();
                ((v) this.b).clearGoPackage();
                return this;
            }

            @Deprecated
            public a clearJavaGenerateEqualsAndHash() {
                e();
                ((v) this.b).clearJavaGenerateEqualsAndHash();
                return this;
            }

            public a clearJavaGenericServices() {
                e();
                ((v) this.b).clearJavaGenericServices();
                return this;
            }

            public a clearJavaMultipleFiles() {
                e();
                ((v) this.b).clearJavaMultipleFiles();
                return this;
            }

            public a clearJavaOuterClassname() {
                e();
                ((v) this.b).clearJavaOuterClassname();
                return this;
            }

            public a clearJavaPackage() {
                e();
                ((v) this.b).clearJavaPackage();
                return this;
            }

            public a clearJavaStringCheckUtf8() {
                e();
                ((v) this.b).clearJavaStringCheckUtf8();
                return this;
            }

            public a clearObjcClassPrefix() {
                e();
                ((v) this.b).clearObjcClassPrefix();
                return this;
            }

            public a clearOptimizeFor() {
                e();
                ((v) this.b).clearOptimizeFor();
                return this;
            }

            public a clearPhpClassPrefix() {
                e();
                ((v) this.b).clearPhpClassPrefix();
                return this;
            }

            public a clearPhpGenericServices() {
                e();
                ((v) this.b).clearPhpGenericServices();
                return this;
            }

            public a clearPhpMetadataNamespace() {
                e();
                ((v) this.b).clearPhpMetadataNamespace();
                return this;
            }

            public a clearPhpNamespace() {
                e();
                ((v) this.b).clearPhpNamespace();
                return this;
            }

            public a clearPyGenericServices() {
                e();
                ((v) this.b).clearPyGenericServices();
                return this;
            }

            public a clearRubyPackage() {
                e();
                ((v) this.b).clearRubyPackage();
                return this;
            }

            public a clearSwiftPrefix() {
                e();
                ((v) this.b).clearSwiftPrefix();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((v) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.w
            public boolean getCcEnableArenas() {
                return ((v) this.b).getCcEnableArenas();
            }

            @Override // m04.w
            public boolean getCcGenericServices() {
                return ((v) this.b).getCcGenericServices();
            }

            @Override // m04.w
            public String getCsharpNamespace() {
                return ((v) this.b).getCsharpNamespace();
            }

            @Override // m04.w
            public ui1 getCsharpNamespaceBytes() {
                return ((v) this.b).getCsharpNamespaceBytes();
            }

            @Override // m04.w
            public boolean getDeprecated() {
                return ((v) this.b).getDeprecated();
            }

            @Override // m04.w
            public String getGoPackage() {
                return ((v) this.b).getGoPackage();
            }

            @Override // m04.w
            public ui1 getGoPackageBytes() {
                return ((v) this.b).getGoPackageBytes();
            }

            @Override // m04.w
            @Deprecated
            public boolean getJavaGenerateEqualsAndHash() {
                return ((v) this.b).getJavaGenerateEqualsAndHash();
            }

            @Override // m04.w
            public boolean getJavaGenericServices() {
                return ((v) this.b).getJavaGenericServices();
            }

            @Override // m04.w
            public boolean getJavaMultipleFiles() {
                return ((v) this.b).getJavaMultipleFiles();
            }

            @Override // m04.w
            public String getJavaOuterClassname() {
                return ((v) this.b).getJavaOuterClassname();
            }

            @Override // m04.w
            public ui1 getJavaOuterClassnameBytes() {
                return ((v) this.b).getJavaOuterClassnameBytes();
            }

            @Override // m04.w
            public String getJavaPackage() {
                return ((v) this.b).getJavaPackage();
            }

            @Override // m04.w
            public ui1 getJavaPackageBytes() {
                return ((v) this.b).getJavaPackageBytes();
            }

            @Override // m04.w
            public boolean getJavaStringCheckUtf8() {
                return ((v) this.b).getJavaStringCheckUtf8();
            }

            @Override // m04.w
            public String getObjcClassPrefix() {
                return ((v) this.b).getObjcClassPrefix();
            }

            @Override // m04.w
            public ui1 getObjcClassPrefixBytes() {
                return ((v) this.b).getObjcClassPrefixBytes();
            }

            @Override // m04.w
            public b getOptimizeFor() {
                return ((v) this.b).getOptimizeFor();
            }

            @Override // m04.w
            public String getPhpClassPrefix() {
                return ((v) this.b).getPhpClassPrefix();
            }

            @Override // m04.w
            public ui1 getPhpClassPrefixBytes() {
                return ((v) this.b).getPhpClassPrefixBytes();
            }

            @Override // m04.w
            public boolean getPhpGenericServices() {
                return ((v) this.b).getPhpGenericServices();
            }

            @Override // m04.w
            public String getPhpMetadataNamespace() {
                return ((v) this.b).getPhpMetadataNamespace();
            }

            @Override // m04.w
            public ui1 getPhpMetadataNamespaceBytes() {
                return ((v) this.b).getPhpMetadataNamespaceBytes();
            }

            @Override // m04.w
            public String getPhpNamespace() {
                return ((v) this.b).getPhpNamespace();
            }

            @Override // m04.w
            public ui1 getPhpNamespaceBytes() {
                return ((v) this.b).getPhpNamespaceBytes();
            }

            @Override // m04.w
            public boolean getPyGenericServices() {
                return ((v) this.b).getPyGenericServices();
            }

            @Override // m04.w
            public String getRubyPackage() {
                return ((v) this.b).getRubyPackage();
            }

            @Override // m04.w
            public ui1 getRubyPackageBytes() {
                return ((v) this.b).getRubyPackageBytes();
            }

            @Override // m04.w
            public String getSwiftPrefix() {
                return ((v) this.b).getSwiftPrefix();
            }

            @Override // m04.w
            public ui1 getSwiftPrefixBytes() {
                return ((v) this.b).getSwiftPrefixBytes();
            }

            @Override // m04.w
            public p0 getUninterpretedOption(int i) {
                return ((v) this.b).getUninterpretedOption(i);
            }

            @Override // m04.w
            public int getUninterpretedOptionCount() {
                return ((v) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.w
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((v) this.b).getUninterpretedOptionList());
            }

            @Override // m04.w
            public boolean hasCcEnableArenas() {
                return ((v) this.b).hasCcEnableArenas();
            }

            @Override // m04.w
            public boolean hasCcGenericServices() {
                return ((v) this.b).hasCcGenericServices();
            }

            @Override // m04.w
            public boolean hasCsharpNamespace() {
                return ((v) this.b).hasCsharpNamespace();
            }

            @Override // m04.w
            public boolean hasDeprecated() {
                return ((v) this.b).hasDeprecated();
            }

            @Override // m04.w
            public boolean hasGoPackage() {
                return ((v) this.b).hasGoPackage();
            }

            @Override // m04.w
            @Deprecated
            public boolean hasJavaGenerateEqualsAndHash() {
                return ((v) this.b).hasJavaGenerateEqualsAndHash();
            }

            @Override // m04.w
            public boolean hasJavaGenericServices() {
                return ((v) this.b).hasJavaGenericServices();
            }

            @Override // m04.w
            public boolean hasJavaMultipleFiles() {
                return ((v) this.b).hasJavaMultipleFiles();
            }

            @Override // m04.w
            public boolean hasJavaOuterClassname() {
                return ((v) this.b).hasJavaOuterClassname();
            }

            @Override // m04.w
            public boolean hasJavaPackage() {
                return ((v) this.b).hasJavaPackage();
            }

            @Override // m04.w
            public boolean hasJavaStringCheckUtf8() {
                return ((v) this.b).hasJavaStringCheckUtf8();
            }

            @Override // m04.w
            public boolean hasObjcClassPrefix() {
                return ((v) this.b).hasObjcClassPrefix();
            }

            @Override // m04.w
            public boolean hasOptimizeFor() {
                return ((v) this.b).hasOptimizeFor();
            }

            @Override // m04.w
            public boolean hasPhpClassPrefix() {
                return ((v) this.b).hasPhpClassPrefix();
            }

            @Override // m04.w
            public boolean hasPhpGenericServices() {
                return ((v) this.b).hasPhpGenericServices();
            }

            @Override // m04.w
            public boolean hasPhpMetadataNamespace() {
                return ((v) this.b).hasPhpMetadataNamespace();
            }

            @Override // m04.w
            public boolean hasPhpNamespace() {
                return ((v) this.b).hasPhpNamespace();
            }

            @Override // m04.w
            public boolean hasPyGenericServices() {
                return ((v) this.b).hasPyGenericServices();
            }

            @Override // m04.w
            public boolean hasRubyPackage() {
                return ((v) this.b).hasRubyPackage();
            }

            @Override // m04.w
            public boolean hasSwiftPrefix() {
                return ((v) this.b).hasSwiftPrefix();
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((v) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setCcEnableArenas(boolean z) {
                e();
                ((v) this.b).setCcEnableArenas(z);
                return this;
            }

            public a setCcGenericServices(boolean z) {
                e();
                ((v) this.b).setCcGenericServices(z);
                return this;
            }

            public a setCsharpNamespace(String str) {
                e();
                ((v) this.b).setCsharpNamespace(str);
                return this;
            }

            public a setCsharpNamespaceBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setCsharpNamespaceBytes(ui1Var);
                return this;
            }

            public a setDeprecated(boolean z) {
                e();
                ((v) this.b).setDeprecated(z);
                return this;
            }

            public a setGoPackage(String str) {
                e();
                ((v) this.b).setGoPackage(str);
                return this;
            }

            public a setGoPackageBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setGoPackageBytes(ui1Var);
                return this;
            }

            @Deprecated
            public a setJavaGenerateEqualsAndHash(boolean z) {
                e();
                ((v) this.b).setJavaGenerateEqualsAndHash(z);
                return this;
            }

            public a setJavaGenericServices(boolean z) {
                e();
                ((v) this.b).setJavaGenericServices(z);
                return this;
            }

            public a setJavaMultipleFiles(boolean z) {
                e();
                ((v) this.b).setJavaMultipleFiles(z);
                return this;
            }

            public a setJavaOuterClassname(String str) {
                e();
                ((v) this.b).setJavaOuterClassname(str);
                return this;
            }

            public a setJavaOuterClassnameBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setJavaOuterClassnameBytes(ui1Var);
                return this;
            }

            public a setJavaPackage(String str) {
                e();
                ((v) this.b).setJavaPackage(str);
                return this;
            }

            public a setJavaPackageBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setJavaPackageBytes(ui1Var);
                return this;
            }

            public a setJavaStringCheckUtf8(boolean z) {
                e();
                ((v) this.b).setJavaStringCheckUtf8(z);
                return this;
            }

            public a setObjcClassPrefix(String str) {
                e();
                ((v) this.b).setObjcClassPrefix(str);
                return this;
            }

            public a setObjcClassPrefixBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setObjcClassPrefixBytes(ui1Var);
                return this;
            }

            public a setOptimizeFor(b bVar) {
                e();
                ((v) this.b).setOptimizeFor(bVar);
                return this;
            }

            public a setPhpClassPrefix(String str) {
                e();
                ((v) this.b).setPhpClassPrefix(str);
                return this;
            }

            public a setPhpClassPrefixBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setPhpClassPrefixBytes(ui1Var);
                return this;
            }

            public a setPhpGenericServices(boolean z) {
                e();
                ((v) this.b).setPhpGenericServices(z);
                return this;
            }

            public a setPhpMetadataNamespace(String str) {
                e();
                ((v) this.b).setPhpMetadataNamespace(str);
                return this;
            }

            public a setPhpMetadataNamespaceBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setPhpMetadataNamespaceBytes(ui1Var);
                return this;
            }

            public a setPhpNamespace(String str) {
                e();
                ((v) this.b).setPhpNamespace(str);
                return this;
            }

            public a setPhpNamespaceBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setPhpNamespaceBytes(ui1Var);
                return this;
            }

            public a setPyGenericServices(boolean z) {
                e();
                ((v) this.b).setPyGenericServices(z);
                return this;
            }

            public a setRubyPackage(String str) {
                e();
                ((v) this.b).setRubyPackage(str);
                return this;
            }

            public a setRubyPackageBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setRubyPackageBytes(ui1Var);
                return this;
            }

            public a setSwiftPrefix(String str) {
                e();
                ((v) this.b).setSwiftPrefix(str);
                return this;
            }

            public a setSwiftPrefixBytes(ui1 ui1Var) {
                e();
                ((v) this.b).setSwiftPrefixBytes(ui1Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((v) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(v.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((v) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((v) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((v) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((v) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        public enum b implements cx7.d {
            SPEED(1),
            CODE_SIZE(2),
            LITE_RUNTIME(3);

            public static final cx7.e<b> C = new a();
            public static final int e = 1;
            public static final int f = 2;
            public static final int m = 3;
            public final int a;

            public class a implements cx7.e<b> {
                @Override // cx7.e
                public b findValueByNumber(int i) {
                    return b.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: m04$v$b$b, reason: collision with other inner class name */
            public static final class C0521b implements cx7.f {
                public static final cx7.f a = new C0521b();

                private C0521b() {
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
                if (i == 1) {
                    return SPEED;
                }
                if (i == 2) {
                    return CODE_SIZE;
                }
                if (i != 3) {
                    return null;
                }
                return LITE_RUNTIME;
            }

            public static cx7.e<b> internalGetValueMap() {
                return C;
            }

            public static cx7.f internalGetVerifier() {
                return C0521b.a;
            }

            @Override // cx7.d
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            v vVar = new v();
            DEFAULT_INSTANCE = vVar;
            nq6.h0(v.class, vVar);
        }

        private v() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCcEnableArenas() {
            this.bitField0_ &= -4097;
            this.ccEnableArenas_ = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCcGenericServices() {
            this.bitField0_ &= -129;
            this.ccGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCsharpNamespace() {
            this.bitField0_ &= -16385;
            this.csharpNamespace_ = getDefaultInstance().getCsharpNamespace();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -2049;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGoPackage() {
            this.bitField0_ &= -65;
            this.goPackage_ = getDefaultInstance().getGoPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaGenerateEqualsAndHash() {
            this.bitField0_ &= -9;
            this.javaGenerateEqualsAndHash_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaGenericServices() {
            this.bitField0_ &= -257;
            this.javaGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaMultipleFiles() {
            this.bitField0_ &= -5;
            this.javaMultipleFiles_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaOuterClassname() {
            this.bitField0_ &= -3;
            this.javaOuterClassname_ = getDefaultInstance().getJavaOuterClassname();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaPackage() {
            this.bitField0_ &= -2;
            this.javaPackage_ = getDefaultInstance().getJavaPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaStringCheckUtf8() {
            this.bitField0_ &= -17;
            this.javaStringCheckUtf8_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearObjcClassPrefix() {
            this.bitField0_ &= -8193;
            this.objcClassPrefix_ = getDefaultInstance().getObjcClassPrefix();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptimizeFor() {
            this.bitField0_ &= -33;
            this.optimizeFor_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhpClassPrefix() {
            this.bitField0_ &= -65537;
            this.phpClassPrefix_ = getDefaultInstance().getPhpClassPrefix();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhpGenericServices() {
            this.bitField0_ &= -1025;
            this.phpGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhpMetadataNamespace() {
            this.bitField0_ &= -262145;
            this.phpMetadataNamespace_ = getDefaultInstance().getPhpMetadataNamespace();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhpNamespace() {
            this.bitField0_ &= -131073;
            this.phpNamespace_ = getDefaultInstance().getPhpNamespace();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPyGenericServices() {
            this.bitField0_ &= -513;
            this.pyGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRubyPackage() {
            this.bitField0_ &= -524289;
            this.rubyPackage_ = getDefaultInstance().getRubyPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSwiftPrefix() {
            this.bitField0_ &= -32769;
            this.swiftPrefix_ = getDefaultInstance().getSwiftPrefix();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static v getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static v parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (v) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static v parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (v) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<v> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCcEnableArenas(boolean z) {
            this.bitField0_ |= 4096;
            this.ccEnableArenas_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCcGenericServices(boolean z) {
            this.bitField0_ |= 128;
            this.ccGenericServices_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCsharpNamespace(String str) {
            str.getClass();
            this.bitField0_ |= 16384;
            this.csharpNamespace_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCsharpNamespaceBytes(ui1 ui1Var) {
            this.csharpNamespace_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 16384;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean z) {
            this.bitField0_ |= 2048;
            this.deprecated_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGoPackage(String str) {
            str.getClass();
            this.bitField0_ |= 64;
            this.goPackage_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGoPackageBytes(ui1 ui1Var) {
            this.goPackage_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaGenerateEqualsAndHash(boolean z) {
            this.bitField0_ |= 8;
            this.javaGenerateEqualsAndHash_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaGenericServices(boolean z) {
            this.bitField0_ |= 256;
            this.javaGenericServices_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaMultipleFiles(boolean z) {
            this.bitField0_ |= 4;
            this.javaMultipleFiles_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaOuterClassname(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.javaOuterClassname_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaOuterClassnameBytes(ui1 ui1Var) {
            this.javaOuterClassname_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaPackage(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.javaPackage_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaPackageBytes(ui1 ui1Var) {
            this.javaPackage_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaStringCheckUtf8(boolean z) {
            this.bitField0_ |= 16;
            this.javaStringCheckUtf8_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setObjcClassPrefix(String str) {
            str.getClass();
            this.bitField0_ |= 8192;
            this.objcClassPrefix_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setObjcClassPrefixBytes(ui1 ui1Var) {
            this.objcClassPrefix_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 8192;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptimizeFor(b bVar) {
            this.optimizeFor_ = bVar.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpClassPrefix(String str) {
            str.getClass();
            this.bitField0_ |= 65536;
            this.phpClassPrefix_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpClassPrefixBytes(ui1 ui1Var) {
            this.phpClassPrefix_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 65536;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpGenericServices(boolean z) {
            this.bitField0_ |= 1024;
            this.phpGenericServices_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpMetadataNamespace(String str) {
            str.getClass();
            this.bitField0_ |= 262144;
            this.phpMetadataNamespace_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpMetadataNamespaceBytes(ui1 ui1Var) {
            this.phpMetadataNamespace_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 262144;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpNamespace(String str) {
            str.getClass();
            this.bitField0_ |= 131072;
            this.phpNamespace_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpNamespaceBytes(ui1 ui1Var) {
            this.phpNamespace_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 131072;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPyGenericServices(boolean z) {
            this.bitField0_ |= 512;
            this.pyGenericServices_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRubyPackage(String str) {
            str.getClass();
            this.bitField0_ |= 524288;
            this.rubyPackage_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRubyPackageBytes(ui1 ui1Var) {
            this.rubyPackage_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 524288;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSwiftPrefix(String str) {
            str.getClass();
            this.bitField0_ |= 32768;
            this.swiftPrefix_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSwiftPrefixBytes(ui1 ui1Var) {
            this.swiftPrefix_ = ui1Var.toStringUtf8();
            this.bitField0_ |= 32768;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.w
        public boolean getCcEnableArenas() {
            return this.ccEnableArenas_;
        }

        @Override // m04.w
        public boolean getCcGenericServices() {
            return this.ccGenericServices_;
        }

        @Override // m04.w
        public String getCsharpNamespace() {
            return this.csharpNamespace_;
        }

        @Override // m04.w
        public ui1 getCsharpNamespaceBytes() {
            return ui1.copyFromUtf8(this.csharpNamespace_);
        }

        @Override // m04.w
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // m04.w
        public String getGoPackage() {
            return this.goPackage_;
        }

        @Override // m04.w
        public ui1 getGoPackageBytes() {
            return ui1.copyFromUtf8(this.goPackage_);
        }

        @Override // m04.w
        @Deprecated
        public boolean getJavaGenerateEqualsAndHash() {
            return this.javaGenerateEqualsAndHash_;
        }

        @Override // m04.w
        public boolean getJavaGenericServices() {
            return this.javaGenericServices_;
        }

        @Override // m04.w
        public boolean getJavaMultipleFiles() {
            return this.javaMultipleFiles_;
        }

        @Override // m04.w
        public String getJavaOuterClassname() {
            return this.javaOuterClassname_;
        }

        @Override // m04.w
        public ui1 getJavaOuterClassnameBytes() {
            return ui1.copyFromUtf8(this.javaOuterClassname_);
        }

        @Override // m04.w
        public String getJavaPackage() {
            return this.javaPackage_;
        }

        @Override // m04.w
        public ui1 getJavaPackageBytes() {
            return ui1.copyFromUtf8(this.javaPackage_);
        }

        @Override // m04.w
        public boolean getJavaStringCheckUtf8() {
            return this.javaStringCheckUtf8_;
        }

        @Override // m04.w
        public String getObjcClassPrefix() {
            return this.objcClassPrefix_;
        }

        @Override // m04.w
        public ui1 getObjcClassPrefixBytes() {
            return ui1.copyFromUtf8(this.objcClassPrefix_);
        }

        @Override // m04.w
        public b getOptimizeFor() {
            b bVarForNumber = b.forNumber(this.optimizeFor_);
            return bVarForNumber == null ? b.SPEED : bVarForNumber;
        }

        @Override // m04.w
        public String getPhpClassPrefix() {
            return this.phpClassPrefix_;
        }

        @Override // m04.w
        public ui1 getPhpClassPrefixBytes() {
            return ui1.copyFromUtf8(this.phpClassPrefix_);
        }

        @Override // m04.w
        public boolean getPhpGenericServices() {
            return this.phpGenericServices_;
        }

        @Override // m04.w
        public String getPhpMetadataNamespace() {
            return this.phpMetadataNamespace_;
        }

        @Override // m04.w
        public ui1 getPhpMetadataNamespaceBytes() {
            return ui1.copyFromUtf8(this.phpMetadataNamespace_);
        }

        @Override // m04.w
        public String getPhpNamespace() {
            return this.phpNamespace_;
        }

        @Override // m04.w
        public ui1 getPhpNamespaceBytes() {
            return ui1.copyFromUtf8(this.phpNamespace_);
        }

        @Override // m04.w
        public boolean getPyGenericServices() {
            return this.pyGenericServices_;
        }

        @Override // m04.w
        public String getRubyPackage() {
            return this.rubyPackage_;
        }

        @Override // m04.w
        public ui1 getRubyPackageBytes() {
            return ui1.copyFromUtf8(this.rubyPackage_);
        }

        @Override // m04.w
        public String getSwiftPrefix() {
            return this.swiftPrefix_;
        }

        @Override // m04.w
        public ui1 getSwiftPrefixBytes() {
            return ui1.copyFromUtf8(this.swiftPrefix_);
        }

        @Override // m04.w
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.w
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.w
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // m04.w
        public boolean hasCcEnableArenas() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // m04.w
        public boolean hasCcGenericServices() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // m04.w
        public boolean hasCsharpNamespace() {
            return (this.bitField0_ & 16384) != 0;
        }

        @Override // m04.w
        public boolean hasDeprecated() {
            return (this.bitField0_ & 2048) != 0;
        }

        @Override // m04.w
        public boolean hasGoPackage() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // m04.w
        @Deprecated
        public boolean hasJavaGenerateEqualsAndHash() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // m04.w
        public boolean hasJavaGenericServices() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // m04.w
        public boolean hasJavaMultipleFiles() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // m04.w
        public boolean hasJavaOuterClassname() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // m04.w
        public boolean hasJavaPackage() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.w
        public boolean hasJavaStringCheckUtf8() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // m04.w
        public boolean hasObjcClassPrefix() {
            return (this.bitField0_ & 8192) != 0;
        }

        @Override // m04.w
        public boolean hasOptimizeFor() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // m04.w
        public boolean hasPhpClassPrefix() {
            return (this.bitField0_ & 65536) != 0;
        }

        @Override // m04.w
        public boolean hasPhpGenericServices() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // m04.w
        public boolean hasPhpMetadataNamespace() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // m04.w
        public boolean hasPhpNamespace() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // m04.w
        public boolean hasPyGenericServices() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // m04.w
        public boolean hasRubyPackage() {
            return (this.bitField0_ & 524288) != 0;
        }

        @Override // m04.w
        public boolean hasSwiftPrefix() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new v();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0015\u0000\u0001\u0001ϧ\u0015\u0000\u0001\u0001\u0001ဈ\u0000\bဈ\u0001\t᠌\u0005\nဇ\u0002\u000bဈ\u0006\u0010ဇ\u0007\u0011ဇ\b\u0012ဇ\t\u0014ဇ\u0003\u0017ဇ\u000b\u001bဇ\u0004\u001fဇ\f$ဈ\r%ဈ\u000e'ဈ\u000f(ဈ\u0010)ဈ\u0011*ဇ\n,ဈ\u0012-ဈ\u0013ϧЛ", new Object[]{"bitField0_", "javaPackage_", "javaOuterClassname_", "optimizeFor_", b.internalGetVerifier(), "javaMultipleFiles_", "goPackage_", "ccGenericServices_", "javaGenericServices_", "pyGenericServices_", "javaGenerateEqualsAndHash_", "deprecated_", "javaStringCheckUtf8_", "ccEnableArenas_", "objcClassPrefix_", "csharpNamespace_", "swiftPrefix_", "phpClassPrefix_", "phpNamespace_", "phpGenericServices_", "phpMetadataNamespace_", "rubyPackage_", "uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<v> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (v.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(v vVar) {
            return (a) DEFAULT_INSTANCE.o(vVar);
        }

        public static v parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (v) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static v parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (v) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static v parseFrom(ui1 ui1Var) throws j18 {
            return (v) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static v parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (v) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static v parseFrom(byte[] bArr) throws j18 {
            return (v) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static v parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (v) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static v parseFrom(InputStream inputStream) throws IOException {
            return (v) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static v parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (v) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static v parseFrom(o42 o42Var) throws IOException {
            return (v) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static v parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (v) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface w extends nq6.f<v, v.a> {
        boolean getCcEnableArenas();

        boolean getCcGenericServices();

        String getCsharpNamespace();

        ui1 getCsharpNamespaceBytes();

        boolean getDeprecated();

        String getGoPackage();

        ui1 getGoPackageBytes();

        @Deprecated
        boolean getJavaGenerateEqualsAndHash();

        boolean getJavaGenericServices();

        boolean getJavaMultipleFiles();

        String getJavaOuterClassname();

        ui1 getJavaOuterClassnameBytes();

        String getJavaPackage();

        ui1 getJavaPackageBytes();

        boolean getJavaStringCheckUtf8();

        String getObjcClassPrefix();

        ui1 getObjcClassPrefixBytes();

        v.b getOptimizeFor();

        String getPhpClassPrefix();

        ui1 getPhpClassPrefixBytes();

        boolean getPhpGenericServices();

        String getPhpMetadataNamespace();

        ui1 getPhpMetadataNamespaceBytes();

        String getPhpNamespace();

        ui1 getPhpNamespaceBytes();

        boolean getPyGenericServices();

        String getRubyPackage();

        ui1 getRubyPackageBytes();

        String getSwiftPrefix();

        ui1 getSwiftPrefixBytes();

        p0 getUninterpretedOption(int i);

        int getUninterpretedOptionCount();

        List<p0> getUninterpretedOptionList();

        boolean hasCcEnableArenas();

        boolean hasCcGenericServices();

        boolean hasCsharpNamespace();

        boolean hasDeprecated();

        boolean hasGoPackage();

        @Deprecated
        boolean hasJavaGenerateEqualsAndHash();

        boolean hasJavaGenericServices();

        boolean hasJavaMultipleFiles();

        boolean hasJavaOuterClassname();

        boolean hasJavaPackage();

        boolean hasJavaStringCheckUtf8();

        boolean hasObjcClassPrefix();

        boolean hasOptimizeFor();

        boolean hasPhpClassPrefix();

        boolean hasPhpGenericServices();

        boolean hasPhpMetadataNamespace();

        boolean hasPhpNamespace();

        boolean hasPyGenericServices();

        boolean hasRubyPackage();

        boolean hasSwiftPrefix();
    }

    public static final class x extends nq6<x, c> implements y {
        public static final int ANNOTATION_FIELD_NUMBER = 1;
        private static final x DEFAULT_INSTANCE;
        private static volatile y0c<x> PARSER;
        private cx7.k<a> annotation_ = nq6.x();

        public static final class a extends nq6<a, C0522a> implements b {
            public static final int BEGIN_FIELD_NUMBER = 3;
            private static final a DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 4;
            private static volatile y0c<a> PARSER = null;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SOURCE_FILE_FIELD_NUMBER = 2;
            private int begin_;
            private int bitField0_;
            private int end_;
            private int pathMemoizedSerializedSize = -1;
            private cx7.h path_ = nq6.v();
            private String sourceFile_ = "";

            /* JADX INFO: renamed from: m04$x$a$a, reason: collision with other inner class name */
            public static final class C0522a extends nq6.b<a, C0522a> implements b {
                public /* synthetic */ C0522a(a aVar) {
                    this();
                }

                public C0522a addAllPath(Iterable<? extends Integer> iterable) {
                    e();
                    ((a) this.b).addAllPath(iterable);
                    return this;
                }

                public C0522a addPath(int i) {
                    e();
                    ((a) this.b).addPath(i);
                    return this;
                }

                public C0522a clearBegin() {
                    e();
                    ((a) this.b).clearBegin();
                    return this;
                }

                public C0522a clearEnd() {
                    e();
                    ((a) this.b).clearEnd();
                    return this;
                }

                public C0522a clearPath() {
                    e();
                    ((a) this.b).clearPath();
                    return this;
                }

                public C0522a clearSourceFile() {
                    e();
                    ((a) this.b).clearSourceFile();
                    return this;
                }

                @Override // m04.x.b
                public int getBegin() {
                    return ((a) this.b).getBegin();
                }

                @Override // m04.x.b
                public int getEnd() {
                    return ((a) this.b).getEnd();
                }

                @Override // m04.x.b
                public int getPath(int i) {
                    return ((a) this.b).getPath(i);
                }

                @Override // m04.x.b
                public int getPathCount() {
                    return ((a) this.b).getPathCount();
                }

                @Override // m04.x.b
                public List<Integer> getPathList() {
                    return Collections.unmodifiableList(((a) this.b).getPathList());
                }

                @Override // m04.x.b
                public String getSourceFile() {
                    return ((a) this.b).getSourceFile();
                }

                @Override // m04.x.b
                public ui1 getSourceFileBytes() {
                    return ((a) this.b).getSourceFileBytes();
                }

                @Override // m04.x.b
                public boolean hasBegin() {
                    return ((a) this.b).hasBegin();
                }

                @Override // m04.x.b
                public boolean hasEnd() {
                    return ((a) this.b).hasEnd();
                }

                @Override // m04.x.b
                public boolean hasSourceFile() {
                    return ((a) this.b).hasSourceFile();
                }

                public C0522a setBegin(int i) {
                    e();
                    ((a) this.b).setBegin(i);
                    return this;
                }

                public C0522a setEnd(int i) {
                    e();
                    ((a) this.b).setEnd(i);
                    return this;
                }

                public C0522a setPath(int i, int i2) {
                    e();
                    ((a) this.b).setPath(i, i2);
                    return this;
                }

                public C0522a setSourceFile(String str) {
                    e();
                    ((a) this.b).setSourceFile(str);
                    return this;
                }

                public C0522a setSourceFileBytes(ui1 ui1Var) {
                    e();
                    ((a) this.b).setSourceFileBytes(ui1Var);
                    return this;
                }

                private C0522a() {
                    super(a.DEFAULT_INSTANCE);
                }
            }

            static {
                a aVar = new a();
                DEFAULT_INSTANCE = aVar;
                nq6.h0(a.class, aVar);
            }

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllPath(Iterable<? extends Integer> iterable) {
                ensurePathIsMutable();
                e3.b(iterable, this.path_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addPath(int i) {
                ensurePathIsMutable();
                this.path_.addInt(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearBegin() {
                this.bitField0_ &= -3;
                this.begin_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnd() {
                this.bitField0_ &= -5;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearPath() {
                this.path_ = nq6.v();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearSourceFile() {
                this.bitField0_ &= -2;
                this.sourceFile_ = getDefaultInstance().getSourceFile();
            }

            private void ensurePathIsMutable() {
                cx7.h hVar = this.path_;
                if (hVar.isModifiable()) {
                    return;
                }
                this.path_ = nq6.N(hVar);
            }

            public static a getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static C0522a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static a parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (a) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static a parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (a) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<a> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setBegin(int i) {
                this.bitField0_ |= 2;
                this.begin_ = i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnd(int i) {
                this.bitField0_ |= 4;
                this.end_ = i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPath(int i, int i2) {
                ensurePathIsMutable();
                this.path_.setInt(i, i2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSourceFile(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.sourceFile_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSourceFileBytes(ui1 ui1Var) {
                this.sourceFile_ = ui1Var.toStringUtf8();
                this.bitField0_ |= 1;
            }

            @Override // m04.x.b
            public int getBegin() {
                return this.begin_;
            }

            @Override // m04.x.b
            public int getEnd() {
                return this.end_;
            }

            @Override // m04.x.b
            public int getPath(int i) {
                return this.path_.getInt(i);
            }

            @Override // m04.x.b
            public int getPathCount() {
                return this.path_.size();
            }

            @Override // m04.x.b
            public List<Integer> getPathList() {
                return this.path_;
            }

            @Override // m04.x.b
            public String getSourceFile() {
                return this.sourceFile_;
            }

            @Override // m04.x.b
            public ui1 getSourceFileBytes() {
                return ui1.copyFromUtf8(this.sourceFile_);
            }

            @Override // m04.x.b
            public boolean hasBegin() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // m04.x.b
            public boolean hasEnd() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // m04.x.b
            public boolean hasSourceFile() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new a();
                    case 2:
                        return new C0522a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001'\u0002ဈ\u0000\u0003င\u0001\u0004င\u0002", new Object[]{"bitField0_", "path_", "sourceFile_", "begin_", "end_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<a> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (a.class) {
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

            public static C0522a newBuilder(a aVar) {
                return DEFAULT_INSTANCE.o(aVar);
            }

            public static a parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (a) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static a parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (a) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static a parseFrom(ui1 ui1Var) throws j18 {
                return (a) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static a parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (a) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static a parseFrom(byte[] bArr) throws j18 {
                return (a) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static a parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (a) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static a parseFrom(InputStream inputStream) throws IOException {
                return (a) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static a parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (a) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static a parseFrom(o42 o42Var) throws IOException {
                return (a) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static a parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (a) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface b extends nca {
            int getBegin();

            int getEnd();

            int getPath(int i);

            int getPathCount();

            List<Integer> getPathList();

            String getSourceFile();

            ui1 getSourceFileBytes();

            boolean hasBegin();

            boolean hasEnd();

            boolean hasSourceFile();
        }

        public static final class c extends nq6.b<x, c> implements y {
            public /* synthetic */ c(a aVar) {
                this();
            }

            public c addAllAnnotation(Iterable<? extends a> iterable) {
                e();
                ((x) this.b).addAllAnnotation(iterable);
                return this;
            }

            public c addAnnotation(a aVar) {
                e();
                ((x) this.b).addAnnotation(aVar);
                return this;
            }

            public c clearAnnotation() {
                e();
                ((x) this.b).clearAnnotation();
                return this;
            }

            @Override // m04.y
            public a getAnnotation(int i) {
                return ((x) this.b).getAnnotation(i);
            }

            @Override // m04.y
            public int getAnnotationCount() {
                return ((x) this.b).getAnnotationCount();
            }

            @Override // m04.y
            public List<a> getAnnotationList() {
                return Collections.unmodifiableList(((x) this.b).getAnnotationList());
            }

            public c removeAnnotation(int i) {
                e();
                ((x) this.b).removeAnnotation(i);
                return this;
            }

            public c setAnnotation(int i, a aVar) {
                e();
                ((x) this.b).setAnnotation(i, aVar);
                return this;
            }

            private c() {
                super(x.DEFAULT_INSTANCE);
            }

            public c addAnnotation(int i, a aVar) {
                e();
                ((x) this.b).addAnnotation(i, aVar);
                return this;
            }

            public c setAnnotation(int i, a.C0522a c0522a) {
                e();
                ((x) this.b).setAnnotation(i, c0522a.build());
                return this;
            }

            public c addAnnotation(a.C0522a c0522a) {
                e();
                ((x) this.b).addAnnotation(c0522a.build());
                return this;
            }

            public c addAnnotation(int i, a.C0522a c0522a) {
                e();
                ((x) this.b).addAnnotation(i, c0522a.build());
                return this;
            }
        }

        static {
            x xVar = new x();
            DEFAULT_INSTANCE = xVar;
            nq6.h0(x.class, xVar);
        }

        private x() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAnnotation(Iterable<? extends a> iterable) {
            ensureAnnotationIsMutable();
            e3.b(iterable, this.annotation_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAnnotation(a aVar) {
            aVar.getClass();
            ensureAnnotationIsMutable();
            this.annotation_.add(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAnnotation() {
            this.annotation_ = nq6.x();
        }

        private void ensureAnnotationIsMutable() {
            cx7.k<a> kVar = this.annotation_;
            if (kVar.isModifiable()) {
                return;
            }
            this.annotation_ = nq6.P(kVar);
        }

        public static x getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static c newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static x parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (x) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static x parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (x) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<x> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeAnnotation(int i) {
            ensureAnnotationIsMutable();
            this.annotation_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnnotation(int i, a aVar) {
            aVar.getClass();
            ensureAnnotationIsMutable();
            this.annotation_.set(i, aVar);
        }

        @Override // m04.y
        public a getAnnotation(int i) {
            return this.annotation_.get(i);
        }

        @Override // m04.y
        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        @Override // m04.y
        public List<a> getAnnotationList() {
            return this.annotation_;
        }

        public b getAnnotationOrBuilder(int i) {
            return this.annotation_.get(i);
        }

        public List<? extends b> getAnnotationOrBuilderList() {
            return this.annotation_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new x();
                case 2:
                    return new c(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"annotation_", a.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<x> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (x.class) {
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

        public static c newBuilder(x xVar) {
            return DEFAULT_INSTANCE.o(xVar);
        }

        public static x parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (x) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static x parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (x) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static x parseFrom(ui1 ui1Var) throws j18 {
            return (x) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAnnotation(int i, a aVar) {
            aVar.getClass();
            ensureAnnotationIsMutable();
            this.annotation_.add(i, aVar);
        }

        public static x parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (x) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static x parseFrom(byte[] bArr) throws j18 {
            return (x) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static x parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (x) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static x parseFrom(InputStream inputStream) throws IOException {
            return (x) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static x parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (x) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static x parseFrom(o42 o42Var) throws IOException {
            return (x) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static x parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (x) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface y extends nca {
        x.a getAnnotation(int i);

        int getAnnotationCount();

        List<x.a> getAnnotationList();
    }

    public static final class z extends nq6.e<z, a> implements a0 {
        private static final z DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int MAP_ENTRY_FIELD_NUMBER = 7;
        public static final int MESSAGE_SET_WIRE_FORMAT_FIELD_NUMBER = 1;
        public static final int NO_STANDARD_DESCRIPTOR_ACCESSOR_FIELD_NUMBER = 2;
        private static volatile y0c<z> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private boolean mapEntry_;
        private boolean messageSetWireFormat_;
        private boolean noStandardDescriptorAccessor_;
        private byte memoizedIsInitialized = 2;
        private cx7.k<p0> uninterpretedOption_ = nq6.x();

        public static final class a extends nq6.d<z, a> implements a0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends p0> iterable) {
                e();
                ((z) this.b).addAllUninterpretedOption(iterable);
                return this;
            }

            public a addUninterpretedOption(p0 p0Var) {
                e();
                ((z) this.b).addUninterpretedOption(p0Var);
                return this;
            }

            public a clearDeprecated() {
                e();
                ((z) this.b).clearDeprecated();
                return this;
            }

            public a clearMapEntry() {
                e();
                ((z) this.b).clearMapEntry();
                return this;
            }

            public a clearMessageSetWireFormat() {
                e();
                ((z) this.b).clearMessageSetWireFormat();
                return this;
            }

            public a clearNoStandardDescriptorAccessor() {
                e();
                ((z) this.b).clearNoStandardDescriptorAccessor();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((z) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // m04.a0
            public boolean getDeprecated() {
                return ((z) this.b).getDeprecated();
            }

            @Override // m04.a0
            public boolean getMapEntry() {
                return ((z) this.b).getMapEntry();
            }

            @Override // m04.a0
            public boolean getMessageSetWireFormat() {
                return ((z) this.b).getMessageSetWireFormat();
            }

            @Override // m04.a0
            public boolean getNoStandardDescriptorAccessor() {
                return ((z) this.b).getNoStandardDescriptorAccessor();
            }

            @Override // m04.a0
            public p0 getUninterpretedOption(int i) {
                return ((z) this.b).getUninterpretedOption(i);
            }

            @Override // m04.a0
            public int getUninterpretedOptionCount() {
                return ((z) this.b).getUninterpretedOptionCount();
            }

            @Override // m04.a0
            public List<p0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((z) this.b).getUninterpretedOptionList());
            }

            @Override // m04.a0
            public boolean hasDeprecated() {
                return ((z) this.b).hasDeprecated();
            }

            @Override // m04.a0
            public boolean hasMapEntry() {
                return ((z) this.b).hasMapEntry();
            }

            @Override // m04.a0
            public boolean hasMessageSetWireFormat() {
                return ((z) this.b).hasMessageSetWireFormat();
            }

            @Override // m04.a0
            public boolean hasNoStandardDescriptorAccessor() {
                return ((z) this.b).hasNoStandardDescriptorAccessor();
            }

            public a removeUninterpretedOption(int i) {
                e();
                ((z) this.b).removeUninterpretedOption(i);
                return this;
            }

            public a setDeprecated(boolean z) {
                e();
                ((z) this.b).setDeprecated(z);
                return this;
            }

            public a setMapEntry(boolean z) {
                e();
                ((z) this.b).setMapEntry(z);
                return this;
            }

            public a setMessageSetWireFormat(boolean z) {
                e();
                ((z) this.b).setMessageSetWireFormat(z);
                return this;
            }

            public a setNoStandardDescriptorAccessor(boolean z) {
                e();
                ((z) this.b).setNoStandardDescriptorAccessor(z);
                return this;
            }

            public a setUninterpretedOption(int i, p0 p0Var) {
                e();
                ((z) this.b).setUninterpretedOption(i, p0Var);
                return this;
            }

            private a() {
                super(z.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int i, p0 p0Var) {
                e();
                ((z) this.b).addUninterpretedOption(i, p0Var);
                return this;
            }

            public a setUninterpretedOption(int i, p0.a aVar) {
                e();
                ((z) this.b).setUninterpretedOption(i, aVar.build());
                return this;
            }

            public a addUninterpretedOption(p0.a aVar) {
                e();
                ((z) this.b).addUninterpretedOption(aVar.build());
                return this;
            }

            public a addUninterpretedOption(int i, p0.a aVar) {
                e();
                ((z) this.b).addUninterpretedOption(i, aVar.build());
                return this;
            }
        }

        static {
            z zVar = new z();
            DEFAULT_INSTANCE = zVar;
            nq6.h0(z.class, zVar);
        }

        private z() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends p0> iterable) {
            ensureUninterpretedOptionIsMutable();
            e3.b(iterable, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(p0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -5;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMapEntry() {
            this.bitField0_ &= -9;
            this.mapEntry_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessageSetWireFormat() {
            this.bitField0_ &= -2;
            this.messageSetWireFormat_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNoStandardDescriptorAccessor() {
            this.bitField0_ &= -3;
            this.noStandardDescriptorAccessor_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = nq6.x();
        }

        private void ensureUninterpretedOptionIsMutable() {
            cx7.k<p0> kVar = this.uninterpretedOption_;
            if (kVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = nq6.P(kVar);
        }

        public static z getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.n();
        }

        public static z parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (z) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static z parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (z) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<z> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int i) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean z) {
            this.bitField0_ |= 4;
            this.deprecated_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMapEntry(boolean z) {
            this.bitField0_ |= 8;
            this.mapEntry_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageSetWireFormat(boolean z) {
            this.bitField0_ |= 1;
            this.messageSetWireFormat_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNoStandardDescriptorAccessor(boolean z) {
            this.bitField0_ |= 2;
            this.noStandardDescriptorAccessor_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(i, p0Var);
        }

        @Override // m04.a0
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // m04.a0
        public boolean getMapEntry() {
            return this.mapEntry_;
        }

        @Override // m04.a0
        public boolean getMessageSetWireFormat() {
            return this.messageSetWireFormat_;
        }

        @Override // m04.a0
        public boolean getNoStandardDescriptorAccessor() {
            return this.noStandardDescriptorAccessor_;
        }

        @Override // m04.a0
        public p0 getUninterpretedOption(int i) {
            return this.uninterpretedOption_.get(i);
        }

        @Override // m04.a0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // m04.a0
        public List<p0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public q0 getUninterpretedOptionOrBuilder(int i) {
            return this.uninterpretedOption_.get(i);
        }

        public List<? extends q0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // m04.a0
        public boolean hasDeprecated() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // m04.a0
        public boolean hasMapEntry() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // m04.a0
        public boolean hasMessageSetWireFormat() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // m04.a0
        public boolean hasNoStandardDescriptorAccessor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new z();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001ϧ\u0005\u0000\u0001\u0001\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0007ဇ\u0003ϧЛ", new Object[]{"bitField0_", "messageSetWireFormat_", "noStandardDescriptorAccessor_", "deprecated_", "mapEntry_", "uninterpretedOption_", p0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<z> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (z.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(z zVar) {
            return (a) DEFAULT_INSTANCE.o(zVar);
        }

        public static z parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (z) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static z parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (z) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static z parseFrom(ui1 ui1Var) throws j18 {
            return (z) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int i, p0 p0Var) {
            p0Var.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(i, p0Var);
        }

        public static z parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (z) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static z parseFrom(byte[] bArr) throws j18 {
            return (z) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static z parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (z) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static z parseFrom(InputStream inputStream) throws IOException {
            return (z) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static z parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (z) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static z parseFrom(o42 o42Var) throws IOException {
            return (z) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static z parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (z) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    private m04() {
    }

    public static void registerAllExtensions(r75 r75Var) {
    }
}
