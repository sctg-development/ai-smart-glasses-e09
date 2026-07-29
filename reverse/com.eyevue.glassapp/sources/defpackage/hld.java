package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class hld {

    public static class a extends hld {
        public final /* synthetic */ ivd a;

        public a(ivd ivdVar) {
            this.a = ivdVar;
        }

        @Override // defpackage.hld
        public ivd getRunner() {
            return this.a;
        }
    }

    public static hld aClass(Class<?> cls) {
        return new xy1(cls);
    }

    public static hld classWithoutSuiteMethod(Class<?> cls) {
        return new xy1(cls, false);
    }

    public static hld classes(bp2 bp2Var, Class<?>... clsArr) {
        try {
            return runner(bp2Var.getSuite(new ym(true), clsArr));
        } catch (wo7 unused) {
            throw new RuntimeException("Bug in saff's brain: Suite constructor, called as above, should always complete");
        }
    }

    public static hld errorReport(Class<?> cls, Throwable th) {
        return runner(new bx4(cls, th));
    }

    public static hld method(Class<?> cls, String str) {
        return aClass(cls).filterWith(j04.createTestDescription(cls, str));
    }

    public static hld runner(ivd ivdVar) {
        return new a(ivdVar);
    }

    public hld filterWith(sj5 sj5Var) {
        return new zj5(this, sj5Var);
    }

    public abstract ivd getRunner();

    public hld sortWith(Comparator<j04> comparator) {
        return new h9f(this, comparator);
    }

    public hld filterWith(j04 j04Var) {
        return filterWith(sj5.matchMethodDescription(j04Var));
    }

    public static hld classes(Class<?>... clsArr) {
        return classes(p58.a(), clsArr);
    }
}
