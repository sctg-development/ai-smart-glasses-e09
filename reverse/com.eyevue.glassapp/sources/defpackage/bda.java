package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@kza
public final class bda {
    public static final String d = "-bin";
    public static final /* synthetic */ boolean h = false;
    public Object[] a;
    public int b;
    public static final Logger c = Logger.getLogger(bda.class.getName());
    public static final g<byte[]> e = new b();
    public static final e<String> f = new c();
    public static final dp0 g = dp0.base64().omitPadding();

    public final class a<T> implements Iterable<T> {
        public final i<T> a;
        public int b;

        /* JADX INFO: renamed from: bda$a$a, reason: collision with other inner class name */
        public class C0202a implements Iterator<T> {
            public boolean a = true;
            public int b;

            public C0202a() {
                this.b = a.this.b;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.a) {
                    return true;
                }
                while (this.b < bda.this.b) {
                    a aVar = a.this;
                    if (bda.this.bytesEqual(aVar.a.a(), bda.this.name(this.b))) {
                        this.a = true;
                        return true;
                    }
                    this.b++;
                }
                return false;
            }

            @Override // java.util.Iterator
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.a = false;
                a aVar = a.this;
                bda bdaVar = bda.this;
                int i = this.b;
                this.b = i + 1;
                return (T) bdaVar.valueAsT(i, aVar.a);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public /* synthetic */ a(bda bdaVar, i iVar, int i, b bVar) {
            this(iVar, i);
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C0202a();
        }

        private a(i<T> iVar, int i) {
            this.a = iVar;
            this.b = i;
        }
    }

    public class b implements g<byte[]> {
        @Override // bda.g
        public byte[] parseBytes(byte[] bArr) {
            return bArr;
        }

        @Override // bda.g
        public byte[] toBytes(byte[] bArr) {
            return bArr;
        }
    }

    public class c implements e<String> {
        @Override // bda.e
        public String parseAsciiString(String str) {
            return str;
        }

        @Override // bda.e
        public String toAsciiString(String str) {
            return str;
        }
    }

    public static class d<T> extends i<T> {
        public final e<T> f;

        public /* synthetic */ d(String str, boolean z, e eVar, b bVar) {
            this(str, z, eVar);
        }

        @Override // bda.i
        public T e(byte[] bArr) {
            return this.f.parseAsciiString(new String(bArr, uu1.a));
        }

        @Override // bda.i
        public byte[] g(T t) {
            return ((String) bqc.checkNotNull(this.f.toAsciiString(t), "null marshaller.toAsciiString()")).getBytes(uu1.a);
        }

        private d(String str, boolean z, e<T> eVar) {
            super(str, z, eVar, null);
            bqc.checkArgument(!str.endsWith(bda.d), "ASCII header is named %s.  Only binary headers may end with %s", str, bda.d);
            this.f = (e) bqc.checkNotNull(eVar, "marshaller");
        }
    }

    public interface e<T> {
        T parseAsciiString(String str);

        String toAsciiString(T t);
    }

    public static class f<T> extends i<T> {
        public final g<T> f;

        public /* synthetic */ f(String str, g gVar, b bVar) {
            this(str, gVar);
        }

        @Override // bda.i
        public T e(byte[] bArr) {
            return this.f.parseBytes(bArr);
        }

        @Override // bda.i
        public byte[] g(T t) {
            return (byte[]) bqc.checkNotNull(this.f.toBytes(t), "null marshaller.toBytes()");
        }

        private f(String str, g<T> gVar) {
            super(str, false, gVar, null);
            bqc.checkArgument(str.endsWith(bda.d), "Binary header is named %s. It must end with %s", str, bda.d);
            bqc.checkArgument(str.length() > 4, "empty key name");
            this.f = (g) bqc.checkNotNull(gVar, "marshaller is null");
        }
    }

    public interface g<T> {
        T parseBytes(byte[] bArr);

        byte[] toBytes(T t);
    }

    @h55("https://github.com/grpc/grpc-java/issues/6575")
    public interface h<T> {
        T parseStream(InputStream inputStream);

        InputStream toStream(T t);
    }

    @ak7
    public static abstract class i<T> {
        public static final BitSet e = generateValidTChars();
        public final String a;
        public final String b;
        public final byte[] c;
        public final Object d;

        public /* synthetic */ i(String str, boolean z, Object obj, b bVar) {
            this(str, z, obj);
        }

        public static <T> i<T> c(String str, boolean z, e<T> eVar) {
            return new d(str, z, eVar, null);
        }

        public static <T> i<T> d(String str, boolean z, m<T> mVar) {
            return new l(str, z, mVar, null);
        }

        private static BitSet generateValidTChars() {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
                bitSet.set(c);
            }
            for (char c2 = t2c.s; c2 <= 'z'; c2 = (char) (c2 + 1)) {
                bitSet.set(c2);
            }
            return bitSet;
        }

        public static <T> i<T> of(String str, g<T> gVar) {
            return new f(str, gVar, null);
        }

        private static String validateName(String str, boolean z) {
            bqc.checkNotNull(str, "name");
            bqc.checkArgument(!str.isEmpty(), "token must have at least 1 tchar");
            if (str.equals("connection")) {
                bda.c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!z || cCharAt != ':' || i != 0) {
                    bqc.checkArgument(e.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, (Object) str);
                }
            }
            return str;
        }

        @nkh
        public byte[] a() {
            return this.c;
        }

        @i1b
        public final <M> M b(Class<M> cls) {
            if (cls.isInstance(this.d)) {
                return cls.cast(this.d);
            }
            return null;
        }

        public abstract T e(byte[] bArr);

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.b.equals(((i) obj).b);
        }

        public boolean f() {
            return false;
        }

        public abstract byte[] g(T t);

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String name() {
            return this.b;
        }

        public final String originalName() {
            return this.a;
        }

        public String toString() {
            return "Key{name='" + this.b + "'}";
        }

        private i(String str, boolean z, Object obj) {
            String str2 = (String) bqc.checkNotNull(str, "name");
            this.a = str2;
            String strValidateName = validateName(str2.toLowerCase(Locale.ROOT), z);
            this.b = strValidateName;
            this.c = strValidateName.getBytes(uu1.a);
            this.d = obj;
        }

        @h55("https://github.com/grpc/grpc-java/issues/6575")
        public static <T> i<T> of(String str, h<T> hVar) {
            return new j(str, hVar, null);
        }

        public static <T> i<T> of(String str, e<T> eVar) {
            return c(str, false, eVar);
        }
    }

    public static class j<T> extends i<T> {
        public final h<T> f;

        public /* synthetic */ j(String str, h hVar, b bVar) {
            this(str, hVar);
        }

        @Override // bda.i
        public T e(byte[] bArr) {
            return this.f.parseStream(new ByteArrayInputStream(bArr));
        }

        @Override // bda.i
        public boolean f() {
            return true;
        }

        @Override // bda.i
        public byte[] g(T t) {
            return bda.streamToBytes((InputStream) bqc.checkNotNull(this.f.toStream(t), "null marshaller.toStream()"));
        }

        private j(String str, h<T> hVar) {
            super(str, false, hVar, null);
            bqc.checkArgument(str.endsWith(bda.d), "Binary header is named %s. It must end with %s", str, bda.d);
            bqc.checkArgument(str.length() > 4, "empty key name");
            this.f = (h) bqc.checkNotNull(hVar, "marshaller is null");
        }
    }

    public static final class k<T> {
        public final h<T> a;
        public final T b;
        public volatile byte[] c;

        public k(h<T> hVar, T t) {
            this.a = hVar;
            this.b = t;
        }

        public static <T> k<T> a(i<T> iVar, T t) {
            return new k<>((h) bqc.checkNotNull(getBinaryStreamMarshaller(iVar)), t);
        }

        @i1b
        private static <T> h<T> getBinaryStreamMarshaller(i<T> iVar) {
            return (h) iVar.b(h.class);
        }

        public byte[] b() {
            if (this.c == null) {
                synchronized (this) {
                    try {
                        if (this.c == null) {
                            this.c = bda.streamToBytes(d());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.c;
        }

        public <T2> T2 c(i<T2> iVar) {
            h binaryStreamMarshaller;
            return (!iVar.f() || (binaryStreamMarshaller = getBinaryStreamMarshaller(iVar)) == null) ? iVar.e(b()) : (T2) binaryStreamMarshaller.parseStream(d());
        }

        public InputStream d() {
            return (InputStream) bqc.checkNotNull(this.a.toStream(this.b), "null marshaller.toStream()");
        }
    }

    public static final class l<T> extends i<T> {
        public final m<T> f;

        public /* synthetic */ l(String str, boolean z, m mVar, b bVar) {
            this(str, z, mVar);
        }

        @Override // bda.i
        public T e(byte[] bArr) {
            return this.f.parseAsciiString(bArr);
        }

        @Override // bda.i
        public byte[] g(T t) {
            return (byte[]) bqc.checkNotNull(this.f.toAsciiString(t), "null marshaller.toAsciiString()");
        }

        private l(String str, boolean z, m<T> mVar) {
            super(str, z, mVar, null);
            bqc.checkArgument(!str.endsWith(bda.d), "ASCII header is named %s.  Only binary headers may end with %s", str, bda.d);
            this.f = (m) bqc.checkNotNull(mVar, "marshaller");
        }
    }

    @ak7
    public interface m<T> {
        T parseAsciiString(byte[] bArr);

        byte[] toAsciiString(T t);
    }

    public bda(byte[]... bArr) {
        this(bArr.length / 2, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bytesEqual(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    private int cap() {
        Object[] objArr = this.a;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private void expand(int i2) {
        Object[] objArr = new Object[i2];
        if (!isEmpty()) {
            System.arraycopy(this.a, 0, objArr, 0, len());
        }
        this.a = objArr;
    }

    private boolean isEmpty() {
        return this.b == 0;
    }

    private int len() {
        return this.b * 2;
    }

    private void maybeExpand() {
        if (len() == 0 || len() == cap()) {
            expand(Math.max(len() * 2, 8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] name(int i2) {
        return (byte[]) this.a[i2 * 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] streamToBytes(InputStream inputStream) {
        try {
            return si1.toByteArray(inputStream);
        } catch (IOException e2) {
            throw new RuntimeException("failure reading serialized stream", e2);
        }
    }

    private Object value(int i2) {
        return this.a[(i2 * 2) + 1];
    }

    private byte[] valueAsBytes(int i2) {
        Object objValue = value(i2);
        return objValue instanceof byte[] ? (byte[]) objValue : ((k) objValue).b();
    }

    private Object valueAsBytesOrStream(int i2) {
        Object objValue = value(i2);
        return objValue instanceof byte[] ? objValue : ((k) objValue).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T valueAsT(int i2, i<T> iVar) {
        Object objValue = value(i2);
        return objValue instanceof byte[] ? iVar.e((byte[]) objValue) : (T) ((k) objValue).c(iVar);
    }

    public boolean containsKey(i<?> iVar) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (bytesEqual(iVar.a(), name(i2))) {
                return true;
            }
        }
        return false;
    }

    @h55("https://github.com/grpc/grpc-java/issues/4691")
    public <T> void discardAll(i<T> iVar) {
        if (isEmpty()) {
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            if (!bytesEqual(iVar.a(), name(i3))) {
                name(i2, name(i3));
                value(i2, value(i3));
                i2++;
            }
        }
        Arrays.fill(this.a, i2 * 2, len(), (Object) null);
        this.b = i2;
    }

    public int g() {
        return this.b;
    }

    @i1b
    public <T> T get(i<T> iVar) {
        for (int i2 = this.b - 1; i2 >= 0; i2--) {
            if (bytesEqual(iVar.a(), name(i2))) {
                return (T) valueAsT(i2, iVar);
            }
        }
        return null;
    }

    @i1b
    public <T> Iterable<T> getAll(i<T> iVar) {
        int i2 = 0;
        while (true) {
            b bVar = null;
            if (i2 >= this.b) {
                return null;
            }
            if (bytesEqual(iVar.a(), name(i2))) {
                return new a(this, iVar, i2, bVar);
            }
            i2++;
        }
    }

    @i1b
    public byte[][] h() {
        byte[][] bArr = new byte[len()][];
        Object[] objArr = this.a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, len());
        } else {
            for (int i2 = 0; i2 < this.b; i2++) {
                int i3 = i2 * 2;
                bArr[i3] = name(i2);
                bArr[i3 + 1] = valueAsBytes(i2);
            }
        }
        return bArr;
    }

    @i1b
    public Object[] i() {
        Object[] objArr = new Object[len()];
        for (int i2 = 0; i2 < this.b; i2++) {
            int i3 = i2 * 2;
            objArr[i3] = name(i2);
            objArr[i3 + 1] = valueAsBytesOrStream(i2);
        }
        return objArr;
    }

    public Set<String> keys() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(this.b);
        for (int i2 = 0; i2 < this.b; i2++) {
            hashSet.add(new String(name(i2), 0));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public void merge(bda bdaVar) {
        if (bdaVar.isEmpty()) {
            return;
        }
        int iCap = cap() - len();
        if (isEmpty() || iCap < bdaVar.len()) {
            expand(len() + bdaVar.len());
        }
        System.arraycopy(bdaVar.a, 0, this.a, len(), bdaVar.len());
        this.b += bdaVar.b;
    }

    public <T> void put(i<T> iVar, T t) {
        bqc.checkNotNull(iVar, "key");
        bqc.checkNotNull(t, "value");
        maybeExpand();
        name(this.b, iVar.a());
        if (iVar.f()) {
            value(this.b, k.a(iVar, t));
        } else {
            value(this.b, iVar.g(t));
        }
        this.b++;
    }

    public <T> boolean remove(i<T> iVar, T t) {
        bqc.checkNotNull(iVar, "key");
        bqc.checkNotNull(t, "value");
        for (int i2 = 0; i2 < this.b; i2++) {
            if (bytesEqual(iVar.a(), name(i2)) && t.equals(valueAsT(i2, iVar))) {
                int i3 = i2 * 2;
                int i4 = (i2 + 1) * 2;
                int iLen = len() - i4;
                Object[] objArr = this.a;
                System.arraycopy(objArr, i4, objArr, i3, iLen);
                int i5 = this.b - 1;
                this.b = i5;
                name(i5, null);
                value(this.b, (byte[]) null);
                return true;
            }
        }
        return false;
    }

    public <T> Iterable<T> removeAll(i<T> iVar) {
        if (isEmpty()) {
            return null;
        }
        int i2 = 0;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < this.b; i3++) {
            if (bytesEqual(iVar.a(), name(i3))) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(valueAsT(i3, iVar));
            } else {
                name(i2, name(i3));
                value(i2, value(i3));
                i2++;
            }
        }
        Arrays.fill(this.a, i2 * 2, len(), (Object) null);
        this.b = i2;
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i2 = 0; i2 < this.b; i2++) {
            if (i2 != 0) {
                sb.append(g2.g);
            }
            byte[] bArrName = name(i2);
            Charset charset = uu1.a;
            String str = new String(bArrName, charset);
            sb.append(str);
            sb.append('=');
            if (str.endsWith(d)) {
                sb.append(g.encode(valueAsBytes(i2)));
            } else {
                sb.append(new String(valueAsBytes(i2), charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public bda(int i2, byte[]... bArr) {
        this(i2, (Object[]) bArr);
    }

    private void name(int i2, byte[] bArr) {
        this.a[i2 * 2] = bArr;
    }

    private void value(int i2, byte[] bArr) {
        this.a[(i2 * 2) + 1] = bArr;
    }

    public bda(int i2, Object[] objArr) {
        this.b = i2;
        this.a = objArr;
    }

    private void value(int i2, Object obj) {
        if (this.a instanceof byte[][]) {
            expand(cap());
        }
        this.a[(i2 * 2) + 1] = obj;
    }

    public bda() {
    }

    public void merge(bda bdaVar, Set<i<?>> set) {
        bqc.checkNotNull(bdaVar, "other");
        HashMap map = new HashMap(set.size());
        for (i<?> iVar : set) {
            map.put(ByteBuffer.wrap(iVar.a()), iVar);
        }
        for (int i2 = 0; i2 < bdaVar.b; i2++) {
            if (map.containsKey(ByteBuffer.wrap(bdaVar.name(i2)))) {
                maybeExpand();
                name(this.b, bdaVar.name(i2));
                value(this.b, bdaVar.value(i2));
                this.b++;
            }
        }
    }
}
