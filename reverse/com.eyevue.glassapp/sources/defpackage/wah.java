package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class wah {
    public static fah A = null;
    public static fah B = null;
    public static fah C = null;
    public static fah D = null;
    public static fah E = null;
    public static final String a = "__type__";
    public static final fah b = fah.newBuilder().setDoubleValue(Double.NaN).build();
    public static final fah c;
    public static final fah d;
    public static final fah e;
    public static final fah f;
    public static final fah g;
    public static final String h = "value";
    public static final fah i;
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 4;
    public static final int o = 5;
    public static final int p = 6;
    public static final int q = 7;
    public static final int r = 8;
    public static final int s = 9;
    public static final int t = 10;
    public static final int u = 11;
    public static final int v = Integer.MAX_VALUE;
    public static fah w;
    public static fah x;
    public static fah y;
    public static fah z;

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
                a[fah.c.INTEGER_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[fah.c.DOUBLE_VALUE.ordinal()] = 4;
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
                a[fah.c.ARRAY_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[fah.c.MAP_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    static {
        fah fahVarBuild = fah.newBuilder().setNullValue(f1b.NULL_VALUE).build();
        c = fahVarBuild;
        d = fahVarBuild;
        fah fahVarBuild2 = fah.newBuilder().setStringValue("__max__").build();
        e = fahVarBuild2;
        f = fah.newBuilder().setMapValue(fg9.newBuilder().putFields("__type__", fahVarBuild2)).build();
        fah fahVarBuild3 = fah.newBuilder().setStringValue("__vector__").build();
        g = fahVarBuild3;
        i = fah.newBuilder().setMapValue(fg9.newBuilder().putFields("__type__", fahVarBuild3).putFields("value", fah.newBuilder().setArrayValue(k70.newBuilder()).build())).build();
        w = fah.newBuilder().setBooleanValue(false).build();
        x = fah.newBuilder().setDoubleValue(Double.NaN).build();
        y = fah.newBuilder().setTimestampValue(scg.newBuilder().setSeconds(Long.MIN_VALUE)).build();
        z = fah.newBuilder().setStringValue("").build();
        A = fah.newBuilder().setBytesValue(ui1.e).build();
        B = refValue(hh3.d, fb4.empty());
        C = fah.newBuilder().setGeoPointValue(ph8.newBuilder().setLatitude(-90.0d).setLongitude(-180.0d)).build();
        D = fah.newBuilder().setArrayValue(k70.getDefaultInstance()).build();
        E = fah.newBuilder().setMapValue(fg9.getDefaultInstance()).build();
    }

    private static boolean arrayEquals(fah fahVar, fah fahVar2) {
        k70 arrayValue = fahVar.getArrayValue();
        k70 arrayValue2 = fahVar2.getArrayValue();
        if (arrayValue.getValuesCount() != arrayValue2.getValuesCount()) {
            return false;
        }
        for (int i2 = 0; i2 < arrayValue.getValuesCount(); i2++) {
            if (!equals(arrayValue.getValues(i2), arrayValue2.getValues(i2))) {
                return false;
            }
        }
        return true;
    }

    public static String canonicalId(fah fahVar) {
        StringBuilder sb = new StringBuilder();
        canonifyValue(sb, fahVar);
        return sb.toString();
    }

    private static void canonifyArray(StringBuilder sb, k70 k70Var) {
        sb.append("[");
        for (int i2 = 0; i2 < k70Var.getValuesCount(); i2++) {
            canonifyValue(sb, k70Var.getValues(i2));
            if (i2 != k70Var.getValuesCount() - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
    }

    private static void canonifyGeoPoint(StringBuilder sb, ph8 ph8Var) {
        sb.append(String.format("geo(%s,%s)", Double.valueOf(ph8Var.getLatitude()), Double.valueOf(ph8Var.getLongitude())));
    }

    private static void canonifyObject(StringBuilder sb, fg9 fg9Var) {
        ArrayList<String> arrayList = new ArrayList(fg9Var.getFieldsMap().keySet());
        Collections.sort(arrayList);
        sb.append("{");
        boolean z2 = true;
        for (String str : arrayList) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(",");
            }
            sb.append(str);
            sb.append(j9h.c);
            canonifyValue(sb, fg9Var.getFieldsOrThrow(str));
        }
        sb.append(qqh.e);
    }

    private static void canonifyReference(StringBuilder sb, fah fahVar) {
        n80.hardAssert(isReferenceValue(fahVar), "Value should be a ReferenceValue", new Object[0]);
        sb.append(fb4.fromName(fahVar.getReferenceValue()));
    }

    private static void canonifyTimestamp(StringBuilder sb, scg scgVar) {
        sb.append(String.format("time(%s,%s)", Long.valueOf(scgVar.getSeconds()), Integer.valueOf(scgVar.getNanos())));
    }

    private static void canonifyValue(StringBuilder sb, fah fahVar) {
        switch (a.a[fahVar.getValueTypeCase().ordinal()]) {
            case 1:
                sb.append("null");
                return;
            case 2:
                sb.append(fahVar.getBooleanValue());
                return;
            case 3:
                sb.append(fahVar.getIntegerValue());
                return;
            case 4:
                sb.append(fahVar.getDoubleValue());
                return;
            case 5:
                canonifyTimestamp(sb, fahVar.getTimestampValue());
                return;
            case 6:
                sb.append(fahVar.getStringValue());
                return;
            case 7:
                sb.append(v8h.toDebugString(fahVar.getBytesValue()));
                return;
            case 8:
                canonifyReference(sb, fahVar);
                return;
            case 9:
                canonifyGeoPoint(sb, fahVar.getGeoPointValue());
                return;
            case 10:
                canonifyArray(sb, fahVar.getArrayValue());
                return;
            case 11:
                canonifyObject(sb, fahVar.getMapValue());
                return;
            default:
                throw n80.fail("Invalid value type: " + fahVar.getValueTypeCase(), new Object[0]);
        }
    }

    public static int compare(fah fahVar, fah fahVar2) {
        int iTypeOrder = typeOrder(fahVar);
        int iTypeOrder2 = typeOrder(fahVar2);
        if (iTypeOrder != iTypeOrder2) {
            return Integer.compare(iTypeOrder, iTypeOrder2);
        }
        if (iTypeOrder != Integer.MAX_VALUE) {
            switch (iTypeOrder) {
                case 0:
                    break;
                case 1:
                    return v8h.compareBooleans(fahVar.getBooleanValue(), fahVar2.getBooleanValue());
                case 2:
                    return compareNumbers(fahVar, fahVar2);
                case 3:
                    return compareTimestamps(fahVar.getTimestampValue(), fahVar2.getTimestampValue());
                case 4:
                    return compareTimestamps(ale.getLocalWriteTime(fahVar), ale.getLocalWriteTime(fahVar2));
                case 5:
                    return v8h.compareUtf8Strings(fahVar.getStringValue(), fahVar2.getStringValue());
                case 6:
                    return v8h.compareByteStrings(fahVar.getBytesValue(), fahVar2.getBytesValue());
                case 7:
                    return compareReferences(fahVar.getReferenceValue(), fahVar2.getReferenceValue());
                case 8:
                    return compareGeoPoints(fahVar.getGeoPointValue(), fahVar2.getGeoPointValue());
                case 9:
                    return compareArrays(fahVar.getArrayValue(), fahVar2.getArrayValue());
                case 10:
                    return compareVectors(fahVar.getMapValue(), fahVar2.getMapValue());
                case 11:
                    return compareMaps(fahVar.getMapValue(), fahVar2.getMapValue());
                default:
                    throw n80.fail("Invalid value type: " + iTypeOrder, new Object[0]);
            }
        }
        return 0;
    }

    private static int compareArrays(k70 k70Var, k70 k70Var2) {
        int iMin = Math.min(k70Var.getValuesCount(), k70Var2.getValuesCount());
        for (int i2 = 0; i2 < iMin; i2++) {
            int iCompare = compare(k70Var.getValues(i2), k70Var2.getValues(i2));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(k70Var.getValuesCount(), k70Var2.getValuesCount());
    }

    private static int compareGeoPoints(ph8 ph8Var, ph8 ph8Var2) {
        int iCompareDoubles = v8h.compareDoubles(ph8Var.getLatitude(), ph8Var2.getLatitude());
        return iCompareDoubles == 0 ? v8h.compareDoubles(ph8Var.getLongitude(), ph8Var2.getLongitude()) : iCompareDoubles;
    }

    private static int compareMaps(fg9 fg9Var, fg9 fg9Var2) {
        Iterator it = new TreeMap(fg9Var.getFieldsMap()).entrySet().iterator();
        Iterator it2 = new TreeMap(fg9Var2.getFieldsMap()).entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            int iCompareUtf8Strings = v8h.compareUtf8Strings((String) entry.getKey(), (String) entry2.getKey());
            if (iCompareUtf8Strings != 0) {
                return iCompareUtf8Strings;
            }
            int iCompare = compare((fah) entry.getValue(), (fah) entry2.getValue());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return v8h.compareBooleans(it.hasNext(), it2.hasNext());
    }

    private static int compareNumbers(fah fahVar, fah fahVar2) {
        fah.c valueTypeCase = fahVar.getValueTypeCase();
        fah.c cVar = fah.c.DOUBLE_VALUE;
        if (valueTypeCase == cVar) {
            double doubleValue = fahVar.getDoubleValue();
            if (fahVar2.getValueTypeCase() == cVar) {
                return v8h.compareDoubles(doubleValue, fahVar2.getDoubleValue());
            }
            if (fahVar2.getValueTypeCase() == fah.c.INTEGER_VALUE) {
                return v8h.compareMixed(doubleValue, fahVar2.getIntegerValue());
            }
        } else {
            fah.c valueTypeCase2 = fahVar.getValueTypeCase();
            fah.c cVar2 = fah.c.INTEGER_VALUE;
            if (valueTypeCase2 == cVar2) {
                long integerValue = fahVar.getIntegerValue();
                if (fahVar2.getValueTypeCase() == cVar2) {
                    return Long.compare(integerValue, fahVar2.getIntegerValue());
                }
                if (fahVar2.getValueTypeCase() == cVar) {
                    return v8h.compareMixed(fahVar2.getDoubleValue(), integerValue) * (-1);
                }
            }
        }
        throw n80.fail("Unexpected values: %s vs %s", fahVar, fahVar2);
    }

    private static int compareReferences(String str, String str2) {
        String[] strArrSplit = str.split(rc4.b, -1);
        String[] strArrSplit2 = str2.split(rc4.b, -1);
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            int iCompareTo = strArrSplit[i2].compareTo(strArrSplit2[i2]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.compare(strArrSplit.length, strArrSplit2.length);
    }

    private static int compareTimestamps(scg scgVar, scg scgVar2) {
        int iCompare = Long.compare(scgVar.getSeconds(), scgVar2.getSeconds());
        return iCompare != 0 ? iCompare : Integer.compare(scgVar.getNanos(), scgVar2.getNanos());
    }

    private static int compareVectors(fg9 fg9Var, fg9 fg9Var2) {
        Map<String, fah> fieldsMap = fg9Var.getFieldsMap();
        Map<String, fah> fieldsMap2 = fg9Var2.getFieldsMap();
        k70 arrayValue = fieldsMap.get("value").getArrayValue();
        k70 arrayValue2 = fieldsMap2.get("value").getArrayValue();
        int iCompare = Integer.compare(arrayValue.getValuesCount(), arrayValue2.getValuesCount());
        return iCompare != 0 ? iCompare : compareArrays(arrayValue, arrayValue2);
    }

    public static boolean contains(l70 l70Var, fah fahVar) {
        Iterator<fah> it = l70Var.getValuesList().iterator();
        while (it.hasNext()) {
            if (equals(it.next(), fahVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean equals(fah fahVar, fah fahVar2) {
        int iTypeOrder;
        if (fahVar == fahVar2) {
            return true;
        }
        if (fahVar == null || fahVar2 == null || (iTypeOrder = typeOrder(fahVar)) != typeOrder(fahVar2)) {
            return false;
        }
        if (iTypeOrder == 2) {
            return numberEquals(fahVar, fahVar2);
        }
        if (iTypeOrder == 4) {
            return ale.getLocalWriteTime(fahVar).equals(ale.getLocalWriteTime(fahVar2));
        }
        if (iTypeOrder == Integer.MAX_VALUE) {
            return true;
        }
        switch (iTypeOrder) {
            case 9:
                return arrayEquals(fahVar, fahVar2);
            case 10:
            case 11:
                return objectEquals(fahVar, fahVar2);
            default:
                return fahVar.equals(fahVar2);
        }
    }

    public static fah getLowerBound(fah fahVar) {
        switch (a.a[fahVar.getValueTypeCase().ordinal()]) {
            case 1:
                return c;
            case 2:
                return w;
            case 3:
            case 4:
                return x;
            case 5:
                return y;
            case 6:
                return z;
            case 7:
                return A;
            case 8:
                return B;
            case 9:
                return C;
            case 10:
                return D;
            case 11:
                return isVectorValue(fahVar) ? i : E;
            default:
                throw new IllegalArgumentException("Unknown value type: " + fahVar.getValueTypeCase());
        }
    }

    public static fah getUpperBound(fah fahVar) {
        switch (a.a[fahVar.getValueTypeCase().ordinal()]) {
            case 1:
                return w;
            case 2:
                return x;
            case 3:
            case 4:
                return y;
            case 5:
                return z;
            case 6:
                return A;
            case 7:
                return B;
            case 8:
                return C;
            case 9:
                return D;
            case 10:
                return i;
            case 11:
                return isVectorValue(fahVar) ? E : f;
            default:
                throw new IllegalArgumentException("Unknown value type: " + fahVar.getValueTypeCase());
        }
    }

    public static boolean isArray(@l1b fah fahVar) {
        return fahVar != null && fahVar.getValueTypeCase() == fah.c.ARRAY_VALUE;
    }

    public static boolean isDouble(@l1b fah fahVar) {
        return fahVar != null && fahVar.getValueTypeCase() == fah.c.DOUBLE_VALUE;
    }

    public static boolean isInteger(@l1b fah fahVar) {
        return fahVar != null && fahVar.getValueTypeCase() == fah.c.INTEGER_VALUE;
    }

    public static boolean isMapValue(@l1b fah fahVar) {
        return fahVar != null && fahVar.getValueTypeCase() == fah.c.MAP_VALUE;
    }

    public static boolean isMaxValue(fah fahVar) {
        return e.equals(fahVar.getMapValue().getFieldsMap().get("__type__"));
    }

    public static boolean isNanValue(@l1b fah fahVar) {
        return fahVar != null && Double.isNaN(fahVar.getDoubleValue());
    }

    public static boolean isNullValue(@l1b fah fahVar) {
        return fahVar != null && fahVar.getValueTypeCase() == fah.c.NULL_VALUE;
    }

    public static boolean isNumber(@l1b fah fahVar) {
        return isInteger(fahVar) || isDouble(fahVar);
    }

    public static boolean isReferenceValue(@l1b fah fahVar) {
        return fahVar != null && fahVar.getValueTypeCase() == fah.c.REFERENCE_VALUE;
    }

    public static boolean isVectorValue(fah fahVar) {
        return g.equals(fahVar.getMapValue().getFieldsMap().get("__type__"));
    }

    public static int lowerBoundCompare(fah fahVar, boolean z2, fah fahVar2, boolean z3) {
        int iCompare = compare(fahVar, fahVar2);
        if (iCompare != 0) {
            return iCompare;
        }
        if (!z2 || z3) {
            return (z2 || !z3) ? 0 : 1;
        }
        return -1;
    }

    private static boolean numberEquals(fah fahVar, fah fahVar2) {
        fah.c valueTypeCase = fahVar.getValueTypeCase();
        fah.c cVar = fah.c.INTEGER_VALUE;
        if (valueTypeCase == cVar && fahVar2.getValueTypeCase() == cVar) {
            return fahVar.getIntegerValue() == fahVar2.getIntegerValue();
        }
        fah.c valueTypeCase2 = fahVar.getValueTypeCase();
        fah.c cVar2 = fah.c.DOUBLE_VALUE;
        return valueTypeCase2 == cVar2 && fahVar2.getValueTypeCase() == cVar2 && Double.doubleToLongBits(fahVar.getDoubleValue()) == Double.doubleToLongBits(fahVar2.getDoubleValue());
    }

    private static boolean objectEquals(fah fahVar, fah fahVar2) {
        fg9 mapValue = fahVar.getMapValue();
        fg9 mapValue2 = fahVar2.getMapValue();
        if (mapValue.getFieldsCount() != mapValue2.getFieldsCount()) {
            return false;
        }
        for (Map.Entry<String, fah> entry : mapValue.getFieldsMap().entrySet()) {
            if (!equals(entry.getValue(), mapValue2.getFieldsMap().get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static fah refValue(hh3 hh3Var, fb4 fb4Var) {
        return fah.newBuilder().setReferenceValue(String.format("projects/%s/databases/%s/documents/%s", hh3Var.getProjectId(), hh3Var.getDatabaseId(), fb4Var.toString())).build();
    }

    public static int typeOrder(fah fahVar) {
        switch (a.a[fahVar.getValueTypeCase().ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 3;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                if (ale.isServerTimestamp(fahVar)) {
                    return 4;
                }
                if (isMaxValue(fahVar)) {
                    return Integer.MAX_VALUE;
                }
                return isVectorValue(fahVar) ? 10 : 11;
            default:
                throw n80.fail("Invalid value type: " + fahVar.getValueTypeCase(), new Object[0]);
        }
    }

    public static int upperBoundCompare(fah fahVar, boolean z2, fah fahVar2, boolean z3) {
        int iCompare = compare(fahVar, fahVar2);
        if (iCompare != 0) {
            return iCompare;
        }
        if (!z2 || z3) {
            return (z2 || !z3) ? 0 : -1;
        }
        return 1;
    }
}
