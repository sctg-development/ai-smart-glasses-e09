package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.transcommon.utils.DialogWindowUtils;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public class nbd extends Dialog {
    public String C;
    public a a;
    public TextView b;
    public RelativeLayout c;
    public ImageView d;
    public EditText e;
    public TextView f;
    public TextView m;

    public interface a {
        void onCancel();

        void onSure(String str);
    }

    public nbd(@kya Context context, String str, a aVar) {
        super(context, R.style.custom_dialog);
        this.a = aVar;
        this.C = str;
    }

    private void initView() {
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(R.style.BottomToTopAnim);
        window.getDecorView().setPadding(0, 0, 0, 0);
        setContentView(R.layout.voice_notes_reame_dialog);
        this.d = (ImageView) findViewById(R.id.iv_delete);
        this.e = (EditText) findViewById(R.id.et_title);
        this.f = (TextView) findViewById(R.id.tv_cancel);
        this.m = (TextView) findViewById(R.id.tv_sure);
        this.e.setText(sbg.ShowDateToStr(System.currentTimeMillis()));
        if (!TextUtils.isEmpty(this.C)) {
            this.e.setText(this.C);
        }
        this.d.setOnClickListener(new View.OnClickListener() { // from class: kbd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: lbd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        this.m.setOnClickListener(new View.OnClickListener() { // from class: mbd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
        setCanceledOnTouchOutside(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        this.e.getText().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        gf8.hideSoftKeyboard(getEtTitle());
        a aVar = this.a;
        if (aVar != null) {
            aVar.onSure(this.e.getText().toString());
        }
        this.e.getText().clear();
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        gf8.hideSoftKeyboard(getEtTitle());
        super.dismiss();
    }

    public EditText getEtTitle() {
        return this.e;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        DialogWindowUtils.makeBottomDialogImmersive(this, 80);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setLanguage(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.b) == null) {
            return;
        }
        textView.setText(str);
    }
}
