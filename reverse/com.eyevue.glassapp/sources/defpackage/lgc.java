package defpackage;

import java.io.Serializable;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public final class lgc extends b4 implements Serializable {

    @dza
    public static final a d = new a(null);
    private static final long serialVersionUID = 0;

    @dza
    public final Random c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public lgc(@dza Random random) {
        t08.checkNotNullParameter(random, "impl");
        this.c = random;
    }

    @Override // defpackage.b4
    @dza
    public Random getImpl() {
        return this.c;
    }
}
