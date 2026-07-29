package com.eyevue.glassapp.database.realtimetranslation;

import android.database.Cursor;
import defpackage.fre;
import defpackage.fv4;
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
public final class RealTimeMessageDao_Impl implements RealTimeMessageDao {
    private final lsd __db;
    private final gv4<RealTimeMessageTb> __insertionAdapterOfRealTimeMessageTb;
    private final fre __preparedStmtOfDeleteAll;
    private final fre __preparedStmtOfDeleteSelectData;
    private final fre __preparedStmtOfUpdateTransResultByMessageTime;
    private final fre __preparedStmtOfUpdateTransResultByResult;
    private final fre __preparedStmtOfUpdateVoicePathById;
    private final fre __preparedStmtOfUpdateVoicePathByMessageTime;
    private final fv4<RealTimeMessageTb> __updateAdapterOfRealTimeMessageTb;

    public RealTimeMessageDao_Impl(lsd __db) {
        this.__db = __db;
        this.__insertionAdapterOfRealTimeMessageTb = new gv4<RealTimeMessageTb>(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.1
            @Override // defpackage.fre
            public String createQuery() {
                return "INSERT OR ABORT INTO `realtimeMessageTb` (`id`,`result`,`transResult`,`type`,`multipleOptions`,`voicePath`,`voiceTime`,`messageTime`,`isPause`,`voiceName`,`isGptOrXF`,`isLangCode`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // defpackage.gv4
            public void bind(grf grfVar, RealTimeMessageTb realTimeMessageTb) {
                if (realTimeMessageTb.getId() == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindLong(1, realTimeMessageTb.getId().intValue());
                }
                if (realTimeMessageTb.getResult() == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, realTimeMessageTb.getResult());
                }
                if (realTimeMessageTb.getTransResult() == null) {
                    grfVar.bindNull(3);
                } else {
                    grfVar.bindString(3, realTimeMessageTb.getTransResult());
                }
                grfVar.bindLong(4, realTimeMessageTb.getType());
                grfVar.bindLong(5, realTimeMessageTb.getMultipleOptions());
                if (realTimeMessageTb.getVoicePath() == null) {
                    grfVar.bindNull(6);
                } else {
                    grfVar.bindString(6, realTimeMessageTb.getVoicePath());
                }
                grfVar.bindLong(7, realTimeMessageTb.getVoiceTime());
                grfVar.bindLong(8, realTimeMessageTb.getMessageTime());
                grfVar.bindLong(9, realTimeMessageTb.isPause() ? 1L : 0L);
                if (realTimeMessageTb.getVoiceName() == null) {
                    grfVar.bindNull(10);
                } else {
                    grfVar.bindString(10, realTimeMessageTb.getVoiceName());
                }
                grfVar.bindLong(11, realTimeMessageTb.getIsGptOrXF());
                if (realTimeMessageTb.getIsLangCode() == null) {
                    grfVar.bindNull(12);
                } else {
                    grfVar.bindString(12, realTimeMessageTb.getIsLangCode());
                }
            }
        };
        this.__updateAdapterOfRealTimeMessageTb = new fv4<RealTimeMessageTb>(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.2
            @Override // defpackage.fv4, defpackage.fre
            public String createQuery() {
                return "UPDATE OR ABORT `realtimeMessageTb` SET `id` = ?,`result` = ?,`transResult` = ?,`type` = ?,`multipleOptions` = ?,`voicePath` = ?,`voiceTime` = ?,`messageTime` = ?,`isPause` = ?,`voiceName` = ?,`isGptOrXF` = ?,`isLangCode` = ? WHERE `id` = ?";
            }

            @Override // defpackage.fv4
            public void bind(grf grfVar, RealTimeMessageTb realTimeMessageTb) {
                if (realTimeMessageTb.getId() == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindLong(1, realTimeMessageTb.getId().intValue());
                }
                if (realTimeMessageTb.getResult() == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, realTimeMessageTb.getResult());
                }
                if (realTimeMessageTb.getTransResult() == null) {
                    grfVar.bindNull(3);
                } else {
                    grfVar.bindString(3, realTimeMessageTb.getTransResult());
                }
                grfVar.bindLong(4, realTimeMessageTb.getType());
                grfVar.bindLong(5, realTimeMessageTb.getMultipleOptions());
                if (realTimeMessageTb.getVoicePath() == null) {
                    grfVar.bindNull(6);
                } else {
                    grfVar.bindString(6, realTimeMessageTb.getVoicePath());
                }
                grfVar.bindLong(7, realTimeMessageTb.getVoiceTime());
                grfVar.bindLong(8, realTimeMessageTb.getMessageTime());
                grfVar.bindLong(9, realTimeMessageTb.isPause() ? 1L : 0L);
                if (realTimeMessageTb.getVoiceName() == null) {
                    grfVar.bindNull(10);
                } else {
                    grfVar.bindString(10, realTimeMessageTb.getVoiceName());
                }
                grfVar.bindLong(11, realTimeMessageTb.getIsGptOrXF());
                if (realTimeMessageTb.getIsLangCode() == null) {
                    grfVar.bindNull(12);
                } else {
                    grfVar.bindString(12, realTimeMessageTb.getIsLangCode());
                }
                if (realTimeMessageTb.getId() == null) {
                    grfVar.bindNull(13);
                } else {
                    grfVar.bindLong(13, realTimeMessageTb.getId().intValue());
                }
            }
        };
        this.__preparedStmtOfUpdateTransResultByResult = new fre(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.3
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE realtimeMessageTb SET transResult = ? , voiceName = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateTransResultByMessageTime = new fre(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.4
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE realtimeMessageTb SET transResult = ? , result = ? WHERE messageTime = ?";
            }
        };
        this.__preparedStmtOfUpdateVoicePathById = new fre(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.5
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE realtimeMessageTb SET voicePath = ?  WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateVoicePathByMessageTime = new fre(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.6
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE realtimeMessageTb SET voicePath = ?  WHERE messageTime = ?";
            }
        };
        this.__preparedStmtOfDeleteSelectData = new fre(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.7
            @Override // defpackage.fre
            public String createQuery() {
                return "DELETE FROM realtimeMessageTb WHERE messageTime = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new fre(__db) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao_Impl.8
            @Override // defpackage.fre
            public String createQuery() {
                return "DELETE FROM realtimeMessageTb";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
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

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public void deleteSelectData(final long messageTime) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfDeleteSelectData.acquire();
        grfVarAcquire.bindLong(1, messageTime);
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteSelectData.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public RealTimeMessageTb findByResult(final String result, final long messageTime) {
        RealTimeMessageTb realTimeMessageTb;
        osd osdVarAcquire = osd.acquire("SELECT * FROM realtimeMessageTb WHERE result = ? AND messageTime = ?", 2);
        if (result == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, result);
        }
        osdVarAcquire.bindLong(2, messageTime);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            if (cursorQuery.moveToFirst()) {
                realTimeMessageTb = new RealTimeMessageTb();
                realTimeMessageTb.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                realTimeMessageTb.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                realTimeMessageTb.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                realTimeMessageTb.setType(cursorQuery.getInt(columnIndexOrThrow4));
                realTimeMessageTb.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                realTimeMessageTb.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                realTimeMessageTb.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                realTimeMessageTb.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                realTimeMessageTb.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                realTimeMessageTb.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                realTimeMessageTb.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                realTimeMessageTb.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                realTimeMessageTb = null;
            }
            return realTimeMessageTb;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public List<RealTimeMessageTb> getAll() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM realtimeMessageTb", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                RealTimeMessageTb realTimeMessageTb = new RealTimeMessageTb();
                realTimeMessageTb.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                realTimeMessageTb.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                realTimeMessageTb.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                realTimeMessageTb.setType(cursorQuery.getInt(columnIndexOrThrow4));
                realTimeMessageTb.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                realTimeMessageTb.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                realTimeMessageTb.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                realTimeMessageTb.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                realTimeMessageTb.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                realTimeMessageTb.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                realTimeMessageTb.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                realTimeMessageTb.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                arrayList.add(realTimeMessageTb);
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public List<RealTimeMessageTb> getLatestData() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM realtimeMessageTb ORDER BY id DESC LIMIT 50", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                RealTimeMessageTb realTimeMessageTb = new RealTimeMessageTb();
                realTimeMessageTb.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                realTimeMessageTb.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                realTimeMessageTb.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                realTimeMessageTb.setType(cursorQuery.getInt(columnIndexOrThrow4));
                realTimeMessageTb.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                realTimeMessageTb.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                realTimeMessageTb.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                realTimeMessageTb.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                realTimeMessageTb.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                realTimeMessageTb.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                realTimeMessageTb.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                realTimeMessageTb.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                arrayList.add(realTimeMessageTb);
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public List<RealTimeMessageTb> getLatestOne() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM realtimeMessageTb ORDER BY messageTime DESC LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                RealTimeMessageTb realTimeMessageTb = new RealTimeMessageTb();
                realTimeMessageTb.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                realTimeMessageTb.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                realTimeMessageTb.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                realTimeMessageTb.setType(cursorQuery.getInt(columnIndexOrThrow4));
                realTimeMessageTb.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                realTimeMessageTb.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                realTimeMessageTb.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                realTimeMessageTb.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                realTimeMessageTb.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                realTimeMessageTb.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                realTimeMessageTb.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                realTimeMessageTb.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                arrayList.add(realTimeMessageTb);
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public long insert(final RealTimeMessageTb message) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long jInsertAndReturnId = this.__insertionAdapterOfRealTimeMessageTb.insertAndReturnId(message);
            this.__db.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public RealTimeMessageTb queryByTime(final long messageTime) {
        RealTimeMessageTb realTimeMessageTb;
        osd osdVarAcquire = osd.acquire("SELECT * FROM realtimeMessageTb WHERE messageTime = ?", 1);
        osdVarAcquire.bindLong(1, messageTime);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            if (cursorQuery.moveToFirst()) {
                realTimeMessageTb = new RealTimeMessageTb();
                realTimeMessageTb.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                realTimeMessageTb.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                realTimeMessageTb.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                realTimeMessageTb.setType(cursorQuery.getInt(columnIndexOrThrow4));
                realTimeMessageTb.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                realTimeMessageTb.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                realTimeMessageTb.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                realTimeMessageTb.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                realTimeMessageTb.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                realTimeMessageTb.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                realTimeMessageTb.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                realTimeMessageTb.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                realTimeMessageTb = null;
            }
            return realTimeMessageTb;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public RealTimeMessageTb queryByVoicePath(final String voicePath) {
        RealTimeMessageTb realTimeMessageTb;
        osd osdVarAcquire = osd.acquire("SELECT * FROM realtimeMessageTb WHERE voicePath = ?", 1);
        if (voicePath == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, voicePath);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            if (cursorQuery.moveToFirst()) {
                realTimeMessageTb = new RealTimeMessageTb();
                realTimeMessageTb.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                realTimeMessageTb.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                realTimeMessageTb.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                realTimeMessageTb.setType(cursorQuery.getInt(columnIndexOrThrow4));
                realTimeMessageTb.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                realTimeMessageTb.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                realTimeMessageTb.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                realTimeMessageTb.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                realTimeMessageTb.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                realTimeMessageTb.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                realTimeMessageTb.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                realTimeMessageTb.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                realTimeMessageTb = null;
            }
            return realTimeMessageTb;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public int update(final RealTimeMessageTb transMachineMessage) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            int iHandle = this.__updateAdapterOfRealTimeMessageTb.handle(transMachineMessage);
            this.__db.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public void updateTransResultByMessageTime(final long messageTime, final String text, final String newTransResult) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateTransResultByMessageTime.acquire();
        if (newTransResult == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, newTransResult);
        }
        if (text == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, text);
        }
        grfVarAcquire.bindLong(3, messageTime);
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateTransResultByMessageTime.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public void updateTransResultByResult(final Integer id, final String newTransResult, final String newVoiceName) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateTransResultByResult.acquire();
        if (newTransResult == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, newTransResult);
        }
        if (newVoiceName == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, newVoiceName);
        }
        if (id == null) {
            grfVarAcquire.bindNull(3);
        } else {
            grfVarAcquire.bindLong(3, id.intValue());
        }
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateTransResultByResult.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public void updateVoicePathById(final long id, final String voicePath) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateVoicePathById.acquire();
        if (voicePath == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, voicePath);
        }
        grfVarAcquire.bindLong(2, id);
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateVoicePathById.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao
    public void updateVoicePathByMessageTime(final long messageTime, final String voicePath) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateVoicePathByMessageTime.acquire();
        if (voicePath == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, voicePath);
        }
        grfVarAcquire.bindLong(2, messageTime);
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateVoicePathByMessageTime.release(grfVarAcquire);
        }
    }
}
