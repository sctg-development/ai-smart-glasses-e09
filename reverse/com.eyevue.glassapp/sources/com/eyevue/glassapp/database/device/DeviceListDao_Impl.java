package com.eyevue.glassapp.database.device;

import android.database.Cursor;
import defpackage.fre;
import defpackage.fv4;
import defpackage.grf;
import defpackage.gv4;
import defpackage.hv4;
import defpackage.lsd;
import defpackage.ma3;
import defpackage.osd;
import defpackage.zd3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class DeviceListDao_Impl implements DeviceListDao {
    private final lsd __db;
    private final fre __preparedStmtOfDeleteAll;
    private final fre __preparedStmtOfDeleteByMac;
    private final fre __preparedStmtOfUpdateTime;
    private final fv4<DeviceInfoBean> __updateAdapterOfDeviceInfoBean;
    private final hv4<DeviceInfoBean> __upsertionAdapterOfDeviceInfoBean;

    public DeviceListDao_Impl(lsd __db) {
        this.__db = __db;
        this.__updateAdapterOfDeviceInfoBean = new fv4<DeviceInfoBean>(__db) { // from class: com.eyevue.glassapp.database.device.DeviceListDao_Impl.1
            @Override // defpackage.fv4, defpackage.fre
            public String createQuery() {
                return "UPDATE OR ABORT `DeviceList` SET `name` = ?,`mac` = ?,`projectFunctionType` = ?,`projectCompatibleSdk` = ?,`speechProvider` = ?,`translationProvider` = ?,`ttsProvider` = ?,`realtimeProvider` = ?,`supportLimitChinaModel` = ?,`projectInfoJson` = ?,`updateTime` = ? WHERE `mac` = ?";
            }

            @Override // defpackage.fv4
            public void bind(grf grfVar, DeviceInfoBean deviceInfoBean) {
                if (deviceInfoBean.getName() == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindString(1, deviceInfoBean.getName());
                }
                if (deviceInfoBean.getMac() == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, deviceInfoBean.getMac());
                }
                if (deviceInfoBean.getProjectFunctionType() == null) {
                    grfVar.bindNull(3);
                } else {
                    grfVar.bindString(3, deviceInfoBean.getProjectFunctionType());
                }
                if (deviceInfoBean.getProjectCompatibleSdk() == null) {
                    grfVar.bindNull(4);
                } else {
                    grfVar.bindString(4, deviceInfoBean.getProjectCompatibleSdk());
                }
                if (deviceInfoBean.getSpeechProvider() == null) {
                    grfVar.bindNull(5);
                } else {
                    grfVar.bindString(5, deviceInfoBean.getSpeechProvider());
                }
                if (deviceInfoBean.getTranslationProvider() == null) {
                    grfVar.bindNull(6);
                } else {
                    grfVar.bindString(6, deviceInfoBean.getTranslationProvider());
                }
                if (deviceInfoBean.getTtsProvider() == null) {
                    grfVar.bindNull(7);
                } else {
                    grfVar.bindString(7, deviceInfoBean.getTtsProvider());
                }
                grfVar.bindLong(8, deviceInfoBean.getRealtimeProvider());
                grfVar.bindLong(9, deviceInfoBean.isSupportLimitChinaModel() ? 1L : 0L);
                if (deviceInfoBean.getProjectInfoJson() == null) {
                    grfVar.bindNull(10);
                } else {
                    grfVar.bindString(10, deviceInfoBean.getProjectInfoJson());
                }
                grfVar.bindLong(11, deviceInfoBean.getUpdateTime());
                if (deviceInfoBean.getMac() == null) {
                    grfVar.bindNull(12);
                } else {
                    grfVar.bindString(12, deviceInfoBean.getMac());
                }
            }
        };
        this.__preparedStmtOfUpdateTime = new fre(__db) { // from class: com.eyevue.glassapp.database.device.DeviceListDao_Impl.2
            @Override // defpackage.fre
            public String createQuery() {
                return "UPDATE DeviceList SET updateTime = ?  WHERE mac = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new fre(__db) { // from class: com.eyevue.glassapp.database.device.DeviceListDao_Impl.3
            @Override // defpackage.fre
            public String createQuery() {
                return "DELETE FROM DeviceList";
            }
        };
        this.__preparedStmtOfDeleteByMac = new fre(__db) { // from class: com.eyevue.glassapp.database.device.DeviceListDao_Impl.4
            @Override // defpackage.fre
            public String createQuery() {
                return "DELETE FROM DeviceList WHERE mac =? ";
            }
        };
        this.__upsertionAdapterOfDeviceInfoBean = new hv4<>(new gv4<DeviceInfoBean>(__db) { // from class: com.eyevue.glassapp.database.device.DeviceListDao_Impl.5
            @Override // defpackage.fre
            public String createQuery() {
                return "INSERT INTO `DeviceList` (`name`,`mac`,`projectFunctionType`,`projectCompatibleSdk`,`speechProvider`,`translationProvider`,`ttsProvider`,`realtimeProvider`,`supportLimitChinaModel`,`projectInfoJson`,`updateTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // defpackage.gv4
            public void bind(grf grfVar, DeviceInfoBean deviceInfoBean) {
                if (deviceInfoBean.getName() == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindString(1, deviceInfoBean.getName());
                }
                if (deviceInfoBean.getMac() == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, deviceInfoBean.getMac());
                }
                if (deviceInfoBean.getProjectFunctionType() == null) {
                    grfVar.bindNull(3);
                } else {
                    grfVar.bindString(3, deviceInfoBean.getProjectFunctionType());
                }
                if (deviceInfoBean.getProjectCompatibleSdk() == null) {
                    grfVar.bindNull(4);
                } else {
                    grfVar.bindString(4, deviceInfoBean.getProjectCompatibleSdk());
                }
                if (deviceInfoBean.getSpeechProvider() == null) {
                    grfVar.bindNull(5);
                } else {
                    grfVar.bindString(5, deviceInfoBean.getSpeechProvider());
                }
                if (deviceInfoBean.getTranslationProvider() == null) {
                    grfVar.bindNull(6);
                } else {
                    grfVar.bindString(6, deviceInfoBean.getTranslationProvider());
                }
                if (deviceInfoBean.getTtsProvider() == null) {
                    grfVar.bindNull(7);
                } else {
                    grfVar.bindString(7, deviceInfoBean.getTtsProvider());
                }
                grfVar.bindLong(8, deviceInfoBean.getRealtimeProvider());
                grfVar.bindLong(9, deviceInfoBean.isSupportLimitChinaModel() ? 1L : 0L);
                if (deviceInfoBean.getProjectInfoJson() == null) {
                    grfVar.bindNull(10);
                } else {
                    grfVar.bindString(10, deviceInfoBean.getProjectInfoJson());
                }
                grfVar.bindLong(11, deviceInfoBean.getUpdateTime());
            }
        }, new fv4<DeviceInfoBean>(__db) { // from class: com.eyevue.glassapp.database.device.DeviceListDao_Impl.6
            @Override // defpackage.fv4, defpackage.fre
            public String createQuery() {
                return "UPDATE `DeviceList` SET `name` = ?,`mac` = ?,`projectFunctionType` = ?,`projectCompatibleSdk` = ?,`speechProvider` = ?,`translationProvider` = ?,`ttsProvider` = ?,`realtimeProvider` = ?,`supportLimitChinaModel` = ?,`projectInfoJson` = ?,`updateTime` = ? WHERE `mac` = ?";
            }

            @Override // defpackage.fv4
            public void bind(grf grfVar, DeviceInfoBean deviceInfoBean) {
                if (deviceInfoBean.getName() == null) {
                    grfVar.bindNull(1);
                } else {
                    grfVar.bindString(1, deviceInfoBean.getName());
                }
                if (deviceInfoBean.getMac() == null) {
                    grfVar.bindNull(2);
                } else {
                    grfVar.bindString(2, deviceInfoBean.getMac());
                }
                if (deviceInfoBean.getProjectFunctionType() == null) {
                    grfVar.bindNull(3);
                } else {
                    grfVar.bindString(3, deviceInfoBean.getProjectFunctionType());
                }
                if (deviceInfoBean.getProjectCompatibleSdk() == null) {
                    grfVar.bindNull(4);
                } else {
                    grfVar.bindString(4, deviceInfoBean.getProjectCompatibleSdk());
                }
                if (deviceInfoBean.getSpeechProvider() == null) {
                    grfVar.bindNull(5);
                } else {
                    grfVar.bindString(5, deviceInfoBean.getSpeechProvider());
                }
                if (deviceInfoBean.getTranslationProvider() == null) {
                    grfVar.bindNull(6);
                } else {
                    grfVar.bindString(6, deviceInfoBean.getTranslationProvider());
                }
                if (deviceInfoBean.getTtsProvider() == null) {
                    grfVar.bindNull(7);
                } else {
                    grfVar.bindString(7, deviceInfoBean.getTtsProvider());
                }
                grfVar.bindLong(8, deviceInfoBean.getRealtimeProvider());
                grfVar.bindLong(9, deviceInfoBean.isSupportLimitChinaModel() ? 1L : 0L);
                if (deviceInfoBean.getProjectInfoJson() == null) {
                    grfVar.bindNull(10);
                } else {
                    grfVar.bindString(10, deviceInfoBean.getProjectInfoJson());
                }
                grfVar.bindLong(11, deviceInfoBean.getUpdateTime());
                if (deviceInfoBean.getMac() == null) {
                    grfVar.bindNull(12);
                } else {
                    grfVar.bindString(12, deviceInfoBean.getMac());
                }
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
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

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
    public void deleteByMac(final String mac) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfDeleteByMac.acquire();
        if (mac == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, mac);
        }
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteByMac.release(grfVarAcquire);
        }
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
    public List<DeviceInfoBean> getAll() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM DeviceList ORDER BY updateTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "mac");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "projectFunctionType");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "projectCompatibleSdk");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "speechProvider");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "translationProvider");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "ttsProvider");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "realtimeProvider");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "supportLimitChinaModel");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "projectInfoJson");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "updateTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                DeviceInfoBean deviceInfoBean = new DeviceInfoBean(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9) != 0, cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                int i = columnIndexOrThrow;
                deviceInfoBean.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow11));
                arrayList.add(deviceInfoBean);
                columnIndexOrThrow = i;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
    public DeviceInfoBean getDeviceByMac(String str) {
        osd osdVarAcquire = osd.acquire("SELECT * FROM DeviceList WHERE mac= ? LIMIT 1", 1);
        if (str == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        DeviceInfoBean deviceInfoBean = null;
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "mac");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "projectFunctionType");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "projectCompatibleSdk");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "speechProvider");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "translationProvider");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "ttsProvider");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "realtimeProvider");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "supportLimitChinaModel");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "projectInfoJson");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "updateTime");
            if (cursorQuery.moveToFirst()) {
                deviceInfoBean = new DeviceInfoBean(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9) != 0, cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                deviceInfoBean.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow11));
            }
            return deviceInfoBean;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
    public DeviceInfoBean getLatestOne() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM DeviceList ORDER BY updateTime DESC LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        DeviceInfoBean deviceInfoBean = null;
        Cursor cursorQuery = zd3.query(this.__db, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "mac");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "projectFunctionType");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "projectCompatibleSdk");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "speechProvider");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "translationProvider");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "ttsProvider");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "realtimeProvider");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "supportLimitChinaModel");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "projectInfoJson");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "updateTime");
            if (cursorQuery.moveToFirst()) {
                deviceInfoBean = new DeviceInfoBean(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9) != 0, cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                deviceInfoBean.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow11));
            }
            return deviceInfoBean;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
    public long insert(final DeviceInfoBean message) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long jUpsertAndReturnId = this.__upsertionAdapterOfDeviceInfoBean.upsertAndReturnId(message);
            this.__db.setTransactionSuccessful();
            return jUpsertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
    public int update(final DeviceInfoBean deviceInfoBean) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            int iHandle = this.__updateAdapterOfDeviceInfoBean.handle(deviceInfoBean);
            this.__db.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDao
    public void updateTime(final String mac, final long updateTime) {
        this.__db.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.__preparedStmtOfUpdateTime.acquire();
        grfVarAcquire.bindLong(1, updateTime);
        if (mac == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, mac);
        }
        this.__db.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateTime.release(grfVarAcquire);
        }
    }
}
