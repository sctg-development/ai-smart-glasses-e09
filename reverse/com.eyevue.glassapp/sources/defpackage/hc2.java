package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.watchfun.transcommon.utils.DialogWindowUtils;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public class hc2 extends Dialog {
    public a a;
    public String b;
    public String c;
    public String d;

    public interface a {
        void onOk();
    }

    public hc2(Context context, a aVar) {
        super(context, R.style.custom_dialog);
        this.a = aVar;
        initView();
    }

    private void initView() {
        setContentView(R.layout.dialog_ai_voice_note_common);
        TextView textView = (TextView) findViewById(R.id.dialog_clear_text_left_tv);
        if (!TextUtils.isEmpty(this.c)) {
            textView.setText(this.c);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: fc2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        TextView textView2 = (TextView) findViewById(R.id.dialog_clear_text_right_tv);
        if (!TextUtils.isEmpty(this.d)) {
            textView2.setText(this.d);
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: gc2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        TextView textView3 = (TextView) findViewById(R.id.dialog_clear_text_tip_tv);
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        textView3.setText(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.a.onOk();
        dismiss();
    }

    public void hideLeftText() {
        TextView textView = (TextView) findViewById(R.id.dialog_clear_text_left_tv);
        View viewFindViewById = findViewById(R.id.dialog_clear_text_vertical_divide);
        textView.setVisibility(8);
        viewFindViewById.setVisibility(8);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DialogWindowUtils.makeBottomDialogImmersive(this, 17);
        setCanceledOnTouchOutside(true);
    }

    public void setLeftText(String str) {
        this.c = str;
        TextView textView = (TextView) findViewById(R.id.dialog_clear_text_left_tv);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        textView.setText(str);
    }

    public void setRightText(String str) {
        this.d = str;
        TextView textView = (TextView) findViewById(R.id.dialog_clear_text_right_tv);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        textView.setText(str);
    }

    public void setTitle(String str) {
        this.b = str;
        TextView textView = (TextView) findViewById(R.id.dialog_clear_text_tip_tv);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        textView.setText(str);
    }
}
