package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class nnf extends nq6<nnf, b> implements onf {
    private static final nnf DEFAULT_INSTANCE;
    public static final int END_AT_FIELD_NUMBER = 8;
    public static final int FROM_FIELD_NUMBER = 2;
    public static final int LIMIT_FIELD_NUMBER = 5;
    public static final int OFFSET_FIELD_NUMBER = 6;
    public static final int ORDER_BY_FIELD_NUMBER = 4;
    private static volatile y0c<nnf> PARSER = null;
    public static final int SELECT_FIELD_NUMBER = 1;
    public static final int START_AT_FIELD_NUMBER = 7;
    public static final int WHERE_FIELD_NUMBER = 3;
    private int bitField0_;
    private r93 endAt_;
    private at7 limit_;
    private int offset_;
    private p select_;
    private r93 startAt_;
    private l where_;
    private cx7.k<c> from_ = nq6.x();
    private cx7.k<n> orderBy_ = nq6.x();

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

    public static final class b extends nq6.b<nnf, b> implements onf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllFrom(Iterable<? extends c> iterable) {
            e();
            ((nnf) this.b).addAllFrom(iterable);
            return this;
        }

        public b addAllOrderBy(Iterable<? extends n> iterable) {
            e();
            ((nnf) this.b).addAllOrderBy(iterable);
            return this;
        }

        public b addFrom(c cVar) {
            e();
            ((nnf) this.b).addFrom(cVar);
            return this;
        }

        public b addOrderBy(n nVar) {
            e();
            ((nnf) this.b).addOrderBy(nVar);
            return this;
        }

        public b clearEndAt() {
            e();
            ((nnf) this.b).clearEndAt();
            return this;
        }

        public b clearFrom() {
            e();
            ((nnf) this.b).clearFrom();
            return this;
        }

        public b clearLimit() {
            e();
            ((nnf) this.b).clearLimit();
            return this;
        }

        public b clearOffset() {
            e();
            ((nnf) this.b).clearOffset();
            return this;
        }

        public b clearOrderBy() {
            e();
            ((nnf) this.b).clearOrderBy();
            return this;
        }

        public b clearSelect() {
            e();
            ((nnf) this.b).clearSelect();
            return this;
        }

        public b clearStartAt() {
            e();
            ((nnf) this.b).clearStartAt();
            return this;
        }

        public b clearWhere() {
            e();
            ((nnf) this.b).clearWhere();
            return this;
        }

        @Override // defpackage.onf
        public r93 getEndAt() {
            return ((nnf) this.b).getEndAt();
        }

        @Override // defpackage.onf
        public c getFrom(int i) {
            return ((nnf) this.b).getFrom(i);
        }

        @Override // defpackage.onf
        public int getFromCount() {
            return ((nnf) this.b).getFromCount();
        }

        @Override // defpackage.onf
        public List<c> getFromList() {
            return Collections.unmodifiableList(((nnf) this.b).getFromList());
        }

        @Override // defpackage.onf
        public at7 getLimit() {
            return ((nnf) this.b).getLimit();
        }

        @Override // defpackage.onf
        public int getOffset() {
            return ((nnf) this.b).getOffset();
        }

        @Override // defpackage.onf
        public n getOrderBy(int i) {
            return ((nnf) this.b).getOrderBy(i);
        }

        @Override // defpackage.onf
        public int getOrderByCount() {
            return ((nnf) this.b).getOrderByCount();
        }

        @Override // defpackage.onf
        public List<n> getOrderByList() {
            return Collections.unmodifiableList(((nnf) this.b).getOrderByList());
        }

        @Override // defpackage.onf
        public p getSelect() {
            return ((nnf) this.b).getSelect();
        }

        @Override // defpackage.onf
        public r93 getStartAt() {
            return ((nnf) this.b).getStartAt();
        }

        @Override // defpackage.onf
        public l getWhere() {
            return ((nnf) this.b).getWhere();
        }

        @Override // defpackage.onf
        public boolean hasEndAt() {
            return ((nnf) this.b).hasEndAt();
        }

        @Override // defpackage.onf
        public boolean hasLimit() {
            return ((nnf) this.b).hasLimit();
        }

        @Override // defpackage.onf
        public boolean hasSelect() {
            return ((nnf) this.b).hasSelect();
        }

        @Override // defpackage.onf
        public boolean hasStartAt() {
            return ((nnf) this.b).hasStartAt();
        }

        @Override // defpackage.onf
        public boolean hasWhere() {
            return ((nnf) this.b).hasWhere();
        }

        public b mergeEndAt(r93 r93Var) {
            e();
            ((nnf) this.b).mergeEndAt(r93Var);
            return this;
        }

        public b mergeLimit(at7 at7Var) {
            e();
            ((nnf) this.b).mergeLimit(at7Var);
            return this;
        }

        public b mergeSelect(p pVar) {
            e();
            ((nnf) this.b).mergeSelect(pVar);
            return this;
        }

        public b mergeStartAt(r93 r93Var) {
            e();
            ((nnf) this.b).mergeStartAt(r93Var);
            return this;
        }

        public b mergeWhere(l lVar) {
            e();
            ((nnf) this.b).mergeWhere(lVar);
            return this;
        }

        public b removeFrom(int i) {
            e();
            ((nnf) this.b).removeFrom(i);
            return this;
        }

        public b removeOrderBy(int i) {
            e();
            ((nnf) this.b).removeOrderBy(i);
            return this;
        }

        public b setEndAt(r93 r93Var) {
            e();
            ((nnf) this.b).setEndAt(r93Var);
            return this;
        }

        public b setFrom(int i, c cVar) {
            e();
            ((nnf) this.b).setFrom(i, cVar);
            return this;
        }

        public b setLimit(at7 at7Var) {
            e();
            ((nnf) this.b).setLimit(at7Var);
            return this;
        }

        public b setOffset(int i) {
            e();
            ((nnf) this.b).setOffset(i);
            return this;
        }

        public b setOrderBy(int i, n nVar) {
            e();
            ((nnf) this.b).setOrderBy(i, nVar);
            return this;
        }

        public b setSelect(p pVar) {
            e();
            ((nnf) this.b).setSelect(pVar);
            return this;
        }

        public b setStartAt(r93 r93Var) {
            e();
            ((nnf) this.b).setStartAt(r93Var);
            return this;
        }

        public b setWhere(l lVar) {
            e();
            ((nnf) this.b).setWhere(lVar);
            return this;
        }

        private b() {
            super(nnf.DEFAULT_INSTANCE);
        }

        public b addFrom(int i, c cVar) {
            e();
            ((nnf) this.b).addFrom(i, cVar);
            return this;
        }

        public b addOrderBy(int i, n nVar) {
            e();
            ((nnf) this.b).addOrderBy(i, nVar);
            return this;
        }

        public b setEndAt(r93.b bVar) {
            e();
            ((nnf) this.b).setEndAt(bVar.build());
            return this;
        }

        public b setFrom(int i, c.a aVar) {
            e();
            ((nnf) this.b).setFrom(i, aVar.build());
            return this;
        }

        public b setLimit(at7.b bVar) {
            e();
            ((nnf) this.b).setLimit(bVar.build());
            return this;
        }

        public b setOrderBy(int i, n.a aVar) {
            e();
            ((nnf) this.b).setOrderBy(i, aVar.build());
            return this;
        }

        public b setSelect(p.a aVar) {
            e();
            ((nnf) this.b).setSelect(aVar.build());
            return this;
        }

        public b setStartAt(r93.b bVar) {
            e();
            ((nnf) this.b).setStartAt(bVar.build());
            return this;
        }

        public b setWhere(l.a aVar) {
            e();
            ((nnf) this.b).setWhere(aVar.build());
            return this;
        }

        public b addFrom(c.a aVar) {
            e();
            ((nnf) this.b).addFrom(aVar.build());
            return this;
        }

        public b addOrderBy(n.a aVar) {
            e();
            ((nnf) this.b).addOrderBy(aVar.build());
            return this;
        }

        public b addFrom(int i, c.a aVar) {
            e();
            ((nnf) this.b).addFrom(i, aVar.build());
            return this;
        }

        public b addOrderBy(int i, n.a aVar) {
            e();
            ((nnf) this.b).addOrderBy(i, aVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        public static final int ALL_DESCENDANTS_FIELD_NUMBER = 3;
        public static final int COLLECTION_ID_FIELD_NUMBER = 2;
        private static final c DEFAULT_INSTANCE;
        private static volatile y0c<c> PARSER;
        private boolean allDescendants_;
        private String collectionId_ = "";

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearAllDescendants() {
                e();
                ((c) this.b).clearAllDescendants();
                return this;
            }

            public a clearCollectionId() {
                e();
                ((c) this.b).clearCollectionId();
                return this;
            }

            @Override // nnf.d
            public boolean getAllDescendants() {
                return ((c) this.b).getAllDescendants();
            }

            @Override // nnf.d
            public String getCollectionId() {
                return ((c) this.b).getCollectionId();
            }

            @Override // nnf.d
            public ui1 getCollectionIdBytes() {
                return ((c) this.b).getCollectionIdBytes();
            }

            public a setAllDescendants(boolean z) {
                e();
                ((c) this.b).setAllDescendants(z);
                return this;
            }

            public a setCollectionId(String str) {
                e();
                ((c) this.b).setCollectionId(str);
                return this;
            }

            public a setCollectionIdBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setCollectionIdBytes(ui1Var);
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
        public void clearAllDescendants() {
            this.allDescendants_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCollectionId() {
            this.collectionId_ = getDefaultInstance().getCollectionId();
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
        public void setAllDescendants(boolean z) {
            this.allDescendants_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCollectionId(String str) {
            str.getClass();
            this.collectionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCollectionIdBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.collectionId_ = ui1Var.toStringUtf8();
        }

        @Override // nnf.d
        public boolean getAllDescendants() {
            return this.allDescendants_;
        }

        @Override // nnf.d
        public String getCollectionId() {
            return this.collectionId_;
        }

        @Override // nnf.d
        public ui1 getCollectionIdBytes() {
            return ui1.copyFromUtf8(this.collectionId_);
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002Ȉ\u0003\u0007", new Object[]{"collectionId_", "allDescendants_"});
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
        boolean getAllDescendants();

        String getCollectionId();

        ui1 getCollectionIdBytes();
    }

    public static final class e extends nq6<e, a> implements f {
        private static final e DEFAULT_INSTANCE;
        public static final int FILTERS_FIELD_NUMBER = 2;
        public static final int OP_FIELD_NUMBER = 1;
        private static volatile y0c<e> PARSER;
        private cx7.k<l> filters_ = nq6.x();
        private int op_;

        public static final class a extends nq6.b<e, a> implements f {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllFilters(Iterable<? extends l> iterable) {
                e();
                ((e) this.b).addAllFilters(iterable);
                return this;
            }

            public a addFilters(l lVar) {
                e();
                ((e) this.b).addFilters(lVar);
                return this;
            }

            public a clearFilters() {
                e();
                ((e) this.b).clearFilters();
                return this;
            }

            public a clearOp() {
                e();
                ((e) this.b).clearOp();
                return this;
            }

            @Override // nnf.f
            public l getFilters(int i) {
                return ((e) this.b).getFilters(i);
            }

            @Override // nnf.f
            public int getFiltersCount() {
                return ((e) this.b).getFiltersCount();
            }

            @Override // nnf.f
            public List<l> getFiltersList() {
                return Collections.unmodifiableList(((e) this.b).getFiltersList());
            }

            @Override // nnf.f
            public b getOp() {
                return ((e) this.b).getOp();
            }

            @Override // nnf.f
            public int getOpValue() {
                return ((e) this.b).getOpValue();
            }

            public a removeFilters(int i) {
                e();
                ((e) this.b).removeFilters(i);
                return this;
            }

            public a setFilters(int i, l lVar) {
                e();
                ((e) this.b).setFilters(i, lVar);
                return this;
            }

            public a setOp(b bVar) {
                e();
                ((e) this.b).setOp(bVar);
                return this;
            }

            public a setOpValue(int i) {
                e();
                ((e) this.b).setOpValue(i);
                return this;
            }

            private a() {
                super(e.DEFAULT_INSTANCE);
            }

            public a addFilters(int i, l lVar) {
                e();
                ((e) this.b).addFilters(i, lVar);
                return this;
            }

            public a setFilters(int i, l.a aVar) {
                e();
                ((e) this.b).setFilters(i, aVar.build());
                return this;
            }

            public a addFilters(l.a aVar) {
                e();
                ((e) this.b).addFilters(aVar.build());
                return this;
            }

            public a addFilters(int i, l.a aVar) {
                e();
                ((e) this.b).addFilters(i, aVar.build());
                return this;
            }
        }

        public enum b implements cx7.d {
            OPERATOR_UNSPECIFIED(0),
            AND(1),
            OR(2),
            UNRECOGNIZED(-1);

            public static final int C = 2;
            public static final cx7.e<b> F = new a();
            public static final int f = 0;
            public static final int m = 1;
            public final int a;

            public class a implements cx7.e<b> {
                @Override // cx7.e
                public b findValueByNumber(int i) {
                    return b.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: nnf$e$b$b, reason: collision with other inner class name */
            public static final class C0563b implements cx7.f {
                public static final cx7.f a = new C0563b();

                private C0563b() {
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
                    return OPERATOR_UNSPECIFIED;
                }
                if (i == 1) {
                    return AND;
                }
                if (i != 2) {
                    return null;
                }
                return OR;
            }

            public static cx7.e<b> internalGetValueMap() {
                return F;
            }

            public static cx7.f internalGetVerifier() {
                return C0563b.a;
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

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            nq6.h0(e.class, eVar);
        }

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllFilters(Iterable<? extends l> iterable) {
            ensureFiltersIsMutable();
            e3.b(iterable, this.filters_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFilters(l lVar) {
            lVar.getClass();
            ensureFiltersIsMutable();
            this.filters_.add(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFilters() {
            this.filters_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOp() {
            this.op_ = 0;
        }

        private void ensureFiltersIsMutable() {
            cx7.k<l> kVar = this.filters_;
            if (kVar.isModifiable()) {
                return;
            }
            this.filters_ = nq6.P(kVar);
        }

        public static e getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static e parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (e) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static e parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (e) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<e> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeFilters(int i) {
            ensureFiltersIsMutable();
            this.filters_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFilters(int i, l lVar) {
            lVar.getClass();
            ensureFiltersIsMutable();
            this.filters_.set(i, lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOp(b bVar) {
            this.op_ = bVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOpValue(int i) {
            this.op_ = i;
        }

        @Override // nnf.f
        public l getFilters(int i) {
            return this.filters_.get(i);
        }

        @Override // nnf.f
        public int getFiltersCount() {
            return this.filters_.size();
        }

        @Override // nnf.f
        public List<l> getFiltersList() {
            return this.filters_;
        }

        public m getFiltersOrBuilder(int i) {
            return this.filters_.get(i);
        }

        public List<? extends m> getFiltersOrBuilderList() {
            return this.filters_;
        }

        @Override // nnf.f
        public b getOp() {
            b bVarForNumber = b.forNumber(this.op_);
            return bVarForNumber == null ? b.UNRECOGNIZED : bVarForNumber;
        }

        @Override // nnf.f
        public int getOpValue() {
            return this.op_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", l.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<e> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (e.class) {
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

        public static a newBuilder(e eVar) {
            return DEFAULT_INSTANCE.o(eVar);
        }

        public static e parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (e) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static e parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (e) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static e parseFrom(ui1 ui1Var) throws j18 {
            return (e) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFilters(int i, l lVar) {
            lVar.getClass();
            ensureFiltersIsMutable();
            this.filters_.add(i, lVar);
        }

        public static e parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (e) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static e parseFrom(byte[] bArr) throws j18 {
            return (e) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static e parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (e) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static e parseFrom(InputStream inputStream) throws IOException {
            return (e) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static e parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (e) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static e parseFrom(o42 o42Var) throws IOException {
            return (e) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static e parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (e) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface f extends nca {
        l getFilters(int i);

        int getFiltersCount();

        List<l> getFiltersList();

        e.b getOp();

        int getOpValue();
    }

    public enum g implements cx7.d {
        DIRECTION_UNSPECIFIED(0),
        ASCENDING(1),
        DESCENDING(2),
        UNRECOGNIZED(-1);

        public static final int C = 2;
        public static final cx7.e<g> F = new a();
        public static final int f = 0;
        public static final int m = 1;
        public final int a;

        public class a implements cx7.e<g> {
            @Override // cx7.e
            public g findValueByNumber(int i) {
                return g.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return g.forNumber(i) != null;
            }
        }

        g(int i) {
            this.a = i;
        }

        public static g forNumber(int i) {
            if (i == 0) {
                return DIRECTION_UNSPECIFIED;
            }
            if (i == 1) {
                return ASCENDING;
            }
            if (i != 2) {
                return null;
            }
            return DESCENDING;
        }

        public static cx7.e<g> internalGetValueMap() {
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
        public static g valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class h extends nq6<h, a> implements i {
        private static final h DEFAULT_INSTANCE;
        public static final int FIELD_FIELD_NUMBER = 1;
        public static final int OP_FIELD_NUMBER = 2;
        private static volatile y0c<h> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 3;
        private int bitField0_;
        private j field_;
        private int op_;
        private fah value_;

        public static final class a extends nq6.b<h, a> implements i {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearField() {
                e();
                ((h) this.b).clearField();
                return this;
            }

            public a clearOp() {
                e();
                ((h) this.b).clearOp();
                return this;
            }

            public a clearValue() {
                e();
                ((h) this.b).clearValue();
                return this;
            }

            @Override // nnf.i
            public j getField() {
                return ((h) this.b).getField();
            }

            @Override // nnf.i
            public b getOp() {
                return ((h) this.b).getOp();
            }

            @Override // nnf.i
            public int getOpValue() {
                return ((h) this.b).getOpValue();
            }

            @Override // nnf.i
            public fah getValue() {
                return ((h) this.b).getValue();
            }

            @Override // nnf.i
            public boolean hasField() {
                return ((h) this.b).hasField();
            }

            @Override // nnf.i
            public boolean hasValue() {
                return ((h) this.b).hasValue();
            }

            public a mergeField(j jVar) {
                e();
                ((h) this.b).mergeField(jVar);
                return this;
            }

            public a mergeValue(fah fahVar) {
                e();
                ((h) this.b).mergeValue(fahVar);
                return this;
            }

            public a setField(j jVar) {
                e();
                ((h) this.b).setField(jVar);
                return this;
            }

            public a setOp(b bVar) {
                e();
                ((h) this.b).setOp(bVar);
                return this;
            }

            public a setOpValue(int i) {
                e();
                ((h) this.b).setOpValue(i);
                return this;
            }

            public a setValue(fah fahVar) {
                e();
                ((h) this.b).setValue(fahVar);
                return this;
            }

            private a() {
                super(h.DEFAULT_INSTANCE);
            }

            public a setField(j.a aVar) {
                e();
                ((h) this.b).setField(aVar.build());
                return this;
            }

            public a setValue(fah.b bVar) {
                e();
                ((h) this.b).setValue(bVar.build());
                return this;
            }
        }

        public enum b implements cx7.d {
            OPERATOR_UNSPECIFIED(0),
            LESS_THAN(1),
            LESS_THAN_OR_EQUAL(2),
            GREATER_THAN(3),
            GREATER_THAN_OR_EQUAL(4),
            EQUAL(5),
            NOT_EQUAL(6),
            ARRAY_CONTAINS(7),
            IN(8),
            ARRAY_CONTAINS_ANY(9),
            NOT_IN(10),
            UNRECOGNIZED(-1);

            public static final int Q = 0;
            public static final int X = 1;
            public static final int Y = 2;
            public static final int Z = 3;
            public static final int g1 = 4;
            public static final int h1 = 5;
            public static final int i1 = 6;
            public static final int j1 = 7;
            public static final int k1 = 8;
            public static final int l1 = 9;
            public static final int m1 = 10;
            public static final cx7.e<b> n1 = new a();
            public final int a;

            public class a implements cx7.e<b> {
                @Override // cx7.e
                public b findValueByNumber(int i) {
                    return b.forNumber(i);
                }
            }

            /* JADX INFO: renamed from: nnf$h$b$b, reason: collision with other inner class name */
            public static final class C0564b implements cx7.f {
                public static final cx7.f a = new C0564b();

                private C0564b() {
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
                switch (i) {
                    case 0:
                        return OPERATOR_UNSPECIFIED;
                    case 1:
                        return LESS_THAN;
                    case 2:
                        return LESS_THAN_OR_EQUAL;
                    case 3:
                        return GREATER_THAN;
                    case 4:
                        return GREATER_THAN_OR_EQUAL;
                    case 5:
                        return EQUAL;
                    case 6:
                        return NOT_EQUAL;
                    case 7:
                        return ARRAY_CONTAINS;
                    case 8:
                        return IN;
                    case 9:
                        return ARRAY_CONTAINS_ANY;
                    case 10:
                        return NOT_IN;
                    default:
                        return null;
                }
            }

            public static cx7.e<b> internalGetValueMap() {
                return n1;
            }

            public static cx7.f internalGetVerifier() {
                return C0564b.a;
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

        static {
            h hVar = new h();
            DEFAULT_INSTANCE = hVar;
            nq6.h0(h.class, hVar);
        }

        private h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearField() {
            this.field_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOp() {
            this.op_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = null;
            this.bitField0_ &= -3;
        }

        public static h getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeField(j jVar) {
            jVar.getClass();
            j jVar2 = this.field_;
            if (jVar2 == null || jVar2 == j.getDefaultInstance()) {
                this.field_ = jVar;
            } else {
                this.field_ = j.newBuilder(this.field_).mergeFrom(jVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeValue(fah fahVar) {
            fahVar.getClass();
            fah fahVar2 = this.value_;
            if (fahVar2 == null || fahVar2 == fah.getDefaultInstance()) {
                this.value_ = fahVar;
            } else {
                this.value_ = fah.newBuilder(this.value_).mergeFrom(fahVar).buildPartial();
            }
            this.bitField0_ |= 2;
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
        public void setField(j jVar) {
            jVar.getClass();
            this.field_ = jVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOp(b bVar) {
            this.op_ = bVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOpValue(int i) {
            this.op_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(fah fahVar) {
            fahVar.getClass();
            this.value_ = fahVar;
            this.bitField0_ |= 2;
        }

        @Override // nnf.i
        public j getField() {
            j jVar = this.field_;
            return jVar == null ? j.getDefaultInstance() : jVar;
        }

        @Override // nnf.i
        public b getOp() {
            b bVarForNumber = b.forNumber(this.op_);
            return bVarForNumber == null ? b.UNRECOGNIZED : bVarForNumber;
        }

        @Override // nnf.i
        public int getOpValue() {
            return this.op_;
        }

        @Override // nnf.i
        public fah getValue() {
            fah fahVar = this.value_;
            return fahVar == null ? fah.getDefaultInstance() : fahVar;
        }

        @Override // nnf.i
        public boolean hasField() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // nnf.i
        public boolean hasValue() {
            return (this.bitField0_ & 2) != 0;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "field_", "op_", "value_"});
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
                    return (byte) 1;
                case 7:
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

    public interface i extends nca {
        j getField();

        h.b getOp();

        int getOpValue();

        fah getValue();

        boolean hasField();

        boolean hasValue();
    }

    public static final class j extends nq6<j, a> implements k {
        private static final j DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 2;
        private static volatile y0c<j> PARSER;
        private String fieldPath_ = "";

        public static final class a extends nq6.b<j, a> implements k {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearFieldPath() {
                e();
                ((j) this.b).clearFieldPath();
                return this;
            }

            @Override // nnf.k
            public String getFieldPath() {
                return ((j) this.b).getFieldPath();
            }

            @Override // nnf.k
            public ui1 getFieldPathBytes() {
                return ((j) this.b).getFieldPathBytes();
            }

            public a setFieldPath(String str) {
                e();
                ((j) this.b).setFieldPath(str);
                return this;
            }

            public a setFieldPathBytes(ui1 ui1Var) {
                e();
                ((j) this.b).setFieldPathBytes(ui1Var);
                return this;
            }

            private a() {
                super(j.DEFAULT_INSTANCE);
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
        public void clearFieldPath() {
            this.fieldPath_ = getDefaultInstance().getFieldPath();
        }

        public static j getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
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
        public void setFieldPath(String str) {
            str.getClass();
            this.fieldPath_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldPathBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.fieldPath_ = ui1Var.toStringUtf8();
        }

        @Override // nnf.k
        public String getFieldPath() {
            return this.fieldPath_;
        }

        @Override // nnf.k
        public ui1 getFieldPathBytes() {
            return ui1.copyFromUtf8(this.fieldPath_);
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"fieldPath_"});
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
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(j jVar) {
            return DEFAULT_INSTANCE.o(jVar);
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

    public interface k extends nca {
        String getFieldPath();

        ui1 getFieldPathBytes();
    }

    public static final class l extends nq6<l, a> implements m {
        public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
        private static final l DEFAULT_INSTANCE;
        public static final int FIELD_FILTER_FIELD_NUMBER = 2;
        private static volatile y0c<l> PARSER = null;
        public static final int UNARY_FILTER_FIELD_NUMBER = 3;
        private int filterTypeCase_ = 0;
        private Object filterType_;

        public static final class a extends nq6.b<l, a> implements m {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearCompositeFilter() {
                e();
                ((l) this.b).clearCompositeFilter();
                return this;
            }

            public a clearFieldFilter() {
                e();
                ((l) this.b).clearFieldFilter();
                return this;
            }

            public a clearFilterType() {
                e();
                ((l) this.b).clearFilterType();
                return this;
            }

            public a clearUnaryFilter() {
                e();
                ((l) this.b).clearUnaryFilter();
                return this;
            }

            @Override // nnf.m
            public e getCompositeFilter() {
                return ((l) this.b).getCompositeFilter();
            }

            @Override // nnf.m
            public h getFieldFilter() {
                return ((l) this.b).getFieldFilter();
            }

            @Override // nnf.m
            public b getFilterTypeCase() {
                return ((l) this.b).getFilterTypeCase();
            }

            @Override // nnf.m
            public r getUnaryFilter() {
                return ((l) this.b).getUnaryFilter();
            }

            @Override // nnf.m
            public boolean hasCompositeFilter() {
                return ((l) this.b).hasCompositeFilter();
            }

            @Override // nnf.m
            public boolean hasFieldFilter() {
                return ((l) this.b).hasFieldFilter();
            }

            @Override // nnf.m
            public boolean hasUnaryFilter() {
                return ((l) this.b).hasUnaryFilter();
            }

            public a mergeCompositeFilter(e eVar) {
                e();
                ((l) this.b).mergeCompositeFilter(eVar);
                return this;
            }

            public a mergeFieldFilter(h hVar) {
                e();
                ((l) this.b).mergeFieldFilter(hVar);
                return this;
            }

            public a mergeUnaryFilter(r rVar) {
                e();
                ((l) this.b).mergeUnaryFilter(rVar);
                return this;
            }

            public a setCompositeFilter(e eVar) {
                e();
                ((l) this.b).setCompositeFilter(eVar);
                return this;
            }

            public a setFieldFilter(h hVar) {
                e();
                ((l) this.b).setFieldFilter(hVar);
                return this;
            }

            public a setUnaryFilter(r rVar) {
                e();
                ((l) this.b).setUnaryFilter(rVar);
                return this;
            }

            private a() {
                super(l.DEFAULT_INSTANCE);
            }

            public a setCompositeFilter(e.a aVar) {
                e();
                ((l) this.b).setCompositeFilter(aVar.build());
                return this;
            }

            public a setFieldFilter(h.a aVar) {
                e();
                ((l) this.b).setFieldFilter(aVar.build());
                return this;
            }

            public a setUnaryFilter(r.a aVar) {
                e();
                ((l) this.b).setUnaryFilter(aVar.build());
                return this;
            }
        }

        public enum b {
            COMPOSITE_FILTER(1),
            FIELD_FILTER(2),
            UNARY_FILTER(3),
            FILTERTYPE_NOT_SET(0);

            public final int a;

            b(int i) {
                this.a = i;
            }

            public static b forNumber(int i) {
                if (i == 0) {
                    return FILTERTYPE_NOT_SET;
                }
                if (i == 1) {
                    return COMPOSITE_FILTER;
                }
                if (i == 2) {
                    return FIELD_FILTER;
                }
                if (i != 3) {
                    return null;
                }
                return UNARY_FILTER;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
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
        public void clearCompositeFilter() {
            if (this.filterTypeCase_ == 1) {
                this.filterTypeCase_ = 0;
                this.filterType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFieldFilter() {
            if (this.filterTypeCase_ == 2) {
                this.filterTypeCase_ = 0;
                this.filterType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFilterType() {
            this.filterTypeCase_ = 0;
            this.filterType_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUnaryFilter() {
            if (this.filterTypeCase_ == 3) {
                this.filterTypeCase_ = 0;
                this.filterType_ = null;
            }
        }

        public static l getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCompositeFilter(e eVar) {
            eVar.getClass();
            if (this.filterTypeCase_ != 1 || this.filterType_ == e.getDefaultInstance()) {
                this.filterType_ = eVar;
            } else {
                this.filterType_ = e.newBuilder((e) this.filterType_).mergeFrom(eVar).buildPartial();
            }
            this.filterTypeCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFieldFilter(h hVar) {
            hVar.getClass();
            if (this.filterTypeCase_ != 2 || this.filterType_ == h.getDefaultInstance()) {
                this.filterType_ = hVar;
            } else {
                this.filterType_ = h.newBuilder((h) this.filterType_).mergeFrom(hVar).buildPartial();
            }
            this.filterTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeUnaryFilter(r rVar) {
            rVar.getClass();
            if (this.filterTypeCase_ != 3 || this.filterType_ == r.getDefaultInstance()) {
                this.filterType_ = rVar;
            } else {
                this.filterType_ = r.newBuilder((r) this.filterType_).mergeFrom(rVar).buildPartial();
            }
            this.filterTypeCase_ = 3;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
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
        public void setCompositeFilter(e eVar) {
            eVar.getClass();
            this.filterType_ = eVar;
            this.filterTypeCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldFilter(h hVar) {
            hVar.getClass();
            this.filterType_ = hVar;
            this.filterTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUnaryFilter(r rVar) {
            rVar.getClass();
            this.filterType_ = rVar;
            this.filterTypeCase_ = 3;
        }

        @Override // nnf.m
        public e getCompositeFilter() {
            return this.filterTypeCase_ == 1 ? (e) this.filterType_ : e.getDefaultInstance();
        }

        @Override // nnf.m
        public h getFieldFilter() {
            return this.filterTypeCase_ == 2 ? (h) this.filterType_ : h.getDefaultInstance();
        }

        @Override // nnf.m
        public b getFilterTypeCase() {
            return b.forNumber(this.filterTypeCase_);
        }

        @Override // nnf.m
        public r getUnaryFilter() {
            return this.filterTypeCase_ == 3 ? (r) this.filterType_ : r.getDefaultInstance();
        }

        @Override // nnf.m
        public boolean hasCompositeFilter() {
            return this.filterTypeCase_ == 1;
        }

        @Override // nnf.m
        public boolean hasFieldFilter() {
            return this.filterTypeCase_ == 2;
        }

        @Override // nnf.m
        public boolean hasUnaryFilter() {
            return this.filterTypeCase_ == 3;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", e.class, h.class, r.class});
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
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(l lVar) {
            return DEFAULT_INSTANCE.o(lVar);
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

    public interface m extends nca {
        e getCompositeFilter();

        h getFieldFilter();

        l.b getFilterTypeCase();

        r getUnaryFilter();

        boolean hasCompositeFilter();

        boolean hasFieldFilter();

        boolean hasUnaryFilter();
    }

    public static final class n extends nq6<n, a> implements o {
        private static final n DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 2;
        public static final int FIELD_FIELD_NUMBER = 1;
        private static volatile y0c<n> PARSER;
        private int bitField0_;
        private int direction_;
        private j field_;

        public static final class a extends nq6.b<n, a> implements o {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearDirection() {
                e();
                ((n) this.b).clearDirection();
                return this;
            }

            public a clearField() {
                e();
                ((n) this.b).clearField();
                return this;
            }

            @Override // nnf.o
            public g getDirection() {
                return ((n) this.b).getDirection();
            }

            @Override // nnf.o
            public int getDirectionValue() {
                return ((n) this.b).getDirectionValue();
            }

            @Override // nnf.o
            public j getField() {
                return ((n) this.b).getField();
            }

            @Override // nnf.o
            public boolean hasField() {
                return ((n) this.b).hasField();
            }

            public a mergeField(j jVar) {
                e();
                ((n) this.b).mergeField(jVar);
                return this;
            }

            public a setDirection(g gVar) {
                e();
                ((n) this.b).setDirection(gVar);
                return this;
            }

            public a setDirectionValue(int i) {
                e();
                ((n) this.b).setDirectionValue(i);
                return this;
            }

            public a setField(j jVar) {
                e();
                ((n) this.b).setField(jVar);
                return this;
            }

            private a() {
                super(n.DEFAULT_INSTANCE);
            }

            public a setField(j.a aVar) {
                e();
                ((n) this.b).setField(aVar.build());
                return this;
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
        public void clearDirection() {
            this.direction_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearField() {
            this.field_ = null;
            this.bitField0_ &= -2;
        }

        public static n getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeField(j jVar) {
            jVar.getClass();
            j jVar2 = this.field_;
            if (jVar2 == null || jVar2 == j.getDefaultInstance()) {
                this.field_ = jVar;
            } else {
                this.field_ = j.newBuilder(this.field_).mergeFrom(jVar).buildPartial();
            }
            this.bitField0_ |= 1;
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
        public void setDirection(g gVar) {
            this.direction_ = gVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDirectionValue(int i) {
            this.direction_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setField(j jVar) {
            jVar.getClass();
            this.field_ = jVar;
            this.bitField0_ |= 1;
        }

        @Override // nnf.o
        public g getDirection() {
            g gVarForNumber = g.forNumber(this.direction_);
            return gVarForNumber == null ? g.UNRECOGNIZED : gVarForNumber;
        }

        @Override // nnf.o
        public int getDirectionValue() {
            return this.direction_;
        }

        @Override // nnf.o
        public j getField() {
            j jVar = this.field_;
            return jVar == null ? j.getDefaultInstance() : jVar;
        }

        @Override // nnf.o
        public boolean hasField() {
            return (this.bitField0_ & 1) != 0;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"bitField0_", "field_", "direction_"});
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
                    return (byte) 1;
                case 7:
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

    public interface o extends nca {
        g getDirection();

        int getDirectionValue();

        j getField();

        boolean hasField();
    }

    public static final class p extends nq6<p, a> implements q {
        private static final p DEFAULT_INSTANCE;
        public static final int FIELDS_FIELD_NUMBER = 2;
        private static volatile y0c<p> PARSER;
        private cx7.k<j> fields_ = nq6.x();

        public static final class a extends nq6.b<p, a> implements q {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllFields(Iterable<? extends j> iterable) {
                e();
                ((p) this.b).addAllFields(iterable);
                return this;
            }

            public a addFields(j jVar) {
                e();
                ((p) this.b).addFields(jVar);
                return this;
            }

            public a clearFields() {
                e();
                ((p) this.b).clearFields();
                return this;
            }

            @Override // nnf.q
            public j getFields(int i) {
                return ((p) this.b).getFields(i);
            }

            @Override // nnf.q
            public int getFieldsCount() {
                return ((p) this.b).getFieldsCount();
            }

            @Override // nnf.q
            public List<j> getFieldsList() {
                return Collections.unmodifiableList(((p) this.b).getFieldsList());
            }

            public a removeFields(int i) {
                e();
                ((p) this.b).removeFields(i);
                return this;
            }

            public a setFields(int i, j jVar) {
                e();
                ((p) this.b).setFields(i, jVar);
                return this;
            }

            private a() {
                super(p.DEFAULT_INSTANCE);
            }

            public a addFields(int i, j jVar) {
                e();
                ((p) this.b).addFields(i, jVar);
                return this;
            }

            public a setFields(int i, j.a aVar) {
                e();
                ((p) this.b).setFields(i, aVar.build());
                return this;
            }

            public a addFields(j.a aVar) {
                e();
                ((p) this.b).addFields(aVar.build());
                return this;
            }

            public a addFields(int i, j.a aVar) {
                e();
                ((p) this.b).addFields(i, aVar.build());
                return this;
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
        public void addAllFields(Iterable<? extends j> iterable) {
            ensureFieldsIsMutable();
            e3.b(iterable, this.fields_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFields(j jVar) {
            jVar.getClass();
            ensureFieldsIsMutable();
            this.fields_.add(jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFields() {
            this.fields_ = nq6.x();
        }

        private void ensureFieldsIsMutable() {
            cx7.k<j> kVar = this.fields_;
            if (kVar.isModifiable()) {
                return;
            }
            this.fields_ = nq6.P(kVar);
        }

        public static p getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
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
        public void removeFields(int i) {
            ensureFieldsIsMutable();
            this.fields_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFields(int i, j jVar) {
            jVar.getClass();
            ensureFieldsIsMutable();
            this.fields_.set(i, jVar);
        }

        @Override // nnf.q
        public j getFields(int i) {
            return this.fields_.get(i);
        }

        @Override // nnf.q
        public int getFieldsCount() {
            return this.fields_.size();
        }

        @Override // nnf.q
        public List<j> getFieldsList() {
            return this.fields_;
        }

        public k getFieldsOrBuilder(int i) {
            return this.fields_.get(i);
        }

        public List<? extends k> getFieldsOrBuilderList() {
            return this.fields_;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"fields_", j.class});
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
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(p pVar) {
            return DEFAULT_INSTANCE.o(pVar);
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
        public void addFields(int i, j jVar) {
            jVar.getClass();
            ensureFieldsIsMutable();
            this.fields_.add(i, jVar);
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

    public interface q extends nca {
        j getFields(int i);

        int getFieldsCount();

        List<j> getFieldsList();
    }

    public static final class r extends nq6<r, a> implements s {
        private static final r DEFAULT_INSTANCE;
        public static final int FIELD_FIELD_NUMBER = 2;
        public static final int OP_FIELD_NUMBER = 1;
        private static volatile y0c<r> PARSER;
        private int op_;
        private int operandTypeCase_ = 0;
        private Object operandType_;

        public static final class a extends nq6.b<r, a> implements s {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearField() {
                e();
                ((r) this.b).clearField();
                return this;
            }

            public a clearOp() {
                e();
                ((r) this.b).clearOp();
                return this;
            }

            public a clearOperandType() {
                e();
                ((r) this.b).clearOperandType();
                return this;
            }

            @Override // nnf.s
            public j getField() {
                return ((r) this.b).getField();
            }

            @Override // nnf.s
            public c getOp() {
                return ((r) this.b).getOp();
            }

            @Override // nnf.s
            public int getOpValue() {
                return ((r) this.b).getOpValue();
            }

            @Override // nnf.s
            public b getOperandTypeCase() {
                return ((r) this.b).getOperandTypeCase();
            }

            @Override // nnf.s
            public boolean hasField() {
                return ((r) this.b).hasField();
            }

            public a mergeField(j jVar) {
                e();
                ((r) this.b).mergeField(jVar);
                return this;
            }

            public a setField(j jVar) {
                e();
                ((r) this.b).setField(jVar);
                return this;
            }

            public a setOp(c cVar) {
                e();
                ((r) this.b).setOp(cVar);
                return this;
            }

            public a setOpValue(int i) {
                e();
                ((r) this.b).setOpValue(i);
                return this;
            }

            private a() {
                super(r.DEFAULT_INSTANCE);
            }

            public a setField(j.a aVar) {
                e();
                ((r) this.b).setField(aVar.build());
                return this;
            }
        }

        public enum b {
            FIELD(2),
            OPERANDTYPE_NOT_SET(0);

            public final int a;

            b(int i) {
                this.a = i;
            }

            public static b forNumber(int i) {
                if (i == 0) {
                    return OPERANDTYPE_NOT_SET;
                }
                if (i != 2) {
                    return null;
                }
                return FIELD;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        public enum c implements cx7.d {
            OPERATOR_UNSPECIFIED(0),
            IS_NAN(2),
            IS_NULL(3),
            IS_NOT_NAN(4),
            IS_NOT_NULL(5),
            UNRECOGNIZED(-1);

            public static final int C = 0;
            public static final int F = 2;
            public static final int H = 3;
            public static final int L = 4;
            public static final int M = 5;
            public static final cx7.e<c> N = new a();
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
                    return OPERATOR_UNSPECIFIED;
                }
                if (i == 2) {
                    return IS_NAN;
                }
                if (i == 3) {
                    return IS_NULL;
                }
                if (i == 4) {
                    return IS_NOT_NAN;
                }
                if (i != 5) {
                    return null;
                }
                return IS_NOT_NULL;
            }

            public static cx7.e<c> internalGetValueMap() {
                return N;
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
            public static c valueOf(int i) {
                return forNumber(i);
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
        public void clearField() {
            if (this.operandTypeCase_ == 2) {
                this.operandTypeCase_ = 0;
                this.operandType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOp() {
            this.op_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperandType() {
            this.operandTypeCase_ = 0;
            this.operandType_ = null;
        }

        public static r getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeField(j jVar) {
            jVar.getClass();
            if (this.operandTypeCase_ != 2 || this.operandType_ == j.getDefaultInstance()) {
                this.operandType_ = jVar;
            } else {
                this.operandType_ = j.newBuilder((j) this.operandType_).mergeFrom(jVar).buildPartial();
            }
            this.operandTypeCase_ = 2;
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
        public void setField(j jVar) {
            jVar.getClass();
            this.operandType_ = jVar;
            this.operandTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOp(c cVar) {
            this.op_ = cVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOpValue(int i) {
            this.op_ = i;
        }

        @Override // nnf.s
        public j getField() {
            return this.operandTypeCase_ == 2 ? (j) this.operandType_ : j.getDefaultInstance();
        }

        @Override // nnf.s
        public c getOp() {
            c cVarForNumber = c.forNumber(this.op_);
            return cVarForNumber == null ? c.UNRECOGNIZED : cVarForNumber;
        }

        @Override // nnf.s
        public int getOpValue() {
            return this.op_;
        }

        @Override // nnf.s
        public b getOperandTypeCase() {
            return b.forNumber(this.operandTypeCase_);
        }

        @Override // nnf.s
        public boolean hasField() {
            return this.operandTypeCase_ == 2;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"operandType_", "operandTypeCase_", "op_", j.class});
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
                    return (byte) 1;
                case 7:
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
        j getField();

        r.c getOp();

        int getOpValue();

        r.b getOperandTypeCase();

        boolean hasField();
    }

    static {
        nnf nnfVar = new nnf();
        DEFAULT_INSTANCE = nnfVar;
        nq6.h0(nnf.class, nnfVar);
    }

    private nnf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFrom(Iterable<? extends c> iterable) {
        ensureFromIsMutable();
        e3.b(iterable, this.from_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOrderBy(Iterable<? extends n> iterable) {
        ensureOrderByIsMutable();
        e3.b(iterable, this.orderBy_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFrom(c cVar) {
        cVar.getClass();
        ensureFromIsMutable();
        this.from_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOrderBy(n nVar) {
        nVar.getClass();
        ensureOrderByIsMutable();
        this.orderBy_.add(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndAt() {
        this.endAt_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFrom() {
        this.from_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLimit() {
        this.limit_ = null;
        this.bitField0_ &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOffset() {
        this.offset_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOrderBy() {
        this.orderBy_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelect() {
        this.select_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartAt() {
        this.startAt_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWhere() {
        this.where_ = null;
        this.bitField0_ &= -3;
    }

    private void ensureFromIsMutable() {
        cx7.k<c> kVar = this.from_;
        if (kVar.isModifiable()) {
            return;
        }
        this.from_ = nq6.P(kVar);
    }

    private void ensureOrderByIsMutable() {
        cx7.k<n> kVar = this.orderBy_;
        if (kVar.isModifiable()) {
            return;
        }
        this.orderBy_ = nq6.P(kVar);
    }

    public static nnf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeEndAt(r93 r93Var) {
        r93Var.getClass();
        r93 r93Var2 = this.endAt_;
        if (r93Var2 == null || r93Var2 == r93.getDefaultInstance()) {
            this.endAt_ = r93Var;
        } else {
            this.endAt_ = r93.newBuilder(this.endAt_).mergeFrom(r93Var).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLimit(at7 at7Var) {
        at7Var.getClass();
        at7 at7Var2 = this.limit_;
        if (at7Var2 == null || at7Var2 == at7.getDefaultInstance()) {
            this.limit_ = at7Var;
        } else {
            this.limit_ = at7.newBuilder(this.limit_).mergeFrom(at7Var).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSelect(p pVar) {
        pVar.getClass();
        p pVar2 = this.select_;
        if (pVar2 == null || pVar2 == p.getDefaultInstance()) {
            this.select_ = pVar;
        } else {
            this.select_ = p.newBuilder(this.select_).mergeFrom(pVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStartAt(r93 r93Var) {
        r93Var.getClass();
        r93 r93Var2 = this.startAt_;
        if (r93Var2 == null || r93Var2 == r93.getDefaultInstance()) {
            this.startAt_ = r93Var;
        } else {
            this.startAt_ = r93.newBuilder(this.startAt_).mergeFrom(r93Var).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeWhere(l lVar) {
        lVar.getClass();
        l lVar2 = this.where_;
        if (lVar2 == null || lVar2 == l.getDefaultInstance()) {
            this.where_ = lVar;
        } else {
            this.where_ = l.newBuilder(this.where_).mergeFrom(lVar).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static nnf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (nnf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static nnf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (nnf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<nnf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFrom(int i2) {
        ensureFromIsMutable();
        this.from_.remove(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOrderBy(int i2) {
        ensureOrderByIsMutable();
        this.orderBy_.remove(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndAt(r93 r93Var) {
        r93Var.getClass();
        this.endAt_ = r93Var;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFrom(int i2, c cVar) {
        cVar.getClass();
        ensureFromIsMutable();
        this.from_.set(i2, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLimit(at7 at7Var) {
        at7Var.getClass();
        this.limit_ = at7Var;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOffset(int i2) {
        this.offset_ = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrderBy(int i2, n nVar) {
        nVar.getClass();
        ensureOrderByIsMutable();
        this.orderBy_.set(i2, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelect(p pVar) {
        pVar.getClass();
        this.select_ = pVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartAt(r93 r93Var) {
        r93Var.getClass();
        this.startAt_ = r93Var;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWhere(l lVar) {
        lVar.getClass();
        this.where_ = lVar;
        this.bitField0_ |= 2;
    }

    @Override // defpackage.onf
    public r93 getEndAt() {
        r93 r93Var = this.endAt_;
        return r93Var == null ? r93.getDefaultInstance() : r93Var;
    }

    @Override // defpackage.onf
    public c getFrom(int i2) {
        return this.from_.get(i2);
    }

    @Override // defpackage.onf
    public int getFromCount() {
        return this.from_.size();
    }

    @Override // defpackage.onf
    public List<c> getFromList() {
        return this.from_;
    }

    public d getFromOrBuilder(int i2) {
        return this.from_.get(i2);
    }

    public List<? extends d> getFromOrBuilderList() {
        return this.from_;
    }

    @Override // defpackage.onf
    public at7 getLimit() {
        at7 at7Var = this.limit_;
        return at7Var == null ? at7.getDefaultInstance() : at7Var;
    }

    @Override // defpackage.onf
    public int getOffset() {
        return this.offset_;
    }

    @Override // defpackage.onf
    public n getOrderBy(int i2) {
        return this.orderBy_.get(i2);
    }

    @Override // defpackage.onf
    public int getOrderByCount() {
        return this.orderBy_.size();
    }

    @Override // defpackage.onf
    public List<n> getOrderByList() {
        return this.orderBy_;
    }

    public o getOrderByOrBuilder(int i2) {
        return this.orderBy_.get(i2);
    }

    public List<? extends o> getOrderByOrBuilderList() {
        return this.orderBy_;
    }

    @Override // defpackage.onf
    public p getSelect() {
        p pVar = this.select_;
        return pVar == null ? p.getDefaultInstance() : pVar;
    }

    @Override // defpackage.onf
    public r93 getStartAt() {
        r93 r93Var = this.startAt_;
        return r93Var == null ? r93.getDefaultInstance() : r93Var;
    }

    @Override // defpackage.onf
    public l getWhere() {
        l lVar = this.where_;
        return lVar == null ? l.getDefaultInstance() : lVar;
    }

    @Override // defpackage.onf
    public boolean hasEndAt() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // defpackage.onf
    public boolean hasLimit() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // defpackage.onf
    public boolean hasSelect() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.onf
    public boolean hasStartAt() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // defpackage.onf
    public boolean hasWhere() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new nnf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b\u0005ဉ\u0004\u0006\u0004\u0007ဉ\u0002\bဉ\u0003", new Object[]{"bitField0_", "select_", "from_", c.class, "where_", "orderBy_", n.class, "limit_", "offset_", "startAt_", "endAt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<nnf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (nnf.class) {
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

    public static b newBuilder(nnf nnfVar) {
        return DEFAULT_INSTANCE.o(nnfVar);
    }

    public static nnf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nnf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nnf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (nnf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static nnf parseFrom(ui1 ui1Var) throws j18 {
        return (nnf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFrom(int i2, c cVar) {
        cVar.getClass();
        ensureFromIsMutable();
        this.from_.add(i2, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOrderBy(int i2, n nVar) {
        nVar.getClass();
        ensureOrderByIsMutable();
        this.orderBy_.add(i2, nVar);
    }

    public static nnf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (nnf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static nnf parseFrom(byte[] bArr) throws j18 {
        return (nnf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static nnf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (nnf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static nnf parseFrom(InputStream inputStream) throws IOException {
        return (nnf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static nnf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nnf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nnf parseFrom(o42 o42Var) throws IOException {
        return (nnf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static nnf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (nnf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
