package defpackage;

import bh5.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class bh5<T extends c<T>> {
    public static final bh5<?> d = new bh5<>(true);
    public final m5f<T, Object> a;
    public boolean b;
    public boolean c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[jwh.b.values().length];
            b = iArr;
            try {
                iArr[jwh.b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[jwh.b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[jwh.b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[jwh.b.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[jwh.b.m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[jwh.b.C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[jwh.b.F.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[jwh.b.H.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[jwh.b.M.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[jwh.b.N.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[jwh.b.L.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[jwh.b.Q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[jwh.b.X.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[jwh.b.Z.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[jwh.b.g1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[jwh.b.h1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[jwh.b.i1.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[jwh.b.Y.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[jwh.c.values().length];
            a = iArr2;
            try {
                iArr2[jwh.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[jwh.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[jwh.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[jwh.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[jwh.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[jwh.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[jwh.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[jwh.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[jwh.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public static final class b<T extends c<T>> {
        public m5f<T, Object> a;
        public boolean b;
        public boolean c;
        public boolean d;

        public /* synthetic */ b(a aVar) {
            this();
        }

        private bh5<T> buildImpl(boolean partial) {
            if (this.a.isEmpty()) {
                return bh5.emptySet();
            }
            this.c = false;
            m5f<T, Object> m5fVarCloneAllFieldsMap = this.a;
            if (this.d) {
                m5fVarCloneAllFieldsMap = bh5.cloneAllFieldsMap(m5fVarCloneAllFieldsMap, false, false);
                replaceBuilders(m5fVarCloneAllFieldsMap, partial);
            }
            bh5<T> bh5Var = new bh5<>(m5fVarCloneAllFieldsMap, null);
            bh5Var.c = this.b;
            return bh5Var;
        }

        private void ensureIsMutable() {
            if (this.c) {
                return;
            }
            this.a = bh5.cloneAllFieldsMap(this.a, true, false);
            this.c = true;
        }

        public static <T extends c<T>> b<T> fromFieldSet(bh5<T> fieldSet) {
            b<T> bVar = new b<>(bh5.cloneAllFieldsMap(fieldSet.a, true, false));
            bVar.b = fieldSet.c;
            return bVar;
        }

        private void mergeFromField(final Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            boolean z = value instanceof sk8;
            if (key.isRepeated()) {
                if (z) {
                    throw new IllegalStateException("Lazy fields can not be repeated");
                }
                List arrayList = (List) a(key);
                List list = (List) value;
                int size = list.size();
                if (arrayList == null) {
                    arrayList = new ArrayList(size);
                    this.a.put(key, arrayList);
                }
                for (int i = 0; i < size; i++) {
                    arrayList.add(bh5.cloneIfMutable(list.get(i)));
                }
                return;
            }
            if (key.getLiteJavaType() != jwh.c.MESSAGE) {
                if (z) {
                    throw new IllegalStateException("Lazy fields must be message-valued");
                }
                this.a.put(key, bh5.cloneIfMutable(value));
                return;
            }
            Object objA = a(key);
            if (objA == null) {
                this.a.put(key, bh5.cloneIfMutable(value));
                if (z) {
                    this.b = true;
                    return;
                }
                return;
            }
            if (z) {
                value = ((sk8) value).getValue();
            }
            if (objA instanceof lca.a) {
                key.internalMergeFrom((lca.a) objA, (lca) value);
            } else {
                this.a.put(key, key.internalMergeFrom(((lca) objA).toBuilder(), (lca) value).build());
            }
        }

        private static Object replaceBuilder(Object value, boolean partial) {
            if (!(value instanceof lca.a)) {
                return value;
            }
            lca.a aVar = (lca.a) value;
            return partial ? aVar.buildPartial() : aVar.build();
        }

        private static <T extends c<T>> void replaceBuilders(m5f<T, Object> fieldMap, boolean partial) {
            int numArrayEntries = fieldMap.getNumArrayEntries();
            for (int i = 0; i < numArrayEntries; i++) {
                replaceBuilders(fieldMap.getArrayEntryAt(i), partial);
            }
            Iterator it = fieldMap.getOverflowEntries().iterator();
            while (it.hasNext()) {
                replaceBuilders((Map.Entry) it.next(), partial);
            }
        }

        private void verifyType(final T descriptor, final Object value) {
            if (bh5.isValidType(descriptor.getLiteType(), value)) {
                return;
            }
            if (descriptor.getLiteType().getJavaType() != jwh.c.MESSAGE || !(value instanceof lca.a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()));
            }
        }

        public Object a(final T descriptor) {
            Object obj = this.a.get(descriptor);
            return obj instanceof sk8 ? ((sk8) obj).getValue() : obj;
        }

        public void addRepeatedField(final T descriptor, final Object value) {
            List arrayList;
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.d = this.d || (value instanceof lca.a);
            verifyType(descriptor, value);
            Object objA = a(descriptor);
            if (objA == null) {
                arrayList = new ArrayList();
                this.a.put(descriptor, arrayList);
            } else {
                arrayList = (List) objA;
            }
            arrayList.add(value);
        }

        public Object b(final T descriptor, final int index) {
            if (!descriptor.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objA = a(descriptor);
            if (objA != null) {
                return ((List) objA).get(index);
            }
            throw new IndexOutOfBoundsException();
        }

        public bh5<T> build() {
            return buildImpl(false);
        }

        public bh5<T> buildPartial() {
            return buildImpl(true);
        }

        public void clearField(final T descriptor) {
            ensureIsMutable();
            this.a.remove(descriptor);
            if (this.a.isEmpty()) {
                this.b = false;
            }
        }

        public Map<T, Object> getAllFields() {
            if (!this.b) {
                return this.a.isImmutable() ? this.a : Collections.unmodifiableMap(this.a);
            }
            m5f m5fVarCloneAllFieldsMap = bh5.cloneAllFieldsMap(this.a, false, true);
            if (this.a.isImmutable()) {
                m5fVarCloneAllFieldsMap.makeImmutable();
            } else {
                replaceBuilders(m5fVarCloneAllFieldsMap, true);
            }
            return m5fVarCloneAllFieldsMap;
        }

        public Object getField(final T descriptor) {
            return replaceBuilders(descriptor, a(descriptor), true);
        }

        public Object getRepeatedField(final T descriptor, final int index) {
            if (this.d) {
                ensureIsMutable();
            }
            return replaceBuilder(b(descriptor, index), true);
        }

        public int getRepeatedFieldCount(final T descriptor) {
            if (!descriptor.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            Object objA = a(descriptor);
            if (objA == null) {
                return 0;
            }
            return ((List) objA).size();
        }

        public boolean hasField(final T descriptor) {
            if (descriptor.isRepeated()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.a.get(descriptor) != null;
        }

        public boolean isInitialized() {
            int numArrayEntries = this.a.getNumArrayEntries();
            for (int i = 0; i < numArrayEntries; i++) {
                if (!bh5.isInitialized(this.a.getArrayEntryAt(i))) {
                    return false;
                }
            }
            Iterator it = this.a.getOverflowEntries().iterator();
            while (it.hasNext()) {
                if (!bh5.isInitialized((Map.Entry) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void mergeFrom(final bh5<T> other) {
            ensureIsMutable();
            int numArrayEntries = other.a.getNumArrayEntries();
            for (int i = 0; i < numArrayEntries; i++) {
                mergeFromField(other.a.getArrayEntryAt(i));
            }
            Iterator it = other.a.getOverflowEntries().iterator();
            while (it.hasNext()) {
                mergeFromField((Map.Entry) it.next());
            }
        }

        public void setField(T t, Object obj) {
            ensureIsMutable();
            if (!t.isRepeated()) {
                verifyType(t, obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList((List) obj);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Object obj2 = arrayList.get(i);
                    verifyType(t, obj2);
                    this.d = this.d || (obj2 instanceof lca.a);
                }
                obj = arrayList;
            }
            if (obj instanceof sk8) {
                this.b = true;
            }
            this.d = this.d || (obj instanceof lca.a);
            this.a.put(t, obj);
        }

        public void setRepeatedField(final T descriptor, final int index, final Object value) {
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.d = this.d || (value instanceof lca.a);
            Object objA = a(descriptor);
            if (objA == null) {
                throw new IndexOutOfBoundsException();
            }
            verifyType(descriptor, value);
            ((List) objA).set(index, value);
        }

        private b() {
            this(m5f.g());
        }

        private b(m5f<T, Object> fields) {
            this.a = fields;
            this.c = true;
        }

        private static <T extends c<T>> void replaceBuilders(Map.Entry<T, Object> entry, boolean partial) {
            entry.setValue(replaceBuilders(entry.getKey(), entry.getValue(), partial));
        }

        private static <T extends c<T>> Object replaceBuilders(T descriptor, Object value, boolean partial) {
            if (value == null || descriptor.getLiteJavaType() != jwh.c.MESSAGE) {
                return value;
            }
            if (descriptor.isRepeated()) {
                if (value instanceof List) {
                    List arrayList = (List) value;
                    for (int i = 0; i < arrayList.size(); i++) {
                        Object obj = arrayList.get(i);
                        Object objReplaceBuilder = replaceBuilder(obj, partial);
                        if (objReplaceBuilder != obj) {
                            if (arrayList == value) {
                                arrayList = new ArrayList(arrayList);
                            }
                            arrayList.set(i, objReplaceBuilder);
                        }
                    }
                    return arrayList;
                }
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + value.getClass());
            }
            return replaceBuilder(value, partial);
        }
    }

    public interface c<T extends c<T>> extends Comparable<T> {
        bx7.d<?> getEnumType();

        jwh.c getLiteJavaType();

        jwh.b getLiteType();

        int getNumber();

        lca.a internalMergeFrom(lca.a to, lca from);

        boolean isPacked();

        boolean isRepeated();
    }

    public /* synthetic */ bh5(m5f m5fVar, a aVar) {
        this(m5fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> m5f<T, Object> cloneAllFieldsMap(m5f<T, Object> fields, boolean copyList, boolean resolveLazyFields) {
        m5f<T, Object> m5fVarG = m5f.g();
        int numArrayEntries = fields.getNumArrayEntries();
        for (int i = 0; i < numArrayEntries; i++) {
            cloneFieldEntry(m5fVarG, fields.getArrayEntryAt(i), copyList, resolveLazyFields);
        }
        Iterator it = fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            cloneFieldEntry(m5fVarG, (Map.Entry) it.next(), copyList, resolveLazyFields);
        }
        return m5fVarG;
    }

    private static <T extends c<T>> void cloneFieldEntry(Map<T, Object> map, Map.Entry<T, Object> entry, boolean copyList, boolean resolveLazyFields) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (resolveLazyFields && (value instanceof sk8)) {
            map.put(key, ((sk8) value).getValue());
        } else if (copyList && (value instanceof List)) {
            map.put(key, new ArrayList((List) value));
        } else {
            map.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object cloneIfMutable(Object value) {
        if (!(value instanceof byte[])) {
            return value;
        }
        byte[] bArr = (byte[]) value;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int computeFieldSize(final c<?> descriptor, final Object value) {
        jwh.b liteType = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (!descriptor.isRepeated()) {
            return h(liteType, number, value);
        }
        List list = (List) value;
        int size = list.size();
        int i = 0;
        if (!descriptor.isPacked()) {
            int iH = 0;
            while (i < size) {
                iH += h(liteType, number, list.get(i));
                i++;
            }
            return iH;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int i2 = 0;
        while (i < size) {
            i2 += i(liteType, list.get(i));
            i++;
        }
        return r42.computeTagSize(number) + i2 + r42.computeUInt32SizeNoTag(i2);
    }

    public static <T extends c<T>> bh5<T> emptySet() {
        return (bh5<T>) d;
    }

    public static int h(final jwh.b type, final int number, final Object value) {
        int iComputeTagSize = r42.computeTagSize(number);
        if (type == jwh.b.M) {
            iComputeTagSize *= 2;
        }
        return iComputeTagSize + i(type, value);
    }

    public static int i(final jwh.b type, final Object value) {
        switch (a.b[type.ordinal()]) {
            case 1:
                return r42.computeDoubleSizeNoTag(((Double) value).doubleValue());
            case 2:
                return r42.computeFloatSizeNoTag(((Float) value).floatValue());
            case 3:
                return r42.computeInt64SizeNoTag(((Long) value).longValue());
            case 4:
                return r42.computeUInt64SizeNoTag(((Long) value).longValue());
            case 5:
                return r42.computeInt32SizeNoTag(((Integer) value).intValue());
            case 6:
                return r42.computeFixed64SizeNoTag(((Long) value).longValue());
            case 7:
                return r42.computeFixed32SizeNoTag(((Integer) value).intValue());
            case 8:
                return r42.computeBoolSizeNoTag(((Boolean) value).booleanValue());
            case 9:
                return r42.computeGroupSizeNoTag((lca) value);
            case 10:
                return value instanceof sk8 ? r42.computeLazyFieldSizeNoTag((sk8) value) : r42.computeMessageSizeNoTag((lca) value);
            case 11:
                return value instanceof vi1 ? r42.computeBytesSizeNoTag((vi1) value) : r42.computeStringSizeNoTag((String) value);
            case 12:
                return value instanceof vi1 ? r42.computeBytesSizeNoTag((vi1) value) : r42.computeByteArraySizeNoTag((byte[]) value);
            case 13:
                return r42.computeUInt32SizeNoTag(((Integer) value).intValue());
            case 14:
                return r42.computeSFixed32SizeNoTag(((Integer) value).intValue());
            case 15:
                return r42.computeSFixed64SizeNoTag(((Long) value).longValue());
            case 16:
                return r42.computeSInt32SizeNoTag(((Integer) value).intValue());
            case 17:
                return r42.computeSInt64SizeNoTag(((Long) value).longValue());
            case 18:
                return value instanceof bx7.c ? r42.computeEnumSizeNoTag(((bx7.c) value).getNumber()) : r42.computeEnumSizeNoTag(((Integer) value).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean isMessageFieldValueInitialized(Object value) {
        if (value instanceof oca) {
            return ((oca) value).isInitialized();
        }
        if (value instanceof sk8) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidType(final jwh.b type, final Object value) {
        bx7.a(value);
        switch (a.a[type.getJavaType().ordinal()]) {
            case 1:
                return value instanceof Integer;
            case 2:
                return value instanceof Long;
            case 3:
                return value instanceof Float;
            case 4:
                return value instanceof Double;
            case 5:
                return value instanceof Boolean;
            case 6:
                return value instanceof String;
            case 7:
                return (value instanceof vi1) || (value instanceof byte[]);
            case 8:
                return (value instanceof Integer) || (value instanceof bx7.c);
            case 9:
                return (value instanceof lca) || (value instanceof sk8);
            default:
                return false;
        }
    }

    public static int k(final jwh.b type, boolean isPacked) {
        if (isPacked) {
            return 2;
        }
        return type.getWireType();
    }

    public static void m(final r42 output, final jwh.b type, final int number, final Object value) throws IOException {
        if (type == jwh.b.M) {
            output.writeGroup(number, (lca) value);
        } else {
            output.writeTag(number, k(type, false));
            n(output, type, value);
        }
    }

    private void mergeFromField(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof sk8;
        if (key.isRepeated()) {
            if (z) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object field = getField(key);
            if (field == null) {
                field = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) field).add(cloneIfMutable(it.next()));
            }
            this.a.put(key, field);
            return;
        }
        if (key.getLiteJavaType() != jwh.c.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.a.put(key, cloneIfMutable(value));
            return;
        }
        Object field2 = getField(key);
        if (field2 == null) {
            this.a.put(key, cloneIfMutable(value));
            if (z) {
                this.c = true;
                return;
            }
            return;
        }
        if (z) {
            value = ((sk8) value).getValue();
        }
        this.a.put(key, key.internalMergeFrom(((lca) field2).toBuilder(), (lca) value).build());
    }

    public static void n(final r42 output, final jwh.b type, final Object value) throws IOException {
        switch (a.b[type.ordinal()]) {
            case 1:
                output.writeDoubleNoTag(((Double) value).doubleValue());
                break;
            case 2:
                output.writeFloatNoTag(((Float) value).floatValue());
                break;
            case 3:
                output.writeInt64NoTag(((Long) value).longValue());
                break;
            case 4:
                output.writeUInt64NoTag(((Long) value).longValue());
                break;
            case 5:
                output.writeInt32NoTag(((Integer) value).intValue());
                break;
            case 6:
                output.writeFixed64NoTag(((Long) value).longValue());
                break;
            case 7:
                output.writeFixed32NoTag(((Integer) value).intValue());
                break;
            case 8:
                output.writeBoolNoTag(((Boolean) value).booleanValue());
                break;
            case 9:
                output.writeGroupNoTag((lca) value);
                break;
            case 10:
                output.writeMessageNoTag((lca) value);
                break;
            case 11:
                if (!(value instanceof vi1)) {
                    output.writeStringNoTag((String) value);
                } else {
                    output.writeBytesNoTag((vi1) value);
                }
                break;
            case 12:
                if (!(value instanceof vi1)) {
                    output.writeByteArrayNoTag((byte[]) value);
                } else {
                    output.writeBytesNoTag((vi1) value);
                }
                break;
            case 13:
                output.writeUInt32NoTag(((Integer) value).intValue());
                break;
            case 14:
                output.writeSFixed32NoTag(((Integer) value).intValue());
                break;
            case 15:
                output.writeSFixed64NoTag(((Long) value).longValue());
                break;
            case 16:
                output.writeSInt32NoTag(((Integer) value).intValue());
                break;
            case 17:
                output.writeSInt64NoTag(((Long) value).longValue());
                break;
            case 18:
                if (!(value instanceof bx7.c)) {
                    output.writeEnumNoTag(((Integer) value).intValue());
                } else {
                    output.writeEnumNoTag(((bx7.c) value).getNumber());
                }
                break;
        }
    }

    public static <T extends c<T>> b<T> newBuilder() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> bh5<T> newFieldSet() {
        return new bh5<>();
    }

    public static Object readPrimitiveField(n42 input, final jwh.b type, boolean checkUtf8) throws IOException {
        return checkUtf8 ? jwh.b(input, type, jwh.d.b) : jwh.b(input, type, jwh.d.a);
    }

    private void verifyType(final T descriptor, final Object value) {
        if (!isValidType(descriptor.getLiteType(), value)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()));
        }
    }

    public static void writeField(final c<?> descriptor, final Object value, final r42 output) throws IOException {
        jwh.b liteType = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (!descriptor.isRepeated()) {
            if (value instanceof sk8) {
                m(output, liteType, number, ((sk8) value).getValue());
                return;
            } else {
                m(output, liteType, number, value);
                return;
            }
        }
        List list = (List) value;
        int size = list.size();
        int i = 0;
        if (!descriptor.isPacked()) {
            while (i < size) {
                m(output, liteType, number, list.get(i));
                i++;
            }
        } else {
            if (list.isEmpty()) {
                return;
            }
            output.writeTag(number, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += i(liteType, list.get(i3));
            }
            output.writeUInt32NoTag(i2);
            while (i < size) {
                n(output, liteType, list.get(i));
                i++;
            }
        }
    }

    public void addRepeatedField(final T descriptor, final Object value) {
        List arrayList;
        if (!descriptor.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        verifyType(descriptor, value);
        Object field = getField(descriptor);
        if (field == null) {
            arrayList = new ArrayList();
            this.a.put(descriptor, arrayList);
        } else {
            arrayList = (List) field;
        }
        arrayList.add(value);
    }

    public void clear() {
        this.a.clear();
        this.c = false;
    }

    public void clearField(final T descriptor) {
        this.a.remove(descriptor);
        if (this.a.isEmpty()) {
            this.c = false;
        }
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof bh5) {
            return this.a.equals(((bh5) o).a);
        }
        return false;
    }

    public Map<T, Object> getAllFields() {
        if (!this.c) {
            return this.a.isImmutable() ? this.a : Collections.unmodifiableMap(this.a);
        }
        m5f m5fVarCloneAllFieldsMap = cloneAllFieldsMap(this.a, false, true);
        if (this.a.isImmutable()) {
            m5fVarCloneAllFieldsMap.makeImmutable();
        }
        return m5fVarCloneAllFieldsMap;
    }

    public Object getField(final T descriptor) {
        Object obj = this.a.get(descriptor);
        return obj instanceof sk8 ? ((sk8) obj).getValue() : obj;
    }

    public int getMessageSetSerializedSize() {
        int numArrayEntries = this.a.getNumArrayEntries();
        int messageSetSerializedSize = 0;
        for (int i = 0; i < numArrayEntries; i++) {
            messageSetSerializedSize += getMessageSetSerializedSize(this.a.getArrayEntryAt(i));
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            messageSetSerializedSize += getMessageSetSerializedSize((Map.Entry) it.next());
        }
        return messageSetSerializedSize;
    }

    public Object getRepeatedField(final T descriptor, final int index) {
        if (!descriptor.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(descriptor);
        if (field != null) {
            return ((List) field).get(index);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getRepeatedFieldCount(final T descriptor) {
        if (!descriptor.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(descriptor);
        if (field == null) {
            return 0;
        }
        return ((List) field).size();
    }

    public int getSerializedSize() {
        int numArrayEntries = this.a.getNumArrayEntries();
        int iComputeFieldSize = 0;
        for (int i = 0; i < numArrayEntries; i++) {
            Map.Entry<K, Object> arrayEntryAt = this.a.getArrayEntryAt(i);
            iComputeFieldSize += computeFieldSize((c) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iComputeFieldSize += computeFieldSize((c) entry.getKey(), entry.getValue());
        }
        return iComputeFieldSize;
    }

    public boolean hasField(final T descriptor) {
        if (descriptor.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.a.get(descriptor) != null;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isImmutable() {
        return this.b;
    }

    public boolean isInitialized() {
        int numArrayEntries = this.a.getNumArrayEntries();
        for (int i = 0; i < numArrayEntries; i++) {
            if (!isInitialized(this.a.getArrayEntryAt(i))) {
                return false;
            }
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            if (!isInitialized((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> iterator() {
        if (l()) {
            return Collections.emptyIterator();
        }
        return this.c ? new sk8.c(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public Iterator<Map.Entry<T, Object>> j() {
        if (l()) {
            return Collections.emptyIterator();
        }
        return this.c ? new sk8.c(this.a.f().iterator()) : this.a.f().iterator();
    }

    public boolean l() {
        return this.a.isEmpty();
    }

    public void makeImmutable() {
        if (this.b) {
            return;
        }
        int numArrayEntries = this.a.getNumArrayEntries();
        for (int i = 0; i < numArrayEntries; i++) {
            Map.Entry<K, Object> arrayEntryAt = this.a.getArrayEntryAt(i);
            if (arrayEntryAt.getValue() instanceof mq6) {
                ((mq6) arrayEntryAt.getValue()).E();
            }
        }
        this.a.makeImmutable();
        this.b = true;
    }

    public void mergeFrom(final bh5<T> other) {
        int numArrayEntries = other.a.getNumArrayEntries();
        for (int i = 0; i < numArrayEntries; i++) {
            mergeFromField(other.a.getArrayEntryAt(i));
        }
        Iterator it = other.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            mergeFromField((Map.Entry) it.next());
        }
    }

    public void setField(T t, Object obj) {
        if (!t.isRepeated()) {
            verifyType(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                verifyType(t, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof sk8) {
            this.c = true;
        }
        this.a.put(t, obj);
    }

    public void setRepeatedField(final T descriptor, final int index, final Object value) {
        if (!descriptor.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(descriptor);
        if (field == null) {
            throw new IndexOutOfBoundsException();
        }
        verifyType(descriptor, value);
        ((List) field).set(index, value);
    }

    public void writeMessageSetTo(final r42 output) throws IOException {
        int numArrayEntries = this.a.getNumArrayEntries();
        for (int i = 0; i < numArrayEntries; i++) {
            writeMessageSetTo(this.a.getArrayEntryAt(i), output);
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            writeMessageSetTo((Map.Entry) it.next(), output);
        }
    }

    public void writeTo(final r42 output) throws IOException {
        int numArrayEntries = this.a.getNumArrayEntries();
        for (int i = 0; i < numArrayEntries; i++) {
            Map.Entry<K, Object> arrayEntryAt = this.a.getArrayEntryAt(i);
            writeField((c) arrayEntryAt.getKey(), arrayEntryAt.getValue(), output);
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            writeField((c) entry.getKey(), entry.getValue(), output);
        }
    }

    private bh5() {
        this.a = m5f.g();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public bh5<T> m905clone() {
        bh5<T> bh5VarNewFieldSet = newFieldSet();
        int numArrayEntries = this.a.getNumArrayEntries();
        for (int i = 0; i < numArrayEntries; i++) {
            Map.Entry<K, Object> arrayEntryAt = this.a.getArrayEntryAt(i);
            bh5VarNewFieldSet.setField((c) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            bh5VarNewFieldSet.setField((c) entry.getKey(), entry.getValue());
        }
        bh5VarNewFieldSet.c = this.c;
        return bh5VarNewFieldSet;
    }

    private bh5(final boolean dummy) {
        this(m5f.g());
        makeImmutable();
    }

    private int getMessageSetSerializedSize(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() == jwh.c.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            if (value instanceof sk8) {
                return r42.computeLazyFieldMessageSetExtensionSize(entry.getKey().getNumber(), (sk8) value);
            }
            return r42.computeMessageSetExtensionSize(entry.getKey().getNumber(), (lca) value);
        }
        return computeFieldSize(key, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean isInitialized(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != jwh.c.MESSAGE) {
            return true;
        }
        if (key.isRepeated()) {
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (!isMessageFieldValueInitialized(list.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return isMessageFieldValueInitialized(entry.getValue());
    }

    private void writeMessageSetTo(final Map.Entry<T, Object> entry, final r42 output) throws IOException {
        T key = entry.getKey();
        if (key.getLiteJavaType() == jwh.c.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            Object value = entry.getValue();
            if (value instanceof sk8) {
                output.writeRawMessageSetExtension(entry.getKey().getNumber(), ((sk8) value).toByteString());
                return;
            } else {
                output.writeMessageSetExtension(entry.getKey().getNumber(), (lca) value);
                return;
            }
        }
        writeField(key, entry.getValue(), output);
    }

    private bh5(m5f<T, Object> fields) {
        this.a = fields;
        makeImmutable();
    }
}
