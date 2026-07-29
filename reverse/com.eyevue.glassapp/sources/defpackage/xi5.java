package defpackage;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "FileUtil")
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class xi5 {
    @nrf({"LambdaLast"})
    public static final void copy(@dza ReadableByteChannel readableByteChannel, @dza FileChannel fileChannel) throws IOException {
        t08.checkNotNullParameter(readableByteChannel, "input");
        t08.checkNotNullParameter(fileChannel, "output");
        try {
            fileChannel.transferFrom(readableByteChannel, 0L, Long.MAX_VALUE);
            fileChannel.force(false);
        } finally {
            readableByteChannel.close();
            fileChannel.close();
        }
    }
}
