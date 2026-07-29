package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class qy2 {

    public static final class a extends qy2 {

        @dza
        public final tc8<?> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@dza tc8<?> tc8Var) {
            super(null);
            t08.checkNotNullParameter(tc8Var, "serializer");
            this.a = tc8Var;
        }

        public boolean equals(@k1b Object obj) {
            return (obj instanceof a) && t08.areEqual(((a) obj).a, this.a);
        }

        @dza
        public final tc8<?> getSerializer() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // defpackage.qy2
        @dza
        public tc8<?> invoke(@dza List<? extends tc8<?>> list) {
            t08.checkNotNullParameter(list, "typeArgumentsSerializers");
            return this.a;
        }
    }

    public static final class b extends qy2 {

        @dza
        public final gm6<List<? extends tc8<?>>, tc8<?>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@dza gm6<? super List<? extends tc8<?>>, ? extends tc8<?>> gm6Var) {
            super(null);
            t08.checkNotNullParameter(gm6Var, "provider");
            this.a = gm6Var;
        }

        @dza
        public final gm6<List<? extends tc8<?>>, tc8<?>> getProvider() {
            return this.a;
        }

        @Override // defpackage.qy2
        @dza
        public tc8<?> invoke(@dza List<? extends tc8<?>> list) {
            t08.checkNotNullParameter(list, "typeArgumentsSerializers");
            return this.a.invoke(list);
        }
    }

    public /* synthetic */ qy2(oo3 oo3Var) {
        this();
    }

    @dza
    public abstract tc8<?> invoke(@dza List<? extends tc8<?>> list);

    private qy2() {
    }
}
