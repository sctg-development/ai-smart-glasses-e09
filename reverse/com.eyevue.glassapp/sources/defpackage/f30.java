package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class f30 extends wwe {
    public static final int a = 2;
    public static final int b = 21;
    public static final int c = 3;
    public static final int d = 116;

    @l1b
    private static ada parseAit(n0c n0cVar) {
        n0cVar.skipBits(12);
        int bytePosition = (n0cVar.getBytePosition() + n0cVar.readBits(12)) - 4;
        n0cVar.skipBits(44);
        n0cVar.skipBytes(n0cVar.readBits(12));
        n0cVar.skipBits(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String bytesAsString = null;
            if (n0cVar.getBytePosition() >= bytePosition) {
                break;
            }
            n0cVar.skipBits(48);
            int bits = n0cVar.readBits(8);
            n0cVar.skipBits(4);
            int bytePosition2 = n0cVar.getBytePosition() + n0cVar.readBits(12);
            String bytesAsString2 = null;
            while (n0cVar.getBytePosition() < bytePosition2) {
                int bits2 = n0cVar.readBits(8);
                int bits3 = n0cVar.readBits(8);
                int bytePosition3 = n0cVar.getBytePosition() + bits3;
                if (bits2 == 2) {
                    int bits4 = n0cVar.readBits(16);
                    n0cVar.skipBits(8);
                    if (bits4 == 3) {
                        while (n0cVar.getBytePosition() < bytePosition3) {
                            bytesAsString = n0cVar.readBytesAsString(n0cVar.readBits(8), StandardCharsets.US_ASCII);
                            int bits5 = n0cVar.readBits(8);
                            for (int i = 0; i < bits5; i++) {
                                n0cVar.skipBytes(n0cVar.readBits(8));
                            }
                        }
                    }
                } else if (bits2 == 21) {
                    bytesAsString2 = n0cVar.readBytesAsString(bits3, StandardCharsets.US_ASCII);
                }
                n0cVar.setPosition(bytePosition3 * 8);
            }
            n0cVar.setPosition(bytePosition2 * 8);
            if (bytesAsString != null && bytesAsString2 != null) {
                arrayList.add(new e30(bits, bytesAsString + bytesAsString2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ada(arrayList);
    }

    @Override // defpackage.wwe
    @l1b
    public ada a(tda tdaVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return parseAit(new n0c(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
