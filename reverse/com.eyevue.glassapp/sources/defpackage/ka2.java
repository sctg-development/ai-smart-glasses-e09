package defpackage;

import android.content.Context;
import android.util.Pair;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ka2 {
    public static final short a = 2;
    public static final short b = 1;
    public static final short c = 512;
    public static final short d = 513;
    public static final short e = 514;
    public static final byte f = 1;
    public static final byte g = 127;
    public static final String h = "color";
    public static byte i;
    public static final d j = new d(1, "android");
    public static final Comparator<b> k = new a();

    public class a implements Comparator<b> {
        @Override // java.util.Comparator
        public int compare(b bVar, b bVar2) {
            return bVar.c - bVar2.c;
        }
    }

    public static class b {
        public final byte a;
        public final byte b;
        public final short c;
        public final String d;

        @m92
        public final int e;

        public b(int i, String str, int i2) {
            this.d = str;
            this.e = i2;
            this.c = (short) (65535 & i);
            this.b = (byte) ((i >> 16) & 255);
            this.a = (byte) ((i >> 24) & 255);
        }
    }

    public static class c {
        public static final short f = 288;
        public static final int g = 128;
        public final e a;
        public final d b;
        public final h c = new h(false, "?1", "?2", "?3", "?4", "?5", "color");
        public final h d;
        public final k e;

        public c(d dVar, List<b> list) {
            this.b = dVar;
            String[] strArr = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                strArr[i] = list.get(i).d;
            }
            this.d = new h(true, strArr);
            this.e = new k(list);
            this.a = new e(ka2.c, f, a());
        }

        public int a() {
            return this.c.a() + 288 + this.d.a() + this.e.a();
        }

        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(ka2.intToByteArray(this.b.a));
            char[] charArray = this.b.b.toCharArray();
            for (int i = 0; i < 128; i++) {
                if (i < charArray.length) {
                    byteArrayOutputStream.write(ka2.charToByteArray(charArray[i]));
                } else {
                    byteArrayOutputStream.write(ka2.charToByteArray((char) 0));
                }
            }
            byteArrayOutputStream.write(ka2.intToByteArray(288));
            byteArrayOutputStream.write(ka2.intToByteArray(0));
            byteArrayOutputStream.write(ka2.intToByteArray(this.c.a() + 288));
            byteArrayOutputStream.write(ka2.intToByteArray(0));
            byteArrayOutputStream.write(ka2.intToByteArray(0));
            this.c.b(byteArrayOutputStream);
            this.d.b(byteArrayOutputStream);
            this.e.b(byteArrayOutputStream);
        }
    }

    public static class d {
        public final int a;
        public final String b;

        public d(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    public static class e {
        public final short a;
        public final short b;
        public final int c;

        public e(short s, short s2, int i) {
            this.a = s;
            this.b = s2;
            this.c = i;
        }

        public void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(ka2.shortToByteArray(this.a));
            byteArrayOutputStream.write(ka2.shortToByteArray(this.b));
            byteArrayOutputStream.write(ka2.intToByteArray(this.c));
        }
    }

    public static class f {
        public static final short c = 8;
        public static final short d = 2;
        public static final short e = 8;
        public static final byte f = 28;
        public static final int g = 16;
        public final int a;
        public final int b;

        public f(int i, @m92 int i2) {
            this.a = i;
            this.b = i2;
        }

        public void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(ka2.shortToByteArray((short) 8));
            byteArrayOutputStream.write(ka2.shortToByteArray((short) 2));
            byteArrayOutputStream.write(ka2.intToByteArray(this.a));
            byteArrayOutputStream.write(ka2.shortToByteArray((short) 8));
            byteArrayOutputStream.write(new byte[]{0, 28});
            byteArrayOutputStream.write(ka2.intToByteArray(this.b));
        }
    }

    public static class g {
        public static final short e = 12;
        public final e a;
        public final int b;
        public final List<c> d = new ArrayList();
        public final h c = new h(new String[0]);

        public g(Map<d, List<b>> map) {
            this.b = map.size();
            for (Map.Entry<d, List<b>> entry : map.entrySet()) {
                List<b> value = entry.getValue();
                Collections.sort(value, ka2.k);
                this.d.add(new c(entry.getKey(), value));
            }
            this.a = new e((short) 2, (short) 12, getOverallSize());
        }

        private int getOverallSize() {
            Iterator<c> it = this.d.iterator();
            int iA = 0;
            while (it.hasNext()) {
                iA += it.next().a();
            }
            return this.c.a() + 12 + iA;
        }

        public void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(ka2.intToByteArray(this.b));
            this.c.b(byteArrayOutputStream);
            Iterator<c> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().b(byteArrayOutputStream);
            }
        }
    }

    public static class h {
        public static final short m = 28;
        public static final int n = 256;
        public static final int o = -1;
        public final e a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final List<Integer> f;
        public final List<Integer> g;
        public final List<byte[]> h;
        public final List<List<i>> i;
        public final boolean j;
        public final int k;
        public final int l;

        public h(String... strArr) {
            this(false, strArr);
        }

        private Pair<byte[], List<i>> processString(String str) {
            return new Pair<>(this.j ? ka2.stringToByteArrayUtf8(str) : ka2.stringToByteArray(str), Collections.emptyList());
        }

        public int a() {
            return this.l;
        }

        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(ka2.intToByteArray(this.b));
            byteArrayOutputStream.write(ka2.intToByteArray(this.c));
            byteArrayOutputStream.write(ka2.intToByteArray(this.j ? 256 : 0));
            byteArrayOutputStream.write(ka2.intToByteArray(this.d));
            byteArrayOutputStream.write(ka2.intToByteArray(this.e));
            Iterator<Integer> it = this.f.iterator();
            while (it.hasNext()) {
                byteArrayOutputStream.write(ka2.intToByteArray(it.next().intValue()));
            }
            Iterator<Integer> it2 = this.g.iterator();
            while (it2.hasNext()) {
                byteArrayOutputStream.write(ka2.intToByteArray(it2.next().intValue()));
            }
            Iterator<byte[]> it3 = this.h.iterator();
            while (it3.hasNext()) {
                byteArrayOutputStream.write(it3.next());
            }
            int i = this.k;
            if (i > 0) {
                byteArrayOutputStream.write(new byte[i]);
            }
            Iterator<List<i>> it4 = this.i.iterator();
            while (it4.hasNext()) {
                Iterator<i> it5 = it4.next().iterator();
                while (it5.hasNext()) {
                    it5.next().b(byteArrayOutputStream);
                }
                byteArrayOutputStream.write(ka2.intToByteArray(-1));
            }
        }

        public h(boolean z, String... strArr) {
            this.f = new ArrayList();
            this.g = new ArrayList();
            this.h = new ArrayList();
            this.i = new ArrayList();
            this.j = z;
            int length = 0;
            for (String str : strArr) {
                Pair<byte[], List<i>> pairProcessString = processString(str);
                this.f.add(Integer.valueOf(length));
                Object obj = pairProcessString.first;
                length += ((byte[]) obj).length;
                this.h.add((byte[]) obj);
                this.i.add((List) pairProcessString.second);
            }
            int size = 0;
            for (List<i> list : this.i) {
                for (i iVar : list) {
                    this.f.add(Integer.valueOf(length));
                    length += iVar.a.length;
                    this.h.add(iVar.a);
                }
                this.g.add(Integer.valueOf(size));
                size += (list.size() * 12) + 4;
            }
            int i = length % 4;
            int i2 = i == 0 ? 0 : 4 - i;
            this.k = i2;
            int size2 = this.h.size();
            this.b = size2;
            this.c = this.h.size() - strArr.length;
            boolean z2 = this.h.size() - strArr.length > 0;
            if (!z2) {
                this.g.clear();
                this.i.clear();
            }
            int size3 = (size2 * 4) + 28 + (this.g.size() * 4);
            this.d = size3;
            int i3 = length + i2;
            this.e = z2 ? size3 + i3 : 0;
            int i4 = size3 + i3 + (z2 ? size : 0);
            this.l = i4;
            this.a = new e((short) 1, (short) 28, i4);
        }
    }

    public static class i {
        public byte[] a;
        public int b;
        public int c;
        public int d;

        private i() {
        }

        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(ka2.intToByteArray(this.b));
            byteArrayOutputStream.write(ka2.intToByteArray(this.c));
            byteArrayOutputStream.write(ka2.intToByteArray(this.d));
        }
    }

    public static class j {
        public static final int f = -1;
        public static final short g = 84;
        public static final byte h = 64;
        public final e a;
        public final int b;
        public final byte[] c;
        public final int[] d;
        public final f[] e;

        public j(List<b> list, Set<Short> set, int i) {
            byte[] bArr = new byte[64];
            this.c = bArr;
            this.b = i;
            bArr[0] = 64;
            this.e = new f[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                this.e[i2] = new f(i2, list.get(i2).e);
            }
            this.d = new int[i];
            int i3 = 0;
            for (short s = 0; s < i; s = (short) (s + 1)) {
                if (set.contains(Short.valueOf(s))) {
                    this.d[s] = i3;
                    i3 += 16;
                } else {
                    this.d[s] = -1;
                }
            }
            this.a = new e(ka2.d, (short) 84, a());
        }

        private int getEntryStart() {
            return getOffsetTableSize() + 84;
        }

        private int getOffsetTableSize() {
            return this.d.length * 4;
        }

        public int a() {
            return getEntryStart() + (this.e.length * 16);
        }

        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{ka2.i, 0, 0, 0});
            byteArrayOutputStream.write(ka2.intToByteArray(this.b));
            byteArrayOutputStream.write(ka2.intToByteArray(getEntryStart()));
            byteArrayOutputStream.write(this.c);
            for (int i : this.d) {
                byteArrayOutputStream.write(ka2.intToByteArray(i));
            }
            for (f fVar : this.e) {
                fVar.a(byteArrayOutputStream);
            }
        }
    }

    public static class k {
        public static final short e = 16;
        public static final int f = 1073741824;
        public final e a;
        public final int b;
        public final int[] c;
        public final j d;

        public k(List<b> list) {
            this.b = list.get(list.size() - 1).c + 1;
            HashSet hashSet = new HashSet();
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(Short.valueOf(it.next().c));
            }
            this.c = new int[this.b];
            for (short s = 0; s < this.b; s = (short) (s + 1)) {
                if (hashSet.contains(Short.valueOf(s))) {
                    this.c[s] = 1073741824;
                }
            }
            this.a = new e(ka2.e, (short) 16, getChunkSize());
            this.d = new j(list, hashSet, this.b);
        }

        private int getChunkSize() {
            return (this.b * 4) + 16;
        }

        public int a() {
            return getChunkSize() + this.d.a();
        }

        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{ka2.i, 0, 0, 0});
            byteArrayOutputStream.write(ka2.intToByteArray(this.b));
            for (int i : this.c) {
                byteArrayOutputStream.write(ka2.intToByteArray(i));
            }
            this.d.b(byteArrayOutputStream);
        }
    }

    private ka2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] charToByteArray(char c2) {
        return new byte[]{(byte) (c2 & 255), (byte) ((c2 >> '\b') & 255)};
    }

    public static byte[] h(Context context, Map<Integer, Integer> map) throws IOException {
        d dVar;
        if (map.entrySet().isEmpty()) {
            throw new IllegalArgumentException("No color resources provided for harmonization.");
        }
        d dVar2 = new d(127, context.getPackageName());
        HashMap map2 = new HashMap();
        b bVar = null;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            b bVar2 = new b(entry.getKey().intValue(), context.getResources().getResourceName(entry.getKey().intValue()), entry.getValue().intValue());
            if (!context.getResources().getResourceTypeName(entry.getKey().intValue()).equals("color")) {
                throw new IllegalArgumentException("Non color resource found: name=" + bVar2.d + ", typeId=" + Integer.toHexString(bVar2.b & 255));
            }
            if (bVar2.a == 1) {
                dVar = j;
            } else {
                if (bVar2.a != 127) {
                    throw new IllegalArgumentException("Not supported with unknown package id: " + ((int) bVar2.a));
                }
                dVar = dVar2;
            }
            if (!map2.containsKey(dVar)) {
                map2.put(dVar, new ArrayList());
            }
            ((List) map2.get(dVar)).add(bVar2);
            bVar = bVar2;
        }
        byte b2 = bVar.b;
        i = b2;
        if (b2 == 0) {
            throw new IllegalArgumentException("No color resources found for harmonization.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new g(map2).a(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] intToByteArray(int i2) {
        return new byte[]{(byte) (i2 & 255), (byte) ((i2 >> 8) & 255), (byte) ((i2 >> 16) & 255), (byte) ((i2 >> 24) & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] shortToByteArray(short s) {
        return new byte[]{(byte) (s & 255), (byte) ((s >> 8) & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] stringToByteArray(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length * 2;
        byte[] bArr = new byte[length + 4];
        byte[] bArrShortToByteArray = shortToByteArray((short) charArray.length);
        bArr[0] = bArrShortToByteArray[0];
        bArr[1] = bArrShortToByteArray[1];
        for (int i2 = 0; i2 < charArray.length; i2++) {
            byte[] bArrCharToByteArray = charToByteArray(charArray[i2]);
            int i3 = i2 * 2;
            bArr[i3 + 2] = bArrCharToByteArray[0];
            bArr[i3 + 3] = bArrCharToByteArray[1];
        }
        bArr[length + 2] = 0;
        bArr[length + 3] = 0;
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] stringToByteArrayUtf8(String str) {
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        byte length = (byte) bytes.length;
        int length2 = bytes.length;
        byte[] bArr = new byte[length2 + 3];
        System.arraycopy(bytes, 0, bArr, 2, length);
        bArr[1] = length;
        bArr[0] = length;
        bArr[length2 + 2] = 0;
        return bArr;
    }
}
