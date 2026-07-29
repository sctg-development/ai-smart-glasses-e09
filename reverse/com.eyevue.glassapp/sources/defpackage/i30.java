package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class i30 {
    public static Stack<Activity> b;
    public static Stack<Fragment> c;
    public static i30 d;
    public Context a;

    private i30() {
    }

    public static Stack<Activity> getActivityStack() {
        return b;
    }

    public static i30 getAppManager() {
        if (d == null) {
            d = new i30();
        }
        return d;
    }

    public static Stack<Fragment> getFragmentStack() {
        return c;
    }

    public void AppExit() {
        try {
            finishAllActivity();
        } catch (Exception e) {
            b.clear();
            e.printStackTrace();
        }
    }

    public void addActivity(Activity activity) {
        if (b == null) {
            b = new Stack<>();
        }
        b.add(activity);
    }

    public void addFragment(Fragment fragment) {
        if (c == null) {
            c = new Stack<>();
        }
        c.add(fragment);
    }

    public Activity currentActivity() {
        return b.lastElement();
    }

    public Fragment currentFragment() {
        Stack<Fragment> stack = c;
        if (stack != null) {
            return stack.lastElement();
        }
        return null;
    }

    public void finishActivity() {
        finishActivity(b.lastElement());
    }

    public void finishAllActivity() {
        int size = b.size();
        for (int i = 0; i < size; i++) {
            if (b.get(i) != null) {
                finishActivity(b.get(i));
            }
        }
        b.clear();
    }

    public Activity getActivity(Class<?> cls) {
        Stack<Activity> stack = b;
        if (stack == null) {
            return null;
        }
        for (Activity activity : stack) {
            if (activity.getClass().equals(cls)) {
                return activity;
            }
        }
        return null;
    }

    public void init(Context context) {
        this.a = context.getApplicationContext();
    }

    public boolean isActivity() {
        Stack<Activity> stack = b;
        if (stack != null) {
            return !stack.isEmpty();
        }
        return false;
    }

    public boolean isFragment() {
        Stack<Fragment> stack = c;
        if (stack != null) {
            return !stack.isEmpty();
        }
        return false;
    }

    public void popAllActivity() {
    }

    public void removeActivity(Activity activity) {
        if (activity != null) {
            b.remove(activity);
        }
    }

    public void removeFragment(Fragment fragment) {
        if (fragment != null) {
            c.remove(fragment);
        }
    }

    public void finishActivity(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.finish();
    }

    public void finishActivity(Class<?> cls) {
        for (Activity activity : b) {
            if (activity.getClass().equals(cls)) {
                finishActivity(activity);
                return;
            }
        }
    }
}
