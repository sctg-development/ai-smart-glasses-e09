package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class izc implements a3b {
    public static final Charset f = Charset.forName("UTF-8");
    public static final cg5 g = cg5.builder("key").withProperty(va0.builder().tag(1).build()).build();
    public static final cg5 h = cg5.builder("value").withProperty(va0.builder().tag(2).build()).build();
    public static final z2b<Map.Entry<Object, Object>> i = new z2b() { // from class: hzc
        @Override // defpackage.dt4
        public final void encode(Object obj, a3b a3bVar) throws IOException {
            izc.lambda$static$0((Map.Entry) obj, a3bVar);
        }
    };
    public OutputStream a;
    public final Map<Class<?>, z2b<?>> b;
    public final Map<Class<?>, kah<?>> c;
    public final z2b<Object> d;
    public final lzc e = new lzc(this);

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[czc.a.values().length];
            a = iArr;
            try {
                iArr[czc.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[czc.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[czc.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public izc(OutputStream outputStream, Map<Class<?>, z2b<?>> map, Map<Class<?>, kah<?>> map2, z2b<Object> z2bVar) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = z2bVar;
    }

    private static ByteBuffer allocateBuffer(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long determineSize(z2b<T> z2bVar, T t) throws IOException {
        hr8 hr8Var = new hr8();
        try {
            OutputStream outputStream = this.a;
            this.a = hr8Var;
            try {
                z2bVar.encode(t, this);
                this.a = outputStream;
                long jA = hr8Var.a();
                hr8Var.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                hr8Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private <T> izc doEncode(z2b<T> z2bVar, cg5 cg5Var, T t, boolean z) throws IOException {
        long jDetermineSize = determineSize(z2bVar, t);
        if (z && jDetermineSize == 0) {
            return this;
        }
        writeVarInt32((getTag(cg5Var) << 3) | 2);
        writeVarInt64(jDetermineSize);
        z2bVar.encode(t, this);
        return this;
    }

    private static czc getProtobuf(cg5 cg5Var) {
        czc czcVar = (czc) cg5Var.getProperty(czc.class);
        if (czcVar != null) {
            return czcVar;
        }
        throw new lt4("Field has no @Protobuf config");
    }

    private static int getTag(cg5 cg5Var) {
        czc czcVar = (czc) cg5Var.getProperty(czc.class);
        if (czcVar != null) {
            return czcVar.tag();
        }
        throw new lt4("Field has no @Protobuf config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Map.Entry entry, a3b a3bVar) throws IOException {
        a3bVar.add(g, entry.getKey());
        a3bVar.add(h, entry.getValue());
    }

    private void writeVarInt32(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    private void writeVarInt64(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }

    public a3b b(@kya cg5 cg5Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        writeVarInt32((getTag(cg5Var) << 3) | 1);
        this.a.write(allocateBuffer(8).putDouble(d).array());
        return this;
    }

    public a3b c(@kya cg5 cg5Var, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        writeVarInt32((getTag(cg5Var) << 3) | 5);
        this.a.write(allocateBuffer(4).putFloat(f2).array());
        return this;
    }

    public a3b d(@kya cg5 cg5Var, @l1b Object obj, boolean z) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return this;
            }
            writeVarInt32((getTag(cg5Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            writeVarInt32(bytes.length);
            this.a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                d(cg5Var, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                doEncode((z2b<Map.Entry>) i, cg5Var, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            return b(cg5Var, ((Double) obj).doubleValue(), z);
        }
        if (obj instanceof Float) {
            return c(cg5Var, ((Float) obj).floatValue(), z);
        }
        if (obj instanceof Number) {
            return f(cg5Var, ((Number) obj).longValue(), z);
        }
        if (obj instanceof Boolean) {
            return g(cg5Var, ((Boolean) obj).booleanValue(), z);
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return this;
            }
            writeVarInt32((getTag(cg5Var) << 3) | 2);
            writeVarInt32(bArr.length);
            this.a.write(bArr);
            return this;
        }
        z2b<?> z2bVar = this.b.get(obj.getClass());
        if (z2bVar != null) {
            return doEncode(z2bVar, cg5Var, obj, z);
        }
        kah<?> kahVar = this.c.get(obj.getClass());
        if (kahVar != null) {
            return doEncode(kahVar, cg5Var, obj, z);
        }
        if (obj instanceof xyc) {
            return add(cg5Var, ((xyc) obj).getNumber());
        }
        return obj instanceof Enum ? add(cg5Var, ((Enum) obj).ordinal()) : doEncode(this.d, cg5Var, obj, z);
    }

    public izc e(@kya cg5 cg5Var, int i2, boolean z) throws IOException {
        if (z && i2 == 0) {
            return this;
        }
        czc protobuf = getProtobuf(cg5Var);
        int i3 = a.a[protobuf.intEncoding().ordinal()];
        if (i3 == 1) {
            writeVarInt32(protobuf.tag() << 3);
            writeVarInt32(i2);
        } else if (i3 == 2) {
            writeVarInt32(protobuf.tag() << 3);
            writeVarInt32((i2 << 1) ^ (i2 >> 31));
        } else if (i3 == 3) {
            writeVarInt32((protobuf.tag() << 3) | 5);
            this.a.write(allocateBuffer(4).putInt(i2).array());
        }
        return this;
    }

    public izc f(@kya cg5 cg5Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return this;
        }
        czc protobuf = getProtobuf(cg5Var);
        int i2 = a.a[protobuf.intEncoding().ordinal()];
        if (i2 == 1) {
            writeVarInt32(protobuf.tag() << 3);
            writeVarInt64(j);
        } else if (i2 == 2) {
            writeVarInt32(protobuf.tag() << 3);
            writeVarInt64((j >> 63) ^ (j << 1));
        } else if (i2 == 3) {
            writeVarInt32((protobuf.tag() << 3) | 1);
            this.a.write(allocateBuffer(8).putLong(j).array());
        }
        return this;
    }

    public izc g(@kya cg5 cg5Var, boolean z, boolean z2) throws IOException {
        return e(cg5Var, z ? 1 : 0, z2);
    }

    public izc h(@l1b Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        z2b<?> z2bVar = this.b.get(obj.getClass());
        if (z2bVar != null) {
            z2bVar.encode(obj, this);
            return this;
        }
        throw new lt4("No encoder for " + obj.getClass());
    }

    @Override // defpackage.a3b
    @kya
    public a3b inline(@l1b Object obj) throws IOException {
        return h(obj);
    }

    @Override // defpackage.a3b
    @kya
    public a3b nested(@kya String str) throws IOException {
        return nested(cg5.of(str));
    }

    @Override // defpackage.a3b
    @kya
    public a3b nested(@kya cg5 cg5Var) throws IOException {
        throw new lt4("nested() is not implemented for protobuf encoding.");
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya String str, @l1b Object obj) throws IOException {
        return add(cg5.of(str), obj);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya String str, double d) throws IOException {
        return add(cg5.of(str), d);
    }

    private <T> izc doEncode(kah<T> kahVar, cg5 cg5Var, T t, boolean z) throws IOException {
        this.e.a(cg5Var, z);
        kahVar.encode(t, this.e);
        return this;
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya String str, int i2) throws IOException {
        return add(cg5.of(str), i2);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya String str, long j) throws IOException {
        return add(cg5.of(str), j);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya String str, boolean z) throws IOException {
        return add(cg5.of(str), z);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, @l1b Object obj) throws IOException {
        return d(cg5Var, obj, true);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, double d) throws IOException {
        return b(cg5Var, d, true);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, float f2) throws IOException {
        return c(cg5Var, f2, true);
    }

    @Override // defpackage.a3b
    @kya
    public izc add(@kya cg5 cg5Var, int i2) throws IOException {
        return e(cg5Var, i2, true);
    }

    @Override // defpackage.a3b
    @kya
    public izc add(@kya cg5 cg5Var, long j) throws IOException {
        return f(cg5Var, j, true);
    }

    @Override // defpackage.a3b
    @kya
    public izc add(@kya cg5 cg5Var, boolean z) throws IOException {
        return g(cg5Var, z, true);
    }
}
