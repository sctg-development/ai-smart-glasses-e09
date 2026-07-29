package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nFileStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileStorage.kt\nandroidx/datastore/core/FileStorageConnection\n+ 2 Closeable.kt\nandroidx/datastore/core/CloseableKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n38#2,23:209\n38#2,23:240\n120#3,8:232\n129#3:263\n1#4:264\n*S KotlinDebug\n*F\n+ 1 FileStorage.kt\nandroidx/datastore/core/FileStorageConnection\n*L\n100#1:209,23\n117#1:240,23\n114#1:232,8\n114#1:263\n*E\n"})
public final class ki5<T> implements yhf<T> {

    @dza
    public final File a;

    @dza
    public final yie<T> b;

    @dza
    public final sw7 c;

    @dza
    public final dm6<u1h> d;

    @dza
    public final AtomicBoolean e;

    @dza
    public final ira f;

    @si3(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", i = {0, 0, 0}, l = {101}, m = "readScope", n = {"this", "$this$use$iv", "lock"}, s = {"L$0", "L$1", "Z$0"})
    public static final class a<R> extends xy2 {
        public Object a;
        public Object b;
        public boolean c;
        public /* synthetic */ Object d;
        public final /* synthetic */ ki5<T> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ki5<T> ki5Var, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.e = ki5Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.readScope(null, this);
        }
    }

    @si3(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {214, 118}, m = "writeScope", n = {"this", "block", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "scratchFile", "$this$use$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public final /* synthetic */ ki5<T> f;
        public int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ki5<T> ki5Var, uy2<? super b> uy2Var) {
            super(uy2Var);
            this.f = ki5Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return this.f.writeScope(null, this);
        }
    }

    public ki5(@dza File file, @dza yie<T> yieVar, @dza sw7 sw7Var, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(file, "file");
        t08.checkNotNullParameter(yieVar, "serializer");
        t08.checkNotNullParameter(sw7Var, "coordinator");
        t08.checkNotNullParameter(dm6Var, "onClose");
        this.a = file;
        this.b = yieVar;
        this.c = sw7Var;
        this.d = dm6Var;
        this.e = new AtomicBoolean(false);
        this.f = ora.Mutex$default(false, 1, null);
    }

    private final void checkNotClosed() {
        if (this.e.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    private final void createParentDirectories(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    @Override // defpackage.b32
    public void close() {
        this.e.set(true);
        this.d.invoke();
    }

    @Override // defpackage.yhf
    @dza
    public sw7 getCoordinator() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:31:0x007b, B:40:0x008c, B:39:0x0089, B:36:0x0084), top: B:52:0x0022, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [ki5] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, ki5$a] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [ki5] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ki5] */
    /* JADX WARN: Type inference failed for: r9v0, types: [an6, an6<? super v8d<T>, ? super java.lang.Boolean, ? super uy2<? super R>, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // defpackage.yhf
    @k1b
    public <R> Object readScope(@dza an6<? super v8d<T>, ? super Boolean, ? super uy2<? super R>, ? extends Object> an6Var, @dza uy2<? super R> uy2Var) throws Throwable {
        ?? aVar;
        b32 b32Var;
        Throwable th;
        ?? r0;
        ?? r9;
        if (uy2Var instanceof a) {
            a aVar2 = (a) uy2Var;
            int i = aVar2.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar2.f = i - Integer.MIN_VALUE;
                aVar = aVar2;
            } else {
                aVar = new a(this, uy2Var);
            }
        } else {
            aVar = new a(this, uy2Var);
        }
        Object obj = aVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.f;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                an6Var = (an6<? super v8d<T>, ? super Boolean, ? super uy2<? super R>, ? extends Object>) aVar.c;
                b32Var = (b32) aVar.b;
                aVar = (ki5) aVar.a;
                try {
                    opd.throwOnFailure(obj);
                    r0 = aVar;
                    r9 = an6Var;
                    try {
                        b32Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        ira.a.unlock$default(r0.f, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        b32Var.close();
                    } catch (Throwable th4) {
                        rz4.addSuppressed(th, th4);
                    }
                    throw th;
                }
            }
            opd.throwOnFailure(obj);
            checkNotClosed();
            boolean zTryLock$default = ira.a.tryLock$default(this.f, null, 1, null);
            try {
                fi5 fi5Var = new fi5(this.a, this.b);
                try {
                    Boolean boolBoxBoolean = fb1.boxBoolean(zTryLock$default);
                    aVar.a = this;
                    aVar.b = fi5Var;
                    aVar.c = zTryLock$default;
                    aVar.f = 1;
                    Object objInvoke = an6Var.invoke(fi5Var, boolBoxBoolean, aVar);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r0 = this;
                    b32Var = fi5Var;
                    obj = objInvoke;
                    r9 = zTryLock$default;
                    b32Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        ira.a.unlock$default(r0.f, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    aVar = this;
                    b32Var = fi5Var;
                    th = th5;
                    an6Var = zTryLock$default;
                    b32Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                aVar = this;
                th = th6;
                an6Var = zTryLock$default;
                if (an6Var != 0) {
                    ira.a.unlock$default(aVar.f, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (an6Var != 0) {
                ira.a.unlock$default(aVar.f, null, 1, null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #1 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fb, B:58:0x010a, B:60:0x0110, B:61:0x0113, B:56:0x0108, B:55:0x0105, B:24:0x007a, B:25:0x0096), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fb, B:58:0x010a, B:60:0x0110, B:61:0x0113, B:56:0x0108, B:55:0x0105, B:24:0x007a, B:25:0x0096), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, ira] */
    @Override // defpackage.yhf
    @k1b
    public Object writeScope(@dza wm6<? super nzh<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) throws IOException {
        b bVar;
        File file;
        ki5<T> ki5Var;
        ira iraVar;
        fj5 fj5Var;
        Throwable th;
        b32 b32Var;
        File file2;
        ki5<T> ki5Var2;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.m = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, uy2Var);
            }
        } else {
            bVar = new b(this, uy2Var);
        }
        Object obj = bVar.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        ?? r2 = bVar.m;
        try {
            try {
                try {
                    try {
                        if (r2 == 0) {
                            opd.throwOnFailure(obj);
                            checkNotClosed();
                            createParentDirectories(this.a);
                            ira iraVar2 = this.f;
                            bVar.a = this;
                            bVar.b = wm6Var;
                            bVar.c = iraVar2;
                            bVar.m = 1;
                            if (iraVar2.lock(null, bVar) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ki5Var = this;
                            iraVar = iraVar2;
                        } else {
                            if (r2 != 1) {
                                if (r2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                b32Var = (b32) bVar.d;
                                File file3 = (File) bVar.c;
                                iraVar = (ira) bVar.b;
                                ki5Var2 = (ki5) bVar.a;
                                try {
                                    opd.throwOnFailure(obj);
                                    file2 = file3;
                                    u1h u1hVar = u1h.a;
                                    try {
                                        b32Var.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists() && !ai5.atomicMoveTo(file2, ki5Var2.a)) {
                                        throw new IOException("Unable to rename " + file2 + " to " + ki5Var2.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                    u1h u1hVar2 = u1h.a;
                                    iraVar.unlock(null);
                                    return u1hVar2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        b32Var.close();
                                    } catch (Throwable th4) {
                                        rz4.addSuppressed(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            ira iraVar3 = (ira) bVar.c;
                            wm6<? super nzh<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var2 = (wm6) bVar.b;
                            ki5Var = (ki5) bVar.a;
                            opd.throwOnFailure(obj);
                            iraVar = iraVar3;
                            wm6Var = wm6Var2;
                        }
                        bVar.a = ki5Var;
                        bVar.b = iraVar;
                        bVar.c = file;
                        bVar.d = fj5Var;
                        bVar.m = 2;
                        if (wm6Var.invoke(fj5Var, bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        file2 = file;
                        ki5Var2 = ki5Var;
                        b32Var = fj5Var;
                        u1h u1hVar3 = u1h.a;
                        b32Var.close();
                        th = null;
                        if (th == null) {
                            throw th;
                        }
                        if (file2.exists()) {
                            throw new IOException("Unable to rename " + file2 + " to " + ki5Var2.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                        }
                        u1h u1hVar4 = u1h.a;
                        iraVar.unlock(null);
                        return u1hVar4;
                    } catch (Throwable th5) {
                        th = th5;
                        b32Var = fj5Var;
                        b32Var.close();
                        throw th;
                    }
                    fj5Var = new fj5(file, ki5Var.b);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(ki5Var.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                r2.unlock(null);
                throw th6;
            }
        } catch (IOException e2) {
            e = e2;
            file = coroutine_suspended;
        }
    }
}
