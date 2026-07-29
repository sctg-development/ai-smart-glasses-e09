package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
@h55("Will remain experimental as protobuf lite API is not stable")
public final class zyc {
    public static volatile r75 a = r75.getEmptyRegistry();
    public static final int b = 8192;

    @nkh
    public static final int c = 4194304;

    public static final class a<T extends mca> implements hea.e<T> {
        public static final ThreadLocal<Reference<byte[]>> d = new ThreadLocal<>();
        public final y0c<T> a;
        public final T b;
        public final int c;

        public a(T t, int i) {
            this.b = (T) bqc.checkNotNull(t, "defaultInstance cannot be null");
            this.a = (y0c<T>) t.getParserForType();
            this.c = i;
        }

        private T parseFrom(o42 o42Var) throws j18 {
            T from = this.a.parseFrom(o42Var, zyc.a);
            try {
                o42Var.checkLastTagWas(0);
                return from;
            } catch (j18 e) {
                e.setUnfinishedMessage(from);
                throw e;
            }
        }

        @Override // hea.f
        public Class<T> getMessageClass() {
            return (Class<T>) this.b.getClass();
        }

        @Override // hea.e
        public T getMessagePrototype() {
            return this.b;
        }

        @Override // hea.c
        public T parse(InputStream inputStream) {
            o42 o42VarNewInstance;
            byte[] bArr;
            if ((inputStream instanceof yyc) && ((yyc) inputStream).b() == this.a) {
                try {
                    return (T) ((yyc) inputStream).a();
                } catch (IllegalStateException unused) {
                }
            }
            try {
                if (inputStream instanceof zf8) {
                    int iAvailable = inputStream.available();
                    if (iAvailable <= 0 || iAvailable > 4194304) {
                        if (iAvailable == 0) {
                            return this.b;
                        }
                        o42VarNewInstance = null;
                    } else {
                        ThreadLocal<Reference<byte[]>> threadLocal = d;
                        Reference<byte[]> reference = threadLocal.get();
                        if (reference == null || (bArr = reference.get()) == null || bArr.length < iAvailable) {
                            bArr = new byte[iAvailable];
                            threadLocal.set(new WeakReference(bArr));
                        }
                        int i = iAvailable;
                        while (i > 0) {
                            int i2 = inputStream.read(bArr, iAvailable - i, i);
                            if (i2 == -1) {
                                break;
                            }
                            i -= i2;
                        }
                        if (i != 0) {
                            throw new RuntimeException("size inaccurate: " + iAvailable + " != " + (iAvailable - i));
                        }
                        o42VarNewInstance = o42.newInstance(bArr, 0, iAvailable);
                    }
                } else {
                    o42VarNewInstance = null;
                }
                if (o42VarNewInstance == null) {
                    o42VarNewInstance = o42.newInstance(inputStream);
                }
                o42VarNewInstance.setSizeLimit(Integer.MAX_VALUE);
                int i3 = this.c;
                if (i3 >= 0) {
                    o42VarNewInstance.setRecursionLimit(i3);
                }
                try {
                    return (T) parseFrom(o42VarNewInstance);
                } catch (j18 e) {
                    throw fhf.s.withDescription("Invalid protobuf byte sequence").withCause(e).asRuntimeException();
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // hea.c
        public InputStream stream(T t) {
            return new yyc(t, this.a);
        }
    }

    public static final class b<T extends mca> implements bda.g<T> {
        public final T a;

        public b(T t) {
            this.a = t;
        }

        @Override // bda.g
        public T parseBytes(byte[] bArr) {
            try {
                return (T) this.a.getParserForType().parseFrom(bArr, zyc.a);
            } catch (j18 e) {
                throw new IllegalArgumentException(e);
            }
        }

        @Override // bda.g
        public byte[] toBytes(T t) {
            return t.toByteArray();
        }
    }

    private zyc() {
    }

    public static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        bqc.checkNotNull(inputStream, "inputStream cannot be null!");
        bqc.checkNotNull(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    public static <T extends mca> hea.c<T> marshaller(T t) {
        return new a(t, -1);
    }

    @h55("https://github.com/grpc/grpc-java/issues/10108")
    public static <T extends mca> hea.c<T> marshallerWithRecursionLimit(T t, int i) {
        return new a(t, i);
    }

    public static <T extends mca> bda.g<T> metadataMarshaller(T t) {
        return new b(t);
    }

    public static void setExtensionRegistry(r75 r75Var) {
        a = (r75) bqc.checkNotNull(r75Var, "newRegistry");
    }
}
