package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class nr5 {
    public static final int a = 1716281667;
    public static final int b = 16382;
    public static final int c = 18;

    public static final class a {

        @l1b
        public qr5 a;

        public a(@l1b qr5 qr5Var) {
            this.a = qr5Var;
        }
    }

    private nr5() {
    }

    public static boolean checkAndPeekStreamMarker(q85 q85Var) throws IOException {
        o0c o0cVar = new o0c(4);
        q85Var.peekFully(o0cVar.getData(), 0, 4);
        return o0cVar.readUnsignedInt() == 1716281667;
    }

    public static int getFrameStartMarker(q85 q85Var) throws IOException {
        q85Var.resetPeekPosition();
        o0c o0cVar = new o0c(2);
        q85Var.peekFully(o0cVar.getData(), 0, 2);
        int unsignedShort = o0cVar.readUnsignedShort();
        if ((unsignedShort >> 2) == 16382) {
            q85Var.resetPeekPosition();
            return unsignedShort;
        }
        q85Var.resetPeekPosition();
        throw b1c.createForMalformedContainer("First frame does not start with sync code.", null);
    }

    @l1b
    public static ada peekId3Metadata(q85 q85Var, boolean z) throws IOException {
        ada adaVarPeekId3Data = new he7().peekId3Data(q85Var, z ? null : fe7.b);
        if (adaVarPeekId3Data == null || adaVarPeekId3Data.length() == 0) {
            return null;
        }
        return adaVarPeekId3Data;
    }

    @l1b
    public static ada readId3Metadata(q85 q85Var, boolean z) throws IOException {
        q85Var.resetPeekPosition();
        long peekPosition = q85Var.getPeekPosition();
        ada adaVarPeekId3Metadata = peekId3Metadata(q85Var, z);
        q85Var.skipFully((int) (q85Var.getPeekPosition() - peekPosition));
        return adaVarPeekId3Metadata;
    }

    public static boolean readMetadataBlock(q85 q85Var, a aVar) throws IOException {
        q85Var.resetPeekPosition();
        n0c n0cVar = new n0c(new byte[4]);
        q85Var.peekFully(n0cVar.a, 0, 4);
        boolean bit = n0cVar.readBit();
        int bits = n0cVar.readBits(7);
        int bits2 = n0cVar.readBits(24) + 4;
        if (bits == 0) {
            aVar.a = readStreamInfoBlock(q85Var);
        } else {
            qr5 qr5Var = aVar.a;
            if (qr5Var == null) {
                throw new IllegalArgumentException();
            }
            if (bits == 3) {
                aVar.a = qr5Var.copyWithSeekTable(readSeekTableMetadataBlock(q85Var, bits2));
            } else if (bits == 4) {
                aVar.a = qr5Var.copyWithVorbisComments(readVorbisCommentMetadataBlock(q85Var, bits2));
            } else if (bits == 6) {
                o0c o0cVar = new o0c(bits2);
                q85Var.readFully(o0cVar.getData(), 0, bits2);
                o0cVar.skipBytes(4);
                aVar.a = qr5Var.copyWithPictureFrames(qk7.of(sec.fromPictureBlock(o0cVar)));
            } else {
                q85Var.skipFully(bits2);
            }
        }
        return bit;
    }

    public static qr5.a readSeekTableMetadataBlock(o0c o0cVar) {
        o0cVar.skipBytes(1);
        int unsignedInt24 = o0cVar.readUnsignedInt24();
        long position = ((long) o0cVar.getPosition()) + ((long) unsignedInt24);
        int i = unsignedInt24 / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long j = o0cVar.readLong();
            if (j == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = j;
            jArrCopyOf2[i2] = o0cVar.readLong();
            o0cVar.skipBytes(2);
        }
        o0cVar.skipBytes((int) (position - ((long) o0cVar.getPosition())));
        return new qr5.a(jArrCopyOf, jArrCopyOf2);
    }

    private static qr5 readStreamInfoBlock(q85 q85Var) throws IOException {
        byte[] bArr = new byte[38];
        q85Var.readFully(bArr, 0, 38);
        return new qr5(bArr, 4);
    }

    public static void readStreamMarker(q85 q85Var) throws IOException {
        o0c o0cVar = new o0c(4);
        q85Var.readFully(o0cVar.getData(), 0, 4);
        if (o0cVar.readUnsignedInt() != 1716281667) {
            throw b1c.createForMalformedContainer("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> readVorbisCommentMetadataBlock(q85 q85Var, int i) throws IOException {
        o0c o0cVar = new o0c(i);
        q85Var.readFully(o0cVar.getData(), 0, i);
        o0cVar.skipBytes(4);
        return Arrays.asList(unh.readVorbisCommentHeader(o0cVar, false, false).b);
    }

    private static qr5.a readSeekTableMetadataBlock(q85 q85Var, int i) throws IOException {
        o0c o0cVar = new o0c(i);
        q85Var.readFully(o0cVar.getData(), 0, i);
        return readSeekTableMetadataBlock(o0cVar);
    }
}
