package defpackage;

import java.io.Closeable;
import okio.BufferedSink;
import okio.FileHandle;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nOkioStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioWriteScope\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,230:1\n66#2:231\n52#2,5:232\n66#2:237\n52#2,21:238\n60#2,10:259\n57#2,2:269\n71#2,2:271\n*S KotlinDebug\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioWriteScope\n*L\n214#1:231\n214#1:232,5\n215#1:237\n215#1:238,21\n214#1:259,10\n214#1:269,2\n214#1:271,2\n*E\n"})
public final class mkb<T> extends gkb<T> implements nzh<T> {

    @si3(c = "androidx.datastore.core.okio.OkioWriteScope", f = "OkioStorage.kt", i = {0, 0, 0}, l = {216}, m = "writeData", n = {"$this$use$iv", "handle", "$this$use$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ mkb<T> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mkb<T> mkbVar, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.e = mkbVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.writeData(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkb(@dza FileSystem fileSystem, @dza Path path, @dza hkb<T> hkbVar) {
        super(fileSystem, path, hkbVar);
        t08.checkNotNullParameter(fileSystem, "fileSystem");
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(hkbVar, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [mkb$a, uy2] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object, okio.FileHandle] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [okio.FileHandle] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [hkb] */
    @Override // defpackage.nzh
    @k1b
    public Object writeData(T t, @dza uy2<? super u1h> uy2Var) throws Throwable {
        ?? aVar;
        ?? OpenReadWrite;
        u1h u1hVar;
        Throwable th;
        Closeable closeable;
        ?? r1;
        Throwable th2;
        u1h u1hVar2;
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
        Throwable th3 = null;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                a();
                OpenReadWrite = b().openReadWrite(c());
                try {
                    BufferedSink bufferedSinkBuffer = Okio.buffer(FileHandle.sink$default(OpenReadWrite, 0L, 1, null));
                    try {
                        hkb<T> hkbVarD = d();
                        aVar.a = OpenReadWrite;
                        aVar.b = OpenReadWrite;
                        aVar.c = bufferedSinkBuffer;
                        aVar.f = 1;
                        if (hkbVarD.writeTo(t, bufferedSinkBuffer, aVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ?? r0 = OpenReadWrite;
                        r1 = r0;
                        closeable = bufferedSinkBuffer;
                        aVar = r0;
                    } catch (Throwable th4) {
                        aVar = OpenReadWrite;
                        th = th4;
                        closeable = bufferedSinkBuffer;
                        if (closeable != null) {
                            closeable.close();
                        }
                        th2 = th;
                        u1hVar2 = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (OpenReadWrite != 0) {
                        try {
                            OpenReadWrite.close();
                        } catch (Throwable th6) {
                            rz4.addSuppressed(th, th6);
                        }
                    }
                    th3 = th;
                    u1hVar = null;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.c;
                FileHandle fileHandle = (FileHandle) aVar.b;
                aVar = (Closeable) aVar.a;
                try {
                    opd.throwOnFailure(obj);
                    aVar = aVar;
                    r1 = fileHandle;
                } catch (Throwable th7) {
                    th = th7;
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable th8) {
                            rz4.addSuppressed(th, th8);
                        }
                    }
                    th2 = th;
                    u1hVar2 = null;
                }
            }
            r1.flush();
            u1hVar2 = u1h.a;
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th9) {
                    th2 = th9;
                }
            }
            th2 = null;
            if (th2 != null) {
                throw th2;
            }
            t08.checkNotNull(u1hVar2);
            u1hVar = u1h.a;
            if (aVar != 0) {
                try {
                    aVar.close();
                } catch (Throwable th10) {
                    th3 = th10;
                }
            }
            if (th3 != null) {
                throw th3;
            }
            t08.checkNotNull(u1hVar);
            return u1h.a;
        } catch (Throwable th11) {
            th = th11;
            OpenReadWrite = aVar;
        }
    }
}
