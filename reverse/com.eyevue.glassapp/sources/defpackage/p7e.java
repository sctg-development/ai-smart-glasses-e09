package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class p7e {
    public static final Class<?> a = getGeneratedMessageClass();
    public static final k2h<?, ?> b = getUnknownFieldSetSchema();
    public static final k2h<?, ?> c = new o2h();
    public static final int d = 40;

    private p7e() {
    }

    public static int A(List<Long> list) {
        int iComputeUInt64SizeNoTag;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i79) {
            i79 i79Var = (i79) list;
            iComputeUInt64SizeNoTag = 0;
            while (i < size) {
                iComputeUInt64SizeNoTag += s42.computeUInt64SizeNoTag(i79Var.getLong(i));
                i++;
            }
        } else {
            iComputeUInt64SizeNoTag = 0;
            while (i < size) {
                iComputeUInt64SizeNoTag += s42.computeUInt64SizeNoTag(list.get(i).longValue());
                i++;
            }
        }
        return iComputeUInt64SizeNoTag;
    }

    @wn1
    public static <UT, UB> UB B(Object obj, int i, List<Integer> list, cx7.e<?> eVar, UB ub, k2h<UT, UB> k2hVar) {
        if (eVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (eVar.findValueByNumber(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) I(obj, i, iIntValue, ub, k2hVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (eVar.findValueByNumber(iIntValue2) == null) {
                    ub = (UB) I(obj, i, iIntValue2, ub, k2hVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    @wn1
    public static <UT, UB> UB C(Object obj, int i, List<Integer> list, cx7.f fVar, UB ub, k2h<UT, UB> k2hVar) {
        if (fVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (fVar.isInRange(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) I(obj, i, iIntValue, ub, k2hVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!fVar.isInRange(iIntValue2)) {
                    ub = (UB) I(obj, i, iIntValue2, ub, k2hVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static Object D(Class<?> clazz, String name) {
        try {
            Field[] declaredFields = Class.forName(clazz.getName() + "$" + J(name, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return u3h.H(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + name + " in " + clazz.getName());
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public static <T, FT extends ch5.c<FT>> void E(t75<FT> schema, T message, T other) {
        ch5<T> ch5VarC = schema.c(other);
        if (ch5VarC.l()) {
            return;
        }
        schema.d(message).mergeFrom(ch5VarC);
    }

    public static <T> void F(nf9 mapFieldSchema, T message, T o, long offset) {
        u3h.d0(message, offset, mapFieldSchema.mergeFrom(u3h.F(message, offset), u3h.F(o, offset)));
    }

    public static <T, UT, UB> void G(k2h<UT, UB> schema, T message, T other) {
        schema.o(message, schema.k(schema.g(message), schema.g(other)));
    }

    public static boolean H(Object a2, Object b2) {
        return a2 == b2 || (a2 != null && a2.equals(b2));
    }

    @wn1
    public static <UT, UB> UB I(Object obj, int i, int i2, UB ub, k2h<UT, UB> k2hVar) {
        if (ub == null) {
            ub = k2hVar.f(obj);
        }
        k2hVar.e(ub, i, i2);
        return ub;
    }

    public static String J(String name, boolean capNext) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char cCharAt = name.charAt(i);
            if ('a' > cCharAt || cCharAt > 'z') {
                if ('A' > cCharAt || cCharAt > 'Z') {
                    if ('0' <= cCharAt && cCharAt <= '9') {
                        sb.append(cCharAt);
                    }
                    capNext = true;
                } else if (i != 0 || capNext) {
                    sb.append(cCharAt);
                } else {
                    sb.append((char) (cCharAt + ' '));
                }
            } else if (capNext) {
                sb.append((char) (cCharAt - ' '));
            } else {
                sb.append(cCharAt);
            }
            capNext = false;
        }
        return sb.toString();
    }

    public static int a(int fieldNumber, List<?> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(size) : size * s42.computeBoolSize(fieldNumber, true);
    }

    public static int b(List<?> list) {
        return list.size();
    }

    public static int c(int fieldNumber, List<ui1> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = size * s42.computeTagSize(fieldNumber);
        for (int i = 0; i < list.size(); i++) {
            iComputeTagSize += s42.computeBytesSizeNoTag(list.get(i));
        }
        return iComputeTagSize;
    }

    public static int d(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(iE) : iE + (size * s42.computeTagSize(fieldNumber));
    }

    public static int e(List<Integer> list) {
        int iComputeEnumSizeNoTag;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof it7) {
            it7 it7Var = (it7) list;
            iComputeEnumSizeNoTag = 0;
            while (i < size) {
                iComputeEnumSizeNoTag += s42.computeEnumSizeNoTag(it7Var.getInt(i));
                i++;
            }
        } else {
            iComputeEnumSizeNoTag = 0;
            while (i < size) {
                iComputeEnumSizeNoTag += s42.computeEnumSizeNoTag(list.get(i).intValue());
                i++;
            }
        }
        return iComputeEnumSizeNoTag;
    }

    public static int f(int fieldNumber, List<?> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(size * 4) : size * s42.computeFixed32Size(fieldNumber, 0);
    }

    public static int g(List<?> list) {
        return list.size() * 4;
    }

    private static Class<?> getGeneratedMessageClass() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static k2h<?, ?> getUnknownFieldSetSchema() {
        try {
            Class<?> unknownFieldSetSchemaClass = getUnknownFieldSetSchemaClass();
            if (unknownFieldSetSchemaClass == null) {
                return null;
            }
            return (k2h) unknownFieldSetSchemaClass.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> getUnknownFieldSetSchemaClass() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int h(int fieldNumber, List<?> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(size * 8) : size * s42.computeFixed64Size(fieldNumber, 0L);
    }

    public static int i(List<?> list) {
        return list.size() * 8;
    }

    public static int j(int fieldNumber, List<mca> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeGroupSize = 0;
        for (int i = 0; i < size; i++) {
            iComputeGroupSize += s42.computeGroupSize(fieldNumber, list.get(i));
        }
        return iComputeGroupSize;
    }

    public static int k(int fieldNumber, List<mca> list, b7e schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iB = 0;
        for (int i = 0; i < size; i++) {
            iB += s42.b(fieldNumber, list.get(i), schema);
        }
        return iB;
    }

    public static int l(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM = m(list);
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(iM) : iM + (size * s42.computeTagSize(fieldNumber));
    }

    public static int m(List<Integer> list) {
        int iComputeInt32SizeNoTag;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof it7) {
            it7 it7Var = (it7) list;
            iComputeInt32SizeNoTag = 0;
            while (i < size) {
                iComputeInt32SizeNoTag += s42.computeInt32SizeNoTag(it7Var.getInt(i));
                i++;
            }
        } else {
            iComputeInt32SizeNoTag = 0;
            while (i < size) {
                iComputeInt32SizeNoTag += s42.computeInt32SizeNoTag(list.get(i).intValue());
                i++;
            }
        }
        return iComputeInt32SizeNoTag;
    }

    public static int n(int fieldNumber, List<Long> list, boolean packed) {
        if (list.size() == 0) {
            return 0;
        }
        int iO = o(list);
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(iO) : iO + (list.size() * s42.computeTagSize(fieldNumber));
    }

    public static int o(List<Long> list) {
        int iComputeInt64SizeNoTag;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i79) {
            i79 i79Var = (i79) list;
            iComputeInt64SizeNoTag = 0;
            while (i < size) {
                iComputeInt64SizeNoTag += s42.computeInt64SizeNoTag(i79Var.getLong(i));
                i++;
            }
        } else {
            iComputeInt64SizeNoTag = 0;
            while (i < size) {
                iComputeInt64SizeNoTag += s42.computeInt64SizeNoTag(list.get(i).longValue());
                i++;
            }
        }
        return iComputeInt64SizeNoTag;
    }

    public static int p(int fieldNumber, Object value, b7e schema) {
        return value instanceof uk8 ? s42.computeLazyFieldSize(fieldNumber, (uk8) value) : s42.e(fieldNumber, (mca) value, schema);
    }

    public static int q(int fieldNumber, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = s42.computeTagSize(fieldNumber) * size;
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            iComputeTagSize += obj instanceof uk8 ? s42.computeLazyFieldSizeNoTag((uk8) obj) : s42.computeMessageSizeNoTag((mca) obj);
        }
        return iComputeTagSize;
    }

    public static int r(int fieldNumber, List<?> list, b7e schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = s42.computeTagSize(fieldNumber) * size;
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            iComputeTagSize += obj instanceof uk8 ? s42.computeLazyFieldSizeNoTag((uk8) obj) : s42.f((mca) obj, schema);
        }
        return iComputeTagSize;
    }

    public static void requireGeneratedMessage(Class<?> messageType) {
        Class<?> cls;
        if (!nq6.class.isAssignableFrom(messageType) && (cls = a) != null && !cls.isAssignableFrom(messageType)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    public static int s(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(iT) : iT + (size * s42.computeTagSize(fieldNumber));
    }

    public static boolean shouldUseTableSwitch(ng5[] fields) {
        if (fields.length == 0) {
            return false;
        }
        return shouldUseTableSwitch(fields[0].getFieldNumber(), fields[fields.length - 1].getFieldNumber(), fields.length);
    }

    public static int t(List<Integer> list) {
        int iComputeSInt32SizeNoTag;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof it7) {
            it7 it7Var = (it7) list;
            iComputeSInt32SizeNoTag = 0;
            while (i < size) {
                iComputeSInt32SizeNoTag += s42.computeSInt32SizeNoTag(it7Var.getInt(i));
                i++;
            }
        } else {
            iComputeSInt32SizeNoTag = 0;
            while (i < size) {
                iComputeSInt32SizeNoTag += s42.computeSInt32SizeNoTag(list.get(i).intValue());
                i++;
            }
        }
        return iComputeSInt32SizeNoTag;
    }

    public static int u(int fieldNumber, List<Long> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = v(list);
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(iV) : iV + (size * s42.computeTagSize(fieldNumber));
    }

    public static k2h<?, ?> unknownFieldSetFullSchema() {
        return b;
    }

    public static k2h<?, ?> unknownFieldSetLiteSchema() {
        return c;
    }

    public static int v(List<Long> list) {
        int iComputeSInt64SizeNoTag;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i79) {
            i79 i79Var = (i79) list;
            iComputeSInt64SizeNoTag = 0;
            while (i < size) {
                iComputeSInt64SizeNoTag += s42.computeSInt64SizeNoTag(i79Var.getLong(i));
                i++;
            }
        } else {
            iComputeSInt64SizeNoTag = 0;
            while (i < size) {
                iComputeSInt64SizeNoTag += s42.computeSInt64SizeNoTag(list.get(i).longValue());
                i++;
            }
        }
        return iComputeSInt64SizeNoTag;
    }

    public static int w(int fieldNumber, List<?> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = s42.computeTagSize(fieldNumber) * size;
        if (list instanceof kq8) {
            kq8 kq8Var = (kq8) list;
            while (i < size) {
                Object raw = kq8Var.getRaw(i);
                iComputeTagSize += raw instanceof ui1 ? s42.computeBytesSizeNoTag((ui1) raw) : s42.computeStringSizeNoTag((String) raw);
                i++;
            }
        } else {
            while (i < size) {
                Object obj = list.get(i);
                iComputeTagSize += obj instanceof ui1 ? s42.computeBytesSizeNoTag((ui1) obj) : s42.computeStringSizeNoTag((String) obj);
                i++;
            }
        }
        return iComputeTagSize;
    }

    public static void writeBool(int fieldNumber, boolean value, szh writer) throws IOException {
        if (value) {
            writer.writeBool(fieldNumber, true);
        }
    }

    public static void writeBoolList(int fieldNumber, List<Boolean> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeBoolList(fieldNumber, value, packed);
    }

    public static void writeBytes(int fieldNumber, ui1 value, szh writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeBytes(fieldNumber, value);
    }

    public static void writeBytesList(int fieldNumber, List<ui1> value, szh writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeBytesList(fieldNumber, value);
    }

    public static void writeDouble(int fieldNumber, double value, szh writer) throws IOException {
        if (Double.doubleToRawLongBits(value) != 0) {
            writer.writeDouble(fieldNumber, value);
        }
    }

    public static void writeDoubleList(int fieldNumber, List<Double> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeDoubleList(fieldNumber, value, packed);
    }

    public static void writeEnum(int fieldNumber, int value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeEnum(fieldNumber, value);
        }
    }

    public static void writeEnumList(int fieldNumber, List<Integer> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeEnumList(fieldNumber, value, packed);
    }

    public static void writeFixed32(int fieldNumber, int value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeFixed32(fieldNumber, value);
        }
    }

    public static void writeFixed32List(int fieldNumber, List<Integer> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeFixed32List(fieldNumber, value, packed);
    }

    public static void writeFixed64(int fieldNumber, long value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeFixed64(fieldNumber, value);
        }
    }

    public static void writeFixed64List(int fieldNumber, List<Long> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeFixed64List(fieldNumber, value, packed);
    }

    public static void writeFloat(int fieldNumber, float value, szh writer) throws IOException {
        if (Float.floatToRawIntBits(value) != 0) {
            writer.writeFloat(fieldNumber, value);
        }
    }

    public static void writeFloatList(int fieldNumber, List<Float> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeFloatList(fieldNumber, value, packed);
    }

    public static void writeGroupList(int fieldNumber, List<?> value, szh writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeGroupList(fieldNumber, value);
    }

    public static void writeInt32(int fieldNumber, int value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeInt32(fieldNumber, value);
        }
    }

    public static void writeInt32List(int fieldNumber, List<Integer> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeInt32List(fieldNumber, value, packed);
    }

    public static void writeInt64(int fieldNumber, long value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeInt64(fieldNumber, value);
        }
    }

    public static void writeInt64List(int fieldNumber, List<Long> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeInt64List(fieldNumber, value, packed);
    }

    public static void writeLazyFieldList(int fieldNumber, List<?> value, szh writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        Iterator<?> it = value.iterator();
        while (it.hasNext()) {
            ((uk8) it.next()).b(writer, fieldNumber);
        }
    }

    public static void writeMessage(int fieldNumber, Object value, szh writer) throws IOException {
        if (value != null) {
            writer.writeMessage(fieldNumber, value);
        }
    }

    public static void writeMessageList(int fieldNumber, List<?> value, szh writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeMessageList(fieldNumber, value);
    }

    public static void writeSFixed32(int fieldNumber, int value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeSFixed32(fieldNumber, value);
        }
    }

    public static void writeSFixed32List(int fieldNumber, List<Integer> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeSFixed32List(fieldNumber, value, packed);
    }

    public static void writeSFixed64(int fieldNumber, long value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeSFixed64(fieldNumber, value);
        }
    }

    public static void writeSFixed64List(int fieldNumber, List<Long> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeSFixed64List(fieldNumber, value, packed);
    }

    public static void writeSInt32(int fieldNumber, int value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeSInt32(fieldNumber, value);
        }
    }

    public static void writeSInt32List(int fieldNumber, List<Integer> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeSInt32List(fieldNumber, value, packed);
    }

    public static void writeSInt64(int fieldNumber, long value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeSInt64(fieldNumber, value);
        }
    }

    public static void writeSInt64List(int fieldNumber, List<Long> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeSInt64List(fieldNumber, value, packed);
    }

    public static void writeString(int fieldNumber, Object value, szh writer) throws IOException {
        if (value instanceof String) {
            writeStringInternal(fieldNumber, (String) value, writer);
        } else {
            writeBytes(fieldNumber, (ui1) value, writer);
        }
    }

    private static void writeStringInternal(int fieldNumber, String value, szh writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeString(fieldNumber, value);
    }

    public static void writeStringList(int fieldNumber, List<String> value, szh writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeStringList(fieldNumber, value);
    }

    public static void writeUInt32(int fieldNumber, int value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeUInt32(fieldNumber, value);
        }
    }

    public static void writeUInt32List(int fieldNumber, List<Integer> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeUInt32List(fieldNumber, value, packed);
    }

    public static void writeUInt64(int fieldNumber, long value, szh writer) throws IOException {
        if (value != 0) {
            writer.writeUInt64(fieldNumber, value);
        }
    }

    public static void writeUInt64List(int fieldNumber, List<Long> value, szh writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeUInt64List(fieldNumber, value, packed);
    }

    public static int x(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(iY) : iY + (size * s42.computeTagSize(fieldNumber));
    }

    public static int y(List<Integer> list) {
        int iComputeUInt32SizeNoTag;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof it7) {
            it7 it7Var = (it7) list;
            iComputeUInt32SizeNoTag = 0;
            while (i < size) {
                iComputeUInt32SizeNoTag += s42.computeUInt32SizeNoTag(it7Var.getInt(i));
                i++;
            }
        } else {
            iComputeUInt32SizeNoTag = 0;
            while (i < size) {
                iComputeUInt32SizeNoTag += s42.computeUInt32SizeNoTag(list.get(i).intValue());
                i++;
            }
        }
        return iComputeUInt32SizeNoTag;
    }

    public static int z(int fieldNumber, List<Long> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = A(list);
        return packed ? s42.computeTagSize(fieldNumber) + s42.d(iA) : iA + (size * s42.computeTagSize(fieldNumber));
    }

    public static void writeGroupList(int fieldNumber, List<?> value, szh writer, b7e schema) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeGroupList(fieldNumber, value, schema);
    }

    public static void writeMessageList(int fieldNumber, List<?> value, szh writer, b7e schema) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.writeMessageList(fieldNumber, value, schema);
    }

    public static boolean shouldUseTableSwitch(int lo, int hi, int numFields) {
        if (hi < 40) {
            return true;
        }
        long j = ((long) hi) - ((long) lo);
        long j2 = numFields;
        return j + 10 <= ((2 * j2) + 3) + ((j2 + 3) * 3);
    }
}
