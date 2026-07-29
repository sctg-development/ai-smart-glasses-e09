package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class ar1 {
    public final int a;
    public final int b = 1;
    public final int c = 2;
    public final int d = 3;
    public final int e = 4;
    public final int f = 5;
    public final int g = 6;
    public final int h = 7;

    public static final class a {
        public final long a;
        public final int b;

        public a(long j, int i) {
            this.a = j;
            this.b = i;
        }

        public static /* synthetic */ a copy$default(a aVar, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = aVar.a;
            }
            if ((i2 & 2) != 0) {
                i = aVar.b;
            }
            return aVar.copy(j, i);
        }

        public final long component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        @dza
        public final a copy(long j, int i) {
            return new a(j, i);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public final long getArg() {
            return this.a;
        }

        public final int getLen() {
            return this.b;
        }

        public int hashCode() {
            return (Long.hashCode(this.a) * 31) + Integer.hashCode(this.b);
        }

        @dza
        public String toString() {
            return "Arg(arg=" + this.a + ", len=" + this.b + ')';
        }
    }

    public static final class b {

        @dza
        public final Object a;
        public final int b;

        public b(@dza Object obj, int i) {
            t08.checkNotNullParameter(obj, "item");
            this.a = obj;
            this.b = i;
        }

        public static /* synthetic */ b copy$default(b bVar, Object obj, int i, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = bVar.a;
            }
            if ((i2 & 2) != 0) {
                i = bVar.b;
            }
            return bVar.copy(obj, i);
        }

        @dza
        public final Object component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        @dza
        public final b copy(@dza Object obj, int i) {
            t08.checkNotNullParameter(obj, "item");
            return new b(obj, i);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t08.areEqual(this.a, bVar.a) && this.b == bVar.b;
        }

        @dza
        public final Object getItem() {
            return this.a;
        }

        public final int getLen() {
            return this.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
        }

        @dza
        public String toString() {
            return "Item(item=" + this.a + ", len=" + this.b + ')';
        }
    }

    private final byte[] createArg(int i, long j) {
        int i2 = i << 5;
        int i3 = (int) j;
        if (j < 24) {
            return new byte[]{(byte) ((i2 | i3) & 255)};
        }
        if (j <= 255) {
            return new byte[]{(byte) ((i2 | 24) & 255), (byte) (i3 & 255)};
        }
        if (j <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            return new byte[]{(byte) ((i2 | 25) & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
        }
        if (j <= 4294967295L) {
            return new byte[]{(byte) ((i2 | 26) & 255), (byte) ((i3 >> 24) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
        }
        throw new IllegalArgumentException("bad Arg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int encode$lambda$0(gdd.h hVar, byte[] bArr, byte[] bArr2) {
        t08.checkNotNullParameter(hVar, "$byteMap");
        Object obj = ((Map) hVar.a).get(bArr);
        t08.checkNotNull(obj);
        byte[] bArr3 = (byte[]) obj;
        Object obj2 = ((Map) hVar.a).get(bArr2);
        t08.checkNotNull(obj2);
        byte[] bArr4 = (byte[]) obj2;
        if (bArr.length > bArr2.length) {
            return 1;
        }
        if (bArr.length >= bArr2.length) {
            if (bArr3.length > bArr4.length) {
                return 1;
            }
            if (bArr3.length >= bArr4.length) {
                return 0;
            }
        }
        return -1;
    }

    private final a getArg(byte[] bArr, int i) {
        long j = ((long) bArr[i]) & 31;
        if (j < 24) {
            return new a(j, 1);
        }
        if (j == 24) {
            return new a(((long) bArr[i + 1]) & 255, 2);
        }
        if (j == 25) {
            return new a((((long) bArr[i + 2]) & 255) | ((((long) bArr[i + 1]) & 255) << 8), 3);
        }
        if (j != 26) {
            throw new IllegalArgumentException("Bad arg");
        }
        return new a((((long) bArr[i + 4]) & 255) | ((((long) bArr[i + 1]) & 255) << 24) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 8), 5);
    }

    private final int getType(byte[] bArr, int i) {
        return (bArr[i] & 255) >> 5;
    }

    private final b parseItem(byte[] bArr, int i) {
        int type = getType(bArr, i);
        a arg = getArg(bArr, i);
        System.out.println((Object) ("Type " + type + ' ' + arg.getArg() + ' ' + arg.getLen()));
        if (type == this.a) {
            return new b(Long.valueOf(arg.getArg()), arg.getLen());
        }
        if (type == this.b) {
            return new b(Long.valueOf(((long) (-1)) - arg.getArg()), arg.getLen());
        }
        if (type == this.c) {
            return new b(a80.sliceArray(bArr, y6d.until(arg.getLen() + i, i + arg.getLen() + ((int) arg.getArg()))), arg.getLen() + ((int) arg.getArg()));
        }
        if (type == this.d) {
            return new b(new String(a80.sliceArray(bArr, y6d.until(arg.getLen() + i, i + arg.getLen() + ((int) arg.getArg()))), tu1.b), arg.getLen() + ((int) arg.getArg()));
        }
        int i2 = 0;
        if (type == this.e) {
            ArrayList arrayList = new ArrayList();
            int len = arg.getLen();
            int arg2 = (int) arg.getArg();
            while (i2 < arg2) {
                b item = parseItem(bArr, i + len);
                arrayList.add(item.getItem());
                len += item.getLen();
                i2++;
            }
            return new b(d92.toList(arrayList), len);
        }
        if (type != this.f) {
            throw new IllegalArgumentException("Bad type");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int len2 = arg.getLen();
        int arg3 = (int) arg.getArg();
        while (i2 < arg3) {
            b item2 = parseItem(bArr, i + len2);
            int len3 = len2 + item2.getLen();
            b item3 = parseItem(bArr, i + len3);
            len2 = len3 + item3.getLen();
            linkedHashMap.put(item2.getItem(), item3.getItem());
            i2++;
        }
        return new b(pg9.toMap(linkedHashMap), len2);
    }

    @dza
    public final Object decode(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "data");
        return parseItem(bArr, 0).getItem();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.LinkedHashMap] */
    @dza
    public final byte[] encode(@dza Object obj) {
        t08.checkNotNullParameter(obj, "data");
        if (obj instanceof Number) {
            if (obj instanceof Double) {
                throw new IllegalArgumentException("Don't support doubles yet");
            }
            long jLongValue = ((Number) obj).longValue();
            return jLongValue >= 0 ? createArg(this.a, jLongValue) : createArg(this.b, ((long) (-1)) - jLongValue);
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            return q70.plus(createArg(this.c, bArr.length), bArr);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return q70.plus(createArg(this.d, str.length()), ulf.encodeToByteArray(str));
        }
        if (obj instanceof List) {
            List list = (List) obj;
            byte[] bArrCreateArg = createArg(this.e, list.size());
            for (Object obj2 : list) {
                t08.checkNotNull(obj2);
                bArrCreateArg = q70.plus(bArrCreateArg, encode(obj2));
            }
            return bArrCreateArg;
        }
        if (!(obj instanceof Map)) {
            throw new IllegalArgumentException("Bad type");
        }
        Map map = (Map) obj;
        byte[] bArrCreateArg2 = createArg(this.f, map.size());
        final gdd.h hVar = new gdd.h();
        hVar.a = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Map map2 = (Map) hVar.a;
            Object key = entry.getKey();
            t08.checkNotNull(key);
            byte[] bArrEncode = encode(key);
            Object value = entry.getValue();
            t08.checkNotNull(value);
            map2.put(bArrEncode, encode(value));
        }
        ArrayList<byte[]> arrayList = new ArrayList(((Map) hVar.a).keySet());
        d92.sortedWith(arrayList, new Comparator() { // from class: zq1
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                return ar1.encode$lambda$0(hVar, (byte[]) obj3, (byte[]) obj4);
            }
        });
        for (byte[] bArr2 : arrayList) {
            t08.checkNotNullExpressionValue(bArr2, "key");
            byte[] bArrPlus = q70.plus(bArrCreateArg2, bArr2);
            Object obj3 = ((Map) hVar.a).get(bArr2);
            t08.checkNotNull(obj3);
            bArrCreateArg2 = q70.plus(bArrPlus, (byte[]) obj3);
        }
        return bArrCreateArg2;
    }

    public final int getTYPE_ARRAY() {
        return this.e;
    }

    public final int getTYPE_BYTE_STRING() {
        return this.c;
    }

    public final int getTYPE_FLOAT() {
        return this.h;
    }

    public final int getTYPE_MAP() {
        return this.f;
    }

    public final int getTYPE_NEGATIVE_INT() {
        return this.b;
    }

    public final int getTYPE_TAG() {
        return this.g;
    }

    public final int getTYPE_TEXT_STRING() {
        return this.d;
    }

    public final int getTYPE_UNSIGNED_INT() {
        return this.a;
    }
}
