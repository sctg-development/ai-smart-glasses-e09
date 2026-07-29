package defpackage;

import androidx.media3.common.a;
import java.util.Arrays;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class pqb extends uif {
    public static final byte[] s = {BuiltinOptions.SplitVOptions, BuiltinOptions.ReadVariableOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.FloorModOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.ScatterNdOptions, 100};
    public static final byte[] t = {BuiltinOptions.SplitVOptions, BuiltinOptions.ReadVariableOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.CosOptions, BuiltinOptions.ScatterNdOptions, 103, BuiltinOptions.BucketizeOptions};
    public boolean r;

    private static boolean peekPacketStartsWith(o0c o0cVar, byte[] bArr) {
        if (o0cVar.bytesLeft() < bArr.length) {
            return false;
        }
        int position = o0cVar.getPosition();
        byte[] bArr2 = new byte[bArr.length];
        o0cVar.readBytes(bArr2, 0, bArr.length);
        o0cVar.setPosition(position);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean verifyBitstreamType(o0c o0cVar) {
        return peekPacketStartsWith(o0cVar, s);
    }

    @Override // defpackage.uif
    public long e(o0c o0cVar) {
        return b(qqb.getPacketDurationUs(o0cVar.getData()));
    }

    @Override // defpackage.uif
    @tu4(expression = {"#3.format"}, result = false)
    public boolean g(o0c o0cVar, long j, uif.b bVar) throws b1c {
        if (peekPacketStartsWith(o0cVar, s)) {
            byte[] bArrCopyOf = Arrays.copyOf(o0cVar.getData(), o0cVar.limit());
            int channelCount = qqb.getChannelCount(bArrCopyOf);
            List<byte[]> listBuildInitializationData = qqb.buildInitializationData(bArrCopyOf);
            if (bVar.a != null) {
                return true;
            }
            bVar.a = new a.b().setContainerMimeType(hfa.j0).setSampleMimeType(hfa.c0).setChannelCount(channelCount).setSampleRate(48000).setInitializationData(listBuildInitializationData).build();
            return true;
        }
        byte[] bArr = t;
        if (!peekPacketStartsWith(o0cVar, bArr)) {
            r80.checkStateNotNull(bVar.a);
            return false;
        }
        r80.checkStateNotNull(bVar.a);
        if (this.r) {
            return true;
        }
        this.r = true;
        o0cVar.skipBytes(bArr.length);
        ada vorbisComments = unh.parseVorbisComments(qk7.copyOf(unh.readVorbisCommentHeader(o0cVar, false, false).b));
        if (vorbisComments == null) {
            return true;
        }
        bVar.a = bVar.a.buildUpon().setMetadata(vorbisComments.copyWithAppendedEntriesFrom(bVar.a.l)).build();
        return true;
    }

    @Override // defpackage.uif
    public void h(boolean z) {
        super.h(z);
        if (z) {
            this.r = false;
        }
    }
}
