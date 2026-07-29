package defpackage;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class gf9<K, V> {
    public static final int d = 1;
    public static final int e = 2;
    public final b<K, V> a;
    public final K b;
    public final V c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jwh.b.values().length];
            a = iArr;
            try {
                iArr[jwh.b.N.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[jwh.b.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[jwh.b.M.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class b<K, V> {
        public final jwh.b a;
        public final K b;
        public final jwh.b c;
        public final V d;

        public b(jwh.b keyType, K defaultKey, jwh.b valueType, V defaultValue) {
            this.a = keyType;
            this.b = defaultKey;
            this.c = valueType;
            this.d = defaultValue;
        }
    }

    private gf9(jwh.b keyType, K defaultKey, jwh.b valueType, V defaultValue) {
        this.a = new b<>(keyType, defaultKey, valueType, defaultValue);
        this.b = defaultKey;
        this.c = defaultValue;
    }

    public static <K, V> int a(b<K, V> metadata, K key, V value) {
        return bh5.h(metadata.a, 1, key) + bh5.h(metadata.c, 2, value);
    }

    public static <K, V> Map.Entry<K, V> c(n42 input, b<K, V> metadata, q75 extensionRegistry) throws IOException {
        Object objD = metadata.b;
        Object objD2 = metadata.d;
        while (true) {
            int tag = input.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == jwh.a(1, metadata.a.getWireType())) {
                objD = d(input, extensionRegistry, metadata.a, objD);
            } else if (tag == jwh.a(2, metadata.c.getWireType())) {
                objD2 = d(input, extensionRegistry, metadata.c, objD2);
            } else if (!input.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objD, objD2);
    }

    public static <T> T d(n42 n42Var, q75 q75Var, jwh.b bVar, T t) throws IOException {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            lca.a builder = ((lca) t).toBuilder();
            n42Var.readMessage(builder, q75Var);
            return (T) builder.buildPartial();
        }
        if (i == 2) {
            return (T) Integer.valueOf(n42Var.readEnum());
        }
        if (i != 3) {
            return (T) bh5.readPrimitiveField(n42Var, bVar, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    public static <K, V> void e(r42 output, b<K, V> metadata, K key, V value) throws IOException {
        bh5.m(output, metadata.a, 1, key);
        bh5.m(output, metadata.c, 2, value);
    }

    public static <K, V> gf9<K, V> newDefaultInstance(jwh.b keyType, K defaultKey, jwh.b valueType, V defaultValue) {
        return new gf9<>(keyType, defaultKey, valueType, defaultValue);
    }

    public b<K, V> b() {
        return this.a;
    }

    public int computeMessageSize(int fieldNumber, K key, V value) {
        return r42.computeTagSize(fieldNumber) + r42.d(a(this.a, key, value));
    }

    public K getKey() {
        return this.b;
    }

    public V getValue() {
        return this.c;
    }

    public Map.Entry<K, V> parseEntry(vi1 bytes, q75 extensionRegistry) throws IOException {
        return c(bytes.newCodedInput(), this.a, extensionRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(mf9<K, V> map, n42 input, q75 extensionRegistry) throws IOException {
        int iPushLimit = input.pushLimit(input.readRawVarint32());
        b<K, V> bVar = this.a;
        Object objD = bVar.b;
        Object objD2 = bVar.d;
        while (true) {
            int tag = input.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == jwh.a(1, this.a.a.getWireType())) {
                objD = d(input, extensionRegistry, this.a.a, objD);
            } else if (tag == jwh.a(2, this.a.c.getWireType())) {
                objD2 = d(input, extensionRegistry, this.a.c, objD2);
            } else if (!input.skipField(tag)) {
                break;
            }
        }
        input.checkLastTagWas(0);
        input.popLimit(iPushLimit);
        map.put(objD, objD2);
    }

    public void serializeTo(r42 output, int fieldNumber, K key, V value) throws IOException {
        output.writeTag(fieldNumber, 2);
        output.writeUInt32NoTag(a(this.a, key, value));
        e(output, this.a, key, value);
    }

    private gf9(b<K, V> metadata, K key, V value) {
        this.a = metadata;
        this.b = key;
        this.c = value;
    }
}
