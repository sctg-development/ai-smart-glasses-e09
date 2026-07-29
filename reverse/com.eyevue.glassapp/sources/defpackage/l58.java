package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class l58 implements ozf, ak5, v8f, g04 {
    public final Class<?> a;
    public final ivd b;
    public final m58 c;

    public l58(Class<?> cls) {
        this(cls, m58.getDefault());
    }

    private boolean isIgnored(j04 j04Var) {
        return j04Var.getAnnotation(te7.class) != null;
    }

    private j04 removeIgnored(j04 j04Var) {
        if (isIgnored(j04Var)) {
            return j04.m;
        }
        j04 j04VarChildlessCopy = j04Var.childlessCopy();
        Iterator<j04> it = j04Var.getChildren().iterator();
        while (it.hasNext()) {
            j04 j04VarRemoveIgnored = removeIgnored(it.next());
            if (!j04VarRemoveIgnored.isEmpty()) {
                j04VarChildlessCopy.addChild(j04VarRemoveIgnored);
            }
        }
        return j04VarChildlessCopy;
    }

    @Override // defpackage.ozf
    public int countTestCases() {
        return this.b.testCount();
    }

    @Override // defpackage.ak5
    public void filter(sj5 sj5Var) throws gxa {
        sj5Var.apply(this.b);
    }

    @Override // defpackage.g04
    public j04 getDescription() {
        return removeIgnored(this.b.getDescription());
    }

    public Class<?> getTestClass() {
        return this.a;
    }

    public List<ozf> getTests() {
        return this.c.asTestList(getDescription());
    }

    @Override // defpackage.ozf
    public void run(d0g d0gVar) {
        this.b.run(this.c.getNotifier(d0gVar, this));
    }

    @Override // defpackage.v8f
    public void sort(e9f e9fVar) {
        e9fVar.apply(this.b);
    }

    public String toString() {
        return this.a.getName();
    }

    public l58(Class<?> cls, m58 m58Var) {
        this.c = m58Var;
        this.a = cls;
        this.b = hld.classWithoutSuiteMethod(cls).getRunner();
    }
}
