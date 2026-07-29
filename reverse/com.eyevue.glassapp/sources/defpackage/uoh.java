package defpackage;

import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class uoh {
    public static final String a = "WavHeaderReader";
    public static final byte[] b = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] c = {0, 0, 33, 7, -45, 17, -122, BuiltinOptions.FillOptions, -56, b15.p7, b15.w7, 0, 0, 0};

    public static final class a {
        public static final int c = 8;
        public final int a;
        public final long b;

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static a peek(q85 q85Var, o0c o0cVar) throws IOException {
            q85Var.peekFully(o0cVar.getData(), 0, 8);
            o0cVar.setPosition(0);
            return new a(o0cVar.readInt(), o0cVar.readLittleEndianUnsignedInt());
        }
    }

    private uoh() {
    }

    public static boolean checkFileType(q85 q85Var) throws IOException {
        o0c o0cVar = new o0c(8);
        int i = a.peek(q85Var, o0cVar).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        q85Var.peekFully(o0cVar.getData(), 0, 4);
        o0cVar.setPosition(0);
        int i2 = o0cVar.readInt();
        if (i2 == 1463899717) {
            return true;
        }
        q49.e(a, "Unsupported form type: " + i2);
        return false;
    }

    public static toh readFormat(q85 q85Var) throws IOException {
        byte[] bArr;
        o0c o0cVar = new o0c(16);
        a aVarSkipToChunk = skipToChunk(woh.c, q85Var, o0cVar);
        r80.checkState(aVarSkipToChunk.b >= 16);
        q85Var.peekFully(o0cVar.getData(), 0, 16);
        o0cVar.setPosition(0);
        int littleEndianUnsignedShort = o0cVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort2 = o0cVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedIntToInt = o0cVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedIntToInt2 = o0cVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedShort3 = o0cVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort4 = o0cVar.readLittleEndianUnsignedShort();
        int i = ((int) aVarSkipToChunk.b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            q85Var.peekFully(bArr2, 0, i);
            if (littleEndianUnsignedShort == 65534 && i == 24) {
                o0c o0cVar2 = new o0c(bArr2);
                o0cVar2.readLittleEndianUnsignedShort();
                int littleEndianUnsignedShort5 = o0cVar2.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort5 != 0 && littleEndianUnsignedShort5 != littleEndianUnsignedShort4) {
                    throw b1c.createForUnsupportedContainerFeature("validBits ( " + littleEndianUnsignedShort5 + ")  != bitsPerSample( " + littleEndianUnsignedShort4 + ") are not supported");
                }
                int littleEndianUnsignedIntToInt3 = o0cVar2.readLittleEndianUnsignedIntToInt();
                if ((littleEndianUnsignedIntToInt3 >> 18) != 0) {
                    throw b1c.createForUnsupportedContainerFeature("invalid channel mask " + littleEndianUnsignedIntToInt3);
                }
                if (littleEndianUnsignedIntToInt3 != 0 && Integer.bitCount(littleEndianUnsignedIntToInt3) != littleEndianUnsignedShort2) {
                    throw b1c.createForUnsupportedContainerFeature("invalid number of channels (" + Integer.bitCount(littleEndianUnsignedIntToInt3) + ") in channel mask " + littleEndianUnsignedIntToInt3);
                }
                littleEndianUnsignedShort = o0cVar2.readLittleEndianUnsignedShort();
                byte[] bArr3 = new byte[14];
                o0cVar2.readBytes(bArr3, 0, 14);
                if (!Arrays.equals(bArr3, b) && !Arrays.equals(bArr3, c)) {
                    throw b1c.createForUnsupportedContainerFeature("invalid wav format extension guid");
                }
            }
            bArr = bArr2;
        } else {
            bArr = x8h.f;
        }
        int i2 = littleEndianUnsignedShort;
        q85Var.skipFully((int) (q85Var.getPeekPosition() - q85Var.getPosition()));
        return new toh(i2, littleEndianUnsignedShort2, littleEndianUnsignedIntToInt, littleEndianUnsignedIntToInt2, littleEndianUnsignedShort3, littleEndianUnsignedShort4, bArr);
    }

    public static long readRf64SampleDataSize(q85 q85Var) throws IOException {
        o0c o0cVar = new o0c(8);
        a aVarPeek = a.peek(q85Var, o0cVar);
        if (aVarPeek.a != 1685272116) {
            q85Var.resetPeekPosition();
            return -1L;
        }
        q85Var.advancePeekPosition(8);
        o0cVar.setPosition(0);
        q85Var.peekFully(o0cVar.getData(), 0, 8);
        long littleEndianLong = o0cVar.readLittleEndianLong();
        q85Var.skipFully(((int) aVarPeek.b) + 8);
        return littleEndianLong;
    }

    private static a skipToChunk(int i, q85 q85Var, o0c o0cVar) throws IOException {
        a aVarPeek = a.peek(q85Var, o0cVar);
        while (aVarPeek.a != i) {
            q49.w(a, "Ignoring unknown WAV chunk: " + aVarPeek.a);
            long j = aVarPeek.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw b1c.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + aVarPeek.a);
            }
            q85Var.skipFully((int) j2);
            aVarPeek = a.peek(q85Var, o0cVar);
        }
        return aVarPeek;
    }

    public static Pair<Long, Long> skipToSampleData(q85 q85Var) throws IOException {
        q85Var.resetPeekPosition();
        a aVarSkipToChunk = skipToChunk(1684108385, q85Var, new o0c(8));
        q85Var.skipFully(8);
        return Pair.create(Long.valueOf(q85Var.getPosition()), Long.valueOf(aVarSkipToChunk.b));
    }
}
