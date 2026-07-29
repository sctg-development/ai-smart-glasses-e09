package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@p3f
@ayh
public class dzd implements ky4, zsf, q12 {
    public static final int C = 50;
    public static final it4 F = it4.of("proto");
    public static final String f = "SQLiteEventStore";
    public static final int m = 16;
    public final n7e a;
    public final t22 b;
    public final t22 c;
    public final ly4 d;
    public final b0d<String> e;

    public interface b<T, U> {
        U apply(T t);
    }

    public static class c {
        public final String a;
        public final String b;

        private c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public interface d<T> {
        T produce();
    }

    @ip7
    public dzd(@joh t22 t22Var, @dia t22 t22Var2, ly4 ly4Var, n7e n7eVar, @dsa("PACKAGE_NAME") b0d<String> b0dVar) {
        this.a = n7eVar;
        this.b = t22Var;
        this.c = t22Var2;
        this.d = ly4Var;
        this.e = b0dVar;
    }

    @mkh
    public static <T> T D(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private w49.b convertToReason(int i) {
        w49.b bVar = w49.b.REASON_UNKNOWN;
        if (i == bVar.getNumber()) {
            return bVar;
        }
        w49.b bVar2 = w49.b.MESSAGE_TOO_OLD;
        if (i == bVar2.getNumber()) {
            return bVar2;
        }
        w49.b bVar3 = w49.b.CACHE_FULL;
        if (i == bVar3.getNumber()) {
            return bVar3;
        }
        w49.b bVar4 = w49.b.PAYLOAD_TOO_BIG;
        if (i == bVar4.getNumber()) {
            return bVar4;
        }
        w49.b bVar5 = w49.b.MAX_RETRIES_REACHED;
        if (i == bVar5.getNumber()) {
            return bVar5;
        }
        w49.b bVar6 = w49.b.INVALID_PAYLOD;
        if (i == bVar6.getNumber()) {
            return bVar6;
        }
        w49.b bVar7 = w49.b.SERVER_ERROR;
        if (i == bVar7.getNumber()) {
            return bVar7;
        }
        l69.d(f, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return bVar;
    }

    private void ensureBeginTransaction(final SQLiteDatabase sQLiteDatabase) {
        retryIfDbLocked(new d() { // from class: vyd
            @Override // dzd.d
            public final Object produce() {
                return dzd.lambda$ensureBeginTransaction$24(sQLiteDatabase);
            }
        }, new b() { // from class: wyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$ensureBeginTransaction$25((Throwable) obj);
            }
        });
    }

    private long ensureTransportContext(SQLiteDatabase sQLiteDatabase, mqg mqgVar) {
        Long transportContextId = getTransportContextId(sQLiteDatabase, mqgVar);
        if (transportContextId != null) {
            return transportContextId.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", mqgVar.getBackendName());
        contentValues.put("priority", Integer.valueOf(kuc.toInt(mqgVar.getPriority())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (mqgVar.getExtras() != null) {
            contentValues.put("extras", Base64.encodeToString(mqgVar.getExtras(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private bv6 getGlobalMetrics() {
        return bv6.newBuilder().setStorageMetrics(aif.newBuilder().setCurrentCacheSizeBytes(A()).setMaxCacheSizeBytes(ly4.f.f()).build()).build();
    }

    private long getPageCount() {
        return B().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long getPageSize() {
        return B().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private xbg getTimeWindow() {
        final long time = this.b.getTime();
        return (xbg) C(new b() { // from class: ryd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$getTimeWindow$22(time, (SQLiteDatabase) obj);
            }
        });
    }

    @l1b
    private Long getTransportContextId(SQLiteDatabase sQLiteDatabase, mqg mqgVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(mqgVar.getBackendName(), String.valueOf(kuc.toInt(mqgVar.getPriority()))));
        if (mqgVar.getExtras() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(mqgVar.getExtras(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) D(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: dyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$getTransportContextId$2((Cursor) obj);
            }
        });
    }

    private boolean isStorageAtLimit() {
        return getPageCount() * getPageSize() >= this.d.f();
    }

    private List<h9c> join(List<h9c> list, Map<Long, Set<c>> map) {
        ListIterator<h9c> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            h9c next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.getId()))) {
                ux4.a builder = next.getEvent().toBuilder();
                for (c cVar : map.get(Long.valueOf(next.getId()))) {
                    builder.addMetadata(cVar.a, cVar.b);
                }
                listIterator.set(h9c.create(next.getId(), next.getTransportContext(), builder.build()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$cleanUp$11(Cursor cursor) {
        while (cursor.moveToNext()) {
            recordLogEventDropped(cursor.getInt(0), w49.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$cleanUp$12(long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j)};
        D(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: uyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$cleanUp$11((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$clearDb$13(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("events", null, new String[0]);
        sQLiteDatabase.delete("transport_contexts", null, new String[0]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$ensureBeginTransaction$24(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$ensureBeginTransaction$25(Throwable th) {
        throw new ysf("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase lambda$getDb$0(Throwable th) {
        throw new ysf("Timed out while trying to open db.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getNextCallTime$5(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ xbg lambda$getTimeWindow$21(long j, Cursor cursor) {
        cursor.moveToNext();
        return xbg.newBuilder().setStartMs(cursor.getLong(0)).setEndMs(j).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ xbg lambda$getTimeWindow$22(final long j, SQLiteDatabase sQLiteDatabase) {
        return (xbg) D(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: tyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$getTimeWindow$21(j, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getTransportContextId$2(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$hasPendingEventsFor$6(mqg mqgVar, SQLiteDatabase sQLiteDatabase) {
        Long transportContextId = getTransportContextId(sQLiteDatabase, mqgVar);
        return transportContextId == null ? Boolean.FALSE : (Boolean) D(B().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{transportContextId.toString()}), new b() { // from class: xyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$loadActiveContexts$10(SQLiteDatabase sQLiteDatabase) {
        return (List) D(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: oyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$loadActiveContexts$9((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$loadActiveContexts$9(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(mqg.builder().setBackendName(cursor.getString(1)).setPriority(kuc.valueOf(cursor.getInt(2))).setExtras(maybeBase64Decode(cursor.getString(3))).build());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$loadBatch$8(mqg mqgVar, SQLiteDatabase sQLiteDatabase) {
        List<h9c> listLoadEvents = loadEvents(sQLiteDatabase, mqgVar, this.d.d());
        for (guc gucVar : guc.values()) {
            if (gucVar != mqgVar.getPriority()) {
                int iD = this.d.d() - listLoadEvents.size();
                if (iD <= 0) {
                    break;
                }
                listLoadEvents.addAll(loadEvents(sQLiteDatabase, mqgVar.withPriority(gucVar), iD));
            }
        }
        return join(listLoadEvents, loadMetadata(sQLiteDatabase, listLoadEvents));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u12 lambda$loadClientMetrics$19(Map map, u12.a aVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            w49.b bVarConvertToReason = convertToReason(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(w49.newBuilder().setReason(bVarConvertToReason).setEventsDroppedCount(j).build());
        }
        populateLogSourcesMetrics(aVar, map);
        return aVar.setWindow(getTimeWindow()).setGlobalMetrics(getGlobalMetrics()).setAppNamespace(this.e.get()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u12 lambda$loadClientMetrics$20(String str, final Map map, final u12.a aVar, SQLiteDatabase sQLiteDatabase) {
        return (u12) D(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: hyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$loadClientMetrics$19(map, aVar, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$loadEvents$14(List list, mqg mqgVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            ux4.a uptimeMillis = ux4.builder().setTransportName(cursor.getString(1)).setEventMillis(cursor.getLong(2)).setUptimeMillis(cursor.getLong(3));
            if (z) {
                uptimeMillis.setEncodedPayload(new ct4(toEncoding(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                uptimeMillis.setEncodedPayload(new ct4(toEncoding(cursor.getString(4)), readPayload(j)));
            }
            if (!cursor.isNull(6)) {
                uptimeMillis.setCode(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                uptimeMillis.setProductId(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                uptimeMillis.setPseudonymousId(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                uptimeMillis.setExperimentIdsClear(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                uptimeMillis.setExperimentIdsEncrypted(cursor.getBlob(11));
            }
            list.add(h9c.create(j, mqgVar, uptimeMillis.build()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$loadMetadata$16(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$persist$1(ux4 ux4Var, mqg mqgVar, SQLiteDatabase sQLiteDatabase) {
        if (isStorageAtLimit()) {
            recordLogEventDropped(1L, w49.b.CACHE_FULL, ux4Var.getTransportName());
            return -1L;
        }
        long jEnsureTransportContext = ensureTransportContext(sQLiteDatabase, mqgVar);
        int iE = this.d.e();
        byte[] bytes = ux4Var.getEncodedPayload().getBytes();
        boolean z = bytes.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jEnsureTransportContext));
        contentValues.put("transport_name", ux4Var.getTransportName());
        contentValues.put("timestamp_ms", Long.valueOf(ux4Var.getEventMillis()));
        contentValues.put("uptime_ms", Long.valueOf(ux4Var.getUptimeMillis()));
        contentValues.put("payload_encoding", ux4Var.getEncodedPayload().getEncoding().getName());
        contentValues.put(ax4.e, ux4Var.getCode());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bytes : new byte[0]);
        contentValues.put("product_id", ux4Var.getProductId());
        contentValues.put("pseudonymous_id", ux4Var.getPseudonymousId());
        contentValues.put("experiment_ids_clear_blob", ux4Var.getExperimentIdsClear());
        contentValues.put("experiment_ids_encrypted_blob", ux4Var.getExperimentIdsEncrypted());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bytes.length) / ((double) iE));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bytes, (i - 1) * iE, Math.min(i * iE, bytes.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : ux4Var.getMetadata().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$readPayload$15(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$recordFailure$3(Cursor cursor) {
        while (cursor.moveToNext()) {
            recordLogEventDropped(cursor.getInt(0), w49.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$recordFailure$4(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        D(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: czd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$recordFailure$3((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$recordLogEventDropped$17(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$recordLogEventDropped$18(String str, w49.b bVar, long j, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) D(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new b() { // from class: eyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$recordLogEventDropped$17((Cursor) obj);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$recordNextCallTime$7(long j, mqg mqgVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{mqgVar.getBackendName(), String.valueOf(kuc.toInt(mqgVar.getPriority()))}) < 1) {
            contentValues.put("backend_name", mqgVar.getBackendName());
            contentValues.put("priority", Integer.valueOf(kuc.toInt(mqgVar.getPriority())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$resetClientMetrics$23(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.b.getTime()).execute();
        return null;
    }

    private List<h9c> loadEvents(SQLiteDatabase sQLiteDatabase, final mqg mqgVar, int i) {
        final ArrayList arrayList = new ArrayList();
        Long transportContextId = getTransportContextId(sQLiteDatabase, mqgVar);
        if (transportContextId == null) {
            return arrayList;
        }
        D(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", ax4.e, "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{transportContextId.toString()}, null, null, null, String.valueOf(i)), new b() { // from class: cyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$loadEvents$14(arrayList, mqgVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map<Long, Set<c>> loadMetadata(SQLiteDatabase sQLiteDatabase, List<h9c> list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).getId());
            if (i < list.size() - 1) {
                sb.append(g2.g);
            }
        }
        sb.append(')');
        D(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: kyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$loadMetadata$16(map, (Cursor) obj);
            }
        });
        return map;
    }

    private static byte[] maybeBase64Decode(@l1b String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void populateLogSourcesMetrics(u12.a aVar, Map<String, List<w49>> map) {
        for (Map.Entry<String, List<w49>> entry : map.entrySet()) {
            aVar.addLogSourceMetrics(j59.newBuilder().setLogSource(entry.getKey()).setLogEventDroppedList(entry.getValue()).build());
        }
    }

    private byte[] readPayload(long j) {
        return (byte[]) D(B().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: pyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$readPayload$15((Cursor) obj);
            }
        });
    }

    private <T> T retryIfDbLocked(d<T> dVar, b<Throwable, T> bVar) {
        long time = this.c.getTime();
        while (true) {
            try {
                return dVar.produce();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.c.getTime() >= ((long) this.d.b()) + time) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static it4 toEncoding(@l1b String str) {
        return str == null ? F : it4.of(str);
    }

    private static String toIdList(Iterable<h9c> iterable) {
        StringBuilder sb = new StringBuilder(wja.c);
        Iterator<h9c> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getId());
            if (it.hasNext()) {
                sb.append(g2.g);
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @mkh
    public long A() {
        return getPageCount() * getPageSize();
    }

    @mkh
    public SQLiteDatabase B() {
        final n7e n7eVar = this.a;
        Objects.requireNonNull(n7eVar);
        return (SQLiteDatabase) retryIfDbLocked(new d() { // from class: azd
            @Override // dzd.d
            public final Object produce() {
                return n7eVar.getWritableDatabase();
            }
        }, new b() { // from class: bzd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$getDb$0((Throwable) obj);
            }
        });
    }

    @mkh
    public <T> T C(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseB = B();
        sQLiteDatabaseB.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseB);
            sQLiteDatabaseB.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseB.endTransaction();
        }
    }

    @Override // defpackage.ky4
    public int cleanUp() {
        final long time = this.b.getTime() - this.d.c();
        return ((Integer) C(new b() { // from class: lyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$cleanUp$12(time, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @fpd({fpd.a.TESTS})
    public void clearDb() {
        C(new b() { // from class: yyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$clearDb$13((SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.ky4
    public long getNextCallTime(mqg mqgVar) {
        return ((Long) D(B().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{mqgVar.getBackendName(), String.valueOf(kuc.toInt(mqgVar.getPriority()))}), new b() { // from class: syd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$getNextCallTime$5((Cursor) obj);
            }
        })).longValue();
    }

    @Override // defpackage.ky4
    public boolean hasPendingEventsFor(final mqg mqgVar) {
        return ((Boolean) C(new b() { // from class: gyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$hasPendingEventsFor$6(mqgVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // defpackage.ky4
    public Iterable<mqg> loadActiveContexts() {
        return (Iterable) C(new b() { // from class: qyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$loadActiveContexts$10((SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.ky4
    public Iterable<h9c> loadBatch(final mqg mqgVar) {
        return (Iterable) C(new b() { // from class: zyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$loadBatch$8(mqgVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.q12
    public u12 loadClientMetrics() {
        final u12.a aVarNewBuilder = u12.newBuilder();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (u12) C(new b() { // from class: byd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$loadClientMetrics$20(str, map, aVarNewBuilder, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.ky4
    @l1b
    public h9c persist(final mqg mqgVar, final ux4 ux4Var) {
        l69.d(f, "Storing event with priority=%s, name=%s for destination %s", mqgVar.getPriority(), ux4Var.getTransportName(), mqgVar.getBackendName());
        long jLongValue = ((Long) C(new b() { // from class: fyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$persist$1(ux4Var, mqgVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return h9c.create(jLongValue, mqgVar, ux4Var);
    }

    @Override // defpackage.ky4
    public void recordFailure(Iterable<h9c> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + toIdList(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            C(new b() { // from class: myd
                @Override // dzd.b
                public final Object apply(Object obj) {
                    return this.a.lambda$recordFailure$4(str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // defpackage.q12
    public void recordLogEventDropped(final long j, final w49.b bVar, final String str) {
        C(new b() { // from class: nyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$recordLogEventDropped$18(str, bVar, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.ky4
    public void recordNextCallTime(final mqg mqgVar, final long j) {
        C(new b() { // from class: iyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return dzd.lambda$recordNextCallTime$7(j, mqgVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.ky4
    public void recordSuccess(Iterable<h9c> iterable) {
        if (iterable.iterator().hasNext()) {
            B().compileStatement("DELETE FROM events WHERE _id in " + toIdList(iterable)).execute();
        }
    }

    @Override // defpackage.q12
    public void resetClientMetrics() {
        C(new b() { // from class: jyd
            @Override // dzd.b
            public final Object apply(Object obj) {
                return this.a.lambda$resetClientMetrics$23((SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.zsf
    public <T> T runCriticalSection(zsf.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseB = B();
        ensureBeginTransaction(sQLiteDatabaseB);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseB.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseB.endTransaction();
        }
    }
}
