package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class wp5 {
    public static final int a = 5;
    public static final int b = 5;
    public static final int c = 10;
    public static final int d = 13;
    public static final int e = 15;
    public static final int f = 20;
    public static final int g = 25;
    public static final int h = 30;
    public static final int i = 37;
    public static final int j = 45;
    public static final int k = 50;
    public static final int l = 53;
    public static final int m = 55;
    public static final int n = 60;
    public static final int o = 2;
    public static final wp5 p = new wp5();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fah.c.values().length];
            a = iArr;
            try {
                iArr[fah.c.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fah.c.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[fah.c.DOUBLE_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[fah.c.INTEGER_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[fah.c.TIMESTAMP_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[fah.c.STRING_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[fah.c.BYTES_VALUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[fah.c.REFERENCE_VALUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[fah.c.GEO_POINT_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[fah.c.MAP_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[fah.c.ARRAY_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private wp5() {
    }

    private void writeIndexArray(k70 k70Var, u64 u64Var) {
        writeValueTypeLabel(u64Var, 50);
        Iterator<fah> it = k70Var.getValuesList().iterator();
        while (it.hasNext()) {
            writeIndexValueAux(it.next(), u64Var);
        }
    }

    private void writeIndexEntityRef(String str, u64 u64Var) {
        writeValueTypeLabel(u64Var, 37);
        iod iodVarFromString = iod.fromString(str);
        int length = iodVarFromString.length();
        for (int i2 = 5; i2 < length; i2++) {
            String segment = iodVarFromString.getSegment(i2);
            writeValueTypeLabel(u64Var, 60);
            writeUnlabeledIndexString(segment, u64Var);
        }
    }

    private void writeIndexMap(fg9 fg9Var, u64 u64Var) {
        writeValueTypeLabel(u64Var, 55);
        for (Map.Entry<String, fah> entry : fg9Var.getFieldsMap().entrySet()) {
            String key = entry.getKey();
            fah value = entry.getValue();
            writeIndexString(key, u64Var);
            writeIndexValueAux(value, u64Var);
        }
    }

    private void writeIndexString(String str, u64 u64Var) {
        writeValueTypeLabel(u64Var, 25);
        writeUnlabeledIndexString(str, u64Var);
    }

    private void writeIndexValueAux(fah fahVar, u64 u64Var) {
        switch (a.a[fahVar.getValueTypeCase().ordinal()]) {
            case 1:
                writeValueTypeLabel(u64Var, 5);
                return;
            case 2:
                writeValueTypeLabel(u64Var, 10);
                u64Var.writeLong(fahVar.getBooleanValue() ? 1L : 0L);
                return;
            case 3:
                double doubleValue = fahVar.getDoubleValue();
                if (Double.isNaN(doubleValue)) {
                    writeValueTypeLabel(u64Var, 13);
                    return;
                }
                writeValueTypeLabel(u64Var, 15);
                if (doubleValue == -0.0d) {
                    u64Var.writeDouble(0.0d);
                    return;
                } else {
                    u64Var.writeDouble(doubleValue);
                    return;
                }
            case 4:
                writeValueTypeLabel(u64Var, 15);
                u64Var.writeDouble(fahVar.getIntegerValue());
                return;
            case 5:
                scg timestampValue = fahVar.getTimestampValue();
                writeValueTypeLabel(u64Var, 20);
                u64Var.writeLong(timestampValue.getSeconds());
                u64Var.writeLong(timestampValue.getNanos());
                return;
            case 6:
                writeIndexString(fahVar.getStringValue(), u64Var);
                writeTruncationMarker(u64Var);
                return;
            case 7:
                writeValueTypeLabel(u64Var, 30);
                u64Var.writeBytes(fahVar.getBytesValue());
                writeTruncationMarker(u64Var);
                return;
            case 8:
                writeIndexEntityRef(fahVar.getReferenceValue(), u64Var);
                return;
            case 9:
                ph8 geoPointValue = fahVar.getGeoPointValue();
                writeValueTypeLabel(u64Var, 45);
                u64Var.writeDouble(geoPointValue.getLatitude());
                u64Var.writeDouble(geoPointValue.getLongitude());
                return;
            case 10:
                if (wah.isMaxValue(fahVar)) {
                    writeValueTypeLabel(u64Var, Integer.MAX_VALUE);
                    return;
                } else if (wah.isVectorValue(fahVar)) {
                    writeIndexVector(fahVar.getMapValue(), u64Var);
                    return;
                } else {
                    writeIndexMap(fahVar.getMapValue(), u64Var);
                    writeTruncationMarker(u64Var);
                    return;
                }
            case 11:
                writeIndexArray(fahVar.getArrayValue(), u64Var);
                writeTruncationMarker(u64Var);
                return;
            default:
                throw new IllegalArgumentException("unknown index value type " + fahVar.getValueTypeCase());
        }
    }

    private void writeIndexVector(fg9 fg9Var, u64 u64Var) {
        Map<String, fah> fieldsMap = fg9Var.getFieldsMap();
        writeValueTypeLabel(u64Var, 53);
        int valuesCount = fieldsMap.get("value").getArrayValue().getValuesCount();
        writeValueTypeLabel(u64Var, 15);
        u64Var.writeLong(valuesCount);
        writeIndexString("value", u64Var);
        writeIndexValueAux(fieldsMap.get("value"), u64Var);
    }

    private void writeTruncationMarker(u64 u64Var) {
        u64Var.writeLong(2L);
    }

    private void writeUnlabeledIndexString(String str, u64 u64Var) {
        u64Var.writeString(str);
    }

    private void writeValueTypeLabel(u64 u64Var, int i2) {
        u64Var.writeLong(i2);
    }

    public void writeIndexValue(fah fahVar, u64 u64Var) {
        writeIndexValueAux(fahVar, u64Var);
        u64Var.writeInfinity();
    }
}
