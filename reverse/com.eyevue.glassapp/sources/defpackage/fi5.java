package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nFileStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileStorage.kt\nandroidx/datastore/core/FileReadScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
public class fi5<T> implements v8d<T> {

    @dza
    public final File a;

    @dza
    public final yie<T> b;

    @dza
    public final AtomicBoolean c;

    @si3(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", i = {0}, l = {cea.F, 178}, m = "readData$suspendImpl", n = {"$this"}, s = {"L$0"})
    public static final class a<T> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ fi5<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(fi5<T> fi5Var, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.d = fi5Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return fi5.d(this.d, this);
        }
    }

    public fi5(@dza File file, @dza yie<T> yieVar) {
        t08.checkNotNullParameter(file, "file");
        t08.checkNotNullParameter(yieVar, "serializer");
        this.a = file;
        this.b = yieVar;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [fi5] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v20 */
    public static /* synthetic */ <T> Object d(fi5<T> fi5Var, uy2<? super T> uy2Var) {
        a aVar;
        Throwable th;
        Closeable closeable;
        Closeable closeable2;
        Throwable th2;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(fi5Var, uy2Var);
            }
        } else {
            aVar = new a(fi5Var, uy2Var);
        }
        Object obj = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        ?? r2 = aVar.e;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    closeable2 = (Closeable) aVar.b;
                    r2 = (fi5) aVar.a;
                    try {
                        opd.throwOnFailure(obj);
                        g32.closeFinally(closeable2, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            g32.closeFinally(closeable2, th2);
                            throw th4;
                        }
                    }
                }
                if (r2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.a;
                try {
                    opd.throwOnFailure(obj);
                    g32.closeFinally(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        g32.closeFinally(closeable, th);
                        throw th6;
                    }
                }
            }
            opd.throwOnFailure(obj);
            fi5Var.a();
            try {
                FileInputStream fileInputStream = new FileInputStream(fi5Var.a);
                try {
                    yie<T> yieVar = fi5Var.b;
                    aVar.a = fi5Var;
                    aVar.b = fileInputStream;
                    aVar.e = 1;
                    Object from = yieVar.readFrom(fileInputStream, aVar);
                    if (from == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable2 = fileInputStream;
                    obj = from;
                    g32.closeFinally(closeable2, null);
                    return obj;
                } catch (Throwable th7) {
                    r2 = fi5Var;
                    closeable2 = fileInputStream;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!fi5Var.a.exists()) {
                    return fi5Var.b.getDefaultValue();
                }
                FileInputStream fileInputStream2 = new FileInputStream(fi5Var.a);
                try {
                    yie<T> yieVar2 = fi5Var.b;
                    aVar.a = fileInputStream2;
                    aVar.b = null;
                    aVar.e = 2;
                    Object from2 = yieVar2.readFrom(fileInputStream2, aVar);
                    if (from2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = from2;
                    closeable = fileInputStream2;
                    g32.closeFinally(closeable, null);
                    return obj;
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream2;
                    throw th;
                }
            }
        } catch (FileNotFoundException unused2) {
            fi5Var = (fi5<T>) r2;
        }
    }

    public final void a() {
        if (this.c.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @dza
    public final File b() {
        return this.a;
    }

    @dza
    public final yie<T> c() {
        return this.b;
    }

    @Override // defpackage.b32
    public void close() {
        this.c.set(true);
    }

    @Override // defpackage.v8d
    @k1b
    public Object readData(@dza uy2<? super T> uy2Var) {
        return d(this, uy2Var);
    }
}
