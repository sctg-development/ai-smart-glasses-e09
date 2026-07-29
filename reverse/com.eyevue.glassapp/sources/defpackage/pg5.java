package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class pg5 extends mq6<pg5, b> implements tg5 {
    private static final pg5 DEFAULT_INSTANCE;
    private static volatile z0c<pg5> PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 1;
    private bx7.l<String> paths_ = mq6.w();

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

    public static final class b extends mq6.b<pg5, b> implements tg5 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllPaths(Iterable<String> values) {
            e();
            ((pg5) this.b).addAllPaths(values);
            return this;
        }

        public b addPaths(String value) {
            e();
            ((pg5) this.b).addPaths(value);
            return this;
        }

        public b addPathsBytes(vi1 value) {
            e();
            ((pg5) this.b).addPathsBytes(value);
            return this;
        }

        public b clearPaths() {
            e();
            ((pg5) this.b).clearPaths();
            return this;
        }

        @Override // defpackage.tg5
        public String getPaths(int index) {
            return ((pg5) this.b).getPaths(index);
        }

        @Override // defpackage.tg5
        public vi1 getPathsBytes(int index) {
            return ((pg5) this.b).getPathsBytes(index);
        }

        @Override // defpackage.tg5
        public int getPathsCount() {
            return ((pg5) this.b).getPathsCount();
        }

        @Override // defpackage.tg5
        public List<String> getPathsList() {
            return Collections.unmodifiableList(((pg5) this.b).getPathsList());
        }

        public b setPaths(int index, String value) {
            e();
            ((pg5) this.b).setPaths(index, value);
            return this;
        }

        private b() {
            super(pg5.DEFAULT_INSTANCE);
        }
    }

    static {
        pg5 pg5Var = new pg5();
        DEFAULT_INSTANCE = pg5Var;
        mq6.g0(pg5.class, pg5Var);
    }

    private pg5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPaths(Iterable<String> values) {
        ensurePathsIsMutable();
        d3.a(values, this.paths_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPaths(String value) {
        value.getClass();
        ensurePathsIsMutable();
        this.paths_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPathsBytes(vi1 value) {
        d3.b(value);
        ensurePathsIsMutable();
        this.paths_.add(value.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPaths() {
        this.paths_ = mq6.w();
    }

    private void ensurePathsIsMutable() {
        bx7.l<String> lVar = this.paths_;
        if (lVar.isModifiable()) {
            return;
        }
        this.paths_ = mq6.O(lVar);
    }

    public static pg5 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static pg5 parseDelimitedFrom(InputStream input) throws IOException {
        return (pg5) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static pg5 parseFrom(ByteBuffer data) throws i18 {
        return (pg5) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<pg5> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPaths(int index, String value) {
        value.getClass();
        ensurePathsIsMutable();
        this.paths_.set(index, value);
    }

    @Override // defpackage.tg5
    public String getPaths(int index) {
        return this.paths_.get(index);
    }

    @Override // defpackage.tg5
    public vi1 getPathsBytes(int index) {
        return vi1.copyFromUtf8(this.paths_.get(index));
    }

    @Override // defpackage.tg5
    public int getPathsCount() {
        return this.paths_.size();
    }

    @Override // defpackage.tg5
    public List<String> getPathsList() {
        return this.paths_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new pg5();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"paths_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<pg5> cVar = PARSER;
                if (cVar == null) {
                    synchronized (pg5.class) {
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

    public static b newBuilder(pg5 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static pg5 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (pg5) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static pg5 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (pg5) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static pg5 parseFrom(vi1 data) throws i18 {
        return (pg5) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static pg5 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (pg5) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static pg5 parseFrom(byte[] data) throws i18 {
        return (pg5) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static pg5 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (pg5) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static pg5 parseFrom(InputStream input) throws IOException {
        return (pg5) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static pg5 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (pg5) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static pg5 parseFrom(n42 input) throws IOException {
        return (pg5) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static pg5 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (pg5) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
