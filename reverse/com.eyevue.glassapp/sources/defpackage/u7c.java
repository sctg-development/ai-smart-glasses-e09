package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.utils.DialogWindowUtils;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public class u7c extends Dialog {
    public PermissionExplanationDialog.OnClickListListener a;
    public TextView b;

    public interface a {
        void onOk();

        void onRefuse();
    }

    public u7c(Context context, PermissionExplanationDialog.OnClickListListener onClickListListener) {
        super(context, R.style.custom_dialog);
        setContentView(R.layout.dialog_permission_explanation2);
        this.a = onClickListListener;
        initView();
    }

    private void initView() {
        ((TextView) findViewById(R.id.dialog_refuse_text_left_tv)).setOnClickListener(new View.OnClickListener() { // from class: s7c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((TextView) findViewById(R.id.dialog_allow_text_right_tv)).setOnClickListener(new View.OnClickListener() { // from class: t7c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        this.b = (TextView) findViewById(R.id.dialog_clear_text_tip_tv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        this.a.onRefuse();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.a.onOk();
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DialogWindowUtils.makeBottomDialogImmersive(this, 17);
        setCanceledOnTouchOutside(true);
    }

    public void setTipContent(String str) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
