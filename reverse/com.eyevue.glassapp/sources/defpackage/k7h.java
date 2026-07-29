package defpackage;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: loaded from: classes.dex */
public class k7h {

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static boolean a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    private k7h() {
    }

    public static boolean isUserUnlocked(@kya Context context) {
        return a.a(context);
    }
}
