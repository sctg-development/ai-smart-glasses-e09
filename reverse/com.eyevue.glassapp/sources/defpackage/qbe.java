package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class qbe {
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 2192;
    public static final int i = 2816;
    public static final int j = 2817;
    public static final int k = 2819;
    public static final int l = 2820;
    public static final String m = "SefReader";
    public static final int n = 1397048916;
    public static final int o = 12;
    public static final int p = 8;
    public static final int q = 12;
    public static final dcf r = dcf.on(':');
    public static final dcf s = dcf.on('*');
    public final List<a> a = new ArrayList();
    public int b = 0;
    public int c;

    public static final class a {
        public final int a;
        public final long b;
        public final int c;

        public a(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    private void checkForSefData(q85 q85Var, jnc jncVar) throws IOException {
        o0c o0cVar = new o0c(8);
        q85Var.readFully(o0cVar.getData(), 0, 8);
        this.c = o0cVar.readLittleEndianInt() + 8;
        if (o0cVar.readInt() != 1397048916) {
            jncVar.a = 0L;
        } else {
            jncVar.a = q85Var.getPosition() - ((long) (this.c - 12));
            this.b = 2;
        }
    }

    private static int nameToDataType(String str) throws b1c {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return h;
            case "Super_SlowMotion_Edit_Data":
                return k;
            case "Super_SlowMotion_Data":
                return i;
            case "Super_SlowMotion_Deflickering_On":
                return l;
            case "Super_SlowMotion_BGM":
                return j;
            default:
                throw b1c.createForMalformedContainer("Invalid SEF name", null);
        }
    }

    private void readSdrs(q85 q85Var, jnc jncVar) throws IOException {
        long length = q85Var.getLength();
        int i2 = this.c - 20;
        o0c o0cVar = new o0c(i2);
        q85Var.readFully(o0cVar.getData(), 0, i2);
        for (int i3 = 0; i3 < i2 / 12; i3++) {
            o0cVar.skipBytes(2);
            short littleEndianShort = o0cVar.readLittleEndianShort();
            if (littleEndianShort == 2192 || littleEndianShort == 2816 || littleEndianShort == 2817 || littleEndianShort == 2819 || littleEndianShort == 2820) {
                this.a.add(new a(littleEndianShort, (length - ((long) this.c)) - ((long) o0cVar.readLittleEndianInt()), o0cVar.readLittleEndianInt()));
            } else {
                o0cVar.skipBytes(8);
            }
        }
        if (this.a.isEmpty()) {
            jncVar.a = 0L;
        } else {
            this.b = 3;
            jncVar.a = this.a.get(0).b;
        }
    }

    private void readSefData(q85 q85Var, List<ada.a> list) throws IOException {
        long position = q85Var.getPosition();
        int length = (int) ((q85Var.getLength() - q85Var.getPosition()) - ((long) this.c));
        o0c o0cVar = new o0c(length);
        q85Var.readFully(o0cVar.getData(), 0, length);
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            a aVar = this.a.get(i2);
            o0cVar.setPosition((int) (aVar.b - position));
            o0cVar.skipBytes(4);
            int littleEndianInt = o0cVar.readLittleEndianInt();
            int iNameToDataType = nameToDataType(o0cVar.readString(littleEndianInt));
            int i3 = aVar.c - (littleEndianInt + 8);
            if (iNameToDataType == 2192) {
                list.add(readSlowMotionData(o0cVar, i3));
            } else if (iNameToDataType != 2816 && iNameToDataType != 2817 && iNameToDataType != 2819 && iNameToDataType != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static i5f readSlowMotionData(o0c o0cVar, int i2) throws b1c {
        ArrayList arrayList = new ArrayList();
        List<String> listSplitToList = s.splitToList(o0cVar.readString(i2));
        for (int i3 = 0; i3 < listSplitToList.size(); i3++) {
            List<String> listSplitToList2 = r.splitToList(listSplitToList.get(i3));
            if (listSplitToList2.size() != 3) {
                throw b1c.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new i5f.a(Long.parseLong(listSplitToList2.get(0)), Long.parseLong(listSplitToList2.get(1)), 1 << (Integer.parseInt(listSplitToList2.get(2)) - 1)));
            } catch (NumberFormatException e2) {
                throw b1c.createForMalformedContainer(null, e2);
            }
        }
        return new i5f(arrayList);
    }

    public int read(q85 q85Var, jnc jncVar, List<ada.a> list) throws IOException {
        int i2 = this.b;
        long j2 = 0;
        if (i2 == 0) {
            long length = q85Var.getLength();
            if (length != -1 && length >= 8) {
                j2 = length - 8;
            }
            jncVar.a = j2;
            this.b = 1;
        } else if (i2 == 1) {
            checkForSefData(q85Var, jncVar);
        } else if (i2 == 2) {
            readSdrs(q85Var, jncVar);
        } else {
            if (i2 != 3) {
                throw new IllegalStateException();
            }
            readSefData(q85Var, list);
            jncVar.a = 0L;
        }
        return 1;
    }

    public void reset() {
        this.a.clear();
        this.b = 0;
    }
}
