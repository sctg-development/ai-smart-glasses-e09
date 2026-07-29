package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public final class ke5 extends b4 {

    @dza
    public final a c = new a();

    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // defpackage.b4
    @dza
    public Random getImpl() {
        Random random = this.c.get();
        t08.checkNotNullExpressionValue(random, "get(...)");
        return random;
    }
}
