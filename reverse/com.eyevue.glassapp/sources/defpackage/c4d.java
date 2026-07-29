package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class c4d implements grf {

    @dza
    public final grf a;

    @dza
    public final String b;

    @dza
    public final Executor c;

    @dza
    public final lsd.g d;

    @dza
    public final List<Object> e;

    public c4d(@dza grf grfVar, @dza String str, @dza Executor executor, @dza lsd.g gVar) {
        t08.checkNotNullParameter(grfVar, "delegate");
        t08.checkNotNullParameter(str, "sqlStatement");
        t08.checkNotNullParameter(executor, "queryCallbackExecutor");
        t08.checkNotNullParameter(gVar, "queryCallback");
        this.a = grfVar;
        this.b = str;
        this.c = executor;
        this.d = gVar;
        this.e = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$0(c4d c4dVar) {
        t08.checkNotNullParameter(c4dVar, "this$0");
        c4dVar.d.onQuery(c4dVar.b, c4dVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeInsert$lambda$2(c4d c4dVar) {
        t08.checkNotNullParameter(c4dVar, "this$0");
        c4dVar.d.onQuery(c4dVar.b, c4dVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeUpdateDelete$lambda$1(c4d c4dVar) {
        t08.checkNotNullParameter(c4dVar, "this$0");
        c4dVar.d.onQuery(c4dVar.b, c4dVar.e);
    }

    private final void saveArgsToCache(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.e.size()) {
            int size = (i2 - this.e.size()) + 1;
            for (int i3 = 0; i3 < size; i3++) {
                this.e.add(null);
            }
        }
        this.e.set(i2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simpleQueryForLong$lambda$3(c4d c4dVar) {
        t08.checkNotNullParameter(c4dVar, "this$0");
        c4dVar.d.onQuery(c4dVar.b, c4dVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simpleQueryForString$lambda$4(c4d c4dVar) {
        t08.checkNotNullParameter(c4dVar, "this$0");
        c4dVar.d.onQuery(c4dVar.b, c4dVar.e);
    }

    @Override // defpackage.drf
    public void bindBlob(int i, @dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "value");
        saveArgsToCache(i, bArr);
        this.a.bindBlob(i, bArr);
    }

    @Override // defpackage.drf
    public void bindDouble(int i, double d) {
        saveArgsToCache(i, Double.valueOf(d));
        this.a.bindDouble(i, d);
    }

    @Override // defpackage.drf
    public void bindLong(int i, long j) {
        saveArgsToCache(i, Long.valueOf(j));
        this.a.bindLong(i, j);
    }

    @Override // defpackage.drf
    public void bindNull(int i) {
        Object[] array = this.e.toArray(new Object[0]);
        t08.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        saveArgsToCache(i, Arrays.copyOf(array, array.length));
        this.a.bindNull(i);
    }

    @Override // defpackage.drf
    public void bindString(int i, @dza String str) {
        t08.checkNotNullParameter(str, "value");
        saveArgsToCache(i, str);
        this.a.bindString(i, str);
    }

    @Override // defpackage.drf
    public void clearBindings() {
        this.e.clear();
        this.a.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.grf
    public void execute() {
        this.c.execute(new Runnable() { // from class: a4d
            @Override // java.lang.Runnable
            public final void run() {
                c4d.execute$lambda$0(this.a);
            }
        });
        this.a.execute();
    }

    @Override // defpackage.grf
    public long executeInsert() {
        this.c.execute(new Runnable() { // from class: y3d
            @Override // java.lang.Runnable
            public final void run() {
                c4d.executeInsert$lambda$2(this.a);
            }
        });
        return this.a.executeInsert();
    }

    @Override // defpackage.grf
    public int executeUpdateDelete() {
        this.c.execute(new Runnable() { // from class: b4d
            @Override // java.lang.Runnable
            public final void run() {
                c4d.executeUpdateDelete$lambda$1(this.a);
            }
        });
        return this.a.executeUpdateDelete();
    }

    @Override // defpackage.grf
    public long simpleQueryForLong() {
        this.c.execute(new Runnable() { // from class: x3d
            @Override // java.lang.Runnable
            public final void run() {
                c4d.simpleQueryForLong$lambda$3(this.a);
            }
        });
        return this.a.simpleQueryForLong();
    }

    @Override // defpackage.grf
    @k1b
    public String simpleQueryForString() {
        this.c.execute(new Runnable() { // from class: z3d
            @Override // java.lang.Runnable
            public final void run() {
                c4d.simpleQueryForString$lambda$4(this.a);
            }
        });
        return this.a.simpleQueryForString();
    }
}
