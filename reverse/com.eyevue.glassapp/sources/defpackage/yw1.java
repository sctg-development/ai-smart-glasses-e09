package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class yw1 extends ds1 {
    public final List<ds1> a;

    private yw1(List<ds1> list) {
        this.a = list;
    }

    public static ds1 create(ds1... ds1VarArr) {
        if (ds1VarArr.length == 0) {
            throw new IllegalArgumentException("At least one credential is required");
        }
        for (ds1 ds1Var : ds1VarArr) {
            ds1Var.getClass();
        }
        return new yw1(Collections.unmodifiableList(new ArrayList(Arrays.asList(ds1VarArr))));
    }

    public List<ds1> getCredentialsList() {
        return this.a;
    }

    @Override // defpackage.ds1
    public ds1 withoutBearerTokens() {
        ArrayList arrayList = new ArrayList();
        Iterator<ds1> it = this.a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().withoutBearerTokens());
        }
        return new yw1(Collections.unmodifiableList(arrayList));
    }
}
