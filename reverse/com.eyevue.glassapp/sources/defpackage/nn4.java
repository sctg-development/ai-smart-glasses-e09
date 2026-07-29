package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nn4 {

    @dza
    public static final en4 a = new b93(0.4f, 0.0f, 0.2f, 1.0f);

    @dza
    public static final en4 b = new b93(0.0f, 0.0f, 0.2f, 1.0f);

    @dza
    public static final en4 c = new b93(0.4f, 0.0f, 1.0f, 1.0f);

    @dza
    public static final en4 d = new en4() { // from class: mn4
        @Override // defpackage.en4
        public final float transform(float f) {
            return nn4.LinearEasing$lambda$0(f);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final float LinearEasing$lambda$0(float f) {
        return f;
    }

    @dza
    public static final en4 getFastOutLinearInEasing() {
        return c;
    }

    @dza
    public static final en4 getFastOutSlowInEasing() {
        return a;
    }

    @dza
    public static final en4 getLinearEasing() {
        return d;
    }

    @dza
    public static final en4 getLinearOutSlowInEasing() {
        return b;
    }
}
