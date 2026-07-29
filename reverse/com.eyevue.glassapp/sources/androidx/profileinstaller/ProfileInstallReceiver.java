package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import defpackage.j63;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    @kya
    public static final String a = "androidx.profileinstaller.action.INSTALL_PROFILE";

    @kya
    public static final String b = "androidx.profileinstaller.action.SAVE_PROFILE";

    @kya
    public static final String c = "androidx.profileinstaller.action.SKIP_FILE";

    @kya
    public static final String d = "androidx.profileinstaller.action.BENCHMARK_OPERATION";

    @kya
    public static final String e = "EXTRA_SKIP_FILE_OPERATION";

    @kya
    public static final String f = "WRITE_SKIP_FILE";

    @kya
    public static final String g = "DELETE_SKIP_FILE";

    @kya
    public static final String h = "EXTRA_BENCHMARK_OPERATION";

    @kya
    public static final String i = "DROP_SHADER_CACHE";

    public class a implements c.d {
        public a() {
        }

        @Override // androidx.profileinstaller.c.d
        public void onDiagnosticReceived(int i, @l1b Object obj) {
            c.h.onDiagnosticReceived(i, obj);
        }

        @Override // androidx.profileinstaller.c.d
        public void onResultReceived(int i, @l1b Object obj) {
            c.h.onResultReceived(i, obj);
            ProfileInstallReceiver.this.setResultCode(i);
        }
    }

    public static void a(@kya c.d dVar) {
        Process.sendSignal(Process.myPid(), 10);
        dVar.onResultReceived(12, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@kya Context context, @l1b Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (a.equals(action)) {
            c.i(context, new j63(), new a(), true);
            return;
        }
        if (c.equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString(e);
                if (f.equals(string)) {
                    c.j(context, new j63(), new a());
                    return;
                } else {
                    if (g.equals(string)) {
                        c.d(context, new j63(), new a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b.equals(action)) {
            a(new a());
            return;
        }
        if (!d.equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString(h);
        a aVar = new a();
        if (i.equals(string2)) {
            androidx.profileinstaller.a.b(context, aVar);
        } else {
            aVar.onResultReceived(16, null);
        }
    }
}
