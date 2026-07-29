package defpackage;

import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class v0d {
    public static final String a = "PsshAtomUtil";

    public static final class a {
        public final UUID a;
        public final int b;
        public final byte[] c;

        @l1b
        public final UUID[] d;

        public a(UUID uuid, int i, byte[] bArr, @l1b UUID[] uuidArr) {
            this.a = uuid;
            this.b = i;
            this.c = bArr;
            this.d = uuidArr;
        }
    }

    private v0d() {
    }

    public static byte[] buildPsshAtom(UUID uuid, @l1b byte[] bArr) {
        return buildPsshAtom(uuid, null, bArr);
    }

    public static boolean isPsshAtom(byte[] bArr) {
        return parsePsshAtom(bArr) != null;
    }

    @l1b
    public static a parsePsshAtom(byte[] bArr) {
        UUID[] uuidArr;
        o0c o0cVar = new o0c(bArr);
        if (o0cVar.limit() < 32) {
            return null;
        }
        o0cVar.setPosition(0);
        int iBytesLeft = o0cVar.bytesLeft();
        int i = o0cVar.readInt();
        if (i != iBytesLeft) {
            q49.w(a, "Advertised atom size (" + i + ") does not match buffer size: " + iBytesLeft);
            return null;
        }
        int i2 = o0cVar.readInt();
        if (i2 != 1886614376) {
            q49.w(a, "Atom type is not pssh: " + i2);
            return null;
        }
        int fullBoxVersion = ya1.parseFullBoxVersion(o0cVar.readInt());
        if (fullBoxVersion > 1) {
            q49.w(a, "Unsupported pssh version: " + fullBoxVersion);
            return null;
        }
        UUID uuid = new UUID(o0cVar.readLong(), o0cVar.readLong());
        if (fullBoxVersion == 1) {
            int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
            uuidArr = new UUID[unsignedIntToInt];
            for (int i3 = 0; i3 < unsignedIntToInt; i3++) {
                uuidArr[i3] = new UUID(o0cVar.readLong(), o0cVar.readLong());
            }
        } else {
            uuidArr = null;
        }
        int unsignedIntToInt2 = o0cVar.readUnsignedIntToInt();
        int iBytesLeft2 = o0cVar.bytesLeft();
        if (unsignedIntToInt2 == iBytesLeft2) {
            byte[] bArr2 = new byte[unsignedIntToInt2];
            o0cVar.readBytes(bArr2, 0, unsignedIntToInt2);
            return new a(uuid, fullBoxVersion, bArr2, uuidArr);
        }
        q49.w(a, "Atom data size (" + unsignedIntToInt2 + ") does not match the bytes left: " + iBytesLeft2);
        return null;
    }

    @l1b
    public static byte[] parseSchemeSpecificData(byte[] bArr, UUID uuid) {
        a psshAtom = parsePsshAtom(bArr);
        if (psshAtom == null) {
            return null;
        }
        if (uuid.equals(psshAtom.a)) {
            return psshAtom.c;
        }
        q49.w(a, "UUID mismatch. Expected: " + uuid + ", got: " + psshAtom.a + ".");
        return null;
    }

    @l1b
    public static UUID parseUuid(byte[] bArr) {
        a psshAtom = parsePsshAtom(bArr);
        if (psshAtom == null) {
            return null;
        }
        return psshAtom.a;
    }

    public static int parseVersion(byte[] bArr) {
        a psshAtom = parsePsshAtom(bArr);
        if (psshAtom == null) {
            return -1;
        }
        return psshAtom.b;
    }

    public static byte[] buildPsshAtom(UUID uuid, @l1b UUID[] uuidArr, @l1b byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(pka.I0);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }
}
