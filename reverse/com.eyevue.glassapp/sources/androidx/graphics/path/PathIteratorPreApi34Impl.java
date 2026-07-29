package androidx.graphics.path;

import android.graphics.Path;
import dalvik.annotation.optimization.FastNative;
import defpackage.dza;
import defpackage.oo3;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public final class PathIteratorPreApi34Impl extends c {
    public final long f;

    public /* synthetic */ PathIteratorPreApi34Impl(Path path, a.EnumC0128a enumC0128a, float f, int i, oo3 oo3Var) {
        this(path, (i & 2) != 0 ? a.EnumC0128a.AsQuadratics : enumC0128a, (i & 4) != 0 ? 0.25f : f);
    }

    private final native long createInternalPathIterator(Path path, int i, float f);

    private final native void destroyInternalPathIterator(long j);

    @FastNative
    private final native boolean internalPathIteratorHasNext(long j);

    @FastNative
    private final native int internalPathIteratorNext(long j, float[] fArr, int i);

    @FastNative
    private final native int internalPathIteratorPeek(long j);

    @FastNative
    private final native int internalPathIteratorRawSize(long j);

    @FastNative
    private final native int internalPathIteratorSize(long j);

    @Override // androidx.graphics.path.c
    public int calculateSize(boolean z) {
        return (!z || getConicEvaluation() == a.EnumC0128a.AsConic) ? internalPathIteratorRawSize(this.f) : internalPathIteratorSize(this.f);
    }

    public final void finalize() {
        destroyInternalPathIterator(this.f);
    }

    @Override // androidx.graphics.path.c
    public boolean hasNext() {
        return internalPathIteratorHasNext(this.f);
    }

    @Override // androidx.graphics.path.c
    @dza
    public e.a next(@dza float[] fArr, int i) {
        t08.checkNotNullParameter(fArr, "points");
        return d.a[internalPathIteratorNext(this.f, fArr, i)];
    }

    @Override // androidx.graphics.path.c
    @dza
    public e.a peek() {
        return d.a[internalPathIteratorPeek(this.f)];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathIteratorPreApi34Impl(@dza Path path, @dza a.EnumC0128a enumC0128a, float f) {
        super(path, enumC0128a, f);
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(enumC0128a, "conicEvaluation");
        this.f = createInternalPathIterator(path, enumC0128a.ordinal(), f);
    }
}
