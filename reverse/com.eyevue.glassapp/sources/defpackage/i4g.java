package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface i4g {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final i4g b = new i4g() { // from class: f4g
            @Override // defpackage.i4g
            public final boolean isIncluded(ocd ocdVar, ocd ocdVar2) {
                return ocdVar.overlaps(ocdVar2);
            }
        };

        @dza
        public static final i4g c = new i4g() { // from class: g4g
            @Override // defpackage.i4g
            public final boolean isIncluded(ocd ocdVar, ocd ocdVar2) {
                return i4g.a.ContainsAll$lambda$1(ocdVar, ocdVar2);
            }
        };

        @dza
        public static final i4g d = new i4g() { // from class: h4g
            @Override // defpackage.i4g
            public final boolean isIncluded(ocd ocdVar, ocd ocdVar2) {
                return i4g.a.ContainsCenter$lambda$2(ocdVar, ocdVar2);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean ContainsAll$lambda$1(ocd ocdVar, ocd ocdVar2) {
            return !ocdVar2.isEmpty() && ocdVar.getLeft() >= ocdVar2.getLeft() && ocdVar.getRight() <= ocdVar2.getRight() && ocdVar.getTop() >= ocdVar2.getTop() && ocdVar.getBottom() <= ocdVar2.getBottom();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean ContainsCenter$lambda$2(ocd ocdVar, ocd ocdVar2) {
            return ocdVar2.m3553containsk4lQ0M(ocdVar.m3557getCenterF1C5BW0());
        }

        @dza
        public final i4g getAnyOverlap() {
            return b;
        }

        @dza
        public final i4g getContainsAll() {
            return c;
        }

        @dza
        public final i4g getContainsCenter() {
            return d;
        }
    }

    boolean isIncluded(@dza ocd ocdVar, @dza ocd ocdVar2);
}
