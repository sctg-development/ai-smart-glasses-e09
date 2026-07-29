package com.eyevue.glassapp.database.device;

import android.content.Context;
import android.database.Cursor;
import defpackage.brf;
import defpackage.efa;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.kya;
import defpackage.lsd;
import defpackage.u33;
import defpackage.wja;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@eh3(entities = {DeviceInfoBean.class}, version = 5)
public abstract class DeviceListDatabase extends lsd {
    private static volatile DeviceListDatabase INSTANCE;
    private static final efa MIGRATION_1_2;
    private static final efa MIGRATION_1_5;
    private static final efa MIGRATION_2_3;
    private static final efa MIGRATION_2_5;
    private static final efa MIGRATION_3_4;
    private static final efa MIGRATION_3_5;
    private static final efa MIGRATION_4_5;

    static {
        int i = 1;
        int i2 = 2;
        MIGRATION_1_2 = new efa(i, i2) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase.1
            @Override // defpackage.efa
            public void migrate(@kya brf database) {
                database.execSQL("ALTER TABLE DeviceList ADD COLUMN speechProvider TEXT");
                database.execSQL("ALTER TABLE DeviceList ADD COLUMN translationProvider TEXT");
                database.execSQL("ALTER TABLE DeviceList ADD COLUMN ttsProvider TEXT");
                database.execSQL("ALTER TABLE DeviceList ADD COLUMN supportLimitChinaModel INTEGER NOT NULL DEFAULT 0");
            }
        };
        int i3 = 3;
        MIGRATION_2_3 = new efa(i2, i3) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase.2
            @Override // defpackage.efa
            public void migrate(@kya brf database) {
                database.execSQL("ALTER TABLE DeviceList ADD COLUMN realtimeProvider INTEGER NOT NULL DEFAULT -1");
            }
        };
        int i4 = 4;
        MIGRATION_3_4 = new efa(i3, i4) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase.3
            @Override // defpackage.efa
            public void migrate(@kya brf database) {
                DeviceListDatabase.normalizeDeviceListTable(database);
            }
        };
        int i5 = 5;
        MIGRATION_4_5 = new efa(i4, i5) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase.4
            @Override // defpackage.efa
            public void migrate(@kya brf database) {
                DeviceListDatabase.normalizeDeviceListTable(database);
            }
        };
        MIGRATION_1_5 = new efa(i, i5) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase.5
            @Override // defpackage.efa
            public void migrate(@kya brf database) {
                DeviceListDatabase.normalizeDeviceListTable(database);
            }
        };
        MIGRATION_2_5 = new efa(i2, i5) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase.6
            @Override // defpackage.efa
            public void migrate(@kya brf database) {
                DeviceListDatabase.normalizeDeviceListTable(database);
            }
        };
        MIGRATION_3_5 = new efa(i3, i5) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase.7
            @Override // defpackage.efa
            public void migrate(@kya brf database) {
                DeviceListDatabase.normalizeDeviceListTable(database);
            }
        };
    }

    private static String columnExpr(@kya Set<String> columns, @kya String columnName, @kya String fallback) {
        if (!columns.contains(columnName)) {
            return fallback;
        }
        return "COALESCE(`" + columnName + "`, " + fallback + wja.d;
    }

    private static Set<String> getColumnNames(@kya brf database, @kya String tableName) {
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = database.query("PRAGMA table_info(`" + tableName + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("name");
            while (cursorQuery.moveToNext()) {
                hashSet.add(cursorQuery.getString(columnIndex));
            }
            cursorQuery.close();
            return hashSet;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public static DeviceListDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (DeviceListDatabase.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = (DeviceListDatabase) ksd.databaseBuilder(context.getApplicationContext(), DeviceListDatabase.class, "DeviceList").allowMainThreadQueries().addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_1_5, MIGRATION_2_5, MIGRATION_3_5).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void normalizeDeviceListTable(@kya brf database) {
        Set<String> columnNames = getColumnNames(database, "DeviceList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        database.execSQL("DROP TABLE IF EXISTS `DeviceList_new`");
        database.execSQL("CREATE TABLE `DeviceList_new` (`name` TEXT, `mac` TEXT NOT NULL, `projectFunctionType` TEXT, `projectCompatibleSdk` TEXT, `speechProvider` TEXT, `translationProvider` TEXT, `ttsProvider` TEXT, `realtimeProvider` INTEGER NOT NULL DEFAULT -1, `supportLimitChinaModel` INTEGER NOT NULL DEFAULT 0, `projectInfoJson` TEXT, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`mac`))");
        database.execSQL("INSERT OR REPLACE INTO `DeviceList_new` (`name`, `mac`, `projectFunctionType`, `projectCompatibleSdk`, `speechProvider`, `translationProvider`, `ttsProvider`, `realtimeProvider`, `supportLimitChinaModel`, `projectInfoJson`, `updateTime`) SELECT " + columnExpr(columnNames, "name", "NULL") + ", " + columnExpr(columnNames, "mac", "''") + ", " + columnExpr(columnNames, "projectFunctionType", "NULL") + ", " + columnExpr(columnNames, "projectCompatibleSdk", "NULL") + ", " + columnExpr(columnNames, "speechProvider", "NULL") + ", " + columnExpr(columnNames, "translationProvider", "NULL") + ", " + columnExpr(columnNames, "ttsProvider", "NULL") + ", " + columnExpr(columnNames, "realtimeProvider", "-1") + ", " + columnExpr(columnNames, "supportLimitChinaModel", u33.l) + ", " + columnExpr(columnNames, "projectInfoJson", "NULL") + ", " + columnExpr(columnNames, "updateTime", String.valueOf(jCurrentTimeMillis)) + " FROM `DeviceList`" + validDeviceRowsWhere(columnNames));
        database.execSQL("DROP TABLE `DeviceList`");
        database.execSQL("ALTER TABLE `DeviceList_new` RENAME TO `DeviceList`");
    }

    private static String validDeviceRowsWhere(@kya Set<String> columns) {
        return !columns.contains("mac") ? " WHERE 0" : " WHERE `mac` IS NOT NULL AND `mac` != ''";
    }

    public abstract DeviceListDao getDeviceListDao();
}
