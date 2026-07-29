package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class prc {

    @p9f({"SMAP\nPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preferences.kt\nandroidx/datastore/preferences/core/PreferencesKt$edit$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,361:1\n1#2:362\n*E\n"})
    @si3(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", i = {}, l = {358}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<jrc, uy2<? super jrc>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<spa, uy2<? super u1h>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super spa, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza jrc jrcVar, @k1b uy2<? super jrc> uy2Var) {
            return ((a) create(jrcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                spa spaVar = (spa) this.b;
                opd.throwOnFailure(obj);
                return spaVar;
            }
            opd.throwOnFailure(obj);
            spa mutablePreferences = ((jrc) this.b).toMutablePreferences();
            wm6<spa, uy2<? super u1h>, Object> wm6Var = this.c;
            this.b = mutablePreferences;
            this.a = 1;
            return wm6Var.invoke(mutablePreferences, this) == coroutine_suspended ? coroutine_suspended : mutablePreferences;
        }
    }

    @k1b
    public static final Object edit(@dza sg3<jrc> sg3Var, @dza wm6<? super spa, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super jrc> uy2Var) {
        return sg3Var.updateData(new a(wm6Var, null), uy2Var);
    }
}
