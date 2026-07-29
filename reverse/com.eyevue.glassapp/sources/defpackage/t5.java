package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SocketChannel;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class t5 implements eyh {
    public final ByteChannel a;

    @Deprecated
    public t5(ByteChannel byteChannel) {
        this.a = byteChannel;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.eyh
    public boolean isBlocking() {
        ByteChannel byteChannel = this.a;
        if (byteChannel instanceof SocketChannel) {
            return ((SocketChannel) byteChannel).isBlocking();
        }
        if (byteChannel instanceof eyh) {
            return ((eyh) byteChannel).isBlocking();
        }
        return false;
    }

    @Override // defpackage.eyh
    public boolean isNeedRead() {
        ByteChannel byteChannel = this.a;
        return (byteChannel instanceof eyh) && ((eyh) byteChannel).isNeedRead();
    }

    @Override // defpackage.eyh
    public boolean isNeedWrite() {
        ByteChannel byteChannel = this.a;
        return (byteChannel instanceof eyh) && ((eyh) byteChannel).isNeedWrite();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        return this.a.read(byteBuffer);
    }

    @Override // defpackage.eyh
    public int readMore(ByteBuffer byteBuffer) throws IOException {
        ByteChannel byteChannel = this.a;
        if (byteChannel instanceof eyh) {
            return ((eyh) byteChannel).readMore(byteBuffer);
        }
        return 0;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        return this.a.write(byteBuffer);
    }

    @Override // defpackage.eyh
    public void writeMore() throws IOException {
        ByteChannel byteChannel = this.a;
        if (byteChannel instanceof eyh) {
            ((eyh) byteChannel).writeMore();
        }
    }

    @Deprecated
    public t5(eyh eyhVar) {
        this.a = eyhVar;
    }
}
