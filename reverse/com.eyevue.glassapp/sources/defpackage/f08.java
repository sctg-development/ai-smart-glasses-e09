package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntervalTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n1#1,408:1\n171#1,16:409\n171#1,16:425\n171#1,16:441\n*S KotlinDebug\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n121#1:409,16\n148#1:425,16\n160#1:441,16\n*E\n"})
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class f08<T> {

    @dza
    public final f08<T>.a a;

    @dza
    public f08<T>.a b;

    @dza
    public final ArrayList<f08<T>.a> c;

    public final class a extends c08<T> {

        @dza
        public b d;
        public float e;
        public float f;

        @dza
        public f08<T>.a g;

        @dza
        public f08<T>.a h;

        @dza
        public f08<T>.a i;

        public a(float f, @k1b float f2, @dza T t, b bVar) {
            super(f, f2, t);
            this.d = bVar;
            this.e = f;
            this.f = f2;
            this.g = f08.this.a;
            this.h = f08.this.a;
            this.i = f08.this.a;
        }

        @dza
        public final b getColor() {
            return this.d;
        }

        @dza
        public final f08<T>.a getLeft() {
            return this.g;
        }

        public final float getMax() {
            return this.f;
        }

        public final float getMin() {
            return this.e;
        }

        @dza
        public final f08<T>.a getParent() {
            return this.i;
        }

        @dza
        public final f08<T>.a getRight() {
            return this.h;
        }

        @dza
        public final f08<T>.a lowestNode() {
            a aVar = this;
            while (aVar.g != f08.this.a) {
                aVar = aVar.g;
            }
            return aVar;
        }

        @dza
        public final f08<T>.a next() {
            if (this.h != f08.this.a) {
                return this.h.lowestNode();
            }
            f08<T>.a aVar = this.i;
            a aVar2 = this;
            while (aVar != f08.this.a && aVar2 == aVar.h) {
                aVar2 = aVar;
                aVar = aVar.i;
            }
            return aVar;
        }

        public final void setColor(@dza b bVar) {
            this.d = bVar;
        }

        public final void setLeft(@dza f08<T>.a aVar) {
            this.g = aVar;
        }

        public final void setMax(float f) {
            this.f = f;
        }

        public final void setMin(float f) {
            this.e = f;
        }

        public final void setParent(@dza f08<T>.a aVar) {
            this.i = aVar;
        }

        public final void setRight(@dza f08<T>.a aVar) {
            this.h = aVar;
        }
    }

    public enum b {
        Red,
        Black
    }

    public static final class c implements Iterator<c08<T>>, cc8 {

        @dza
        public f08<T>.a a;
        public final /* synthetic */ f08<T> b;

        public c(f08<T> f08Var) {
            this.b = f08Var;
            this.a = f08Var.b.lowestNode();
        }

        @dza
        public final f08<T>.a getNext() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a != this.b.a;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNext(@dza f08<T>.a aVar) {
            this.a = aVar;
        }

        @Override // java.util.Iterator
        @dza
        public c08<T> next() {
            f08<T>.a aVar = this.a;
            this.a = aVar.next();
            return aVar;
        }
    }

    public f08() {
        f08<T>.a aVar = new a(Float.MAX_VALUE, Float.MIN_VALUE, null, b.Black);
        this.a = aVar;
        this.b = aVar;
        this.c = new ArrayList<>();
    }

    public static /* synthetic */ c08 findFirstOverlap$default(f08 f08Var, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = f;
        }
        return f08Var.findFirstOverlap(f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List findOverlaps$default(f08 f08Var, l32 l32Var, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new ArrayList();
        }
        return f08Var.findOverlaps(l32Var, list);
    }

    public static /* synthetic */ void forEach$ui_graphics_release$default(f08 f08Var, float f, float f2, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = f;
        }
        if (f08Var.b != f08Var.a) {
            ArrayList arrayList = f08Var.c;
            arrayList.add(f08Var.b);
            while (arrayList.size() > 0) {
                a aVar = (a) y82.removeLast(arrayList);
                if (aVar.overlaps(f, f2)) {
                    gm6Var.invoke(aVar);
                }
                if (aVar.getLeft() != f08Var.a && aVar.getLeft().getMax() >= f) {
                    arrayList.add(aVar.getLeft());
                }
                if (aVar.getRight() != f08Var.a && aVar.getRight().getMin() <= f2) {
                    arrayList.add(aVar.getRight());
                }
            }
            arrayList.clear();
        }
    }

    private final void rebalance(f08<T>.a aVar) {
        while (aVar != this.b) {
            b color = aVar.getParent().getColor();
            b bVar = b.Red;
            if (color != bVar) {
                break;
            }
            f08<T>.a parent = aVar.getParent().getParent();
            if (aVar.getParent() == parent.getLeft()) {
                f08<T>.a right = parent.getRight();
                if (right.getColor() == bVar) {
                    b bVar2 = b.Black;
                    right.setColor(bVar2);
                    aVar.getParent().setColor(bVar2);
                    parent.setColor(bVar);
                    aVar = parent;
                } else {
                    if (aVar == aVar.getParent().getRight()) {
                        aVar = aVar.getParent();
                        rotateLeft(aVar);
                    }
                    aVar.getParent().setColor(b.Black);
                    parent.setColor(bVar);
                    rotateRight(parent);
                }
            } else {
                f08<T>.a left = parent.getLeft();
                if (left.getColor() == bVar) {
                    b bVar3 = b.Black;
                    left.setColor(bVar3);
                    aVar.getParent().setColor(bVar3);
                    parent.setColor(bVar);
                    aVar = parent;
                } else {
                    if (aVar == aVar.getParent().getLeft()) {
                        aVar = aVar.getParent();
                        rotateRight(aVar);
                    }
                    aVar.getParent().setColor(b.Black);
                    parent.setColor(bVar);
                    rotateLeft(parent);
                }
            }
        }
        this.b.setColor(b.Black);
    }

    private final void rotateLeft(f08<T>.a aVar) {
        f08<T>.a right = aVar.getRight();
        aVar.setRight(right.getLeft());
        if (right.getLeft() != this.a) {
            right.getLeft().setParent(aVar);
        }
        right.setParent(aVar.getParent());
        if (aVar.getParent() == this.a) {
            this.b = right;
        } else if (aVar.getParent().getLeft() == aVar) {
            aVar.getParent().setLeft(right);
        } else {
            aVar.getParent().setRight(right);
        }
        right.setLeft(aVar);
        aVar.setParent(right);
        updateNodeData(aVar);
    }

    private final void rotateRight(f08<T>.a aVar) {
        f08<T>.a left = aVar.getLeft();
        aVar.setLeft(left.getRight());
        if (left.getRight() != this.a) {
            left.getRight().setParent(aVar);
        }
        left.setParent(aVar.getParent());
        if (aVar.getParent() == this.a) {
            this.b = left;
        } else if (aVar.getParent().getRight() == aVar) {
            aVar.getParent().setRight(left);
        } else {
            aVar.getParent().setLeft(left);
        }
        left.setRight(aVar);
        aVar.setParent(left);
        updateNodeData(aVar);
    }

    private final void updateNodeData(f08<T>.a aVar) {
        while (aVar != this.a) {
            aVar.setMin(Math.min(aVar.getStart(), Math.min(aVar.getLeft().getMin(), aVar.getRight().getMin())));
            aVar.setMax(Math.max(aVar.getEnd(), Math.max(aVar.getLeft().getMax(), aVar.getRight().getMax())));
            aVar = aVar.getParent();
        }
    }

    public final void addInterval(float f, float f2, @k1b T t) {
        f08<T>.a aVar = new a(f, f2, t, b.Red);
        f08<T>.a aVar2 = this.a;
        for (f08<T>.a left = this.b; left != this.a; left = aVar.getStart() <= left.getStart() ? left.getLeft() : left.getRight()) {
            aVar2 = left;
        }
        aVar.setParent(aVar2);
        if (aVar2 == this.a) {
            this.b = aVar;
        } else if (aVar.getStart() <= aVar2.getStart()) {
            aVar2.setLeft(aVar);
        } else {
            aVar2.setRight(aVar);
        }
        updateNodeData(aVar);
        rebalance(aVar);
    }

    public final void clear() {
        this.b = this.a;
    }

    public final boolean contains(float f) {
        return findFirstOverlap(f, f) != g08.getEmptyInterval();
    }

    @dza
    public final c08<T> findFirstOverlap(@dza l32<Float> l32Var) {
        return findFirstOverlap(l32Var.getStart().floatValue(), l32Var.getEndInclusive().floatValue());
    }

    @dza
    public final List<c08<T>> findOverlaps(@dza l32<Float> l32Var, @dza List<c08<T>> list) {
        return findOverlaps(l32Var.getStart().floatValue(), l32Var.getEndInclusive().floatValue(), list);
    }

    public final void forEach$ui_graphics_release(@dza l32<Float> l32Var, @dza gm6<? super c08<T>, u1h> gm6Var) {
        float fFloatValue = l32Var.getStart().floatValue();
        float fFloatValue2 = l32Var.getEndInclusive().floatValue();
        if (this.b != this.a) {
            ArrayList arrayList = this.c;
            arrayList.add(this.b);
            while (arrayList.size() > 0) {
                a aVar = (a) y82.removeLast(arrayList);
                if (aVar.overlaps(fFloatValue, fFloatValue2)) {
                    gm6Var.invoke(aVar);
                }
                if (aVar.getLeft() != this.a && aVar.getLeft().getMax() >= fFloatValue) {
                    arrayList.add(aVar.getLeft());
                }
                if (aVar.getRight() != this.a && aVar.getRight().getMin() <= fFloatValue2) {
                    arrayList.add(aVar.getRight());
                }
            }
            arrayList.clear();
        }
    }

    @dza
    public final Iterator<c08<T>> iterator() {
        return new c(this);
    }

    public final void plusAssign(@dza c08<T> c08Var) {
        addInterval(c08Var.getStart(), c08Var.getEnd(), c08Var.getData());
    }

    public final boolean contains(@dza l32<Float> l32Var) {
        return findFirstOverlap(l32Var.getStart().floatValue(), l32Var.getEndInclusive().floatValue()) != g08.getEmptyInterval();
    }

    @dza
    public final c08<T> findFirstOverlap(float f, float f2) {
        if (this.b != this.a && this.b != this.a) {
            ArrayList arrayList = this.c;
            arrayList.add(this.b);
            while (arrayList.size() > 0) {
                a aVar = (a) y82.removeLast(arrayList);
                if (aVar.overlaps(f, f2)) {
                    return aVar;
                }
                if (aVar.getLeft() != this.a && aVar.getLeft().getMax() >= f) {
                    arrayList.add(aVar.getLeft());
                }
                if (aVar.getRight() != this.a && aVar.getRight().getMin() <= f2) {
                    arrayList.add(aVar.getRight());
                }
            }
            arrayList.clear();
        }
        c08<T> c08Var = (c08<T>) g08.getEmptyInterval();
        t08.checkNotNull(c08Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.Interval<T of androidx.compose.ui.graphics.IntervalTree>");
        return c08Var;
    }

    @dza
    public final List<c08<T>> findOverlaps(float f, float f2, @dza List<c08<T>> list) {
        if (this.b != this.a) {
            ArrayList arrayList = this.c;
            arrayList.add(this.b);
            while (arrayList.size() > 0) {
                a aVar = (a) y82.removeLast(arrayList);
                if (aVar.overlaps(f, f2)) {
                    list.add(aVar);
                }
                if (aVar.getLeft() != this.a && aVar.getLeft().getMax() >= f) {
                    arrayList.add(aVar.getLeft());
                }
                if (aVar.getRight() != this.a && aVar.getRight().getMin() <= f2) {
                    arrayList.add(aVar.getRight());
                }
            }
            arrayList.clear();
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List findOverlaps$default(f08 f08Var, float f, float f2, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = f;
        }
        if ((i & 4) != 0) {
            list = new ArrayList();
        }
        return f08Var.findOverlaps(f, f2, list);
    }

    public final void forEach$ui_graphics_release(float f, float f2, @dza gm6<? super c08<T>, u1h> gm6Var) {
        if (this.b != this.a) {
            ArrayList arrayList = this.c;
            arrayList.add(this.b);
            while (arrayList.size() > 0) {
                a aVar = (a) y82.removeLast(arrayList);
                if (aVar.overlaps(f, f2)) {
                    gm6Var.invoke(aVar);
                }
                if (aVar.getLeft() != this.a && aVar.getLeft().getMax() >= f) {
                    arrayList.add(aVar.getLeft());
                }
                if (aVar.getRight() != this.a && aVar.getRight().getMin() <= f2) {
                    arrayList.add(aVar.getRight());
                }
            }
            arrayList.clear();
        }
    }
}
