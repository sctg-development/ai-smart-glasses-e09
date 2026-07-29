package com.eyevue.glassapp.database.alarmclock;

import defpackage.e3d;
import defpackage.ge3;
import defpackage.wr7;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@ge3
public interface AlarmClockMessageDao {
    @e3d("DELETE FROM AlarmClock")
    void deleteAll();

    @e3d("DELETE FROM AlarmClock WHERE alarmTime = :alarmTime AND id = :id")
    void deleteSelect(int id, long alarmTime);

    @e3d("DELETE FROM AlarmClock WHERE createTime = :createTime")
    void deleteSelectData(long createTime);

    @e3d("SELECT * FROM AlarmClock WHERE alarmTime = :alarmTime AND id = :id")
    AlarmClockMessage findByResult(int id, long alarmTime);

    @e3d("SELECT * FROM AlarmClock WHERE alarmTime = :alarmTime")
    AlarmClockMessage findByResult(long alarmTime);

    @e3d("SELECT * FROM AlarmClock WHERE alarmTime = :alarmTime")
    List<AlarmClockMessage> findByResultList(long alarmTime);

    @e3d("SELECT * FROM AlarmClock")
    List<AlarmClockMessage> getAll();

    @e3d("SELECT * FROM AlarmClock ORDER BY alarmTime DESC")
    List<AlarmClockMessage> getLatestTen();

    @wr7(onConflict = 1)
    void insert(AlarmClockMessage message);

    @e3d("UPDATE AlarmClock SET isOutOfTime = 1 , isOpen = 0 WHERE alarmTime = :alarmTime AND id = :id")
    void updateOutOfTimeByAlarmTime(int id, long alarmTime);

    @e3d("UPDATE AlarmClock SET alarmTime = :alarmTime, alarmDescription = :remarks, alarmRepeat = :alarmRepeat, isSyncCalendar = :isSyncCalendar, calendarId =:calendarId, isOpen = :isOpen, isOutOfTime = :isOutOfTime WHERE alarmTime = :oldAlarmTime AND id = :id")
    int updateTimeByAlarmTime(int id, long oldAlarmTime, long alarmTime, String remarks, int alarmRepeat, int isSyncCalendar, long calendarId, int isOpen, int isOutOfTime);
}
