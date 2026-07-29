package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class og8<K, V> implements mg8<K, V> {
    public final K a;
    public final V b;
    public mg8<K, V> c;
    public final mg8<K, V> d;

    public og8(K k, V v, mg8<K, V> mg8Var, mg8<K, V> mg8Var2) {
        this.a = k;
        this.b = v;
        this.c = mg8Var == null ? lg8.getInstance() : mg8Var;
        this.d = mg8Var2 == null ? lg8.getInstance() : mg8Var2;
    }

    private og8<K, V> colorFlip() {
        mg8<K, V> mg8Var = this.c;
        mg8<K, V> mg8VarCopy = mg8Var.copy(null, null, oppositeColor(mg8Var), null, null);
        mg8<K, V> mg8Var2 = this.d;
        return copy((Object) null, (Object) null, oppositeColor(this), (mg8) mg8VarCopy, (mg8) mg8Var2.copy(null, null, oppositeColor(mg8Var2), null, null));
    }

    private og8<K, V> fixUp() {
        og8<K, V> og8VarRotateLeft = (!this.d.isRed() || this.c.isRed()) ? this : rotateLeft();
        if (og8VarRotateLeft.c.isRed() && ((og8) og8VarRotateLeft.c).c.isRed()) {
            og8VarRotateLeft = og8VarRotateLeft.rotateRight();
        }
        return (og8VarRotateLeft.c.isRed() && og8VarRotateLeft.d.isRed()) ? og8VarRotateLeft.colorFlip() : og8VarRotateLeft;
    }

    private og8<K, V> moveRedLeft() {
        og8<K, V> og8VarColorFlip = colorFlip();
        return og8VarColorFlip.getRight().getLeft().isRed() ? og8VarColorFlip.a(null, null, null, ((og8) og8VarColorFlip.getRight()).rotateRight()).rotateLeft().colorFlip() : og8VarColorFlip;
    }

    private og8<K, V> moveRedRight() {
        og8<K, V> og8VarColorFlip = colorFlip();
        return og8VarColorFlip.getLeft().getLeft().isRed() ? og8VarColorFlip.rotateRight().colorFlip() : og8VarColorFlip;
    }

    private static mg8.a oppositeColor(mg8 mg8Var) {
        return mg8Var.isRed() ? mg8.a.BLACK : mg8.a.RED;
    }

    private mg8<K, V> removeMin() {
        if (this.c.isEmpty()) {
            return lg8.getInstance();
        }
        og8<K, V> og8VarMoveRedLeft = (getLeft().isRed() || getLeft().getLeft().isRed()) ? this : moveRedLeft();
        return og8VarMoveRedLeft.a(null, null, ((og8) og8VarMoveRedLeft.c).removeMin(), null).fixUp();
    }

    private og8<K, V> rotateLeft() {
        return (og8) this.d.copy(null, null, b(), copy((Object) null, (Object) null, mg8.a.RED, (mg8) null, (mg8) ((og8) this.d).c), null);
    }

    private og8<K, V> rotateRight() {
        return (og8) this.c.copy(null, null, b(), null, copy((Object) null, (Object) null, mg8.a.RED, (mg8) ((og8) this.c).d, (mg8) null));
    }

    public abstract og8<K, V> a(K k, V v, mg8<K, V> mg8Var, mg8<K, V> mg8Var2);

    public abstract mg8.a b();

    public void c(mg8<K, V> mg8Var) {
        this.c = mg8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mg8
    public /* bridge */ /* synthetic */ mg8 copy(Object obj, Object obj2, mg8.a aVar, mg8 mg8Var, mg8 mg8Var2) {
        return copy(obj, obj2, aVar, (mg8<Object, Object>) mg8Var, (mg8<Object, Object>) mg8Var2);
    }

    @Override // defpackage.mg8
    public K getKey() {
        return this.a;
    }

    @Override // defpackage.mg8
    public mg8<K, V> getLeft() {
        return this.c;
    }

    @Override // defpackage.mg8
    public mg8<K, V> getMax() {
        return this.d.isEmpty() ? this : this.d.getMax();
    }

    @Override // defpackage.mg8
    public mg8<K, V> getMin() {
        return this.c.isEmpty() ? this : this.c.getMin();
    }

    @Override // defpackage.mg8
    public mg8<K, V> getRight() {
        return this.d;
    }

    @Override // defpackage.mg8
    public V getValue() {
        return this.b;
    }

    @Override // defpackage.mg8
    public void inOrderTraversal(mg8.b<K, V> bVar) {
        this.c.inOrderTraversal(bVar);
        bVar.visitEntry(this.a, this.b);
        this.d.inOrderTraversal(bVar);
    }

    @Override // defpackage.mg8
    public mg8<K, V> insert(K k, V v, Comparator<K> comparator) {
        og8<K, V> og8VarA;
        int iCompare = comparator.compare(k, this.a);
        if (iCompare < 0) {
            og8VarA = a(null, null, this.c.insert(k, v, comparator), null);
        } else {
            og8VarA = iCompare == 0 ? a(k, v, null, null) : a(null, null, null, this.d.insert(k, v, comparator));
        }
        return og8VarA.fixUp();
    }

    @Override // defpackage.mg8
    public boolean isEmpty() {
        return false;
    }

    @Override // defpackage.mg8
    public mg8<K, V> remove(K k, Comparator<K> comparator) {
        og8<K, V> og8VarA;
        if (comparator.compare(k, this.a) < 0) {
            og8<K, V> og8VarMoveRedLeft = (this.c.isEmpty() || this.c.isRed() || ((og8) this.c).c.isRed()) ? this : moveRedLeft();
            og8VarA = og8VarMoveRedLeft.a(null, null, og8VarMoveRedLeft.c.remove(k, comparator), null);
        } else {
            og8<K, V> og8VarRotateRight = this.c.isRed() ? rotateRight() : this;
            if (!og8VarRotateRight.d.isEmpty() && !og8VarRotateRight.d.isRed() && !((og8) og8VarRotateRight.d).c.isRed()) {
                og8VarRotateRight = og8VarRotateRight.moveRedRight();
            }
            if (comparator.compare(k, og8VarRotateRight.a) == 0) {
                if (og8VarRotateRight.d.isEmpty()) {
                    return lg8.getInstance();
                }
                mg8<K, V> min = og8VarRotateRight.d.getMin();
                og8VarRotateRight = og8VarRotateRight.a(min.getKey(), min.getValue(), null, ((og8) og8VarRotateRight.d).removeMin());
            }
            og8VarA = og8VarRotateRight.a(null, null, null, og8VarRotateRight.d.remove(k, comparator));
        }
        return og8VarA.fixUp();
    }

    @Override // defpackage.mg8
    public boolean shortCircuitingInOrderTraversal(mg8.c<K, V> cVar) {
        if (this.c.shortCircuitingInOrderTraversal(cVar) && cVar.shouldContinue(this.a, this.b)) {
            return this.d.shortCircuitingInOrderTraversal(cVar);
        }
        return false;
    }

    @Override // defpackage.mg8
    public boolean shortCircuitingReverseOrderTraversal(mg8.c<K, V> cVar) {
        if (this.d.shortCircuitingReverseOrderTraversal(cVar) && cVar.shouldContinue(this.a, this.b)) {
            return this.c.shortCircuitingReverseOrderTraversal(cVar);
        }
        return false;
    }

    @Override // defpackage.mg8
    public og8<K, V> copy(K k, V v, mg8.a aVar, mg8<K, V> mg8Var, mg8<K, V> mg8Var2) {
        if (k == null) {
            k = this.a;
        }
        if (v == null) {
            v = this.b;
        }
        if (mg8Var == null) {
            mg8Var = this.c;
        }
        if (mg8Var2 == null) {
            mg8Var2 = this.d;
        }
        return aVar == mg8.a.RED ? new ng8(k, v, mg8Var, mg8Var2) : new kg8(k, v, mg8Var, mg8Var2);
    }
}
