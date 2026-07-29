package defpackage;

import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes6.dex */
public interface zah {
    nzc getProtocol();

    dj6 newReader(BufferedSource bufferedSource, boolean z);

    gj6 newWriter(BufferedSink bufferedSink, boolean z);
}
