package androidx.graphics.path;

import android.graphics.Path;
import android.graphics.PathIterator;
import defpackage.dza;
import defpackage.oo3;
import defpackage.smd;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
@smd(34)
public final class b extends c {

    @dza
    public final PathIterator f;

    @dza
    public final ConicConverter g;

    public /* synthetic */ b(Path path, a.EnumC0128a enumC0128a, float f, int i, oo3 oo3Var) {
        this(path, (i & 2) != 0 ? a.EnumC0128a.AsQuadratics : enumC0128a, (i & 4) != 0 ? 0.25f : f);
    }

    @Override // androidx.graphics.path.c
    public int calculateSize(boolean z) {
        boolean z2 = z && getConicEvaluation() == a.EnumC0128a.AsQuadratics;
        PathIterator pathIterator = getPath().getPathIterator();
        t08.checkNotNullExpressionValue(pathIterator, "path.pathIterator");
        float[] fArr = new float[8];
        int quadraticCount = 0;
        while (pathIterator.hasNext()) {
            if (pathIterator.next(fArr, 0) == 3 && z2) {
                ConicConverter conicConverter = this.g;
                ConicConverter.convert$default(conicConverter, fArr, fArr[6], getTolerance(), 0, 8, null);
                quadraticCount += conicConverter.getQuadraticCount();
            } else {
                quadraticCount++;
            }
        }
        return quadraticCount;
    }

    @Override // androidx.graphics.path.c
    public boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // androidx.graphics.path.c
    @dza
    public e.a next(@dza float[] fArr, int i) {
        t08.checkNotNullParameter(fArr, "points");
        if (this.g.getCurrentQuadratic() < this.g.getQuadraticCount()) {
            this.g.nextQuadratic(fArr, i);
            return e.a.Quadratic;
        }
        e.a aVarPlatformToAndroidXSegmentType = d.platformToAndroidXSegmentType(this.f.next(fArr, i));
        if (aVarPlatformToAndroidXSegmentType != e.a.Conic || getConicEvaluation() != a.EnumC0128a.AsQuadratics) {
            return aVarPlatformToAndroidXSegmentType;
        }
        ConicConverter conicConverter = this.g;
        conicConverter.convert(fArr, fArr[i + 6], getTolerance(), i);
        if (conicConverter.getQuadraticCount() > 0) {
            conicConverter.nextQuadratic(fArr, i);
        }
        return e.a.Quadratic;
    }

    @Override // androidx.graphics.path.c
    @dza
    public e.a peek() {
        return d.platformToAndroidXSegmentType(this.f.peek());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@dza Path path, @dza a.EnumC0128a enumC0128a, float f) {
        super(path, enumC0128a, f);
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(enumC0128a, "conicEvaluation");
        PathIterator pathIterator = path.getPathIterator();
        t08.checkNotNullExpressionValue(pathIterator, "path.pathIterator");
        this.f = pathIterator;
        this.g = new ConicConverter();
    }
}
