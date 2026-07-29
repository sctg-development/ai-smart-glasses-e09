package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p3e {

    @dza
    public static final o3e<Object, Object> a = Saver(a.a, b.a);

    public static final class a extends ah8 implements wm6<q3e, Object, Object> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @k1b Object obj) {
            return obj;
        }
    }

    public static final class b extends ah8 implements gm6<Object, Object> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@dza Object obj) {
            return obj;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    public static final class c<Original, Saveable> implements o3e<Original, Saveable> {
        public final /* synthetic */ wm6<q3e, Original, Saveable> a;
        public final /* synthetic */ gm6<Saveable, Original> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(wm6<? super q3e, ? super Original, ? extends Saveable> wm6Var, gm6<? super Saveable, ? extends Original> gm6Var) {
            this.a = wm6Var;
            this.b = gm6Var;
        }

        @Override // defpackage.o3e
        @k1b
        public Original restore(@dza Saveable saveable) {
            return this.b.invoke(saveable);
        }

        @Override // defpackage.o3e
        @k1b
        public Saveable save(@dza q3e q3eVar, Original original) {
            return this.a.invoke(q3eVar, original);
        }
    }

    @dza
    public static final <Original, Saveable> o3e<Original, Saveable> Saver(@dza wm6<? super q3e, ? super Original, ? extends Saveable> wm6Var, @dza gm6<? super Saveable, ? extends Original> gm6Var) {
        return new c(wm6Var, gm6Var);
    }

    @dza
    public static final <T> o3e<T, Object> autoSaver() {
        o3e<T, Object> o3eVar = (o3e<T, Object>) a;
        t08.checkNotNull(o3eVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return o3eVar;
    }
}
