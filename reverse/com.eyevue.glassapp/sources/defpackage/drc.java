package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class drc implements sg3<jrc> {

    @dza
    public final sg3<jrc> a;

    @si3(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<jrc, uy2<? super jrc>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<jrc, uy2<? super jrc>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super jrc, ? super uy2<? super jrc>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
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
            if (i == 0) {
                opd.throwOnFailure(obj);
                jrc jrcVar = (jrc) this.b;
                wm6<jrc, uy2<? super jrc>, Object> wm6Var = this.c;
                this.a = 1;
                obj = wm6Var.invoke(jrcVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            jrc jrcVar2 = (jrc) obj;
            t08.checkNotNull(jrcVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((spa) jrcVar2).freeze$datastore_preferences_core_release();
            return jrcVar2;
        }
    }

    public drc(@dza sg3<jrc> sg3Var) {
        t08.checkNotNullParameter(sg3Var, "delegate");
        this.a = sg3Var;
    }

    @Override // defpackage.sg3
    @dza
    public iu5<jrc> getData() {
        return this.a.getData();
    }

    @Override // defpackage.sg3
    @k1b
    public Object updateData(@dza wm6<? super jrc, ? super uy2<? super jrc>, ? extends Object> wm6Var, @dza uy2<? super jrc> uy2Var) {
        return this.a.updateData(new a(wm6Var, null), uy2Var);
    }
}
