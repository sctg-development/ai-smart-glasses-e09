package com.eyevue.glassapp.database.alarmclock;

import android.database.Cursor;
import com.eyevue.glassapp.services.AlarmReceiver;
import defpackage.fre;
import defpackage.grf;
import defpackage.gv4;
import defpackage.lsd;
import defpackage.ma3;
import defpackage.osd;
import defpackage.zd3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AlarmClockMessageDao_Impl implements AlarmClockMessageDao {
    private final lsd __db;
    private final gv4<AlarmClockMessage> __insertionAdapterOfAlarmClockMessage;
    private final fre __preparedStmtOfDeleteAll;
    private final fre __preparedStmtOfDeleteSelect;
    private final fre __preparedStmtOfDeleteSelectData;
    private final fre __preparedStmtOfUpdateOutOfTimeByAlarmTime;
    private final fre __preparedStmtOfUpdateTimeByAlarmTime;

    public AlarmClockMessageDao_Impl(lsd __db) {
        this.__db = __db;
        this.__insertionAdapterOfAlarmClockMessage = new gv4<AlarmClockMessage>(__db) { // from class: com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao_Impl.1
            @Override // defpackage.fre
            public String createQuery() {
                return "INSERT OR REPLACE INTO `AlarmClock` (`id`,`alarmDescription`,`alarmTitle`,`alarmTime`,`alarmRepeat`,`isSyncCalendar`,`isOutOfTime`,`isOpen`,`createTime`,`calendarId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            }

            @Override // defpackage.gv4
            public void bind(grf grfVar, AlarmClockMessage alarmClockMessage) {
                grfVar.bindLong(1, alarmClockMessage.getId());
                if (alarmClockMessage.getAlarmDescription() == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, alarmClockMessage.getAlarmDescription());
                }
                if (alarmClockMessage.getAlarmTitle() == null) {
                    grfVar.bindNull(3);
                } else {
                    grfVar.bindString(3, alarmClockMessage.getAlarmTitle());
                }
                grfVar.bindLong(4, alarmClockMessage.getAlarmTime());
                grfVar.bindLong(5, alarmClockMessage.getAlarmRepeat());
                grfVar.bindLong(6, alarmClockMessage.isSyncCalendar() ? 1L : 0L);
                grfVar.bindLong(7, alarmClockMessage.isOutOfTime() ? 1L : 0L);
                grfVar.bindLong(8, alarmClockMessage.isOpen() ? 1L : 0L);
                grfVar.bindLong(9, alarmClockMessage.getCreateTime());
                grfVar.bindLong(10, alarmClockMessage.getCalendarId());
            }
        };
        this.__preparedStmtOfDeleteSelectData = new fre(__db) { // from class: com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao_Impl.2
            @Override // defpackage.fre
            public String createQuery() {
                return "DELETE FROM AlarmClock WHERE createTime = ?";
            }
        };
        this.__preparedStmtOfDeleteSelect = new fre(__db) { // from class: com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao_Impl.3
            @Override // defpackage.fre
            public String createQuery() {
                return "DELETE FROM AlarmClock WHERE alarmTime = ? AND id = ?";
            }
        };
        this.__preparedStmtOfUpdateOutOfTimeByAlarmTime = new fre(__db) { // from class: com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao_Impl.4
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE AlarmClock SET isOutOfTime = 1 , isOpen = 0 WHERE alarmTime = ? AND id = ?";
            }
        };
        this.__preparedStmtOfUpdateTimeByAlarmTime = new fre(__db) { // from class: com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao_Impl.5
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE AlarmClock SET alarmTime = ?, alarmDescription = ?, alarmRepeat = ?, isSyncCalendar = ?, calendarId =?, isOpen = ?, isOutOfTime = ? WHERE alarmTime = ? AND id = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new fre(__db) { // from class: com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao_Impl.6
            @Override // defpackage.fre
            public String createQuery() {
                return "DELETE FROM AlarmClock";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public void deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public void deleteSelect(final int id, final long alarmTime) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfDeleteSelect.acquire();
        grfVarAcquire.bindLong(1, alarmTime);
        grfVarAcquire.bindLong(2, id);
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteSelect.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public void deleteSelectData(final long createTime) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfDeleteSelectData.acquire();
        grfVarAcquire.bindLong(1, createTime);
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteSelectData.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public AlarmClockMessage findByResult(long j) {
        osd osdVarAcquire = osd.acquire("SELECT * FROM AlarmClock WHERE alarmTime = ?", 1);
        osdVarAcquire.bindLong(1, j);
        this.__db.assertNotSuspendingTransaction();
        AlarmClockMessage alarmClockMessage = null;
        String string = null;
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmDescription");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTitle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTime");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmRepeat");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "isSyncCalendar");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "isOutOfTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "isOpen");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, AlarmReceiver.e);
            if (cursorQuery.moveToFirst()) {
                AlarmClockMessage alarmClockMessage2 = new AlarmClockMessage();
                alarmClockMessage2.setId(cursorQuery.getInt(columnIndexOrThrow));
                alarmClockMessage2.setAlarmDescription(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                    string = cursorQuery.getString(columnIndexOrThrow3);
                }
                alarmClockMessage2.setAlarmTitle(string);
                alarmClockMessage2.setAlarmTime(cursorQuery.getLong(columnIndexOrThrow4));
                alarmClockMessage2.setAlarmRepeat(cursorQuery.getInt(columnIndexOrThrow5));
                alarmClockMessage2.setSyncCalendar(cursorQuery.getInt(columnIndexOrThrow6) != 0);
                alarmClockMessage2.setOutOfTime(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                alarmClockMessage2.setOpen(cursorQuery.getInt(columnIndexOrThrow8) != 0);
                alarmClockMessage2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow9));
                alarmClockMessage2.setCalendarId(cursorQuery.getLong(columnIndexOrThrow10));
                alarmClockMessage = alarmClockMessage2;
            }
            return alarmClockMessage;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public List<AlarmClockMessage> findByResultList(final long alarmTime) {
        osd osdVarAcquire = osd.acquire("SELECT * FROM AlarmClock WHERE alarmTime = ?", 1);
        osdVarAcquire.bindLong(1, alarmTime);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmDescription");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTitle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTime");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmRepeat");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "isSyncCalendar");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "isOutOfTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "isOpen");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, AlarmReceiver.e);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AlarmClockMessage alarmClockMessage = new AlarmClockMessage();
                alarmClockMessage.setId(cursorQuery.getInt(columnIndexOrThrow));
                alarmClockMessage.setAlarmDescription(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                alarmClockMessage.setAlarmTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                int i = columnIndexOrThrow;
                alarmClockMessage.setAlarmTime(cursorQuery.getLong(columnIndexOrThrow4));
                alarmClockMessage.setAlarmRepeat(cursorQuery.getInt(columnIndexOrThrow5));
                alarmClockMessage.setSyncCalendar(cursorQuery.getInt(columnIndexOrThrow6) != 0);
                alarmClockMessage.setOutOfTime(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                alarmClockMessage.setOpen(cursorQuery.getInt(columnIndexOrThrow8) != 0);
                alarmClockMessage.setCreateTime(cursorQuery.getLong(columnIndexOrThrow9));
                alarmClockMessage.setCalendarId(cursorQuery.getLong(columnIndexOrThrow10));
                arrayList.add(alarmClockMessage);
                columnIndexOrThrow = i;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public List<AlarmClockMessage> getAll() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM AlarmClock", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmDescription");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTitle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTime");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmRepeat");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "isSyncCalendar");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "isOutOfTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "isOpen");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, AlarmReceiver.e);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AlarmClockMessage alarmClockMessage = new AlarmClockMessage();
                alarmClockMessage.setId(cursorQuery.getInt(columnIndexOrThrow));
                alarmClockMessage.setAlarmDescription(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                alarmClockMessage.setAlarmTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                int i = columnIndexOrThrow;
                alarmClockMessage.setAlarmTime(cursorQuery.getLong(columnIndexOrThrow4));
                alarmClockMessage.setAlarmRepeat(cursorQuery.getInt(columnIndexOrThrow5));
                boolean z = true;
                alarmClockMessage.setSyncCalendar(cursorQuery.getInt(columnIndexOrThrow6) != 0);
                alarmClockMessage.setOutOfTime(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                if (cursorQuery.getInt(columnIndexOrThrow8) == 0) {
                    z = false;
                }
                alarmClockMessage.setOpen(z);
                alarmClockMessage.setCreateTime(cursorQuery.getLong(columnIndexOrThrow9));
                alarmClockMessage.setCalendarId(cursorQuery.getLong(columnIndexOrThrow10));
                arrayList.add(alarmClockMessage);
                columnIndexOrThrow = i;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public List<AlarmClockMessage> getLatestTen() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM AlarmClock ORDER BY alarmTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmDescription");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTitle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTime");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmRepeat");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "isSyncCalendar");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "isOutOfTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "isOpen");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, AlarmReceiver.e);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AlarmClockMessage alarmClockMessage = new AlarmClockMessage();
                alarmClockMessage.setId(cursorQuery.getInt(columnIndexOrThrow));
                alarmClockMessage.setAlarmDescription(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                alarmClockMessage.setAlarmTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                int i = columnIndexOrThrow;
                alarmClockMessage.setAlarmTime(cursorQuery.getLong(columnIndexOrThrow4));
                alarmClockMessage.setAlarmRepeat(cursorQuery.getInt(columnIndexOrThrow5));
                boolean z = true;
                alarmClockMessage.setSyncCalendar(cursorQuery.getInt(columnIndexOrThrow6) != 0);
                alarmClockMessage.setOutOfTime(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                if (cursorQuery.getInt(columnIndexOrThrow8) == 0) {
                    z = false;
                }
                alarmClockMessage.setOpen(z);
                alarmClockMessage.setCreateTime(cursorQuery.getLong(columnIndexOrThrow9));
                alarmClockMessage.setCalendarId(cursorQuery.getLong(columnIndexOrThrow10));
                arrayList.add(alarmClockMessage);
                columnIndexOrThrow = i;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public void insert(final AlarmClockMessage message) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAlarmClockMessage.insert(message);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public void updateOutOfTimeByAlarmTime(final int id, final long alarmTime) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateOutOfTimeByAlarmTime.acquire();
        grfVarAcquire.bindLong(1, alarmTime);
        grfVarAcquire.bindLong(2, id);
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateOutOfTimeByAlarmTime.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public int updateTimeByAlarmTime(final int id, final long oldAlarmTime, final long alarmTime, final String remarks, final int alarmRepeat, final int isSyncCalendar, final long calendarId, final int isOpen, final int isOutOfTime) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateTimeByAlarmTime.acquire();
        grfVarAcquire.bindLong(1, alarmTime);
        if (remarks == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, remarks);
        }
        grfVarAcquire.bindLong(3, alarmRepeat);
        grfVarAcquire.bindLong(4, isSyncCalendar);
        grfVarAcquire.bindLong(5, calendarId);
        grfVarAcquire.bindLong(6, isOpen);
        grfVarAcquire.bindLong(7, isOutOfTime);
        grfVarAcquire.bindLong(8, oldAlarmTime);
        grfVarAcquire.bindLong(9, id);
        this.__db.beginTransaction();
        try {
            int iExecuteUpdateDelete = grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateTimeByAlarmTime.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao
    public AlarmClockMessage findByResult(int i, long j) {
        osd osdVarAcquire = osd.acquire("SELECT * FROM AlarmClock WHERE alarmTime = ? AND id = ?", 2);
        osdVarAcquire.bindLong(1, j);
        osdVarAcquire.bindLong(2, i);
        this.__db.assertNotSuspendingTransaction();
        AlarmClockMessage alarmClockMessage = null;
        String string = null;
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmDescription");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTitle");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmTime");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "alarmRepeat");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "isSyncCalendar");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "isOutOfTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "isOpen");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, AlarmReceiver.e);
            if (cursorQuery.moveToFirst()) {
                AlarmClockMessage alarmClockMessage2 = new AlarmClockMessage();
                alarmClockMessage2.setId(cursorQuery.getInt(columnIndexOrThrow));
                alarmClockMessage2.setAlarmDescription(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                    string = cursorQuery.getString(columnIndexOrThrow3);
                }
                alarmClockMessage2.setAlarmTitle(string);
                alarmClockMessage2.setAlarmTime(cursorQuery.getLong(columnIndexOrThrow4));
                alarmClockMessage2.setAlarmRepeat(cursorQuery.getInt(columnIndexOrThrow5));
                alarmClockMessage2.setSyncCalendar(cursorQuery.getInt(columnIndexOrThrow6) != 0);
                alarmClockMessage2.setOutOfTime(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                alarmClockMessage2.setOpen(cursorQuery.getInt(columnIndexOrThrow8) != 0);
                alarmClockMessage2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow9));
                alarmClockMessage2.setCalendarId(cursorQuery.getLong(columnIndexOrThrow10));
                alarmClockMessage = alarmClockMessage2;
            }
            return alarmClockMessage;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }
}
