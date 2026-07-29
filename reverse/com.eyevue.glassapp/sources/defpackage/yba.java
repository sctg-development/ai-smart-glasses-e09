package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yba<T> {

    public static final class a<T> extends yba<T> {

        @k1b
        public final zef<T> a;

        public a(@k1b zef<T> zefVar) {
            super(null);
            this.a = zefVar;
        }

        @Override // defpackage.yba
        @k1b
        public zef<T> getLastState() {
            return this.a;
        }
    }

    public static final class b<T> extends yba<T> {

        @dza
        public final wm6<T, uy2<? super T>, Object> a;

        @dza
        public final ff2<T> b;

        @k1b
        public final zef<T> c;

        @dza
        public final y03 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@dza wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var, @dza ff2<T> ff2Var, @k1b zef<T> zefVar, @dza y03 y03Var) {
            super(null);
            t08.checkNotNullParameter(wm6Var, "transform");
            t08.checkNotNullParameter(ff2Var, "ack");
            t08.checkNotNullParameter(y03Var, "callerContext");
            this.a = wm6Var;
            this.b = ff2Var;
            this.c = zefVar;
            this.d = y03Var;
        }

        @dza
        public final ff2<T> getAck() {
            return this.b;
        }

        @dza
        public final y03 getCallerContext() {
            return this.d;
        }

        @Override // defpackage.yba
        @k1b
        public zef<T> getLastState() {
            return this.c;
        }

        @dza
        public final wm6<T, uy2<? super T>, Object> getTransform() {
            return this.a;
        }
    }

    public /* synthetic */ yba(oo3 oo3Var) {
        this();
    }

    @k1b
    public abstract zef<T> getLastState();

    private yba() {
    }
}
