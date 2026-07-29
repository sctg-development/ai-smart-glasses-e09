package defpackage;

import d3.a;
import defpackage.d3;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d3<MessageType extends d3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements lca {
    protected int memoizedHashCode = 0;

    public interface b {
        int getNumber();
    }

    public static <T> void a(final Iterable<T> values, final List<? super T> list) {
        a.b(values, list);
    }

    public static void b(vi1 byteString) throws IllegalArgumentException {
        if (!byteString.isValidUtf8()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String target) {
        return "Serializing " + getClass().getName() + " to a " + target + " threw an IOException (should never happen).";
    }

    public int c() {
        throw new UnsupportedOperationException();
    }

    public int d(c7e schema) {
        int iC = c();
        if (iC != -1) {
            return iC;
        }
        int serializedSize = schema.getSerializedSize(this);
        f(serializedSize);
        return serializedSize;
    }

    public m1h e() {
        return new m1h(this);
    }

    public void f(int size) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lca
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            r42 r42VarNewInstance = r42.newInstance(bArr);
            writeTo(r42VarNewInstance);
            r42VarNewInstance.checkNoSpaceLeft();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // defpackage.lca
    public vi1 toByteString() {
        try {
            vi1.h hVarG = vi1.g(getSerializedSize());
            writeTo(hVarG.getCodedOutput());
            return hVarG.build();
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    @Override // defpackage.lca
    public void writeDelimitedTo(final OutputStream output) throws IOException {
        int serializedSize = getSerializedSize();
        r42 r42VarNewInstance = r42.newInstance(output, r42.g(r42.computeUInt32SizeNoTag(serializedSize) + serializedSize));
        r42VarNewInstance.writeUInt32NoTag(serializedSize);
        writeTo(r42VarNewInstance);
        r42VarNewInstance.flush();
    }

    @Override // defpackage.lca
    public void writeTo(final OutputStream output) throws IOException {
        r42 r42VarNewInstance = r42.newInstance(output, r42.g(getSerializedSize()));
        writeTo(r42VarNewInstance);
        r42VarNewInstance.flush();
    }

    public static abstract class a<MessageType extends d3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements lca.a {
        @Deprecated
        public static <T> void a(final Iterable<T> values, final Collection<? super T> list) {
            b(values, (List) list);
        }

        private static <T> void addAllCheckingNulls(Iterable<T> values, List<? super T> list) {
            if ((list instanceof ArrayList) && (values instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) values).size());
            }
            int size = list.size();
            for (T t : values) {
                if (t == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t);
            }
        }

        public static <T> void b(final Iterable<T> values, final List<? super T> list) {
            bx7.a(values);
            if (!(values instanceof lq8)) {
                if (values instanceof rtc) {
                    list.addAll((Collection) values);
                    return;
                } else {
                    addAllCheckingNulls(values, list);
                    return;
                }
            }
            List<?> underlyingElements = ((lq8) values).getUnderlyingElements();
            lq8 lq8Var = (lq8) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (lq8Var.size() - size) + " is null.";
                    for (int size2 = lq8Var.size() - 1; size2 >= size; size2--) {
                        lq8Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof vi1) {
                    lq8Var.add((vi1) obj);
                } else if (obj instanceof byte[]) {
                    lq8Var.add(vi1.copyFrom((byte[]) obj));
                } else {
                    lq8Var.add((String) obj);
                }
            }
        }

        public static m1h d(lca message) {
            return new m1h(message);
        }

        private String getReadingExceptionMessage(String target) {
            return "Reading " + getClass().getName() + " from a " + target + " threw an IOException (should never happen).";
        }

        public abstract BuilderType c(MessageType message);

        @Override // lca.a
        /* JADX INFO: renamed from: clone */
        public abstract BuilderType mo1213clone();

        @Override // lca.a
        public boolean mergeDelimitedFrom(final InputStream input, final q75 extensionRegistry) throws IOException {
            int i = input.read();
            if (i == -1) {
                return false;
            }
            mergeFrom((InputStream) new C0315a(input, n42.readRawVarint32(i, input)), extensionRegistry);
            return true;
        }

        @Override // lca.a
        public abstract BuilderType mergeFrom(final n42 input, final q75 extensionRegistry) throws IOException;

        /* JADX INFO: renamed from: d3$a$a, reason: collision with other inner class name */
        public static final class C0315a extends FilterInputStream {
            public int a;

            public C0315a(InputStream in, int limit) {
                super(in);
                this.a = limit;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.a <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.a--;
                }
                return i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(final long n) throws IOException {
                int iSkip = (int) super.skip(Math.min(n, this.a));
                if (iSkip >= 0) {
                    this.a -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(final byte[] b, final int off, int len) throws IOException {
                int i = this.a;
                if (i <= 0) {
                    return -1;
                }
                int i2 = super.read(b, off, Math.min(len, i));
                if (i2 >= 0) {
                    this.a -= i2;
                }
                return i2;
            }
        }

        @Override // lca.a
        public boolean mergeDelimitedFrom(final InputStream input) throws IOException {
            return mergeDelimitedFrom(input, q75.getEmptyRegistry());
        }

        @Override // lca.a
        public BuilderType mergeFrom(n42 n42Var) throws IOException {
            return (BuilderType) mergeFrom(n42Var, q75.getEmptyRegistry());
        }

        @Override // lca.a
        public BuilderType mergeFrom(final vi1 data) throws i18 {
            try {
                n42 n42VarNewCodedInput = data.newCodedInput();
                mergeFrom(n42VarNewCodedInput);
                n42VarNewCodedInput.checkLastTagWas(0);
                return this;
            } catch (i18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // lca.a
        public BuilderType mergeFrom(final vi1 data, final q75 extensionRegistry) throws i18 {
            try {
                n42 n42VarNewCodedInput = data.newCodedInput();
                mergeFrom(n42VarNewCodedInput, extensionRegistry);
                n42VarNewCodedInput.checkLastTagWas(0);
                return this;
            } catch (i18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // lca.a
        public BuilderType mergeFrom(byte[] bArr) throws i18 {
            return (BuilderType) mergeFrom(bArr, 0, bArr.length);
        }

        @Override // lca.a
        public BuilderType mergeFrom(final byte[] data, final int off, final int len) throws i18 {
            try {
                n42 n42VarNewInstance = n42.newInstance(data, off, len);
                mergeFrom(n42VarNewInstance);
                n42VarNewInstance.checkLastTagWas(0);
                return this;
            } catch (i18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // lca.a
        public BuilderType mergeFrom(byte[] bArr, q75 q75Var) throws i18 {
            return (BuilderType) mergeFrom(bArr, 0, bArr.length, q75Var);
        }

        @Override // lca.a
        public BuilderType mergeFrom(final byte[] data, final int off, final int len, final q75 extensionRegistry) throws i18 {
            try {
                n42 n42VarNewInstance = n42.newInstance(data, off, len);
                mergeFrom(n42VarNewInstance, extensionRegistry);
                n42VarNewInstance.checkLastTagWas(0);
                return this;
            } catch (i18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // lca.a
        public BuilderType mergeFrom(final InputStream input) throws IOException {
            n42 n42VarNewInstance = n42.newInstance(input);
            mergeFrom(n42VarNewInstance);
            n42VarNewInstance.checkLastTagWas(0);
            return this;
        }

        @Override // lca.a
        public BuilderType mergeFrom(final InputStream input, final q75 extensionRegistry) throws IOException {
            n42 n42VarNewInstance = n42.newInstance(input);
            mergeFrom(n42VarNewInstance, extensionRegistry);
            n42VarNewInstance.checkLastTagWas(0);
            return this;
        }

        @Override // lca.a
        public BuilderType mergeFrom(lca lcaVar) {
            if (getDefaultInstanceForType().getClass().isInstance(lcaVar)) {
                return (BuilderType) c((d3) lcaVar);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }
}
