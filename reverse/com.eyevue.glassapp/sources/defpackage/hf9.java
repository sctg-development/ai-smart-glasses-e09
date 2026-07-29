package defpackage;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class hf9<K, V> {
    public static final int d = 1;
    public static final int e = 2;
    public final b<K, V> a;
    public final K b;
    public final V c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[kwh.b.values().length];
            a = iArr;
            try {
                iArr[kwh.b.N.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[kwh.b.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[kwh.b.M.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class b<K, V> {
        public final kwh.b a;
        public final K b;
        public final kwh.b c;
        public final V d;

        public b(kwh.b keyType, K defaultKey, kwh.b valueType, V defaultValue) {
            this.a = keyType;
            this.b = defaultKey;
            this.c = valueType;
            this.d = defaultValue;
        }
    }

    private hf9(kwh.b keyType, K defaultKey, kwh.b valueType, V defaultValue) {
        this.a = new b<>(keyType, defaultKey, valueType, defaultValue);
        this.b = defaultKey;
        this.c = defaultValue;
    }

    public static <K, V> int a(b<K, V> metadata, K key, V value) {
        return ch5.h(metadata.a, 1, key) + ch5.h(metadata.c, 2, value);
    }

    public static <K, V> Map.Entry<K, V> c(o42 input, b<K, V> metadata, r75 extensionRegistry) throws IOException {
        Object objD = metadata.b;
        Object objD2 = metadata.d;
        while (true) {
            int tag = input.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == kwh.a(1, metadata.a.getWireType())) {
                objD = d(input, extensionRegistry, metadata.a, objD);
            } else if (tag == kwh.a(2, metadata.c.getWireType())) {
                objD2 = d(input, extensionRegistry, metadata.c, objD2);
            } else if (!input.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objD, objD2);
    }

    public static <T> T d(o42 o42Var, r75 r75Var, kwh.b bVar, T t) throws IOException {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            mca.a builder = ((mca) t).toBuilder();
            o42Var.readMessage(builder, r75Var);
            return (T) builder.buildPartial();
        }
        if (i == 2) {
            return (T) Integer.valueOf(o42Var.readEnum());
        }
        if (i != 3) {
            return (T) ch5.readPrimitiveField(o42Var, bVar, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    public static <K, V> void e(s42 output, b<K, V> metadata, K key, V value) throws IOException {
        ch5.m(output, metadata.a, 1, key);
        ch5.m(output, metadata.c, 2, value);
    }

    public static <K, V> hf9<K, V> newDefaultInstance(kwh.b keyType, K defaultKey, kwh.b valueType, V defaultValue) {
        return new hf9<>(keyType, defaultKey, valueType, defaultValue);
    }

    public b<K, V> b() {
        return this.a;
    }

    public int computeMessageSize(int fieldNumber, K key, V value) {
        return s42.computeTagSize(fieldNumber) + s42.d(a(this.a, key, value));
    }

    public K getKey() {
        return this.b;
    }

    public V getValue() {
        return this.c;
    }

    public Map.Entry<K, V> parseEntry(ui1 bytes, r75 extensionRegistry) throws IOException {
        return c(bytes.newCodedInput(), this.a, extensionRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(lf9<K, V> map, o42 input, r75 extensionRegistry) throws IOException {
        int iPushLimit = input.pushLimit(input.readRawVarint32());
        b<K, V> bVar = this.a;
        Object objD = bVar.b;
        Object objD2 = bVar.d;
        while (true) {
            int tag = input.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == kwh.a(1, this.a.a.getWireType())) {
                objD = d(input, extensionRegistry, this.a.a, objD);
            } else if (tag == kwh.a(2, this.a.c.getWireType())) {
                objD2 = d(input, extensionRegistry, this.a.c, objD2);
            } else if (!input.skipField(tag)) {
                break;
            }
        }
        input.checkLastTagWas(0);
        input.popLimit(iPushLimit);
        map.put(objD, objD2);
    }

    public void serializeTo(s42 output, int fieldNumber, K key, V value) throws IOException {
        output.writeTag(fieldNumber, 2);
        output.writeUInt32NoTag(a(this.a, key, value));
        e(output, this.a, key, value);
    }

    private hf9(b<K, V> metadata, K key, V value) {
        this.a = metadata;
        this.b = key;
        this.c = value;
    }
}
