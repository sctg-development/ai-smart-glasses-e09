package defpackage;

import java.io.Closeable;
import java.io.FileNotFoundException;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nOkioStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioReadScope\n+ 2 Okio.kt\nokio/Okio__OkioKt\n+ 3 FileSystem.kt\nokio/FileSystem\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n66#2:231\n52#2,5:233\n60#2,10:239\n57#2,2:249\n71#2,2:251\n66#2:253\n52#2,5:255\n60#2,10:261\n57#2,2:271\n71#2,2:273\n67#3:232\n68#3:238\n67#3:254\n68#3:260\n1#4:275\n*S KotlinDebug\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioReadScope\n*L\n177#1:231\n177#1:233,5\n177#1:239,10\n177#1:249,2\n177#1:251,2\n187#1:253\n187#1:255,5\n187#1:261,10\n187#1:271,2\n187#1:273,2\n177#1:232\n177#1:238\n187#1:254\n187#1:260\n*E\n"})
public class gkb<T> implements v8d<T> {

    @dza
    public final FileSystem a;

    @dza
    public final Path b;

    @dza
    public final hkb<T> c;

    @dza
    public final ya0 d;

    @si3(c = "androidx.datastore.core.okio.OkioReadScope", f = "OkioStorage.kt", i = {0, 0, 1}, l = {180, uq9.q2}, m = "readData$suspendImpl", n = {"$this", "$this$use$iv$iv", "$this$use$iv$iv"}, s = {"L$0", "L$1", "L$0"})
    public static final class a<T> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ gkb<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gkb<T> gkbVar, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.d = gkbVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return gkb.e(this.d, this);
        }
    }

    public gkb(@dza FileSystem fileSystem, @dza Path path, @dza hkb<T> hkbVar) {
        t08.checkNotNullParameter(fileSystem, "fileSystem");
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(hkbVar, "serializer");
        this.a = fileSystem;
        this.b = path;
        this.c = hkbVar;
        this.d = new ya0(false);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0090 A[Catch: FileNotFoundException -> 0x008a, TryCatch #8 {FileNotFoundException -> 0x008a, blocks: (B:46:0x0090, B:47:0x0094, B:42:0x0086, B:39:0x0081), top: B:82:0x0081, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0094 A[Catch: FileNotFoundException -> 0x008a, TRY_LEAVE, TryCatch #8 {FileNotFoundException -> 0x008a, blocks: (B:46:0x0090, B:47:0x0094, B:42:0x0086, B:39:0x0081), top: B:82:0x0081, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static /* synthetic */ <T> Object e(gkb<T> gkbVar, uy2<? super T> uy2Var) throws Throwable {
        a aVar;
        gkb<T> gkbVar2;
        Closeable closeable;
        Throwable th;
        BufferedSource bufferedSourceBuffer;
        Throwable th2;
        Closeable closeable2;
        Object from;
        Throwable th3;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(gkbVar, uy2Var);
            }
        } else {
            aVar = new a(gkbVar, uy2Var);
        }
        Object obj = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        Throwable th4 = null;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gkbVar.a();
            try {
                BufferedSource bufferedSourceBuffer2 = Okio.buffer(gkbVar.a.source(gkbVar.b));
                try {
                    hkb<T> hkbVar = gkbVar.c;
                    aVar.a = gkbVar;
                    aVar.b = bufferedSourceBuffer2;
                    aVar.e = 1;
                    Object from2 = hkbVar.readFrom(bufferedSourceBuffer2, aVar);
                    if (from2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = bufferedSourceBuffer2;
                    obj = from2;
                    if (closeable != null) {
                        closeable.close();
                    }
                    th3 = null;
                    if (th3 == null) {
                        throw th3;
                    }
                    t08.checkNotNull(obj);
                    return obj;
                } catch (Throwable th5) {
                    gkbVar2 = gkbVar;
                    closeable = bufferedSourceBuffer2;
                    th = th5;
                    if (closeable != null) {
                        closeable.close();
                    }
                    th3 = th;
                    obj = null;
                }
            } catch (FileNotFoundException unused) {
                if (gkbVar.a.exists(gkbVar.b)) {
                    return gkbVar.c.getDefaultValue();
                }
                bufferedSourceBuffer = Okio.buffer(gkbVar.a.source(gkbVar.b));
                hkb<T> hkbVar2 = gkbVar.c;
                aVar.a = bufferedSourceBuffer;
                aVar.b = null;
                aVar.e = 2;
                from = hkbVar2.readFrom(bufferedSourceBuffer, aVar);
                if (from == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = from;
                closeable2 = bufferedSourceBuffer;
                if (closeable2 != null) {
                    closeable2.close();
                }
                if (th4 != null) {
                    throw th4;
                }
                t08.checkNotNull(obj);
                return obj;
            }
        } else {
            if (i2 == 1) {
                closeable = (Closeable) aVar.b;
                gkbVar2 = (gkb) aVar.a;
                try {
                    opd.throwOnFailure(obj);
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable th6) {
                            th3 = th6;
                        }
                    }
                    th3 = null;
                } catch (Throwable th7) {
                    th = th7;
                    if (closeable != null) {
                        try {
                            try {
                                closeable.close();
                            } catch (Throwable th8) {
                                rz4.addSuppressed(th, th8);
                            }
                        } catch (FileNotFoundException unused2) {
                            gkbVar = gkbVar2;
                            if (gkbVar.a.exists(gkbVar.b)) {
                                return gkbVar.c.getDefaultValue();
                            }
                            bufferedSourceBuffer = Okio.buffer(gkbVar.a.source(gkbVar.b));
                            try {
                                hkb<T> hkbVar3 = gkbVar.c;
                                aVar.a = bufferedSourceBuffer;
                                aVar.b = null;
                                aVar.e = 2;
                                from = hkbVar3.readFrom(bufferedSourceBuffer, aVar);
                                if (from == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = from;
                                closeable2 = bufferedSourceBuffer;
                                if (closeable2 != null) {
                                    closeable2.close();
                                }
                                if (th4 != null) {
                                    throw th4;
                                }
                                t08.checkNotNull(obj);
                                return obj;
                            } catch (Throwable th9) {
                                th2 = th9;
                                closeable2 = bufferedSourceBuffer;
                                if (closeable2 != null) {
                                    closeable2.close();
                                }
                                th4 = th2;
                                obj = null;
                            }
                        }
                    }
                    th3 = th;
                    obj = null;
                }
                if (th3 == null) {
                    throw th3;
                }
                t08.checkNotNull(obj);
                return obj;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable2 = (Closeable) aVar.a;
            try {
                opd.throwOnFailure(obj);
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (Throwable th10) {
                        th4 = th10;
                    }
                }
            } catch (Throwable th11) {
                th2 = th11;
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (Throwable th12) {
                        rz4.addSuppressed(th2, th12);
                    }
                }
                th4 = th2;
                obj = null;
            }
        }
        if (th4 != null) {
            throw th4;
        }
        t08.checkNotNull(obj);
        return obj;
    }

    public final void a() {
        if (this.d.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @dza
    public final FileSystem b() {
        return this.a;
    }

    @dza
    public final Path c() {
        return this.b;
    }

    @Override // defpackage.b32
    public void close() {
        this.d.set(true);
    }

    @dza
    public final hkb<T> d() {
        return this.c;
    }

    @Override // defpackage.v8d
    @k1b
    public Object readData(@dza uy2<? super T> uy2Var) {
        return e(this, uy2Var);
    }
}
