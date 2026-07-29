package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class vp6 implements up6 {
    public final lsd a;
    public final gv4<sp6> b;
    public final fre c;
    public final fre d;

    public class a extends gv4<sp6> {
        public a(lsd lsdVar) {
            super(lsdVar);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR REPLACE INTO `gptAiChat` (`id`,`defaultCharacters`,`reasoningResult`,`result`,`type`,`multipleOptions`,`voicePath`,`msgId`,`voiceTime`,`messageTime`,`isPause`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf grfVar, sp6 sp6Var) {
            grfVar.bindLong(1, sp6Var.getId());
            if (sp6Var.getDefaultCharacters() == null) {
                grfVar.bindNull(2);
            } else {
                grfVar.bindString(2, sp6Var.getDefaultCharacters());
            }
            if (sp6Var.getReasoningResult() == null) {
                grfVar.bindNull(3);
            } else {
                grfVar.bindString(3, sp6Var.getReasoningResult());
            }
            if (sp6Var.getResult() == null) {
                grfVar.bindNull(4);
            } else {
                grfVar.bindString(4, sp6Var.getResult());
            }
            grfVar.bindLong(5, sp6Var.getType());
            grfVar.bindLong(6, sp6Var.getMultipleOptions());
            if (sp6Var.getVoicePath() == null) {
                grfVar.bindNull(7);
            } else {
                grfVar.bindString(7, sp6Var.getVoicePath());
            }
            if (sp6Var.getMsgId() == null) {
                grfVar.bindNull(8);
            } else {
                grfVar.bindString(8, sp6Var.getMsgId());
            }
            grfVar.bindLong(9, sp6Var.getVoiceTime());
            grfVar.bindLong(10, sp6Var.getMessageTime());
            grfVar.bindLong(11, sp6Var.isPause() ? 1L : 0L);
        }
    }

    public class b extends fre {
        public b(lsd lsdVar) {
            super(lsdVar);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM gptAiChat WHERE messageTime = ?";
        }
    }

    public class c extends fre {
        public c(lsd lsdVar) {
            super(lsdVar);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM gptAiChat";
        }
    }

    public vp6(lsd lsdVar) {
        this.a = lsdVar;
        this.b = new a(lsdVar);
        this.c = new b(lsdVar);
        this.d = new c(lsdVar);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // defpackage.up6
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.d.acquire();
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.release(grfVarAcquire);
        }
    }

    @Override // defpackage.up6
    public void deleteSelectData(long j) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.c.acquire();
        grfVarAcquire.bindLong(1, j);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.release(grfVarAcquire);
        }
    }

    @Override // defpackage.up6
    public List<sp6> getAll() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM gptAiChat", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "defaultCharacters");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "reasoningResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "msgId");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                sp6 sp6Var = new sp6();
                sp6Var.setId(cursorQuery.getInt(columnIndexOrThrow));
                sp6Var.setDefaultCharacters(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                sp6Var.setReasoningResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                sp6Var.setResult(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                sp6Var.setType(cursorQuery.getInt(columnIndexOrThrow5));
                sp6Var.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow6));
                sp6Var.setVoicePath(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                sp6Var.setMsgId(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                int i = columnIndexOrThrow;
                sp6Var.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow9));
                sp6Var.setMessageTime(cursorQuery.getLong(columnIndexOrThrow10));
                sp6Var.setPause(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                arrayList.add(sp6Var);
                columnIndexOrThrow = i;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.up6
    public List<sp6> getLatestTen() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM gptAiChat ORDER BY messageTime DESC LIMIT 50", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "defaultCharacters");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "reasoningResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "msgId");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                sp6 sp6Var = new sp6();
                sp6Var.setId(cursorQuery.getInt(columnIndexOrThrow));
                sp6Var.setDefaultCharacters(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                sp6Var.setReasoningResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                sp6Var.setResult(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                sp6Var.setType(cursorQuery.getInt(columnIndexOrThrow5));
                sp6Var.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow6));
                sp6Var.setVoicePath(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                sp6Var.setMsgId(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                int i = columnIndexOrThrow;
                sp6Var.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow9));
                sp6Var.setMessageTime(cursorQuery.getLong(columnIndexOrThrow10));
                sp6Var.setPause(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                arrayList.add(sp6Var);
                columnIndexOrThrow = i;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.up6
    public void insert(sp6 sp6Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(sp6Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
