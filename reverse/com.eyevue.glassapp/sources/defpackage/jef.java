package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public final class jef {
    public static final String a = "sub_intent_key";

    public interface b {
        void startActivity(@kya Intent intent);

        void startActivityForResult(@kya Intent intent, int i);
    }

    public static class c implements b {
        public final Activity a;

        @Override // jef.b
        public void startActivity(@kya Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // jef.b
        public void startActivityForResult(@kya Intent intent, int i) {
            this.a.startActivityForResult(intent, i);
        }

        private c(@kya Activity activity) {
            this.a = activity;
        }
    }

    public static class d implements b {
        public final Context a;

        @Override // jef.b
        public void startActivity(@kya Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // jef.b
        public void startActivityForResult(@kya Intent intent, int i) {
            Activity activityJ = r8c.j(this.a);
            if (activityJ != null) {
                activityJ.startActivityForResult(intent, i);
            } else {
                startActivity(intent);
            }
        }

        private d(@kya Context context) {
            this.a = context;
        }
    }

    public static class e implements b {
        public final Fragment a;

        @Override // jef.b
        public void startActivity(@kya Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // jef.b
        public void startActivityForResult(@kya Intent intent, int i) {
            this.a.startActivityForResult(intent, i);
        }

        private e(@kya Fragment fragment) {
            this.a = fragment;
        }
    }

    public static class f implements b {
        public final androidx.fragment.app.Fragment a;

        @Override // jef.b
        public void startActivity(@kya Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // jef.b
        public void startActivityForResult(@kya Intent intent, int i) {
            this.a.startActivityForResult(intent, i);
        }

        private f(@kya androidx.fragment.app.Fragment fragment) {
            this.a = fragment;
        }
    }

    public static Intent a(@l1b Intent intent, @l1b Intent intent2) {
        if (intent == null && intent2 != null) {
            return intent2;
        }
        if (intent2 == null) {
            return intent;
        }
        b(intent).putExtra(a, intent2);
        return intent;
    }

    public static Intent b(@kya Intent intent) {
        Intent intentC = c(intent);
        return intentC != null ? b(intentC) : intent;
    }

    public static Intent c(@kya Intent intent) {
        return bw.f() ? (Intent) intent.getParcelableExtra(a, Intent.class) : (Intent) intent.getParcelableExtra(a);
    }

    public static boolean d(@kya b bVar, @kya Intent intent) {
        try {
            bVar.startActivity(intent);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            Intent intentC = c(intent);
            if (intentC == null) {
                return false;
            }
            return d(bVar, intentC);
        }
    }

    public static boolean e(@kya Activity activity, Intent intent) {
        return d(new c(activity), intent);
    }

    public static boolean f(@kya Fragment fragment, Intent intent) {
        return d(new e(fragment), intent);
    }

    public static boolean g(@kya Context context, Intent intent) {
        return d(new d(context), intent);
    }

    public static boolean h(@kya androidx.fragment.app.Fragment fragment, Intent intent) {
        return d(new f(fragment), intent);
    }

    public static boolean i(@kya b bVar, @kya Intent intent, int i) {
        try {
            bVar.startActivityForResult(intent, i);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            Intent intentC = c(intent);
            if (intentC == null) {
                return false;
            }
            return i(bVar, intentC, i);
        }
    }

    public static boolean j(@kya Activity activity, @kya Intent intent, int i) {
        return i(new c(activity), intent, i);
    }

    public static boolean k(@kya Fragment fragment, @kya Intent intent, int i) {
        return i(new e(fragment), intent, i);
    }

    public static boolean l(@kya androidx.fragment.app.Fragment fragment, @kya Intent intent, int i) {
        return i(new f(fragment), intent, i);
    }
}
