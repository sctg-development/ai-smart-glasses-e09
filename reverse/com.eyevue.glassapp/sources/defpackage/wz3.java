package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nDepthSortedSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 2 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n*L\n1#1,191:1\n102#2:192\n102#2:193\n*S KotlinDebug\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n*L\n167#1:192\n179#1:193\n*E\n"})
public final class wz3 {
    public static final int c = 8;

    @dza
    public final vz3 a;

    @dza
    public final vz3 b;

    public wz3(boolean z) {
        this.a = new vz3(z);
        this.b = new vz3(z);
    }

    public final void add(@dza qj8 qj8Var, boolean z) {
        if (z) {
            this.a.add(qj8Var);
            this.b.add(qj8Var);
        } else {
            if (this.a.contains(qj8Var)) {
                return;
            }
            this.b.add(qj8Var);
        }
    }

    public final boolean contains(@dza qj8 qj8Var, boolean z) {
        boolean zContains = this.a.contains(qj8Var);
        if (z) {
            return zContains;
        }
        return zContains || this.b.contains(qj8Var);
    }

    public final boolean isEmpty() {
        return this.b.isEmpty() && this.a.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !isEmpty();
    }

    @dza
    public final qj8 pop() {
        return !this.a.isEmpty() ? this.a.pop() : this.b.pop();
    }

    public final void popEach(@dza wm6<? super qj8, ? super Boolean, u1h> wm6Var) {
        while (isNotEmpty()) {
            boolean zIsEmpty = this.a.isEmpty();
            wm6Var.invoke((!zIsEmpty ? this.a : this.b).pop(), Boolean.valueOf(!zIsEmpty));
        }
    }

    public final boolean remove(@dza qj8 qj8Var, boolean z) {
        return z ? this.a.remove(qj8Var) : this.b.remove(qj8Var);
    }

    public final boolean isEmpty(boolean z) {
        return (z ? this.a : this.b).isEmpty();
    }

    public final boolean contains(@dza qj8 qj8Var) {
        return this.a.contains(qj8Var) || this.b.contains(qj8Var);
    }

    public final boolean remove(@dza qj8 qj8Var) {
        return this.b.remove(qj8Var) || this.a.remove(qj8Var);
    }
}
