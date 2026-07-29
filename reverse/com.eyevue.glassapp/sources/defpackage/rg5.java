package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class rg5 extends nq6<rg5, b> implements sg5 {
    private static final rg5 DEFAULT_INSTANCE;
    private static volatile y0c<rg5> PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 1;
    private cx7.k<String> paths_ = nq6.x();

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

    public static final class b extends nq6.b<rg5, b> implements sg5 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllPaths(Iterable<String> values) {
            e();
            ((rg5) this.b).addAllPaths(values);
            return this;
        }

        public b addPaths(String value) {
            e();
            ((rg5) this.b).addPaths(value);
            return this;
        }

        public b addPathsBytes(ui1 value) {
            e();
            ((rg5) this.b).addPathsBytes(value);
            return this;
        }

        public b clearPaths() {
            e();
            ((rg5) this.b).clearPaths();
            return this;
        }

        @Override // defpackage.sg5
        public String getPaths(int index) {
            return ((rg5) this.b).getPaths(index);
        }

        @Override // defpackage.sg5
        public ui1 getPathsBytes(int index) {
            return ((rg5) this.b).getPathsBytes(index);
        }

        @Override // defpackage.sg5
        public int getPathsCount() {
            return ((rg5) this.b).getPathsCount();
        }

        @Override // defpackage.sg5
        public List<String> getPathsList() {
            return Collections.unmodifiableList(((rg5) this.b).getPathsList());
        }

        public b setPaths(int index, String value) {
            e();
            ((rg5) this.b).setPaths(index, value);
            return this;
        }

        private b() {
            super(rg5.DEFAULT_INSTANCE);
        }
    }

    static {
        rg5 rg5Var = new rg5();
        DEFAULT_INSTANCE = rg5Var;
        nq6.h0(rg5.class, rg5Var);
    }

    private rg5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPaths(Iterable<String> values) {
        ensurePathsIsMutable();
        e3.b(values, this.paths_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPaths(String value) {
        value.getClass();
        ensurePathsIsMutable();
        this.paths_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPathsBytes(ui1 value) {
        e3.c(value);
        ensurePathsIsMutable();
        this.paths_.add(value.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPaths() {
        this.paths_ = nq6.x();
    }

    private void ensurePathsIsMutable() {
        cx7.k<String> kVar = this.paths_;
        if (kVar.isModifiable()) {
            return;
        }
        this.paths_ = nq6.P(kVar);
    }

    public static rg5 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static rg5 parseDelimitedFrom(InputStream input) throws IOException {
        return (rg5) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static rg5 parseFrom(ByteBuffer data) throws j18 {
        return (rg5) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<rg5> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPaths(int index, String value) {
        value.getClass();
        ensurePathsIsMutable();
        this.paths_.set(index, value);
    }

    @Override // defpackage.sg5
    public String getPaths(int index) {
        return this.paths_.get(index);
    }

    @Override // defpackage.sg5
    public ui1 getPathsBytes(int index) {
        return ui1.copyFromUtf8(this.paths_.get(index));
    }

    @Override // defpackage.sg5
    public int getPathsCount() {
        return this.paths_.size();
    }

    @Override // defpackage.sg5
    public List<String> getPathsList() {
        return this.paths_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new rg5();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"paths_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<rg5> cVar = PARSER;
                if (cVar == null) {
                    synchronized (rg5.class) {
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

    public static b newBuilder(rg5 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static rg5 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (rg5) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static rg5 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (rg5) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rg5 parseFrom(ui1 data) throws j18 {
        return (rg5) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static rg5 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (rg5) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rg5 parseFrom(byte[] data) throws j18 {
        return (rg5) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static rg5 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (rg5) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rg5 parseFrom(InputStream input) throws IOException {
        return (rg5) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static rg5 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (rg5) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static rg5 parseFrom(o42 input) throws IOException {
        return (rg5) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static rg5 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (rg5) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
