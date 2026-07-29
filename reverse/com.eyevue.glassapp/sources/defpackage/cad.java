package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class cad {

    @dza
    public static final a a = new a(null);
    public static final int b = 0;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final cad invoke(@dza had hadVar) {
            return new dad(hadVar);
        }

        private a() {
        }
    }

    @dza
    public abstract had getReceiveContentListener();

    public final boolean onCommitContent(@dza bng bngVar) {
        return !t08.areEqual(getReceiveContentListener().onReceive(bngVar), bngVar);
    }
}
