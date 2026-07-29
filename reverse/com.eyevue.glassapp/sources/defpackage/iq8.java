package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public class iq8 extends f4<String> implements lq8, RandomAccess {
    public static final iq8 d;

    @Deprecated
    public static final lq8 e;
    public final List<Object> c;

    public static class a extends AbstractList<byte[]> implements RandomAccess {
        public final iq8 a;

        public a(iq8 list) {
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
            return iq8.asByteArray(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] set(int index, byte[] s) {
            Object andReturn = this.a.setAndReturn(index, s);
            ((AbstractList) this).modCount++;
            return iq8.asByteArray(andReturn);
        }
    }

    public static class b extends AbstractList<vi1> implements RandomAccess {
        public final iq8 a;

        public b(iq8 list) {
            this.a = list;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, vi1 s) {
            this.a.add(index, s);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public vi1 get(int index) {
            return this.a.getByteString(index);
        }

        @Override // java.util.AbstractList, java.util.List
        public vi1 remove(int index) {
            String strRemove = this.a.remove(index);
            ((AbstractList) this).modCount++;
            return iq8.asByteString(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        public vi1 set(int index, vi1 s) {
            Object andReturn = this.a.setAndReturn(index, s);
            ((AbstractList) this).modCount++;
            return iq8.asByteString(andReturn);
        }
    }

    static {
        iq8 iq8Var = new iq8(false);
        d = iq8Var;
        e = iq8Var;
    }

    public iq8() {
        this(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] asByteArray(Object o) {
        if (o instanceof byte[]) {
            return (byte[]) o;
        }
        return o instanceof String ? bx7.toByteArray((String) o) : ((vi1) o).toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static vi1 asByteString(Object o) {
        if (o instanceof vi1) {
            return (vi1) o;
        }
        return o instanceof String ? vi1.copyFromUtf8((String) o) : vi1.copyFrom((byte[]) o);
    }

    private static String asString(Object o) {
        if (o instanceof String) {
            return (String) o;
        }
        return o instanceof vi1 ? ((vi1) o).toStringUtf8() : bx7.toStringUtf8((byte[]) o);
    }

    public static iq8 emptyList() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object setAndReturn(int index, vi1 s) {
        a();
        return this.c.set(index, s);
    }

    @Override // defpackage.f4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> c) {
        return addAll(size(), c);
    }

    @Override // defpackage.lq8
    public boolean addAllByteArray(Collection<byte[]> c) {
        a();
        boolean zAddAll = this.c.addAll(c);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.lq8
    public boolean addAllByteString(Collection<? extends vi1> values) {
        a();
        boolean zAddAll = this.c.addAll(values);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.lq8
    public List<byte[]> asByteArrayList() {
        return new a(this);
    }

    @Override // defpackage.qzc
    public List<vi1> asByteStringList() {
        return new b(this);
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        a();
        this.c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object o) {
        return super.equals(o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lq8
    public byte[] getByteArray(int i) {
        Object obj = this.c.get(i);
        byte[] bArrAsByteArray = asByteArray(obj);
        if (bArrAsByteArray != obj) {
            this.c.set(i, bArrAsByteArray);
        }
        return bArrAsByteArray;
    }

    @Override // defpackage.lq8
    public vi1 getByteString(int index) {
        Object obj = this.c.get(index);
        vi1 vi1VarAsByteString = asByteString(obj);
        if (vi1VarAsByteString != obj) {
            this.c.set(index, vi1VarAsByteString);
        }
        return vi1VarAsByteString;
    }

    @Override // defpackage.lq8
    public Object getRaw(int index) {
        return this.c.get(index);
    }

    @Override // defpackage.lq8
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.c);
    }

    @Override // defpackage.lq8
    public lq8 getUnmodifiableView() {
        return isModifiable() ? new k3h(this) : this;
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.f4, bx7.l
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // defpackage.lq8
    public void mergeFrom(lq8 other) {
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

    @Override // defpackage.f4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection c) {
        return super.removeAll(c);
    }

    @Override // defpackage.f4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection c) {
        return super.retainAll(c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.c.size();
    }

    private iq8(boolean isMutable) {
        super(isMutable);
        this.c = Collections.emptyList();
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends String> c) {
        a();
        if (c instanceof lq8) {
            c = ((lq8) c).getUnderlyingElements();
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
        if (obj instanceof vi1) {
            vi1 vi1Var = (vi1) obj;
            String stringUtf8 = vi1Var.toStringUtf8();
            if (vi1Var.isValidUtf8()) {
                this.c.set(index, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String stringUtf9 = bx7.toStringUtf8(bArr);
        if (bx7.isValidUtf8(bArr)) {
            this.c.set(index, stringUtf9);
        }
        return stringUtf9;
    }

    @Override // bx7.l
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public iq8 mutableCopyWithCapacity2(int capacity) {
        if (capacity < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(capacity);
        arrayList.addAll(this.c);
        return new iq8((ArrayList<Object>) arrayList);
    }

    @Override // defpackage.f4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object o) {
        return super.remove(o);
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public String set(int index, String s) {
        a();
        return asString(this.c.set(index, s));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object setAndReturn(int index, byte[] s) {
        a();
        return this.c.set(index, s);
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public void add(int index, String element) {
        a();
        this.c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public String remove(int index) {
        a();
        Object objRemove = this.c.remove(index);
        ((AbstractList) this).modCount++;
        return asString(objRemove);
    }

    public iq8(int initialCapacity) {
        this((ArrayList<Object>) new ArrayList(initialCapacity));
    }

    public iq8(lq8 from) {
        this.c = new ArrayList(from.size());
        addAll(from);
    }

    @Override // defpackage.lq8
    public void set(int index, vi1 s) {
        setAndReturn(index, s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int index, vi1 element) {
        a();
        this.c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.lq8
    public void set(int index, byte[] s) {
        setAndReturn(index, s);
    }

    public iq8(List<String> from) {
        this((ArrayList<Object>) new ArrayList(from));
    }

    private iq8(ArrayList<Object> list) {
        this.c = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int index, byte[] element) {
        a();
        this.c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @xn1
    public boolean add(String element) {
        a();
        this.c.add(element);
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // defpackage.lq8
    public void add(vi1 element) {
        a();
        this.c.add(element);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.lq8
    public void add(byte[] element) {
        a();
        this.c.add(element);
        ((AbstractList) this).modCount++;
    }
}
