package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class mh9 {

    public static class a extends mh9 {
        @Override // defpackage.mh9
        @kya
        public List<jxa> reduce(@kya jxa jxaVar) {
            jxa firstChild = jxaVar.getFirstChild();
            if (firstChild == null) {
                return Collections.singletonList(jxaVar);
            }
            ArrayList arrayList = new ArrayList();
            while (firstChild != null) {
                if (!(firstChild instanceof ju8)) {
                    arrayList.add(firstChild);
                }
                jxa next = firstChild.getNext();
                firstChild.unlink();
                firstChild = next;
            }
            return arrayList;
        }
    }

    @kya
    public static mh9 directChildren() {
        return new a();
    }

    @kya
    public abstract List<jxa> reduce(@kya jxa jxaVar);
}
