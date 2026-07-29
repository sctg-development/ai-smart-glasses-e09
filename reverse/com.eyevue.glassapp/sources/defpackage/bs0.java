package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface bs0 {

    public static final class a {
        @dza
        public static cp0 addDraggableModule(bs0 bs0Var, @dza nr0<?, ?> nr0Var) {
            t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
            return new cp0(nr0Var);
        }

        @dza
        public static up0 addLoadMoreModule(bs0 bs0Var, @dza nr0<?, ?> nr0Var) {
            t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
            return new up0(nr0Var);
        }

        @dza
        public static os0 addUpFetchModule(bs0 bs0Var, @dza nr0<?, ?> nr0Var) {
            t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
            return new os0(nr0Var);
        }
    }

    @dza
    cp0 addDraggableModule(@dza nr0<?, ?> nr0Var);

    @dza
    up0 addLoadMoreModule(@dza nr0<?, ?> nr0Var);

    @dza
    os0 addUpFetchModule(@dza nr0<?, ?> nr0Var);
}
