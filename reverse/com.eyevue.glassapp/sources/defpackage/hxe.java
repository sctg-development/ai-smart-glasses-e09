package defpackage;

import com.google.android.gms.actions.SearchIntents;

/* JADX INFO: loaded from: classes3.dex */
public final class hxe implements erf {

    @dza
    public static final a c = new a(null);

    @dza
    public final String a;

    @k1b
    public final Object[] b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @nrf({"SyntheticAccessor"})
        public final void bind(@dza drf drfVar, @k1b Object[] objArr) {
            t08.checkNotNullParameter(drfVar, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                bind(drfVar, i, obj);
            }
        }

        private a() {
        }

        private final void bind(drf drfVar, int i, Object obj) {
            if (obj == null) {
                drfVar.bindNull(i);
                return;
            }
            if (obj instanceof byte[]) {
                drfVar.bindBlob(i, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                drfVar.bindDouble(i, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                drfVar.bindDouble(i, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                drfVar.bindLong(i, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                drfVar.bindLong(i, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                drfVar.bindLong(i, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                drfVar.bindLong(i, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                drfVar.bindString(i, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                drfVar.bindLong(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }
    }

    public hxe(@dza String str, @k1b Object[] objArr) {
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
        this.a = str;
        this.b = objArr;
    }

    @lb8
    @nrf({"SyntheticAccessor"})
    public static final void bind(@dza drf drfVar, @k1b Object[] objArr) {
        c.bind(drfVar, objArr);
    }

    @Override // defpackage.erf
    public void bindTo(@dza drf drfVar) {
        t08.checkNotNullParameter(drfVar, "statement");
        c.bind(drfVar, this.b);
    }

    @Override // defpackage.erf
    public int getArgCount() {
        Object[] objArr = this.b;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    @Override // defpackage.erf
    @dza
    public String getSql() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hxe(@dza String str) {
        this(str, null);
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
    }
}
