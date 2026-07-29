package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1618:1\n305#1,6:1619\n331#1,6:1625\n305#1,6:1633\n305#1,6:1639\n305#1,6:1645\n305#1,6:1651\n305#1,6:1657\n318#1,6:1663\n331#1,6:1669\n345#1,6:1675\n75#1:1681\n75#1:1682\n318#1,6:1683\n318#1,6:1689\n318#1,6:1695\n345#1,6:1701\n75#1:1707\n331#1,6:1708\n75#1:1714\n331#1,6:1715\n345#1,6:1721\n345#1,6:1727\n318#1,6:1733\n305#1,6:1739\n80#1:1745\n1855#2,2:1631\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n101#1:1619,6\n115#1:1625,6\n168#1:1633,6\n186#1:1639,6\n209#1:1645,6\n227#1:1651,6\n244#1:1657,6\n260#1:1663,6\n277#1:1669,6\n293#1:1675,6\n358#1:1681\n369#1:1682\n399#1:1683,6\n405#1:1689,6\n421#1:1695,6\n435#1:1701,6\n461#1:1707\n472#1:1708,6\n483#1:1714\n492#1:1715,6\n509#1:1721,6\n515#1:1727,6\n545#1:1733,6\n576#1:1739,6\n592#1:1745\n157#1:1631,2\n*E\n"})
public abstract class i3b<E> {

    @dza
    @cb8
    public Object[] a;

    @cb8
    public int b;

    public static final class a extends ah8 implements gm6<E, CharSequence> {
        public final /* synthetic */ i3b<E> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i3b<E> i3bVar) {
            super(1);
            this.a = i3bVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final CharSequence invoke(E e) {
            return e == this.a ? "(this)" : String.valueOf(e);
        }
    }

    public /* synthetic */ i3b(int i, oo3 oo3Var) {
        this(i);
    }

    @o1d
    public static /* synthetic */ void getContent$annotations() {
    }

    @o1d
    public static /* synthetic */ void get_size$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String joinToString$default(i3b i3bVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, gm6 gm6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            gm6Var = null;
        }
        return i3bVar.joinToString(charSequence, charSequence5, charSequence6, i3, charSequence7, gm6Var);
    }

    public final boolean any() {
        return isNotEmpty();
    }

    @dza
    public abstract List<E> asList();

    public final boolean contains(E e) {
        return indexOf(e) >= 0;
    }

    public final boolean containsAll(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        for (E e : eArr) {
            if (!contains(e)) {
                return false;
            }
        }
        return true;
    }

    public final int count() {
        return this.b;
    }

    public final E elementAt(@nu7(from = 0) int i) {
        if (i >= 0 && i < this.b) {
            return (E) this.a[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this.b - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final E elementAtOrElse(@nu7(from = 0) int i, @dza gm6<? super Integer, ? extends E> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= this.b) ? gm6Var.invoke(Integer.valueOf(i)) : (E) this.a[i];
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof i3b) {
            i3b i3bVar = (i3b) obj;
            int i = i3bVar.b;
            int i2 = this.b;
            if (i == i2) {
                Object[] objArr = this.a;
                Object[] objArr2 = i3bVar.a;
                lu7 lu7VarUntil = y6d.until(0, i2);
                int first = lu7VarUntil.getFirst();
                int last = lu7VarUntil.getLast();
                if (first > last) {
                    return true;
                }
                while (t08.areEqual(objArr[first], objArr2[first])) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return (E) this.a[0];
    }

    @k1b
    public final E firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    public final <R> R fold(R r, @dza wm6<? super R, ? super E, ? extends R> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "operation");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            r = wm6Var.invoke(r, objArr[i2]);
        }
        return r;
    }

    public final <R> R foldIndexed(R r, @dza an6<? super Integer, ? super R, ? super E, ? extends R> an6Var) {
        t08.checkNotNullParameter(an6Var, "operation");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            r = an6Var.invoke(Integer.valueOf(i2), r, objArr[i2]);
        }
        return r;
    }

    public final <R> R foldRight(R r, @dza wm6<? super E, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "operation");
        Object[] objArr = this.a;
        int i = this.b;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = wm6Var.invoke(objArr[i], r);
        }
    }

    public final <R> R foldRightIndexed(R r, @dza an6<? super Integer, ? super E, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(an6Var, "operation");
        Object[] objArr = this.a;
        int i = this.b;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = an6Var.invoke(Integer.valueOf(i), objArr[i], r);
        }
    }

    public final void forEach(@dza gm6<? super E, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            gm6Var.invoke(objArr[i2]);
        }
    }

    public final void forEachIndexed(@dza wm6<? super Integer, ? super E, u1h> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            wm6Var.invoke(Integer.valueOf(i2), objArr[i2]);
        }
    }

    public final void forEachReversed(@dza gm6<? super E, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        Object[] objArr = this.a;
        int i = this.b;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                gm6Var.invoke(objArr[i]);
            }
        }
    }

    public final void forEachReversedIndexed(@dza wm6<? super Integer, ? super E, u1h> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        Object[] objArr = this.a;
        int i = this.b;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                wm6Var.invoke(Integer.valueOf(i), objArr[i]);
            }
        }
    }

    public final E get(@nu7(from = 0) int i) {
        if (i >= 0 && i < this.b) {
            return (E) this.a[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this.b - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @dza
    public final lu7 getIndices() {
        return y6d.until(0, this.b);
    }

    @nu7(from = -1)
    public final int getLastIndex() {
        return this.b - 1;
    }

    @nu7(from = 0)
    public final int getSize() {
        return this.b;
    }

    public int hashCode() {
        Object[] objArr = this.a;
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final int indexOf(E e) {
        int i = 0;
        if (e == null) {
            Object[] objArr = this.a;
            int i2 = this.b;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        Object[] objArr2 = this.a;
        int i3 = this.b;
        while (i < i3) {
            if (e.equals(objArr2[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int indexOfFirst(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (gm6Var.invoke(objArr[i2]).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public final int indexOfLast(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!gm6Var.invoke(objArr[i]).booleanValue());
        return i;
    }

    public final boolean isEmpty() {
        return this.b == 0;
    }

    public final boolean isNotEmpty() {
        return this.b != 0;
    }

    @gb8
    @dza
    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, null, 63, null);
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return (E) this.a[this.b - 1];
    }

    public final int lastIndexOf(E e) {
        if (e == null) {
            Object[] objArr = this.a;
            for (int i = this.b - 1; -1 < i; i--) {
                if (objArr[i] == null) {
                    return i;
                }
            }
        } else {
            Object[] objArr2 = this.a;
            for (int i2 = this.b - 1; -1 < i2; i2--) {
                if (e.equals(objArr2[i2])) {
                    return i2;
                }
            }
        }
        return -1;
    }

    @k1b
    public final E lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.a[this.b - 1];
    }

    public final boolean none() {
        return isEmpty();
    }

    public final boolean reversedAny(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        for (int i = this.b - 1; -1 < i; i--) {
            if (gm6Var.invoke(objArr[i]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, new a(this), 25, null);
    }

    private i3b(int i) {
        this.a = i == 0 ? j3b.a : new Object[i];
    }

    public final boolean any(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (gm6Var.invoke(objArr[i2]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final int count(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (gm6Var.invoke(objArr[i3]).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    @k1b
    public final E firstOrNull(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            ?? r3 = (Object) objArr[i2];
            if (gm6Var.invoke(r3).booleanValue()) {
                return r3;
            }
        }
        return null;
    }

    @gb8
    @dza
    public final String joinToString(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "separator");
        return joinToString$default(this, charSequence, null, null, 0, null, null, 62, null);
    }

    public final boolean containsAll(@dza List<? extends E> list) {
        t08.checkNotNullParameter(list, "elements");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!contains(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    @gb8
    @dza
    public final String joinToString(@dza CharSequence charSequence, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        return joinToString$default(this, charSequence, charSequence2, null, 0, null, null, 60, null);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    @k1b
    public final E lastOrNull(@dza gm6<? super E, Boolean> gm6Var) {
        ?? r2;
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        do {
            i--;
            if (-1 >= i) {
                return null;
            }
            r2 = (Object) objArr[i];
        } while (!gm6Var.invoke(r2).booleanValue());
        return r2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    public final E first(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            ?? r3 = (Object) objArr[i2];
            if (gm6Var.invoke(r3).booleanValue()) {
                return r3;
            }
        }
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    @gb8
    @dza
    public final String joinToString(@dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3) {
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        return joinToString$default(this, charSequence, charSequence2, charSequence3, 0, null, null, 56, null);
    }

    public final boolean containsAll(@dza Iterable<? extends E> iterable) {
        t08.checkNotNullParameter(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @gb8
    @dza
    public final String joinToString(@dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i) {
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        return joinToString$default(this, charSequence, charSequence2, charSequence3, i, null, null, 48, null);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    public final E last(@dza gm6<? super E, Boolean> gm6Var) {
        ?? r2;
        t08.checkNotNullParameter(gm6Var, "predicate");
        Object[] objArr = this.a;
        int i = this.b;
        do {
            i--;
            if (-1 < i) {
                r2 = (Object) objArr[i];
            } else {
                throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
            }
        } while (!gm6Var.invoke(r2).booleanValue());
        return r2;
    }

    @gb8
    @dza
    public final String joinToString(@dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i, @dza CharSequence charSequence4) {
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return joinToString$default(this, charSequence, charSequence2, charSequence3, i, charSequence4, null, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean containsAll(@dza i3b<E> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "elements");
        Object[] objArr = i3bVar.a;
        int i = i3bVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (!contains(objArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @gb8
    @dza
    public final String joinToString(@dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i, @dza CharSequence charSequence4, @k1b gm6<? super E, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr = this.a;
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            if (i3 == i) {
                sb.append(charSequence4);
                String string = sb.toString();
                t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append(charSequence);
            }
            if (gm6Var == null) {
                sb.append(obj);
            } else {
                sb.append(gm6Var.invoke(obj));
            }
        }
        sb.append(charSequence3);
        String string2 = sb.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
}
