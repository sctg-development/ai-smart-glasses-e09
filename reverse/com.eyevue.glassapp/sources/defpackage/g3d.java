package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class g3d {
    public static final String g = "QueryEngine";
    public static final int h = 100;
    public static final double i = 2.0d;
    public e09 a;
    public qn7 b;
    public boolean c;
    public boolean d = false;
    public int e = 100;
    public double f = 2.0d;

    private tl7<fb4, sa4> appendRemainingResults(Iterable<sa4> iterable, d3d d3dVar, kg5.a aVar) {
        tl7<fb4, sa4> tl7VarD = this.a.d(d3dVar, aVar);
        for (sa4 sa4Var : iterable) {
            tl7VarD = tl7VarD.insert(sa4Var.getKey(), sa4Var);
        }
        return tl7VarD;
    }

    private cm7<sa4> applyQuery(d3d d3dVar, tl7<fb4, sa4> tl7Var) {
        cm7<sa4> cm7Var = new cm7<>(Collections.emptyList(), d3dVar.comparator());
        Iterator<Map.Entry<fb4, sa4>> it = tl7Var.iterator();
        while (it.hasNext()) {
            sa4 value = it.next().getValue();
            if (d3dVar.matches(value)) {
                cm7Var = cm7Var.insert(value);
            }
        }
        return cm7Var;
    }

    private void createCacheIndexes(d3d d3dVar, f3d f3dVar, int i2) {
        if (f3dVar.getDocumentReadCount() < this.e) {
            x59.debug(g, "SDK will not create cache indexes for query: %s, since it only creates cache indexes for collection contains more than or equal to %s documents.", d3dVar.toString(), Integer.valueOf(this.e));
            return;
        }
        x59.debug(g, "Query: %s, scans %s local documents and returns %s documents as results.", d3dVar.toString(), Integer.valueOf(f3dVar.getDocumentReadCount()), Integer.valueOf(i2));
        if (f3dVar.getDocumentReadCount() > this.f * ((double) i2)) {
            this.b.createTargetIndexes(d3dVar.toTarget());
            x59.debug(g, "The SDK decides to create cache indexes for query: %s, as using cache indexes may help improve performance.", d3dVar.toString());
        }
    }

    private tl7<fb4, sa4> executeFullCollectionScan(d3d d3dVar, f3d f3dVar) {
        if (x59.isDebugEnabled()) {
            x59.debug(g, "Using full collection scan to execute query: %s", d3dVar.toString());
        }
        return this.a.e(d3dVar, kg5.a.a, f3dVar);
    }

    private boolean needsRefill(d3d d3dVar, int i2, cm7<sa4> cm7Var, v7f v7fVar) {
        if (!d3dVar.hasLimit()) {
            return false;
        }
        if (i2 != cm7Var.size()) {
            return true;
        }
        sa4 maxEntry = d3dVar.getLimitType() == d3d.a.LIMIT_TO_FIRST ? cm7Var.getMaxEntry() : cm7Var.getMinEntry();
        if (maxEntry == null) {
            return false;
        }
        return maxEntry.hasPendingWrites() || maxEntry.getVersion().compareTo(v7fVar) > 0;
    }

    @i1b
    private tl7<fb4, sa4> performQueryUsingIndex(d3d d3dVar) {
        if (d3dVar.matchesAllDocuments()) {
            return null;
        }
        lxf target = d3dVar.toTarget();
        qn7.a indexType = this.b.getIndexType(target);
        if (indexType.equals(qn7.a.NONE)) {
            return null;
        }
        if (d3dVar.hasLimit() && indexType.equals(qn7.a.PARTIAL)) {
            return performQueryUsingIndex(d3dVar.limitToFirst(-1L));
        }
        List<fb4> documentsMatchingTarget = this.b.getDocumentsMatchingTarget(target);
        n80.hardAssert(documentsMatchingTarget != null, "index manager must return results for partial and full indexes.", new Object[0]);
        tl7<fb4, sa4> tl7VarC = this.a.c(documentsMatchingTarget);
        kg5.a minOffset = this.b.getMinOffset(target);
        cm7<sa4> cm7VarApplyQuery = applyQuery(d3dVar, tl7VarC);
        return needsRefill(d3dVar, documentsMatchingTarget.size(), cm7VarApplyQuery, minOffset.getReadTime()) ? performQueryUsingIndex(d3dVar.limitToFirst(-1L)) : appendRemainingResults(cm7VarApplyQuery, d3dVar, minOffset);
    }

    @i1b
    private tl7<fb4, sa4> performQueryUsingRemoteKeys(d3d d3dVar, cm7<fb4> cm7Var, v7f v7fVar) {
        if (d3dVar.matchesAllDocuments() || v7fVar.equals(v7f.b)) {
            return null;
        }
        cm7<sa4> cm7VarApplyQuery = applyQuery(d3dVar, this.a.c(cm7Var));
        if (needsRefill(d3dVar, cm7Var.size(), cm7VarApplyQuery, v7fVar)) {
            return null;
        }
        if (x59.isDebugEnabled()) {
            x59.debug(g, "Re-using previous result from %s to execute query: %s", v7fVar.toString(), d3dVar.toString());
        }
        return appendRemainingResults(cm7VarApplyQuery, d3dVar, kg5.a.createSuccessor(v7fVar, -1));
    }

    @mkh
    public void a(int i2) {
        this.e = i2;
    }

    @mkh
    public void b(double d) {
        this.f = d;
    }

    public tl7<fb4, sa4> getDocumentsMatchingQuery(d3d d3dVar, v7f v7fVar, cm7<fb4> cm7Var) {
        n80.hardAssert(this.c, "initialize() not called", new Object[0]);
        tl7<fb4, sa4> tl7VarPerformQueryUsingIndex = performQueryUsingIndex(d3dVar);
        if (tl7VarPerformQueryUsingIndex != null) {
            return tl7VarPerformQueryUsingIndex;
        }
        tl7<fb4, sa4> tl7VarPerformQueryUsingRemoteKeys = performQueryUsingRemoteKeys(d3dVar, cm7Var, v7fVar);
        if (tl7VarPerformQueryUsingRemoteKeys != null) {
            return tl7VarPerformQueryUsingRemoteKeys;
        }
        f3d f3dVar = new f3d();
        tl7<fb4, sa4> tl7VarExecuteFullCollectionScan = executeFullCollectionScan(d3dVar, f3dVar);
        if (tl7VarExecuteFullCollectionScan != null && this.d) {
            createCacheIndexes(d3dVar, f3dVar, tl7VarExecuteFullCollectionScan.size());
        }
        return tl7VarExecuteFullCollectionScan;
    }

    public void initialize(e09 e09Var, qn7 qn7Var) {
        this.a = e09Var;
        this.b = qn7Var;
        this.c = true;
    }

    public void setIndexAutoCreationEnabled(boolean z) {
        this.d = z;
    }
}
