package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class fj5<T> extends fi5<T> implements nzh<T> {

    @si3(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", i = {0}, l = {201}, m = "writeData", n = {"stream"}, s = {"L$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ fj5<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(fj5<T> fj5Var, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.d = fj5Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.writeData(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj5(@dza File file, @dza yie<T> yieVar) {
        super(file, yieVar);
        t08.checkNotNullParameter(file, "file");
        t08.checkNotNullParameter(yieVar, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nzh
    @k1b
    public Object writeData(T t, @dza uy2<? super u1h> uy2Var) {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, uy2Var);
            }
        } else {
            aVar = new a(this, uy2Var);
        }
        Object obj = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            a();
            FileOutputStream fileOutputStream2 = new FileOutputStream(b());
            try {
                yie<T> yieVarC = c();
                k0h k0hVar = new k0h(fileOutputStream2);
                aVar.a = fileOutputStream2;
                aVar.b = fileOutputStream2;
                aVar.e = 1;
                if (yieVarC.writeTo(t, k0hVar, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th) {
                th = th;
                closeable = fileOutputStream2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.b;
            closeable = (Closeable) aVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    g32.closeFinally(closeable, th);
                    throw th3;
                }
            }
        }
        fileOutputStream.getFD().sync();
        u1h u1hVar = u1h.a;
        g32.closeFinally(closeable, null);
        return u1hVar;
    }
}
