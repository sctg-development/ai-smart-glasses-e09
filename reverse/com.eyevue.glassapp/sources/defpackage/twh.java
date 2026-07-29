package defpackage;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class twh {
    public static final String b = "androidx.work.workdb";
    public static final String a = u59.tagWithPrefix("WrkDbPathHelper");
    public static final String[] c = {"-journal", "-shm", "-wal"};

    private twh() {
    }

    @kya
    @mkh
    public static File getDatabasePath(@kya Context context) {
        return getNoBackupPath(context, b);
    }

    @kya
    @mkh
    public static File getDefaultDatabasePath(@kya Context context) {
        return context.getDatabasePath(b);
    }

    @smd(23)
    private static File getNoBackupPath(@kya Context context, @kya String filePath) {
        return new File(context.getNoBackupFilesDir(), filePath);
    }

    @kya
    public static String getWorkDatabaseName() {
        return b;
    }

    public static void migrateDatabase(@kya Context context) {
        if (getDefaultDatabasePath(context).exists()) {
            u59.get().debug(a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map<File, File> mapMigrationPaths = migrationPaths(context);
            for (File file : mapMigrationPaths.keySet()) {
                File file2 = mapMigrationPaths.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        u59.get().warning(a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    u59.get().debug(a, file.renameTo(file2) ? String.format("Migrated %s to %s", file, file2) : String.format("Renaming %s to %s failed", file, file2), new Throwable[0]);
                }
            }
        }
    }

    @kya
    @mkh
    public static Map<File, File> migrationPaths(@kya Context context) {
        HashMap map = new HashMap();
        File defaultDatabasePath = getDefaultDatabasePath(context);
        File databasePath = getDatabasePath(context);
        map.put(defaultDatabasePath, databasePath);
        for (String str : c) {
            map.put(new File(defaultDatabasePath.getPath() + str), new File(databasePath.getPath() + str));
        }
        return map;
    }
}
