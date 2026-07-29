package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class qh3 {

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

    public static final class b extends nq6<b, C0613b> implements c {
        public static final int ACTION_ID_FIELD_NUMBER = 200;
        private static final b DEFAULT_INSTANCE;
        public static final int FIRESTORE_V1_ACTION_FIELD_NUMBER = 3;
        private static volatile y0c<b> PARSER = null;
        public static final int VALIDATION_RULE_FIELD_NUMBER = 201;
        private int actionCase_ = 0;
        private int actionId_;
        private Object action_;
        private int bitField0_;
        private n validationRule_;

        public enum a {
            FIRESTORE_V1_ACTION(3),
            ACTION_NOT_SET(0);

            public final int a;

            a(int i) {
                this.a = i;
            }

            public static a forNumber(int i) {
                if (i == 0) {
                    return ACTION_NOT_SET;
                }
                if (i != 3) {
                    return null;
                }
                return FIRESTORE_V1_ACTION;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static a valueOf(int i) {
                return forNumber(i);
            }
        }

        /* JADX INFO: renamed from: qh3$b$b, reason: collision with other inner class name */
        public static final class C0613b extends nq6.b<b, C0613b> implements c {
            public /* synthetic */ C0613b(a aVar) {
                this();
            }

            public C0613b clearAction() {
                e();
                ((b) this.b).clearAction();
                return this;
            }

            public C0613b clearActionId() {
                e();
                ((b) this.b).clearActionId();
                return this;
            }

            public C0613b clearFirestoreV1Action() {
                e();
                ((b) this.b).clearFirestoreV1Action();
                return this;
            }

            public C0613b clearValidationRule() {
                e();
                ((b) this.b).clearValidationRule();
                return this;
            }

            @Override // qh3.c
            public a getActionCase() {
                return ((b) this.b).getActionCase();
            }

            @Override // qh3.c
            public int getActionId() {
                return ((b) this.b).getActionId();
            }

            @Override // qh3.c
            public d getFirestoreV1Action() {
                return ((b) this.b).getFirestoreV1Action();
            }

            @Override // qh3.c
            public n getValidationRule() {
                return ((b) this.b).getValidationRule();
            }

            @Override // qh3.c
            public boolean hasFirestoreV1Action() {
                return ((b) this.b).hasFirestoreV1Action();
            }

            @Override // qh3.c
            public boolean hasValidationRule() {
                return ((b) this.b).hasValidationRule();
            }

            public C0613b mergeFirestoreV1Action(d dVar) {
                e();
                ((b) this.b).mergeFirestoreV1Action(dVar);
                return this;
            }

            public C0613b mergeValidationRule(n nVar) {
                e();
                ((b) this.b).mergeValidationRule(nVar);
                return this;
            }

            public C0613b setActionId(int i) {
                e();
                ((b) this.b).setActionId(i);
                return this;
            }

            public C0613b setFirestoreV1Action(d dVar) {
                e();
                ((b) this.b).setFirestoreV1Action(dVar);
                return this;
            }

            public C0613b setValidationRule(n nVar) {
                e();
                ((b) this.b).setValidationRule(nVar);
                return this;
            }

            private C0613b() {
                super(b.DEFAULT_INSTANCE);
            }

            public C0613b setFirestoreV1Action(d.f fVar) {
                e();
                ((b) this.b).setFirestoreV1Action(fVar.build());
                return this;
            }

            public C0613b setValidationRule(n.a aVar) {
                e();
                ((b) this.b).setValidationRule(aVar.build());
                return this;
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
        public void clearAction() {
            this.actionCase_ = 0;
            this.action_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActionId() {
            this.actionId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFirestoreV1Action() {
            if (this.actionCase_ == 3) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValidationRule() {
            this.validationRule_ = null;
            this.bitField0_ &= -2;
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFirestoreV1Action(d dVar) {
            dVar.getClass();
            if (this.actionCase_ != 3 || this.action_ == d.getDefaultInstance()) {
                this.action_ = dVar;
            } else {
                this.action_ = d.newBuilder((d) this.action_).mergeFrom(dVar).buildPartial();
            }
            this.actionCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeValidationRule(n nVar) {
            nVar.getClass();
            n nVar2 = this.validationRule_;
            if (nVar2 == null || nVar2 == n.getDefaultInstance()) {
                this.validationRule_ = nVar;
            } else {
                this.validationRule_ = n.newBuilder(this.validationRule_).mergeFrom(nVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static C0613b newBuilder() {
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
        public void setActionId(int i) {
            this.actionId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFirestoreV1Action(d dVar) {
            dVar.getClass();
            this.action_ = dVar;
            this.actionCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValidationRule(n nVar) {
            nVar.getClass();
            this.validationRule_ = nVar;
            this.bitField0_ |= 1;
        }

        @Override // qh3.c
        public a getActionCase() {
            return a.forNumber(this.actionCase_);
        }

        @Override // qh3.c
        public int getActionId() {
            return this.actionId_;
        }

        @Override // qh3.c
        public d getFirestoreV1Action() {
            return this.actionCase_ == 3 ? (d) this.action_ : d.getDefaultInstance();
        }

        @Override // qh3.c
        public n getValidationRule() {
            n nVar = this.validationRule_;
            return nVar == null ? n.getDefaultInstance() : nVar;
        }

        @Override // qh3.c
        public boolean hasFirestoreV1Action() {
            return this.actionCase_ == 3;
        }

        @Override // qh3.c
        public boolean hasValidationRule() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new C0613b(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0001\u0003É\u0003\u0000\u0000\u0000\u0003<\u0000È\u0004Éဉ\u0000", new Object[]{"action_", "actionCase_", "bitField0_", d.class, "actionId_", "validationRule_"});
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

        public static C0613b newBuilder(b bVar) {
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
        b.a getActionCase();

        int getActionId();

        d getFirestoreV1Action();

        n getValidationRule();

        boolean hasFirestoreV1Action();

        boolean hasValidationRule();
    }

    public static final class d extends nq6<d, f> implements e {
        public static final int BATCH_GET_DOCUMENTS_FIELD_NUMBER = 10;
        public static final int BEGIN_TRANSACTION_FIELD_NUMBER = 6;
        public static final int COMMIT_FIELD_NUMBER = 7;
        public static final int CREATE_DOCUMENT_FIELD_NUMBER = 3;
        public static final int DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER = 202;
        private static final d DEFAULT_INSTANCE;
        public static final int DELETE_DOCUMENT_FIELD_NUMBER = 5;
        public static final int GET_DOCUMENT_FIELD_NUMBER = 1;
        public static final int LISTEN_FIELD_NUMBER = 12;
        public static final int LIST_COLLECTION_IDS_FIELD_NUMBER = 9;
        public static final int LIST_DOCUMENTS_FIELD_NUMBER = 2;
        public static final int MATCHING_DOCUMENTS_FIELD_NUMBER = 203;
        private static volatile y0c<d> PARSER = null;
        public static final int REMOVE_LISTEN_FIELD_NUMBER = 13;
        public static final int ROLLBACK_FIELD_NUMBER = 8;
        public static final int RUN_QUERY_FIELD_NUMBER = 11;
        public static final int STATUS_FIELD_NUMBER = 201;
        public static final int UPDATE_DOCUMENT_FIELD_NUMBER = 4;
        private Object action_;
        private int bitField0_;
        private a0 databaseContentsBeforeAction_;
        private h status_;
        private int actionCase_ = 0;
        private cx7.k<u> matchingDocuments_ = nq6.x();

        public enum a {
            GET_DOCUMENT(1),
            LIST_DOCUMENTS(2),
            CREATE_DOCUMENT(3),
            UPDATE_DOCUMENT(4),
            DELETE_DOCUMENT(5),
            BEGIN_TRANSACTION(6),
            COMMIT(7),
            ROLLBACK(8),
            LIST_COLLECTION_IDS(9),
            BATCH_GET_DOCUMENTS(10),
            RUN_QUERY(11),
            LISTEN(12),
            REMOVE_LISTEN(13),
            ACTION_NOT_SET(0);

            public final int a;

            a(int i) {
                this.a = i;
            }

            public static a forNumber(int i) {
                switch (i) {
                    case 0:
                        return ACTION_NOT_SET;
                    case 1:
                        return GET_DOCUMENT;
                    case 2:
                        return LIST_DOCUMENTS;
                    case 3:
                        return CREATE_DOCUMENT;
                    case 4:
                        return UPDATE_DOCUMENT;
                    case 5:
                        return DELETE_DOCUMENT;
                    case 6:
                        return BEGIN_TRANSACTION;
                    case 7:
                        return COMMIT;
                    case 8:
                        return ROLLBACK;
                    case 9:
                        return LIST_COLLECTION_IDS;
                    case 10:
                        return BATCH_GET_DOCUMENTS;
                    case 11:
                        return RUN_QUERY;
                    case 12:
                        return LISTEN;
                    case 13:
                        return REMOVE_LISTEN;
                    default:
                        return null;
                }
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static a valueOf(int i) {
                return forNumber(i);
            }
        }

        public static final class a0 extends nq6<a0, a> implements b0 {
            private static final a0 DEFAULT_INSTANCE;
            private static volatile y0c<a0> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private tud request_;
            private cx7.k<vud> response_ = nq6.x();

            public static final class a extends nq6.b<a0, a> implements b0 {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a addAllResponse(Iterable<? extends vud> iterable) {
                    e();
                    ((a0) this.b).addAllResponse(iterable);
                    return this;
                }

                public a addResponse(vud vudVar) {
                    e();
                    ((a0) this.b).addResponse(vudVar);
                    return this;
                }

                public a clearRequest() {
                    e();
                    ((a0) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((a0) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.b0
                public tud getRequest() {
                    return ((a0) this.b).getRequest();
                }

                @Override // qh3.d.b0
                public vud getResponse(int i) {
                    return ((a0) this.b).getResponse(i);
                }

                @Override // qh3.d.b0
                public int getResponseCount() {
                    return ((a0) this.b).getResponseCount();
                }

                @Override // qh3.d.b0
                public List<vud> getResponseList() {
                    return Collections.unmodifiableList(((a0) this.b).getResponseList());
                }

                @Override // qh3.d.b0
                public boolean hasRequest() {
                    return ((a0) this.b).hasRequest();
                }

                public a mergeRequest(tud tudVar) {
                    e();
                    ((a0) this.b).mergeRequest(tudVar);
                    return this;
                }

                public a removeResponse(int i) {
                    e();
                    ((a0) this.b).removeResponse(i);
                    return this;
                }

                public a setRequest(tud tudVar) {
                    e();
                    ((a0) this.b).setRequest(tudVar);
                    return this;
                }

                public a setResponse(int i, vud vudVar) {
                    e();
                    ((a0) this.b).setResponse(i, vudVar);
                    return this;
                }

                private a() {
                    super(a0.DEFAULT_INSTANCE);
                }

                public a addResponse(int i, vud vudVar) {
                    e();
                    ((a0) this.b).addResponse(i, vudVar);
                    return this;
                }

                public a setRequest(tud.b bVar) {
                    e();
                    ((a0) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(int i, vud.b bVar) {
                    e();
                    ((a0) this.b).setResponse(i, bVar.build());
                    return this;
                }

                public a addResponse(vud.b bVar) {
                    e();
                    ((a0) this.b).addResponse(bVar.build());
                    return this;
                }

                public a addResponse(int i, vud.b bVar) {
                    e();
                    ((a0) this.b).addResponse(i, bVar.build());
                    return this;
                }
            }

            static {
                a0 a0Var = new a0();
                DEFAULT_INSTANCE = a0Var;
                nq6.h0(a0.class, a0Var);
            }

            private a0() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllResponse(Iterable<? extends vud> iterable) {
                ensureResponseIsMutable();
                e3.b(iterable, this.response_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addResponse(vud vudVar) {
                vudVar.getClass();
                ensureResponseIsMutable();
                this.response_.add(vudVar);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = nq6.x();
            }

            private void ensureResponseIsMutable() {
                cx7.k<vud> kVar = this.response_;
                if (kVar.isModifiable()) {
                    return;
                }
                this.response_ = nq6.P(kVar);
            }

            public static a0 getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(tud tudVar) {
                tudVar.getClass();
                tud tudVar2 = this.request_;
                if (tudVar2 == null || tudVar2 == tud.getDefaultInstance()) {
                    this.request_ = tudVar;
                } else {
                    this.request_ = tud.newBuilder(this.request_).mergeFrom(tudVar).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static a0 parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (a0) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static a0 parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (a0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<a0> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void removeResponse(int i) {
                ensureResponseIsMutable();
                this.response_.remove(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(tud tudVar) {
                tudVar.getClass();
                this.request_ = tudVar;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(int i, vud vudVar) {
                vudVar.getClass();
                ensureResponseIsMutable();
                this.response_.set(i, vudVar);
            }

            @Override // qh3.d.b0
            public tud getRequest() {
                tud tudVar = this.request_;
                return tudVar == null ? tud.getDefaultInstance() : tudVar;
            }

            @Override // qh3.d.b0
            public vud getResponse(int i) {
                return this.response_.get(i);
            }

            @Override // qh3.d.b0
            public int getResponseCount() {
                return this.response_.size();
            }

            @Override // qh3.d.b0
            public List<vud> getResponseList() {
                return this.response_;
            }

            public wud getResponseOrBuilder(int i) {
                return this.response_.get(i);
            }

            public List<? extends wud> getResponseOrBuilderList() {
                return this.response_;
            }

            @Override // qh3.d.b0
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new a0();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "request_", "response_", vud.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<a0> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (a0.class) {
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

            public static a newBuilder(a0 a0Var) {
                return DEFAULT_INSTANCE.o(a0Var);
            }

            public static a0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (a0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static a0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (a0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static a0 parseFrom(ui1 ui1Var) throws j18 {
                return (a0) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addResponse(int i, vud vudVar) {
                vudVar.getClass();
                ensureResponseIsMutable();
                this.response_.add(i, vudVar);
            }

            public static a0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (a0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static a0 parseFrom(byte[] bArr) throws j18 {
                return (a0) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static a0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (a0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static a0 parseFrom(InputStream inputStream) throws IOException {
                return (a0) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static a0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (a0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static a0 parseFrom(o42 o42Var) throws IOException {
                return (a0) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static a0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (a0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public static final class b extends nq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            private static volatile y0c<b> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private lu0 request_;
            private cx7.k<nu0> response_ = nq6.x();

            public static final class a extends nq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a addAllResponse(Iterable<? extends nu0> iterable) {
                    e();
                    ((b) this.b).addAllResponse(iterable);
                    return this;
                }

                public a addResponse(nu0 nu0Var) {
                    e();
                    ((b) this.b).addResponse(nu0Var);
                    return this;
                }

                public a clearRequest() {
                    e();
                    ((b) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((b) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.c
                public lu0 getRequest() {
                    return ((b) this.b).getRequest();
                }

                @Override // qh3.d.c
                public nu0 getResponse(int i) {
                    return ((b) this.b).getResponse(i);
                }

                @Override // qh3.d.c
                public int getResponseCount() {
                    return ((b) this.b).getResponseCount();
                }

                @Override // qh3.d.c
                public List<nu0> getResponseList() {
                    return Collections.unmodifiableList(((b) this.b).getResponseList());
                }

                @Override // qh3.d.c
                public boolean hasRequest() {
                    return ((b) this.b).hasRequest();
                }

                public a mergeRequest(lu0 lu0Var) {
                    e();
                    ((b) this.b).mergeRequest(lu0Var);
                    return this;
                }

                public a removeResponse(int i) {
                    e();
                    ((b) this.b).removeResponse(i);
                    return this;
                }

                public a setRequest(lu0 lu0Var) {
                    e();
                    ((b) this.b).setRequest(lu0Var);
                    return this;
                }

                public a setResponse(int i, nu0 nu0Var) {
                    e();
                    ((b) this.b).setResponse(i, nu0Var);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
                }

                public a addResponse(int i, nu0 nu0Var) {
                    e();
                    ((b) this.b).addResponse(i, nu0Var);
                    return this;
                }

                public a setRequest(lu0.b bVar) {
                    e();
                    ((b) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(int i, nu0.b bVar) {
                    e();
                    ((b) this.b).setResponse(i, bVar.build());
                    return this;
                }

                public a addResponse(nu0.b bVar) {
                    e();
                    ((b) this.b).addResponse(bVar.build());
                    return this;
                }

                public a addResponse(int i, nu0.b bVar) {
                    e();
                    ((b) this.b).addResponse(i, bVar.build());
                    return this;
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
            public void addAllResponse(Iterable<? extends nu0> iterable) {
                ensureResponseIsMutable();
                e3.b(iterable, this.response_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addResponse(nu0 nu0Var) {
                nu0Var.getClass();
                ensureResponseIsMutable();
                this.response_.add(nu0Var);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = nq6.x();
            }

            private void ensureResponseIsMutable() {
                cx7.k<nu0> kVar = this.response_;
                if (kVar.isModifiable()) {
                    return;
                }
                this.response_ = nq6.P(kVar);
            }

            public static b getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(lu0 lu0Var) {
                lu0Var.getClass();
                lu0 lu0Var2 = this.request_;
                if (lu0Var2 == null || lu0Var2 == lu0.getDefaultInstance()) {
                    this.request_ = lu0Var;
                } else {
                    this.request_ = lu0.newBuilder(this.request_).mergeFrom(lu0Var).buildPartial();
                }
                this.bitField0_ |= 1;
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
            public void removeResponse(int i) {
                ensureResponseIsMutable();
                this.response_.remove(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(lu0 lu0Var) {
                lu0Var.getClass();
                this.request_ = lu0Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(int i, nu0 nu0Var) {
                nu0Var.getClass();
                ensureResponseIsMutable();
                this.response_.set(i, nu0Var);
            }

            @Override // qh3.d.c
            public lu0 getRequest() {
                lu0 lu0Var = this.request_;
                return lu0Var == null ? lu0.getDefaultInstance() : lu0Var;
            }

            @Override // qh3.d.c
            public nu0 getResponse(int i) {
                return this.response_.get(i);
            }

            @Override // qh3.d.c
            public int getResponseCount() {
                return this.response_.size();
            }

            @Override // qh3.d.c
            public List<nu0> getResponseList() {
                return this.response_;
            }

            public ou0 getResponseOrBuilder(int i) {
                return this.response_.get(i);
            }

            public List<? extends ou0> getResponseOrBuilderList() {
                return this.response_;
            }

            @Override // qh3.d.c
            public boolean hasRequest() {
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
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "request_", "response_", nu0.class});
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

            /* JADX INFO: Access modifiers changed from: private */
            public void addResponse(int i, nu0 nu0Var) {
                nu0Var.getClass();
                ensureResponseIsMutable();
                this.response_.add(i, nu0Var);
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

        public interface b0 extends nca {
            tud getRequest();

            vud getResponse(int i);

            int getResponseCount();

            List<vud> getResponseList();

            boolean hasRequest();
        }

        public interface c extends nca {
            lu0 getRequest();

            nu0 getResponse(int i);

            int getResponseCount();

            List<nu0> getResponseList();

            boolean hasRequest();
        }

        public static final class c0 extends nq6<c0, a> implements d0 {
            private static final c0 DEFAULT_INSTANCE;
            private static volatile y0c<c0> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private y4h request_;
            private qa4 response_;

            public static final class a extends nq6.b<c0, a> implements d0 {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((c0) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((c0) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.d0
                public y4h getRequest() {
                    return ((c0) this.b).getRequest();
                }

                @Override // qh3.d.d0
                public qa4 getResponse() {
                    return ((c0) this.b).getResponse();
                }

                @Override // qh3.d.d0
                public boolean hasRequest() {
                    return ((c0) this.b).hasRequest();
                }

                @Override // qh3.d.d0
                public boolean hasResponse() {
                    return ((c0) this.b).hasResponse();
                }

                public a mergeRequest(y4h y4hVar) {
                    e();
                    ((c0) this.b).mergeRequest(y4hVar);
                    return this;
                }

                public a mergeResponse(qa4 qa4Var) {
                    e();
                    ((c0) this.b).mergeResponse(qa4Var);
                    return this;
                }

                public a setRequest(y4h y4hVar) {
                    e();
                    ((c0) this.b).setRequest(y4hVar);
                    return this;
                }

                public a setResponse(qa4 qa4Var) {
                    e();
                    ((c0) this.b).setResponse(qa4Var);
                    return this;
                }

                private a() {
                    super(c0.DEFAULT_INSTANCE);
                }

                public a setRequest(y4h.b bVar) {
                    e();
                    ((c0) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(qa4.b bVar) {
                    e();
                    ((c0) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                c0 c0Var = new c0();
                DEFAULT_INSTANCE = c0Var;
                nq6.h0(c0.class, c0Var);
            }

            private c0() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static c0 getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(y4h y4hVar) {
                y4hVar.getClass();
                y4h y4hVar2 = this.request_;
                if (y4hVar2 == null || y4hVar2 == y4h.getDefaultInstance()) {
                    this.request_ = y4hVar;
                } else {
                    this.request_ = y4h.newBuilder(this.request_).mergeFrom(y4hVar).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(qa4 qa4Var) {
                qa4Var.getClass();
                qa4 qa4Var2 = this.response_;
                if (qa4Var2 == null || qa4Var2 == qa4.getDefaultInstance()) {
                    this.response_ = qa4Var;
                } else {
                    this.response_ = qa4.newBuilder(this.response_).mergeFrom(qa4Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static c0 parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (c0) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static c0 parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (c0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<c0> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(y4h y4hVar) {
                y4hVar.getClass();
                this.request_ = y4hVar;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(qa4 qa4Var) {
                qa4Var.getClass();
                this.response_ = qa4Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.d0
            public y4h getRequest() {
                y4h y4hVar = this.request_;
                return y4hVar == null ? y4h.getDefaultInstance() : y4hVar;
            }

            @Override // qh3.d.d0
            public qa4 getResponse() {
                qa4 qa4Var = this.response_;
                return qa4Var == null ? qa4.getDefaultInstance() : qa4Var;
            }

            @Override // qh3.d.d0
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.d0
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new c0();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<c0> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (c0.class) {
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

            public static a newBuilder(c0 c0Var) {
                return DEFAULT_INSTANCE.o(c0Var);
            }

            public static c0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (c0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static c0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (c0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static c0 parseFrom(ui1 ui1Var) throws j18 {
                return (c0) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static c0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (c0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static c0 parseFrom(byte[] bArr) throws j18 {
                return (c0) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static c0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (c0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static c0 parseFrom(InputStream inputStream) throws IOException {
                return (c0) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static c0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (c0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static c0 parseFrom(o42 o42Var) throws IOException {
                return (c0) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static c0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (c0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        /* JADX INFO: renamed from: qh3$d$d, reason: collision with other inner class name */
        public static final class C0614d extends nq6<C0614d, a> implements e {
            private static final C0614d DEFAULT_INSTANCE;
            private static volatile y0c<C0614d> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private hy0 request_;
            private jy0 response_;

            /* JADX INFO: renamed from: qh3$d$d$a */
            public static final class a extends nq6.b<C0614d, a> implements e {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((C0614d) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((C0614d) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.e
                public hy0 getRequest() {
                    return ((C0614d) this.b).getRequest();
                }

                @Override // qh3.d.e
                public jy0 getResponse() {
                    return ((C0614d) this.b).getResponse();
                }

                @Override // qh3.d.e
                public boolean hasRequest() {
                    return ((C0614d) this.b).hasRequest();
                }

                @Override // qh3.d.e
                public boolean hasResponse() {
                    return ((C0614d) this.b).hasResponse();
                }

                public a mergeRequest(hy0 hy0Var) {
                    e();
                    ((C0614d) this.b).mergeRequest(hy0Var);
                    return this;
                }

                public a mergeResponse(jy0 jy0Var) {
                    e();
                    ((C0614d) this.b).mergeResponse(jy0Var);
                    return this;
                }

                public a setRequest(hy0 hy0Var) {
                    e();
                    ((C0614d) this.b).setRequest(hy0Var);
                    return this;
                }

                public a setResponse(jy0 jy0Var) {
                    e();
                    ((C0614d) this.b).setResponse(jy0Var);
                    return this;
                }

                private a() {
                    super(C0614d.DEFAULT_INSTANCE);
                }

                public a setRequest(hy0.b bVar) {
                    e();
                    ((C0614d) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(jy0.b bVar) {
                    e();
                    ((C0614d) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                C0614d c0614d = new C0614d();
                DEFAULT_INSTANCE = c0614d;
                nq6.h0(C0614d.class, c0614d);
            }

            private C0614d() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static C0614d getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(hy0 hy0Var) {
                hy0Var.getClass();
                hy0 hy0Var2 = this.request_;
                if (hy0Var2 == null || hy0Var2 == hy0.getDefaultInstance()) {
                    this.request_ = hy0Var;
                } else {
                    this.request_ = hy0.newBuilder(this.request_).mergeFrom(hy0Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(jy0 jy0Var) {
                jy0Var.getClass();
                jy0 jy0Var2 = this.response_;
                if (jy0Var2 == null || jy0Var2 == jy0.getDefaultInstance()) {
                    this.response_ = jy0Var;
                } else {
                    this.response_ = jy0.newBuilder(this.response_).mergeFrom(jy0Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static C0614d parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (C0614d) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static C0614d parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (C0614d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<C0614d> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(hy0 hy0Var) {
                hy0Var.getClass();
                this.request_ = hy0Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(jy0 jy0Var) {
                jy0Var.getClass();
                this.response_ = jy0Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.e
            public hy0 getRequest() {
                hy0 hy0Var = this.request_;
                return hy0Var == null ? hy0.getDefaultInstance() : hy0Var;
            }

            @Override // qh3.d.e
            public jy0 getResponse() {
                jy0 jy0Var = this.response_;
                return jy0Var == null ? jy0.getDefaultInstance() : jy0Var;
            }

            @Override // qh3.d.e
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.e
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new C0614d();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<C0614d> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (C0614d.class) {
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

            public static a newBuilder(C0614d c0614d) {
                return DEFAULT_INSTANCE.o(c0614d);
            }

            public static C0614d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (C0614d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static C0614d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (C0614d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static C0614d parseFrom(ui1 ui1Var) throws j18 {
                return (C0614d) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static C0614d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (C0614d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static C0614d parseFrom(byte[] bArr) throws j18 {
                return (C0614d) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static C0614d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (C0614d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static C0614d parseFrom(InputStream inputStream) throws IOException {
                return (C0614d) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static C0614d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (C0614d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static C0614d parseFrom(o42 o42Var) throws IOException {
                return (C0614d) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static C0614d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (C0614d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface d0 extends nca {
            y4h getRequest();

            qa4 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public interface e extends nca {
            hy0 getRequest();

            jy0 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class f extends nq6.b<d, f> implements e {
            public /* synthetic */ f(a aVar) {
                this();
            }

            public f addAllMatchingDocuments(Iterable<? extends u> iterable) {
                e();
                ((d) this.b).addAllMatchingDocuments(iterable);
                return this;
            }

            public f addMatchingDocuments(u uVar) {
                e();
                ((d) this.b).addMatchingDocuments(uVar);
                return this;
            }

            public f clearAction() {
                e();
                ((d) this.b).clearAction();
                return this;
            }

            public f clearBatchGetDocuments() {
                e();
                ((d) this.b).clearBatchGetDocuments();
                return this;
            }

            public f clearBeginTransaction() {
                e();
                ((d) this.b).clearBeginTransaction();
                return this;
            }

            public f clearCommit() {
                e();
                ((d) this.b).clearCommit();
                return this;
            }

            public f clearCreateDocument() {
                e();
                ((d) this.b).clearCreateDocument();
                return this;
            }

            public f clearDatabaseContentsBeforeAction() {
                e();
                ((d) this.b).clearDatabaseContentsBeforeAction();
                return this;
            }

            public f clearDeleteDocument() {
                e();
                ((d) this.b).clearDeleteDocument();
                return this;
            }

            public f clearGetDocument() {
                e();
                ((d) this.b).clearGetDocument();
                return this;
            }

            public f clearListCollectionIds() {
                e();
                ((d) this.b).clearListCollectionIds();
                return this;
            }

            public f clearListDocuments() {
                e();
                ((d) this.b).clearListDocuments();
                return this;
            }

            public f clearListen() {
                e();
                ((d) this.b).clearListen();
                return this;
            }

            public f clearMatchingDocuments() {
                e();
                ((d) this.b).clearMatchingDocuments();
                return this;
            }

            public f clearRemoveListen() {
                e();
                ((d) this.b).clearRemoveListen();
                return this;
            }

            public f clearRollback() {
                e();
                ((d) this.b).clearRollback();
                return this;
            }

            public f clearRunQuery() {
                e();
                ((d) this.b).clearRunQuery();
                return this;
            }

            public f clearStatus() {
                e();
                ((d) this.b).clearStatus();
                return this;
            }

            public f clearUpdateDocument() {
                e();
                ((d) this.b).clearUpdateDocument();
                return this;
            }

            @Override // qh3.e
            public a getActionCase() {
                return ((d) this.b).getActionCase();
            }

            @Override // qh3.e
            public b getBatchGetDocuments() {
                return ((d) this.b).getBatchGetDocuments();
            }

            @Override // qh3.e
            public C0614d getBeginTransaction() {
                return ((d) this.b).getBeginTransaction();
            }

            @Override // qh3.e
            public g getCommit() {
                return ((d) this.b).getCommit();
            }

            @Override // qh3.e
            public i getCreateDocument() {
                return ((d) this.b).getCreateDocument();
            }

            @Override // qh3.e
            public a0 getDatabaseContentsBeforeAction() {
                return ((d) this.b).getDatabaseContentsBeforeAction();
            }

            @Override // qh3.e
            public k getDeleteDocument() {
                return ((d) this.b).getDeleteDocument();
            }

            @Override // qh3.e
            public m getGetDocument() {
                return ((d) this.b).getGetDocument();
            }

            @Override // qh3.e
            public o getListCollectionIds() {
                return ((d) this.b).getListCollectionIds();
            }

            @Override // qh3.e
            public q getListDocuments() {
                return ((d) this.b).getListDocuments();
            }

            @Override // qh3.e
            public s getListen() {
                return ((d) this.b).getListen();
            }

            @Override // qh3.e
            public u getMatchingDocuments(int i) {
                return ((d) this.b).getMatchingDocuments(i);
            }

            @Override // qh3.e
            public int getMatchingDocumentsCount() {
                return ((d) this.b).getMatchingDocumentsCount();
            }

            @Override // qh3.e
            public List<u> getMatchingDocumentsList() {
                return Collections.unmodifiableList(((d) this.b).getMatchingDocumentsList());
            }

            @Override // qh3.e
            public w getRemoveListen() {
                return ((d) this.b).getRemoveListen();
            }

            @Override // qh3.e
            public y getRollback() {
                return ((d) this.b).getRollback();
            }

            @Override // qh3.e
            public a0 getRunQuery() {
                return ((d) this.b).getRunQuery();
            }

            @Override // qh3.e
            public h getStatus() {
                return ((d) this.b).getStatus();
            }

            @Override // qh3.e
            public c0 getUpdateDocument() {
                return ((d) this.b).getUpdateDocument();
            }

            @Override // qh3.e
            public boolean hasBatchGetDocuments() {
                return ((d) this.b).hasBatchGetDocuments();
            }

            @Override // qh3.e
            public boolean hasBeginTransaction() {
                return ((d) this.b).hasBeginTransaction();
            }

            @Override // qh3.e
            public boolean hasCommit() {
                return ((d) this.b).hasCommit();
            }

            @Override // qh3.e
            public boolean hasCreateDocument() {
                return ((d) this.b).hasCreateDocument();
            }

            @Override // qh3.e
            public boolean hasDatabaseContentsBeforeAction() {
                return ((d) this.b).hasDatabaseContentsBeforeAction();
            }

            @Override // qh3.e
            public boolean hasDeleteDocument() {
                return ((d) this.b).hasDeleteDocument();
            }

            @Override // qh3.e
            public boolean hasGetDocument() {
                return ((d) this.b).hasGetDocument();
            }

            @Override // qh3.e
            public boolean hasListCollectionIds() {
                return ((d) this.b).hasListCollectionIds();
            }

            @Override // qh3.e
            public boolean hasListDocuments() {
                return ((d) this.b).hasListDocuments();
            }

            @Override // qh3.e
            public boolean hasListen() {
                return ((d) this.b).hasListen();
            }

            @Override // qh3.e
            public boolean hasRemoveListen() {
                return ((d) this.b).hasRemoveListen();
            }

            @Override // qh3.e
            public boolean hasRollback() {
                return ((d) this.b).hasRollback();
            }

            @Override // qh3.e
            public boolean hasRunQuery() {
                return ((d) this.b).hasRunQuery();
            }

            @Override // qh3.e
            public boolean hasStatus() {
                return ((d) this.b).hasStatus();
            }

            @Override // qh3.e
            public boolean hasUpdateDocument() {
                return ((d) this.b).hasUpdateDocument();
            }

            public f mergeBatchGetDocuments(b bVar) {
                e();
                ((d) this.b).mergeBatchGetDocuments(bVar);
                return this;
            }

            public f mergeBeginTransaction(C0614d c0614d) {
                e();
                ((d) this.b).mergeBeginTransaction(c0614d);
                return this;
            }

            public f mergeCommit(g gVar) {
                e();
                ((d) this.b).mergeCommit(gVar);
                return this;
            }

            public f mergeCreateDocument(i iVar) {
                e();
                ((d) this.b).mergeCreateDocument(iVar);
                return this;
            }

            public f mergeDatabaseContentsBeforeAction(a0 a0Var) {
                e();
                ((d) this.b).mergeDatabaseContentsBeforeAction(a0Var);
                return this;
            }

            public f mergeDeleteDocument(k kVar) {
                e();
                ((d) this.b).mergeDeleteDocument(kVar);
                return this;
            }

            public f mergeGetDocument(m mVar) {
                e();
                ((d) this.b).mergeGetDocument(mVar);
                return this;
            }

            public f mergeListCollectionIds(o oVar) {
                e();
                ((d) this.b).mergeListCollectionIds(oVar);
                return this;
            }

            public f mergeListDocuments(q qVar) {
                e();
                ((d) this.b).mergeListDocuments(qVar);
                return this;
            }

            public f mergeListen(s sVar) {
                e();
                ((d) this.b).mergeListen(sVar);
                return this;
            }

            public f mergeRemoveListen(w wVar) {
                e();
                ((d) this.b).mergeRemoveListen(wVar);
                return this;
            }

            public f mergeRollback(y yVar) {
                e();
                ((d) this.b).mergeRollback(yVar);
                return this;
            }

            public f mergeRunQuery(a0 a0Var) {
                e();
                ((d) this.b).mergeRunQuery(a0Var);
                return this;
            }

            public f mergeStatus(h hVar) {
                e();
                ((d) this.b).mergeStatus(hVar);
                return this;
            }

            public f mergeUpdateDocument(c0 c0Var) {
                e();
                ((d) this.b).mergeUpdateDocument(c0Var);
                return this;
            }

            public f removeMatchingDocuments(int i) {
                e();
                ((d) this.b).removeMatchingDocuments(i);
                return this;
            }

            public f setBatchGetDocuments(b bVar) {
                e();
                ((d) this.b).setBatchGetDocuments(bVar);
                return this;
            }

            public f setBeginTransaction(C0614d c0614d) {
                e();
                ((d) this.b).setBeginTransaction(c0614d);
                return this;
            }

            public f setCommit(g gVar) {
                e();
                ((d) this.b).setCommit(gVar);
                return this;
            }

            public f setCreateDocument(i iVar) {
                e();
                ((d) this.b).setCreateDocument(iVar);
                return this;
            }

            public f setDatabaseContentsBeforeAction(a0 a0Var) {
                e();
                ((d) this.b).setDatabaseContentsBeforeAction(a0Var);
                return this;
            }

            public f setDeleteDocument(k kVar) {
                e();
                ((d) this.b).setDeleteDocument(kVar);
                return this;
            }

            public f setGetDocument(m mVar) {
                e();
                ((d) this.b).setGetDocument(mVar);
                return this;
            }

            public f setListCollectionIds(o oVar) {
                e();
                ((d) this.b).setListCollectionIds(oVar);
                return this;
            }

            public f setListDocuments(q qVar) {
                e();
                ((d) this.b).setListDocuments(qVar);
                return this;
            }

            public f setListen(s sVar) {
                e();
                ((d) this.b).setListen(sVar);
                return this;
            }

            public f setMatchingDocuments(int i, u uVar) {
                e();
                ((d) this.b).setMatchingDocuments(i, uVar);
                return this;
            }

            public f setRemoveListen(w wVar) {
                e();
                ((d) this.b).setRemoveListen(wVar);
                return this;
            }

            public f setRollback(y yVar) {
                e();
                ((d) this.b).setRollback(yVar);
                return this;
            }

            public f setRunQuery(a0 a0Var) {
                e();
                ((d) this.b).setRunQuery(a0Var);
                return this;
            }

            public f setStatus(h hVar) {
                e();
                ((d) this.b).setStatus(hVar);
                return this;
            }

            public f setUpdateDocument(c0 c0Var) {
                e();
                ((d) this.b).setUpdateDocument(c0Var);
                return this;
            }

            private f() {
                super(d.DEFAULT_INSTANCE);
            }

            public f addMatchingDocuments(int i, u uVar) {
                e();
                ((d) this.b).addMatchingDocuments(i, uVar);
                return this;
            }

            public f setBatchGetDocuments(b.a aVar) {
                e();
                ((d) this.b).setBatchGetDocuments(aVar.build());
                return this;
            }

            public f setBeginTransaction(C0614d.a aVar) {
                e();
                ((d) this.b).setBeginTransaction(aVar.build());
                return this;
            }

            public f setCommit(g.a aVar) {
                e();
                ((d) this.b).setCommit(aVar.build());
                return this;
            }

            public f setCreateDocument(i.a aVar) {
                e();
                ((d) this.b).setCreateDocument(aVar.build());
                return this;
            }

            public f setDatabaseContentsBeforeAction(a0.a aVar) {
                e();
                ((d) this.b).setDatabaseContentsBeforeAction(aVar.build());
                return this;
            }

            public f setDeleteDocument(k.a aVar) {
                e();
                ((d) this.b).setDeleteDocument(aVar.build());
                return this;
            }

            public f setGetDocument(m.a aVar) {
                e();
                ((d) this.b).setGetDocument(aVar.build());
                return this;
            }

            public f setListCollectionIds(o.a aVar) {
                e();
                ((d) this.b).setListCollectionIds(aVar.build());
                return this;
            }

            public f setListDocuments(q.a aVar) {
                e();
                ((d) this.b).setListDocuments(aVar.build());
                return this;
            }

            public f setListen(s.a aVar) {
                e();
                ((d) this.b).setListen(aVar.build());
                return this;
            }

            public f setMatchingDocuments(int i, u.a aVar) {
                e();
                ((d) this.b).setMatchingDocuments(i, aVar.build());
                return this;
            }

            public f setRemoveListen(w.a aVar) {
                e();
                ((d) this.b).setRemoveListen(aVar.build());
                return this;
            }

            public f setRollback(y.a aVar) {
                e();
                ((d) this.b).setRollback(aVar.build());
                return this;
            }

            public f setRunQuery(a0.a aVar) {
                e();
                ((d) this.b).setRunQuery(aVar.build());
                return this;
            }

            public f setStatus(h.a aVar) {
                e();
                ((d) this.b).setStatus(aVar.build());
                return this;
            }

            public f setUpdateDocument(c0.a aVar) {
                e();
                ((d) this.b).setUpdateDocument(aVar.build());
                return this;
            }

            public f addMatchingDocuments(u.a aVar) {
                e();
                ((d) this.b).addMatchingDocuments(aVar.build());
                return this;
            }

            public f addMatchingDocuments(int i, u.a aVar) {
                e();
                ((d) this.b).addMatchingDocuments(i, aVar.build());
                return this;
            }
        }

        public static final class g extends nq6<g, a> implements h {
            private static final g DEFAULT_INSTANCE;
            private static volatile y0c<g> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private ac2 request_;
            private cc2 response_;

            public static final class a extends nq6.b<g, a> implements h {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((g) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((g) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.h
                public ac2 getRequest() {
                    return ((g) this.b).getRequest();
                }

                @Override // qh3.d.h
                public cc2 getResponse() {
                    return ((g) this.b).getResponse();
                }

                @Override // qh3.d.h
                public boolean hasRequest() {
                    return ((g) this.b).hasRequest();
                }

                @Override // qh3.d.h
                public boolean hasResponse() {
                    return ((g) this.b).hasResponse();
                }

                public a mergeRequest(ac2 ac2Var) {
                    e();
                    ((g) this.b).mergeRequest(ac2Var);
                    return this;
                }

                public a mergeResponse(cc2 cc2Var) {
                    e();
                    ((g) this.b).mergeResponse(cc2Var);
                    return this;
                }

                public a setRequest(ac2 ac2Var) {
                    e();
                    ((g) this.b).setRequest(ac2Var);
                    return this;
                }

                public a setResponse(cc2 cc2Var) {
                    e();
                    ((g) this.b).setResponse(cc2Var);
                    return this;
                }

                private a() {
                    super(g.DEFAULT_INSTANCE);
                }

                public a setRequest(ac2.b bVar) {
                    e();
                    ((g) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(cc2.b bVar) {
                    e();
                    ((g) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                g gVar = new g();
                DEFAULT_INSTANCE = gVar;
                nq6.h0(g.class, gVar);
            }

            private g() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static g getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(ac2 ac2Var) {
                ac2Var.getClass();
                ac2 ac2Var2 = this.request_;
                if (ac2Var2 == null || ac2Var2 == ac2.getDefaultInstance()) {
                    this.request_ = ac2Var;
                } else {
                    this.request_ = ac2.newBuilder(this.request_).mergeFrom(ac2Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(cc2 cc2Var) {
                cc2Var.getClass();
                cc2 cc2Var2 = this.response_;
                if (cc2Var2 == null || cc2Var2 == cc2.getDefaultInstance()) {
                    this.response_ = cc2Var;
                } else {
                    this.response_ = cc2.newBuilder(this.response_).mergeFrom(cc2Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static g parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (g) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static g parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (g) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<g> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(ac2 ac2Var) {
                ac2Var.getClass();
                this.request_ = ac2Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(cc2 cc2Var) {
                cc2Var.getClass();
                this.response_ = cc2Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.h
            public ac2 getRequest() {
                ac2 ac2Var = this.request_;
                return ac2Var == null ? ac2.getDefaultInstance() : ac2Var;
            }

            @Override // qh3.d.h
            public cc2 getResponse() {
                cc2 cc2Var = this.response_;
                return cc2Var == null ? cc2.getDefaultInstance() : cc2Var;
            }

            @Override // qh3.d.h
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.h
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new g();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<g> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (g.class) {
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

            public static a newBuilder(g gVar) {
                return DEFAULT_INSTANCE.o(gVar);
            }

            public static g parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (g) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static g parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (g) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static g parseFrom(ui1 ui1Var) throws j18 {
                return (g) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static g parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (g) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static g parseFrom(byte[] bArr) throws j18 {
                return (g) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static g parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (g) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static g parseFrom(InputStream inputStream) throws IOException {
                return (g) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static g parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (g) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static g parseFrom(o42 o42Var) throws IOException {
                return (g) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static g parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (g) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface h extends nca {
            ac2 getRequest();

            cc2 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class i extends nq6<i, a> implements j {
            private static final i DEFAULT_INSTANCE;
            private static volatile y0c<i> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private p53 request_;
            private qa4 response_;

            public static final class a extends nq6.b<i, a> implements j {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((i) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((i) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.j
                public p53 getRequest() {
                    return ((i) this.b).getRequest();
                }

                @Override // qh3.d.j
                public qa4 getResponse() {
                    return ((i) this.b).getResponse();
                }

                @Override // qh3.d.j
                public boolean hasRequest() {
                    return ((i) this.b).hasRequest();
                }

                @Override // qh3.d.j
                public boolean hasResponse() {
                    return ((i) this.b).hasResponse();
                }

                public a mergeRequest(p53 p53Var) {
                    e();
                    ((i) this.b).mergeRequest(p53Var);
                    return this;
                }

                public a mergeResponse(qa4 qa4Var) {
                    e();
                    ((i) this.b).mergeResponse(qa4Var);
                    return this;
                }

                public a setRequest(p53 p53Var) {
                    e();
                    ((i) this.b).setRequest(p53Var);
                    return this;
                }

                public a setResponse(qa4 qa4Var) {
                    e();
                    ((i) this.b).setResponse(qa4Var);
                    return this;
                }

                private a() {
                    super(i.DEFAULT_INSTANCE);
                }

                public a setRequest(p53.b bVar) {
                    e();
                    ((i) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(qa4.b bVar) {
                    e();
                    ((i) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                i iVar = new i();
                DEFAULT_INSTANCE = iVar;
                nq6.h0(i.class, iVar);
            }

            private i() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static i getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(p53 p53Var) {
                p53Var.getClass();
                p53 p53Var2 = this.request_;
                if (p53Var2 == null || p53Var2 == p53.getDefaultInstance()) {
                    this.request_ = p53Var;
                } else {
                    this.request_ = p53.newBuilder(this.request_).mergeFrom(p53Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(qa4 qa4Var) {
                qa4Var.getClass();
                qa4 qa4Var2 = this.response_;
                if (qa4Var2 == null || qa4Var2 == qa4.getDefaultInstance()) {
                    this.response_ = qa4Var;
                } else {
                    this.response_ = qa4.newBuilder(this.response_).mergeFrom(qa4Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static i parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (i) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static i parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (i) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<i> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(p53 p53Var) {
                p53Var.getClass();
                this.request_ = p53Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(qa4 qa4Var) {
                qa4Var.getClass();
                this.response_ = qa4Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.j
            public p53 getRequest() {
                p53 p53Var = this.request_;
                return p53Var == null ? p53.getDefaultInstance() : p53Var;
            }

            @Override // qh3.d.j
            public qa4 getResponse() {
                qa4 qa4Var = this.response_;
                return qa4Var == null ? qa4.getDefaultInstance() : qa4Var;
            }

            @Override // qh3.d.j
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.j
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new i();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<i> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (i.class) {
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

            public static a newBuilder(i iVar) {
                return DEFAULT_INSTANCE.o(iVar);
            }

            public static i parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (i) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static i parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (i) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static i parseFrom(ui1 ui1Var) throws j18 {
                return (i) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static i parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (i) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static i parseFrom(byte[] bArr) throws j18 {
                return (i) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static i parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (i) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static i parseFrom(InputStream inputStream) throws IOException {
                return (i) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static i parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (i) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static i parseFrom(o42 o42Var) throws IOException {
                return (i) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static i parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (i) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface j extends nca {
            p53 getRequest();

            qa4 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class k extends nq6<k, a> implements l {
            private static final k DEFAULT_INSTANCE;
            private static volatile y0c<k> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private by3 request_;
            private jr4 response_;

            public static final class a extends nq6.b<k, a> implements l {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((k) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((k) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.l
                public by3 getRequest() {
                    return ((k) this.b).getRequest();
                }

                @Override // qh3.d.l
                public jr4 getResponse() {
                    return ((k) this.b).getResponse();
                }

                @Override // qh3.d.l
                public boolean hasRequest() {
                    return ((k) this.b).hasRequest();
                }

                @Override // qh3.d.l
                public boolean hasResponse() {
                    return ((k) this.b).hasResponse();
                }

                public a mergeRequest(by3 by3Var) {
                    e();
                    ((k) this.b).mergeRequest(by3Var);
                    return this;
                }

                public a mergeResponse(jr4 jr4Var) {
                    e();
                    ((k) this.b).mergeResponse(jr4Var);
                    return this;
                }

                public a setRequest(by3 by3Var) {
                    e();
                    ((k) this.b).setRequest(by3Var);
                    return this;
                }

                public a setResponse(jr4 jr4Var) {
                    e();
                    ((k) this.b).setResponse(jr4Var);
                    return this;
                }

                private a() {
                    super(k.DEFAULT_INSTANCE);
                }

                public a setRequest(by3.b bVar) {
                    e();
                    ((k) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(jr4.b bVar) {
                    e();
                    ((k) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                k kVar = new k();
                DEFAULT_INSTANCE = kVar;
                nq6.h0(k.class, kVar);
            }

            private k() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static k getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(by3 by3Var) {
                by3Var.getClass();
                by3 by3Var2 = this.request_;
                if (by3Var2 == null || by3Var2 == by3.getDefaultInstance()) {
                    this.request_ = by3Var;
                } else {
                    this.request_ = by3.newBuilder(this.request_).mergeFrom(by3Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(jr4 jr4Var) {
                jr4Var.getClass();
                jr4 jr4Var2 = this.response_;
                if (jr4Var2 == null || jr4Var2 == jr4.getDefaultInstance()) {
                    this.response_ = jr4Var;
                } else {
                    this.response_ = jr4.newBuilder(this.response_).mergeFrom(jr4Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static k parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (k) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static k parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (k) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<k> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(by3 by3Var) {
                by3Var.getClass();
                this.request_ = by3Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(jr4 jr4Var) {
                jr4Var.getClass();
                this.response_ = jr4Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.l
            public by3 getRequest() {
                by3 by3Var = this.request_;
                return by3Var == null ? by3.getDefaultInstance() : by3Var;
            }

            @Override // qh3.d.l
            public jr4 getResponse() {
                jr4 jr4Var = this.response_;
                return jr4Var == null ? jr4.getDefaultInstance() : jr4Var;
            }

            @Override // qh3.d.l
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.l
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new k();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<k> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (k.class) {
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

            public static a newBuilder(k kVar) {
                return DEFAULT_INSTANCE.o(kVar);
            }

            public static k parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (k) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static k parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (k) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static k parseFrom(ui1 ui1Var) throws j18 {
                return (k) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static k parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (k) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static k parseFrom(byte[] bArr) throws j18 {
                return (k) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static k parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (k) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static k parseFrom(InputStream inputStream) throws IOException {
                return (k) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static k parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (k) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static k parseFrom(o42 o42Var) throws IOException {
                return (k) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static k parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (k) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface l extends nca {
            by3 getRequest();

            jr4 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class m extends nq6<m, a> implements n {
            private static final m DEFAULT_INSTANCE;
            private static volatile y0c<m> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private zr6 request_;
            private qa4 response_;

            public static final class a extends nq6.b<m, a> implements n {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((m) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((m) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.n
                public zr6 getRequest() {
                    return ((m) this.b).getRequest();
                }

                @Override // qh3.d.n
                public qa4 getResponse() {
                    return ((m) this.b).getResponse();
                }

                @Override // qh3.d.n
                public boolean hasRequest() {
                    return ((m) this.b).hasRequest();
                }

                @Override // qh3.d.n
                public boolean hasResponse() {
                    return ((m) this.b).hasResponse();
                }

                public a mergeRequest(zr6 zr6Var) {
                    e();
                    ((m) this.b).mergeRequest(zr6Var);
                    return this;
                }

                public a mergeResponse(qa4 qa4Var) {
                    e();
                    ((m) this.b).mergeResponse(qa4Var);
                    return this;
                }

                public a setRequest(zr6 zr6Var) {
                    e();
                    ((m) this.b).setRequest(zr6Var);
                    return this;
                }

                public a setResponse(qa4 qa4Var) {
                    e();
                    ((m) this.b).setResponse(qa4Var);
                    return this;
                }

                private a() {
                    super(m.DEFAULT_INSTANCE);
                }

                public a setRequest(zr6.b bVar) {
                    e();
                    ((m) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(qa4.b bVar) {
                    e();
                    ((m) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                m mVar = new m();
                DEFAULT_INSTANCE = mVar;
                nq6.h0(m.class, mVar);
            }

            private m() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static m getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(zr6 zr6Var) {
                zr6Var.getClass();
                zr6 zr6Var2 = this.request_;
                if (zr6Var2 == null || zr6Var2 == zr6.getDefaultInstance()) {
                    this.request_ = zr6Var;
                } else {
                    this.request_ = zr6.newBuilder(this.request_).mergeFrom(zr6Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(qa4 qa4Var) {
                qa4Var.getClass();
                qa4 qa4Var2 = this.response_;
                if (qa4Var2 == null || qa4Var2 == qa4.getDefaultInstance()) {
                    this.response_ = qa4Var;
                } else {
                    this.response_ = qa4.newBuilder(this.response_).mergeFrom(qa4Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static m parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (m) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static m parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (m) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<m> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(zr6 zr6Var) {
                zr6Var.getClass();
                this.request_ = zr6Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(qa4 qa4Var) {
                qa4Var.getClass();
                this.response_ = qa4Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.n
            public zr6 getRequest() {
                zr6 zr6Var = this.request_;
                return zr6Var == null ? zr6.getDefaultInstance() : zr6Var;
            }

            @Override // qh3.d.n
            public qa4 getResponse() {
                qa4 qa4Var = this.response_;
                return qa4Var == null ? qa4.getDefaultInstance() : qa4Var;
            }

            @Override // qh3.d.n
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.n
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new m();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<m> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (m.class) {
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

            public static a newBuilder(m mVar) {
                return DEFAULT_INSTANCE.o(mVar);
            }

            public static m parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (m) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static m parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (m) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static m parseFrom(ui1 ui1Var) throws j18 {
                return (m) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static m parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (m) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static m parseFrom(byte[] bArr) throws j18 {
                return (m) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static m parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (m) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static m parseFrom(InputStream inputStream) throws IOException {
                return (m) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static m parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (m) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static m parseFrom(o42 o42Var) throws IOException {
                return (m) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static m parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (m) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface n extends nca {
            zr6 getRequest();

            qa4 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class o extends nq6<o, a> implements p {
            private static final o DEFAULT_INSTANCE;
            private static volatile y0c<o> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private qv8 request_;
            private sv8 response_;

            public static final class a extends nq6.b<o, a> implements p {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((o) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((o) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.p
                public qv8 getRequest() {
                    return ((o) this.b).getRequest();
                }

                @Override // qh3.d.p
                public sv8 getResponse() {
                    return ((o) this.b).getResponse();
                }

                @Override // qh3.d.p
                public boolean hasRequest() {
                    return ((o) this.b).hasRequest();
                }

                @Override // qh3.d.p
                public boolean hasResponse() {
                    return ((o) this.b).hasResponse();
                }

                public a mergeRequest(qv8 qv8Var) {
                    e();
                    ((o) this.b).mergeRequest(qv8Var);
                    return this;
                }

                public a mergeResponse(sv8 sv8Var) {
                    e();
                    ((o) this.b).mergeResponse(sv8Var);
                    return this;
                }

                public a setRequest(qv8 qv8Var) {
                    e();
                    ((o) this.b).setRequest(qv8Var);
                    return this;
                }

                public a setResponse(sv8 sv8Var) {
                    e();
                    ((o) this.b).setResponse(sv8Var);
                    return this;
                }

                private a() {
                    super(o.DEFAULT_INSTANCE);
                }

                public a setRequest(qv8.b bVar) {
                    e();
                    ((o) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(sv8.b bVar) {
                    e();
                    ((o) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                o oVar = new o();
                DEFAULT_INSTANCE = oVar;
                nq6.h0(o.class, oVar);
            }

            private o() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static o getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(qv8 qv8Var) {
                qv8Var.getClass();
                qv8 qv8Var2 = this.request_;
                if (qv8Var2 == null || qv8Var2 == qv8.getDefaultInstance()) {
                    this.request_ = qv8Var;
                } else {
                    this.request_ = qv8.newBuilder(this.request_).mergeFrom(qv8Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(sv8 sv8Var) {
                sv8Var.getClass();
                sv8 sv8Var2 = this.response_;
                if (sv8Var2 == null || sv8Var2 == sv8.getDefaultInstance()) {
                    this.response_ = sv8Var;
                } else {
                    this.response_ = sv8.newBuilder(this.response_).mergeFrom(sv8Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static o parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (o) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static o parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (o) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<o> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(qv8 qv8Var) {
                qv8Var.getClass();
                this.request_ = qv8Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(sv8 sv8Var) {
                sv8Var.getClass();
                this.response_ = sv8Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.p
            public qv8 getRequest() {
                qv8 qv8Var = this.request_;
                return qv8Var == null ? qv8.getDefaultInstance() : qv8Var;
            }

            @Override // qh3.d.p
            public sv8 getResponse() {
                sv8 sv8Var = this.response_;
                return sv8Var == null ? sv8.getDefaultInstance() : sv8Var;
            }

            @Override // qh3.d.p
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.p
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new o();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<o> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (o.class) {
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

            public static a newBuilder(o oVar) {
                return DEFAULT_INSTANCE.o(oVar);
            }

            public static o parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (o) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static o parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (o) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static o parseFrom(ui1 ui1Var) throws j18 {
                return (o) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static o parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (o) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static o parseFrom(byte[] bArr) throws j18 {
                return (o) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static o parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (o) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static o parseFrom(InputStream inputStream) throws IOException {
                return (o) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static o parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (o) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static o parseFrom(o42 o42Var) throws IOException {
                return (o) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static o parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (o) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface p extends nca {
            qv8 getRequest();

            sv8 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class q extends nq6<q, a> implements r {
            private static final q DEFAULT_INSTANCE;
            private static volatile y0c<q> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private wv8 request_;
            private yv8 response_;

            public static final class a extends nq6.b<q, a> implements r {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((q) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((q) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.r
                public wv8 getRequest() {
                    return ((q) this.b).getRequest();
                }

                @Override // qh3.d.r
                public yv8 getResponse() {
                    return ((q) this.b).getResponse();
                }

                @Override // qh3.d.r
                public boolean hasRequest() {
                    return ((q) this.b).hasRequest();
                }

                @Override // qh3.d.r
                public boolean hasResponse() {
                    return ((q) this.b).hasResponse();
                }

                public a mergeRequest(wv8 wv8Var) {
                    e();
                    ((q) this.b).mergeRequest(wv8Var);
                    return this;
                }

                public a mergeResponse(yv8 yv8Var) {
                    e();
                    ((q) this.b).mergeResponse(yv8Var);
                    return this;
                }

                public a setRequest(wv8 wv8Var) {
                    e();
                    ((q) this.b).setRequest(wv8Var);
                    return this;
                }

                public a setResponse(yv8 yv8Var) {
                    e();
                    ((q) this.b).setResponse(yv8Var);
                    return this;
                }

                private a() {
                    super(q.DEFAULT_INSTANCE);
                }

                public a setRequest(wv8.b bVar) {
                    e();
                    ((q) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(yv8.b bVar) {
                    e();
                    ((q) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                q qVar = new q();
                DEFAULT_INSTANCE = qVar;
                nq6.h0(q.class, qVar);
            }

            private q() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static q getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(wv8 wv8Var) {
                wv8Var.getClass();
                wv8 wv8Var2 = this.request_;
                if (wv8Var2 == null || wv8Var2 == wv8.getDefaultInstance()) {
                    this.request_ = wv8Var;
                } else {
                    this.request_ = wv8.newBuilder(this.request_).mergeFrom(wv8Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(yv8 yv8Var) {
                yv8Var.getClass();
                yv8 yv8Var2 = this.response_;
                if (yv8Var2 == null || yv8Var2 == yv8.getDefaultInstance()) {
                    this.response_ = yv8Var;
                } else {
                    this.response_ = yv8.newBuilder(this.response_).mergeFrom(yv8Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static q parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (q) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static q parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (q) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<q> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(wv8 wv8Var) {
                wv8Var.getClass();
                this.request_ = wv8Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(yv8 yv8Var) {
                yv8Var.getClass();
                this.response_ = yv8Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.r
            public wv8 getRequest() {
                wv8 wv8Var = this.request_;
                return wv8Var == null ? wv8.getDefaultInstance() : wv8Var;
            }

            @Override // qh3.d.r
            public yv8 getResponse() {
                yv8 yv8Var = this.response_;
                return yv8Var == null ? yv8.getDefaultInstance() : yv8Var;
            }

            @Override // qh3.d.r
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.r
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new q();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<q> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (q.class) {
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

            public static a newBuilder(q qVar) {
                return DEFAULT_INSTANCE.o(qVar);
            }

            public static q parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (q) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static q parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (q) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static q parseFrom(ui1 ui1Var) throws j18 {
                return (q) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static q parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (q) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static q parseFrom(byte[] bArr) throws j18 {
                return (q) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static q parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (q) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static q parseFrom(InputStream inputStream) throws IOException {
                return (q) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static q parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (q) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static q parseFrom(o42 o42Var) throws IOException {
                return (q) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static q parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (q) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface r extends nca {
            wv8 getRequest();

            yv8 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class s extends nq6<s, a> implements t {
            private static final s DEFAULT_INSTANCE;
            private static volatile y0c<s> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private fx8 request_;
            private hx8 response_;

            public static final class a extends nq6.b<s, a> implements t {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((s) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((s) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.t
                public fx8 getRequest() {
                    return ((s) this.b).getRequest();
                }

                @Override // qh3.d.t
                public hx8 getResponse() {
                    return ((s) this.b).getResponse();
                }

                @Override // qh3.d.t
                public boolean hasRequest() {
                    return ((s) this.b).hasRequest();
                }

                @Override // qh3.d.t
                public boolean hasResponse() {
                    return ((s) this.b).hasResponse();
                }

                public a mergeRequest(fx8 fx8Var) {
                    e();
                    ((s) this.b).mergeRequest(fx8Var);
                    return this;
                }

                public a mergeResponse(hx8 hx8Var) {
                    e();
                    ((s) this.b).mergeResponse(hx8Var);
                    return this;
                }

                public a setRequest(fx8 fx8Var) {
                    e();
                    ((s) this.b).setRequest(fx8Var);
                    return this;
                }

                public a setResponse(hx8 hx8Var) {
                    e();
                    ((s) this.b).setResponse(hx8Var);
                    return this;
                }

                private a() {
                    super(s.DEFAULT_INSTANCE);
                }

                public a setRequest(fx8.b bVar) {
                    e();
                    ((s) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(hx8.b bVar) {
                    e();
                    ((s) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                s sVar = new s();
                DEFAULT_INSTANCE = sVar;
                nq6.h0(s.class, sVar);
            }

            private s() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static s getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(fx8 fx8Var) {
                fx8Var.getClass();
                fx8 fx8Var2 = this.request_;
                if (fx8Var2 == null || fx8Var2 == fx8.getDefaultInstance()) {
                    this.request_ = fx8Var;
                } else {
                    this.request_ = fx8.newBuilder(this.request_).mergeFrom(fx8Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(hx8 hx8Var) {
                hx8Var.getClass();
                hx8 hx8Var2 = this.response_;
                if (hx8Var2 == null || hx8Var2 == hx8.getDefaultInstance()) {
                    this.response_ = hx8Var;
                } else {
                    this.response_ = hx8.newBuilder(this.response_).mergeFrom(hx8Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static s parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (s) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static s parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (s) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<s> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(fx8 fx8Var) {
                fx8Var.getClass();
                this.request_ = fx8Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(hx8 hx8Var) {
                hx8Var.getClass();
                this.response_ = hx8Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.t
            public fx8 getRequest() {
                fx8 fx8Var = this.request_;
                return fx8Var == null ? fx8.getDefaultInstance() : fx8Var;
            }

            @Override // qh3.d.t
            public hx8 getResponse() {
                hx8 hx8Var = this.response_;
                return hx8Var == null ? hx8.getDefaultInstance() : hx8Var;
            }

            @Override // qh3.d.t
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.t
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new s();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<s> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (s.class) {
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

            public static a newBuilder(s sVar) {
                return DEFAULT_INSTANCE.o(sVar);
            }

            public static s parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (s) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static s parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (s) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static s parseFrom(ui1 ui1Var) throws j18 {
                return (s) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static s parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (s) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static s parseFrom(byte[] bArr) throws j18 {
                return (s) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static s parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (s) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static s parseFrom(InputStream inputStream) throws IOException {
                return (s) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static s parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (s) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static s parseFrom(o42 o42Var) throws IOException {
                return (s) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static s parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (s) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface t extends nca {
            fx8 getRequest();

            hx8 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        public static final class u extends nq6<u, a> implements v {
            private static final u DEFAULT_INSTANCE;
            public static final int LISTEN_RESPONSE_FIELD_NUMBER = 1;
            public static final int MATCHING_DOCUMENTS_FIELD_NUMBER = 2;
            private static volatile y0c<u> PARSER;
            private int bitField0_;
            private hx8 listenResponse_;
            private vud matchingDocuments_;

            public static final class a extends nq6.b<u, a> implements v {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearListenResponse() {
                    e();
                    ((u) this.b).clearListenResponse();
                    return this;
                }

                public a clearMatchingDocuments() {
                    e();
                    ((u) this.b).clearMatchingDocuments();
                    return this;
                }

                @Override // qh3.d.v
                public hx8 getListenResponse() {
                    return ((u) this.b).getListenResponse();
                }

                @Override // qh3.d.v
                public vud getMatchingDocuments() {
                    return ((u) this.b).getMatchingDocuments();
                }

                @Override // qh3.d.v
                public boolean hasListenResponse() {
                    return ((u) this.b).hasListenResponse();
                }

                @Override // qh3.d.v
                public boolean hasMatchingDocuments() {
                    return ((u) this.b).hasMatchingDocuments();
                }

                public a mergeListenResponse(hx8 hx8Var) {
                    e();
                    ((u) this.b).mergeListenResponse(hx8Var);
                    return this;
                }

                public a mergeMatchingDocuments(vud vudVar) {
                    e();
                    ((u) this.b).mergeMatchingDocuments(vudVar);
                    return this;
                }

                public a setListenResponse(hx8 hx8Var) {
                    e();
                    ((u) this.b).setListenResponse(hx8Var);
                    return this;
                }

                public a setMatchingDocuments(vud vudVar) {
                    e();
                    ((u) this.b).setMatchingDocuments(vudVar);
                    return this;
                }

                private a() {
                    super(u.DEFAULT_INSTANCE);
                }

                public a setListenResponse(hx8.b bVar) {
                    e();
                    ((u) this.b).setListenResponse(bVar.build());
                    return this;
                }

                public a setMatchingDocuments(vud.b bVar) {
                    e();
                    ((u) this.b).setMatchingDocuments(bVar.build());
                    return this;
                }
            }

            static {
                u uVar = new u();
                DEFAULT_INSTANCE = uVar;
                nq6.h0(u.class, uVar);
            }

            private u() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearListenResponse() {
                this.listenResponse_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearMatchingDocuments() {
                this.matchingDocuments_ = null;
                this.bitField0_ &= -3;
            }

            public static u getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeListenResponse(hx8 hx8Var) {
                hx8Var.getClass();
                hx8 hx8Var2 = this.listenResponse_;
                if (hx8Var2 == null || hx8Var2 == hx8.getDefaultInstance()) {
                    this.listenResponse_ = hx8Var;
                } else {
                    this.listenResponse_ = hx8.newBuilder(this.listenResponse_).mergeFrom(hx8Var).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeMatchingDocuments(vud vudVar) {
                vudVar.getClass();
                vud vudVar2 = this.matchingDocuments_;
                if (vudVar2 == null || vudVar2 == vud.getDefaultInstance()) {
                    this.matchingDocuments_ = vudVar;
                } else {
                    this.matchingDocuments_ = vud.newBuilder(this.matchingDocuments_).mergeFrom(vudVar).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static u parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (u) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static u parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (u) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<u> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setListenResponse(hx8 hx8Var) {
                hx8Var.getClass();
                this.listenResponse_ = hx8Var;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setMatchingDocuments(vud vudVar) {
                vudVar.getClass();
                this.matchingDocuments_ = vudVar;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.v
            public hx8 getListenResponse() {
                hx8 hx8Var = this.listenResponse_;
                return hx8Var == null ? hx8.getDefaultInstance() : hx8Var;
            }

            @Override // qh3.d.v
            public vud getMatchingDocuments() {
                vud vudVar = this.matchingDocuments_;
                return vudVar == null ? vud.getDefaultInstance() : vudVar;
            }

            @Override // qh3.d.v
            public boolean hasListenResponse() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.v
            public boolean hasMatchingDocuments() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new u();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "listenResponse_", "matchingDocuments_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<u> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (u.class) {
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

            public static a newBuilder(u uVar) {
                return DEFAULT_INSTANCE.o(uVar);
            }

            public static u parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (u) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static u parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (u) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static u parseFrom(ui1 ui1Var) throws j18 {
                return (u) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static u parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (u) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static u parseFrom(byte[] bArr) throws j18 {
                return (u) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static u parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (u) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static u parseFrom(InputStream inputStream) throws IOException {
                return (u) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static u parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (u) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static u parseFrom(o42 o42Var) throws IOException {
                return (u) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static u parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (u) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface v extends nca {
            hx8 getListenResponse();

            vud getMatchingDocuments();

            boolean hasListenResponse();

            boolean hasMatchingDocuments();
        }

        public static final class w extends nq6<w, a> implements x {
            private static final w DEFAULT_INSTANCE;
            private static volatile y0c<w> PARSER = null;
            public static final int TARGET_ID_FIELD_NUMBER = 1;
            private int targetId_;

            public static final class a extends nq6.b<w, a> implements x {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearTargetId() {
                    e();
                    ((w) this.b).clearTargetId();
                    return this;
                }

                @Override // qh3.d.x
                public int getTargetId() {
                    return ((w) this.b).getTargetId();
                }

                public a setTargetId(int i) {
                    e();
                    ((w) this.b).setTargetId(i);
                    return this;
                }

                private a() {
                    super(w.DEFAULT_INSTANCE);
                }
            }

            static {
                w wVar = new w();
                DEFAULT_INSTANCE = wVar;
                nq6.h0(w.class, wVar);
            }

            private w() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearTargetId() {
                this.targetId_ = 0;
            }

            public static w getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static w parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (w) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static w parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (w) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<w> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTargetId(int i) {
                this.targetId_ = i;
            }

            @Override // qh3.d.x
            public int getTargetId() {
                return this.targetId_;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new w();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"targetId_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<w> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (w.class) {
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

            public static a newBuilder(w wVar) {
                return DEFAULT_INSTANCE.o(wVar);
            }

            public static w parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (w) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static w parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (w) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static w parseFrom(ui1 ui1Var) throws j18 {
                return (w) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static w parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (w) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static w parseFrom(byte[] bArr) throws j18 {
                return (w) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static w parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (w) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static w parseFrom(InputStream inputStream) throws IOException {
                return (w) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static w parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (w) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static w parseFrom(o42 o42Var) throws IOException {
                return (w) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static w parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (w) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface x extends nca {
            int getTargetId();
        }

        public static final class y extends nq6<y, a> implements z {
            private static final y DEFAULT_INSTANCE;
            private static volatile y0c<y> PARSER = null;
            public static final int REQUEST_FIELD_NUMBER = 1;
            public static final int RESPONSE_FIELD_NUMBER = 2;
            private int bitField0_;
            private csd request_;
            private jr4 response_;

            public static final class a extends nq6.b<y, a> implements z {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearRequest() {
                    e();
                    ((y) this.b).clearRequest();
                    return this;
                }

                public a clearResponse() {
                    e();
                    ((y) this.b).clearResponse();
                    return this;
                }

                @Override // qh3.d.z
                public csd getRequest() {
                    return ((y) this.b).getRequest();
                }

                @Override // qh3.d.z
                public jr4 getResponse() {
                    return ((y) this.b).getResponse();
                }

                @Override // qh3.d.z
                public boolean hasRequest() {
                    return ((y) this.b).hasRequest();
                }

                @Override // qh3.d.z
                public boolean hasResponse() {
                    return ((y) this.b).hasResponse();
                }

                public a mergeRequest(csd csdVar) {
                    e();
                    ((y) this.b).mergeRequest(csdVar);
                    return this;
                }

                public a mergeResponse(jr4 jr4Var) {
                    e();
                    ((y) this.b).mergeResponse(jr4Var);
                    return this;
                }

                public a setRequest(csd csdVar) {
                    e();
                    ((y) this.b).setRequest(csdVar);
                    return this;
                }

                public a setResponse(jr4 jr4Var) {
                    e();
                    ((y) this.b).setResponse(jr4Var);
                    return this;
                }

                private a() {
                    super(y.DEFAULT_INSTANCE);
                }

                public a setRequest(csd.b bVar) {
                    e();
                    ((y) this.b).setRequest(bVar.build());
                    return this;
                }

                public a setResponse(jr4.b bVar) {
                    e();
                    ((y) this.b).setResponse(bVar.build());
                    return this;
                }
            }

            static {
                y yVar = new y();
                DEFAULT_INSTANCE = yVar;
                nq6.h0(y.class, yVar);
            }

            private y() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRequest() {
                this.request_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
                this.bitField0_ &= -3;
            }

            public static y getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeRequest(csd csdVar) {
                csdVar.getClass();
                csd csdVar2 = this.request_;
                if (csdVar2 == null || csdVar2 == csd.getDefaultInstance()) {
                    this.request_ = csdVar;
                } else {
                    this.request_ = csd.newBuilder(this.request_).mergeFrom(csdVar).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeResponse(jr4 jr4Var) {
                jr4Var.getClass();
                jr4 jr4Var2 = this.response_;
                if (jr4Var2 == null || jr4Var2 == jr4.getDefaultInstance()) {
                    this.response_ = jr4Var;
                } else {
                    this.response_ = jr4.newBuilder(this.response_).mergeFrom(jr4Var).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static y parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (y) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static y parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (y) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<y> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRequest(csd csdVar) {
                csdVar.getClass();
                this.request_ = csdVar;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setResponse(jr4 jr4Var) {
                jr4Var.getClass();
                this.response_ = jr4Var;
                this.bitField0_ |= 2;
            }

            @Override // qh3.d.z
            public csd getRequest() {
                csd csdVar = this.request_;
                return csdVar == null ? csd.getDefaultInstance() : csdVar;
            }

            @Override // qh3.d.z
            public jr4 getResponse() {
                jr4 jr4Var = this.response_;
                return jr4Var == null ? jr4.getDefaultInstance() : jr4Var;
            }

            @Override // qh3.d.z
            public boolean hasRequest() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // qh3.d.z
            public boolean hasResponse() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new y();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<y> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (y.class) {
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

            public static a newBuilder(y yVar) {
                return DEFAULT_INSTANCE.o(yVar);
            }

            public static y parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (y) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static y parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (y) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static y parseFrom(ui1 ui1Var) throws j18 {
                return (y) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static y parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (y) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static y parseFrom(byte[] bArr) throws j18 {
                return (y) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static y parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (y) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static y parseFrom(InputStream inputStream) throws IOException {
                return (y) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static y parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (y) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static y parseFrom(o42 o42Var) throws IOException {
                return (y) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static y parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (y) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface z extends nca {
            csd getRequest();

            jr4 getResponse();

            boolean hasRequest();

            boolean hasResponse();
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            nq6.h0(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMatchingDocuments(Iterable<? extends u> iterable) {
            ensureMatchingDocumentsIsMutable();
            e3.b(iterable, this.matchingDocuments_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMatchingDocuments(u uVar) {
            uVar.getClass();
            ensureMatchingDocumentsIsMutable();
            this.matchingDocuments_.add(uVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.actionCase_ = 0;
            this.action_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBatchGetDocuments() {
            if (this.actionCase_ == 10) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBeginTransaction() {
            if (this.actionCase_ == 6) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCommit() {
            if (this.actionCase_ == 7) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCreateDocument() {
            if (this.actionCase_ == 3) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDatabaseContentsBeforeAction() {
            this.databaseContentsBeforeAction_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeleteDocument() {
            if (this.actionCase_ == 5) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGetDocument() {
            if (this.actionCase_ == 1) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListCollectionIds() {
            if (this.actionCase_ == 9) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListDocuments() {
            if (this.actionCase_ == 2) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListen() {
            if (this.actionCase_ == 12) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMatchingDocuments() {
            this.matchingDocuments_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRemoveListen() {
            if (this.actionCase_ == 13) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRollback() {
            if (this.actionCase_ == 8) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRunQuery() {
            if (this.actionCase_ == 11) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdateDocument() {
            if (this.actionCase_ == 4) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        private void ensureMatchingDocumentsIsMutable() {
            cx7.k<u> kVar = this.matchingDocuments_;
            if (kVar.isModifiable()) {
                return;
            }
            this.matchingDocuments_ = nq6.P(kVar);
        }

        public static d getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBatchGetDocuments(b bVar) {
            bVar.getClass();
            if (this.actionCase_ != 10 || this.action_ == b.getDefaultInstance()) {
                this.action_ = bVar;
            } else {
                this.action_ = b.newBuilder((b) this.action_).mergeFrom(bVar).buildPartial();
            }
            this.actionCase_ = 10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBeginTransaction(C0614d c0614d) {
            c0614d.getClass();
            if (this.actionCase_ != 6 || this.action_ == C0614d.getDefaultInstance()) {
                this.action_ = c0614d;
            } else {
                this.action_ = C0614d.newBuilder((C0614d) this.action_).mergeFrom(c0614d).buildPartial();
            }
            this.actionCase_ = 6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCommit(g gVar) {
            gVar.getClass();
            if (this.actionCase_ != 7 || this.action_ == g.getDefaultInstance()) {
                this.action_ = gVar;
            } else {
                this.action_ = g.newBuilder((g) this.action_).mergeFrom(gVar).buildPartial();
            }
            this.actionCase_ = 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCreateDocument(i iVar) {
            iVar.getClass();
            if (this.actionCase_ != 3 || this.action_ == i.getDefaultInstance()) {
                this.action_ = iVar;
            } else {
                this.action_ = i.newBuilder((i) this.action_).mergeFrom(iVar).buildPartial();
            }
            this.actionCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDatabaseContentsBeforeAction(a0 a0Var) {
            a0Var.getClass();
            a0 a0Var2 = this.databaseContentsBeforeAction_;
            if (a0Var2 == null || a0Var2 == a0.getDefaultInstance()) {
                this.databaseContentsBeforeAction_ = a0Var;
            } else {
                this.databaseContentsBeforeAction_ = a0.newBuilder(this.databaseContentsBeforeAction_).mergeFrom(a0Var).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDeleteDocument(k kVar) {
            kVar.getClass();
            if (this.actionCase_ != 5 || this.action_ == k.getDefaultInstance()) {
                this.action_ = kVar;
            } else {
                this.action_ = k.newBuilder((k) this.action_).mergeFrom(kVar).buildPartial();
            }
            this.actionCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeGetDocument(m mVar) {
            mVar.getClass();
            if (this.actionCase_ != 1 || this.action_ == m.getDefaultInstance()) {
                this.action_ = mVar;
            } else {
                this.action_ = m.newBuilder((m) this.action_).mergeFrom(mVar).buildPartial();
            }
            this.actionCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListCollectionIds(o oVar) {
            oVar.getClass();
            if (this.actionCase_ != 9 || this.action_ == o.getDefaultInstance()) {
                this.action_ = oVar;
            } else {
                this.action_ = o.newBuilder((o) this.action_).mergeFrom(oVar).buildPartial();
            }
            this.actionCase_ = 9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListDocuments(q qVar) {
            qVar.getClass();
            if (this.actionCase_ != 2 || this.action_ == q.getDefaultInstance()) {
                this.action_ = qVar;
            } else {
                this.action_ = q.newBuilder((q) this.action_).mergeFrom(qVar).buildPartial();
            }
            this.actionCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListen(s sVar) {
            sVar.getClass();
            if (this.actionCase_ != 12 || this.action_ == s.getDefaultInstance()) {
                this.action_ = sVar;
            } else {
                this.action_ = s.newBuilder((s) this.action_).mergeFrom(sVar).buildPartial();
            }
            this.actionCase_ = 12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRemoveListen(w wVar) {
            wVar.getClass();
            if (this.actionCase_ != 13 || this.action_ == w.getDefaultInstance()) {
                this.action_ = wVar;
            } else {
                this.action_ = w.newBuilder((w) this.action_).mergeFrom(wVar).buildPartial();
            }
            this.actionCase_ = 13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRollback(y yVar) {
            yVar.getClass();
            if (this.actionCase_ != 8 || this.action_ == y.getDefaultInstance()) {
                this.action_ = yVar;
            } else {
                this.action_ = y.newBuilder((y) this.action_).mergeFrom(yVar).buildPartial();
            }
            this.actionCase_ = 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRunQuery(a0 a0Var) {
            a0Var.getClass();
            if (this.actionCase_ != 11 || this.action_ == a0.getDefaultInstance()) {
                this.action_ = a0Var;
            } else {
                this.action_ = a0.newBuilder((a0) this.action_).mergeFrom(a0Var).buildPartial();
            }
            this.actionCase_ = 11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeStatus(h hVar) {
            hVar.getClass();
            h hVar2 = this.status_;
            if (hVar2 == null || hVar2 == h.getDefaultInstance()) {
                this.status_ = hVar;
            } else {
                this.status_ = h.newBuilder(this.status_).mergeFrom(hVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeUpdateDocument(c0 c0Var) {
            c0Var.getClass();
            if (this.actionCase_ != 4 || this.action_ == c0.getDefaultInstance()) {
                this.action_ = c0Var;
            } else {
                this.action_ = c0.newBuilder((c0) this.action_).mergeFrom(c0Var).buildPartial();
            }
            this.actionCase_ = 4;
        }

        public static f newBuilder() {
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
        public void removeMatchingDocuments(int i2) {
            ensureMatchingDocumentsIsMutable();
            this.matchingDocuments_.remove(i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBatchGetDocuments(b bVar) {
            bVar.getClass();
            this.action_ = bVar;
            this.actionCase_ = 10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBeginTransaction(C0614d c0614d) {
            c0614d.getClass();
            this.action_ = c0614d;
            this.actionCase_ = 6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommit(g gVar) {
            gVar.getClass();
            this.action_ = gVar;
            this.actionCase_ = 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreateDocument(i iVar) {
            iVar.getClass();
            this.action_ = iVar;
            this.actionCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDatabaseContentsBeforeAction(a0 a0Var) {
            a0Var.getClass();
            this.databaseContentsBeforeAction_ = a0Var;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeleteDocument(k kVar) {
            kVar.getClass();
            this.action_ = kVar;
            this.actionCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGetDocument(m mVar) {
            mVar.getClass();
            this.action_ = mVar;
            this.actionCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListCollectionIds(o oVar) {
            oVar.getClass();
            this.action_ = oVar;
            this.actionCase_ = 9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListDocuments(q qVar) {
            qVar.getClass();
            this.action_ = qVar;
            this.actionCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListen(s sVar) {
            sVar.getClass();
            this.action_ = sVar;
            this.actionCase_ = 12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMatchingDocuments(int i2, u uVar) {
            uVar.getClass();
            ensureMatchingDocumentsIsMutable();
            this.matchingDocuments_.set(i2, uVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRemoveListen(w wVar) {
            wVar.getClass();
            this.action_ = wVar;
            this.actionCase_ = 13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRollback(y yVar) {
            yVar.getClass();
            this.action_ = yVar;
            this.actionCase_ = 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRunQuery(a0 a0Var) {
            a0Var.getClass();
            this.action_ = a0Var;
            this.actionCase_ = 11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(h hVar) {
            hVar.getClass();
            this.status_ = hVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpdateDocument(c0 c0Var) {
            c0Var.getClass();
            this.action_ = c0Var;
            this.actionCase_ = 4;
        }

        @Override // qh3.e
        public a getActionCase() {
            return a.forNumber(this.actionCase_);
        }

        @Override // qh3.e
        public b getBatchGetDocuments() {
            return this.actionCase_ == 10 ? (b) this.action_ : b.getDefaultInstance();
        }

        @Override // qh3.e
        public C0614d getBeginTransaction() {
            return this.actionCase_ == 6 ? (C0614d) this.action_ : C0614d.getDefaultInstance();
        }

        @Override // qh3.e
        public g getCommit() {
            return this.actionCase_ == 7 ? (g) this.action_ : g.getDefaultInstance();
        }

        @Override // qh3.e
        public i getCreateDocument() {
            return this.actionCase_ == 3 ? (i) this.action_ : i.getDefaultInstance();
        }

        @Override // qh3.e
        public a0 getDatabaseContentsBeforeAction() {
            a0 a0Var = this.databaseContentsBeforeAction_;
            return a0Var == null ? a0.getDefaultInstance() : a0Var;
        }

        @Override // qh3.e
        public k getDeleteDocument() {
            return this.actionCase_ == 5 ? (k) this.action_ : k.getDefaultInstance();
        }

        @Override // qh3.e
        public m getGetDocument() {
            return this.actionCase_ == 1 ? (m) this.action_ : m.getDefaultInstance();
        }

        @Override // qh3.e
        public o getListCollectionIds() {
            return this.actionCase_ == 9 ? (o) this.action_ : o.getDefaultInstance();
        }

        @Override // qh3.e
        public q getListDocuments() {
            return this.actionCase_ == 2 ? (q) this.action_ : q.getDefaultInstance();
        }

        @Override // qh3.e
        public s getListen() {
            return this.actionCase_ == 12 ? (s) this.action_ : s.getDefaultInstance();
        }

        @Override // qh3.e
        public u getMatchingDocuments(int i2) {
            return this.matchingDocuments_.get(i2);
        }

        @Override // qh3.e
        public int getMatchingDocumentsCount() {
            return this.matchingDocuments_.size();
        }

        @Override // qh3.e
        public List<u> getMatchingDocumentsList() {
            return this.matchingDocuments_;
        }

        public v getMatchingDocumentsOrBuilder(int i2) {
            return this.matchingDocuments_.get(i2);
        }

        public List<? extends v> getMatchingDocumentsOrBuilderList() {
            return this.matchingDocuments_;
        }

        @Override // qh3.e
        public w getRemoveListen() {
            return this.actionCase_ == 13 ? (w) this.action_ : w.getDefaultInstance();
        }

        @Override // qh3.e
        public y getRollback() {
            return this.actionCase_ == 8 ? (y) this.action_ : y.getDefaultInstance();
        }

        @Override // qh3.e
        public a0 getRunQuery() {
            return this.actionCase_ == 11 ? (a0) this.action_ : a0.getDefaultInstance();
        }

        @Override // qh3.e
        public h getStatus() {
            h hVar = this.status_;
            return hVar == null ? h.getDefaultInstance() : hVar;
        }

        @Override // qh3.e
        public c0 getUpdateDocument() {
            return this.actionCase_ == 4 ? (c0) this.action_ : c0.getDefaultInstance();
        }

        @Override // qh3.e
        public boolean hasBatchGetDocuments() {
            return this.actionCase_ == 10;
        }

        @Override // qh3.e
        public boolean hasBeginTransaction() {
            return this.actionCase_ == 6;
        }

        @Override // qh3.e
        public boolean hasCommit() {
            return this.actionCase_ == 7;
        }

        @Override // qh3.e
        public boolean hasCreateDocument() {
            return this.actionCase_ == 3;
        }

        @Override // qh3.e
        public boolean hasDatabaseContentsBeforeAction() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // qh3.e
        public boolean hasDeleteDocument() {
            return this.actionCase_ == 5;
        }

        @Override // qh3.e
        public boolean hasGetDocument() {
            return this.actionCase_ == 1;
        }

        @Override // qh3.e
        public boolean hasListCollectionIds() {
            return this.actionCase_ == 9;
        }

        @Override // qh3.e
        public boolean hasListDocuments() {
            return this.actionCase_ == 2;
        }

        @Override // qh3.e
        public boolean hasListen() {
            return this.actionCase_ == 12;
        }

        @Override // qh3.e
        public boolean hasRemoveListen() {
            return this.actionCase_ == 13;
        }

        @Override // qh3.e
        public boolean hasRollback() {
            return this.actionCase_ == 8;
        }

        @Override // qh3.e
        public boolean hasRunQuery() {
            return this.actionCase_ == 11;
        }

        @Override // qh3.e
        public boolean hasStatus() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // qh3.e
        public boolean hasUpdateDocument() {
            return this.actionCase_ == 4;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new f(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0010\u0001\u0001\u0001Ë\u0010\u0000\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000Éဉ\u0000Êဉ\u0001Ë\u001b", new Object[]{"action_", "actionCase_", "bitField0_", m.class, q.class, i.class, c0.class, k.class, C0614d.class, g.class, y.class, o.class, b.class, a0.class, s.class, w.class, "status_", "databaseContentsBeforeAction_", "matchingDocuments_", u.class});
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

        public static f newBuilder(d dVar) {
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
        public void addMatchingDocuments(int i2, u uVar) {
            uVar.getClass();
            ensureMatchingDocumentsIsMutable();
            this.matchingDocuments_.add(i2, uVar);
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
        d.a getActionCase();

        d.b getBatchGetDocuments();

        d.C0614d getBeginTransaction();

        d.g getCommit();

        d.i getCreateDocument();

        d.a0 getDatabaseContentsBeforeAction();

        d.k getDeleteDocument();

        d.m getGetDocument();

        d.o getListCollectionIds();

        d.q getListDocuments();

        d.s getListen();

        d.u getMatchingDocuments(int i);

        int getMatchingDocumentsCount();

        List<d.u> getMatchingDocumentsList();

        d.w getRemoveListen();

        d.y getRollback();

        d.a0 getRunQuery();

        h getStatus();

        d.c0 getUpdateDocument();

        boolean hasBatchGetDocuments();

        boolean hasBeginTransaction();

        boolean hasCommit();

        boolean hasCreateDocument();

        boolean hasDatabaseContentsBeforeAction();

        boolean hasDeleteDocument();

        boolean hasGetDocument();

        boolean hasListCollectionIds();

        boolean hasListDocuments();

        boolean hasListen();

        boolean hasRemoveListen();

        boolean hasRollback();

        boolean hasRunQuery();

        boolean hasStatus();

        boolean hasUpdateDocument();
    }

    public static final class f extends nq6<f, a> implements g {
        private static final f DEFAULT_INSTANCE;
        private static volatile y0c<f> PARSER = null;
        public static final int TEST_TRACE_FIELD_NUMBER = 1;
        private int bitField0_;
        private j testTrace_;

        public static final class a extends nq6.b<f, a> implements g {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearTestTrace() {
                e();
                ((f) this.b).clearTestTrace();
                return this;
            }

            @Override // qh3.g
            public j getTestTrace() {
                return ((f) this.b).getTestTrace();
            }

            @Override // qh3.g
            public boolean hasTestTrace() {
                return ((f) this.b).hasTestTrace();
            }

            public a mergeTestTrace(j jVar) {
                e();
                ((f) this.b).mergeTestTrace(jVar);
                return this;
            }

            public a setTestTrace(j jVar) {
                e();
                ((f) this.b).setTestTrace(jVar);
                return this;
            }

            private a() {
                super(f.DEFAULT_INSTANCE);
            }

            public a setTestTrace(j.a aVar) {
                e();
                ((f) this.b).setTestTrace(aVar.build());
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
        public void clearTestTrace() {
            this.testTrace_ = null;
            this.bitField0_ &= -2;
        }

        public static f getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTestTrace(j jVar) {
            jVar.getClass();
            j jVar2 = this.testTrace_;
            if (jVar2 == null || jVar2 == j.getDefaultInstance()) {
                this.testTrace_ = jVar;
            } else {
                this.testTrace_ = j.newBuilder(this.testTrace_).mergeFrom(jVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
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
        public void setTestTrace(j jVar) {
            jVar.getClass();
            this.testTrace_ = jVar;
            this.bitField0_ |= 1;
        }

        @Override // qh3.g
        public j getTestTrace() {
            j jVar = this.testTrace_;
            return jVar == null ? j.getDefaultInstance() : jVar;
        }

        @Override // qh3.g
        public boolean hasTestTrace() {
            return (this.bitField0_ & 1) != 0;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "testTrace_"});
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
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(f fVar) {
            return DEFAULT_INSTANCE.o(fVar);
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

    public interface g extends nca {
        j getTestTrace();

        boolean hasTestTrace();
    }

    public static final class h extends nq6<h, a> implements i {
        public static final int CANONICAL_CODE_FIELD_NUMBER = 6;
        public static final int CODE_FIELD_NUMBER = 1;
        private static final h DEFAULT_INSTANCE;
        public static final int MESSAGE_FIELD_NUMBER = 3;
        private static volatile y0c<h> PARSER = null;
        public static final int SPACE_FIELD_NUMBER = 2;
        private int canonicalCode_;
        private int code_;
        private String space_ = "";
        private String message_ = "";

        public static final class a extends nq6.b<h, a> implements i {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearCanonicalCode() {
                e();
                ((h) this.b).clearCanonicalCode();
                return this;
            }

            public a clearCode() {
                e();
                ((h) this.b).clearCode();
                return this;
            }

            public a clearMessage() {
                e();
                ((h) this.b).clearMessage();
                return this;
            }

            public a clearSpace() {
                e();
                ((h) this.b).clearSpace();
                return this;
            }

            @Override // qh3.i
            public int getCanonicalCode() {
                return ((h) this.b).getCanonicalCode();
            }

            @Override // qh3.i
            public int getCode() {
                return ((h) this.b).getCode();
            }

            @Override // qh3.i
            public String getMessage() {
                return ((h) this.b).getMessage();
            }

            @Override // qh3.i
            public ui1 getMessageBytes() {
                return ((h) this.b).getMessageBytes();
            }

            @Override // qh3.i
            public String getSpace() {
                return ((h) this.b).getSpace();
            }

            @Override // qh3.i
            public ui1 getSpaceBytes() {
                return ((h) this.b).getSpaceBytes();
            }

            public a setCanonicalCode(int i) {
                e();
                ((h) this.b).setCanonicalCode(i);
                return this;
            }

            public a setCode(int i) {
                e();
                ((h) this.b).setCode(i);
                return this;
            }

            public a setMessage(String str) {
                e();
                ((h) this.b).setMessage(str);
                return this;
            }

            public a setMessageBytes(ui1 ui1Var) {
                e();
                ((h) this.b).setMessageBytes(ui1Var);
                return this;
            }

            public a setSpace(String str) {
                e();
                ((h) this.b).setSpace(str);
                return this;
            }

            public a setSpaceBytes(ui1 ui1Var) {
                e();
                ((h) this.b).setSpaceBytes(ui1Var);
                return this;
            }

            private a() {
                super(h.DEFAULT_INSTANCE);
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
        public void clearCanonicalCode() {
            this.canonicalCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessage() {
            this.message_ = getDefaultInstance().getMessage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSpace() {
            this.space_ = getDefaultInstance().getSpace();
        }

        public static h getDefaultInstance() {
            return DEFAULT_INSTANCE;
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
        public void setCanonicalCode(int i) {
            this.canonicalCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(String str) {
            str.getClass();
            this.message_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.message_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpace(String str) {
            str.getClass();
            this.space_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpaceBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.space_ = ui1Var.toStringUtf8();
        }

        @Override // qh3.i
        public int getCanonicalCode() {
            return this.canonicalCode_;
        }

        @Override // qh3.i
        public int getCode() {
            return this.code_;
        }

        @Override // qh3.i
        public String getMessage() {
            return this.message_;
        }

        @Override // qh3.i
        public ui1 getMessageBytes() {
            return ui1.copyFromUtf8(this.message_);
        }

        @Override // qh3.i
        public String getSpace() {
            return this.space_;
        }

        @Override // qh3.i
        public ui1 getSpaceBytes() {
            return ui1.copyFromUtf8(this.space_);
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0006\u0004\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0006\u0004", new Object[]{"code_", "space_", "message_", "canonicalCode_"});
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
        int getCanonicalCode();

        int getCode();

        String getMessage();

        ui1 getMessageBytes();

        String getSpace();

        ui1 getSpaceBytes();
    }

    public static final class j extends nq6<j, a> implements k {
        public static final int ACTION_FIELD_NUMBER = 2;
        private static final j DEFAULT_INSTANCE;
        private static volatile y0c<j> PARSER = null;
        public static final int TRACE_DESCRIPTION_FIELD_NUMBER = 3;
        public static final int TRACE_ID_FIELD_NUMBER = 1;
        private String traceId_ = "";
        private cx7.k<b> action_ = nq6.x();
        private String traceDescription_ = "";

        public static final class a extends nq6.b<j, a> implements k {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAction(b bVar) {
                e();
                ((j) this.b).addAction(bVar);
                return this;
            }

            public a addAllAction(Iterable<? extends b> iterable) {
                e();
                ((j) this.b).addAllAction(iterable);
                return this;
            }

            public a clearAction() {
                e();
                ((j) this.b).clearAction();
                return this;
            }

            public a clearTraceDescription() {
                e();
                ((j) this.b).clearTraceDescription();
                return this;
            }

            public a clearTraceId() {
                e();
                ((j) this.b).clearTraceId();
                return this;
            }

            @Override // qh3.k
            public b getAction(int i) {
                return ((j) this.b).getAction(i);
            }

            @Override // qh3.k
            public int getActionCount() {
                return ((j) this.b).getActionCount();
            }

            @Override // qh3.k
            public List<b> getActionList() {
                return Collections.unmodifiableList(((j) this.b).getActionList());
            }

            @Override // qh3.k
            public String getTraceDescription() {
                return ((j) this.b).getTraceDescription();
            }

            @Override // qh3.k
            public ui1 getTraceDescriptionBytes() {
                return ((j) this.b).getTraceDescriptionBytes();
            }

            @Override // qh3.k
            public String getTraceId() {
                return ((j) this.b).getTraceId();
            }

            @Override // qh3.k
            public ui1 getTraceIdBytes() {
                return ((j) this.b).getTraceIdBytes();
            }

            public a removeAction(int i) {
                e();
                ((j) this.b).removeAction(i);
                return this;
            }

            public a setAction(int i, b bVar) {
                e();
                ((j) this.b).setAction(i, bVar);
                return this;
            }

            public a setTraceDescription(String str) {
                e();
                ((j) this.b).setTraceDescription(str);
                return this;
            }

            public a setTraceDescriptionBytes(ui1 ui1Var) {
                e();
                ((j) this.b).setTraceDescriptionBytes(ui1Var);
                return this;
            }

            public a setTraceId(String str) {
                e();
                ((j) this.b).setTraceId(str);
                return this;
            }

            public a setTraceIdBytes(ui1 ui1Var) {
                e();
                ((j) this.b).setTraceIdBytes(ui1Var);
                return this;
            }

            private a() {
                super(j.DEFAULT_INSTANCE);
            }

            public a addAction(int i, b bVar) {
                e();
                ((j) this.b).addAction(i, bVar);
                return this;
            }

            public a setAction(int i, b.C0613b c0613b) {
                e();
                ((j) this.b).setAction(i, c0613b.build());
                return this;
            }

            public a addAction(b.C0613b c0613b) {
                e();
                ((j) this.b).addAction(c0613b.build());
                return this;
            }

            public a addAction(int i, b.C0613b c0613b) {
                e();
                ((j) this.b).addAction(i, c0613b.build());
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
        public void addAction(b bVar) {
            bVar.getClass();
            ensureActionIsMutable();
            this.action_.add(bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAction(Iterable<? extends b> iterable) {
            ensureActionIsMutable();
            e3.b(iterable, this.action_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTraceDescription() {
            this.traceDescription_ = getDefaultInstance().getTraceDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTraceId() {
            this.traceId_ = getDefaultInstance().getTraceId();
        }

        private void ensureActionIsMutable() {
            cx7.k<b> kVar = this.action_;
            if (kVar.isModifiable()) {
                return;
            }
            this.action_ = nq6.P(kVar);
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
        public void removeAction(int i) {
            ensureActionIsMutable();
            this.action_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(int i, b bVar) {
            bVar.getClass();
            ensureActionIsMutable();
            this.action_.set(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTraceDescription(String str) {
            str.getClass();
            this.traceDescription_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTraceDescriptionBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.traceDescription_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTraceId(String str) {
            str.getClass();
            this.traceId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTraceIdBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.traceId_ = ui1Var.toStringUtf8();
        }

        @Override // qh3.k
        public b getAction(int i) {
            return this.action_.get(i);
        }

        @Override // qh3.k
        public int getActionCount() {
            return this.action_.size();
        }

        @Override // qh3.k
        public List<b> getActionList() {
            return this.action_;
        }

        public c getActionOrBuilder(int i) {
            return this.action_.get(i);
        }

        public List<? extends c> getActionOrBuilderList() {
            return this.action_;
        }

        @Override // qh3.k
        public String getTraceDescription() {
            return this.traceDescription_;
        }

        @Override // qh3.k
        public ui1 getTraceDescriptionBytes() {
            return ui1.copyFromUtf8(this.traceDescription_);
        }

        @Override // qh3.k
        public String getTraceId() {
            return this.traceId_;
        }

        @Override // qh3.k
        public ui1 getTraceIdBytes() {
            return ui1.copyFromUtf8(this.traceId_);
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003Ȉ", new Object[]{"traceId_", "action_", b.class, "traceDescription_"});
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

        /* JADX INFO: Access modifiers changed from: private */
        public void addAction(int i, b bVar) {
            bVar.getClass();
            ensureActionIsMutable();
            this.action_.add(i, bVar);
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
        b getAction(int i);

        int getActionCount();

        List<b> getActionList();

        String getTraceDescription();

        ui1 getTraceDescriptionBytes();

        String getTraceId();

        ui1 getTraceIdBytes();
    }

    public static final class l extends nq6<l, a> implements m {
        private static final l DEFAULT_INSTANCE;
        private static volatile y0c<l> PARSER = null;
        public static final int TEST_TRACE_FIELD_NUMBER = 1;
        private int bitField0_;
        private j testTrace_;

        public static final class a extends nq6.b<l, a> implements m {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearTestTrace() {
                e();
                ((l) this.b).clearTestTrace();
                return this;
            }

            @Override // qh3.m
            public j getTestTrace() {
                return ((l) this.b).getTestTrace();
            }

            @Override // qh3.m
            public boolean hasTestTrace() {
                return ((l) this.b).hasTestTrace();
            }

            public a mergeTestTrace(j jVar) {
                e();
                ((l) this.b).mergeTestTrace(jVar);
                return this;
            }

            public a setTestTrace(j jVar) {
                e();
                ((l) this.b).setTestTrace(jVar);
                return this;
            }

            private a() {
                super(l.DEFAULT_INSTANCE);
            }

            public a setTestTrace(j.a aVar) {
                e();
                ((l) this.b).setTestTrace(aVar.build());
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
        public void clearTestTrace() {
            this.testTrace_ = null;
            this.bitField0_ &= -2;
        }

        public static l getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTestTrace(j jVar) {
            jVar.getClass();
            j jVar2 = this.testTrace_;
            if (jVar2 == null || jVar2 == j.getDefaultInstance()) {
                this.testTrace_ = jVar;
            } else {
                this.testTrace_ = j.newBuilder(this.testTrace_).mergeFrom(jVar).buildPartial();
            }
            this.bitField0_ |= 1;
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
        public void setTestTrace(j jVar) {
            jVar.getClass();
            this.testTrace_ = jVar;
            this.bitField0_ |= 1;
        }

        @Override // qh3.m
        public j getTestTrace() {
            j jVar = this.testTrace_;
            return jVar == null ? j.getDefaultInstance() : jVar;
        }

        @Override // qh3.m
        public boolean hasTestTrace() {
            return (this.bitField0_ & 1) != 0;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "testTrace_"});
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
        j getTestTrace();

        boolean hasTestTrace();
    }

    public static final class n extends nq6<n, a> implements o {
        private static final n DEFAULT_INSTANCE;
        private static volatile y0c<n> PARSER = null;
        public static final int VALIDATE_QUERY_INDEXES_FIELD_NUMBER = 2;
        public static final int VALIDATE_QUERY_RESULT_ORDER_FIELD_NUMBER = 1;
        private boolean validateQueryIndexes_;
        private boolean validateQueryResultOrder_;

        public static final class a extends nq6.b<n, a> implements o {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearValidateQueryIndexes() {
                e();
                ((n) this.b).clearValidateQueryIndexes();
                return this;
            }

            public a clearValidateQueryResultOrder() {
                e();
                ((n) this.b).clearValidateQueryResultOrder();
                return this;
            }

            @Override // qh3.o
            public boolean getValidateQueryIndexes() {
                return ((n) this.b).getValidateQueryIndexes();
            }

            @Override // qh3.o
            public boolean getValidateQueryResultOrder() {
                return ((n) this.b).getValidateQueryResultOrder();
            }

            public a setValidateQueryIndexes(boolean z) {
                e();
                ((n) this.b).setValidateQueryIndexes(z);
                return this;
            }

            public a setValidateQueryResultOrder(boolean z) {
                e();
                ((n) this.b).setValidateQueryResultOrder(z);
                return this;
            }

            private a() {
                super(n.DEFAULT_INSTANCE);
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
        public void clearValidateQueryIndexes() {
            this.validateQueryIndexes_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValidateQueryResultOrder() {
            this.validateQueryResultOrder_ = false;
        }

        public static n getDefaultInstance() {
            return DEFAULT_INSTANCE;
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
        public void setValidateQueryIndexes(boolean z) {
            this.validateQueryIndexes_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValidateQueryResultOrder(boolean z) {
            this.validateQueryResultOrder_ = z;
        }

        @Override // qh3.o
        public boolean getValidateQueryIndexes() {
            return this.validateQueryIndexes_;
        }

        @Override // qh3.o
        public boolean getValidateQueryResultOrder() {
            return this.validateQueryResultOrder_;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"validateQueryResultOrder_", "validateQueryIndexes_"});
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
        boolean getValidateQueryIndexes();

        boolean getValidateQueryResultOrder();
    }

    private qh3() {
    }

    public static void registerAllExtensions(r75 r75Var) {
    }
}
