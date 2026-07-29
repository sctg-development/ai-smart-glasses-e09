package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class m58 extends HashMap<j04, ozf> {
    public static final m58 a = new m58();
    private static final long serialVersionUID = 1;

    public class a extends qud {
        public final /* synthetic */ d0g a;

        public a(d0g d0gVar) {
            this.a = d0gVar;
        }

        @Override // defpackage.qud
        public void testFailure(he5 he5Var) throws Exception {
            this.a.addError(m58.this.asTest(he5Var.getDescription()), he5Var.getException());
        }

        @Override // defpackage.qud
        public void testFinished(j04 j04Var) throws Exception {
            this.a.endTest(m58.this.asTest(j04Var));
        }

        @Override // defpackage.qud
        public void testStarted(j04 j04Var) throws Exception {
            this.a.startTest(m58.this.asTest(j04Var));
        }
    }

    public static m58 getDefault() {
        return a;
    }

    public ozf a(j04 j04Var) {
        if (j04Var.isTest()) {
            return new n58(j04Var);
        }
        m0g m0gVar = new m0g(j04Var.getDisplayName());
        Iterator<j04> it = j04Var.getChildren().iterator();
        while (it.hasNext()) {
            m0gVar.addTest(asTest(it.next()));
        }
        return m0gVar;
    }

    public ozf asTest(j04 j04Var) {
        if (j04Var.isSuite()) {
            return a(j04Var);
        }
        if (!containsKey(j04Var)) {
            put(j04Var, a(j04Var));
        }
        return get(j04Var);
    }

    public List<ozf> asTestList(j04 j04Var) {
        if (j04Var.isTest()) {
            return Arrays.asList(asTest(j04Var));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<j04> it = j04Var.getChildren().iterator();
        while (it.hasNext()) {
            arrayList.add(asTest(it.next()));
        }
        return arrayList;
    }

    public rud getNotifier(d0g d0gVar, l58 l58Var) {
        rud rudVar = new rud();
        rudVar.addListener(new a(d0gVar));
        return rudVar;
    }
}
