package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import defpackage.cxh;
import defpackage.fpd;
import defpackage.fxh;
import defpackage.huf;
import defpackage.iuf;
import defpackage.kya;
import defpackage.l1b;
import defpackage.rxh;
import defpackage.sxh;
import defpackage.u59;
import defpackage.vxh;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class DiagnosticsWorker extends Worker {
    public static final String m = u59.tagWithPrefix("DiagnosticsWrkr");

    public DiagnosticsWorker(@kya Context context, @kya WorkerParameters parameters) {
        super(context, parameters);
    }

    @kya
    private static String workSpecRow(@kya rxh workSpec, @l1b String name, @l1b Integer systemId, @kya String tags) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", workSpec.a, workSpec.c, systemId, workSpec.b.name(), name, tags);
    }

    @kya
    private static String workSpecRows(@kya fxh workNameDao, @kya vxh workTagDao, @kya iuf systemIdInfoDao, @kya List<rxh> workSpecs) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        for (rxh rxhVar : workSpecs) {
            huf systemIdInfo = systemIdInfoDao.getSystemIdInfo(rxhVar.a);
            sb.append(workSpecRow(rxhVar, TextUtils.join(",", workNameDao.getNamesForWorkSpecId(rxhVar.a)), systemIdInfo != null ? Integer.valueOf(systemIdInfo.b) : null, TextUtils.join(",", workTagDao.getTagsForWorkSpecId(rxhVar.a))));
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    @kya
    public ListenableWorker.a doWork() {
        WorkDatabase workDatabase = cxh.getInstance(getApplicationContext()).getWorkDatabase();
        sxh sxhVarWorkSpecDao = workDatabase.workSpecDao();
        fxh fxhVarWorkNameDao = workDatabase.workNameDao();
        vxh vxhVarWorkTagDao = workDatabase.workTagDao();
        iuf iufVarSystemIdInfoDao = workDatabase.systemIdInfoDao();
        List<rxh> recentlyCompletedWork = sxhVarWorkSpecDao.getRecentlyCompletedWork(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<rxh> runningWork = sxhVarWorkSpecDao.getRunningWork();
        List<rxh> allEligibleWorkSpecsForScheduling = sxhVarWorkSpecDao.getAllEligibleWorkSpecsForScheduling(200);
        if (recentlyCompletedWork != null && !recentlyCompletedWork.isEmpty()) {
            u59 u59Var = u59.get();
            String str = m;
            u59Var.info(str, "Recently completed work:\n\n", new Throwable[0]);
            u59.get().info(str, workSpecRows(fxhVarWorkNameDao, vxhVarWorkTagDao, iufVarSystemIdInfoDao, recentlyCompletedWork), new Throwable[0]);
        }
        if (runningWork != null && !runningWork.isEmpty()) {
            u59 u59Var2 = u59.get();
            String str2 = m;
            u59Var2.info(str2, "Running work:\n\n", new Throwable[0]);
            u59.get().info(str2, workSpecRows(fxhVarWorkNameDao, vxhVarWorkTagDao, iufVarSystemIdInfoDao, runningWork), new Throwable[0]);
        }
        if (allEligibleWorkSpecsForScheduling != null && !allEligibleWorkSpecsForScheduling.isEmpty()) {
            u59 u59Var3 = u59.get();
            String str3 = m;
            u59Var3.info(str3, "Enqueued work:\n\n", new Throwable[0]);
            u59.get().info(str3, workSpecRows(fxhVarWorkNameDao, vxhVarWorkTagDao, iufVarSystemIdInfoDao, allEligibleWorkSpecsForScheduling), new Throwable[0]);
        }
        return ListenableWorker.a.success();
    }
}
