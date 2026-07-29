package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class wdg {
    public static Toast a;
    public static WeakReference<Context> b;

    public static void init(Context applicationContext) {
        b = new WeakReference<>(applicationContext);
    }

    @nrf({"ShowToast"})
    public static void showToast(String msg, int duration) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null || TextUtils.isEmpty(msg) || duration < 0) {
            return;
        }
        Toast toast = a;
        if (toast == null) {
            a = Toast.makeText(b.get(), msg, duration);
        } else {
            toast.setText(msg);
            a.setDuration(duration);
        }
        a.show();
    }

    public static void showToastLong(String msg) {
        showToast(msg, 1);
    }

    public static void showToastShort(String info) {
        showToast(info, 0);
    }

    @nrf({"ShowToast"})
    public static void showToastTop(String msg, int duration) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null || TextUtils.isEmpty(msg) || duration < 0) {
            return;
        }
        Toast toast = a;
        if (toast == null) {
            a = Toast.makeText(b.get(), msg, duration);
        } else {
            toast.setText(msg);
            a.setDuration(duration);
        }
        a.show();
    }

    public static void showToastLong(int msg) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() != null) {
            showToastLong(b.get().getResources().getString(msg));
        }
    }

    public static void showToastShort(Context context, @tkf int info) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() != null) {
            showToastShort(context.getResources().getString(info));
        }
    }
}
