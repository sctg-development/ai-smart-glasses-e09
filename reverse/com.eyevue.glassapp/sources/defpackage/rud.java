package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class rud {
    public final List<qud> a = new CopyOnWriteArrayList();
    public volatile boolean b = false;

    public class a extends h {
        public final /* synthetic */ j04 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j04 j04Var) throws Exception {
            super(rud.this);
            this.c = j04Var;
        }

        @Override // rud.h
        public void a(qud qudVar) throws Exception {
            qudVar.testRunStarted(this.c);
        }
    }

    public class b extends h {
        public final /* synthetic */ mpd c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(mpd mpdVar) throws Exception {
            super(rud.this);
            this.c = mpdVar;
        }

        @Override // rud.h
        public void a(qud qudVar) throws Exception {
            qudVar.testRunFinished(this.c);
        }
    }

    public class c extends h {
        public final /* synthetic */ j04 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(j04 j04Var) throws Exception {
            super(rud.this);
            this.c = j04Var;
        }

        @Override // rud.h
        public void a(qud qudVar) throws Exception {
            qudVar.testStarted(this.c);
        }
    }

    public class d extends h {
        public final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list, List list2) throws Exception {
            super(list);
            this.c = list2;
        }

        @Override // rud.h
        public void a(qud qudVar) throws Exception {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                qudVar.testFailure((he5) it.next());
            }
        }
    }

    public class e extends h {
        public final /* synthetic */ he5 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(he5 he5Var) {
            super(rud.this);
            this.c = he5Var;
        }

        @Override // rud.h
        public void a(qud qudVar) throws Exception {
            qudVar.testAssumptionFailure(this.c);
        }
    }

    public class f extends h {
        public final /* synthetic */ j04 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(j04 j04Var) throws Exception {
            super(rud.this);
            this.c = j04Var;
        }

        @Override // rud.h
        public void a(qud qudVar) throws Exception {
            qudVar.testIgnored(this.c);
        }
    }

    public class g extends h {
        public final /* synthetic */ j04 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(j04 j04Var) throws Exception {
            super(rud.this);
            this.c = j04Var;
        }

        @Override // rud.h
        public void a(qud qudVar) throws Exception {
            qudVar.testFinished(this.c);
        }
    }

    public abstract class h {
        public final List<qud> a;

        public h(rud rudVar) {
            this(rudVar.a);
        }

        public abstract void a(qud qudVar) throws Exception;

        public void b() {
            int size = this.a.size();
            ArrayList arrayList = new ArrayList(size);
            ArrayList arrayList2 = new ArrayList(size);
            for (qud qudVar : this.a) {
                try {
                    a(qudVar);
                    arrayList.add(qudVar);
                } catch (Exception e) {
                    arrayList2.add(new he5(j04.C, e));
                }
            }
            rud.this.fireTestFailures(arrayList, arrayList2);
        }

        public h(List<qud> list) {
            this.a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireTestFailures(List<qud> list, List<he5> list2) {
        if (list2.isEmpty()) {
            return;
        }
        new d(list, list2).b();
    }

    public void addFirstListener(qud qudVar) {
        if (qudVar == null) {
            throw new NullPointerException("Cannot add a null listener");
        }
        this.a.add(0, c(qudVar));
    }

    public void addListener(qud qudVar) {
        if (qudVar == null) {
            throw new NullPointerException("Cannot add a null listener");
        }
        this.a.add(c(qudVar));
    }

    public qud c(qud qudVar) {
        return qudVar.getClass().isAnnotationPresent(qud.a.class) ? qudVar : new jtf(qudVar, this);
    }

    public void fireTestAssumptionFailed(he5 he5Var) {
        new e(he5Var).b();
    }

    public void fireTestFailure(he5 he5Var) {
        fireTestFailures(this.a, Arrays.asList(he5Var));
    }

    public void fireTestFinished(j04 j04Var) {
        new g(j04Var).b();
    }

    public void fireTestIgnored(j04 j04Var) {
        new f(j04Var).b();
    }

    public void fireTestRunFinished(mpd mpdVar) {
        new b(mpdVar).b();
    }

    public void fireTestRunStarted(j04 j04Var) {
        new a(j04Var).b();
    }

    public void fireTestStarted(j04 j04Var) throws uhf {
        if (this.b) {
            throw new uhf();
        }
        new c(j04Var).b();
    }

    public void pleaseStop() {
        this.b = true;
    }

    public void removeListener(qud qudVar) {
        if (qudVar == null) {
            throw new NullPointerException("Cannot remove a null listener");
        }
        this.a.remove(c(qudVar));
    }
}
