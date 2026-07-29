package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class b81 extends Dialog {
    public static final /* synthetic */ boolean c = false;
    public final Context a;
    public a b;

    public interface a {
        void onOk();
    }

    public b81(Context activity, final a listener) {
        super(activity, R.style.custom_new_dialog);
        this.a = activity;
        this.b = listener;
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(48);
        window.getDecorView().setSystemUiVisibility(260);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
    }

    private void initView() {
        setContentView(com.eyevue.glassapp.R.layout.dialog_bluetooth_permission);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
        setCanceledOnTouchOutside(true);
    }
}
