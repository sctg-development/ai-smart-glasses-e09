package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class unh {
    public static final String a = "VorbisUtil";

    public static final class a {
        public final String a;
        public final String[] b;
        public final int c;

        public a(String str, String[] strArr, int i) {
            this.a = str;
            this.b = strArr;
            this.c = i;
        }
    }

    public static final class b {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public b(boolean z, int i, int i2, int i3) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public static final class c {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = z;
            this.j = bArr;
        }
    }

    private unh() {
    }

    @l1b
    public static int[] getVorbisToAndroidChannelLayoutMapping(int i) {
        if (i == 3) {
            return new int[]{0, 2, 1};
        }
        if (i == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int iLog(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    private static long mapType1QuantValues(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    @l1b
    public static ada parseVorbisComments(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] strArrSplitAtFirst = x8h.splitAtFirst(str, "=");
            if (strArrSplitAtFirst.length != 2) {
                q49.w(a, "Failed to parse Vorbis comment: " + str);
            } else if (strArrSplitAtFirst[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(sec.fromPictureBlock(new o0c(Base64.decode(strArrSplitAtFirst[1], 0))));
                } catch (RuntimeException e) {
                    q49.w(a, "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new rnh(strArrSplitAtFirst[0], strArrSplitAtFirst[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ada(arrayList);
    }

    public static qk7<byte[]> parseVorbisCsdFromEsdsInitializationData(byte[] bArr) {
        o0c o0cVar = new o0c(bArr);
        o0cVar.skipBytes(1);
        int i = 0;
        while (o0cVar.bytesLeft() > 0 && o0cVar.peekUnsignedByte() == 255) {
            i += 255;
            o0cVar.skipBytes(1);
        }
        int unsignedByte = i + o0cVar.readUnsignedByte();
        int i2 = 0;
        while (o0cVar.bytesLeft() > 0 && o0cVar.peekUnsignedByte() == 255) {
            i2 += 255;
            o0cVar.skipBytes(1);
        }
        int unsignedByte2 = i2 + o0cVar.readUnsignedByte();
        byte[] bArr2 = new byte[unsignedByte];
        int position = o0cVar.getPosition();
        System.arraycopy(bArr, position, bArr2, 0, unsignedByte);
        int i3 = position + unsignedByte + unsignedByte2;
        int length = bArr.length - i3;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i3, bArr3, 0, length);
        return qk7.of(bArr2, bArr3);
    }

    private static void readFloors(qnh qnhVar) throws b1c {
        int bits = qnhVar.readBits(6) + 1;
        for (int i = 0; i < bits; i++) {
            int bits2 = qnhVar.readBits(16);
            if (bits2 == 0) {
                qnhVar.skipBits(8);
                qnhVar.skipBits(16);
                qnhVar.skipBits(16);
                qnhVar.skipBits(6);
                qnhVar.skipBits(8);
                int bits3 = qnhVar.readBits(4) + 1;
                for (int i2 = 0; i2 < bits3; i2++) {
                    qnhVar.skipBits(8);
                }
            } else {
                if (bits2 != 1) {
                    throw b1c.createForMalformedContainer("floor type greater than 1 not decodable: " + bits2, null);
                }
                int bits4 = qnhVar.readBits(5);
                int[] iArr = new int[bits4];
                int i3 = -1;
                for (int i4 = 0; i4 < bits4; i4++) {
                    int bits5 = qnhVar.readBits(4);
                    iArr[i4] = bits5;
                    if (bits5 > i3) {
                        i3 = bits5;
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = qnhVar.readBits(3) + 1;
                    int bits6 = qnhVar.readBits(2);
                    if (bits6 > 0) {
                        qnhVar.skipBits(8);
                    }
                    for (int i7 = 0; i7 < (1 << bits6); i7++) {
                        qnhVar.skipBits(8);
                    }
                }
                qnhVar.skipBits(2);
                int bits7 = qnhVar.readBits(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < bits4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        qnhVar.skipBits(bits7);
                        i9++;
                    }
                }
            }
        }
    }

    private static void readMappings(int i, qnh qnhVar) throws b1c {
        int bits = qnhVar.readBits(6) + 1;
        for (int i2 = 0; i2 < bits; i2++) {
            int bits2 = qnhVar.readBits(16);
            if (bits2 != 0) {
                q49.e(a, "mapping type other than 0 not supported: " + bits2);
            } else {
                int bits3 = qnhVar.readBit() ? qnhVar.readBits(4) + 1 : 1;
                if (qnhVar.readBit()) {
                    int bits4 = qnhVar.readBits(8) + 1;
                    for (int i3 = 0; i3 < bits4; i3++) {
                        int i4 = i - 1;
                        qnhVar.skipBits(iLog(i4));
                        qnhVar.skipBits(iLog(i4));
                    }
                }
                if (qnhVar.readBits(2) != 0) {
                    throw b1c.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (bits3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        qnhVar.skipBits(4);
                    }
                }
                for (int i6 = 0; i6 < bits3; i6++) {
                    qnhVar.skipBits(8);
                    qnhVar.skipBits(8);
                    qnhVar.skipBits(8);
                }
            }
        }
    }

    private static b[] readModes(qnh qnhVar) {
        int bits = qnhVar.readBits(6) + 1;
        b[] bVarArr = new b[bits];
        for (int i = 0; i < bits; i++) {
            bVarArr[i] = new b(qnhVar.readBit(), qnhVar.readBits(16), qnhVar.readBits(16), qnhVar.readBits(8));
        }
        return bVarArr;
    }

    private static void readResidues(qnh qnhVar) throws b1c {
        int bits = qnhVar.readBits(6) + 1;
        for (int i = 0; i < bits; i++) {
            if (qnhVar.readBits(16) > 2) {
                throw b1c.createForMalformedContainer("residueType greater than 2 is not decodable", null);
            }
            qnhVar.skipBits(24);
            qnhVar.skipBits(24);
            qnhVar.skipBits(24);
            int bits2 = qnhVar.readBits(6) + 1;
            qnhVar.skipBits(8);
            int[] iArr = new int[bits2];
            for (int i2 = 0; i2 < bits2; i2++) {
                iArr[i2] = ((qnhVar.readBit() ? qnhVar.readBits(5) : 0) * 8) + qnhVar.readBits(3);
            }
            for (int i3 = 0; i3 < bits2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        qnhVar.skipBits(8);
                    }
                }
            }
        }
    }

    public static a readVorbisCommentHeader(o0c o0cVar) throws b1c {
        return readVorbisCommentHeader(o0cVar, true, true);
    }

    public static c readVorbisIdentificationHeader(o0c o0cVar) throws b1c {
        verifyVorbisHeaderCapturePattern(1, o0cVar, false);
        int littleEndianUnsignedIntToInt = o0cVar.readLittleEndianUnsignedIntToInt();
        int unsignedByte = o0cVar.readUnsignedByte();
        int littleEndianUnsignedIntToInt2 = o0cVar.readLittleEndianUnsignedIntToInt();
        int littleEndianInt = o0cVar.readLittleEndianInt();
        if (littleEndianInt <= 0) {
            littleEndianInt = -1;
        }
        int littleEndianInt2 = o0cVar.readLittleEndianInt();
        if (littleEndianInt2 <= 0) {
            littleEndianInt2 = -1;
        }
        int littleEndianInt3 = o0cVar.readLittleEndianInt();
        if (littleEndianInt3 <= 0) {
            littleEndianInt3 = -1;
        }
        int unsignedByte2 = o0cVar.readUnsignedByte();
        return new c(littleEndianUnsignedIntToInt, unsignedByte, littleEndianUnsignedIntToInt2, littleEndianInt, littleEndianInt2, littleEndianInt3, (int) Math.pow(2.0d, unsignedByte2 & 15), (int) Math.pow(2.0d, (unsignedByte2 & 240) >> 4), (o0cVar.readUnsignedByte() & 1) > 0, Arrays.copyOf(o0cVar.getData(), o0cVar.limit()));
    }

    public static b[] readVorbisModes(o0c o0cVar, int i) throws b1c {
        verifyVorbisHeaderCapturePattern(5, o0cVar, false);
        int unsignedByte = o0cVar.readUnsignedByte() + 1;
        qnh qnhVar = new qnh(o0cVar.getData());
        qnhVar.skipBits(o0cVar.getPosition() * 8);
        for (int i2 = 0; i2 < unsignedByte; i2++) {
            skipBook(qnhVar);
        }
        int bits = qnhVar.readBits(6) + 1;
        for (int i3 = 0; i3 < bits; i3++) {
            if (qnhVar.readBits(16) != 0) {
                throw b1c.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
            }
        }
        readFloors(qnhVar);
        readResidues(qnhVar);
        readMappings(i, qnhVar);
        b[] modes = readModes(qnhVar);
        if (qnhVar.readBit()) {
            return modes;
        }
        throw b1c.createForMalformedContainer("framing bit after modes not set as expected", null);
    }

    private static void skipBook(qnh qnhVar) throws b1c {
        long jMapType1QuantValues;
        if (qnhVar.readBits(24) != 5653314) {
            throw b1c.createForMalformedContainer("expected code book to start with [0x56, 0x43, 0x42] at " + qnhVar.getPosition(), null);
        }
        int bits = qnhVar.readBits(16);
        int bits2 = qnhVar.readBits(24);
        int bits3 = 0;
        if (qnhVar.readBit()) {
            qnhVar.skipBits(5);
            while (bits3 < bits2) {
                bits3 += qnhVar.readBits(iLog(bits2 - bits3));
            }
        } else {
            boolean bit = qnhVar.readBit();
            while (bits3 < bits2) {
                if (!bit) {
                    qnhVar.skipBits(5);
                } else if (qnhVar.readBit()) {
                    qnhVar.skipBits(5);
                }
                bits3++;
            }
        }
        int bits4 = qnhVar.readBits(4);
        if (bits4 > 2) {
            throw b1c.createForMalformedContainer("lookup type greater than 2 not decodable: " + bits4, null);
        }
        if (bits4 == 1 || bits4 == 2) {
            qnhVar.skipBits(32);
            qnhVar.skipBits(32);
            int bits5 = qnhVar.readBits(4) + 1;
            qnhVar.skipBits(1);
            if (bits4 == 1) {
                jMapType1QuantValues = bits != 0 ? mapType1QuantValues(bits2, bits) : 0L;
            } else {
                jMapType1QuantValues = ((long) bits) * ((long) bits2);
            }
            qnhVar.skipBits((int) (jMapType1QuantValues * ((long) bits5)));
        }
    }

    public static boolean verifyVorbisHeaderCapturePattern(int i, o0c o0cVar, boolean z) throws b1c {
        if (o0cVar.bytesLeft() < 7) {
            if (z) {
                return false;
            }
            throw b1c.createForMalformedContainer("too short header: " + o0cVar.bytesLeft(), null);
        }
        if (o0cVar.readUnsignedByte() != i) {
            if (z) {
                return false;
            }
            throw b1c.createForMalformedContainer("expected header type " + Integer.toHexString(i), null);
        }
        if (o0cVar.readUnsignedByte() == 118 && o0cVar.readUnsignedByte() == 111 && o0cVar.readUnsignedByte() == 114 && o0cVar.readUnsignedByte() == 98 && o0cVar.readUnsignedByte() == 105 && o0cVar.readUnsignedByte() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw b1c.createForMalformedContainer("expected characters 'vorbis'", null);
    }

    public static a readVorbisCommentHeader(o0c o0cVar, boolean z, boolean z2) throws b1c {
        if (z) {
            verifyVorbisHeaderCapturePattern(3, o0cVar, false);
        }
        String string = o0cVar.readString((int) o0cVar.readLittleEndianUnsignedInt());
        int length = string.length();
        long littleEndianUnsignedInt = o0cVar.readLittleEndianUnsignedInt();
        String[] strArr = new String[(int) littleEndianUnsignedInt];
        int length2 = length + 15;
        for (int i = 0; i < littleEndianUnsignedInt; i++) {
            String string2 = o0cVar.readString((int) o0cVar.readLittleEndianUnsignedInt());
            strArr[i] = string2;
            length2 = length2 + 4 + string2.length();
        }
        if (z2 && (o0cVar.readUnsignedByte() & 1) == 0) {
            throw b1c.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new a(string, strArr, length2 + 1);
    }
}
