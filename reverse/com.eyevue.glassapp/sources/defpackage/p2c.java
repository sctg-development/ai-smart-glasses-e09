package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface p2c {

    public static final class a {
    }

    static /* synthetic */ boolean getSegment$default(p2c p2cVar, float f, float f2, w1c w1cVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSegment");
        }
        if ((i & 8) != 0) {
            z = true;
        }
        return p2cVar.getSegment(f, f2, w1cVar, z);
    }

    float getLength();

    /* JADX INFO: renamed from: getPosition-tuRUvjQ */
    long mo1894getPositiontuRUvjQ(float f);

    boolean getSegment(float f, float f2, @dza w1c w1cVar, boolean z);

    /* JADX INFO: renamed from: getTangent-tuRUvjQ */
    long mo1895getTangenttuRUvjQ(float f);

    void setPath(@k1b w1c w1cVar, boolean z);
}
