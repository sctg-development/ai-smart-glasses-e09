package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/NodeParent\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,647:1\n1208#2:648\n1187#2,2:649\n460#3,11:651\n460#3,11:662\n460#3,11:673\n460#3,11:684\n460#3,11:695\n523#3:706\n48#3:707\n523#3:708\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/NodeParent\n*L\n189#1:648\n189#1:649,2\n198#1:651,11\n228#1:662,11\n247#1:673,11\n258#1:684,11\n272#1:695,11\n283#1:706\n296#1:707\n297#1:708\n*E\n"})
public class uxa {
    public static final int b = pqa.d;

    @dza
    public final pqa<kxa> a = new pqa<>(new kxa[16], 0);

    public boolean buildCache(@dza q89<okc> q89Var, @dza ri8 ri8Var, @dza ry7 ry7Var, boolean z) {
        pqa<kxa> pqaVar = this.a;
        int size = pqaVar.getSize();
        if (size <= 0) {
            return false;
        }
        kxa[] content = pqaVar.getContent();
        int i = 0;
        boolean z2 = false;
        do {
            z2 = content[i].buildCache(q89Var, ri8Var, ry7Var, z) || z2;
            i++;
        } while (i < size);
        return z2;
    }

    public void cleanUpHits(@dza ry7 ry7Var) {
        int size = this.a.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (this.a.getContent()[size].getPointerIds().isEmpty()) {
                this.a.removeAt(size);
            }
        }
    }

    public final void clear() {
        this.a.clear();
    }

    public void dispatchCancel() {
        pqa<kxa> pqaVar = this.a;
        int size = pqaVar.getSize();
        if (size > 0) {
            kxa[] content = pqaVar.getContent();
            int i = 0;
            do {
                content[i].dispatchCancel();
                i++;
            } while (i < size);
        }
    }

    public boolean dispatchFinalEventPass(@dza ry7 ry7Var) {
        pqa<kxa> pqaVar = this.a;
        int size = pqaVar.getSize();
        boolean z = false;
        if (size > 0) {
            kxa[] content = pqaVar.getContent();
            int i = 0;
            boolean z2 = false;
            do {
                z2 = content[i].dispatchFinalEventPass(ry7Var) || z2;
                i++;
            } while (i < size);
            z = z2;
        }
        cleanUpHits(ry7Var);
        return z;
    }

    public boolean dispatchMainEventPass(@dza q89<okc> q89Var, @dza ri8 ri8Var, @dza ry7 ry7Var, boolean z) {
        pqa<kxa> pqaVar = this.a;
        int size = pqaVar.getSize();
        if (size <= 0) {
            return false;
        }
        kxa[] content = pqaVar.getContent();
        int i = 0;
        boolean z2 = false;
        do {
            z2 = content[i].dispatchMainEventPass(q89Var, ri8Var, ry7Var, z) || z2;
            i++;
        } while (i < size);
        return z2;
    }

    @dza
    public final pqa<kxa> getChildren() {
        return this.a;
    }

    public final void removeDetachedPointerInputModifierNodes() {
        int i = 0;
        while (i < this.a.getSize()) {
            kxa kxaVar = this.a.getContent()[i];
            if (kxaVar.getModifierNode().isAttached()) {
                i++;
                kxaVar.removeDetachedPointerInputModifierNodes();
            } else {
                kxaVar.dispatchCancel();
                this.a.removeAt(i);
            }
        }
    }

    public void removeInvalidPointerIdsAndChanges(long j, @dza ppa<kxa> ppaVar) {
        pqa<kxa> pqaVar = this.a;
        int size = pqaVar.getSize();
        if (size > 0) {
            kxa[] content = pqaVar.getContent();
            int i = 0;
            do {
                content[i].removeInvalidPointerIdsAndChanges(j, ppaVar);
                i++;
            } while (i < size);
        }
    }
}
