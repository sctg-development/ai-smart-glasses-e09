package defpackage;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class lq3 implements ImageHeaderParser {
    public static final int A = 1635150182;
    public static final int B = 1635150195;
    public static final String b = "DfltImageHeaderParser";
    public static final int c = 4671814;
    public static final int d = -1991225785;
    public static final int e = 65496;
    public static final int f = 19789;
    public static final int g = 18761;
    public static final int j = 218;
    public static final int k = 217;
    public static final int l = 255;
    public static final int m = 225;
    public static final int n = 274;
    public static final int p = 1380533830;
    public static final int q = 1464156752;
    public static final int r = 1448097792;
    public static final int s = -256;
    public static final int t = 255;
    public static final int u = 88;
    public static final int v = 76;
    public static final int w = 2;
    public static final int x = 16;
    public static final int y = 8;
    public static final int z = 1718909296;
    public static final String h = "Exif\u0000\u0000";
    public static final byte[] i = h.getBytes(Charset.forName("UTF-8"));
    public static final int[] o = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static final class a implements c {
        public final ByteBuffer a;

        public a(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // lq3.c
        public int getUInt16() throws c.a {
            return (getUInt8() << 8) | getUInt8();
        }

        @Override // lq3.c
        public short getUInt8() throws c.a {
            if (this.a.remaining() >= 1) {
                return (short) (this.a.get() & 255);
            }
            throw new c.a();
        }

        @Override // lq3.c
        public int read(byte[] bArr, int i) {
            int iMin = Math.min(i, this.a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // lq3.c
        public long skip(long j) {
            int iMin = (int) Math.min(this.a.remaining(), j);
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    public static final class b {
        public final ByteBuffer a;

        public b(byte[] bArr, int i) {
            this.a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        private boolean isAvailable(int i, int i2) {
            return this.a.remaining() - i >= i2;
        }

        public short a(int i) {
            if (isAvailable(i, 2)) {
                return this.a.getShort(i);
            }
            return (short) -1;
        }

        public int b(int i) {
            if (isAvailable(i, 4)) {
                return this.a.getInt(i);
            }
            return -1;
        }

        public int c() {
            return this.a.remaining();
        }

        public void d(ByteOrder byteOrder) {
            this.a.order(byteOrder);
        }
    }

    public interface c {

        public static final class a extends IOException {
            private static final long serialVersionUID = 1;

            public a() {
                super("Unexpectedly reached end of a file");
            }
        }

        int getUInt16() throws IOException;

        short getUInt8() throws IOException;

        int read(byte[] bArr, int i) throws IOException;

        long skip(long j) throws IOException;
    }

    public static final class d implements c {
        public final InputStream a;

        public d(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // lq3.c
        public int getUInt16() throws IOException {
            return (getUInt8() << 8) | getUInt8();
        }

        @Override // lq3.c
        public short getUInt8() throws IOException {
            int i = this.a.read();
            if (i != -1) {
                return (short) i;
            }
            throw new c.a();
        }

        @Override // lq3.c
        public int read(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new c.a();
            }
            return i2;
        }

        @Override // lq3.c
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.a.skip(j2);
                if (jSkip <= 0) {
                    if (this.a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }
    }

    private static int calcTagOffset(int i2, int i3) {
        return i2 + 2 + (i3 * 12);
    }

    private static boolean handles(int i2) {
        return (i2 & 65496) == 65496 || i2 == 19789 || i2 == 18761;
    }

    private boolean hasJpegExifPreamble(byte[] bArr, int i2) {
        boolean z2 = bArr != null && i2 > i.length;
        if (z2) {
            int i3 = 0;
            while (true) {
                byte[] bArr2 = i;
                if (i3 >= bArr2.length) {
                    break;
                }
                if (bArr[i3] != bArr2[i3]) {
                    return false;
                }
                i3++;
            }
        }
        return z2;
    }

    private int moveToExifSegmentAndGetLength(c cVar) throws IOException {
        short uInt8;
        int uInt16;
        long j2;
        long jSkip;
        do {
            short uInt9 = cVar.getUInt8();
            if (uInt9 != 255) {
                if (Log.isLoggable(b, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unknown segmentId=");
                    sb.append((int) uInt9);
                }
                return -1;
            }
            uInt8 = cVar.getUInt8();
            if (uInt8 == 218) {
                return -1;
            }
            if (uInt8 == 217) {
                Log.isLoggable(b, 3);
                return -1;
            }
            uInt16 = cVar.getUInt16() - 2;
            if (uInt8 == 225) {
                return uInt16;
            }
            j2 = uInt16;
            jSkip = cVar.skip(j2);
        } while (jSkip == j2);
        if (Log.isLoggable(b, 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unable to skip enough data, type: ");
            sb2.append((int) uInt8);
            sb2.append(", wanted to skip: ");
            sb2.append(uInt16);
            sb2.append(", but actually skipped: ");
            sb2.append(jSkip);
        }
        return -1;
    }

    private int parseExifSegment(c cVar, byte[] bArr, int i2) throws IOException {
        int i3 = cVar.read(bArr, i2);
        if (i3 == i2) {
            if (hasJpegExifPreamble(bArr, i2)) {
                return parseExifSegment(new b(bArr, i2));
            }
            Log.isLoggable(b, 3);
            return -1;
        }
        if (Log.isLoggable(b, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to read exif segment data, length: ");
            sb.append(i2);
            sb.append(", actually read: ");
            sb.append(i3);
        }
        return -1;
    }

    private boolean sniffAvif(c cVar, int i2) throws IOException {
        if (((cVar.getUInt16() << 16) | cVar.getUInt16()) != 1718909296) {
            return false;
        }
        int uInt16 = (cVar.getUInt16() << 16) | cVar.getUInt16();
        if (uInt16 == 1635150182 || uInt16 == 1635150195) {
            return true;
        }
        cVar.skip(4L);
        int i3 = i2 - 16;
        if (i3 % 4 != 0) {
            return false;
        }
        int i4 = 0;
        while (i4 < 5 && i3 > 0) {
            int uInt17 = (cVar.getUInt16() << 16) | cVar.getUInt16();
            if (uInt17 == 1635150182 || uInt17 == 1635150195) {
                return true;
            }
            i4++;
            i3 -= 4;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int getOrientation(@kya InputStream inputStream, @kya v60 v60Var) throws IOException {
        return getOrientation(new d((InputStream) zpc.checkNotNull(inputStream)), (v60) zpc.checkNotNull(v60Var));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @kya
    public ImageHeaderParser.ImageType getType(@kya InputStream inputStream) throws IOException {
        return getType(new d((InputStream) zpc.checkNotNull(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @kya
    public ImageHeaderParser.ImageType getType(@kya ByteBuffer byteBuffer) throws IOException {
        return getType(new a((ByteBuffer) zpc.checkNotNull(byteBuffer)));
    }

    @kya
    private ImageHeaderParser.ImageType getType(c cVar) throws IOException {
        try {
            int uInt16 = cVar.getUInt16();
            if (uInt16 == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int uInt8 = (uInt16 << 8) | cVar.getUInt8();
            if (uInt8 == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int uInt9 = (uInt8 << 8) | cVar.getUInt8();
            if (uInt9 == -1991225785) {
                cVar.skip(21L);
                try {
                    return cVar.getUInt8() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (c.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (uInt9 != 1380533830) {
                return sniffAvif(cVar, uInt9) ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
            }
            cVar.skip(4L);
            if (((cVar.getUInt16() << 16) | cVar.getUInt16()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int uInt17 = (cVar.getUInt16() << 16) | cVar.getUInt16();
            if ((uInt17 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i2 = uInt17 & 255;
            if (i2 != 88) {
                if (i2 == 76) {
                    cVar.skip(4L);
                    return (cVar.getUInt8() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
            cVar.skip(4L);
            short uInt10 = cVar.getUInt8();
            if ((uInt10 & 2) != 0) {
                return ImageHeaderParser.ImageType.ANIMATED_WEBP;
            }
            if ((uInt10 & 16) != 0) {
                return ImageHeaderParser.ImageType.WEBP_A;
            }
            return ImageHeaderParser.ImageType.WEBP;
        } catch (c.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int getOrientation(@kya ByteBuffer byteBuffer, @kya v60 v60Var) throws IOException {
        return getOrientation(new a((ByteBuffer) zpc.checkNotNull(byteBuffer)), (v60) zpc.checkNotNull(v60Var));
    }

    private static int parseExifSegment(b bVar) {
        ByteOrder byteOrder;
        short sA = bVar.a(6);
        if (sA != 18761) {
            if (sA != 19789 && Log.isLoggable(b, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unknown endianness = ");
                sb.append((int) sA);
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.d(byteOrder);
        int iB = bVar.b(10) + 6;
        short sA2 = bVar.a(iB);
        for (int i2 = 0; i2 < sA2; i2++) {
            int iCalcTagOffset = calcTagOffset(iB, i2);
            short sA3 = bVar.a(iCalcTagOffset);
            if (sA3 == 274) {
                short sA4 = bVar.a(iCalcTagOffset + 2);
                if (sA4 >= 1 && sA4 <= 12) {
                    int iB2 = bVar.b(iCalcTagOffset + 4);
                    if (iB2 < 0) {
                        Log.isLoggable(b, 3);
                    } else {
                        if (Log.isLoggable(b, 3)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Got tagIndex=");
                            sb2.append(i2);
                            sb2.append(" tagType=");
                            sb2.append((int) sA3);
                            sb2.append(" formatCode=");
                            sb2.append((int) sA4);
                            sb2.append(" componentCount=");
                            sb2.append(iB2);
                        }
                        int i3 = iB2 + o[sA4];
                        if (i3 > 4) {
                            if (Log.isLoggable(b, 3)) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Got byte count > 4, not orientation, continuing, formatCode=");
                                sb3.append((int) sA4);
                            }
                        } else {
                            int i4 = iCalcTagOffset + 8;
                            if (i4 >= 0 && i4 <= bVar.c()) {
                                if (i3 >= 0 && i3 + i4 <= bVar.c()) {
                                    return bVar.a(i4);
                                }
                                if (Log.isLoggable(b, 3)) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("Illegal number of bytes for TI tag data tagType=");
                                    sb4.append((int) sA3);
                                }
                            } else if (Log.isLoggable(b, 3)) {
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("Illegal tagValueOffset=");
                                sb5.append(i4);
                                sb5.append(" tagType=");
                                sb5.append((int) sA3);
                            }
                        }
                    }
                } else if (Log.isLoggable(b, 3)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("Got invalid format code = ");
                    sb6.append((int) sA4);
                }
            }
        }
        return -1;
    }

    private int getOrientation(c cVar, v60 v60Var) throws IOException {
        try {
            int uInt16 = cVar.getUInt16();
            if (!handles(uInt16)) {
                if (Log.isLoggable(b, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parser doesn't handle magic number: ");
                    sb.append(uInt16);
                }
                return -1;
            }
            int iMoveToExifSegmentAndGetLength = moveToExifSegmentAndGetLength(cVar);
            if (iMoveToExifSegmentAndGetLength == -1) {
                Log.isLoggable(b, 3);
                return -1;
            }
            byte[] bArr = (byte[]) v60Var.get(iMoveToExifSegmentAndGetLength, byte[].class);
            try {
                return parseExifSegment(cVar, bArr, iMoveToExifSegmentAndGetLength);
            } finally {
                v60Var.put(bArr);
            }
        } catch (c.a unused) {
            return -1;
        }
    }
}
