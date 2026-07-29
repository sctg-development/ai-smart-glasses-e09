package defpackage;

import ch5.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ch5<T extends c<T>> {
    public static final int d = 16;
    public static final ch5 e = new ch5(true);
    public final l5f<T, Object> a;
    public boolean b;
    public boolean c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[kwh.b.values().length];
            b = iArr;
            try {
                iArr[kwh.b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[kwh.b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[kwh.b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[kwh.b.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[kwh.b.m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[kwh.b.C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[kwh.b.F.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[kwh.b.H.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[kwh.b.M.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[kwh.b.N.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[kwh.b.L.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[kwh.b.Q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[kwh.b.X.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[kwh.b.Z.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[kwh.b.g1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[kwh.b.h1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[kwh.b.i1.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[kwh.b.Y.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[kwh.c.values().length];
            a = iArr2;
            try {
                iArr2[kwh.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[kwh.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[kwh.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[kwh.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[kwh.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[kwh.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[kwh.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[kwh.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[kwh.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public static final class b<T extends c<T>> {
        public l5f<T, Object> a;
        public boolean b;
        public boolean c;
        public boolean d;

        public /* synthetic */ b(a aVar) {
            this();
        }

        private ch5<T> buildImpl(boolean partial) {
            if (this.a.isEmpty()) {
                return ch5.emptySet();
            }
            this.c = false;
            l5f<T, Object> l5fVarCloneAllFieldsMap = this.a;
            if (this.d) {
                l5fVarCloneAllFieldsMap = ch5.cloneAllFieldsMap(l5fVarCloneAllFieldsMap, false);
                replaceBuilders(l5fVarCloneAllFieldsMap, partial);
            }
            ch5<T> ch5Var = new ch5<>(l5fVarCloneAllFieldsMap, null);
            ch5Var.c = this.b;
            return ch5Var;
        }

        private void ensureIsMutable() {
            if (this.c) {
                return;
            }
            this.a = ch5.cloneAllFieldsMap(this.a, true);
            this.c = true;
        }

        public static <T extends c<T>> b<T> fromFieldSet(ch5<T> fieldSet) {
            b<T> bVar = new b<>(ch5.cloneAllFieldsMap(fieldSet.a, true));
            bVar.b = fieldSet.c;
            return bVar;
        }

        private void mergeFromField(final Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof tk8) {
                value = ((tk8) value).getValue();
            }
            if (key.isRepeated()) {
                List arrayList = (List) a(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.a.put(key, arrayList);
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    arrayList.add(ch5.cloneIfMutable(it.next()));
                }
                return;
            }
            if (key.getLiteJavaType() != kwh.c.MESSAGE) {
                this.a.put(key, ch5.cloneIfMutable(value));
                return;
            }
            Object objA = a(key);
            if (objA == null) {
                this.a.put(key, ch5.cloneIfMutable(value));
            } else if (objA instanceof mca.a) {
                key.internalMergeFrom((mca.a) objA, (mca) value);
            } else {
                this.a.put(key, key.internalMergeFrom(((mca) objA).toBuilder(), (mca) value).build());
            }
        }

        private static Object replaceBuilder(Object value, boolean partial) {
            if (!(value instanceof mca.a)) {
                return value;
            }
            mca.a aVar = (mca.a) value;
            return partial ? aVar.buildPartial() : aVar.build();
        }

        private static <T extends c<T>> void replaceBuilders(l5f<T, Object> fieldMap, boolean partial) {
            for (int i = 0; i < fieldMap.getNumArrayEntries(); i++) {
                replaceBuilders(fieldMap.getArrayEntryAt(i), partial);
            }
            Iterator it = fieldMap.getOverflowEntries().iterator();
            while (it.hasNext()) {
                replaceBuilders((Map.Entry) it.next(), partial);
            }
        }

        private void verifyType(final T descriptor, final Object value) {
            if (ch5.isValidType(descriptor.getLiteType(), value)) {
                return;
            }
            if (descriptor.getLiteType().getJavaType() != kwh.c.MESSAGE || !(value instanceof mca.a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()));
            }
        }

        public Object a(final T descriptor) {
            Object obj = this.a.get(descriptor);
            return obj instanceof tk8 ? ((tk8) obj).getValue() : obj;
        }

        public void addRepeatedField(final T descriptor, final Object value) {
            List arrayList;
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.d = this.d || (value instanceof mca.a);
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

        public ch5<T> build() {
            return buildImpl(false);
        }

        public ch5<T> buildPartial() {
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
            l5f l5fVarCloneAllFieldsMap = ch5.cloneAllFieldsMap(this.a, false);
            if (this.a.isImmutable()) {
                l5fVarCloneAllFieldsMap.makeImmutable();
            } else {
                replaceBuilders(l5fVarCloneAllFieldsMap, true);
            }
            return l5fVarCloneAllFieldsMap;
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
            for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
                if (!ch5.isInitialized(this.a.getArrayEntryAt(i))) {
                    return false;
                }
            }
            Iterator it = this.a.getOverflowEntries().iterator();
            while (it.hasNext()) {
                if (!ch5.isInitialized((Map.Entry) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void mergeFrom(final ch5<T> other) {
            ensureIsMutable();
            for (int i = 0; i < other.a.getNumArrayEntries(); i++) {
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
                for (Object obj2 : arrayList) {
                    verifyType(t, obj2);
                    this.d = this.d || (obj2 instanceof mca.a);
                }
                obj = arrayList;
            }
            if (obj instanceof tk8) {
                this.b = true;
            }
            this.d = this.d || (obj instanceof mca.a);
            this.a.put(t, obj);
        }

        public void setRepeatedField(final T descriptor, final int index, final Object value) {
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.d = this.d || (value instanceof mca.a);
            Object objA = a(descriptor);
            if (objA == null) {
                throw new IndexOutOfBoundsException();
            }
            verifyType(descriptor, value);
            ((List) objA).set(index, value);
        }

        private b() {
            this(l5f.h(16));
        }

        private b(l5f<T, Object> fields) {
            this.a = fields;
            this.c = true;
        }

        private static <T extends c<T>> void replaceBuilders(Map.Entry<T, Object> entry, boolean partial) {
            entry.setValue(replaceBuilders(entry.getKey(), entry.getValue(), partial));
        }

        private static <T extends c<T>> Object replaceBuilders(T descriptor, Object value, boolean partial) {
            if (value == null || descriptor.getLiteJavaType() != kwh.c.MESSAGE) {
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
        cx7.e<?> getEnumType();

        kwh.c getLiteJavaType();

        kwh.b getLiteType();

        int getNumber();

        mca.a internalMergeFrom(mca.a to, mca from);

        boolean isPacked();

        boolean isRepeated();
    }

    public /* synthetic */ ch5(l5f l5fVar, a aVar) {
        this(l5fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> l5f<T, Object> cloneAllFieldsMap(l5f<T, Object> fields, boolean copyList) {
        l5f<T, Object> l5fVarH = l5f.h(16);
        for (int i = 0; i < fields.getNumArrayEntries(); i++) {
            cloneFieldEntry(l5fVarH, fields.getArrayEntryAt(i), copyList);
        }
        Iterator it = fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            cloneFieldEntry(l5fVarH, (Map.Entry) it.next(), copyList);
        }
        return l5fVarH;
    }

    private static <T extends c<T>> void cloneFieldEntry(Map<T, Object> map, Map.Entry<T, Object> entry, boolean copyList) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof tk8) {
            map.put(key, ((tk8) value).getValue());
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
        kwh.b liteType = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (!descriptor.isRepeated()) {
            return h(liteType, number, value);
        }
        List list = (List) value;
        int iH = 0;
        if (!descriptor.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iH += h(liteType, number, it.next());
            }
            return iH;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iH += i(liteType, it2.next());
        }
        return s42.computeTagSize(number) + iH + s42.computeUInt32SizeNoTag(iH);
    }

    public static <T extends c<T>> ch5<T> emptySet() {
        return e;
    }

    public static int h(final kwh.b type, final int number, final Object value) {
        int iComputeTagSize = s42.computeTagSize(number);
        if (type == kwh.b.M) {
            iComputeTagSize *= 2;
        }
        return iComputeTagSize + i(type, value);
    }

    public static int i(final kwh.b type, final Object value) {
        switch (a.b[type.ordinal()]) {
            case 1:
                return s42.computeDoubleSizeNoTag(((Double) value).doubleValue());
            case 2:
                return s42.computeFloatSizeNoTag(((Float) value).floatValue());
            case 3:
                return s42.computeInt64SizeNoTag(((Long) value).longValue());
            case 4:
                return s42.computeUInt64SizeNoTag(((Long) value).longValue());
            case 5:
                return s42.computeInt32SizeNoTag(((Integer) value).intValue());
            case 6:
                return s42.computeFixed64SizeNoTag(((Long) value).longValue());
            case 7:
                return s42.computeFixed32SizeNoTag(((Integer) value).intValue());
            case 8:
                return s42.computeBoolSizeNoTag(((Boolean) value).booleanValue());
            case 9:
                return s42.computeGroupSizeNoTag((mca) value);
            case 10:
                return value instanceof tk8 ? s42.computeLazyFieldSizeNoTag((tk8) value) : s42.computeMessageSizeNoTag((mca) value);
            case 11:
                return value instanceof ui1 ? s42.computeBytesSizeNoTag((ui1) value) : s42.computeStringSizeNoTag((String) value);
            case 12:
                return value instanceof ui1 ? s42.computeBytesSizeNoTag((ui1) value) : s42.computeByteArraySizeNoTag((byte[]) value);
            case 13:
                return s42.computeUInt32SizeNoTag(((Integer) value).intValue());
            case 14:
                return s42.computeSFixed32SizeNoTag(((Integer) value).intValue());
            case 15:
                return s42.computeSFixed64SizeNoTag(((Long) value).longValue());
            case 16:
                return s42.computeSInt32SizeNoTag(((Integer) value).intValue());
            case 17:
                return s42.computeSInt64SizeNoTag(((Long) value).longValue());
            case 18:
                return value instanceof cx7.d ? s42.computeEnumSizeNoTag(((cx7.d) value).getNumber()) : s42.computeEnumSizeNoTag(((Integer) value).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean isMessageFieldValueInitialized(Object value) {
        if (value instanceof nca) {
            return ((nca) value).isInitialized();
        }
        if (value instanceof tk8) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidType(final kwh.b type, final Object value) {
        cx7.a(value);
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
                return (value instanceof ui1) || (value instanceof byte[]);
            case 8:
                return (value instanceof Integer) || (value instanceof cx7.d);
            case 9:
                return (value instanceof mca) || (value instanceof tk8);
            default:
                return false;
        }
    }

    public static int k(final kwh.b type, boolean isPacked) {
        if (isPacked) {
            return 2;
        }
        return type.getWireType();
    }

    public static void m(final s42 output, final kwh.b type, final int number, final Object value) throws IOException {
        if (type == kwh.b.M) {
            output.writeGroup(number, (mca) value);
        } else {
            output.writeTag(number, k(type, false));
            n(output, type, value);
        }
    }

    private void mergeFromField(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof tk8) {
            value = ((tk8) value).getValue();
        }
        if (key.isRepeated()) {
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
        if (key.getLiteJavaType() != kwh.c.MESSAGE) {
            this.a.put(key, cloneIfMutable(value));
            return;
        }
        Object field2 = getField(key);
        if (field2 == null) {
            this.a.put(key, cloneIfMutable(value));
        } else {
            this.a.put(key, key.internalMergeFrom(((mca) field2).toBuilder(), (mca) value).build());
        }
    }

    public static void n(final s42 output, final kwh.b type, final Object value) throws IOException {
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
                output.writeGroupNoTag((mca) value);
                break;
            case 10:
                output.writeMessageNoTag((mca) value);
                break;
            case 11:
                if (!(value instanceof ui1)) {
                    output.writeStringNoTag((String) value);
                } else {
                    output.writeBytesNoTag((ui1) value);
                }
                break;
            case 12:
                if (!(value instanceof ui1)) {
                    output.writeByteArrayNoTag((byte[]) value);
                } else {
                    output.writeBytesNoTag((ui1) value);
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
                if (!(value instanceof cx7.d)) {
                    output.writeEnumNoTag(((Integer) value).intValue());
                } else {
                    output.writeEnumNoTag(((cx7.d) value).getNumber());
                }
                break;
        }
    }

    public static <T extends c<T>> b<T> newBuilder() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> ch5<T> newFieldSet() {
        return new ch5<>();
    }

    public static Object readPrimitiveField(o42 input, final kwh.b type, boolean checkUtf8) throws IOException {
        return checkUtf8 ? kwh.b(input, type, kwh.d.b) : kwh.b(input, type, kwh.d.a);
    }

    private void verifyType(final T descriptor, final Object value) {
        if (!isValidType(descriptor.getLiteType(), value)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()));
        }
    }

    public static void writeField(final c<?> descriptor, final Object value, final s42 output) throws IOException {
        kwh.b liteType = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (!descriptor.isRepeated()) {
            if (value instanceof tk8) {
                m(output, liteType, number, ((tk8) value).getValue());
                return;
            } else {
                m(output, liteType, number, value);
                return;
            }
        }
        List list = (List) value;
        if (!descriptor.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m(output, liteType, number, it.next());
            }
        } else {
            if (list.isEmpty()) {
                return;
            }
            output.writeTag(number, 2);
            Iterator it2 = list.iterator();
            int i = 0;
            while (it2.hasNext()) {
                i += i(liteType, it2.next());
            }
            output.writeUInt32NoTag(i);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                n(output, liteType, it3.next());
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
        if (o instanceof ch5) {
            return this.a.equals(((ch5) o).a);
        }
        return false;
    }

    public Map<T, Object> getAllFields() {
        if (!this.c) {
            return this.a.isImmutable() ? this.a : Collections.unmodifiableMap(this.a);
        }
        l5f l5fVarCloneAllFieldsMap = cloneAllFieldsMap(this.a, false);
        if (this.a.isImmutable()) {
            l5fVarCloneAllFieldsMap.makeImmutable();
        }
        return l5fVarCloneAllFieldsMap;
    }

    public Object getField(final T descriptor) {
        Object obj = this.a.get(descriptor);
        return obj instanceof tk8 ? ((tk8) obj).getValue() : obj;
    }

    public int getMessageSetSerializedSize() {
        int messageSetSerializedSize = 0;
        for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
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
        int iComputeFieldSize = 0;
        for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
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
        for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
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
        return this.c ? new tk8.c(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public Iterator<Map.Entry<T, Object>> j() {
        return this.c ? new tk8.c(this.a.f().iterator()) : this.a.f().iterator();
    }

    public boolean l() {
        return this.a.isEmpty();
    }

    public void makeImmutable() {
        if (this.b) {
            return;
        }
        for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
            Map.Entry<K, Object> arrayEntryAt = this.a.getArrayEntryAt(i);
            if (arrayEntryAt.getValue() instanceof nq6) {
                ((nq6) arrayEntryAt.getValue()).F();
            }
        }
        this.a.makeImmutable();
        this.b = true;
    }

    public void mergeFrom(final ch5<T> other) {
        for (int i = 0; i < other.a.getNumArrayEntries(); i++) {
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
        if (obj instanceof tk8) {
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

    public void writeMessageSetTo(final s42 output) throws IOException {
        for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
            writeMessageSetTo(this.a.getArrayEntryAt(i), output);
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            writeMessageSetTo((Map.Entry) it.next(), output);
        }
    }

    public void writeTo(final s42 output) throws IOException {
        for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
            Map.Entry<K, Object> arrayEntryAt = this.a.getArrayEntryAt(i);
            writeField((c) arrayEntryAt.getKey(), arrayEntryAt.getValue(), output);
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            writeField((c) entry.getKey(), entry.getValue(), output);
        }
    }

    private ch5() {
        this.a = l5f.h(16);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ch5<T> m1037clone() {
        ch5<T> ch5VarNewFieldSet = newFieldSet();
        for (int i = 0; i < this.a.getNumArrayEntries(); i++) {
            Map.Entry<K, Object> arrayEntryAt = this.a.getArrayEntryAt(i);
            ch5VarNewFieldSet.setField((c) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        Iterator it = this.a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ch5VarNewFieldSet.setField((c) entry.getKey(), entry.getValue());
        }
        ch5VarNewFieldSet.c = this.c;
        return ch5VarNewFieldSet;
    }

    private ch5(final boolean dummy) {
        this(l5f.h(0));
        makeImmutable();
    }

    private int getMessageSetSerializedSize(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() == kwh.c.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            if (value instanceof tk8) {
                return s42.computeLazyFieldMessageSetExtensionSize(entry.getKey().getNumber(), (tk8) value);
            }
            return s42.computeMessageSetExtensionSize(entry.getKey().getNumber(), (mca) value);
        }
        return computeFieldSize(key, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean isInitialized(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != kwh.c.MESSAGE) {
            return true;
        }
        if (key.isRepeated()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!isMessageFieldValueInitialized(it.next())) {
                    return false;
                }
            }
            return true;
        }
        return isMessageFieldValueInitialized(entry.getValue());
    }

    private void writeMessageSetTo(final Map.Entry<T, Object> entry, final s42 output) throws IOException {
        T key = entry.getKey();
        if (key.getLiteJavaType() == kwh.c.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            Object value = entry.getValue();
            if (value instanceof tk8) {
                output.writeRawMessageSetExtension(entry.getKey().getNumber(), ((tk8) value).toByteString());
                return;
            } else {
                output.writeMessageSetExtension(entry.getKey().getNumber(), (mca) value);
                return;
            }
        }
        writeField(key, entry.getValue(), output);
    }

    private ch5(l5f<T, Object> fields) {
        this.a = fields;
        makeImmutable();
    }
}
