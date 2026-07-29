package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ax3 {

    @dza
    public static final ax3 a = new ax3();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> extends nbb<T> {
        public final /* synthetic */ an6<pc8<?>, T, T, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(T t, an6<? super pc8<?>, ? super T, ? super T, u1h> an6Var) {
            super(t);
            this.b = an6Var;
        }

        @Override // defpackage.nbb
        public void a(pc8<?> pc8Var, T t, T t2) {
            t08.checkNotNullParameter(pc8Var, "property");
            this.b.invoke(pc8Var, t, t2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> extends nbb<T> {
        public final /* synthetic */ an6<pc8<?>, T, T, Boolean> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(T t, an6<? super pc8<?>, ? super T, ? super T, Boolean> an6Var) {
            super(t);
            this.b = an6Var;
        }

        @Override // defpackage.nbb
        public boolean b(pc8<?> pc8Var, T t, T t2) {
            t08.checkNotNullParameter(pc8Var, "property");
            return this.b.invoke(pc8Var, t, t2).booleanValue();
        }
    }

    private ax3() {
    }

    @dza
    public final <T> y8d<Object, T> notNull() {
        return new eza();
    }

    @dza
    public final <T> y8d<Object, T> observable(T t, @dza an6<? super pc8<?>, ? super T, ? super T, u1h> an6Var) {
        t08.checkNotNullParameter(an6Var, "onChange");
        return new a(t, an6Var);
    }

    @dza
    public final <T> y8d<Object, T> vetoable(T t, @dza an6<? super pc8<?>, ? super T, ? super T, Boolean> an6Var) {
        t08.checkNotNullParameter(an6Var, "onChange");
        return new b(t, an6Var);
    }
}
