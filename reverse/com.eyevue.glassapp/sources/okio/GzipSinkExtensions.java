package okio;

import defpackage.dza;
import defpackage.fb8;
import defpackage.t08;

/* JADX INFO: renamed from: okio.-GzipSinkExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "-GzipSinkExtensions")
public final class GzipSinkExtensions {
    @dza
    public static final GzipSink gzip(@dza Sink sink) {
        t08.checkNotNullParameter(sink, "<this>");
        return new GzipSink(sink);
    }
}
