package defpackage;

import android.database.Cursor;
import androidx.lifecycle.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class txh implements sxh {
    public final lsd a;
    public final gv4<rxh> b;
    public final fre c;
    public final fre d;
    public final fre e;
    public final fre f;
    public final fre g;
    public final fre h;
    public final fre i;
    public final fre j;

    public class a implements Callable<List<String>> {
        public final /* synthetic */ osd a;

        public a(final osd val$_statement) {
            this.a = val$_statement;
        }

        public void finalize() {
            this.a.release();
        }

        @Override // java.util.concurrent.Callable
        public List<String> call() throws Exception {
            txh.this.a.beginTransaction();
            try {
                Cursor cursorQuery = zd3.query(txh.this.a, this.a, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(cursorQuery.getString(0));
                    }
                    txh.this.a.setTransactionSuccessful();
                    cursorQuery.close();
                    txh.this.a.endTransaction();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            } catch (Throwable th2) {
                txh.this.a.endTransaction();
                throw th2;
            }
        }
    }

    public class b implements Callable<List<rxh.c>> {
        public final /* synthetic */ osd a;

        public b(final osd val$_statement) {
            this.a = val$_statement;
        }

        public void finalize() {
            this.a.release();
        }

        @Override // java.util.concurrent.Callable
        public List<rxh.c> call() throws Exception {
            txh.this.a.beginTransaction();
            try {
                Cursor cursorQuery = zd3.query(txh.this.a, this.a, true, null);
                try {
                    int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                    int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
                    int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                    t60 t60Var = new t60();
                    t60 t60Var2 = new t60();
                    while (cursorQuery.moveToNext()) {
                        if (!cursorQuery.isNull(columnIndexOrThrow)) {
                            String string = cursorQuery.getString(columnIndexOrThrow);
                            if (((ArrayList) t60Var.get(string)) == null) {
                                t60Var.put(string, new ArrayList());
                            }
                        }
                        if (!cursorQuery.isNull(columnIndexOrThrow)) {
                            String string2 = cursorQuery.getString(columnIndexOrThrow);
                            if (((ArrayList) t60Var2.get(string2)) == null) {
                                t60Var2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorQuery.moveToPosition(-1);
                    txh.this.__fetchRelationshipWorkTagAsjavaLangString(t60Var);
                    txh.this.__fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ArrayList arrayList2 = !cursorQuery.isNull(columnIndexOrThrow) ? (ArrayList) t60Var.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !cursorQuery.isNull(columnIndexOrThrow) ? (ArrayList) t60Var2.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        rxh.c cVar = new rxh.c();
                        cVar.a = cursorQuery.getString(columnIndexOrThrow);
                        cVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        cVar.c = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow3));
                        cVar.d = cursorQuery.getInt(columnIndexOrThrow4);
                        cVar.e = arrayList2;
                        cVar.f = arrayList3;
                        arrayList.add(cVar);
                    }
                    txh.this.a.setTransactionSuccessful();
                    cursorQuery.close();
                    txh.this.a.endTransaction();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            } catch (Throwable th2) {
                txh.this.a.endTransaction();
                throw th2;
            }
        }
    }

    public class c implements Callable<List<rxh.c>> {
        public final /* synthetic */ osd a;

        public c(final osd val$_statement) {
            this.a = val$_statement;
        }

        public void finalize() {
            this.a.release();
        }

        @Override // java.util.concurrent.Callable
        public List<rxh.c> call() throws Exception {
            txh.this.a.beginTransaction();
            try {
                Cursor cursorQuery = zd3.query(txh.this.a, this.a, true, null);
                try {
                    int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                    int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
                    int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                    t60 t60Var = new t60();
                    t60 t60Var2 = new t60();
                    while (cursorQuery.moveToNext()) {
                        if (!cursorQuery.isNull(columnIndexOrThrow)) {
                            String string = cursorQuery.getString(columnIndexOrThrow);
                            if (((ArrayList) t60Var.get(string)) == null) {
                                t60Var.put(string, new ArrayList());
                            }
                        }
                        if (!cursorQuery.isNull(columnIndexOrThrow)) {
                            String string2 = cursorQuery.getString(columnIndexOrThrow);
                            if (((ArrayList) t60Var2.get(string2)) == null) {
                                t60Var2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorQuery.moveToPosition(-1);
                    txh.this.__fetchRelationshipWorkTagAsjavaLangString(t60Var);
                    txh.this.__fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ArrayList arrayList2 = !cursorQuery.isNull(columnIndexOrThrow) ? (ArrayList) t60Var.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !cursorQuery.isNull(columnIndexOrThrow) ? (ArrayList) t60Var2.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        rxh.c cVar = new rxh.c();
                        cVar.a = cursorQuery.getString(columnIndexOrThrow);
                        cVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        cVar.c = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow3));
                        cVar.d = cursorQuery.getInt(columnIndexOrThrow4);
                        cVar.e = arrayList2;
                        cVar.f = arrayList3;
                        arrayList.add(cVar);
                    }
                    txh.this.a.setTransactionSuccessful();
                    cursorQuery.close();
                    txh.this.a.endTransaction();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            } catch (Throwable th2) {
                txh.this.a.endTransaction();
                throw th2;
            }
        }
    }

    public class d implements Callable<List<rxh.c>> {
        public final /* synthetic */ osd a;

        public d(final osd val$_statement) {
            this.a = val$_statement;
        }

        public void finalize() {
            this.a.release();
        }

        @Override // java.util.concurrent.Callable
        public List<rxh.c> call() throws Exception {
            txh.this.a.beginTransaction();
            try {
                Cursor cursorQuery = zd3.query(txh.this.a, this.a, true, null);
                try {
                    int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                    int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
                    int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                    t60 t60Var = new t60();
                    t60 t60Var2 = new t60();
                    while (cursorQuery.moveToNext()) {
                        if (!cursorQuery.isNull(columnIndexOrThrow)) {
                            String string = cursorQuery.getString(columnIndexOrThrow);
                            if (((ArrayList) t60Var.get(string)) == null) {
                                t60Var.put(string, new ArrayList());
                            }
                        }
                        if (!cursorQuery.isNull(columnIndexOrThrow)) {
                            String string2 = cursorQuery.getString(columnIndexOrThrow);
                            if (((ArrayList) t60Var2.get(string2)) == null) {
                                t60Var2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorQuery.moveToPosition(-1);
                    txh.this.__fetchRelationshipWorkTagAsjavaLangString(t60Var);
                    txh.this.__fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ArrayList arrayList2 = !cursorQuery.isNull(columnIndexOrThrow) ? (ArrayList) t60Var.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !cursorQuery.isNull(columnIndexOrThrow) ? (ArrayList) t60Var2.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        rxh.c cVar = new rxh.c();
                        cVar.a = cursorQuery.getString(columnIndexOrThrow);
                        cVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        cVar.c = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow3));
                        cVar.d = cursorQuery.getInt(columnIndexOrThrow4);
                        cVar.e = arrayList2;
                        cVar.f = arrayList3;
                        arrayList.add(cVar);
                    }
                    txh.this.a.setTransactionSuccessful();
                    cursorQuery.close();
                    txh.this.a.endTransaction();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            } catch (Throwable th2) {
                txh.this.a.endTransaction();
                throw th2;
            }
        }
    }

    public class e implements Callable<Long> {
        public final /* synthetic */ osd a;

        public e(final osd val$_statement) {
            this.a = val$_statement;
        }

        public void finalize() {
            this.a.release();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorQuery = zd3.query(txh.this.a, this.a, false, null);
            try {
                if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                    lValueOf = Long.valueOf(cursorQuery.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorQuery.close();
            }
        }
    }

    public class f extends gv4<rxh> {
        public f(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf grfVar, rxh rxhVar) throws Throwable {
            String str = rxhVar.a;
            if (str == null) {
                grfVar.bindNull(1);
            } else {
                grfVar.bindString(1, str);
            }
            grfVar.bindLong(2, yxh.stateToInt(rxhVar.b));
            String str2 = rxhVar.c;
            if (str2 == null) {
                grfVar.bindNull(3);
            } else {
                grfVar.bindString(3, str2);
            }
            String str3 = rxhVar.d;
            if (str3 == null) {
                grfVar.bindNull(4);
            } else {
                grfVar.bindString(4, str3);
            }
            byte[] byteArrayInternal = androidx.work.b.toByteArrayInternal(rxhVar.e);
            if (byteArrayInternal == null) {
                grfVar.bindNull(5);
            } else {
                grfVar.bindBlob(5, byteArrayInternal);
            }
            byte[] byteArrayInternal2 = androidx.work.b.toByteArrayInternal(rxhVar.f);
            if (byteArrayInternal2 == null) {
                grfVar.bindNull(6);
            } else {
                grfVar.bindBlob(6, byteArrayInternal2);
            }
            grfVar.bindLong(7, rxhVar.g);
            grfVar.bindLong(8, rxhVar.h);
            grfVar.bindLong(9, rxhVar.i);
            grfVar.bindLong(10, rxhVar.k);
            grfVar.bindLong(11, yxh.backoffPolicyToInt(rxhVar.l));
            grfVar.bindLong(12, rxhVar.m);
            grfVar.bindLong(13, rxhVar.n);
            grfVar.bindLong(14, rxhVar.o);
            grfVar.bindLong(15, rxhVar.p);
            grfVar.bindLong(16, rxhVar.q ? 1L : 0L);
            grfVar.bindLong(17, yxh.outOfQuotaPolicyToInt(rxhVar.r));
            lu2 lu2Var = rxhVar.j;
            if (lu2Var == null) {
                grfVar.bindNull(18);
                grfVar.bindNull(19);
                grfVar.bindNull(20);
                grfVar.bindNull(21);
                grfVar.bindNull(22);
                grfVar.bindNull(23);
                grfVar.bindNull(24);
                grfVar.bindNull(25);
                return;
            }
            grfVar.bindLong(18, yxh.networkTypeToInt(lu2Var.getRequiredNetworkType()));
            grfVar.bindLong(19, lu2Var.requiresCharging() ? 1L : 0L);
            grfVar.bindLong(20, lu2Var.requiresDeviceIdle() ? 1L : 0L);
            grfVar.bindLong(21, lu2Var.requiresBatteryNotLow() ? 1L : 0L);
            grfVar.bindLong(22, lu2Var.requiresStorageNotLow() ? 1L : 0L);
            grfVar.bindLong(23, lu2Var.getTriggerContentUpdateDelay());
            grfVar.bindLong(24, lu2Var.getTriggerMaxContentDelay());
            byte[] bArrContentUriTriggersToByteArray = yxh.contentUriTriggersToByteArray(lu2Var.getContentUriTriggers());
            if (bArrContentUriTriggersToByteArray == null) {
                grfVar.bindNull(25);
            } else {
                grfVar.bindBlob(25, bArrContentUriTriggersToByteArray);
            }
        }
    }

    public class g extends fre {
        public g(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    public class h extends fre {
        public h(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    public class i extends fre {
        public i(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    public class j extends fre {
        public j(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public class k extends fre {
        public k(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public class l extends fre {
        public l(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    public class m extends fre {
        public m(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    public class n extends fre {
        public n(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public txh(lsd __db) {
        this.a = __db;
        this.b = new f(__db);
        this.c = new g(__db);
        this.d = new h(__db);
        this.e = new i(__db);
        this.f = new j(__db);
        this.g = new k(__db);
        this.h = new l(__db);
        this.i = new m(__db);
        this.j = new n(__db);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(final t60<String, ArrayList<androidx.work.b>> _map) {
        ArrayList<androidx.work.b> arrayList;
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            t60<String, ArrayList<androidx.work.b>> t60Var = new t60<>(999);
            int size = _map.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                t60Var.put(_map.keyAt(i2), _map.valueAt(i2));
                i2++;
                i3++;
                if (i3 == 999) {
                    __fetchRelationshipWorkProgressAsandroidxWorkData(t60Var);
                    t60Var = new t60<>(999);
                    i3 = 0;
                }
            }
            if (i3 > 0) {
                __fetchRelationshipWorkProgressAsandroidxWorkData(t60Var);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = xkf.newStringBuilder();
        sbNewStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        xkf.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(wja.d);
        osd osdVarAcquire = osd.acquire(sbNewStringBuilder.toString(), size2);
        int i4 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                osdVarAcquire.bindNull(i4);
            } else {
                osdVarAcquire.bindString(i4, str);
            }
            i4++;
        }
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndex = ma3.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                cursorQuery.close();
                return;
            }
            while (cursorQuery.moveToNext()) {
                if (!cursorQuery.isNull(columnIndex) && (arrayList = _map.get(cursorQuery.getString(columnIndex))) != null) {
                    arrayList.add(androidx.work.b.fromByteArray(cursorQuery.getBlob(0)));
                }
            }
            cursorQuery.close();
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(final t60<String, ArrayList<String>> _map) {
        ArrayList<String> arrayList;
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            t60<String, ArrayList<String>> t60Var = new t60<>(999);
            int size = _map.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                t60Var.put(_map.keyAt(i2), _map.valueAt(i2));
                i2++;
                i3++;
                if (i3 == 999) {
                    __fetchRelationshipWorkTagAsjavaLangString(t60Var);
                    t60Var = new t60<>(999);
                    i3 = 0;
                }
            }
            if (i3 > 0) {
                __fetchRelationshipWorkTagAsjavaLangString(t60Var);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = xkf.newStringBuilder();
        sbNewStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        xkf.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(wja.d);
        osd osdVarAcquire = osd.acquire(sbNewStringBuilder.toString(), size2);
        int i4 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                osdVarAcquire.bindNull(i4);
            } else {
                osdVarAcquire.bindString(i4, str);
            }
            i4++;
        }
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndex = ma3.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                cursorQuery.close();
                return;
            }
            while (cursorQuery.moveToNext()) {
                if (!cursorQuery.isNull(columnIndex) && (arrayList = _map.get(cursorQuery.getString(columnIndex))) != null) {
                    arrayList.add(cursorQuery.getString(0));
                }
            }
            cursorQuery.close();
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // defpackage.sxh
    public void delete(final String id) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.c.acquire();
        if (id == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, id);
        }
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public List<rxh> getAllEligibleWorkSpecsForScheduling(final int maxLimit) throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        osdVarAcquire.bindLong(1, maxLimit);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "required_network_type");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_charging");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow19 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow20 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow21 = ma3.getColumnIndexOrThrow(cursorQuery, "period_start_time");
                int columnIndexOrThrow22 = ma3.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                int columnIndexOrThrow23 = ma3.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                int columnIndexOrThrow24 = ma3.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                int columnIndexOrThrow25 = ma3.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndexOrThrow9);
                    int i3 = columnIndexOrThrow9;
                    String string2 = cursorQuery.getString(columnIndexOrThrow11);
                    int i4 = columnIndexOrThrow11;
                    lu2 lu2Var = new lu2();
                    int i5 = columnIndexOrThrow;
                    lu2Var.setRequiredNetworkType(yxh.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow)));
                    lu2Var.setRequiresCharging(cursorQuery.getInt(columnIndexOrThrow2) != 0);
                    lu2Var.setRequiresDeviceIdle(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                    lu2Var.setRequiresBatteryNotLow(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    lu2Var.setRequiresStorageNotLow(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                    int i6 = columnIndexOrThrow2;
                    int i7 = columnIndexOrThrow3;
                    lu2Var.setTriggerContentUpdateDelay(cursorQuery.getLong(columnIndexOrThrow6));
                    lu2Var.setTriggerMaxContentDelay(cursorQuery.getLong(columnIndexOrThrow7));
                    lu2Var.setContentUriTriggers(yxh.byteArrayToContentUriTriggers(cursorQuery.getBlob(columnIndexOrThrow8)));
                    rxh rxhVar = new rxh(string, string2);
                    rxhVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow10));
                    rxhVar.d = cursorQuery.getString(columnIndexOrThrow12);
                    rxhVar.e = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow13));
                    int i8 = i2;
                    rxhVar.f = androidx.work.b.fromByteArray(cursorQuery.getBlob(i8));
                    i2 = i8;
                    int i9 = columnIndexOrThrow15;
                    rxhVar.g = cursorQuery.getLong(i9);
                    int i10 = columnIndexOrThrow12;
                    int i11 = columnIndexOrThrow16;
                    rxhVar.h = cursorQuery.getLong(i11);
                    int i12 = columnIndexOrThrow4;
                    int i13 = columnIndexOrThrow17;
                    rxhVar.i = cursorQuery.getLong(i13);
                    int i14 = columnIndexOrThrow18;
                    rxhVar.k = cursorQuery.getInt(i14);
                    int i15 = columnIndexOrThrow19;
                    rxhVar.l = yxh.intToBackoffPolicy(cursorQuery.getInt(i15));
                    columnIndexOrThrow17 = i13;
                    int i16 = columnIndexOrThrow20;
                    rxhVar.m = cursorQuery.getLong(i16);
                    int i17 = columnIndexOrThrow21;
                    rxhVar.n = cursorQuery.getLong(i17);
                    columnIndexOrThrow21 = i17;
                    int i18 = columnIndexOrThrow22;
                    rxhVar.o = cursorQuery.getLong(i18);
                    int i19 = columnIndexOrThrow23;
                    rxhVar.p = cursorQuery.getLong(i19);
                    int i20 = columnIndexOrThrow24;
                    rxhVar.q = cursorQuery.getInt(i20) != 0;
                    int i21 = columnIndexOrThrow25;
                    rxhVar.r = yxh.intToOutOfQuotaPolicy(cursorQuery.getInt(i21));
                    rxhVar.j = lu2Var;
                    arrayList.add(rxhVar);
                    columnIndexOrThrow25 = i21;
                    columnIndexOrThrow2 = i6;
                    columnIndexOrThrow12 = i10;
                    columnIndexOrThrow15 = i9;
                    columnIndexOrThrow16 = i11;
                    columnIndexOrThrow18 = i14;
                    columnIndexOrThrow23 = i19;
                    columnIndexOrThrow9 = i3;
                    columnIndexOrThrow11 = i4;
                    columnIndexOrThrow = i5;
                    columnIndexOrThrow24 = i20;
                    columnIndexOrThrow22 = i18;
                    columnIndexOrThrow3 = i7;
                    columnIndexOrThrow20 = i16;
                    columnIndexOrThrow4 = i12;
                    columnIndexOrThrow19 = i15;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.sxh
    public List<String> getAllUnfinishedWork() {
        osd osdVarAcquire = osd.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.sxh
    public List<String> getAllWorkSpecIds() {
        osd osdVarAcquire = osd.acquire("SELECT id FROM workspec", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.sxh
    public q<List<String>> getAllWorkSpecIdsLiveData() {
        return this.a.getInvalidationTracker().createLiveData(new String[]{"workspec"}, true, new a(osd.acquire("SELECT id FROM workspec", 0)));
    }

    @Override // defpackage.sxh
    public List<rxh> getEligibleWorkForScheduling(final int schedulerLimit) throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        osdVarAcquire.bindLong(1, schedulerLimit);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "required_network_type");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_charging");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow19 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow20 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow21 = ma3.getColumnIndexOrThrow(cursorQuery, "period_start_time");
                int columnIndexOrThrow22 = ma3.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                int columnIndexOrThrow23 = ma3.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                int columnIndexOrThrow24 = ma3.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                int columnIndexOrThrow25 = ma3.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndexOrThrow9);
                    int i3 = columnIndexOrThrow9;
                    String string2 = cursorQuery.getString(columnIndexOrThrow11);
                    int i4 = columnIndexOrThrow11;
                    lu2 lu2Var = new lu2();
                    int i5 = columnIndexOrThrow;
                    lu2Var.setRequiredNetworkType(yxh.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow)));
                    lu2Var.setRequiresCharging(cursorQuery.getInt(columnIndexOrThrow2) != 0);
                    lu2Var.setRequiresDeviceIdle(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                    lu2Var.setRequiresBatteryNotLow(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    lu2Var.setRequiresStorageNotLow(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                    int i6 = columnIndexOrThrow2;
                    int i7 = columnIndexOrThrow3;
                    lu2Var.setTriggerContentUpdateDelay(cursorQuery.getLong(columnIndexOrThrow6));
                    lu2Var.setTriggerMaxContentDelay(cursorQuery.getLong(columnIndexOrThrow7));
                    lu2Var.setContentUriTriggers(yxh.byteArrayToContentUriTriggers(cursorQuery.getBlob(columnIndexOrThrow8)));
                    rxh rxhVar = new rxh(string, string2);
                    rxhVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow10));
                    rxhVar.d = cursorQuery.getString(columnIndexOrThrow12);
                    rxhVar.e = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow13));
                    int i8 = i2;
                    rxhVar.f = androidx.work.b.fromByteArray(cursorQuery.getBlob(i8));
                    i2 = i8;
                    int i9 = columnIndexOrThrow15;
                    rxhVar.g = cursorQuery.getLong(i9);
                    int i10 = columnIndexOrThrow12;
                    int i11 = columnIndexOrThrow16;
                    rxhVar.h = cursorQuery.getLong(i11);
                    int i12 = columnIndexOrThrow4;
                    int i13 = columnIndexOrThrow17;
                    rxhVar.i = cursorQuery.getLong(i13);
                    int i14 = columnIndexOrThrow18;
                    rxhVar.k = cursorQuery.getInt(i14);
                    int i15 = columnIndexOrThrow19;
                    rxhVar.l = yxh.intToBackoffPolicy(cursorQuery.getInt(i15));
                    columnIndexOrThrow17 = i13;
                    int i16 = columnIndexOrThrow20;
                    rxhVar.m = cursorQuery.getLong(i16);
                    int i17 = columnIndexOrThrow21;
                    rxhVar.n = cursorQuery.getLong(i17);
                    columnIndexOrThrow21 = i17;
                    int i18 = columnIndexOrThrow22;
                    rxhVar.o = cursorQuery.getLong(i18);
                    int i19 = columnIndexOrThrow23;
                    rxhVar.p = cursorQuery.getLong(i19);
                    int i20 = columnIndexOrThrow24;
                    rxhVar.q = cursorQuery.getInt(i20) != 0;
                    int i21 = columnIndexOrThrow25;
                    rxhVar.r = yxh.intToOutOfQuotaPolicy(cursorQuery.getInt(i21));
                    rxhVar.j = lu2Var;
                    arrayList.add(rxhVar);
                    columnIndexOrThrow25 = i21;
                    columnIndexOrThrow2 = i6;
                    columnIndexOrThrow12 = i10;
                    columnIndexOrThrow15 = i9;
                    columnIndexOrThrow16 = i11;
                    columnIndexOrThrow18 = i14;
                    columnIndexOrThrow23 = i19;
                    columnIndexOrThrow9 = i3;
                    columnIndexOrThrow11 = i4;
                    columnIndexOrThrow = i5;
                    columnIndexOrThrow24 = i20;
                    columnIndexOrThrow22 = i18;
                    columnIndexOrThrow3 = i7;
                    columnIndexOrThrow20 = i16;
                    columnIndexOrThrow4 = i12;
                    columnIndexOrThrow19 = i15;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.sxh
    public List<androidx.work.b> getInputsFromPrerequisites(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(androidx.work.b.fromByteArray(cursorQuery.getBlob(0)));
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.sxh
    public List<rxh> getRecentlyCompletedWork(final long startingAt) throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        osdVarAcquire.bindLong(1, startingAt);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "required_network_type");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_charging");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow19 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow20 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow21 = ma3.getColumnIndexOrThrow(cursorQuery, "period_start_time");
                int columnIndexOrThrow22 = ma3.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                int columnIndexOrThrow23 = ma3.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                int columnIndexOrThrow24 = ma3.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                int columnIndexOrThrow25 = ma3.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndexOrThrow9);
                    int i3 = columnIndexOrThrow9;
                    String string2 = cursorQuery.getString(columnIndexOrThrow11);
                    int i4 = columnIndexOrThrow11;
                    lu2 lu2Var = new lu2();
                    int i5 = columnIndexOrThrow;
                    lu2Var.setRequiredNetworkType(yxh.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow)));
                    lu2Var.setRequiresCharging(cursorQuery.getInt(columnIndexOrThrow2) != 0);
                    lu2Var.setRequiresDeviceIdle(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                    lu2Var.setRequiresBatteryNotLow(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    lu2Var.setRequiresStorageNotLow(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                    int i6 = columnIndexOrThrow2;
                    int i7 = columnIndexOrThrow3;
                    lu2Var.setTriggerContentUpdateDelay(cursorQuery.getLong(columnIndexOrThrow6));
                    lu2Var.setTriggerMaxContentDelay(cursorQuery.getLong(columnIndexOrThrow7));
                    lu2Var.setContentUriTriggers(yxh.byteArrayToContentUriTriggers(cursorQuery.getBlob(columnIndexOrThrow8)));
                    rxh rxhVar = new rxh(string, string2);
                    rxhVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow10));
                    rxhVar.d = cursorQuery.getString(columnIndexOrThrow12);
                    rxhVar.e = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow13));
                    int i8 = i2;
                    rxhVar.f = androidx.work.b.fromByteArray(cursorQuery.getBlob(i8));
                    int i9 = columnIndexOrThrow15;
                    i2 = i8;
                    rxhVar.g = cursorQuery.getLong(i9);
                    int i10 = columnIndexOrThrow12;
                    int i11 = columnIndexOrThrow16;
                    rxhVar.h = cursorQuery.getLong(i11);
                    int i12 = columnIndexOrThrow4;
                    int i13 = columnIndexOrThrow17;
                    rxhVar.i = cursorQuery.getLong(i13);
                    int i14 = columnIndexOrThrow18;
                    rxhVar.k = cursorQuery.getInt(i14);
                    int i15 = columnIndexOrThrow19;
                    rxhVar.l = yxh.intToBackoffPolicy(cursorQuery.getInt(i15));
                    columnIndexOrThrow17 = i13;
                    int i16 = columnIndexOrThrow20;
                    rxhVar.m = cursorQuery.getLong(i16);
                    int i17 = columnIndexOrThrow21;
                    rxhVar.n = cursorQuery.getLong(i17);
                    columnIndexOrThrow21 = i17;
                    int i18 = columnIndexOrThrow22;
                    rxhVar.o = cursorQuery.getLong(i18);
                    int i19 = columnIndexOrThrow23;
                    rxhVar.p = cursorQuery.getLong(i19);
                    int i20 = columnIndexOrThrow24;
                    rxhVar.q = cursorQuery.getInt(i20) != 0;
                    int i21 = columnIndexOrThrow25;
                    rxhVar.r = yxh.intToOutOfQuotaPolicy(cursorQuery.getInt(i21));
                    rxhVar.j = lu2Var;
                    arrayList.add(rxhVar);
                    columnIndexOrThrow2 = i6;
                    columnIndexOrThrow25 = i21;
                    columnIndexOrThrow12 = i10;
                    columnIndexOrThrow15 = i9;
                    columnIndexOrThrow16 = i11;
                    columnIndexOrThrow18 = i14;
                    columnIndexOrThrow23 = i19;
                    columnIndexOrThrow9 = i3;
                    columnIndexOrThrow11 = i4;
                    columnIndexOrThrow = i5;
                    columnIndexOrThrow24 = i20;
                    columnIndexOrThrow22 = i18;
                    columnIndexOrThrow3 = i7;
                    columnIndexOrThrow20 = i16;
                    columnIndexOrThrow4 = i12;
                    columnIndexOrThrow19 = i15;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.sxh
    public List<rxh> getRunningWork() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "required_network_type");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_charging");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow19 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow20 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow21 = ma3.getColumnIndexOrThrow(cursorQuery, "period_start_time");
                int columnIndexOrThrow22 = ma3.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                int columnIndexOrThrow23 = ma3.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                int columnIndexOrThrow24 = ma3.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                int columnIndexOrThrow25 = ma3.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndexOrThrow9);
                    int i3 = columnIndexOrThrow9;
                    String string2 = cursorQuery.getString(columnIndexOrThrow11);
                    int i4 = columnIndexOrThrow11;
                    lu2 lu2Var = new lu2();
                    int i5 = columnIndexOrThrow;
                    lu2Var.setRequiredNetworkType(yxh.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow)));
                    lu2Var.setRequiresCharging(cursorQuery.getInt(columnIndexOrThrow2) != 0);
                    lu2Var.setRequiresDeviceIdle(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                    lu2Var.setRequiresBatteryNotLow(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    lu2Var.setRequiresStorageNotLow(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                    int i6 = columnIndexOrThrow2;
                    int i7 = columnIndexOrThrow3;
                    lu2Var.setTriggerContentUpdateDelay(cursorQuery.getLong(columnIndexOrThrow6));
                    lu2Var.setTriggerMaxContentDelay(cursorQuery.getLong(columnIndexOrThrow7));
                    lu2Var.setContentUriTriggers(yxh.byteArrayToContentUriTriggers(cursorQuery.getBlob(columnIndexOrThrow8)));
                    rxh rxhVar = new rxh(string, string2);
                    rxhVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow10));
                    rxhVar.d = cursorQuery.getString(columnIndexOrThrow12);
                    rxhVar.e = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow13));
                    int i8 = i2;
                    rxhVar.f = androidx.work.b.fromByteArray(cursorQuery.getBlob(i8));
                    i2 = i8;
                    int i9 = columnIndexOrThrow15;
                    rxhVar.g = cursorQuery.getLong(i9);
                    int i10 = columnIndexOrThrow13;
                    int i11 = columnIndexOrThrow16;
                    rxhVar.h = cursorQuery.getLong(i11);
                    int i12 = columnIndexOrThrow4;
                    int i13 = columnIndexOrThrow17;
                    rxhVar.i = cursorQuery.getLong(i13);
                    int i14 = columnIndexOrThrow18;
                    rxhVar.k = cursorQuery.getInt(i14);
                    int i15 = columnIndexOrThrow19;
                    rxhVar.l = yxh.intToBackoffPolicy(cursorQuery.getInt(i15));
                    columnIndexOrThrow17 = i13;
                    int i16 = columnIndexOrThrow20;
                    rxhVar.m = cursorQuery.getLong(i16);
                    int i17 = columnIndexOrThrow21;
                    rxhVar.n = cursorQuery.getLong(i17);
                    columnIndexOrThrow21 = i17;
                    int i18 = columnIndexOrThrow22;
                    rxhVar.o = cursorQuery.getLong(i18);
                    int i19 = columnIndexOrThrow23;
                    rxhVar.p = cursorQuery.getLong(i19);
                    int i20 = columnIndexOrThrow24;
                    rxhVar.q = cursorQuery.getInt(i20) != 0;
                    int i21 = columnIndexOrThrow25;
                    rxhVar.r = yxh.intToOutOfQuotaPolicy(cursorQuery.getInt(i21));
                    rxhVar.j = lu2Var;
                    arrayList.add(rxhVar);
                    columnIndexOrThrow25 = i21;
                    columnIndexOrThrow2 = i6;
                    columnIndexOrThrow13 = i10;
                    columnIndexOrThrow15 = i9;
                    columnIndexOrThrow16 = i11;
                    columnIndexOrThrow18 = i14;
                    columnIndexOrThrow23 = i19;
                    columnIndexOrThrow9 = i3;
                    columnIndexOrThrow11 = i4;
                    columnIndexOrThrow = i5;
                    columnIndexOrThrow24 = i20;
                    columnIndexOrThrow22 = i18;
                    columnIndexOrThrow3 = i7;
                    columnIndexOrThrow20 = i16;
                    columnIndexOrThrow4 = i12;
                    columnIndexOrThrow19 = i15;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.sxh
    public q<Long> getScheduleRequestedAtLiveData(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT schedule_requested_at FROM workspec WHERE id=?", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        return this.a.getInvalidationTracker().createLiveData(new String[]{"workspec"}, false, new e(osdVarAcquire));
    }

    @Override // defpackage.sxh
    public List<rxh> getScheduledWork() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "required_network_type");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_charging");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow19 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow20 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow21 = ma3.getColumnIndexOrThrow(cursorQuery, "period_start_time");
                int columnIndexOrThrow22 = ma3.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                int columnIndexOrThrow23 = ma3.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                int columnIndexOrThrow24 = ma3.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                int columnIndexOrThrow25 = ma3.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndexOrThrow9);
                    int i3 = columnIndexOrThrow9;
                    String string2 = cursorQuery.getString(columnIndexOrThrow11);
                    int i4 = columnIndexOrThrow11;
                    lu2 lu2Var = new lu2();
                    int i5 = columnIndexOrThrow;
                    lu2Var.setRequiredNetworkType(yxh.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow)));
                    lu2Var.setRequiresCharging(cursorQuery.getInt(columnIndexOrThrow2) != 0);
                    lu2Var.setRequiresDeviceIdle(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                    lu2Var.setRequiresBatteryNotLow(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    lu2Var.setRequiresStorageNotLow(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                    int i6 = columnIndexOrThrow2;
                    int i7 = columnIndexOrThrow3;
                    lu2Var.setTriggerContentUpdateDelay(cursorQuery.getLong(columnIndexOrThrow6));
                    lu2Var.setTriggerMaxContentDelay(cursorQuery.getLong(columnIndexOrThrow7));
                    lu2Var.setContentUriTriggers(yxh.byteArrayToContentUriTriggers(cursorQuery.getBlob(columnIndexOrThrow8)));
                    rxh rxhVar = new rxh(string, string2);
                    rxhVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow10));
                    rxhVar.d = cursorQuery.getString(columnIndexOrThrow12);
                    rxhVar.e = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow13));
                    int i8 = i2;
                    rxhVar.f = androidx.work.b.fromByteArray(cursorQuery.getBlob(i8));
                    i2 = i8;
                    int i9 = columnIndexOrThrow15;
                    rxhVar.g = cursorQuery.getLong(i9);
                    int i10 = columnIndexOrThrow13;
                    int i11 = columnIndexOrThrow16;
                    rxhVar.h = cursorQuery.getLong(i11);
                    int i12 = columnIndexOrThrow4;
                    int i13 = columnIndexOrThrow17;
                    rxhVar.i = cursorQuery.getLong(i13);
                    int i14 = columnIndexOrThrow18;
                    rxhVar.k = cursorQuery.getInt(i14);
                    int i15 = columnIndexOrThrow19;
                    rxhVar.l = yxh.intToBackoffPolicy(cursorQuery.getInt(i15));
                    columnIndexOrThrow17 = i13;
                    int i16 = columnIndexOrThrow20;
                    rxhVar.m = cursorQuery.getLong(i16);
                    int i17 = columnIndexOrThrow21;
                    rxhVar.n = cursorQuery.getLong(i17);
                    columnIndexOrThrow21 = i17;
                    int i18 = columnIndexOrThrow22;
                    rxhVar.o = cursorQuery.getLong(i18);
                    int i19 = columnIndexOrThrow23;
                    rxhVar.p = cursorQuery.getLong(i19);
                    int i20 = columnIndexOrThrow24;
                    rxhVar.q = cursorQuery.getInt(i20) != 0;
                    int i21 = columnIndexOrThrow25;
                    rxhVar.r = yxh.intToOutOfQuotaPolicy(cursorQuery.getInt(i21));
                    rxhVar.j = lu2Var;
                    arrayList.add(rxhVar);
                    columnIndexOrThrow25 = i21;
                    columnIndexOrThrow2 = i6;
                    columnIndexOrThrow13 = i10;
                    columnIndexOrThrow15 = i9;
                    columnIndexOrThrow16 = i11;
                    columnIndexOrThrow18 = i14;
                    columnIndexOrThrow23 = i19;
                    columnIndexOrThrow9 = i3;
                    columnIndexOrThrow11 = i4;
                    columnIndexOrThrow = i5;
                    columnIndexOrThrow24 = i20;
                    columnIndexOrThrow22 = i18;
                    columnIndexOrThrow3 = i7;
                    columnIndexOrThrow20 = i16;
                    columnIndexOrThrow4 = i12;
                    columnIndexOrThrow19 = i15;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.sxh
    public wwh.a getState(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT state FROM workspec WHERE id=?", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? yxh.intToState(cursorQuery.getInt(0)) : null;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.sxh
    public List<String> getUnfinishedWorkWithName(final String name) {
        osd osdVarAcquire = osd.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (name == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, name);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.sxh
    public List<String> getUnfinishedWorkWithTag(final String tag) {
        osd osdVarAcquire = osd.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (tag == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, tag);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.sxh
    public rxh getWorkSpec(final String id) throws Throwable {
        osd osdVar;
        rxh rxhVar;
        osd osdVarAcquire = osd.acquire("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "required_network_type");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_charging");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow19 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow20 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow21 = ma3.getColumnIndexOrThrow(cursorQuery, "period_start_time");
                int columnIndexOrThrow22 = ma3.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                int columnIndexOrThrow23 = ma3.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                int columnIndexOrThrow24 = ma3.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                int columnIndexOrThrow25 = ma3.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                if (cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(columnIndexOrThrow9);
                    String string2 = cursorQuery.getString(columnIndexOrThrow11);
                    lu2 lu2Var = new lu2();
                    lu2Var.setRequiredNetworkType(yxh.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow)));
                    lu2Var.setRequiresCharging(cursorQuery.getInt(columnIndexOrThrow2) != 0);
                    lu2Var.setRequiresDeviceIdle(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                    lu2Var.setRequiresBatteryNotLow(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    lu2Var.setRequiresStorageNotLow(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                    lu2Var.setTriggerContentUpdateDelay(cursorQuery.getLong(columnIndexOrThrow6));
                    lu2Var.setTriggerMaxContentDelay(cursorQuery.getLong(columnIndexOrThrow7));
                    lu2Var.setContentUriTriggers(yxh.byteArrayToContentUriTriggers(cursorQuery.getBlob(columnIndexOrThrow8)));
                    rxh rxhVar2 = new rxh(string, string2);
                    rxhVar2.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow10));
                    rxhVar2.d = cursorQuery.getString(columnIndexOrThrow12);
                    rxhVar2.e = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow13));
                    rxhVar2.f = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow14));
                    rxhVar2.g = cursorQuery.getLong(columnIndexOrThrow15);
                    rxhVar2.h = cursorQuery.getLong(columnIndexOrThrow16);
                    rxhVar2.i = cursorQuery.getLong(columnIndexOrThrow17);
                    rxhVar2.k = cursorQuery.getInt(columnIndexOrThrow18);
                    rxhVar2.l = yxh.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow19));
                    rxhVar2.m = cursorQuery.getLong(columnIndexOrThrow20);
                    rxhVar2.n = cursorQuery.getLong(columnIndexOrThrow21);
                    rxhVar2.o = cursorQuery.getLong(columnIndexOrThrow22);
                    rxhVar2.p = cursorQuery.getLong(columnIndexOrThrow23);
                    rxhVar2.q = cursorQuery.getInt(columnIndexOrThrow24) != 0;
                    rxhVar2.r = yxh.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow25));
                    rxhVar2.j = lu2Var;
                    rxhVar = rxhVar2;
                } else {
                    rxhVar = null;
                }
                cursorQuery.close();
                osdVar.release();
                return rxhVar;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.sxh
    public List<rxh.b> getWorkSpecIdAndStatesForName(final String name) {
        osd osdVarAcquire = osd.acquire("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (name == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, name);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                rxh.b bVar = new rxh.b();
                bVar.a = cursorQuery.getString(columnIndexOrThrow);
                bVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                arrayList.add(bVar);
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.sxh
    public rxh[] getWorkSpecs(final List<String> ids) throws Throwable {
        osd osdVar;
        StringBuilder sbNewStringBuilder = xkf.newStringBuilder();
        sbNewStringBuilder.append("SELECT ");
        sbNewStringBuilder.append("*");
        sbNewStringBuilder.append(" FROM workspec WHERE id IN (");
        int size = ids.size();
        xkf.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(wja.d);
        osd osdVarAcquire = osd.acquire(sbNewStringBuilder.toString(), size);
        int i2 = 1;
        for (String str : ids) {
            if (str == null) {
                osdVarAcquire.bindNull(i2);
            } else {
                osdVarAcquire.bindString(i2, str);
            }
            i2++;
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "required_network_type");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_charging");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow19 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow20 = ma3.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow21 = ma3.getColumnIndexOrThrow(cursorQuery, "period_start_time");
                int columnIndexOrThrow22 = ma3.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                int columnIndexOrThrow23 = ma3.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                int columnIndexOrThrow24 = ma3.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                int columnIndexOrThrow25 = ma3.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                rxh[] rxhVarArr = new rxh[cursorQuery.getCount()];
                int i3 = 0;
                while (cursorQuery.moveToNext()) {
                    rxh[] rxhVarArr2 = rxhVarArr;
                    String string = cursorQuery.getString(columnIndexOrThrow9);
                    int i4 = columnIndexOrThrow9;
                    String string2 = cursorQuery.getString(columnIndexOrThrow11);
                    int i5 = columnIndexOrThrow11;
                    lu2 lu2Var = new lu2();
                    int i6 = columnIndexOrThrow;
                    lu2Var.setRequiredNetworkType(yxh.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow)));
                    lu2Var.setRequiresCharging(cursorQuery.getInt(columnIndexOrThrow2) != 0);
                    lu2Var.setRequiresDeviceIdle(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                    lu2Var.setRequiresBatteryNotLow(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    lu2Var.setRequiresStorageNotLow(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                    int i7 = columnIndexOrThrow2;
                    int i8 = columnIndexOrThrow3;
                    lu2Var.setTriggerContentUpdateDelay(cursorQuery.getLong(columnIndexOrThrow6));
                    lu2Var.setTriggerMaxContentDelay(cursorQuery.getLong(columnIndexOrThrow7));
                    lu2Var.setContentUriTriggers(yxh.byteArrayToContentUriTriggers(cursorQuery.getBlob(columnIndexOrThrow8)));
                    rxh rxhVar = new rxh(string, string2);
                    rxhVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow10));
                    rxhVar.d = cursorQuery.getString(columnIndexOrThrow12);
                    rxhVar.e = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow13));
                    rxhVar.f = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow14));
                    int i9 = columnIndexOrThrow14;
                    int i10 = columnIndexOrThrow15;
                    rxhVar.g = cursorQuery.getLong(i10);
                    columnIndexOrThrow15 = i10;
                    int i11 = columnIndexOrThrow16;
                    rxhVar.h = cursorQuery.getLong(i11);
                    int i12 = columnIndexOrThrow12;
                    int i13 = columnIndexOrThrow17;
                    rxhVar.i = cursorQuery.getLong(i13);
                    int i14 = columnIndexOrThrow18;
                    rxhVar.k = cursorQuery.getInt(i14);
                    int i15 = columnIndexOrThrow19;
                    rxhVar.l = yxh.intToBackoffPolicy(cursorQuery.getInt(i15));
                    columnIndexOrThrow17 = i13;
                    int i16 = columnIndexOrThrow20;
                    rxhVar.m = cursorQuery.getLong(i16);
                    int i17 = columnIndexOrThrow21;
                    rxhVar.n = cursorQuery.getLong(i17);
                    columnIndexOrThrow21 = i17;
                    int i18 = columnIndexOrThrow22;
                    rxhVar.o = cursorQuery.getLong(i18);
                    columnIndexOrThrow22 = i18;
                    int i19 = columnIndexOrThrow23;
                    rxhVar.p = cursorQuery.getLong(i19);
                    int i20 = columnIndexOrThrow24;
                    rxhVar.q = cursorQuery.getInt(i20) != 0;
                    int i21 = columnIndexOrThrow25;
                    rxhVar.r = yxh.intToOutOfQuotaPolicy(cursorQuery.getInt(i21));
                    rxhVar.j = lu2Var;
                    rxhVarArr2[i3] = rxhVar;
                    i3++;
                    columnIndexOrThrow25 = i21;
                    columnIndexOrThrow2 = i7;
                    columnIndexOrThrow23 = i19;
                    rxhVarArr = rxhVarArr2;
                    columnIndexOrThrow9 = i4;
                    columnIndexOrThrow11 = i5;
                    columnIndexOrThrow = i6;
                    columnIndexOrThrow24 = i20;
                    columnIndexOrThrow14 = i9;
                    columnIndexOrThrow3 = i8;
                    columnIndexOrThrow20 = i16;
                    columnIndexOrThrow12 = i12;
                    columnIndexOrThrow16 = i11;
                    columnIndexOrThrow18 = i14;
                    columnIndexOrThrow19 = i15;
                }
                rxh[] rxhVarArr3 = rxhVarArr;
                cursorQuery.close();
                osdVar.release();
                return rxhVarArr3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.sxh
    public rxh.c getWorkStatusPojoForId(String str) {
        osd osdVarAcquire = osd.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id=?", 1);
        if (str == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            rxh.c cVar = null;
            Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, true, null);
            try {
                int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
                int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                t60<String, ArrayList<String>> t60Var = new t60<>();
                t60<String, ArrayList<androidx.work.b>> t60Var2 = new t60<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var.get(string) == null) {
                            t60Var.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var2.get(string2) == null) {
                            t60Var2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(t60Var);
                __fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                if (cursorQuery.moveToFirst()) {
                    ArrayList<String> arrayList = !cursorQuery.isNull(columnIndexOrThrow) ? t60Var.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList<androidx.work.b> arrayList2 = cursorQuery.isNull(columnIndexOrThrow) ? null : t60Var2.get(cursorQuery.getString(columnIndexOrThrow));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    rxh.c cVar2 = new rxh.c();
                    cVar2.a = cursorQuery.getString(columnIndexOrThrow);
                    cVar2.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                    cVar2.c = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow3));
                    cVar2.d = cursorQuery.getInt(columnIndexOrThrow4);
                    cVar2.e = arrayList;
                    cVar2.f = arrayList2;
                    cVar = cVar2;
                }
                this.a.setTransactionSuccessful();
                cursorQuery.close();
                osdVarAcquire.release();
                this.a.endTransaction();
                return cVar;
            } catch (Throwable th) {
                cursorQuery.close();
                osdVarAcquire.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.a.endTransaction();
            throw th2;
        }
    }

    @Override // defpackage.sxh
    public List<rxh.c> getWorkStatusPojoForIds(final List<String> ids) {
        StringBuilder sbNewStringBuilder = xkf.newStringBuilder();
        sbNewStringBuilder.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = ids.size();
        xkf.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(wja.d);
        osd osdVarAcquire = osd.acquire(sbNewStringBuilder.toString(), size);
        int i2 = 1;
        for (String str : ids) {
            if (str == null) {
                osdVarAcquire.bindNull(i2);
            } else {
                osdVarAcquire.bindString(i2, str);
            }
            i2++;
        }
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, true, null);
            try {
                int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
                int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                t60<String, ArrayList<String>> t60Var = new t60<>();
                t60<String, ArrayList<androidx.work.b>> t60Var2 = new t60<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var.get(string) == null) {
                            t60Var.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var2.get(string2) == null) {
                            t60Var2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(t60Var);
                __fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ArrayList<String> arrayList2 = !cursorQuery.isNull(columnIndexOrThrow) ? t60Var.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<androidx.work.b> arrayList3 = !cursorQuery.isNull(columnIndexOrThrow) ? t60Var2.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    rxh.c cVar = new rxh.c();
                    cVar.a = cursorQuery.getString(columnIndexOrThrow);
                    cVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                    cVar.c = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow3));
                    cVar.d = cursorQuery.getInt(columnIndexOrThrow4);
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                this.a.setTransactionSuccessful();
                cursorQuery.close();
                osdVarAcquire.release();
                this.a.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                cursorQuery.close();
                osdVarAcquire.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.a.endTransaction();
            throw th2;
        }
    }

    @Override // defpackage.sxh
    public List<rxh.c> getWorkStatusPojoForName(final String name) {
        osd osdVarAcquire = osd.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (name == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, name);
        }
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, true, null);
            try {
                int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
                int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                t60<String, ArrayList<String>> t60Var = new t60<>();
                t60<String, ArrayList<androidx.work.b>> t60Var2 = new t60<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var.get(string) == null) {
                            t60Var.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var2.get(string2) == null) {
                            t60Var2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(t60Var);
                __fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ArrayList<String> arrayList2 = !cursorQuery.isNull(columnIndexOrThrow) ? t60Var.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<androidx.work.b> arrayList3 = !cursorQuery.isNull(columnIndexOrThrow) ? t60Var2.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    rxh.c cVar = new rxh.c();
                    cVar.a = cursorQuery.getString(columnIndexOrThrow);
                    cVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                    cVar.c = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow3));
                    cVar.d = cursorQuery.getInt(columnIndexOrThrow4);
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                this.a.setTransactionSuccessful();
                cursorQuery.close();
                osdVarAcquire.release();
                this.a.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                cursorQuery.close();
                osdVarAcquire.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.a.endTransaction();
            throw th2;
        }
    }

    @Override // defpackage.sxh
    public List<rxh.c> getWorkStatusPojoForTag(final String tag) {
        osd osdVarAcquire = osd.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (tag == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, tag);
        }
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, true, null);
            try {
                int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "output");
                int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                t60<String, ArrayList<String>> t60Var = new t60<>();
                t60<String, ArrayList<androidx.work.b>> t60Var2 = new t60<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var.get(string) == null) {
                            t60Var.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        if (t60Var2.get(string2) == null) {
                            t60Var2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(t60Var);
                __fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ArrayList<String> arrayList2 = !cursorQuery.isNull(columnIndexOrThrow) ? t60Var.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<androidx.work.b> arrayList3 = !cursorQuery.isNull(columnIndexOrThrow) ? t60Var2.get(cursorQuery.getString(columnIndexOrThrow)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    rxh.c cVar = new rxh.c();
                    cVar.a = cursorQuery.getString(columnIndexOrThrow);
                    cVar.b = yxh.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                    cVar.c = androidx.work.b.fromByteArray(cursorQuery.getBlob(columnIndexOrThrow3));
                    cVar.d = cursorQuery.getInt(columnIndexOrThrow4);
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                this.a.setTransactionSuccessful();
                cursorQuery.close();
                osdVarAcquire.release();
                this.a.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                cursorQuery.close();
                osdVarAcquire.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.a.endTransaction();
            throw th2;
        }
    }

    @Override // defpackage.sxh
    public q<List<rxh.c>> getWorkStatusPojoLiveDataForIds(final List<String> ids) {
        StringBuilder sbNewStringBuilder = xkf.newStringBuilder();
        sbNewStringBuilder.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = ids.size();
        xkf.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(wja.d);
        osd osdVarAcquire = osd.acquire(sbNewStringBuilder.toString(), size);
        int i2 = 1;
        for (String str : ids) {
            if (str == null) {
                osdVarAcquire.bindNull(i2);
            } else {
                osdVarAcquire.bindString(i2, str);
            }
            i2++;
        }
        return this.a.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new b(osdVarAcquire));
    }

    @Override // defpackage.sxh
    public q<List<rxh.c>> getWorkStatusPojoLiveDataForName(final String name) {
        osd osdVarAcquire = osd.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (name == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, name);
        }
        return this.a.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new d(osdVarAcquire));
    }

    @Override // defpackage.sxh
    public q<List<rxh.c>> getWorkStatusPojoLiveDataForTag(final String tag) {
        osd osdVarAcquire = osd.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (tag == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, tag);
        }
        return this.a.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new c(osdVarAcquire));
    }

    @Override // defpackage.sxh
    public boolean hasUnfinishedWork() {
        boolean z = false;
        osd osdVarAcquire = osd.acquire("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) != 0) {
                z = true;
            }
            return z;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.sxh
    public int incrementWorkSpecRunAttemptCount(final String id) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.f.acquire();
        if (id == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, id);
        }
        this.a.beginTransaction();
        try {
            int iExecuteUpdateDelete = grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.a.endTransaction();
            this.f.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public void insertWorkSpec(final rxh workSpec) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(workSpec);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.sxh
    public int markWorkSpecScheduled(final String id, final long startTime) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.h.acquire();
        grfVarAcquire.bindLong(1, startTime);
        if (id == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, id);
        }
        this.a.beginTransaction();
        try {
            int iExecuteUpdateDelete = grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.a.endTransaction();
            this.h.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.j.acquire();
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.j.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public int resetScheduledState() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.i.acquire();
        this.a.beginTransaction();
        try {
            int iExecuteUpdateDelete = grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.a.endTransaction();
            this.i.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public int resetWorkSpecRunAttemptCount(final String id) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.g.acquire();
        if (id == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, id);
        }
        this.a.beginTransaction();
        try {
            int iExecuteUpdateDelete = grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.a.endTransaction();
            this.g.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public void setOutput(final String id, final androidx.work.b output) throws Throwable {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.d.acquire();
        byte[] byteArrayInternal = androidx.work.b.toByteArrayInternal(output);
        if (byteArrayInternal == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindBlob(1, byteArrayInternal);
        }
        if (id == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, id);
        }
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public void setPeriodStartTime(final String id, final long periodStartTime) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.e.acquire();
        grfVarAcquire.bindLong(1, periodStartTime);
        if (id == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, id);
        }
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.e.release(grfVarAcquire);
        }
    }

    @Override // defpackage.sxh
    public int setState(final wwh.a state, final String... ids) {
        this.a.assertNotSuspendingTransaction();
        StringBuilder sbNewStringBuilder = xkf.newStringBuilder();
        sbNewStringBuilder.append("UPDATE workspec SET state=");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" WHERE id IN (");
        xkf.appendPlaceholders(sbNewStringBuilder, ids.length);
        sbNewStringBuilder.append(wja.d);
        grf grfVarCompileStatement = this.a.compileStatement(sbNewStringBuilder.toString());
        grfVarCompileStatement.bindLong(1, yxh.stateToInt(state));
        int i2 = 2;
        for (String str : ids) {
            if (str == null) {
                grfVarCompileStatement.bindNull(i2);
            } else {
                grfVarCompileStatement.bindString(i2, str);
            }
            i2++;
        }
        this.a.beginTransaction();
        try {
            int iExecuteUpdateDelete = grfVarCompileStatement.executeUpdateDelete();
            this.a.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.a.endTransaction();
        }
    }
}
