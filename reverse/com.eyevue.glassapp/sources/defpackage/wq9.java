package defpackage;

import java.io.File;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class wq9 {
    public static final String b = "malformed JUnit 3 test class: ";
    public final xq9 a;

    public class a extends hld {
        public final /* synthetic */ List a;

        /* JADX INFO: renamed from: wq9$a$a, reason: collision with other inner class name */
        public class C0762a extends iqf {
            public C0762a(Class cls, List list) throws wo7 {
                super((Class<?>) cls, (List<ivd>) list);
            }
        }

        public a(List list) {
            this.a = list;
        }

        @Override // defpackage.hld
        public ivd getRunner() {
            try {
                return new C0762a(null, this.a);
            } catch (wo7 e) {
                return new bx4(null, e);
            }
        }
    }

    private wq9(File file) {
        this.a = xq9.forFolder(file);
    }

    private ivd buildRunner(j04 j04Var) {
        if (j04Var.toString().equals("TestSuite with 0 tests")) {
            return iqf.emptySuite();
        }
        if (j04Var.toString().startsWith(b)) {
            return new g58(new m0g(getMalformedTestClass(j04Var)));
        }
        Class<?> testClass = j04Var.getTestClass();
        if (testClass != null) {
            String methodName = j04Var.getMethodName();
            return methodName == null ? hld.aClass(testClass).getRunner() : hld.method(testClass, methodName).getRunner();
        }
        throw new RuntimeException("Can't build a runner from description [" + j04Var + "]");
    }

    private hld constructLeafRequest(List<j04> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<j04> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(buildRunner(it.next()));
        }
        return new a(arrayList);
    }

    private List<j04> findLeaves(hld hldVar) {
        ArrayList arrayList = new ArrayList();
        findLeaves(null, hldVar.getRunner().getDescription(), arrayList);
        return arrayList;
    }

    @Deprecated
    public static wq9 forFolder(String str) {
        return storedLocally(new File(str));
    }

    private Class<?> getMalformedTestClass(j04 j04Var) {
        try {
            return Class.forName(j04Var.toString().replace(b, ""));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static wq9 storedLocally(File file) {
        return new wq9(file);
    }

    public mpd run(Class<?> cls) {
        return run(hld.aClass(cls));
    }

    public hld sortRequest(hld hldVar) {
        if (hldVar instanceof h9f) {
            return hldVar;
        }
        List<j04> listFindLeaves = findLeaves(hldVar);
        Collections.sort(listFindLeaves, this.a.testComparator());
        return constructLeafRequest(listFindLeaves);
    }

    public List<j04> sortedLeavesForTest(hld hldVar) {
        return findLeaves(sortRequest(hldVar));
    }

    public mpd run(hld hldVar) {
        return run(hldVar, new p58());
    }

    private void findLeaves(j04 j04Var, j04 j04Var2, List<j04> list) {
        if (j04Var2.getChildren().isEmpty()) {
            if (j04Var2.toString().equals("warning(junit.framework.TestSuite$1)")) {
                list.add(j04.createSuiteDescription(b + j04Var, new Annotation[0]));
                return;
            }
            list.add(j04Var2);
            return;
        }
        Iterator<j04> it = j04Var2.getChildren().iterator();
        while (it.hasNext()) {
            findLeaves(j04Var2, it.next(), list);
        }
    }

    public mpd run(hld hldVar, p58 p58Var) {
        p58Var.addListener(this.a.listener());
        return p58Var.run(sortRequest(hldVar).getRunner());
    }
}
