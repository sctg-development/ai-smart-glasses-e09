package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class k5h implements y03.b {

    @dza
    public static final a c = new a(null);

    @dza
    public static final String d = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    @k1b
    public final k5h a;

    @dza
    public final xg3<?> b;

    public static final class a {

        /* JADX INFO: renamed from: k5h$a$a, reason: collision with other inner class name */
        public static final class C0462a implements y03.c<k5h> {

            @dza
            public static final C0462a a = new C0462a();

            private C0462a() {
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final String getNESTED_UPDATE_ERROR_MESSAGE$datastore_core_release() {
            return k5h.d;
        }

        private a() {
        }
    }

    public k5h(@k1b k5h k5hVar, @dza xg3<?> xg3Var) {
        t08.checkNotNullParameter(xg3Var, "instance");
        this.a = k5hVar;
        this.b = xg3Var;
    }

    public final void checkNotUpdating(@dza sg3<?> sg3Var) {
        t08.checkNotNullParameter(sg3Var, "candidate");
        if (this.b == sg3Var) {
            throw new IllegalStateException(d.toString());
        }
        k5h k5hVar = this.a;
        if (k5hVar != null) {
            k5hVar.checkNotUpdating(sg3Var);
        }
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) y03.b.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) y03.b.a.get(this, cVar);
    }

    @Override // y03.b
    @dza
    public y03.c<?> getKey() {
        return a.C0462a.a;
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return y03.b.a.minusKey(this, cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return y03.b.a.plus(this, y03Var);
    }
}
