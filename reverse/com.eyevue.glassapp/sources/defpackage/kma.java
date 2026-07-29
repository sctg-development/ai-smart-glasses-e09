package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nMultiProcessCoordinator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiProcessCoordinator.android.kt\nandroidx/datastore/core/MultiProcessCoordinator\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 MutexUtils.kt\nandroidx/datastore/core/MutexUtilsKt\n*L\n1#1,205:1\n159#1,8:226\n159#1,8:234\n120#2,10:206\n32#3,10:216\n*S KotlinDebug\n*F\n+ 1 MultiProcessCoordinator.android.kt\nandroidx/datastore/core/MultiProcessCoordinator\n*L\n99#1:226,8\n106#1:234,8\n43#1:206,10\n60#1:216,10\n*E\n"})
public final class kma implements sw7 {

    @dza
    public static final a j = new a(null);

    @dza
    public static final String k = "Resource deadlock would occur";
    public static final long l = 10;
    public static final long m = 60000;

    @dza
    public final y03 a;

    @dza
    public final File b;

    @dza
    public final iu5<u1h> c;

    @dza
    public final String d;

    @dza
    public final String e;

    @dza
    public final String f;

    @dza
    public final ira g;

    @dza
    public final kk8 h;

    @dza
    public final kk8<rqe> i;

    public static final class a {

        /* JADX INFO: renamed from: kma$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.datastore.core.MultiProcessCoordinator$Companion", f = "MultiProcessCoordinator.android.kt", i = {0, 0}, l = {l17.r}, m = "getExclusiveFileLockWithRetryIfDeadlock", n = {"lockFileStream", "backoff"}, s = {"L$0", "J$0"})
        public static final class C0472a extends xy2 {
            public Object a;
            public long b;
            public /* synthetic */ Object c;
            public int e;

            public C0472a(uy2<? super C0472a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                this.c = obj;
                this.e |= Integer.MIN_VALUE;
                return a.this.getExclusiveFileLockWithRetryIfDeadlock(null, this);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't wrap try/catch for region: R(3:31|17|18) */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            r15 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            r2 = r15.getMessage();
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
        
            if (r2 == null) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
        
            r0.a = r14;
            r0.b = r5;
            r0.e = 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
        
            if (defpackage.qw3.delay(r5, r0) == r1) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
        
            throw r15;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007a -> B:27:0x007d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object getExclusiveFileLockWithRetryIfDeadlock(java.io.FileOutputStream r14, defpackage.uy2<? super java.nio.channels.FileLock> r15) throws java.io.IOException {
            /*
                r13 = this;
                boolean r0 = r15 instanceof kma.a.C0472a
                if (r0 == 0) goto L13
                r0 = r15
                kma$a$a r0 = (kma.a.C0472a) r0
                int r1 = r0.e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.e = r1
                goto L18
            L13:
                kma$a$a r0 = new kma$a$a
                r0.<init>(r15)
            L18:
                java.lang.Object r15 = r0.c
                java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r2 = r0.e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 != r4) goto L30
                long r5 = r0.b
                java.lang.Object r14 = r0.a
                java.io.FileOutputStream r14 = (java.io.FileOutputStream) r14
                defpackage.opd.throwOnFailure(r15)
                goto L7d
            L30:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L38:
                defpackage.opd.throwOnFailure(r15)
                long r5 = defpackage.kma.access$getINITIAL_WAIT_MILLIS$cp()
            L3f:
                long r7 = defpackage.kma.access$getMAX_WAIT_MILLIS$cp()
                int r15 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            */
            //  java.lang.String r2 = "lockFileStream.getChanne…LUE, /* shared= */ false)"
            /*
                if (r15 > 0) goto L81
                java.nio.channels.FileChannel r7 = r14.getChannel()     // Catch: java.io.IOException -> L5d
                r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r12 = 0
                r8 = 0
                java.nio.channels.FileLock r15 = r7.lock(r8, r10, r12)     // Catch: java.io.IOException -> L5d
                defpackage.t08.checkNotNullExpressionValue(r15, r2)     // Catch: java.io.IOException -> L5d
                return r15
            L5d:
                r15 = move-exception
                java.lang.String r2 = r15.getMessage()
                if (r2 == 0) goto L80
                java.lang.String r7 = defpackage.kma.access$getDEADLOCK_ERROR_MESSAGE$cp()
                r8 = 0
                r9 = 0
                boolean r2 = defpackage.zlf.contains$default(r2, r7, r8, r3, r9)
                if (r2 != r4) goto L80
                r0.a = r14
                r0.b = r5
                r0.e = r4
                java.lang.Object r15 = defpackage.qw3.delay(r5, r0)
                if (r15 != r1) goto L7d
                return r1
            L7d:
                long r7 = (long) r3
                long r5 = r5 * r7
                goto L3f
            L80:
                throw r15
            L81:
                java.nio.channels.FileChannel r7 = r14.getChannel()
                r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r12 = 0
                r8 = 0
                java.nio.channels.FileLock r14 = r7.lock(r8, r10, r12)
                defpackage.t08.checkNotNullExpressionValue(r14, r2)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: kma.a.getExclusiveFileLockWithRetryIfDeadlock(java.io.FileOutputStream, uy2):java.lang.Object");
        }

        private a() {
        }
    }

    @p9f({"SMAP\nMultiProcessCoordinator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiProcessCoordinator.android.kt\nandroidx/datastore/core/MultiProcessCoordinator$withLazyCounter$2\n+ 2 MultiProcessCoordinator.android.kt\nandroidx/datastore/core/MultiProcessCoordinator\n*L\n1#1,205:1\n99#2:206\n*E\n"})
    @si3(c = "androidx.datastore.core.MultiProcessCoordinator$getVersion$$inlined$withLazyCounter$1", f = "MultiProcessCoordinator.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super Integer>, Object> {
        public int a;

        public b(uy2 uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return kma.this.new b(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super Integer> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxInt(kma.this.getSharedCounter().getValue());
        }
    }

    @p9f({"SMAP\nMultiProcessCoordinator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiProcessCoordinator.android.kt\nandroidx/datastore/core/MultiProcessCoordinator$withLazyCounter$2\n+ 2 MultiProcessCoordinator.android.kt\nandroidx/datastore/core/MultiProcessCoordinator\n*L\n1#1,205:1\n106#2:206\n*E\n"})
    @si3(c = "androidx.datastore.core.MultiProcessCoordinator$incrementAndGetVersion$$inlined$withLazyCounter$1", f = "MultiProcessCoordinator.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super Integer>, Object> {
        public int a;

        public c(uy2 uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return kma.this.new c(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super Integer> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxInt(kma.this.getSharedCounter().incrementAndGetValue());
        }
    }

    public static final class d extends ah8 implements dm6<rqe> {

        public static final class a extends ah8 implements dm6<File> {
            public final /* synthetic */ kma a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(kma kmaVar) {
                super(0);
                this.a = kmaVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final File invoke() throws IOException {
                kma kmaVar = this.a;
                File fileFileWithSuffix = kmaVar.fileWithSuffix(kmaVar.e);
                this.a.createIfNotExists(fileFileWithSuffix);
                return fileFileWithSuffix;
            }
        }

        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final rqe invoke() {
            rqe.a aVar = rqe.b;
            aVar.loadLib();
            return aVar.create$datastore_core_release(new a(kma.this));
        }
    }

    @si3(c = "androidx.datastore.core.MultiProcessCoordinator", f = "MultiProcessCoordinator.android.kt", i = {0, 0, 0, 1, 1, 2, 2}, l = {211, 47, 48}, m = "lock", n = {"this", "block", "$this$withLock_u24default$iv", "block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "lock"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$2"})
    public static final class e<T> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public e(uy2<? super e> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return kma.this.lock(null, this);
        }
    }

    public static final class f extends ah8 implements dm6<File> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final File invoke() throws IOException {
            kma kmaVar = kma.this;
            File fileFileWithSuffix = kmaVar.fileWithSuffix(kmaVar.d);
            kma.this.createIfNotExists(fileFileWithSuffix);
            return fileFileWithSuffix;
        }
    }

    @si3(c = "androidx.datastore.core.MultiProcessCoordinator", f = "MultiProcessCoordinator.android.kt", i = {0, 0, 1, 1, 1}, l = {62, 87}, m = "tryLock", n = {"$this$withTryLock_u24default$iv", "locked$iv", "$this$withTryLock_u24default$iv", "lock", "locked$iv"}, s = {"L$0", "Z$0", "L$0", "L$2", "Z$0"})
    public static final class g<T> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public boolean d;
        public /* synthetic */ Object e;
        public int m;

        public g(uy2<? super g> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return kma.this.tryLock(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nMultiProcessCoordinator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiProcessCoordinator.android.kt\nandroidx/datastore/core/MultiProcessCoordinator$withLazyCounter$2\n*L\n1#1,205:1\n*E\n"})
    @si3(c = "androidx.datastore.core.MultiProcessCoordinator$withLazyCounter$2", f = "MultiProcessCoordinator.android.kt", i = {}, l = {uq9.t1}, m = "invokeSuspend", n = {}, s = {})
    public static final class h<T> extends yrf implements wm6<r13, uy2<? super T>, Object> {
        public int a;
        public final /* synthetic */ wm6<rqe, uy2<? super T>, Object> b;
        public final /* synthetic */ kma c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(wm6<? super rqe, ? super uy2<? super T>, ? extends Object> wm6Var, kma kmaVar, uy2<? super h> uy2Var) {
            super(2, uy2Var);
            this.b = wm6Var;
            this.c = kmaVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new h(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super T> uy2Var) {
            return ((h) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                wm6<rqe, uy2<? super T>, Object> wm6Var = this.b;
                rqe sharedCounter = this.c.getSharedCounter();
                this.a = 1;
                obj = wm6Var.invoke(sharedCounter, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }

        @k1b
        public final Object invokeSuspend$$forInline(@dza Object obj) {
            return this.b.invoke(this.c.getSharedCounter(), this);
        }
    }

    public kma(@dza y03 y03Var, @dza File file) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(file, "file");
        this.a = y03Var;
        this.b = file;
        this.c = ana.c.observe(file);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = ora.Mutex$default(false, 1, null);
        this.h = mm8.lazy(new f());
        this.i = mm8.lazy(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createIfNotExists(File file) throws IOException {
        createParentDirectories(file);
        if (file.exists()) {
            return;
        }
        file.createNewFile();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final File fileWithSuffix(String str) {
        return new File(this.b.getAbsolutePath() + str);
    }

    private final File getLockFile() {
        return (File) this.h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final rqe getSharedCounter() {
        return this.i.getValue();
    }

    private final <T> Object withLazyCounter(wm6<? super rqe, ? super uy2<? super T>, ? extends Object> wm6Var, uy2<? super T> uy2Var) {
        if (this.i.isInitialized()) {
            return wm6Var.invoke(getSharedCounter(), uy2Var);
        }
        y03 y03Var = this.a;
        h hVar = new h(wm6Var, this, null);
        wp7.mark(0);
        Object objWithContext = mf1.withContext(y03Var, hVar, uy2Var);
        wp7.mark(1);
        return objWithContext;
    }

    @dza
    public final File a() {
        return this.b;
    }

    @Override // defpackage.sw7
    @dza
    public iu5<u1h> getUpdateNotifications() {
        return this.c;
    }

    @Override // defpackage.sw7
    @k1b
    public Object getVersion(@dza uy2<? super Integer> uy2Var) {
        return this.i.isInitialized() ? fb1.boxInt(getSharedCounter().getValue()) : mf1.withContext(this.a, new b(null), uy2Var);
    }

    @Override // defpackage.sw7
    @k1b
    public Object incrementAndGetVersion(@dza uy2<? super Integer> uy2Var) {
        return this.i.isInitialized() ? fb1.boxInt(getSharedCounter().incrementAndGetValue()) : mf1.withContext(this.a, new c(null), uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00bf, blocks: (B:42:0x00bb, B:56:0x00d9, B:57:0x00dc), top: B:78:0x0024, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #7 {all -> 0x00bf, blocks: (B:42:0x00bb, B:56:0x00d9, B:57:0x00dc), top: B:78:0x0024, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [ira] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [ira] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [ira] */
    @Override // defpackage.sw7
    @k1b
    public <T> Object lock(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var) throws Throwable {
        e eVar;
        kma kmaVar;
        FileOutputStream fileOutputStream;
        Throwable th;
        gm6<? super uy2<? super T>, ? extends Object> gm6Var2;
        Closeable closeable;
        ?? r2;
        ?? r10;
        FileLock fileLock;
        FileLock fileLock2;
        Object objInvoke;
        Closeable closeable2;
        ?? r11;
        ?? r0;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i = eVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.f = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(uy2Var);
            }
        } else {
            eVar = new e(uy2Var);
        }
        ?? r12 = eVar.d;
        ?? coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = eVar.f;
        try {
            try {
                try {
                    if (i2 == 0) {
                        opd.throwOnFailure(r12);
                        ira iraVar = this.g;
                        eVar.a = this;
                        eVar.b = gm6Var;
                        eVar.c = iraVar;
                        eVar.f = 1;
                        if (iraVar.lock(null, eVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        kmaVar = this;
                        r12 = iraVar;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                fileLock = (FileLock) eVar.c;
                                closeable2 = (Closeable) eVar.b;
                                ira iraVar2 = (ira) eVar.a;
                                try {
                                    opd.throwOnFailure(r12);
                                    r0 = iraVar2;
                                    r11 = r12;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    try {
                                        g32.closeFinally(closeable2, null);
                                        r0.unlock(null);
                                        return r11;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r12 = r0;
                                        r12.unlock(null);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    throw th;
                                }
                            }
                            closeable = (Closeable) eVar.c;
                            r2 = (ira) eVar.b;
                            gm6Var2 = (gm6) eVar.a;
                            try {
                                opd.throwOnFailure(r12);
                                r2 = r2;
                                r10 = r12;
                                fileLock2 = (FileLock) r10;
                                try {
                                    eVar.a = r2;
                                    eVar.b = closeable;
                                    eVar.c = fileLock2;
                                    eVar.f = 3;
                                    objInvoke = gm6Var2.invoke(eVar);
                                    if (objInvoke == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    closeable2 = closeable;
                                    fileLock = fileLock2;
                                    r11 = objInvoke;
                                    r0 = r2;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    g32.closeFinally(closeable2, null);
                                    r0.unlock(null);
                                    return r11;
                                } catch (Throwable th4) {
                                    fileLock = fileLock2;
                                    th = th4;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileLock = null;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        }
                        ira iraVar3 = (ira) eVar.c;
                        gm6<? super uy2<? super T>, ? extends Object> gm6Var3 = (gm6) eVar.b;
                        kmaVar = (kma) eVar.a;
                        opd.throwOnFailure(r12);
                        r12 = iraVar3;
                        gm6Var = gm6Var3;
                    }
                    a aVar = j;
                    eVar.a = gm6Var;
                    eVar.b = r12;
                    eVar.c = fileOutputStream;
                    eVar.f = 2;
                    Object exclusiveFileLockWithRetryIfDeadlock = aVar.getExclusiveFileLockWithRetryIfDeadlock(fileOutputStream, eVar);
                    if (exclusiveFileLockWithRetryIfDeadlock == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    gm6Var2 = gm6Var;
                    closeable = fileOutputStream;
                    r2 = r12;
                    r10 = exclusiveFileLockWithRetryIfDeadlock;
                    fileLock2 = (FileLock) r10;
                    eVar.a = r2;
                    eVar.b = closeable;
                    eVar.c = fileLock2;
                    eVar.f = 3;
                    objInvoke = gm6Var2.invoke(eVar);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable2 = closeable;
                    fileLock = fileLock2;
                    r11 = objInvoke;
                    r0 = r2;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    g32.closeFinally(closeable2, null);
                    r0.unlock(null);
                    return r11;
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
                fileOutputStream = new FileOutputStream(kmaVar.getLockFile());
            } catch (Throwable th7) {
                th = th7;
                r12.unlock(null);
                throw th;
            }
        } catch (Throwable th8) {
            r12 = eVar;
            try {
                throw th8;
            } catch (Throwable th9) {
                g32.closeFinally(coroutine_suspended, th8);
                throw th9;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5 A[Catch: all -> 0x00e9, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00e9, blocks: (B:59:0x00e5, B:71:0x00fe, B:72:0x0101), top: B:89:0x0029, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe A[Catch: all -> 0x00e9, TRY_ENTER, TryCatch #6 {all -> 0x00e9, blocks: (B:59:0x00e5, B:71:0x00fe, B:72:0x0101), top: B:89:0x0029, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [wm6] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kma$g] */
    /* JADX WARN: Type inference failed for: r3v3, types: [ira] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, java.io.Closeable] */
    @Override // defpackage.sw7
    @k1b
    public <T> Object tryLock(@dza wm6<? super Boolean, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) throws Throwable {
        ?? gVar;
        String message;
        FileLock fileLockTryLock;
        FileLock fileLock;
        ira iraVar;
        boolean z;
        Closeable closeable;
        ira iraVar2;
        boolean z2;
        ?? r2 = wm6Var;
        if (uy2Var instanceof g) {
            g gVar2 = (g) uy2Var;
            int i = gVar2.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar2.m = i - Integer.MIN_VALUE;
                gVar = gVar2;
            } else {
                gVar = new g(uy2Var);
            }
        } else {
            gVar = new g(uy2Var);
        }
        Object objInvoke = gVar.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        ?? r5 = gVar.m;
        try {
            try {
                if (r5 != 0) {
                    if (r5 == 1) {
                        z2 = gVar.d;
                        iraVar2 = (ira) gVar.a;
                        opd.throwOnFailure(objInvoke);
                        if (z2) {
                            iraVar2.unlock(null);
                        }
                        return objInvoke;
                    }
                    if (r5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = gVar.d;
                    fileLock = (FileLock) gVar.c;
                    closeable = (Closeable) gVar.b;
                    iraVar = (ira) gVar.a;
                    try {
                        opd.throwOnFailure(objInvoke);
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        g32.closeFinally(closeable, null);
                        if (z) {
                            iraVar.unlock(null);
                        }
                        return objInvoke;
                    } catch (Throwable th) {
                        th = th;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        throw th;
                    }
                }
                opd.throwOnFailure(objInvoke);
                ira iraVar3 = this.g;
                boolean zTryLock = iraVar3.tryLock(null);
                try {
                    if (!zTryLock) {
                        Boolean boolBoxBoolean = fb1.boxBoolean(false);
                        gVar.a = iraVar3;
                        gVar.d = zTryLock;
                        gVar.m = 1;
                        objInvoke = r2.invoke(boolBoxBoolean, gVar);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iraVar2 = iraVar3;
                        z2 = zTryLock;
                        if (z2) {
                            iraVar2.unlock(null);
                        }
                        return objInvoke;
                    }
                    FileInputStream fileInputStream = new FileInputStream(getLockFile());
                    try {
                        try {
                            fileLockTryLock = fileInputStream.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                        } catch (IOException e2) {
                            String message2 = e2.getMessage();
                            if ((message2 == null || !ulf.startsWith$default(message2, this.f, false, 2, null)) && ((message = e2.getMessage()) == null || !ulf.startsWith$default(message, k, false, 2, null))) {
                                throw e2;
                            }
                            fileLockTryLock = null;
                        }
                        try {
                            Boolean boolBoxBoolean2 = fb1.boxBoolean(fileLockTryLock != null);
                            gVar.a = iraVar3;
                            gVar.b = fileInputStream;
                            gVar.c = fileLockTryLock;
                            gVar.d = zTryLock;
                            gVar.m = 2;
                            objInvoke = r2.invoke(boolBoxBoolean2, gVar);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            iraVar = iraVar3;
                            z = zTryLock;
                            closeable = fileInputStream;
                            fileLock = fileLockTryLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            g32.closeFinally(closeable, null);
                            if (z) {
                                iraVar.unlock(null);
                            }
                            return objInvoke;
                        } catch (Throwable th2) {
                            th = th2;
                            fileLock = fileLockTryLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileLock = null;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    gVar = iraVar3;
                    r2 = zTryLock;
                    if (r2 != 0) {
                        gVar.unlock(null);
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    g32.closeFinally(r5, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            if (r2 != 0) {
                gVar.unlock(null);
            }
            throw th;
        }
    }
}
