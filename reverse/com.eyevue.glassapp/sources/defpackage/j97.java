package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes6.dex */
public final class j97 {
    public static final int a = 15;
    public static final int b = 31;
    public static final int c = 63;
    public static final int d = 127;
    public static final ByteString e = ByteString.encodeUtf8(j9h.c);
    public static final int f = 4096;
    public static final int g = 16384;
    public static final w57[] h;
    public static final Map<ByteString, Integer> i;

    public static final class a {
        public final List<w57> a;
        public final BufferedSource b;
        public int c;
        public int d;
        public w57[] e;
        public int f;
        public int g;
        public int h;

        public a(int i, Source source) {
            this(i, i, source);
        }

        private void adjustDynamicTableByteCount() {
            int i = this.d;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i2 - i);
                }
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private int dynamicTableIndex(int i) {
            return this.f + 1 + i;
        }

        private int evictToRecoverBytes(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.e[length].c;
                    i -= i4;
                    this.h -= i4;
                    this.g--;
                    i3++;
                }
                w57[] w57VarArr = this.e;
                System.arraycopy(w57VarArr, i2 + 1, w57VarArr, i2 + 1 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        private ByteString getName(int i) throws IOException {
            if (isStaticHeader(i)) {
                return j97.h[i].a;
            }
            int iDynamicTableIndex = dynamicTableIndex(i - j97.h.length);
            if (iDynamicTableIndex >= 0) {
                w57[] w57VarArr = this.e;
                if (iDynamicTableIndex < w57VarArr.length) {
                    return w57VarArr[iDynamicTableIndex].a;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void insertIntoDynamicTable(int i, w57 w57Var) {
            this.a.add(w57Var);
            int i2 = w57Var.c;
            if (i != -1) {
                i2 -= this.e[dynamicTableIndex(i)].c;
            }
            int i3 = this.d;
            if (i2 > i3) {
                clearDynamicTable();
                return;
            }
            int iEvictToRecoverBytes = evictToRecoverBytes((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                w57[] w57VarArr = this.e;
                if (i4 > w57VarArr.length) {
                    w57[] w57VarArr2 = new w57[w57VarArr.length * 2];
                    System.arraycopy(w57VarArr, 0, w57VarArr2, w57VarArr.length, w57VarArr.length);
                    this.f = this.e.length - 1;
                    this.e = w57VarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = w57Var;
                this.g++;
            } else {
                this.e[i + dynamicTableIndex(i) + iEvictToRecoverBytes] = w57Var;
            }
            this.h += i2;
        }

        private boolean isStaticHeader(int i) {
            return i >= 0 && i <= j97.h.length - 1;
        }

        private int readByte() throws IOException {
            return this.b.readByte() & 255;
        }

        private void readIndexedHeader(int i) throws IOException {
            if (isStaticHeader(i)) {
                this.a.add(j97.h[i]);
                return;
            }
            int iDynamicTableIndex = dynamicTableIndex(i - j97.h.length);
            if (iDynamicTableIndex >= 0) {
                w57[] w57VarArr = this.e;
                if (iDynamicTableIndex <= w57VarArr.length - 1) {
                    this.a.add(w57VarArr[iDynamicTableIndex]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void readLiteralHeaderWithIncrementalIndexingIndexedName(int i) throws IOException {
            insertIntoDynamicTable(-1, new w57(getName(i), c()));
        }

        private void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            insertIntoDynamicTable(-1, new w57(j97.checkLowercase(c()), c()));
        }

        private void readLiteralHeaderWithoutIndexingIndexedName(int i) throws IOException {
            this.a.add(new w57(getName(i), c()));
        }

        private void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            this.a.add(new w57(j97.checkLowercase(c()), c()));
        }

        public void a(int i) {
            this.c = i;
            this.d = i;
            adjustDynamicTableByteCount();
        }

        public int b() {
            return this.d;
        }

        public ByteString c() throws IOException {
            int i = readByte();
            boolean z = (i & 128) == 128;
            int iE = e(i, 127);
            return z ? ByteString.of(ec7.get().a(this.b.readByteArray(iE))) : this.b.readByteString(iE);
        }

        public void d() throws IOException {
            while (!this.b.exhausted()) {
                byte b = this.b.readByte();
                int i = b & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((b & 128) == 128) {
                    readIndexedHeader(e(i, 127) - 1);
                } else if (i == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((b & 64) == 64) {
                    readLiteralHeaderWithIncrementalIndexingIndexedName(e(i, 63) - 1);
                } else if ((b & 32) == 32) {
                    int iE = e(i, 31);
                    this.d = iE;
                    if (iE < 0 || iE > this.c) {
                        throw new IOException("Invalid dynamic table size update " + this.d);
                    }
                    adjustDynamicTableByteCount();
                } else if (i == 16 || i == 0) {
                    readLiteralHeaderWithoutIndexingNewName();
                } else {
                    readLiteralHeaderWithoutIndexingIndexedName(e(i, 15) - 1);
                }
            }
        }

        public int e(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = readByte();
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }

        public List<w57> getAndResetHeaderList() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        public a(int i, int i2, Source source) {
            this.a = new ArrayList();
            w57[] w57VarArr = new w57[8];
            this.e = w57VarArr;
            this.f = w57VarArr.length - 1;
            this.g = 0;
            this.h = 0;
            this.c = i;
            this.d = i2;
            this.b = Okio.buffer(source);
        }
    }

    public static final class b {
        public final Buffer a;
        public boolean b;
        public int c;
        public int d;
        public boolean e;
        public int f;
        public w57[] g;
        public int h;
        public int i;
        public int j;

        public b(Buffer buffer) {
            this(4096, false, buffer);
        }

        private void adjustDynamicTableByteCount() {
            int i = this.f;
            int i2 = this.j;
            if (i < i2) {
                if (i == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i2 - i);
                }
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.g, (Object) null);
            this.i = this.g.length - 1;
            this.h = 0;
            this.j = 0;
        }

        private int evictToRecoverBytes(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i2 = this.i;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.g[length].c;
                    i -= i4;
                    this.j -= i4;
                    this.h--;
                    i3++;
                }
                w57[] w57VarArr = this.g;
                System.arraycopy(w57VarArr, i2 + 1, w57VarArr, i2 + 1 + i3, this.h);
                this.i += i3;
            }
            return i3;
        }

        private void insertIntoDynamicTable(w57 w57Var) {
            int i = w57Var.c;
            int i2 = this.f;
            if (i > i2) {
                clearDynamicTable();
                return;
            }
            evictToRecoverBytes((this.j + i) - i2);
            int i3 = this.h + 1;
            w57[] w57VarArr = this.g;
            if (i3 > w57VarArr.length) {
                w57[] w57VarArr2 = new w57[w57VarArr.length * 2];
                System.arraycopy(w57VarArr, 0, w57VarArr2, w57VarArr.length, w57VarArr.length);
                this.i = this.g.length - 1;
                this.g = w57VarArr2;
            }
            int i4 = this.i;
            this.i = i4 - 1;
            this.g[i4] = w57Var;
            this.h++;
            this.j += i;
        }

        public int a() {
            return this.f;
        }

        public void b(int i) {
            this.c = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.d = Math.min(this.d, iMin);
            }
            this.e = true;
            this.f = iMin;
            adjustDynamicTableByteCount();
        }

        public void c(ByteString byteString) throws IOException {
            if (!this.b || ec7.get().c(byteString.toByteArray()) >= byteString.size()) {
                e(byteString.size(), 127, 0);
                this.a.write(byteString);
                return;
            }
            Buffer buffer = new Buffer();
            ec7.get().b(byteString.toByteArray(), buffer.outputStream());
            ByteString byteString2 = buffer.readByteString();
            e(byteString2.size(), 127, 128);
            this.a.write(byteString2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0070  */
        public void d(List<w57> list) throws IOException {
            int length;
            int length2;
            if (this.e) {
                int i = this.d;
                if (i < this.f) {
                    e(i, 31, 32);
                }
                this.e = false;
                this.d = Integer.MAX_VALUE;
                e(this.f, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                w57 w57Var = list.get(i2);
                ByteString asciiLowercase = w57Var.a.toAsciiLowercase();
                ByteString byteString = w57Var.b;
                Integer num = (Integer) j97.i.get(asciiLowercase);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 < 2 || length2 > 7) {
                        length = length2;
                        length2 = -1;
                    } else if (j97.h[iIntValue].b.equals(byteString)) {
                        length = length2;
                    } else if (j97.h[length2].b.equals(byteString)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i3 = this.i;
                    while (true) {
                        i3++;
                        w57[] w57VarArr = this.g;
                        if (i3 >= w57VarArr.length) {
                            break;
                        }
                        if (w57VarArr[i3].a.equals(asciiLowercase)) {
                            if (this.g[i3].b.equals(byteString)) {
                                length2 = j97.h.length + (i3 - this.i);
                                break;
                            } else if (length == -1) {
                                length = (i3 - this.i) + j97.h.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    e(length2, 127, 128);
                } else if (length == -1) {
                    this.a.writeByte(64);
                    c(asciiLowercase);
                    c(byteString);
                    insertIntoDynamicTable(w57Var);
                } else if (!asciiLowercase.startsWith(j97.e) || w57.h.equals(asciiLowercase)) {
                    e(length, 63, 64);
                    c(byteString);
                    insertIntoDynamicTable(w57Var);
                } else {
                    e(length, 15, 0);
                    c(byteString);
                }
            }
        }

        public void e(int i, int i2, int i3) throws IOException {
            if (i < i2) {
                this.a.writeByte(i | i3);
                return;
            }
            this.a.writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.a.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.a.writeByte(i4);
        }

        public b(int i, boolean z, Buffer buffer) {
            this.d = Integer.MAX_VALUE;
            w57[] w57VarArr = new w57[8];
            this.g = w57VarArr;
            this.i = w57VarArr.length - 1;
            this.c = i;
            this.f = i;
            this.b = z;
            this.a = buffer;
        }
    }

    static {
        w57 w57Var = new w57(w57.h, "");
        ByteString byteString = w57.e;
        w57 w57Var2 = new w57(byteString, "GET");
        w57 w57Var3 = new w57(byteString, "POST");
        ByteString byteString2 = w57.f;
        w57 w57Var4 = new w57(byteString2, rc4.b);
        w57 w57Var5 = new w57(byteString2, "/index.html");
        ByteString byteString3 = w57.g;
        w57 w57Var6 = new w57(byteString3, "http");
        w57 w57Var7 = new w57(byteString3, "https");
        ByteString byteString4 = w57.d;
        h = new w57[]{w57Var, w57Var2, w57Var3, w57Var4, w57Var5, w57Var6, w57Var7, new w57(byteString4, "200"), new w57(byteString4, "204"), new w57(byteString4, "206"), new w57(byteString4, "304"), new w57(byteString4, "400"), new w57(byteString4, fua.b), new w57(byteString4, "500"), new w57("accept-charset", ""), new w57(b07.v, "gzip, deflate"), new w57("accept-language", ""), new w57("accept-ranges", ""), new w57("accept", ""), new w57("access-control-allow-origin", ""), new w57("age", ""), new w57("allow", ""), new w57("authorization", ""), new w57("cache-control", ""), new w57("content-disposition", ""), new w57(b07.u, ""), new w57("content-language", ""), new w57("content-length", ""), new w57("content-location", ""), new w57("content-range", ""), new w57("content-type", ""), new w57("cookie", ""), new w57("date", ""), new w57("etag", ""), new w57("expect", ""), new w57("expires", ""), new w57(svg.h.c, ""), new w57("host", ""), new w57("if-match", ""), new w57("if-modified-since", ""), new w57("if-none-match", ""), new w57("if-range", ""), new w57("if-unmodified-since", ""), new w57("last-modified", ""), new w57("link", ""), new w57(FirebaseAnalytics.d.s, ""), new w57("max-forwards", ""), new w57("proxy-authenticate", ""), new w57("proxy-authorization", ""), new w57("range", ""), new w57("referer", ""), new w57("refresh", ""), new w57("retry-after", ""), new w57("server", ""), new w57("set-cookie", ""), new w57("strict-transport-security", ""), new w57("transfer-encoding", ""), new w57("user-agent", ""), new w57("vary", ""), new w57("via", ""), new w57("www-authenticate", "")};
        i = nameToFirstIndex();
    }

    private j97() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ByteString checkLowercase(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i2 = 0; i2 < size; i2++) {
            byte b2 = byteString.getByte(i2);
            if (b2 >= 65 && b2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    private static Map<ByteString, Integer> nameToFirstIndex() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(h.length);
        int i2 = 0;
        while (true) {
            w57[] w57VarArr = h;
            if (i2 >= w57VarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(w57VarArr[i2].a)) {
                linkedHashMap.put(w57VarArr[i2].a, Integer.valueOf(i2));
            }
            i2++;
        }
    }
}
