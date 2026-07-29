package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class sj5 {
    public static final sj5 a = new c();

    public static class a extends sj5 {
        public final /* synthetic */ j04 b;

        public a(j04 j04Var) {
            this.b = j04Var;
        }

        @Override // defpackage.sj5
        public String describe() {
            return String.format("Method %s", this.b.getDisplayName());
        }

        @Override // defpackage.sj5
        public boolean shouldRun(j04 j04Var) {
            if (j04Var.isTest()) {
                return this.b.equals(j04Var);
            }
            Iterator<j04> it = j04Var.getChildren().iterator();
            while (it.hasNext()) {
                if (shouldRun(it.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    public class b extends sj5 {
        public final /* synthetic */ sj5 b;
        public final /* synthetic */ sj5 c;

        public b(sj5 sj5Var, sj5 sj5Var2) {
            this.b = sj5Var;
            this.c = sj5Var2;
        }

        @Override // defpackage.sj5
        public String describe() {
            return this.b.describe() + " and " + this.c.describe();
        }

        @Override // defpackage.sj5
        public boolean shouldRun(j04 j04Var) {
            return this.b.shouldRun(j04Var) && this.c.shouldRun(j04Var);
        }
    }

    public static class c extends sj5 {
        @Override // defpackage.sj5
        public void apply(Object obj) throws gxa {
        }

        @Override // defpackage.sj5
        public String describe() {
            return "all tests";
        }

        @Override // defpackage.sj5
        public sj5 intersect(sj5 sj5Var) {
            return sj5Var;
        }

        @Override // defpackage.sj5
        public boolean shouldRun(j04 j04Var) {
            return true;
        }
    }

    public static sj5 matchMethodDescription(j04 j04Var) {
        return new a(j04Var);
    }

    public void apply(Object obj) throws gxa {
        if (obj instanceof ak5) {
            ((ak5) obj).filter(this);
        }
    }

    public abstract String describe();

    public sj5 intersect(sj5 sj5Var) {
        return (sj5Var == this || sj5Var == a) ? this : new b(this, sj5Var);
    }

    public abstract boolean shouldRun(j04 j04Var);
}
