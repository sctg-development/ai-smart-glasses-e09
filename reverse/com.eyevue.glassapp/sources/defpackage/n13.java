package defpackage;

import androidx.lifecycle.q;
import java.time.Duration;

/* JADX INFO: loaded from: classes3.dex */
public final class n13 {
    public static final long a = 5000;

    @si3(c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super iq4>, Object> {
        public int a;
        public final /* synthetic */ x9a<T> b;
        public final /* synthetic */ q<T> c;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: n13$a$a, reason: collision with other inner class name */
        public static final class C0548a<T> extends ah8 implements gm6<T, u1h> {
            public final /* synthetic */ x9a<T> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0548a(x9a<T> x9aVar) {
                super(1);
                this.a = x9aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
                invoke2(obj);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t) {
                this.a.setValue(t);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(x9a<T> x9aVar, q<T> qVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = x9aVar;
            this.c = qVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super iq4> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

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
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            x9a<T> x9aVar = this.b;
            x9aVar.addSource(this.c, new b(new C0548a(x9aVar)));
            return new iq4(this.c, this.b);
        }
    }

    public static final class b implements xgb, wn6 {
        public final /* synthetic */ gm6 a;

        public b(gm6 gm6Var) {
            t08.checkNotNullParameter(gm6Var, "function");
            this.a = gm6Var;
        }

        public final boolean equals(@k1b Object obj) {
            if ((obj instanceof xgb) && (obj instanceof wn6)) {
                return t08.areEqual(getFunctionDelegate(), ((wn6) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // defpackage.wn6
        @dza
        public final km6<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // defpackage.xgb
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    @k1b
    public static final <T> Object addDisposableSource(@dza x9a<T> x9aVar, @dza q<T> qVar, @dza uy2<? super iq4> uy2Var) {
        return mf1.withContext(g84.getMain().getImmediate(), new a(x9aVar, qVar, null), uy2Var);
    }

    @gb8
    @dza
    public static final <T> q<T> liveData(@dza y03 y03Var, @dza wm6<? super ky8<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(wm6Var, "block");
        return liveData$default(y03Var, 0L, wm6Var, 2, (Object) null);
    }

    public static /* synthetic */ q liveData$default(y03 y03Var, long j, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return liveData(y03Var, j, wm6Var);
    }

    @gb8
    @dza
    public static final <T> q<T> liveData(@dza wm6<? super ky8<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        return liveData$default((y03) null, 0L, wm6Var, 3, (Object) null);
    }

    @gb8
    @smd(26)
    @dza
    public static final <T> q<T> liveData(@dza Duration duration, @dza wm6<? super ky8<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(duration, p02.g.b);
        t08.checkNotNullParameter(wm6Var, "block");
        return liveData$default(duration, (y03) null, wm6Var, 2, (Object) null);
    }

    public static /* synthetic */ q liveData$default(Duration duration, y03 y03Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            y03Var = tr4.a;
        }
        return liveData(duration, y03Var, wm6Var);
    }

    @gb8
    @dza
    public static final <T> q<T> liveData(@dza y03 y03Var, long j, @dza wm6<? super ky8<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(wm6Var, "block");
        return new m13(y03Var, j, wm6Var);
    }

    @gb8
    @smd(26)
    @dza
    public static final <T> q<T> liveData(@dza Duration duration, @dza y03 y03Var, @dza wm6<? super ky8<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(duration, p02.g.b);
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(wm6Var, "block");
        return new m13(y03Var, k00.a.toMillis(duration), wm6Var);
    }
}
