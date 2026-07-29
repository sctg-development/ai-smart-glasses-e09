package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class kr1 {
    public static final String a = "CeaUtil";
    public static final int b = 1195456820;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 181;
    public static final int f = 49;
    public static final int g = 47;

    private kr1() {
    }

    public static void consume(long j, o0c o0cVar, rgg[] rggVarArr) {
        while (true) {
            if (o0cVar.bytesLeft() <= 1) {
                return;
            }
            int non255TerminatedValue = readNon255TerminatedValue(o0cVar);
            int non255TerminatedValue2 = readNon255TerminatedValue(o0cVar);
            int position = o0cVar.getPosition() + non255TerminatedValue2;
            if (non255TerminatedValue2 == -1 || non255TerminatedValue2 > o0cVar.bytesLeft()) {
                q49.w(a, "Skipping remainder of malformed SEI NAL unit.");
                position = o0cVar.limit();
            } else if (non255TerminatedValue == 4 && non255TerminatedValue2 >= 8) {
                int unsignedByte = o0cVar.readUnsignedByte();
                int unsignedShort = o0cVar.readUnsignedShort();
                int i = unsignedShort == 49 ? o0cVar.readInt() : 0;
                int unsignedByte2 = o0cVar.readUnsignedByte();
                if (unsignedShort == 47) {
                    o0cVar.skipBytes(1);
                }
                boolean z = unsignedByte == 181 && (unsignedShort == 49 || unsignedShort == 47) && unsignedByte2 == 3;
                if (unsignedShort == 49) {
                    z &= i == 1195456820;
                }
                if (z) {
                    consumeCcData(j, o0cVar, rggVarArr);
                }
            }
            o0cVar.setPosition(position);
        }
    }

    public static void consumeCcData(long j, o0c o0cVar, rgg[] rggVarArr) {
        int unsignedByte = o0cVar.readUnsignedByte();
        if ((unsignedByte & 64) != 0) {
            o0cVar.skipBytes(1);
            int i = (unsignedByte & 31) * 3;
            int position = o0cVar.getPosition();
            for (rgg rggVar : rggVarArr) {
                o0cVar.setPosition(position);
                rggVar.sampleData(o0cVar, i);
                r80.checkState(j != ij1.b);
                rggVar.sampleMetadata(j, 1, i, 0, null);
            }
        }
    }

    private static int readNon255TerminatedValue(o0c o0cVar) {
        int i = 0;
        while (o0cVar.bytesLeft() != 0) {
            int unsignedByte = o0cVar.readUnsignedByte();
            i += unsignedByte;
            if (unsignedByte != 255) {
                return i;
            }
        }
        return -1;
    }
}
