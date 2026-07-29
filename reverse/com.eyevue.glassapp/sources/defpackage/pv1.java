package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class pv1 extends Dialog {
    public static final /* synthetic */ boolean d = false;
    public final Context a;
    public String b;
    public a c;

    public interface a {
        void onSettingChanged();

        void onSubmit();
    }

    public pv1(Context activity, String deviceName, final a listener) {
        super(activity, R.style.custom_dialog);
        this.a = activity;
        this.b = deviceName;
        this.c = listener;
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(17);
        window.getDecorView().setSystemUiVisibility(260);
        window.getAttributes().width = -1;
    }

    private void initView() {
        setContentView(R.layout.check_device_name_dialog);
        ((TextView) findViewById(R.id.dialog_tip_tv)).setText(String.format(this.a.getString(R.string.device_name_dialog_tip), this.b));
        ((TextView) findViewById(R.id.dialog_left_tv)).setOnClickListener(new View.OnClickListener() { // from class: nv1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((TextView) findViewById(R.id.dialog_right_tv)).setOnClickListener(new View.OnClickListener() { // from class: ov1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        this.c.onSubmit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.c.onSettingChanged();
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }
}
