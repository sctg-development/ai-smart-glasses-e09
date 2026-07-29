package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class vdg {
    public static Toast a;
    public static WeakReference<Context> b;

    public static void init(Context context) {
        b = new WeakReference<>(context);
    }

    @nrf({"ShowToast"})
    public static void showToast(String str, int i) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null || TextUtils.isEmpty(str) || i < 0) {
            return;
        }
        Toast toast = a;
        if (toast == null) {
            a = Toast.makeText(b.get(), str, i);
        } else {
            toast.setText(str);
            a.setDuration(i);
        }
        a.show();
    }

    public static void showToastLong(String str) {
        showToast(str, 1);
    }

    public static void showToastShort(String str) {
        showToast(str, 0);
    }

    @nrf({"ShowToast"})
    public static void showToastTop(String str, int i) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null || TextUtils.isEmpty(str) || i < 0) {
            return;
        }
        Toast toast = a;
        if (toast == null) {
            a = Toast.makeText(b.get(), str, i);
        } else {
            toast.setText(str);
            a.setDuration(i);
        }
        a.show();
    }

    public static void showToastLong(int i) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() != null) {
            showToastLong(b.get().getResources().getString(i));
        }
    }

    public static void showToastShort(Context context, @tkf int i) {
        WeakReference<Context> weakReference = b;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() != null) {
            showToastShort(context.getResources().getString(i));
        }
    }
}
