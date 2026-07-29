package defpackage;

import android.database.Cursor;
import androidx.lifecycle.q;
import androidx.work.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class n7d implements m7d {
    public final lsd a;

    public class a implements Callable<List<rxh.c>> {
        public final /* synthetic */ erf a;

        public a(final erf val$_internalQuery) {
            this.a = val$_internalQuery;
        }

        @Override // java.util.concurrent.Callable
        public List<rxh.c> call() throws Exception {
            Cursor cursorQuery = zd3.query(n7d.this.a, this.a, true, null);
            try {
                int columnIndex = ma3.getColumnIndex(cursorQuery, "id");
                int columnIndex2 = ma3.getColumnIndex(cursorQuery, androidx.media3.exoplayer.offline.a.n);
                int columnIndex3 = ma3.getColumnIndex(cursorQuery, "output");
                int columnIndex4 = ma3.getColumnIndex(cursorQuery, "run_attempt_count");
                t60 t60Var = new t60();
                t60 t60Var2 = new t60();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndex)) {
                        String string = cursorQuery.getString(columnIndex);
                        if (((ArrayList) t60Var.get(string)) == null) {
                            t60Var.put(string, new ArrayList());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndex)) {
                        String string2 = cursorQuery.getString(columnIndex);
                        if (((ArrayList) t60Var2.get(string2)) == null) {
                            t60Var2.put(string2, new ArrayList());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                n7d.this.__fetchRelationshipWorkTagAsjavaLangString(t60Var);
                n7d.this.__fetchRelationshipWorkProgressAsandroidxWorkData(t60Var2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ArrayList arrayList2 = !cursorQuery.isNull(columnIndex) ? (ArrayList) t60Var.get(cursorQuery.getString(columnIndex)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !cursorQuery.isNull(columnIndex) ? (ArrayList) t60Var2.get(cursorQuery.getString(columnIndex)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    rxh.c cVar = new rxh.c();
                    if (columnIndex != -1) {
                        cVar.a = cursorQuery.getString(columnIndex);
                    }
                    if (columnIndex2 != -1) {
                        cVar.b = yxh.intToState(cursorQuery.getInt(columnIndex2));
                    }
                    if (columnIndex3 != -1) {
                        cVar.c = b.fromByteArray(cursorQuery.getBlob(columnIndex3));
                    }
                    if (columnIndex4 != -1) {
                        cVar.d = cursorQuery.getInt(columnIndex4);
                    }
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                return arrayList;
            } finally {
                cursorQuery.close();
            }
        }
    }

    public n7d(lsd __db) {
        this.a = __db;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(final t60<String, ArrayList<b>> _map) {
        ArrayList<b> arrayList;
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            t60<String, ArrayList<b>> t60Var = new t60<>(999);
            int size = _map.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                t60Var.put(_map.keyAt(i), _map.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    __fetchRelationshipWorkProgressAsandroidxWorkData(t60Var);
                    t60Var = new t60<>(999);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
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
        int i3 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                osdVarAcquire.bindNull(i3);
            } else {
                osdVarAcquire.bindString(i3, str);
            }
            i3++;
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
                    arrayList.add(b.fromByteArray(cursorQuery.getBlob(0)));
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
            int i = 0;
            int i2 = 0;
            while (i < size) {
                t60Var.put(_map.keyAt(i), _map.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    __fetchRelationshipWorkTagAsjavaLangString(t60Var);
                    t60Var = new t60<>(999);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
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
        int i3 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                osdVarAcquire.bindNull(i3);
            } else {
                osdVarAcquire.bindString(i3, str);
            }
            i3++;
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

    @Override // defpackage.m7d
    public List<rxh.c> getWorkInfoPojos(final erf query) {
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, query, true, null);
        try {
            int columnIndex = ma3.getColumnIndex(cursorQuery, "id");
            int columnIndex2 = ma3.getColumnIndex(cursorQuery, androidx.media3.exoplayer.offline.a.n);
            int columnIndex3 = ma3.getColumnIndex(cursorQuery, "output");
            int columnIndex4 = ma3.getColumnIndex(cursorQuery, "run_attempt_count");
            t60<String, ArrayList<String>> t60Var = new t60<>();
            t60<String, ArrayList<b>> t60Var2 = new t60<>();
            while (cursorQuery.moveToNext()) {
                if (!cursorQuery.isNull(columnIndex)) {
                    String string = cursorQuery.getString(columnIndex);
                    if (t60Var.get(string) == null) {
                        t60Var.put(string, new ArrayList<>());
                    }
                }
                if (!cursorQuery.isNull(columnIndex)) {
                    String string2 = cursorQuery.getString(columnIndex);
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
                ArrayList<String> arrayList2 = !cursorQuery.isNull(columnIndex) ? t60Var.get(cursorQuery.getString(columnIndex)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<b> arrayList3 = !cursorQuery.isNull(columnIndex) ? t60Var2.get(cursorQuery.getString(columnIndex)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                rxh.c cVar = new rxh.c();
                if (columnIndex != -1) {
                    cVar.a = cursorQuery.getString(columnIndex);
                }
                if (columnIndex2 != -1) {
                    cVar.b = yxh.intToState(cursorQuery.getInt(columnIndex2));
                }
                if (columnIndex3 != -1) {
                    cVar.c = b.fromByteArray(cursorQuery.getBlob(columnIndex3));
                }
                if (columnIndex4 != -1) {
                    cVar.d = cursorQuery.getInt(columnIndex4);
                }
                cVar.e = arrayList2;
                cVar.f = arrayList3;
                arrayList.add(cVar);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
        }
    }

    @Override // defpackage.m7d
    public q<List<rxh.c>> getWorkInfoPojosLiveData(final erf query) {
        return this.a.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new a(query));
    }
}
