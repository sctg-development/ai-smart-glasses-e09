package defpackage;

import java.io.IOException;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nOkioStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioStorageConnection\n+ 2 Closeable.kt\nandroidx/datastore/core/CloseableKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n38#2,23:231\n38#2,23:262\n120#3,8:254\n129#3:285\n1#4:286\n*S KotlinDebug\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioStorageConnection\n*L\n112#1:231,23\n136#1:262,23\n129#1:254,8\n129#1:285\n*E\n"})
public final class kkb<T> implements yhf<T> {

    @dza
    public final FileSystem a;

    @dza
    public final Path b;

    @dza
    public final hkb<T> c;

    @dza
    public final sw7 d;

    @dza
    public final dm6<u1h> e;

    @dza
    public final ya0 f;

    @dza
    public final ira g;

    @si3(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", i = {0, 0, 0}, l = {113}, m = "readScope", n = {"this", "$this$use$iv", "lock"}, s = {"L$0", "L$1", "Z$0"})
    public static final class a<R> extends xy2 {
        public Object a;
        public Object b;
        public boolean c;
        public /* synthetic */ Object d;
        public final /* synthetic */ kkb<T> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kkb<T> kkbVar, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.e = kkbVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.readScope(null, this);
        }
    }

    @si3(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {236, 137}, m = "writeScope", n = {"this", "block", "parentDir", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "scratchPath", "$this$use$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public final /* synthetic */ kkb<T> f;
        public int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(kkb<T> kkbVar, uy2<? super b> uy2Var) {
            super(uy2Var);
            this.f = kkbVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return this.f.writeScope(null, this);
        }
    }

    public kkb(@dza FileSystem fileSystem, @dza Path path, @dza hkb<T> hkbVar, @dza sw7 sw7Var, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(fileSystem, "fileSystem");
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(hkbVar, "serializer");
        t08.checkNotNullParameter(sw7Var, "coordinator");
        t08.checkNotNullParameter(dm6Var, "onClose");
        this.a = fileSystem;
        this.b = path;
        this.c = hkbVar;
        this.d = sw7Var;
        this.e = dm6Var;
        this.f = new ya0(false);
        this.g = ora.Mutex$default(false, 1, null);
    }

    private final void checkNotClosed() {
        if (this.f.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    @Override // defpackage.b32
    public void close() {
        this.f.set(true);
        this.e.invoke();
    }

    @Override // defpackage.yhf
    @dza
    public sw7 getCoordinator() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x007e, blocks: (B:31:0x007d, B:40:0x008e, B:39:0x008b, B:36:0x0086), top: B:54:0x0022, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [kkb] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kkb$a] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [kkb] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [kkb] */
    /* JADX WARN: Type inference failed for: r10v0, types: [an6, an6<? super v8d<T>, ? super java.lang.Boolean, ? super uy2<? super R>, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // defpackage.yhf
    @k1b
    public <R> Object readScope(@dza an6<? super v8d<T>, ? super Boolean, ? super uy2<? super R>, ? extends Object> an6Var, @dza uy2<? super R> uy2Var) throws Throwable {
        ?? aVar;
        b32 b32Var;
        Throwable th;
        ?? r0;
        ?? r10;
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
                aVar = (kkb) aVar.a;
                try {
                    opd.throwOnFailure(obj);
                    r0 = aVar;
                    r10 = an6Var;
                    try {
                        b32Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        ira.a.unlock$default(r0.g, null, 1, null);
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
            boolean zTryLock$default = ira.a.tryLock$default(this.g, null, 1, null);
            try {
                gkb gkbVar = new gkb(this.a, this.b, this.c);
                try {
                    Boolean boolBoxBoolean = fb1.boxBoolean(zTryLock$default);
                    aVar.a = this;
                    aVar.b = gkbVar;
                    aVar.c = zTryLock$default;
                    aVar.f = 1;
                    Object objInvoke = an6Var.invoke(gkbVar, boolBoxBoolean, aVar);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r0 = this;
                    b32Var = gkbVar;
                    obj = objInvoke;
                    r10 = zTryLock$default;
                    b32Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        ira.a.unlock$default(r0.g, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    aVar = this;
                    b32Var = gkbVar;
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
                    ira.a.unlock$default(aVar.g, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (an6Var != 0) {
                ira.a.unlock$default(aVar.g, null, 1, null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cf A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TryCatch #1 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ed, B:55:0x00fc, B:54:0x00f9), top: B:70:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7 A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_LEAVE, TryCatch #1 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ed, B:55:0x00fc, B:54:0x00f9), top: B:70:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ed, B:55:0x00fc, B:54:0x00f9), top: B:70:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [okio.FileSystem] */
    /* JADX WARN: Type inference failed for: r0v5, types: [okio.FileSystem] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [kkb] */
    /* JADX WARN: Type inference failed for: r10v19, types: [okio.FileSystem] */
    /* JADX WARN: Type inference failed for: r10v22, types: [okio.FileSystem] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [ira] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [okio.Path] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [okio.Path] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, okio.Path] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ira] */
    /* JADX WARN: Type inference failed for: r5v4, types: [okio.FileSystem] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [kkb] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, kkb] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.yhf
    @k1b
    public Object writeScope(@dza wm6<? super nzh<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) throws Throwable {
        b bVar;
        ?? r11;
        ?? r7;
        ?? Resolve;
        Path pathParent;
        mkb mkbVar;
        Throwable th;
        b32 b32Var;
        ?? r1;
        ?? r0;
        ?? r2;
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
        ?? r3 = bVar.m;
        try {
            try {
                try {
                    try {
                        try {
                            if (r3 == 0) {
                                opd.throwOnFailure(obj);
                                checkNotClosed();
                                pathParent = this.b.parent();
                                if (pathParent == null) {
                                    throw new IllegalStateException("must have a parent path");
                                }
                                this.a.createDirectories(pathParent, false);
                                ira iraVar = this.g;
                                bVar.a = this;
                                bVar.b = wm6Var;
                                bVar.c = pathParent;
                                bVar.d = iraVar;
                                bVar.m = 1;
                                if (iraVar.lock(null, bVar) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r7 = this;
                                r11 = iraVar;
                            } else {
                                if (r3 != 1) {
                                    if (r3 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    b32Var = (b32) bVar.d;
                                    Path path = (Path) bVar.c;
                                    ira iraVar2 = (ira) bVar.b;
                                    kkb kkbVar = (kkb) bVar.a;
                                    try {
                                        opd.throwOnFailure(obj);
                                        r0 = kkbVar;
                                        r1 = path;
                                        r2 = iraVar2;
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
                                        if (r0.a.exists(r1)) {
                                            r0.a.atomicMove(r1, r0.b);
                                        }
                                        u1h u1hVar2 = u1h.a;
                                        r2.unlock(null);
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
                                ira iraVar3 = (ira) bVar.d;
                                pathParent = (Path) bVar.c;
                                wm6<? super nzh<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var2 = (wm6) bVar.b;
                                kkb kkbVar2 = (kkb) bVar.a;
                                opd.throwOnFailure(obj);
                                r11 = iraVar3;
                                wm6Var = wm6Var2;
                                r7 = kkbVar2;
                            }
                            bVar.a = r7;
                            bVar.b = r11;
                            bVar.c = Resolve;
                            bVar.d = mkbVar;
                            bVar.m = 2;
                            if (wm6Var.invoke(mkbVar, bVar) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r1 = Resolve;
                            b32Var = mkbVar;
                            r0 = r7;
                            r2 = r11;
                            u1h u1hVar3 = u1h.a;
                            b32Var.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (r0.a.exists(r1)) {
                                r0.a.atomicMove(r1, r0.b);
                            }
                            u1h u1hVar4 = u1h.a;
                            r2.unlock(null);
                            return u1hVar4;
                        } catch (Throwable th5) {
                            th = th5;
                            b32Var = mkbVar;
                            b32Var.close();
                            throw th;
                        }
                        r7.a.delete(Resolve, false);
                        mkbVar = new mkb(r7.a, Resolve, r7.c);
                    } catch (IOException e) {
                        e = e;
                        if (r7.a.exists(Resolve)) {
                            try {
                                r7.a.delete(Resolve);
                            } catch (IOException unused) {
                            }
                        }
                        throw e;
                    }
                    Resolve = pathParent.resolve(r7.b.name() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    r11.unlock(null);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                r7 = bVar;
                r11 = r3;
                Resolve = coroutine_suspended;
            }
        } catch (Throwable th7) {
            th = th7;
            r11 = r3;
            r11.unlock(null);
            throw th;
        }
    }
}
