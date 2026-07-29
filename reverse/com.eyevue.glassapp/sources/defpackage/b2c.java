package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface b2c {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        public static /* synthetic */ b2c dashPathEffect$default(a aVar, float[] fArr, float f, int i, Object obj) {
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            return aVar.dashPathEffect(fArr, f);
        }

        @dza
        public final b2c chainPathEffect(@dza b2c b2cVar, @dza b2c b2cVar2) {
            return cu.actualChainPathEffect(b2cVar, b2cVar2);
        }

        @dza
        public final b2c cornerPathEffect(float f) {
            return cu.actualCornerPathEffect(f);
        }

        @dza
        public final b2c dashPathEffect(@dza float[] fArr, float f) {
            return cu.actualDashPathEffect(fArr, f);
        }

        @dza
        /* JADX INFO: renamed from: stampedPathEffect-7aD1DOk, reason: not valid java name */
        public final b2c m855stampedPathEffect7aD1DOk(@dza w1c w1cVar, float f, float f2, int i) {
            return cu.m1091actualStampedPathEffect7aD1DOk(w1cVar, f, f2, i);
        }
    }
}
