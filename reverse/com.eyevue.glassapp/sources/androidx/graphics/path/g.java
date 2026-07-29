package androidx.graphics.path;

import android.graphics.Path;
import defpackage.dza;
import defpackage.fb8;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "PathUtilities")
public final class g {
    @dza
    public static final a iterator(@dza Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return new a(path, null, 0.0f, 6, null);
    }

    public static /* synthetic */ a iterator$default(Path path, a.EnumC0128a enumC0128a, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.25f;
        }
        return iterator(path, enumC0128a, f);
    }

    @dza
    public static final a iterator(@dza Path path, @dza a.EnumC0128a enumC0128a, float f) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(enumC0128a, "conicEvaluation");
        return new a(path, enumC0128a, f);
    }
}
