package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class t5f {
    public static final int a = -1;
    public static final int b = 0;
    public static final int c = 7;
    public static final int d = 9;
    public static final int e = 12;
    public static final int f = 13;
    public static final int g = 21;
    public static final int h = 22;
    public static final int i = 23;

    private t5f() {
    }

    private static int getCaptureFrameRate(int i2, o0c o0cVar, int i3) {
        if (i2 == 12) {
            return 240;
        }
        if (i2 == 13) {
            return 120;
        }
        if (i2 == 21 && o0cVar.bytesLeft() >= 8 && o0cVar.getPosition() + 8 <= i3) {
            int i4 = o0cVar.readInt();
            int i5 = o0cVar.readInt();
            if (i4 >= 12 && i5 == 1936877170) {
                return o0cVar.readUnsignedFixedPoint1616();
            }
        }
        return ij1.f;
    }

    @l1b
    public static ada parseSmta(o0c o0cVar, int i2) {
        o0cVar.skipBytes(12);
        while (o0cVar.getPosition() < i2) {
            int position = o0cVar.getPosition();
            int i3 = o0cVar.readInt();
            if (o0cVar.readInt() == 1935766900) {
                if (i3 < 16) {
                    return null;
                }
                o0cVar.skipBytes(4);
                int i4 = -1;
                int i5 = 0;
                for (int i6 = 0; i6 < 2; i6++) {
                    int unsignedByte = o0cVar.readUnsignedByte();
                    int unsignedByte2 = o0cVar.readUnsignedByte();
                    if (unsignedByte == 0) {
                        i4 = unsignedByte2;
                    } else if (unsignedByte == 1) {
                        i5 = unsignedByte2;
                    }
                }
                int captureFrameRate = getCaptureFrameRate(i4, o0cVar, i2);
                if (captureFrameRate == -2147483647) {
                    return null;
                }
                return new ada(new u5f(captureFrameRate, i5));
            }
            o0cVar.setPosition(position + i3);
        }
        return null;
    }
}
