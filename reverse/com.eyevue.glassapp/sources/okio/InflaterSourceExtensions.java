package okio;

import defpackage.dza;
import defpackage.fb8;
import defpackage.t08;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: okio.-InflaterSourceExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "-InflaterSourceExtensions")
public final class InflaterSourceExtensions {
    @dza
    public static final InflaterSource inflate(@dza Source source, @dza Inflater inflater) {
        t08.checkNotNullParameter(source, "<this>");
        t08.checkNotNullParameter(inflater, "inflater");
        return new InflaterSource(source, inflater);
    }

    public static /* synthetic */ InflaterSource inflate$default(Source source, Inflater inflater, int i, Object obj) {
        if ((i & 1) != 0) {
            inflater = new Inflater();
        }
        t08.checkNotNullParameter(source, "<this>");
        t08.checkNotNullParameter(inflater, "inflater");
        return new InflaterSource(source, inflater);
    }
}
