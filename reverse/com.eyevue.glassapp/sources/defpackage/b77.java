package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b77 extends nq6<b77, b> implements c77 {
    private static final b77 DEFAULT_INSTANCE;
    public static final int LINKS_FIELD_NUMBER = 1;
    private static volatile y0c<b77> PARSER;
    private cx7.k<c> links_ = nq6.x();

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

    public static final class b extends nq6.b<b77, b> implements c77 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllLinks(Iterable<? extends c> iterable) {
            e();
            ((b77) this.b).addAllLinks(iterable);
            return this;
        }

        public b addLinks(c cVar) {
            e();
            ((b77) this.b).addLinks(cVar);
            return this;
        }

        public b clearLinks() {
            e();
            ((b77) this.b).clearLinks();
            return this;
        }

        @Override // defpackage.c77
        public c getLinks(int i) {
            return ((b77) this.b).getLinks(i);
        }

        @Override // defpackage.c77
        public int getLinksCount() {
            return ((b77) this.b).getLinksCount();
        }

        @Override // defpackage.c77
        public List<c> getLinksList() {
            return Collections.unmodifiableList(((b77) this.b).getLinksList());
        }

        public b removeLinks(int i) {
            e();
            ((b77) this.b).removeLinks(i);
            return this;
        }

        public b setLinks(int i, c cVar) {
            e();
            ((b77) this.b).setLinks(i, cVar);
            return this;
        }

        private b() {
            super(b77.DEFAULT_INSTANCE);
        }

        public b addLinks(int i, c cVar) {
            e();
            ((b77) this.b).addLinks(i, cVar);
            return this;
        }

        public b setLinks(int i, c.a aVar) {
            e();
            ((b77) this.b).setLinks(i, aVar.build());
            return this;
        }

        public b addLinks(c.a aVar) {
            e();
            ((b77) this.b).addLinks(aVar.build());
            return this;
        }

        public b addLinks(int i, c.a aVar) {
            e();
            ((b77) this.b).addLinks(i, aVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 1;
        private static volatile y0c<c> PARSER = null;
        public static final int URL_FIELD_NUMBER = 2;
        private String description_ = "";
        private String url_ = "";

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearDescription() {
                e();
                ((c) this.b).clearDescription();
                return this;
            }

            public a clearUrl() {
                e();
                ((c) this.b).clearUrl();
                return this;
            }

            @Override // b77.d
            public String getDescription() {
                return ((c) this.b).getDescription();
            }

            @Override // b77.d
            public ui1 getDescriptionBytes() {
                return ((c) this.b).getDescriptionBytes();
            }

            @Override // b77.d
            public String getUrl() {
                return ((c) this.b).getUrl();
            }

            @Override // b77.d
            public ui1 getUrlBytes() {
                return ((c) this.b).getUrlBytes();
            }

            public a setDescription(String str) {
                e();
                ((c) this.b).setDescription(str);
                return this;
            }

            public a setDescriptionBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setDescriptionBytes(ui1Var);
                return this;
            }

            public a setUrl(String str) {
                e();
                ((c) this.b).setUrl(str);
                return this;
            }

            public a setUrlBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setUrlBytes(ui1Var);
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
        public void clearDescription() {
            this.description_ = getDefaultInstance().getDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUrl() {
            this.url_ = getDefaultInstance().getUrl();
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
        public void setDescription(String str) {
            str.getClass();
            this.description_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescriptionBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.description_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUrl(String str) {
            str.getClass();
            this.url_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUrlBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.url_ = ui1Var.toStringUtf8();
        }

        @Override // b77.d
        public String getDescription() {
            return this.description_;
        }

        @Override // b77.d
        public ui1 getDescriptionBytes() {
            return ui1.copyFromUtf8(this.description_);
        }

        @Override // b77.d
        public String getUrl() {
            return this.url_;
        }

        @Override // b77.d
        public ui1 getUrlBytes() {
            return ui1.copyFromUtf8(this.url_);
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"description_", "url_"});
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
        String getDescription();

        ui1 getDescriptionBytes();

        String getUrl();

        ui1 getUrlBytes();
    }

    static {
        b77 b77Var = new b77();
        DEFAULT_INSTANCE = b77Var;
        nq6.h0(b77.class, b77Var);
    }

    private b77() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLinks(Iterable<? extends c> iterable) {
        ensureLinksIsMutable();
        e3.b(iterable, this.links_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLinks(c cVar) {
        cVar.getClass();
        ensureLinksIsMutable();
        this.links_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLinks() {
        this.links_ = nq6.x();
    }

    private void ensureLinksIsMutable() {
        cx7.k<c> kVar = this.links_;
        if (kVar.isModifiable()) {
            return;
        }
        this.links_ = nq6.P(kVar);
    }

    public static b77 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static b77 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (b77) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static b77 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (b77) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<b77> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLinks(int i) {
        ensureLinksIsMutable();
        this.links_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLinks(int i, c cVar) {
        cVar.getClass();
        ensureLinksIsMutable();
        this.links_.set(i, cVar);
    }

    @Override // defpackage.c77
    public c getLinks(int i) {
        return this.links_.get(i);
    }

    @Override // defpackage.c77
    public int getLinksCount() {
        return this.links_.size();
    }

    @Override // defpackage.c77
    public List<c> getLinksList() {
        return this.links_;
    }

    public d getLinksOrBuilder(int i) {
        return this.links_.get(i);
    }

    public List<? extends d> getLinksOrBuilderList() {
        return this.links_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new b77();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"links_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<b77> cVar = PARSER;
                if (cVar == null) {
                    synchronized (b77.class) {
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

    public static b newBuilder(b77 b77Var) {
        return DEFAULT_INSTANCE.o(b77Var);
    }

    public static b77 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (b77) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static b77 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (b77) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static b77 parseFrom(ui1 ui1Var) throws j18 {
        return (b77) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLinks(int i, c cVar) {
        cVar.getClass();
        ensureLinksIsMutable();
        this.links_.add(i, cVar);
    }

    public static b77 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (b77) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static b77 parseFrom(byte[] bArr) throws j18 {
        return (b77) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static b77 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (b77) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static b77 parseFrom(InputStream inputStream) throws IOException {
        return (b77) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static b77 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (b77) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static b77 parseFrom(o42 o42Var) throws IOException {
        return (b77) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static b77 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (b77) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
