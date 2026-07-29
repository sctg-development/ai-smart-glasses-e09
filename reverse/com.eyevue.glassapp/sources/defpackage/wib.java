package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class wib {
    public static final int d = 22;
    public static final int e = 2;
    public static final int f = 28;
    public static final int g = 0;
    public static final byte[] h = {BuiltinOptions.SplitVOptions, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, b15.s7, -9, 1, 19, BuiltinOptions.SplitVOptions, BuiltinOptions.ReadVariableOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.FloorModOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.ScatterNdOptions, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] i = {BuiltinOptions.SplitVOptions, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, BuiltinOptions.ReverseSequenceOptions, 83, 1, 16, BuiltinOptions.SplitVOptions, BuiltinOptions.ReadVariableOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.CosOptions, BuiltinOptions.ScatterNdOptions, 103, BuiltinOptions.BucketizeOptions, 0, 0, 0, 0, 0, 0, 0, 0};
    public ByteBuffer a = ie0.a;
    public int c = 0;
    public int b = 2;

    private ByteBuffer packetizeInternal(ByteBuffer byteBuffer, @l1b byte[] bArr) {
        int i2;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = (i3 + 255) / 255;
        int length = i4 + 27 + i3;
        if (this.b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : h.length;
            length += i.length + length2;
            i2 = length2;
        } else {
            i2 = 0;
        }
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(length);
        if (this.b == 2) {
            if (bArr != null) {
                writeOggIdHeaderPage(byteBufferReplaceOutputBuffer, bArr);
            } else {
                byteBufferReplaceOutputBuffer.put(h);
            }
            byteBufferReplaceOutputBuffer.put(i);
        }
        int packetAudioSampleCount = this.c + qqb.parsePacketAudioSampleCount(byteBuffer);
        this.c = packetAudioSampleCount;
        writeOggPacketHeader(byteBufferReplaceOutputBuffer, packetAudioSampleCount, this.b, i4, false);
        for (int i5 = 0; i5 < i4; i5++) {
            if (i3 >= 255) {
                byteBufferReplaceOutputBuffer.put((byte) -1);
                i3 -= 255;
            } else {
                byteBufferReplaceOutputBuffer.put((byte) i3);
                i3 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferReplaceOutputBuffer.flip();
        if (this.b == 2) {
            byte[] bArrArray = byteBufferReplaceOutputBuffer.array();
            int iArrayOffset = byteBufferReplaceOutputBuffer.arrayOffset() + i2;
            byte[] bArr2 = i;
            byteBufferReplaceOutputBuffer.putInt(i2 + bArr2.length + 22, x8h.crc32(bArrArray, iArrayOffset + bArr2.length, byteBufferReplaceOutputBuffer.limit() - byteBufferReplaceOutputBuffer.position(), 0));
        } else {
            byteBufferReplaceOutputBuffer.putInt(22, x8h.crc32(byteBufferReplaceOutputBuffer.array(), byteBufferReplaceOutputBuffer.arrayOffset(), byteBufferReplaceOutputBuffer.limit() - byteBufferReplaceOutputBuffer.position(), 0));
        }
        this.b++;
        return byteBufferReplaceOutputBuffer;
    }

    private ByteBuffer replaceOutputBuffer(int i2) {
        if (this.a.capacity() < i2) {
            this.a = ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.a.clear();
        }
        return this.a;
    }

    private void writeOggIdHeaderPage(ByteBuffer byteBuffer, byte[] bArr) {
        writeOggPacketHeader(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(y3h.checkedCast(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, x8h.crc32(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void writeOggPacketHeader(ByteBuffer byteBuffer, long j, int i2, int i3, boolean z) {
        byteBuffer.put(BuiltinOptions.SplitVOptions);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i2);
        byteBuffer.putInt(0);
        byteBuffer.put(y3h.checkedCast(i3));
    }

    public void packetize(ak3 ak3Var, List<byte[]> list) {
        r80.checkNotNull(ak3Var.d);
        if (ak3Var.d.limit() - ak3Var.d.position() == 0) {
            return;
        }
        this.a = packetizeInternal(ak3Var.d, (this.b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        ak3Var.clear();
        ak3Var.ensureSpaceForWrite(this.a.remaining());
        ak3Var.d.put(this.a);
        ak3Var.flip();
    }

    public void reset() {
        this.a = ie0.a;
        this.c = 0;
        this.b = 2;
    }
}
