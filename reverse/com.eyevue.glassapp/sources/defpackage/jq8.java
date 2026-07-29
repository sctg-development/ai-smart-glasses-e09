package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public class jq8 extends e4<String> implements kq8, RandomAccess {
    public static final jq8 d;

    @Deprecated
    public static final kq8 e;
    public final List<Object> c;

    public static class a extends AbstractList<byte[]> implements RandomAccess {
        public final jq8 a;

        public a(jq8 list) {
            this.a = list;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, byte[] s) {
            this.a.add(index, s);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] get(int index) {
            return this.a.getByteArray(index);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] remove(int index) {
            String strRemove = this.a.remove(index);
            ((AbstractList) this).modCount++;
            return jq8.asByteArray(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] set(int index, byte[] s) {
            Object andReturn = this.a.setAndReturn(index, s);
            ((AbstractList) this).modCount++;
            return jq8.asByteArray(andReturn);
        }
    }

    public static class b extends AbstractList<ui1> implements RandomAccess {
        public final jq8 a;

        public b(jq8 list) {
            this.a = list;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, ui1 s) {
            this.a.add(index, s);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public ui1 get(int index) {
            return this.a.getByteString(index);
        }

        @Override // java.util.AbstractList, java.util.List
        public ui1 remove(int index) {
            String strRemove = this.a.remove(index);
            ((AbstractList) this).modCount++;
            return jq8.asByteString(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        public ui1 set(int index, ui1 s) {
            Object andReturn = this.a.setAndReturn(index, s);
            ((AbstractList) this).modCount++;
            return jq8.asByteString(andReturn);
        }
    }

    static {
        jq8 jq8Var = new jq8(false);
        d = jq8Var;
        e = jq8Var;
    }

    public jq8() {
        this(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] asByteArray(Object o) {
        if (o instanceof byte[]) {
            return (byte[]) o;
        }
        return o instanceof String ? cx7.toByteArray((String) o) : ((ui1) o).toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ui1 asByteString(Object o) {
        if (o instanceof ui1) {
            return (ui1) o;
        }
        return o instanceof String ? ui1.copyFromUtf8((String) o) : ui1.copyFrom((byte[]) o);
    }

    private static String asString(Object o) {
        if (o instanceof String) {
            return (String) o;
        }
        return o instanceof ui1 ? ((ui1) o).toStringUtf8() : cx7.toStringUtf8((byte[]) o);
    }

    public static jq8 emptyList() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object setAndReturn(int index, ui1 s) {
        a();
        return this.c.set(index, s);
    }

    @Override // defpackage.e4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> c) {
        return addAll(size(), c);
    }

    @Override // defpackage.kq8
    public boolean addAllByteArray(Collection<byte[]> c) {
        a();
        boolean zAddAll = this.c.addAll(c);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.kq8
    public boolean addAllByteString(Collection<? extends ui1> values) {
        a();
        boolean zAddAll = this.c.addAll(values);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.kq8
    public List<byte[]> asByteArrayList() {
        return new a(this);
    }

    @Override // defpackage.pzc
    public List<ui1> asByteStringList() {
        return new b(this);
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        a();
        this.c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object o) {
        return super.equals(o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kq8
    public byte[] getByteArray(int i) {
        Object obj = this.c.get(i);
        byte[] bArrAsByteArray = asByteArray(obj);
        if (bArrAsByteArray != obj) {
            this.c.set(i, bArrAsByteArray);
        }
        return bArrAsByteArray;
    }

    @Override // defpackage.kq8
    public ui1 getByteString(int index) {
        Object obj = this.c.get(index);
        ui1 ui1VarAsByteString = asByteString(obj);
        if (ui1VarAsByteString != obj) {
            this.c.set(index, ui1VarAsByteString);
        }
        return ui1VarAsByteString;
    }

    @Override // defpackage.kq8
    public Object getRaw(int index) {
        return this.c.get(index);
    }

    @Override // defpackage.kq8
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.c);
    }

    @Override // defpackage.kq8
    public kq8 getUnmodifiableView() {
        return isModifiable() ? new j3h(this) : this;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.e4, cx7.k
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // defpackage.kq8
    public void mergeFrom(kq8 other) {
        a();
        for (Object obj : other.getUnderlyingElements()) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                this.c.add(Arrays.copyOf(bArr, bArr.length));
            } else {
                this.c.add(obj);
            }
        }
    }

    @Override // defpackage.e4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection c) {
        return super.removeAll(c);
    }

    @Override // defpackage.e4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection c) {
        return super.retainAll(c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.c.size();
    }

    private jq8(boolean isMutable) {
        super(isMutable);
        this.c = Collections.emptyList();
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object e2) {
        return super.add(e2);
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends String> c) {
        a();
        if (c instanceof kq8) {
            c = ((kq8) c).getUnderlyingElements();
        }
        boolean zAddAll = this.c.addAll(index, c);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int index) {
        Object obj = this.c.get(index);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ui1) {
            ui1 ui1Var = (ui1) obj;
            String stringUtf8 = ui1Var.toStringUtf8();
            if (ui1Var.isValidUtf8()) {
                this.c.set(index, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String stringUtf9 = cx7.toStringUtf8(bArr);
        if (cx7.isValidUtf8(bArr)) {
            this.c.set(index, stringUtf9);
        }
        return stringUtf9;
    }

    @Override // cx7.k, cx7.c
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public jq8 mutableCopyWithCapacity2(int capacity) {
        if (capacity < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(capacity);
        arrayList.addAll(this.c);
        return new jq8((ArrayList<Object>) arrayList);
    }

    @Override // defpackage.e4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object o) {
        return super.remove(o);
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public String set(int index, String s) {
        a();
        return asString(this.c.set(index, s));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object setAndReturn(int index, byte[] s) {
        a();
        return this.c.set(index, s);
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public void add(int index, String element) {
        a();
        this.c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public String remove(int index) {
        a();
        Object objRemove = this.c.remove(index);
        ((AbstractList) this).modCount++;
        return asString(objRemove);
    }

    public jq8(int initialCapacity) {
        this((ArrayList<Object>) new ArrayList(initialCapacity));
    }

    public jq8(kq8 from) {
        this.c = new ArrayList(from.size());
        addAll(from);
    }

    @Override // defpackage.kq8
    public void set(int index, ui1 s) {
        setAndReturn(index, s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int index, ui1 element) {
        a();
        this.c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.kq8
    public void set(int index, byte[] s) {
        setAndReturn(index, s);
    }

    public jq8(List<String> from) {
        this((ArrayList<Object>) new ArrayList(from));
    }

    private jq8(ArrayList<Object> list) {
        this.c = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int index, byte[] element) {
        a();
        this.c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.kq8
    public void add(ui1 element) {
        a();
        this.c.add(element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.kq8
    public void add(byte[] element) {
        a();
        this.c.add(element);
        ((AbstractList) this).modCount++;
    }
}
