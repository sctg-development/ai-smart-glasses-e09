package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zhf {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    public static final class a<T> extends yrf implements an6<v8d<T>, Boolean, uy2<? super T>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public a(uy2<? super a> uy2Var) {
            super(3, uy2Var);
        }

        @k1b
        public final Object invoke(@dza v8d<T> v8dVar, boolean z, @k1b uy2<? super T> uy2Var) {
            a aVar = new a(uy2Var);
            aVar.b = v8dVar;
            return aVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                v8d v8dVar = (v8d) this.b;
                this.a = 1;
                obj = v8dVar.readData(this);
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

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Object obj2) {
            return invoke((v8d) obj, bool.booleanValue(), (uy2) obj2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.datastore.core.StorageConnectionKt$writeData$2", f = "StorageConnection.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<T> extends yrf implements wm6<nzh<T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ T c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(T t, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = t;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza nzh<T> nzhVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(nzhVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                nzh nzhVar = (nzh) this.b;
                T t = this.c;
                this.a = 1;
                if (nzhVar.writeData(t, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public static final <T> Object readData(@dza yhf<T> yhfVar, @dza uy2<? super T> uy2Var) {
        return yhfVar.readScope(new a(null), uy2Var);
    }

    @k1b
    public static final <T> Object writeData(@dza yhf<T> yhfVar, T t, @dza uy2<? super u1h> uy2Var) {
        Object objWriteScope = yhfVar.writeScope(new b(t, null), uy2Var);
        return objWriteScope == w08.getCOROUTINE_SUSPENDED() ? objWriteScope : u1h.a;
    }
}
