package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class l8c extends Dialog {
    public static final /* synthetic */ boolean c = false;
    public final Context a;
    public a b;

    public interface a {
        void onDismiss();

        void onOk();
    }

    public l8c(Context activity, final a listener) {
        super(activity, R.style.permission_dialog);
        this.a = activity;
        this.b = listener;
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(17);
        window.getDecorView().setSystemUiVisibility(260);
        window.getAttributes().width = -1;
    }

    private void initView() {
        setContentView(com.eyevue.glassapp.R.layout.dialog_permission_tip);
        ((TextView) findViewById(com.eyevue.glassapp.R.id.dialog_clear_text_left_tv)).setOnClickListener(new View.OnClickListener() { // from class: j8c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((TextView) findViewById(com.eyevue.glassapp.R.id.dialog_clear_text_right_tv)).setOnClickListener(new View.OnClickListener() { // from class: k8c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        this.b.onDismiss();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.b.onOk();
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
        setCanceledOnTouchOutside(true);
    }
}
