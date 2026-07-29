package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class fud {
    public static final fud d;
    public static final fud e;
    public static final fud f;
    public static final fud g;
    public final Class<? extends Annotation> a;
    public final boolean b;
    public final List<k> c;

    public static class b {
        public final Class<? extends Annotation> a;
        public boolean b;
        public final List<k> c;

        public fud d() {
            return new fud(this);
        }

        public b e() {
            this.b = true;
            return this;
        }

        public b f(k kVar) {
            this.c.add(kVar);
            return this;
        }

        private b(Class<? extends Annotation> cls) {
            this.a = cls;
            this.b = false;
            this.c = new ArrayList();
        }
    }

    public static final class c implements k {
        private c() {
        }

        private boolean isDeclaringClassPublic(dk6<?> dk6Var) {
            return Modifier.isPublic(dk6Var.getDeclaringClass().getModifiers());
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            if (isDeclaringClassPublic(dk6Var)) {
                return;
            }
            list.add(new dah(dk6Var, cls, "must be declared in a public class."));
        }
    }

    public static final class d implements k {
        private d() {
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            if (fud.isRuleType(dk6Var)) {
                return;
            }
            list.add(new dah(dk6Var, cls, "must implement MethodRule or TestRule."));
        }
    }

    public static final class e implements k {
        private e() {
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            if (fud.isTestRule(dk6Var)) {
                return;
            }
            list.add(new dah(dk6Var, cls, "must implement TestRule."));
        }
    }

    public static final class f implements k {
        private f() {
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            boolean zIsMethodRule = fud.isMethodRule(dk6Var);
            boolean z = dk6Var.getAnnotation(zy1.class) != null;
            if (dk6Var.isStatic()) {
                if (zIsMethodRule || !z) {
                    list.add(new dah(dk6Var, cls, fud.isMethodRule(dk6Var) ? "must not be static." : "must not be static or it must be annotated with @ClassRule."));
                }
            }
        }
    }

    public static final class g implements k {
        private g() {
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            if (dk6Var.isPublic()) {
                return;
            }
            list.add(new dah(dk6Var, cls, "must be public."));
        }
    }

    public static final class h implements k {
        private h() {
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            if (dk6Var.isStatic()) {
                return;
            }
            list.add(new dah(dk6Var, cls, "must be static."));
        }
    }

    public static final class i implements k {
        private i() {
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            if (fud.isRuleType(dk6Var)) {
                return;
            }
            list.add(new dah(dk6Var, cls, "must return an implementation of MethodRule or TestRule."));
        }
    }

    public static final class j implements k {
        private j() {
        }

        @Override // fud.k
        public void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list) {
            if (fud.isTestRule(dk6Var)) {
                return;
            }
            list.add(new dah(dk6Var, cls, "must return an implementation of TestRule."));
        }
    }

    public interface k {
        void validate(dk6<?> dk6Var, Class<? extends Annotation> cls, List<Throwable> list);
    }

    static {
        d = classRuleValidatorBuilder().f(new c()).f(new h()).f(new g()).f(new e()).d();
        e = testRuleValidatorBuilder().f(new f()).f(new g()).f(new d()).d();
        f = classRuleValidatorBuilder().e().f(new c()).f(new h()).f(new g()).f(new j()).d();
        g = testRuleValidatorBuilder().e().f(new f()).f(new g()).f(new i()).d();
    }

    public fud(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
    }

    private static b classRuleValidatorBuilder() {
        return new b(zy1.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMethodRule(dk6<?> dk6Var) {
        return mea.class.isAssignableFrom(dk6Var.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isRuleType(dk6<?> dk6Var) {
        return isMethodRule(dk6Var) || isTestRule(dk6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTestRule(dk6<?> dk6Var) {
        return e0g.class.isAssignableFrom(dk6Var.getType());
    }

    private static b testRuleValidatorBuilder() {
        return new b(dud.class);
    }

    private void validateMember(dk6<?> dk6Var, List<Throwable> list) {
        Iterator<k> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().validate(dk6Var, this.a, list);
        }
    }

    public void validate(qzf qzfVar, List<Throwable> list) {
        Iterator it = (this.b ? qzfVar.getAnnotatedMethods(this.a) : qzfVar.getAnnotatedFields(this.a)).iterator();
        while (it.hasNext()) {
            validateMember((dk6) it.next(), list);
        }
    }
}
