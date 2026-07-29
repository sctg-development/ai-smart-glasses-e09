package com.watchfun.voicenotes.database;

import android.database.Cursor;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.voicenotes.CommonWebViewActivity;
import defpackage.dr1;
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

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceNotesDao_Impl implements VoiceNotesDao {
    private final lsd __db;
    private final fv4<VoiceNotesBean> __deletionAdapterOfVoiceNotesBean;
    private final gv4<VoiceNotesBean> __insertionAdapterOfVoiceNotesBean;
    private final fre __preparedStmtOfUpdateMeetingDataByRecordPath;
    private final fre __preparedStmtOfUpdateMeetingDataByRecordPath_1;
    private final fv4<VoiceNotesBean> __updateAdapterOfVoiceNotesBean;

    public VoiceNotesDao_Impl(lsd lsdVar) {
        this.__db = lsdVar;
        this.__insertionAdapterOfVoiceNotesBean = new gv4<VoiceNotesBean>(lsdVar) { // from class: com.watchfun.voicenotes.database.VoiceNotesDao_Impl.1
            @Override // defpackage.fre
            public String createQuery() {
                return "INSERT OR ABORT INTO `voicenotes` (`mid`,`id`,`meetingType`,`device`,`downloadStatus`,`downloadPos`,`fileCrc`,`fileSize`,`title`,`content`,`recordPath`,`language`,`meetingStatus`,`memberNum`,`recordTime`,`createTime`,`endTime`,`createById`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // defpackage.gv4
            public void bind(grf grfVar, VoiceNotesBean voiceNotesBean) {
                Long l = voiceNotesBean.mid;
                if (l == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindLong(1, l.longValue());
                }
                String str = voiceNotesBean.id;
                if (str == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, str);
                }
                grfVar.bindLong(3, voiceNotesBean.getMeetingType());
                grfVar.bindLong(4, voiceNotesBean.getDevice());
                grfVar.bindLong(5, voiceNotesBean.getDownloadStatus());
                grfVar.bindLong(6, voiceNotesBean.getDownloadPos());
                if (voiceNotesBean.getFileCrc() == null) {
                    grfVar.bindNull(7);
                } else {
                    grfVar.bindString(7, voiceNotesBean.getFileCrc());
                }
                grfVar.bindLong(8, voiceNotesBean.getFileSize());
                if (voiceNotesBean.getTitle() == null) {
                    grfVar.bindNull(9);
                } else {
                    grfVar.bindString(9, voiceNotesBean.getTitle());
                }
                if (voiceNotesBean.getContent() == null) {
                    grfVar.bindNull(10);
                } else {
                    grfVar.bindString(10, voiceNotesBean.getContent());
                }
                if (voiceNotesBean.getRecordPath() == null) {
                    grfVar.bindNull(11);
                } else {
                    grfVar.bindString(11, voiceNotesBean.getRecordPath());
                }
                String str2 = voiceNotesBean.language;
                if (str2 == null) {
                    grfVar.bindNull(12);
                } else {
                    grfVar.bindString(12, str2);
                }
                grfVar.bindLong(13, voiceNotesBean.getMeetingStatus());
                grfVar.bindLong(14, voiceNotesBean.getMemberNum());
                grfVar.bindLong(15, voiceNotesBean.getRecordTime());
                if (voiceNotesBean.getCreateTime() == null) {
                    grfVar.bindNull(16);
                } else {
                    grfVar.bindString(16, voiceNotesBean.getCreateTime());
                }
                if (voiceNotesBean.getEndTime() == null) {
                    grfVar.bindNull(17);
                } else {
                    grfVar.bindString(17, voiceNotesBean.getEndTime());
                }
                if (voiceNotesBean.getCreateById() == null) {
                    grfVar.bindNull(18);
                } else {
                    grfVar.bindString(18, voiceNotesBean.getCreateById());
                }
            }
        };
        this.__deletionAdapterOfVoiceNotesBean = new fv4<VoiceNotesBean>(lsdVar) { // from class: com.watchfun.voicenotes.database.VoiceNotesDao_Impl.2
            @Override // defpackage.fv4, defpackage.fre
            public String createQuery() {
                return "DELETE FROM `voicenotes` WHERE `mid` = ?";
            }

            @Override // defpackage.fv4
            public void bind(grf grfVar, VoiceNotesBean voiceNotesBean) {
                Long l = voiceNotesBean.mid;
                if (l == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindLong(1, l.longValue());
                }
            }
        };
        this.__updateAdapterOfVoiceNotesBean = new fv4<VoiceNotesBean>(lsdVar) { // from class: com.watchfun.voicenotes.database.VoiceNotesDao_Impl.3
            @Override // defpackage.fv4, defpackage.fre
            public String createQuery() {
                return "UPDATE OR ABORT `voicenotes` SET `mid` = ?,`id` = ?,`meetingType` = ?,`device` = ?,`downloadStatus` = ?,`downloadPos` = ?,`fileCrc` = ?,`fileSize` = ?,`title` = ?,`content` = ?,`recordPath` = ?,`language` = ?,`meetingStatus` = ?,`memberNum` = ?,`recordTime` = ?,`createTime` = ?,`endTime` = ?,`createById` = ? WHERE `mid` = ?";
            }

            @Override // defpackage.fv4
            public void bind(grf grfVar, VoiceNotesBean voiceNotesBean) {
                Long l = voiceNotesBean.mid;
                if (l == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindLong(1, l.longValue());
                }
                String str = voiceNotesBean.id;
                if (str == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, str);
                }
                grfVar.bindLong(3, voiceNotesBean.getMeetingType());
                grfVar.bindLong(4, voiceNotesBean.getDevice());
                grfVar.bindLong(5, voiceNotesBean.getDownloadStatus());
                grfVar.bindLong(6, voiceNotesBean.getDownloadPos());
                if (voiceNotesBean.getFileCrc() == null) {
                    grfVar.bindNull(7);
                } else {
                    grfVar.bindString(7, voiceNotesBean.getFileCrc());
                }
                grfVar.bindLong(8, voiceNotesBean.getFileSize());
                if (voiceNotesBean.getTitle() == null) {
                    grfVar.bindNull(9);
                } else {
                    grfVar.bindString(9, voiceNotesBean.getTitle());
                }
                if (voiceNotesBean.getContent() == null) {
                    grfVar.bindNull(10);
                } else {
                    grfVar.bindString(10, voiceNotesBean.getContent());
                }
                if (voiceNotesBean.getRecordPath() == null) {
                    grfVar.bindNull(11);
                } else {
                    grfVar.bindString(11, voiceNotesBean.getRecordPath());
                }
                String str2 = voiceNotesBean.language;
                if (str2 == null) {
                    grfVar.bindNull(12);
                } else {
                    grfVar.bindString(12, str2);
                }
                grfVar.bindLong(13, voiceNotesBean.getMeetingStatus());
                grfVar.bindLong(14, voiceNotesBean.getMemberNum());
                grfVar.bindLong(15, voiceNotesBean.getRecordTime());
                if (voiceNotesBean.getCreateTime() == null) {
                    grfVar.bindNull(16);
                } else {
                    grfVar.bindString(16, voiceNotesBean.getCreateTime());
                }
                if (voiceNotesBean.getEndTime() == null) {
                    grfVar.bindNull(17);
                } else {
                    grfVar.bindString(17, voiceNotesBean.getEndTime());
                }
                if (voiceNotesBean.getCreateById() == null) {
                    grfVar.bindNull(18);
                } else {
                    grfVar.bindString(18, voiceNotesBean.getCreateById());
                }
                Long l2 = voiceNotesBean.mid;
                if (l2 == null) {
                    grfVar.bindNull(19);
                } else {
                    grfVar.bindLong(19, l2.longValue());
                }
            }
        };
        this.__preparedStmtOfUpdateMeetingDataByRecordPath = new fre(lsdVar) { // from class: com.watchfun.voicenotes.database.VoiceNotesDao_Impl.4
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE voicenotes SET id = ?  WHERE recordPath = ? AND createTime=?";
            }
        };
        this.__preparedStmtOfUpdateMeetingDataByRecordPath_1 = new fre(lsdVar) { // from class: com.watchfun.voicenotes.database.VoiceNotesDao_Impl.5
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE voicenotes SET recordTime = ? ,recordPath = ?  WHERE recordPath = ? AND createTime=?";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public void deleteMeetInfo(VoiceNotesBean voiceNotesBean) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfVoiceNotesBean.handle(voiceNotesBean);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public VoiceNotesBean findById(String str) throws Throwable {
        osd osdVar;
        VoiceNotesBean voiceNotesBean;
        String str2;
        osd osdVarAcquire = osd.acquire("SELECT * FROM voicenotes WHERE id = ?", 1);
        if (str == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "mid");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "meetingType");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, dr1.w);
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "downloadStatus");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "downloadPos");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "fileCrc");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "fileSize");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, CommonWebViewActivity.N);
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "recordPath");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, BaseCallActivity.s1);
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "meetingStatus");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "memberNum");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "recordTime");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "endTime");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "createById");
                if (cursorQuery.moveToFirst()) {
                    VoiceNotesBean voiceNotesBean2 = new VoiceNotesBean();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        voiceNotesBean2.mid = null;
                    } else {
                        voiceNotesBean2.mid = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                    }
                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                        voiceNotesBean2.id = null;
                    } else {
                        voiceNotesBean2.id = cursorQuery.getString(columnIndexOrThrow2);
                    }
                    voiceNotesBean2.setMeetingType(cursorQuery.getInt(columnIndexOrThrow3));
                    voiceNotesBean2.setDevice(cursorQuery.getInt(columnIndexOrThrow4));
                    voiceNotesBean2.setDownloadStatus(cursorQuery.getInt(columnIndexOrThrow5));
                    voiceNotesBean2.setDownloadPos(cursorQuery.getLong(columnIndexOrThrow6));
                    voiceNotesBean2.setFileCrc(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    voiceNotesBean2.setFileSize(cursorQuery.getLong(columnIndexOrThrow8));
                    voiceNotesBean2.setTitle(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    voiceNotesBean2.setContent(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    voiceNotesBean2.setRecordPath(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                        str2 = null;
                        voiceNotesBean2.language = null;
                    } else {
                        str2 = null;
                        voiceNotesBean2.language = cursorQuery.getString(columnIndexOrThrow12);
                    }
                    voiceNotesBean2.setMeetingStatus(cursorQuery.getInt(columnIndexOrThrow13));
                    voiceNotesBean2.setMemberNum(cursorQuery.getInt(columnIndexOrThrow14));
                    voiceNotesBean2.setRecordTime(cursorQuery.getLong(columnIndexOrThrow15));
                    voiceNotesBean2.setCreateTime(cursorQuery.isNull(columnIndexOrThrow16) ? str2 : cursorQuery.getString(columnIndexOrThrow16));
                    voiceNotesBean2.setEndTime(cursorQuery.isNull(columnIndexOrThrow17) ? str2 : cursorQuery.getString(columnIndexOrThrow17));
                    voiceNotesBean2.setCreateById(cursorQuery.isNull(columnIndexOrThrow18) ? str2 : cursorQuery.getString(columnIndexOrThrow18));
                    voiceNotesBean = voiceNotesBean2;
                } else {
                    voiceNotesBean = null;
                }
                cursorQuery.close();
                osdVar.release();
                return voiceNotesBean;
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

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public VoiceNotesBean findByMid(long j) throws Throwable {
        osd osdVar;
        VoiceNotesBean voiceNotesBean;
        String str;
        osd osdVarAcquire = osd.acquire("SELECT * FROM voicenotes WHERE mid = ?", 1);
        osdVarAcquire.bindLong(1, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "mid");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "meetingType");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, dr1.w);
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "downloadStatus");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "downloadPos");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "fileCrc");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "fileSize");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, CommonWebViewActivity.N);
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "recordPath");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, BaseCallActivity.s1);
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "meetingStatus");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "memberNum");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "recordTime");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "endTime");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "createById");
                if (cursorQuery.moveToFirst()) {
                    VoiceNotesBean voiceNotesBean2 = new VoiceNotesBean();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        voiceNotesBean2.mid = null;
                    } else {
                        voiceNotesBean2.mid = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                    }
                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                        voiceNotesBean2.id = null;
                    } else {
                        voiceNotesBean2.id = cursorQuery.getString(columnIndexOrThrow2);
                    }
                    voiceNotesBean2.setMeetingType(cursorQuery.getInt(columnIndexOrThrow3));
                    voiceNotesBean2.setDevice(cursorQuery.getInt(columnIndexOrThrow4));
                    voiceNotesBean2.setDownloadStatus(cursorQuery.getInt(columnIndexOrThrow5));
                    voiceNotesBean2.setDownloadPos(cursorQuery.getLong(columnIndexOrThrow6));
                    voiceNotesBean2.setFileCrc(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    voiceNotesBean2.setFileSize(cursorQuery.getLong(columnIndexOrThrow8));
                    voiceNotesBean2.setTitle(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    voiceNotesBean2.setContent(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    voiceNotesBean2.setRecordPath(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                        str = null;
                        voiceNotesBean2.language = null;
                    } else {
                        str = null;
                        voiceNotesBean2.language = cursorQuery.getString(columnIndexOrThrow12);
                    }
                    voiceNotesBean2.setMeetingStatus(cursorQuery.getInt(columnIndexOrThrow13));
                    voiceNotesBean2.setMemberNum(cursorQuery.getInt(columnIndexOrThrow14));
                    voiceNotesBean2.setRecordTime(cursorQuery.getLong(columnIndexOrThrow15));
                    voiceNotesBean2.setCreateTime(cursorQuery.isNull(columnIndexOrThrow16) ? str : cursorQuery.getString(columnIndexOrThrow16));
                    voiceNotesBean2.setEndTime(cursorQuery.isNull(columnIndexOrThrow17) ? str : cursorQuery.getString(columnIndexOrThrow17));
                    voiceNotesBean2.setCreateById(cursorQuery.isNull(columnIndexOrThrow18) ? str : cursorQuery.getString(columnIndexOrThrow18));
                    voiceNotesBean = voiceNotesBean2;
                } else {
                    voiceNotesBean = null;
                }
                cursorQuery.close();
                osdVar.release();
                return voiceNotesBean;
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

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public List<VoiceNotesBean> getAll() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM voicenotes", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "mid");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "meetingType");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, dr1.w);
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "downloadStatus");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "downloadPos");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "fileCrc");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "fileSize");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, CommonWebViewActivity.N);
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "recordPath");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, BaseCallActivity.s1);
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "meetingStatus");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "memberNum");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "recordTime");
                int columnIndexOrThrow16 = ma3.getColumnIndexOrThrow(cursorQuery, "createTime");
                int columnIndexOrThrow17 = ma3.getColumnIndexOrThrow(cursorQuery, "endTime");
                int columnIndexOrThrow18 = ma3.getColumnIndexOrThrow(cursorQuery, "createById");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    VoiceNotesBean voiceNotesBean = new VoiceNotesBean();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        voiceNotesBean.mid = null;
                    } else {
                        voiceNotesBean.mid = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                    }
                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                        voiceNotesBean.id = null;
                    } else {
                        voiceNotesBean.id = cursorQuery.getString(columnIndexOrThrow2);
                    }
                    voiceNotesBean.setMeetingType(cursorQuery.getInt(columnIndexOrThrow3));
                    voiceNotesBean.setDevice(cursorQuery.getInt(columnIndexOrThrow4));
                    voiceNotesBean.setDownloadStatus(cursorQuery.getInt(columnIndexOrThrow5));
                    int i2 = columnIndexOrThrow2;
                    int i3 = columnIndexOrThrow3;
                    voiceNotesBean.setDownloadPos(cursorQuery.getLong(columnIndexOrThrow6));
                    voiceNotesBean.setFileCrc(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    voiceNotesBean.setFileSize(cursorQuery.getLong(columnIndexOrThrow8));
                    voiceNotesBean.setTitle(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    voiceNotesBean.setContent(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    voiceNotesBean.setRecordPath(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                        voiceNotesBean.language = null;
                    } else {
                        voiceNotesBean.language = cursorQuery.getString(columnIndexOrThrow12);
                    }
                    voiceNotesBean.setMeetingStatus(cursorQuery.getInt(columnIndexOrThrow13));
                    int i4 = i;
                    voiceNotesBean.setMemberNum(cursorQuery.getInt(i4));
                    int i5 = columnIndexOrThrow15;
                    int i6 = columnIndexOrThrow13;
                    voiceNotesBean.setRecordTime(cursorQuery.getLong(i5));
                    int i7 = columnIndexOrThrow16;
                    voiceNotesBean.setCreateTime(cursorQuery.isNull(i7) ? null : cursorQuery.getString(i7));
                    int i8 = columnIndexOrThrow17;
                    voiceNotesBean.setEndTime(cursorQuery.isNull(i8) ? null : cursorQuery.getString(i8));
                    columnIndexOrThrow18 = columnIndexOrThrow18;
                    voiceNotesBean.setCreateById(cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18));
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(voiceNotesBean);
                    columnIndexOrThrow16 = i7;
                    arrayList = arrayList2;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow17 = i8;
                    columnIndexOrThrow13 = i6;
                    columnIndexOrThrow15 = i5;
                    columnIndexOrThrow2 = i2;
                    i = i4;
                    columnIndexOrThrow3 = i3;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                osdVar.release();
                return arrayList3;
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

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public void saveMeetInfo(VoiceNotesBean voiceNotesBean) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfVoiceNotesBean.insert(voiceNotesBean);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public void updateMeetInfo(VoiceNotesBean voiceNotesBean) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfVoiceNotesBean.handle(voiceNotesBean);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public void updateMeetingDataByRecordPath(String str, String str2, String str3) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateMeetingDataByRecordPath.acquire();
        if (str3 == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, str3);
        }
        if (str == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, str);
        }
        if (str2 == null) {
            grfVarAcquire.bindNull(3);
        } else {
            grfVarAcquire.bindString(3, str2);
        }
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateMeetingDataByRecordPath.release(grfVarAcquire);
        }
    }

    @Override // com.watchfun.voicenotes.database.VoiceNotesDao
    public void updateMeetingDataByRecordPath(String str, String str2, long j, String str3) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateMeetingDataByRecordPath_1.acquire();
        grfVarAcquire.bindLong(1, j);
        if (str3 == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, str3);
        }
        if (str == null) {
            grfVarAcquire.bindNull(3);
        } else {
            grfVarAcquire.bindString(3, str);
        }
        if (str2 == null) {
            grfVarAcquire.bindNull(4);
        } else {
            grfVarAcquire.bindString(4, str2);
        }
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateMeetingDataByRecordPath_1.release(grfVarAcquire);
        }
    }
}
