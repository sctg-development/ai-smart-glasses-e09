package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class gg1 {
    public final wf1 a;
    public final ig1 b;
    public long f;

    @l1b
    public pg1 g;
    public final List<ksa> c = new ArrayList();
    public tl7<fb4, doa> e = xa4.emptyMutableDocumentMap();
    public final Map<fb4, pg1> d = new HashMap();

    public gg1(wf1 wf1Var, ig1 ig1Var) {
        this.a = wf1Var;
        this.b = ig1Var;
    }

    private Map<String, cm7<fb4>> getQueryDocumentMapping() {
        HashMap map = new HashMap();
        Iterator<ksa> it = this.c.iterator();
        while (it.hasNext()) {
            map.put(it.next().getName(), fb4.emptyKeySet());
        }
        for (pg1 pg1Var : this.d.values()) {
            for (String str : pg1Var.getQueries()) {
                map.put(str, ((cm7) map.get(str)).insert(pg1Var.getKey()));
            }
        }
        return map;
    }

    @l1b
    public dz8 addElement(bg1 bg1Var, long j) {
        dqc.checkArgument(!(bg1Var instanceof ig1), "Unexpected bundle metadata element.", new Object[0]);
        int size = this.e.size();
        if (bg1Var instanceof ksa) {
            this.c.add((ksa) bg1Var);
        } else if (bg1Var instanceof pg1) {
            pg1 pg1Var = (pg1) bg1Var;
            this.d.put(pg1Var.getKey(), pg1Var);
            this.g = pg1Var;
            if (!pg1Var.exists()) {
                this.e = this.e.insert(pg1Var.getKey(), doa.newNoDocument(pg1Var.getKey(), pg1Var.getReadTime()).setReadTime(pg1Var.getReadTime()));
                this.g = null;
            }
        } else if (bg1Var instanceof zf1) {
            zf1 zf1Var = (zf1) bg1Var;
            if (this.g == null || !zf1Var.getKey().equals(this.g.getKey())) {
                throw new IllegalArgumentException("The document being added does not match the stored metadata.");
            }
            this.e = this.e.insert(zf1Var.getKey(), zf1Var.getDocument().setReadTime(this.g.getReadTime()));
            this.g = null;
        }
        this.f += j;
        if (size != this.e.size()) {
            return new dz8(this.e.size(), this.b.getTotalDocuments(), this.f, this.b.getTotalBytes(), null, dz8.a.RUNNING);
        }
        return null;
    }

    public tl7<fb4, sa4> applyChanges() {
        dqc.checkArgument(this.g == null, "Bundled documents end with a document metadata element instead of a document.", new Object[0]);
        dqc.checkArgument(this.b.getBundleId() != null, "Bundle ID must be set", new Object[0]);
        dqc.checkArgument(this.e.size() == this.b.getTotalDocuments(), "Expected %s documents, but loaded %s.", Integer.valueOf(this.b.getTotalDocuments()), Integer.valueOf(this.e.size()));
        tl7<fb4, sa4> tl7VarApplyBundledDocuments = this.a.applyBundledDocuments(this.e, this.b.getBundleId());
        Map<String, cm7<fb4>> queryDocumentMapping = getQueryDocumentMapping();
        for (ksa ksaVar : this.c) {
            this.a.saveNamedQuery(ksaVar, queryDocumentMapping.get(ksaVar.getName()));
        }
        this.a.saveBundle(this.b);
        return tl7VarApplyBundledDocuments;
    }
}
