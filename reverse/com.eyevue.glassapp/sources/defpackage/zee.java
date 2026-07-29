package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@o55
public final class zee {

    @dza
    public static final zee a = new zee();

    @dza
    public static final cfe<Boolean> b = new cfe<>("TestTagsAsResourceId", false, a.a);
    public static final int c = 8;

    public static final class a extends ah8 implements wm6<Boolean, Boolean, Boolean> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @k1b
        public final Boolean invoke(@k1b Boolean bool, boolean z) {
            return bool;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, Boolean bool2) {
            return invoke(bool, bool2.booleanValue());
        }
    }

    private zee() {
    }

    @o55
    public static /* synthetic */ void getTestTagsAsResourceId$annotations() {
    }

    @dza
    @o55
    public final cfe<Boolean> getTestTagsAsResourceId() {
        return b;
    }
}
