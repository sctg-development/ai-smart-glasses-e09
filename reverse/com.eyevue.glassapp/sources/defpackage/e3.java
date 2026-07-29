package defpackage;

import defpackage.e3;
import e3.a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e3<MessageType extends e3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements mca {
    protected int memoizedHashCode = 0;

    public interface b {
        int getNumber();
    }

    @Deprecated
    public static <T> void a(final Iterable<T> values, final Collection<? super T> list) {
        a.b(values, (List) list);
    }

    public static <T> void b(final Iterable<T> values, final List<? super T> list) {
        a.b(values, list);
    }

    public static void c(ui1 byteString) throws IllegalArgumentException {
        if (!byteString.isValidUtf8()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String target) {
        return "Serializing " + getClass().getName() + " to a " + target + " threw an IOException (should never happen).";
    }

    public int d() {
        throw new UnsupportedOperationException();
    }

    public int e(b7e schema) {
        int iD = d();
        if (iD != -1) {
            return iD;
        }
        int serializedSize = schema.getSerializedSize(this);
        g(serializedSize);
        return serializedSize;
    }

    public l1h f() {
        return new l1h(this);
    }

    public void g(int size) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.mca
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            s42 s42VarNewInstance = s42.newInstance(bArr);
            writeTo(s42VarNewInstance);
            s42VarNewInstance.checkNoSpaceLeft();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // defpackage.mca
    public ui1 toByteString() {
        try {
            ui1.h hVarG = ui1.g(getSerializedSize());
            writeTo(hVarG.getCodedOutput());
            return hVarG.build();
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    @Override // defpackage.mca
    public void writeDelimitedTo(final OutputStream output) throws IOException {
        int serializedSize = getSerializedSize();
        s42 s42VarNewInstance = s42.newInstance(output, s42.g(s42.computeUInt32SizeNoTag(serializedSize) + serializedSize));
        s42VarNewInstance.writeUInt32NoTag(serializedSize);
        writeTo(s42VarNewInstance);
        s42VarNewInstance.flush();
    }

    @Override // defpackage.mca
    public void writeTo(final OutputStream output) throws IOException {
        s42 s42VarNewInstance = s42.newInstance(output, s42.g(getSerializedSize()));
        writeTo(s42VarNewInstance);
        s42VarNewInstance.flush();
    }

    public static abstract class a<MessageType extends e3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements mca.a {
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
            cx7.a(values);
            if (!(values instanceof kq8)) {
                if (values instanceof qtc) {
                    list.addAll((Collection) values);
                    return;
                } else {
                    addAllCheckingNulls(values, list);
                    return;
                }
            }
            List<?> underlyingElements = ((kq8) values).getUnderlyingElements();
            kq8 kq8Var = (kq8) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (kq8Var.size() - size) + " is null.";
                    for (int size2 = kq8Var.size() - 1; size2 >= size; size2--) {
                        kq8Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ui1) {
                    kq8Var.add((ui1) obj);
                } else {
                    kq8Var.add((String) obj);
                }
            }
        }

        public static l1h d(mca message) {
            return new l1h(message);
        }

        private String getReadingExceptionMessage(String target) {
            return "Reading " + getClass().getName() + " from a " + target + " threw an IOException (should never happen).";
        }

        public abstract BuilderType c(MessageType message);

        @Override // mca.a
        /* JADX INFO: renamed from: clone */
        public abstract BuilderType mo1519clone();

        @Override // mca.a
        public boolean mergeDelimitedFrom(final InputStream input, final r75 extensionRegistry) throws IOException {
            int i = input.read();
            if (i == -1) {
                return false;
            }
            mergeFrom((InputStream) new C0330a(input, o42.readRawVarint32(i, input)), extensionRegistry);
            return true;
        }

        @Override // mca.a
        public abstract BuilderType mergeFrom(final o42 input, final r75 extensionRegistry) throws IOException;

        /* JADX INFO: renamed from: e3$a$a, reason: collision with other inner class name */
        public static final class C0330a extends FilterInputStream {
            public int a;

            public C0330a(InputStream in, int limit) {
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

        @Override // mca.a
        public boolean mergeDelimitedFrom(final InputStream input) throws IOException {
            return mergeDelimitedFrom(input, r75.getEmptyRegistry());
        }

        @Override // mca.a
        public BuilderType mergeFrom(o42 o42Var) throws IOException {
            return (BuilderType) mergeFrom(o42Var, r75.getEmptyRegistry());
        }

        @Override // mca.a
        public BuilderType mergeFrom(final ui1 data) throws j18 {
            try {
                o42 o42VarNewCodedInput = data.newCodedInput();
                mergeFrom(o42VarNewCodedInput);
                o42VarNewCodedInput.checkLastTagWas(0);
                return this;
            } catch (j18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // mca.a
        public BuilderType mergeFrom(final ui1 data, final r75 extensionRegistry) throws j18 {
            try {
                o42 o42VarNewCodedInput = data.newCodedInput();
                mergeFrom(o42VarNewCodedInput, extensionRegistry);
                o42VarNewCodedInput.checkLastTagWas(0);
                return this;
            } catch (j18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // mca.a
        public BuilderType mergeFrom(byte[] bArr) throws j18 {
            return (BuilderType) mergeFrom(bArr, 0, bArr.length);
        }

        @Override // mca.a
        public BuilderType mergeFrom(final byte[] data, final int off, final int len) throws j18 {
            try {
                o42 o42VarNewInstance = o42.newInstance(data, off, len);
                mergeFrom(o42VarNewInstance);
                o42VarNewInstance.checkLastTagWas(0);
                return this;
            } catch (j18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // mca.a
        public BuilderType mergeFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (BuilderType) mergeFrom(bArr, 0, bArr.length, r75Var);
        }

        @Override // mca.a
        public BuilderType mergeFrom(final byte[] data, final int off, final int len, final r75 extensionRegistry) throws j18 {
            try {
                o42 o42VarNewInstance = o42.newInstance(data, off, len);
                mergeFrom(o42VarNewInstance, extensionRegistry);
                o42VarNewInstance.checkLastTagWas(0);
                return this;
            } catch (j18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // mca.a
        public BuilderType mergeFrom(final InputStream input) throws IOException {
            o42 o42VarNewInstance = o42.newInstance(input);
            mergeFrom(o42VarNewInstance);
            o42VarNewInstance.checkLastTagWas(0);
            return this;
        }

        @Override // mca.a
        public BuilderType mergeFrom(final InputStream input, final r75 extensionRegistry) throws IOException {
            o42 o42VarNewInstance = o42.newInstance(input);
            mergeFrom(o42VarNewInstance, extensionRegistry);
            o42VarNewInstance.checkLastTagWas(0);
            return this;
        }

        @Override // mca.a
        public BuilderType mergeFrom(mca mcaVar) {
            if (getDefaultInstanceForType().getClass().isInstance(mcaVar)) {
                return (BuilderType) c((e3) mcaVar);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }
}
