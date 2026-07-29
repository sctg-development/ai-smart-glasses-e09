package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class bhb implements htb {

    @dza
    public static final b b = new b(null);
    public static final int c = 8;

    @dza
    public static final gm6<bhb, u1h> d = a.a;

    @dza
    public final zgb a;

    public static final class a extends ah8 implements gm6<bhb, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(bhb bhbVar) {
            invoke2(bhbVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza bhb bhbVar) {
            if (bhbVar.isValidOwnerScope()) {
                bhbVar.getObserverNode$ui_release().onObservedReadsChanged();
            }
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final gm6<bhb, u1h> getOnObserveReadsChanged$ui_release() {
            return bhb.d;
        }

        private b() {
        }
    }

    public bhb(@dza zgb zgbVar) {
        this.a = zgbVar;
    }

    @dza
    public final zgb getObserverNode$ui_release() {
        return this.a;
    }

    @Override // defpackage.htb
    public boolean isValidOwnerScope() {
        return this.a.getNode().isAttached();
    }
}
