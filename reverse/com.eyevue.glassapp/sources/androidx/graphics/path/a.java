package androidx.graphics.path;

import android.graphics.Path;
import android.os.Build;
import defpackage.cc8;
import defpackage.dza;
import defpackage.gb8;
import defpackage.oo3;
import defpackage.t08;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Iterator<e>, cc8 {

    @dza
    public final Path a;

    @dza
    public final EnumC0128a b;
    public final float c;

    @dza
    public final c d;

    /* JADX INFO: renamed from: androidx.graphics.path.a$a, reason: collision with other inner class name */
    public enum EnumC0128a {
        AsConic,
        AsQuadratics
    }

    public a(@dza Path path, @dza EnumC0128a enumC0128a, float f) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(enumC0128a, "conicEvaluation");
        this.a = path;
        this.b = enumC0128a;
        this.c = f;
        this.d = Build.VERSION.SDK_INT >= 34 ? new b(path, enumC0128a, f) : new PathIteratorPreApi34Impl(path, enumC0128a, f);
    }

    public static /* synthetic */ int calculateSize$default(a aVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aVar.calculateSize(z);
    }

    public static /* synthetic */ e.a next$default(a aVar, float[] fArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return aVar.next(fArr, i);
    }

    public final int calculateSize(boolean z) {
        return this.d.calculateSize(z);
    }

    @dza
    public final EnumC0128a getConicEvaluation() {
        return this.b;
    }

    @dza
    public final Path getPath() {
        return this.a;
    }

    public final float getTolerance() {
        return this.c;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.d.hasNext();
    }

    @gb8
    @dza
    public final e.a next(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "points");
        return next$default(this, fArr, 0, 2, null);
    }

    @dza
    public final e.a peek() {
        return this.d.peek();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @gb8
    @dza
    public final e.a next(@dza float[] fArr, int i) {
        t08.checkNotNullParameter(fArr, "points");
        return this.d.next(fArr, i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @dza
    public e next() {
        return this.d.next();
    }

    public /* synthetic */ a(Path path, EnumC0128a enumC0128a, float f, int i, oo3 oo3Var) {
        this(path, (i & 2) != 0 ? EnumC0128a.AsQuadratics : enumC0128a, (i & 4) != 0 ? 0.25f : f);
    }
}
