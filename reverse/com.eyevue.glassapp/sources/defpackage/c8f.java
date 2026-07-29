package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* JADX INFO: loaded from: classes7.dex */
public class c8f {
    private c8f() {
        throw new IllegalStateException("Utility class");
    }

    public static boolean batch(nph nphVar, ByteChannel byteChannel) throws IOException {
        eyh eyhVar;
        if (nphVar == null) {
            return false;
        }
        ByteBuffer byteBufferPeek = nphVar.b.peek();
        if (byteBufferPeek == null) {
            if (byteChannel instanceof eyh) {
                eyhVar = (eyh) byteChannel;
                if (eyhVar.isNeedWrite()) {
                    eyhVar.writeMore();
                }
            }
            if (nphVar.b.isEmpty() && nphVar.isFlushAndClose() && nphVar.getDraft() != null && nphVar.getDraft().getRole() != null && nphVar.getDraft().getRole() == bsd.SERVER) {
                nphVar.closeConnection();
            }
            return (eyhVar == null && ((eyh) byteChannel).isNeedWrite()) ? false : true;
        }
        do {
            byteChannel.write(byteBufferPeek);
            if (byteBufferPeek.remaining() > 0) {
                return false;
            }
            nphVar.b.poll();
            byteBufferPeek = nphVar.b.peek();
        } while (byteBufferPeek != null);
        eyhVar = null;
        if (nphVar.b.isEmpty()) {
            nphVar.closeConnection();
        }
        if (eyhVar == null) {
        }
    }

    public static boolean read(ByteBuffer byteBuffer, nph nphVar, ByteChannel byteChannel) throws IOException {
        byteBuffer.clear();
        int i = byteChannel.read(byteBuffer);
        byteBuffer.flip();
        if (i != -1) {
            return i != 0;
        }
        nphVar.eot();
        return false;
    }

    public static boolean readMore(ByteBuffer byteBuffer, nph nphVar, eyh eyhVar) throws IOException {
        byteBuffer.clear();
        int more = eyhVar.readMore(byteBuffer);
        byteBuffer.flip();
        if (more != -1) {
            return eyhVar.isNeedRead();
        }
        nphVar.eot();
        return false;
    }
}
