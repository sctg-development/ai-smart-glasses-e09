package defpackage;

import android.util.Log;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public class wq3 implements z59 {
    public static final String a = "[LiveEventBus]";

    @Override // defpackage.z59
    public void log(Level level, String str) {
        if (level == Level.SEVERE) {
            Log.e(a, str);
            return;
        }
        if (level == Level.WARNING) {
            Log.w(a, str);
        } else if (level == Level.INFO) {
            Log.i(a, str);
        } else {
            if (level == Level.CONFIG) {
                return;
            }
            Level level2 = Level.OFF;
        }
    }

    @Override // defpackage.z59
    public void log(Level level, String str, Throwable th) {
        if (level == Level.SEVERE) {
            Log.e(a, str, th);
            return;
        }
        if (level == Level.WARNING) {
            Log.w(a, str, th);
        } else if (level == Level.INFO) {
            Log.i(a, str, th);
        } else {
            if (level == Level.CONFIG) {
                return;
            }
            Level level2 = Level.OFF;
        }
    }
}
