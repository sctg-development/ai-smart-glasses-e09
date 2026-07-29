package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public interface j2c extends Iterator<c3c>, cc8 {

    public enum a {
        AsConic,
        AsQuadratics
    }

    static /* synthetic */ int calculateSize$default(j2c j2cVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateSize");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        return j2cVar.calculateSize(z);
    }

    static /* synthetic */ c3c.a next$default(j2c j2cVar, float[] fArr, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: next");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return j2cVar.next(fArr, i);
    }

    int calculateSize(boolean z);

    @dza
    a getConicEvaluation();

    @dza
    w1c getPath();

    float getTolerance();

    @Override // java.util.Iterator
    boolean hasNext();

    @dza
    c3c.a next(@dza float[] fArr, int i);

    @Override // java.util.Iterator
    @dza
    c3c next();
}
