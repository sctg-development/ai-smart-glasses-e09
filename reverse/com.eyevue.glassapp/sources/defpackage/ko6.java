package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@rp4
public final class ko6 {

    public enum a implements jo6<byte[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.byteArrayFunnel()";
        }

        @Override // defpackage.jo6
        public void funnel(byte[] from, utc into) {
            into.putBytes(from);
        }
    }

    public enum b implements jo6<Integer> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.integerFunnel()";
        }

        @Override // defpackage.jo6
        public void funnel(Integer from, utc into) {
            into.putInt(from.intValue());
        }
    }

    public enum c implements jo6<Long> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.longFunnel()";
        }

        @Override // defpackage.jo6
        public void funnel(Long from, utc into) {
            into.putLong(from.longValue());
        }
    }

    public static class d<E> implements jo6<Iterable<? extends E>>, Serializable {
        public final jo6<E> a;

        public d(jo6<E> elementFunnel) {
            this.a = (jo6) bqc.checkNotNull(elementFunnel);
        }

        public boolean equals(@tv1 Object o) {
            if (o instanceof d) {
                return this.a.equals(((d) o).a);
            }
            return false;
        }

        public int hashCode() {
            return d.class.hashCode() ^ this.a.hashCode();
        }

        public String toString() {
            return "Funnels.sequentialFunnel(" + this.a + wja.d;
        }

        @Override // defpackage.jo6
        public void funnel(Iterable<? extends E> from, utc into) {
            Iterator<? extends E> it = from.iterator();
            while (it.hasNext()) {
                this.a.funnel(it.next(), into);
            }
        }
    }

    public static class e extends OutputStream {
        public final utc a;

        public e(utc sink) {
            this.a = (utc) bqc.checkNotNull(sink);
        }

        public String toString() {
            return "Funnels.asOutputStream(" + this.a + wja.d;
        }

        @Override // java.io.OutputStream
        public void write(int b) {
            this.a.putByte((byte) b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes) {
            this.a.putBytes(bytes);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes, int off, int len) {
            this.a.putBytes(bytes, off, len);
        }
    }

    public static class f implements jo6<CharSequence>, Serializable {
        public final Charset a;

        public static class a implements Serializable {
            private static final long serialVersionUID = 0;
            public final String a;

            public a(Charset charset) {
                this.a = charset.name();
            }

            private Object readResolve() {
                return ko6.stringFunnel(Charset.forName(this.a));
            }
        }

        public f(Charset charset) {
            this.a = (Charset) bqc.checkNotNull(charset);
        }

        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        public boolean equals(@tv1 Object o) {
            if (o instanceof f) {
                return this.a.equals(((f) o).a);
            }
            return false;
        }

        public int hashCode() {
            return f.class.hashCode() ^ this.a.hashCode();
        }

        public String toString() {
            return "Funnels.stringFunnel(" + this.a.name() + wja.d;
        }

        public Object writeReplace() {
            return new a(this.a);
        }

        @Override // defpackage.jo6
        public void funnel(CharSequence from, utc into) {
            into.putString(from, this.a);
        }
    }

    public enum g implements jo6<CharSequence> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.unencodedCharsFunnel()";
        }

        @Override // defpackage.jo6
        public void funnel(CharSequence from, utc into) {
            into.putUnencodedChars(from);
        }
    }

    private ko6() {
    }

    public static OutputStream asOutputStream(utc sink) {
        return new e(sink);
    }

    public static jo6<byte[]> byteArrayFunnel() {
        return a.INSTANCE;
    }

    public static jo6<Integer> integerFunnel() {
        return b.INSTANCE;
    }

    public static jo6<Long> longFunnel() {
        return c.INSTANCE;
    }

    public static <E> jo6<Iterable<? extends E>> sequentialFunnel(jo6<E> elementFunnel) {
        return new d(elementFunnel);
    }

    public static jo6<CharSequence> stringFunnel(Charset charset) {
        return new f(charset);
    }

    public static jo6<CharSequence> unencodedCharsFunnel() {
        return g.INSTANCE;
    }
}
