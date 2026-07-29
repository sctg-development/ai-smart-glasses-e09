package okio;

import defpackage.dza;
import defpackage.fb8;
import defpackage.t08;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: okio.-DeflaterSinkExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "-DeflaterSinkExtensions")
public final class DeflaterSinkExtensions {
    @dza
    public static final DeflaterSink deflate(@dza Sink sink, @dza Deflater deflater) {
        t08.checkNotNullParameter(sink, "<this>");
        t08.checkNotNullParameter(deflater, "deflater");
        return new DeflaterSink(sink, deflater);
    }

    public static /* synthetic */ DeflaterSink deflate$default(Sink sink, Deflater deflater, int i, Object obj) {
        if ((i & 1) != 0) {
            deflater = new Deflater();
        }
        t08.checkNotNullParameter(sink, "<this>");
        t08.checkNotNullParameter(deflater, "deflater");
        return new DeflaterSink(sink, deflater);
    }
}
