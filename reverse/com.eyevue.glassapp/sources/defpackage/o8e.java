package defpackage;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class o8e extends uwf {
    public static final String e = "onMetaData";
    public static final String f = "duration";
    public static final String g = "keyframes";
    public static final String h = "filepositions";
    public static final String i = "times";
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 8;
    public static final int o = 9;
    public static final int p = 10;
    public static final int q = 11;
    public long b;
    public long[] c;
    public long[] d;

    public o8e() {
        super(new b74());
        this.b = ij1.b;
        this.c = new long[0];
        this.d = new long[0];
    }

    private static Boolean readAmfBoolean(o0c o0cVar) {
        return Boolean.valueOf(o0cVar.readUnsignedByte() == 1);
    }

    @l1b
    private static Object readAmfData(o0c o0cVar, int i2) {
        if (i2 == 0) {
            return readAmfDouble(o0cVar);
        }
        if (i2 == 1) {
            return readAmfBoolean(o0cVar);
        }
        if (i2 == 2) {
            return readAmfString(o0cVar);
        }
        if (i2 == 3) {
            return readAmfObject(o0cVar);
        }
        if (i2 == 8) {
            return readAmfEcmaArray(o0cVar);
        }
        if (i2 == 10) {
            return readAmfStrictArray(o0cVar);
        }
        if (i2 != 11) {
            return null;
        }
        return readAmfDate(o0cVar);
    }

    private static Date readAmfDate(o0c o0cVar) {
        Date date = new Date((long) readAmfDouble(o0cVar).doubleValue());
        o0cVar.skipBytes(2);
        return date;
    }

    private static Double readAmfDouble(o0c o0cVar) {
        return Double.valueOf(Double.longBitsToDouble(o0cVar.readLong()));
    }

    private static HashMap<String, Object> readAmfEcmaArray(o0c o0cVar) {
        int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
        HashMap<String, Object> map = new HashMap<>(unsignedIntToInt);
        for (int i2 = 0; i2 < unsignedIntToInt; i2++) {
            String amfString = readAmfString(o0cVar);
            Object amfData = readAmfData(o0cVar, readAmfType(o0cVar));
            if (amfData != null) {
                map.put(amfString, amfData);
            }
        }
        return map;
    }

    private static HashMap<String, Object> readAmfObject(o0c o0cVar) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String amfString = readAmfString(o0cVar);
            int amfType = readAmfType(o0cVar);
            if (amfType == 9) {
                return map;
            }
            Object amfData = readAmfData(o0cVar, amfType);
            if (amfData != null) {
                map.put(amfString, amfData);
            }
        }
    }

    private static ArrayList<Object> readAmfStrictArray(o0c o0cVar) {
        int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
        ArrayList<Object> arrayList = new ArrayList<>(unsignedIntToInt);
        for (int i2 = 0; i2 < unsignedIntToInt; i2++) {
            Object amfData = readAmfData(o0cVar, readAmfType(o0cVar));
            if (amfData != null) {
                arrayList.add(amfData);
            }
        }
        return arrayList;
    }

    private static String readAmfString(o0c o0cVar) {
        int unsignedShort = o0cVar.readUnsignedShort();
        int position = o0cVar.getPosition();
        o0cVar.skipBytes(unsignedShort);
        return new String(o0cVar.getData(), position, unsignedShort);
    }

    private static int readAmfType(o0c o0cVar) {
        return o0cVar.readUnsignedByte();
    }

    @Override // defpackage.uwf
    public boolean a(o0c o0cVar) {
        return true;
    }

    @Override // defpackage.uwf
    public boolean b(o0c o0cVar, long j2) {
        if (readAmfType(o0cVar) != 2 || !e.equals(readAmfString(o0cVar)) || o0cVar.bytesLeft() == 0 || readAmfType(o0cVar) != 8) {
            return false;
        }
        HashMap<String, Object> amfEcmaArray = readAmfEcmaArray(o0cVar);
        Object obj = amfEcmaArray.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = amfEcmaArray.get(g);
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get(h);
            Object obj4 = map.get(i);
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.c = new long[size];
                this.d = new long[size];
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj5 = list.get(i2);
                    Object obj6 = list2.get(i2);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.c = new long[0];
                        this.d = new long[0];
                        break;
                    }
                    this.c[i2] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.d[i2] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long getDurationUs() {
        return this.b;
    }

    public long[] getKeyFrameTagPositions() {
        return this.d;
    }

    public long[] getKeyFrameTimesUs() {
        return this.c;
    }

    @Override // defpackage.uwf
    public void seek() {
    }
}
