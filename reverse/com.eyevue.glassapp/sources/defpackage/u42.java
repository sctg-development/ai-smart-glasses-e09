package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class u42 implements szh {
    public final s42 a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[kwh.b.values().length];
            a = iArr;
            try {
                iArr[kwh.b.H.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[kwh.b.F.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[kwh.b.m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[kwh.b.Z.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[kwh.b.h1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[kwh.b.X.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[kwh.b.C.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[kwh.b.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[kwh.b.g1.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[kwh.b.i1.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[kwh.b.f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[kwh.b.L.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private u42(s42 output) {
        s42 s42Var = (s42) cx7.b(output, "output");
        this.a = s42Var;
        s42Var.a = this;
    }

    public static u42 forCodedOutput(s42 output) {
        u42 u42Var = output.a;
        return u42Var != null ? u42Var : new u42(output);
    }

    private <V> void writeDeterministicBooleanMapEntry(int fieldNumber, boolean key, V value, hf9.b<Boolean, V> metadata) throws IOException {
        this.a.writeTag(fieldNumber, 2);
        this.a.writeUInt32NoTag(hf9.a(metadata, Boolean.valueOf(key), value));
        hf9.e(this.a, metadata, Boolean.valueOf(key), value);
    }

    private <V> void writeDeterministicIntegerMap(int fieldNumber, hf9.b<Integer, V> metadata, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        Arrays.sort(iArr);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            V v = map.get(Integer.valueOf(i3));
            this.a.writeTag(fieldNumber, 2);
            this.a.writeUInt32NoTag(hf9.a(metadata, Integer.valueOf(i3), v));
            hf9.e(this.a, metadata, Integer.valueOf(i3), v);
        }
    }

    private <V> void writeDeterministicLongMap(int fieldNumber, hf9.b<Long, V> metadata, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        Arrays.sort(jArr);
        for (int i2 = 0; i2 < size; i2++) {
            long j = jArr[i2];
            V v = map.get(Long.valueOf(j));
            this.a.writeTag(fieldNumber, 2);
            this.a.writeUInt32NoTag(hf9.a(metadata, Long.valueOf(j), v));
            hf9.e(this.a, metadata, Long.valueOf(j), v);
        }
    }

    private <K, V> void writeDeterministicMap(int fieldNumber, hf9.b<K, V> metadata, Map<K, V> map) throws IOException {
        switch (a.a[metadata.a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    writeDeterministicBooleanMapEntry(fieldNumber, false, v, metadata);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    writeDeterministicBooleanMapEntry(fieldNumber, true, v2, metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                writeDeterministicIntegerMap(fieldNumber, metadata, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                writeDeterministicLongMap(fieldNumber, metadata, map);
                return;
            case 12:
                writeDeterministicStringMap(fieldNumber, metadata, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + metadata.a);
        }
    }

    private <V> void writeDeterministicStringMap(int fieldNumber, hf9.b<String, V> metadata, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            i++;
        }
        Arrays.sort(strArr);
        for (int i2 = 0; i2 < size; i2++) {
            String str = strArr[i2];
            V v = map.get(str);
            this.a.writeTag(fieldNumber, 2);
            this.a.writeUInt32NoTag(hf9.a(metadata, str, v));
            hf9.e(this.a, metadata, str, v);
        }
    }

    private void writeLazyString(int fieldNumber, Object value) throws IOException {
        if (value instanceof String) {
            this.a.writeString(fieldNumber, (String) value);
        } else {
            this.a.writeBytes(fieldNumber, (ui1) value);
        }
    }

    @Override // defpackage.szh
    public szh.a fieldOrder() {
        return szh.a.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.a.getTotalBytesWritten();
    }

    @Override // defpackage.szh
    public void writeBool(int fieldNumber, boolean value) throws IOException {
        this.a.writeBool(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeBoolList(int fieldNumber, List<Boolean> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeBool(fieldNumber, value.get(i).booleanValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeBoolSizeNoTag += s42.computeBoolSizeNoTag(value.get(i2).booleanValue());
        }
        this.a.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i < value.size()) {
            this.a.writeBoolNoTag(value.get(i).booleanValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeBytes(int fieldNumber, ui1 value) throws IOException {
        this.a.writeBytes(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeBytesList(int fieldNumber, List<ui1> value) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            this.a.writeBytes(fieldNumber, value.get(i));
        }
    }

    @Override // defpackage.szh
    public void writeDouble(int fieldNumber, double value) throws IOException {
        this.a.writeDouble(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeDoubleList(int fieldNumber, List<Double> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeDouble(fieldNumber, value.get(i).doubleValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeDoubleSizeNoTag += s42.computeDoubleSizeNoTag(value.get(i2).doubleValue());
        }
        this.a.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i < value.size()) {
            this.a.writeDoubleNoTag(value.get(i).doubleValue());
            i++;
        }
    }

    @Override // defpackage.szh
    @Deprecated
    public void writeEndGroup(int fieldNumber) throws IOException {
        this.a.writeTag(fieldNumber, 4);
    }

    @Override // defpackage.szh
    public void writeEnum(int fieldNumber, int value) throws IOException {
        this.a.writeEnum(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeEnumList(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeEnum(fieldNumber, value.get(i).intValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeEnumSizeNoTag += s42.computeEnumSizeNoTag(value.get(i2).intValue());
        }
        this.a.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i < value.size()) {
            this.a.writeEnumNoTag(value.get(i).intValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeFixed32(int fieldNumber, int value) throws IOException {
        this.a.writeFixed32(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeFixed32(fieldNumber, value.get(i).intValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeFixed32SizeNoTag += s42.computeFixed32SizeNoTag(value.get(i2).intValue());
        }
        this.a.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i < value.size()) {
            this.a.writeFixed32NoTag(value.get(i).intValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeFixed64(int fieldNumber, long value) throws IOException {
        this.a.writeFixed64(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeFixed64(fieldNumber, value.get(i).longValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeFixed64SizeNoTag += s42.computeFixed64SizeNoTag(value.get(i2).longValue());
        }
        this.a.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i < value.size()) {
            this.a.writeFixed64NoTag(value.get(i).longValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeFloat(int fieldNumber, float value) throws IOException {
        this.a.writeFloat(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeFloatList(int fieldNumber, List<Float> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeFloat(fieldNumber, value.get(i).floatValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeFloatSizeNoTag += s42.computeFloatSizeNoTag(value.get(i2).floatValue());
        }
        this.a.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i < value.size()) {
            this.a.writeFloatNoTag(value.get(i).floatValue());
            i++;
        }
    }

    @Override // defpackage.szh
    @Deprecated
    public void writeGroup(int fieldNumber, Object value) throws IOException {
        this.a.writeGroup(fieldNumber, (mca) value);
    }

    @Override // defpackage.szh
    @Deprecated
    public void writeGroupList(int fieldNumber, List<?> value) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeGroup(fieldNumber, value.get(i));
        }
    }

    @Override // defpackage.szh
    public void writeInt32(int fieldNumber, int value) throws IOException {
        this.a.writeInt32(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeInt32(fieldNumber, value.get(i).intValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeInt32SizeNoTag += s42.computeInt32SizeNoTag(value.get(i2).intValue());
        }
        this.a.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i < value.size()) {
            this.a.writeInt32NoTag(value.get(i).intValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeInt64(int fieldNumber, long value) throws IOException {
        this.a.writeInt64(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeInt64(fieldNumber, value.get(i).longValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeInt64SizeNoTag += s42.computeInt64SizeNoTag(value.get(i2).longValue());
        }
        this.a.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i < value.size()) {
            this.a.writeInt64NoTag(value.get(i).longValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public <K, V> void writeMap(int fieldNumber, hf9.b<K, V> metadata, Map<K, V> map) throws IOException {
        if (this.a.i()) {
            writeDeterministicMap(fieldNumber, metadata, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.writeTag(fieldNumber, 2);
            this.a.writeUInt32NoTag(hf9.a(metadata, entry.getKey(), entry.getValue()));
            hf9.e(this.a, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // defpackage.szh
    public void writeMessage(int fieldNumber, Object value) throws IOException {
        this.a.writeMessage(fieldNumber, (mca) value);
    }

    @Override // defpackage.szh
    public void writeMessageList(int fieldNumber, List<?> value) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeMessage(fieldNumber, value.get(i));
        }
    }

    @Override // defpackage.szh
    public final void writeMessageSetItem(int fieldNumber, Object value) throws IOException {
        if (value instanceof ui1) {
            this.a.writeRawMessageSetExtension(fieldNumber, (ui1) value);
        } else {
            this.a.writeMessageSetExtension(fieldNumber, (mca) value);
        }
    }

    @Override // defpackage.szh
    public void writeSFixed32(int fieldNumber, int value) throws IOException {
        this.a.writeSFixed32(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeSFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSFixed32(fieldNumber, value.get(i).intValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSFixed32SizeNoTag += s42.computeSFixed32SizeNoTag(value.get(i2).intValue());
        }
        this.a.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i < value.size()) {
            this.a.writeSFixed32NoTag(value.get(i).intValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeSFixed64(int fieldNumber, long value) throws IOException {
        this.a.writeSFixed64(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeSFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSFixed64(fieldNumber, value.get(i).longValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSFixed64SizeNoTag += s42.computeSFixed64SizeNoTag(value.get(i2).longValue());
        }
        this.a.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i < value.size()) {
            this.a.writeSFixed64NoTag(value.get(i).longValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeSInt32(int fieldNumber, int value) throws IOException {
        this.a.writeSInt32(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeSInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSInt32(fieldNumber, value.get(i).intValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSInt32SizeNoTag += s42.computeSInt32SizeNoTag(value.get(i2).intValue());
        }
        this.a.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i < value.size()) {
            this.a.writeSInt32NoTag(value.get(i).intValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeSInt64(int fieldNumber, long value) throws IOException {
        this.a.writeSInt64(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeSInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSInt64(fieldNumber, value.get(i).longValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSInt64SizeNoTag += s42.computeSInt64SizeNoTag(value.get(i2).longValue());
        }
        this.a.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i < value.size()) {
            this.a.writeSInt64NoTag(value.get(i).longValue());
            i++;
        }
    }

    @Override // defpackage.szh
    @Deprecated
    public void writeStartGroup(int fieldNumber) throws IOException {
        this.a.writeTag(fieldNumber, 3);
    }

    @Override // defpackage.szh
    public void writeString(int fieldNumber, String value) throws IOException {
        this.a.writeString(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeStringList(int fieldNumber, List<String> value) throws IOException {
        int i = 0;
        if (!(value instanceof kq8)) {
            while (i < value.size()) {
                this.a.writeString(fieldNumber, value.get(i));
                i++;
            }
        } else {
            kq8 kq8Var = (kq8) value;
            while (i < value.size()) {
                writeLazyString(fieldNumber, kq8Var.getRaw(i));
                i++;
            }
        }
    }

    @Override // defpackage.szh
    public void writeUInt32(int fieldNumber, int value) throws IOException {
        this.a.writeUInt32(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeUInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeUInt32(fieldNumber, value.get(i).intValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeUInt32SizeNoTag += s42.computeUInt32SizeNoTag(value.get(i2).intValue());
        }
        this.a.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i < value.size()) {
            this.a.writeUInt32NoTag(value.get(i).intValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeUInt64(int fieldNumber, long value) throws IOException {
        this.a.writeUInt64(fieldNumber, value);
    }

    @Override // defpackage.szh
    public void writeUInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeUInt64(fieldNumber, value.get(i).longValue());
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeUInt64SizeNoTag += s42.computeUInt64SizeNoTag(value.get(i2).longValue());
        }
        this.a.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i < value.size()) {
            this.a.writeUInt64NoTag(value.get(i).longValue());
            i++;
        }
    }

    @Override // defpackage.szh
    public void writeGroup(int fieldNumber, Object value, b7e schema) throws IOException {
        this.a.m(fieldNumber, (mca) value, schema);
    }

    @Override // defpackage.szh
    public void writeMessage(int fieldNumber, Object value, b7e schema) throws IOException {
        this.a.o(fieldNumber, (mca) value, schema);
    }

    @Override // defpackage.szh
    public void writeGroupList(int fieldNumber, List<?> value, b7e schema) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeGroup(fieldNumber, value.get(i), schema);
        }
    }

    @Override // defpackage.szh
    public void writeMessageList(int fieldNumber, List<?> value, b7e schema) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeMessage(fieldNumber, value.get(i), schema);
        }
    }
}
