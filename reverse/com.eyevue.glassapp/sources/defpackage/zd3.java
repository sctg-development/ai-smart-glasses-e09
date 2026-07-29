package defpackage;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "DBUtil")
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class zd3 {
    @k1b
    public static final CancellationSignal createCancellationSignal() {
        return arf.a.createCancellationSignal();
    }

    public static final void dropFtsSyncTriggers(@dza brf brfVar) {
        t08.checkNotNullParameter(brfVar, "db");
        List listCreateListBuilder = s82.createListBuilder();
        Cursor cursorQuery = brfVar.query("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorQuery.moveToNext()) {
            try {
                listCreateListBuilder.add(cursorQuery.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }
        u1h u1hVar = u1h.a;
        g32.closeFinally(cursorQuery, null);
        for (String str : s82.build(listCreateListBuilder)) {
            t08.checkNotNullExpressionValue(str, "triggerName");
            if (ulf.startsWith$default(str, "room_fts_content_sync_", false, 2, null)) {
                brfVar.execSQL("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static final void foreignKeyCheck(@dza brf brfVar, @dza String str) {
        t08.checkNotNullParameter(brfVar, "db");
        t08.checkNotNullParameter(str, "tableName");
        Cursor cursorQuery = brfVar.query("PRAGMA foreign_key_check(`" + str + "`)");
        try {
            if (cursorQuery.getCount() > 0) {
                throw new SQLiteConstraintException(processForeignKeyCheckFailure(cursorQuery));
            }
            u1h u1hVar = u1h.a;
            g32.closeFinally(cursorQuery, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    private static final String processForeignKeyCheckFailure(Cursor cursor) {
        StringBuilder sb = new StringBuilder();
        int count = cursor.getCount();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (cursor.moveToNext()) {
            if (cursor.isFirst()) {
                sb.append("Foreign key violation(s) detected in '");
                sb.append(cursor.getString(0));
                sb.append("'.\n");
            }
            String string = cursor.getString(3);
            if (!linkedHashMap.containsKey(string)) {
                t08.checkNotNullExpressionValue(string, "constraintIndex");
                String string2 = cursor.getString(2);
                t08.checkNotNullExpressionValue(string2, "cursor.getString(2)");
                linkedHashMap.put(string, string2);
            }
        }
        sb.append("Number of different violations discovered: ");
        sb.append(linkedHashMap.keySet().size());
        sb.append("\n");
        sb.append("Number of rows in violation: ");
        sb.append(count);
        sb.append("\n");
        sb.append("Violation(s) detected in the following constraint(s):\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb.append("\tParent Table = ");
            sb.append(str2);
            sb.append(", Foreign Key Constraint Index = ");
            sb.append(str);
            sb.append("\n");
        }
        String string3 = sb.toString();
        t08.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
        return string3;
    }

    @qz3(message = "This is only used in the generated code and shouldn't be called directly.")
    @dza
    public static final Cursor query(@dza lsd lsdVar, @dza erf erfVar, boolean z) {
        t08.checkNotNullParameter(lsdVar, "db");
        t08.checkNotNullParameter(erfVar, "sqLiteQuery");
        return query(lsdVar, erfVar, z, null);
    }

    public static final int readVersion(@dza File file) throws IOException {
        t08.checkNotNullParameter(file, "databaseFile");
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i = byteBufferAllocate.getInt();
            g32.closeFinally(channel, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(channel, th);
                throw th2;
            }
        }
    }

    @dza
    public static final Cursor query(@dza lsd lsdVar, @dza erf erfVar, boolean z, @k1b CancellationSignal cancellationSignal) {
        t08.checkNotNullParameter(lsdVar, "db");
        t08.checkNotNullParameter(erfVar, "sqLiteQuery");
        Cursor cursorQuery = lsdVar.query(erfVar, cancellationSignal);
        if (!z || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? ma3.copyAndClose(cursorQuery) : cursorQuery;
    }
}
