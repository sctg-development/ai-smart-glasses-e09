package defpackage;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.TileService;

/* JADX INFO: loaded from: classes.dex */
public class oag {
    public static c a;

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static void a(TileService tileService, Intent intent) {
            tileService.startActivityAndCollapse(intent);
        }
    }

    @smd(34)
    public static class b {
        private b() {
        }

        @la4
        public static void a(TileService tileService, PendingIntent pendingIntent) {
            tileService.startActivityAndCollapse(pendingIntent);
        }
    }

    public interface c {
        void startActivityAndCollapse(PendingIntent pendingIntent);

        void startActivityAndCollapse(Intent intent);
    }

    private oag() {
    }

    @fpd({fpd.a.LIBRARY})
    public static void clearTileServiceWrapper() {
        a = null;
    }

    @fpd({fpd.a.LIBRARY})
    public static void setTileServiceWrapper(@kya c cVar) {
        a = cVar;
    }

    public static void startActivityAndCollapse(@kya TileService tileService, @kya m5c m5cVar) {
        if (Build.VERSION.SDK_INT >= 34) {
            c cVar = a;
            if (cVar != null) {
                cVar.startActivityAndCollapse(m5cVar.getPendingIntent());
                return;
            } else {
                b.a(tileService, m5cVar.getPendingIntent());
                return;
            }
        }
        c cVar2 = a;
        if (cVar2 != null) {
            cVar2.startActivityAndCollapse(m5cVar.getIntent());
        } else {
            a.a(tileService, m5cVar.getIntent());
        }
    }
}
