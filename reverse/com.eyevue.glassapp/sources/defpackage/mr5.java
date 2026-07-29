package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mr5 {

    public static final class a {
        public long a;
    }

    private mr5() {
    }

    private static boolean checkAndReadBlockSizeSamples(o0c o0cVar, qr5 qr5Var, int i) {
        int frameBlockSizeSamplesFromKey = readFrameBlockSizeSamplesFromKey(o0cVar, i);
        return frameBlockSizeSamplesFromKey != -1 && frameBlockSizeSamplesFromKey <= qr5Var.b;
    }

    private static boolean checkAndReadCrc(o0c o0cVar, int i) {
        return o0cVar.readUnsignedByte() == x8h.crc8(o0cVar.getData(), i, o0cVar.getPosition() - 1, 0);
    }

    private static boolean checkAndReadFirstSampleNumber(o0c o0cVar, qr5 qr5Var, boolean z, a aVar) {
        try {
            long utf8EncodedLong = o0cVar.readUtf8EncodedLong();
            if (!z) {
                utf8EncodedLong *= (long) qr5Var.b;
            }
            aVar.a = utf8EncodedLong;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean checkAndReadFrameHeader(o0c o0cVar, qr5 qr5Var, int i, a aVar) {
        int position = o0cVar.getPosition();
        long unsignedInt = o0cVar.readUnsignedInt();
        long j = unsignedInt >>> 16;
        if (j != i) {
            return false;
        }
        return checkChannelAssignment((int) ((unsignedInt >> 4) & 15), qr5Var) && checkBitsPerSample((int) ((unsignedInt >> 1) & 7), qr5Var) && !(((unsignedInt & 1) > 1L ? 1 : ((unsignedInt & 1) == 1L ? 0 : -1)) == 0) && checkAndReadFirstSampleNumber(o0cVar, qr5Var, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, aVar) && checkAndReadBlockSizeSamples(o0cVar, qr5Var, (int) ((unsignedInt >> 12) & 15)) && checkAndReadSampleRate(o0cVar, qr5Var, (int) ((unsignedInt >> 8) & 15)) && checkAndReadCrc(o0cVar, position);
    }

    private static boolean checkAndReadSampleRate(o0c o0cVar, qr5 qr5Var, int i) {
        int i2 = qr5Var.e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == qr5Var.f;
        }
        if (i == 12) {
            return o0cVar.readUnsignedByte() * 1000 == i2;
        }
        if (i > 14) {
            return false;
        }
        int unsignedShort = o0cVar.readUnsignedShort();
        if (i == 14) {
            unsignedShort *= 10;
        }
        return unsignedShort == i2;
    }

    private static boolean checkBitsPerSample(int i, qr5 qr5Var) {
        return i == 0 || i == qr5Var.i;
    }

    private static boolean checkChannelAssignment(int i, qr5 qr5Var) {
        if (i <= 7) {
            return i == qr5Var.g - 1;
        }
        return i <= 10 && qr5Var.g == 2;
    }

    public static boolean checkFrameHeaderFromPeek(q85 q85Var, qr5 qr5Var, int i, a aVar) throws IOException {
        long peekPosition = q85Var.getPeekPosition();
        byte[] bArr = new byte[2];
        q85Var.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            q85Var.resetPeekPosition();
            q85Var.advancePeekPosition((int) (peekPosition - q85Var.getPosition()));
            return false;
        }
        o0c o0cVar = new o0c(16);
        System.arraycopy(bArr, 0, o0cVar.getData(), 0, 2);
        o0cVar.setLimit(s85.peekToLength(q85Var, o0cVar.getData(), 2, 14));
        q85Var.resetPeekPosition();
        q85Var.advancePeekPosition((int) (peekPosition - q85Var.getPosition()));
        return checkAndReadFrameHeader(o0cVar, qr5Var, i, aVar);
    }

    public static long getFirstSampleNumber(q85 q85Var, qr5 qr5Var) throws IOException {
        q85Var.resetPeekPosition();
        q85Var.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        q85Var.peekFully(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        q85Var.advancePeekPosition(2);
        int i = z ? 7 : 6;
        o0c o0cVar = new o0c(i);
        o0cVar.setLimit(s85.peekToLength(q85Var, o0cVar.getData(), 0, i));
        q85Var.resetPeekPosition();
        a aVar = new a();
        if (checkAndReadFirstSampleNumber(o0cVar, qr5Var, z, aVar)) {
            return aVar.a;
        }
        throw b1c.createForMalformedContainer(null, null);
    }

    public static int readFrameBlockSizeSamplesFromKey(o0c o0cVar, int i) {
        switch (i) {
            case 1:
                return u0d.x;
            case 2:
            case 3:
            case 4:
            case 5:
                return zka.m << (i - 2);
            case 6:
                return o0cVar.readUnsignedByte() + 1;
            case 7:
                return o0cVar.readUnsignedShort() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }
}
