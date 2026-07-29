package defpackage;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ja8 implements a3b, lah {
    public ja8 a = null;
    public boolean b = true;
    public final JsonWriter c;
    public final Map<Class<?>, z2b<?>> d;
    public final Map<Class<?>, kah<?>> e;
    public final z2b<Object> f;
    public final boolean g;

    public ja8(@kya Writer writer, @kya Map<Class<?>, z2b<?>> map, @kya Map<Class<?>, kah<?>> map2, z2b<Object> z2bVar, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = z2bVar;
        this.g = z;
    }

    private boolean cannotBeInline(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private ja8 internalAdd(@kya String str, @l1b Object obj) throws IOException, lt4 {
        maybeUnNest();
        this.c.name(str);
        if (obj != null) {
            return a(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    private ja8 internalAddIgnoreNullValues(@kya String str, @l1b Object obj) throws IOException, lt4 {
        if (obj == null) {
            return this;
        }
        maybeUnNest();
        this.c.name(str);
        return a(obj, false);
    }

    private void maybeUnNest() throws IOException {
        if (!this.b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        ja8 ja8Var = this.a;
        if (ja8Var != null) {
            ja8Var.maybeUnNest();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    @kya
    public ja8 a(@l1b Object obj, boolean z) throws IOException {
        if (z && cannotBeInline(obj)) {
            throw new lt4(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        int i = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    a(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        add((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new lt4(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            z2b<?> z2bVar = this.d.get(obj.getClass());
            if (z2bVar != null) {
                return c(z2bVar, obj, z);
            }
            kah<?> kahVar = this.e.get(obj.getClass());
            if (kahVar != null) {
                kahVar.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return c(this.f, obj, z);
            }
            if (obj instanceof g2b) {
                add(((g2b) obj).getNumber());
            } else {
                add(((Enum) obj).name());
            }
            return this;
        }
        if (obj instanceof byte[]) {
            return add((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.c.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                add(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                a(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                a(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    public void b() throws IOException {
        maybeUnNest();
        this.c.flush();
    }

    public ja8 c(z2b<Object> z2bVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        z2bVar.encode(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    @Override // defpackage.a3b
    @kya
    public a3b inline(@l1b Object obj) throws IOException {
        return a(obj, true);
    }

    @Override // defpackage.a3b
    @kya
    public a3b nested(@kya String str) throws IOException {
        maybeUnNest();
        this.a = new ja8(this);
        this.c.name(str);
        this.c.beginObject();
        return this.a;
    }

    @Override // defpackage.a3b
    @kya
    public a3b nested(@kya cg5 cg5Var) throws IOException {
        return nested(cg5Var.getName());
    }

    private ja8(ja8 ja8Var) {
        this.c = ja8Var.c;
        this.d = ja8Var.d;
        this.e = ja8Var.e;
        this.f = ja8Var.f;
        this.g = ja8Var.g;
    }

    @Override // defpackage.a3b
    @kya
    public ja8 add(@kya String str, @l1b Object obj) throws IOException {
        if (this.g) {
            return internalAddIgnoreNullValues(str, obj);
        }
        return internalAdd(str, obj);
    }

    @Override // defpackage.a3b
    @kya
    public ja8 add(@kya String str, double d) throws IOException {
        maybeUnNest();
        this.c.name(str);
        return add(d);
    }

    @Override // defpackage.a3b
    @kya
    public ja8 add(@kya String str, int i) throws IOException {
        maybeUnNest();
        this.c.name(str);
        return add(i);
    }

    @Override // defpackage.a3b
    @kya
    public ja8 add(@kya String str, long j) throws IOException {
        maybeUnNest();
        this.c.name(str);
        return add(j);
    }

    @Override // defpackage.a3b
    @kya
    public ja8 add(@kya String str, boolean z) throws IOException {
        maybeUnNest();
        this.c.name(str);
        return add(z);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, @l1b Object obj) throws IOException {
        return add(cg5Var.getName(), obj);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, float f) throws IOException {
        return add(cg5Var.getName(), f);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, double d) throws IOException {
        return add(cg5Var.getName(), d);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, int i) throws IOException {
        return add(cg5Var.getName(), i);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, long j) throws IOException {
        return add(cg5Var.getName(), j);
    }

    @Override // defpackage.a3b
    @kya
    public a3b add(@kya cg5 cg5Var, boolean z) throws IOException {
        return add(cg5Var.getName(), z);
    }

    @Override // defpackage.lah
    @kya
    public ja8 add(@l1b String str) throws IOException {
        maybeUnNest();
        this.c.value(str);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public ja8 add(float f) throws IOException {
        maybeUnNest();
        this.c.value(f);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public ja8 add(double d) throws IOException {
        maybeUnNest();
        this.c.value(d);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public ja8 add(int i) throws IOException {
        maybeUnNest();
        this.c.value(i);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public ja8 add(long j) throws IOException {
        maybeUnNest();
        this.c.value(j);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public ja8 add(boolean z) throws IOException {
        maybeUnNest();
        this.c.value(z);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public ja8 add(@l1b byte[] bArr) throws IOException {
        maybeUnNest();
        if (bArr == null) {
            this.c.nullValue();
        } else {
            this.c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }
}
