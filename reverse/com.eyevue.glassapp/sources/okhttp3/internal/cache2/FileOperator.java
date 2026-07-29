package okhttp3.internal.cache2;

import defpackage.dza;
import defpackage.t08;
import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.Buffer;

/* JADX INFO: loaded from: classes7.dex */
public final class FileOperator {

    @dza
    private final FileChannel fileChannel;

    public FileOperator(@dza FileChannel fileChannel) {
        t08.checkNotNullParameter(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    public final void read(long j, @dza Buffer buffer, long j2) throws IOException {
        t08.checkNotNullParameter(buffer, "sink");
        if (j2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        while (j2 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j, j2, buffer);
            j += jTransferTo;
            j2 -= jTransferTo;
        }
    }

    public final void write(long j, @dza Buffer buffer, long j2) throws IOException {
        t08.checkNotNullParameter(buffer, "source");
        if (j2 < 0 || j2 > buffer.size()) {
            throw new IndexOutOfBoundsException();
        }
        while (j2 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(buffer, j, j2);
            j += jTransferFrom;
            j2 -= jTransferFrom;
        }
    }
}
