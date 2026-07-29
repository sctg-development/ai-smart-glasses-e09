package defpackage;

/* JADX INFO: loaded from: classes.dex */
@xo8
public interface mo8 {

    public static final class a {
        @Deprecated
        public static void item(@dza mo8 mo8Var, @k1b Object obj, @k1b Object obj2, @dza an6<? super km8, ? super jm2, ? super Integer, u1h> an6Var) {
            mo8.super.item(obj, obj2, an6Var);
        }

        @Deprecated
        public static void items(@dza mo8 mo8Var, int i, @k1b gm6<? super Integer, ? extends Object> gm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @dza en6<? super km8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
            mo8.super.items(i, gm6Var, gm6Var2, en6Var);
        }
    }

    public static final class b extends ah8 implements gm6 {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        @k1b
        public final Void invoke(int i) {
            return null;
        }
    }

    public static final class c extends ah8 implements gm6<Integer, Object> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @k1b
        public final Object invoke(int i) {
            return null;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    static /* synthetic */ void item$default(mo8 mo8Var, Object obj, Object obj2, an6 an6Var, int i, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            obj2 = null;
        }
        mo8Var.item(obj, obj2, an6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void items$default(mo8 mo8Var, int i, gm6 gm6Var, gm6 gm6Var2, en6 en6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        if ((i2 & 4) != 0) {
            gm6Var2 = b.a;
        }
        mo8Var.items(i, gm6Var, gm6Var2, en6Var);
    }

    static /* synthetic */ void stickyHeader$default(mo8 mo8Var, Object obj, Object obj2, an6 an6Var, int i, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            obj2 = null;
        }
        mo8Var.stickyHeader(obj, obj2, an6Var);
    }

    default void item(@k1b Object obj, @k1b Object obj2, @dza an6<? super km8, ? super jm2, ? super Integer, u1h> an6Var) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void items(int i, @k1b gm6<? super Integer, ? extends Object> gm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @dza en6<? super km8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        throw new IllegalStateException("The method is not implemented");
    }

    @u55
    void stickyHeader(@k1b Object obj, @k1b Object obj2, @dza an6<? super km8, ? super jm2, ? super Integer, u1h> an6Var);

    static /* synthetic */ void item$default(mo8 mo8Var, Object obj, an6 an6Var, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        mo8Var.item(obj, an6Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Use the non deprecated overload")
    /* synthetic */ default void item(Object obj, an6 an6Var) {
        item(obj, null, an6Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Use the non deprecated overload")
    /* synthetic */ default void items(int i, gm6 gm6Var, en6 en6Var) {
        items(i, gm6Var, c.a, en6Var);
    }

    static /* synthetic */ void items$default(mo8 mo8Var, int i, gm6 gm6Var, en6 en6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        mo8Var.items(i, gm6Var, en6Var);
    }
}
