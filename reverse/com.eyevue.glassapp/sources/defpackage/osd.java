package defpackage;

import com.google.android.gms.actions.SearchIntents;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class osd implements erf, drf {
    public static final int H = 15;
    public static final int L = 10;
    public static final int N = 1;
    public static final int Q = 2;
    public static final int X = 3;
    public static final int Y = 4;
    public static final int Z = 5;
    public int C;

    @mkh
    public final int a;

    @k1b
    public volatile String b;

    @dza
    @cb8
    public final long[] c;

    @dza
    @cb8
    public final double[] d;

    @dza
    @cb8
    public final String[] e;

    @dza
    @cb8
    public final byte[][] f;

    @dza
    public final int[] m;

    @dza
    public static final b F = new b(null);

    @dza
    @cb8
    public static final TreeMap<Integer, osd> M = new TreeMap<>();

    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface a {
    }

    public static final class b {

        public static final class a implements drf {
            public final /* synthetic */ osd a;

            public a(osd osdVar) {
                this.a = osdVar;
            }

            @Override // defpackage.drf
            public void bindBlob(int i, @dza byte[] bArr) {
                t08.checkNotNullParameter(bArr, "value");
                this.a.bindBlob(i, bArr);
            }

            @Override // defpackage.drf
            public void bindDouble(int i, double d) {
                this.a.bindDouble(i, d);
            }

            @Override // defpackage.drf
            public void bindLong(int i, long j) {
                this.a.bindLong(i, j);
            }

            @Override // defpackage.drf
            public void bindNull(int i) {
                this.a.bindNull(i);
            }

            @Override // defpackage.drf
            public void bindString(int i, @dza String str) {
                t08.checkNotNullParameter(str, "value");
                this.a.bindString(i, str);
            }

            @Override // defpackage.drf
            public void clearBindings() {
                this.a.clearBindings();
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.a.close();
            }
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @mkh
        public static /* synthetic */ void getDESIRED_POOL_SIZE$annotations() {
        }

        @mkh
        public static /* synthetic */ void getPOOL_LIMIT$annotations() {
        }

        @mkh
        public static /* synthetic */ void getQueryPool$annotations() {
        }

        @lb8
        @dza
        public final osd acquire(@dza String str, int i) {
            t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
            TreeMap<Integer, osd> treeMap = osd.M;
            synchronized (treeMap) {
                Map.Entry<Integer, osd> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
                if (entryCeilingEntry == null) {
                    u1h u1hVar = u1h.a;
                    osd osdVar = new osd(i, null);
                    osdVar.init(str, i);
                    return osdVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                osd value = entryCeilingEntry.getValue();
                value.init(str, i);
                t08.checkNotNullExpressionValue(value, "sqliteQuery");
                return value;
            }
        }

        @lb8
        @dza
        public final osd copyFrom(@dza erf erfVar) {
            t08.checkNotNullParameter(erfVar, "supportSQLiteQuery");
            osd osdVarAcquire = acquire(erfVar.getSql(), erfVar.getArgCount());
            erfVar.bindTo(new a(osdVarAcquire));
            return osdVarAcquire;
        }

        public final void prunePoolLocked$room_runtime_release() {
            TreeMap<Integer, osd> treeMap = osd.M;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator<Integer> it = treeMap.descendingKeySet().iterator();
            t08.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i;
            }
        }

        private b() {
        }
    }

    public /* synthetic */ osd(int i, oo3 oo3Var) {
        this(i);
    }

    @lb8
    @dza
    public static final osd acquire(@dza String str, int i) {
        return F.acquire(str, i);
    }

    @lb8
    @dza
    public static final osd copyFrom(@dza erf erfVar) {
        return F.copyFrom(erfVar);
    }

    private static /* synthetic */ void getBindingTypes$annotations() {
    }

    @mkh
    public static /* synthetic */ void getBlobBindings$annotations() {
    }

    @mkh
    public static /* synthetic */ void getDoubleBindings$annotations() {
    }

    @mkh
    public static /* synthetic */ void getLongBindings$annotations() {
    }

    @mkh
    public static /* synthetic */ void getStringBindings$annotations() {
    }

    @Override // defpackage.drf
    public void bindBlob(int i, @dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "value");
        this.m[i] = 5;
        this.f[i] = bArr;
    }

    @Override // defpackage.drf
    public void bindDouble(int i, double d) {
        this.m[i] = 3;
        this.d[i] = d;
    }

    @Override // defpackage.drf
    public void bindLong(int i, long j) {
        this.m[i] = 2;
        this.c[i] = j;
    }

    @Override // defpackage.drf
    public void bindNull(int i) {
        this.m[i] = 1;
    }

    @Override // defpackage.drf
    public void bindString(int i, @dza String str) {
        t08.checkNotNullParameter(str, "value");
        this.m[i] = 4;
        this.e[i] = str;
    }

    @Override // defpackage.erf
    public void bindTo(@dza drf drfVar) {
        t08.checkNotNullParameter(drfVar, "statement");
        int argCount = getArgCount();
        if (1 > argCount) {
            return;
        }
        int i = 1;
        while (true) {
            int i2 = this.m[i];
            if (i2 == 1) {
                drfVar.bindNull(i);
            } else if (i2 == 2) {
                drfVar.bindLong(i, this.c[i]);
            } else if (i2 == 3) {
                drfVar.bindDouble(i, this.d[i]);
            } else if (i2 == 4) {
                String str = this.e[i];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                drfVar.bindString(i, str);
            } else if (i2 == 5) {
                byte[] bArr = this.f[i];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                drfVar.bindBlob(i, bArr);
            }
            if (i == argCount) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.drf
    public void clearBindings() {
        Arrays.fill(this.m, 1);
        Arrays.fill(this.e, (Object) null);
        Arrays.fill(this.f, (Object) null);
        this.b = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final void copyArgumentsFrom(@dza osd osdVar) {
        t08.checkNotNullParameter(osdVar, "other");
        int argCount = osdVar.getArgCount() + 1;
        System.arraycopy(osdVar.m, 0, this.m, 0, argCount);
        System.arraycopy(osdVar.c, 0, this.c, 0, argCount);
        System.arraycopy(osdVar.e, 0, this.e, 0, argCount);
        System.arraycopy(osdVar.f, 0, this.f, 0, argCount);
        System.arraycopy(osdVar.d, 0, this.d, 0, argCount);
    }

    @Override // defpackage.erf
    public int getArgCount() {
        return this.C;
    }

    public final int getCapacity() {
        return this.a;
    }

    @Override // defpackage.erf
    @dza
    public String getSql() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void init(@dza String str, int i) {
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
        this.b = str;
        this.C = i;
    }

    public final void release() {
        TreeMap<Integer, osd> treeMap = M;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.a), this);
            F.prunePoolLocked$room_runtime_release();
            u1h u1hVar = u1h.a;
        }
    }

    private osd(int i) {
        this.a = i;
        int i2 = i + 1;
        this.m = new int[i2];
        this.c = new long[i2];
        this.d = new double[i2];
        this.e = new String[i2];
        this.f = new byte[i2][];
    }
}
