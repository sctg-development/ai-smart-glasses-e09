package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class t42 implements rzh {
    public final r42 a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jwh.b.values().length];
            a = iArr;
            try {
                iArr[jwh.b.H.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[jwh.b.F.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[jwh.b.m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[jwh.b.Z.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[jwh.b.h1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[jwh.b.X.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[jwh.b.C.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[jwh.b.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[jwh.b.g1.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[jwh.b.i1.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[jwh.b.f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[jwh.b.L.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private t42(r42 output) {
        r42 r42Var = (r42) bx7.b(output, "output");
        this.a = r42Var;
        r42Var.a = this;
    }

    public static t42 forCodedOutput(r42 output) {
        t42 t42Var = output.a;
        return t42Var != null ? t42Var : new t42(output);
    }

    private void writeBoolListInternal(int fieldNumber, z81 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeBool(fieldNumber, value.getBoolean(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeBoolSizeNoTag += r42.computeBoolSizeNoTag(value.getBoolean(i2));
        }
        this.a.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i < value.size()) {
            this.a.writeBoolNoTag(value.getBoolean(i));
            i++;
        }
    }

    private <V> void writeDeterministicBooleanMapEntry(int fieldNumber, boolean key, V value, gf9.b<Boolean, V> metadata) throws IOException {
        this.a.writeTag(fieldNumber, 2);
        this.a.writeUInt32NoTag(gf9.a(metadata, Boolean.valueOf(key), value));
        gf9.e(this.a, metadata, Boolean.valueOf(key), value);
    }

    private <V> void writeDeterministicIntegerMap(int fieldNumber, gf9.b<Integer, V> metadata, Map<Integer, V> map) throws IOException {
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
            this.a.writeUInt32NoTag(gf9.a(metadata, Integer.valueOf(i3), v));
            gf9.e(this.a, metadata, Integer.valueOf(i3), v);
        }
    }

    private <V> void writeDeterministicLongMap(int fieldNumber, gf9.b<Long, V> metadata, Map<Long, V> map) throws IOException {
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
            this.a.writeUInt32NoTag(gf9.a(metadata, Long.valueOf(j), v));
            gf9.e(this.a, metadata, Long.valueOf(j), v);
        }
    }

    private <K, V> void writeDeterministicMap(int fieldNumber, gf9.b<K, V> metadata, Map<K, V> map) throws IOException {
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

    private <V> void writeDeterministicStringMap(int fieldNumber, gf9.b<String, V> metadata, Map<String, V> map) throws IOException {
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
            this.a.writeUInt32NoTag(gf9.a(metadata, str, v));
            gf9.e(this.a, metadata, str, v);
        }
    }

    private void writeDoubleListInternal(int fieldNumber, dd4 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeDouble(fieldNumber, value.getDouble(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeDoubleSizeNoTag += r42.computeDoubleSizeNoTag(value.getDouble(i2));
        }
        this.a.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i < value.size()) {
            this.a.writeDoubleNoTag(value.getDouble(i));
            i++;
        }
    }

    private void writeEnumListInternal(int fieldNumber, jt7 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeEnum(fieldNumber, value.getInt(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeEnumSizeNoTag += r42.computeEnumSizeNoTag(value.getInt(i2));
        }
        this.a.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i < value.size()) {
            this.a.writeEnumNoTag(value.getInt(i));
            i++;
        }
    }

    private void writeFixed32ListInternal(int fieldNumber, jt7 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeFixed32(fieldNumber, value.getInt(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeFixed32SizeNoTag += r42.computeFixed32SizeNoTag(value.getInt(i2));
        }
        this.a.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i < value.size()) {
            this.a.writeFixed32NoTag(value.getInt(i));
            i++;
        }
    }

    private void writeFixed64ListInternal(int fieldNumber, j79 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeFixed64(fieldNumber, value.getLong(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeFixed64SizeNoTag += r42.computeFixed64SizeNoTag(value.getLong(i2));
        }
        this.a.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i < value.size()) {
            this.a.writeFixed64NoTag(value.getLong(i));
            i++;
        }
    }

    private void writeFloatListInternal(int fieldNumber, ls5 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeFloat(fieldNumber, value.getFloat(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeFloatSizeNoTag += r42.computeFloatSizeNoTag(value.getFloat(i2));
        }
        this.a.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i < value.size()) {
            this.a.writeFloatNoTag(value.getFloat(i));
            i++;
        }
    }

    private void writeInt32ListInternal(int fieldNumber, jt7 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeInt32(fieldNumber, value.getInt(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeInt32SizeNoTag += r42.computeInt32SizeNoTag(value.getInt(i2));
        }
        this.a.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i < value.size()) {
            this.a.writeInt32NoTag(value.getInt(i));
            i++;
        }
    }

    private void writeInt64ListInternal(int fieldNumber, j79 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeInt64(fieldNumber, value.getLong(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeInt64SizeNoTag += r42.computeInt64SizeNoTag(value.getLong(i2));
        }
        this.a.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i < value.size()) {
            this.a.writeInt64NoTag(value.getLong(i));
            i++;
        }
    }

    private void writeLazyString(int fieldNumber, Object value) throws IOException {
        if (value instanceof String) {
            this.a.writeString(fieldNumber, (String) value);
        } else {
            this.a.writeBytes(fieldNumber, (vi1) value);
        }
    }

    private void writeSFixed32ListInternal(int fieldNumber, jt7 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSFixed32(fieldNumber, value.getInt(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSFixed32SizeNoTag += r42.computeSFixed32SizeNoTag(value.getInt(i2));
        }
        this.a.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i < value.size()) {
            this.a.writeSFixed32NoTag(value.getInt(i));
            i++;
        }
    }

    private void writeSFixed64ListInternal(int fieldNumber, j79 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSFixed64(fieldNumber, value.getLong(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSFixed64SizeNoTag += r42.computeSFixed64SizeNoTag(value.getLong(i2));
        }
        this.a.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i < value.size()) {
            this.a.writeSFixed64NoTag(value.getLong(i));
            i++;
        }
    }

    private void writeSInt32ListInternal(int fieldNumber, jt7 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSInt32(fieldNumber, value.getInt(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSInt32SizeNoTag += r42.computeSInt32SizeNoTag(value.getInt(i2));
        }
        this.a.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i < value.size()) {
            this.a.writeSInt32NoTag(value.getInt(i));
            i++;
        }
    }

    private void writeSInt64ListInternal(int fieldNumber, j79 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeSInt64(fieldNumber, value.getLong(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeSInt64SizeNoTag += r42.computeSInt64SizeNoTag(value.getLong(i2));
        }
        this.a.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i < value.size()) {
            this.a.writeSInt64NoTag(value.getLong(i));
            i++;
        }
    }

    private void writeUInt32ListInternal(int fieldNumber, jt7 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeUInt32(fieldNumber, value.getInt(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeUInt32SizeNoTag += r42.computeUInt32SizeNoTag(value.getInt(i2));
        }
        this.a.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i < value.size()) {
            this.a.writeUInt32NoTag(value.getInt(i));
            i++;
        }
    }

    private void writeUInt64ListInternal(int fieldNumber, j79 value, boolean packed) throws IOException {
        int i = 0;
        if (!packed) {
            while (i < value.size()) {
                this.a.writeUInt64(fieldNumber, value.getLong(i));
                i++;
            }
            return;
        }
        this.a.writeTag(fieldNumber, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < value.size(); i2++) {
            iComputeUInt64SizeNoTag += r42.computeUInt64SizeNoTag(value.getLong(i2));
        }
        this.a.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i < value.size()) {
            this.a.writeUInt64NoTag(value.getLong(i));
            i++;
        }
    }

    @Override // defpackage.rzh
    public rzh.a fieldOrder() {
        return rzh.a.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.a.getTotalBytesWritten();
    }

    @Override // defpackage.rzh
    public void writeBool(int fieldNumber, boolean value) throws IOException {
        this.a.writeBool(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeBoolList(int fieldNumber, List<Boolean> value, boolean packed) throws IOException {
        if (value instanceof z81) {
            writeBoolListInternal(fieldNumber, (z81) value, packed);
        } else {
            writeBoolListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeBytes(int fieldNumber, vi1 value) throws IOException {
        this.a.writeBytes(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeBytesList(int fieldNumber, List<vi1> value) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            this.a.writeBytes(fieldNumber, value.get(i));
        }
    }

    @Override // defpackage.rzh
    public void writeDouble(int fieldNumber, double value) throws IOException {
        this.a.writeDouble(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeDoubleList(int fieldNumber, List<Double> value, boolean packed) throws IOException {
        if (value instanceof dd4) {
            writeDoubleListInternal(fieldNumber, (dd4) value, packed);
        } else {
            writeDoubleListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    @Deprecated
    public void writeEndGroup(int fieldNumber) throws IOException {
        this.a.writeTag(fieldNumber, 4);
    }

    @Override // defpackage.rzh
    public void writeEnum(int fieldNumber, int value) throws IOException {
        this.a.writeEnum(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeEnumList(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof jt7) {
            writeEnumListInternal(fieldNumber, (jt7) value, packed);
        } else {
            writeEnumListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeFixed32(int fieldNumber, int value) throws IOException {
        this.a.writeFixed32(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof jt7) {
            writeFixed32ListInternal(fieldNumber, (jt7) value, packed);
        } else {
            writeFixed32ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeFixed64(int fieldNumber, long value) throws IOException {
        this.a.writeFixed64(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof j79) {
            writeFixed64ListInternal(fieldNumber, (j79) value, packed);
        } else {
            writeFixed64ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeFloat(int fieldNumber, float value) throws IOException {
        this.a.writeFloat(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeFloatList(int fieldNumber, List<Float> value, boolean packed) throws IOException {
        if (value instanceof ls5) {
            writeFloatListInternal(fieldNumber, (ls5) value, packed);
        } else {
            writeFloatListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    @Deprecated
    public void writeGroup(int fieldNumber, Object value) throws IOException {
        this.a.writeGroup(fieldNumber, (lca) value);
    }

    @Override // defpackage.rzh
    @Deprecated
    public void writeGroupList(int fieldNumber, List<?> value) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeGroup(fieldNumber, value.get(i));
        }
    }

    @Override // defpackage.rzh
    public void writeInt32(int fieldNumber, int value) throws IOException {
        this.a.writeInt32(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof jt7) {
            writeInt32ListInternal(fieldNumber, (jt7) value, packed);
        } else {
            writeInt32ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeInt64(int fieldNumber, long value) throws IOException {
        this.a.writeInt64(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof j79) {
            writeInt64ListInternal(fieldNumber, (j79) value, packed);
        } else {
            writeInt64ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public <K, V> void writeMap(int fieldNumber, gf9.b<K, V> metadata, Map<K, V> map) throws IOException {
        if (this.a.i()) {
            writeDeterministicMap(fieldNumber, metadata, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.writeTag(fieldNumber, 2);
            this.a.writeUInt32NoTag(gf9.a(metadata, entry.getKey(), entry.getValue()));
            gf9.e(this.a, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // defpackage.rzh
    public void writeMessage(int fieldNumber, Object value) throws IOException {
        this.a.writeMessage(fieldNumber, (lca) value);
    }

    @Override // defpackage.rzh
    public void writeMessageList(int fieldNumber, List<?> value) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeMessage(fieldNumber, value.get(i));
        }
    }

    @Override // defpackage.rzh
    public final void writeMessageSetItem(int fieldNumber, Object value) throws IOException {
        if (value instanceof vi1) {
            this.a.writeRawMessageSetExtension(fieldNumber, (vi1) value);
        } else {
            this.a.writeMessageSetExtension(fieldNumber, (lca) value);
        }
    }

    @Override // defpackage.rzh
    public void writeSFixed32(int fieldNumber, int value) throws IOException {
        this.a.writeSFixed32(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeSFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof jt7) {
            writeSFixed32ListInternal(fieldNumber, (jt7) value, packed);
        } else {
            writeSFixed32ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeSFixed64(int fieldNumber, long value) throws IOException {
        this.a.writeSFixed64(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeSFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof j79) {
            writeSFixed64ListInternal(fieldNumber, (j79) value, packed);
        } else {
            writeSFixed64ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeSInt32(int fieldNumber, int value) throws IOException {
        this.a.writeSInt32(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeSInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof jt7) {
            writeSInt32ListInternal(fieldNumber, (jt7) value, packed);
        } else {
            writeSInt32ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeSInt64(int fieldNumber, long value) throws IOException {
        this.a.writeSInt64(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeSInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof j79) {
            writeSInt64ListInternal(fieldNumber, (j79) value, packed);
        } else {
            writeSInt64ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    @Deprecated
    public void writeStartGroup(int fieldNumber) throws IOException {
        this.a.writeTag(fieldNumber, 3);
    }

    @Override // defpackage.rzh
    public void writeString(int fieldNumber, String value) throws IOException {
        this.a.writeString(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeStringList(int fieldNumber, List<String> value) throws IOException {
        int i = 0;
        if (!(value instanceof lq8)) {
            while (i < value.size()) {
                this.a.writeString(fieldNumber, value.get(i));
                i++;
            }
        } else {
            lq8 lq8Var = (lq8) value;
            while (i < value.size()) {
                writeLazyString(fieldNumber, lq8Var.getRaw(i));
                i++;
            }
        }
    }

    @Override // defpackage.rzh
    public void writeUInt32(int fieldNumber, int value) throws IOException {
        this.a.writeUInt32(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeUInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        if (value instanceof jt7) {
            writeUInt32ListInternal(fieldNumber, (jt7) value, packed);
        } else {
            writeUInt32ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeUInt64(int fieldNumber, long value) throws IOException {
        this.a.writeUInt64(fieldNumber, value);
    }

    @Override // defpackage.rzh
    public void writeUInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        if (value instanceof j79) {
            writeUInt64ListInternal(fieldNumber, (j79) value, packed);
        } else {
            writeUInt64ListInternal(fieldNumber, value, packed);
        }
    }

    @Override // defpackage.rzh
    public void writeGroup(int fieldNumber, Object value, c7e schema) throws IOException {
        this.a.m(fieldNumber, (lca) value, schema);
    }

    @Override // defpackage.rzh
    public void writeMessage(int fieldNumber, Object value, c7e schema) throws IOException {
        this.a.o(fieldNumber, (lca) value, schema);
    }

    @Override // defpackage.rzh
    public void writeGroupList(int fieldNumber, List<?> value, c7e schema) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeGroup(fieldNumber, value.get(i), schema);
        }
    }

    @Override // defpackage.rzh
    public void writeMessageList(int fieldNumber, List<?> value, c7e schema) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeMessage(fieldNumber, value.get(i), schema);
        }
    }

    private void writeBoolListInternal(int fieldNumber, List<Boolean> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeBoolSizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeBoolSizeNoTag += r42.computeBoolSizeNoTag(value.get(i2).booleanValue());
            }
            this.a.writeUInt32NoTag(iComputeBoolSizeNoTag);
            while (i < value.size()) {
                this.a.writeBoolNoTag(value.get(i).booleanValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeBool(fieldNumber, value.get(i).booleanValue());
            i++;
        }
    }

    private void writeDoubleListInternal(int fieldNumber, List<Double> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeDoubleSizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeDoubleSizeNoTag += r42.computeDoubleSizeNoTag(value.get(i2).doubleValue());
            }
            this.a.writeUInt32NoTag(iComputeDoubleSizeNoTag);
            while (i < value.size()) {
                this.a.writeDoubleNoTag(value.get(i).doubleValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeDouble(fieldNumber, value.get(i).doubleValue());
            i++;
        }
    }

    private void writeEnumListInternal(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeEnumSizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeEnumSizeNoTag += r42.computeEnumSizeNoTag(value.get(i2).intValue());
            }
            this.a.writeUInt32NoTag(iComputeEnumSizeNoTag);
            while (i < value.size()) {
                this.a.writeEnumNoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeEnum(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    private void writeFixed32ListInternal(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeFixed32SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeFixed32SizeNoTag += r42.computeFixed32SizeNoTag(value.get(i2).intValue());
            }
            this.a.writeUInt32NoTag(iComputeFixed32SizeNoTag);
            while (i < value.size()) {
                this.a.writeFixed32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeFixed32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    private void writeFixed64ListInternal(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeFixed64SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeFixed64SizeNoTag += r42.computeFixed64SizeNoTag(value.get(i2).longValue());
            }
            this.a.writeUInt32NoTag(iComputeFixed64SizeNoTag);
            while (i < value.size()) {
                this.a.writeFixed64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeFixed64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    private void writeFloatListInternal(int fieldNumber, List<Float> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeFloatSizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeFloatSizeNoTag += r42.computeFloatSizeNoTag(value.get(i2).floatValue());
            }
            this.a.writeUInt32NoTag(iComputeFloatSizeNoTag);
            while (i < value.size()) {
                this.a.writeFloatNoTag(value.get(i).floatValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeFloat(fieldNumber, value.get(i).floatValue());
            i++;
        }
    }

    private void writeInt32ListInternal(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeInt32SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeInt32SizeNoTag += r42.computeInt32SizeNoTag(value.get(i2).intValue());
            }
            this.a.writeUInt32NoTag(iComputeInt32SizeNoTag);
            while (i < value.size()) {
                this.a.writeInt32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeInt32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    private void writeInt64ListInternal(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeInt64SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeInt64SizeNoTag += r42.computeInt64SizeNoTag(value.get(i2).longValue());
            }
            this.a.writeUInt32NoTag(iComputeInt64SizeNoTag);
            while (i < value.size()) {
                this.a.writeInt64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeInt64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    private void writeSFixed32ListInternal(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeSFixed32SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeSFixed32SizeNoTag += r42.computeSFixed32SizeNoTag(value.get(i2).intValue());
            }
            this.a.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
            while (i < value.size()) {
                this.a.writeSFixed32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeSFixed32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    private void writeSFixed64ListInternal(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeSFixed64SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeSFixed64SizeNoTag += r42.computeSFixed64SizeNoTag(value.get(i2).longValue());
            }
            this.a.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
            while (i < value.size()) {
                this.a.writeSFixed64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeSFixed64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    private void writeSInt64ListInternal(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeSInt64SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeSInt64SizeNoTag += r42.computeSInt64SizeNoTag(value.get(i2).longValue());
            }
            this.a.writeUInt32NoTag(iComputeSInt64SizeNoTag);
            while (i < value.size()) {
                this.a.writeSInt64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeSInt64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    private void writeUInt64ListInternal(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeUInt64SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeUInt64SizeNoTag += r42.computeUInt64SizeNoTag(value.get(i2).longValue());
            }
            this.a.writeUInt32NoTag(iComputeUInt64SizeNoTag);
            while (i < value.size()) {
                this.a.writeUInt64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeUInt64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    public void writeSInt32ListInternal(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeSInt32SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeSInt32SizeNoTag += r42.computeSInt32SizeNoTag(value.get(i2).intValue());
            }
            this.a.writeUInt32NoTag(iComputeSInt32SizeNoTag);
            while (i < value.size()) {
                this.a.writeSInt32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeSInt32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    public void writeUInt32ListInternal(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.a.writeTag(fieldNumber, 2);
            int iComputeUInt32SizeNoTag = 0;
            for (int i2 = 0; i2 < value.size(); i2++) {
                iComputeUInt32SizeNoTag += r42.computeUInt32SizeNoTag(value.get(i2).intValue());
            }
            this.a.writeUInt32NoTag(iComputeUInt32SizeNoTag);
            while (i < value.size()) {
                this.a.writeUInt32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.a.writeUInt32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }
}
