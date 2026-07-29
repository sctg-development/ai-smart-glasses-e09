package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class gsd {
    public static final String c = "rolloutsState";
    public final List<fsd> a = new ArrayList();
    public final int b;

    public gsd(int i) {
        this.b = i;
    }

    public List<t33.f.d.e> getReportRolloutsState() {
        List<fsd> rolloutAssignmentList = getRolloutAssignmentList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rolloutAssignmentList.size(); i++) {
            arrayList.add(rolloutAssignmentList.get(i).toReportProto());
        }
        return arrayList;
    }

    public synchronized List<fsd> getRolloutAssignmentList() {
        return Collections.unmodifiableList(new ArrayList(this.a));
    }

    @vn1
    public synchronized boolean updateRolloutAssignmentList(List<fsd> list) {
        this.a.clear();
        if (list.size() <= this.b) {
            return this.a.addAll(list);
        }
        w59.getLogger().w("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.b);
        return this.a.addAll(list.subList(0, this.b));
    }
}
