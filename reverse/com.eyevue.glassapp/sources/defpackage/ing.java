package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ing {

    public static final class a {
    }

    /* JADX INFO: renamed from: transformBy-d-4ec7I$default, reason: not valid java name */
    static /* synthetic */ void m2296transformByd4ec7I$default(ing ingVar, float f, long j, float f2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I");
        }
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            j = kib.b.m2915getZeroF1C5BW0();
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        ingVar.mo2297transformByd4ec7I(f, j, f2);
    }

    /* JADX INFO: renamed from: transformBy-d-4ec7I, reason: not valid java name */
    void mo2297transformByd4ec7I(float f, long j, float f2);
}
