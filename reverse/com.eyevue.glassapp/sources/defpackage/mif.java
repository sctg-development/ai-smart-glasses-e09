package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
public final class mif implements cl0 {
    public static final String b = "StreamFormatChunk";
    public final a a;

    public mif(a aVar) {
        this.a = aVar;
    }

    @l1b
    private static String getMimeTypeFromCompression(int i) {
        switch (i) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case uq9.b3 /* 1482049860 */:
            case 1684633208:
            case 2021026148:
                return hfa.q;
            case 826496577:
            case 828601953:
            case 875967048:
                return hfa.j;
            case 842289229:
                return hfa.B;
            case 859066445:
                return hfa.C;
            case 1196444237:
            case 1735420525:
                return hfa.A;
            default:
                return null;
        }
    }

    @l1b
    private static String getMimeTypeFromTag(int i) {
        if (i == 1) {
            return hfa.P;
        }
        if (i == 85) {
            return hfa.K;
        }
        if (i == 255) {
            return hfa.H;
        }
        if (i == 8192) {
            return hfa.S;
        }
        if (i != 8193) {
            return null;
        }
        return hfa.X;
    }

    @l1b
    private static cl0 parseBitmapInfoHeader(o0c o0cVar) {
        o0cVar.skipBytes(4);
        int littleEndianInt = o0cVar.readLittleEndianInt();
        int littleEndianInt2 = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(4);
        int littleEndianInt3 = o0cVar.readLittleEndianInt();
        String mimeTypeFromCompression = getMimeTypeFromCompression(littleEndianInt3);
        if (mimeTypeFromCompression != null) {
            a.b bVar = new a.b();
            bVar.setWidth(littleEndianInt).setHeight(littleEndianInt2).setSampleMimeType(mimeTypeFromCompression);
            return new mif(bVar.build());
        }
        q49.w(b, "Ignoring track with unsupported compression " + littleEndianInt3);
        return null;
    }

    @l1b
    public static cl0 parseFrom(int i, o0c o0cVar) {
        if (i == 2) {
            return parseBitmapInfoHeader(o0cVar);
        }
        if (i == 1) {
            return parseWaveFormatEx(o0cVar);
        }
        q49.w(b, "Ignoring strf box for unsupported track type: " + x8h.getTrackTypeString(i));
        return null;
    }

    @l1b
    private static cl0 parseWaveFormatEx(o0c o0cVar) {
        int littleEndianUnsignedShort = o0cVar.readLittleEndianUnsignedShort();
        String mimeTypeFromTag = getMimeTypeFromTag(littleEndianUnsignedShort);
        if (mimeTypeFromTag == null) {
            q49.w(b, "Ignoring track with unsupported format tag " + littleEndianUnsignedShort);
            return null;
        }
        int littleEndianUnsignedShort2 = o0cVar.readLittleEndianUnsignedShort();
        int littleEndianInt = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(6);
        int pcmEncoding = x8h.getPcmEncoding(o0cVar.readLittleEndianUnsignedShort());
        int littleEndianUnsignedShort3 = o0cVar.bytesLeft() > 0 ? o0cVar.readLittleEndianUnsignedShort() : 0;
        a.b bVar = new a.b();
        bVar.setSampleMimeType(mimeTypeFromTag).setChannelCount(littleEndianUnsignedShort2).setSampleRate(littleEndianInt);
        if (mimeTypeFromTag.equals(hfa.P) && pcmEncoding != 0) {
            bVar.setPcmEncoding(pcmEncoding);
        }
        if (mimeTypeFromTag.equals(hfa.H) && littleEndianUnsignedShort3 > 0) {
            byte[] bArr = new byte[littleEndianUnsignedShort3];
            o0cVar.readBytes(bArr, 0, littleEndianUnsignedShort3);
            bVar.setInitializationData(qk7.of(bArr));
        }
        return new mif(bVar.build());
    }

    @Override // defpackage.cl0
    public int getType() {
        return dl0.D;
    }
}
