package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.utils.DialogWindowUtils;

/* JADX INFO: loaded from: classes6.dex */
public class bnh extends Dialog {
    public b a;
    public TextView b;
    public RelativeLayout c;
    public ImageView d;
    public EditText e;
    public TextView f;
    public TextView m;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (charSequence.length() > 50) {
                bnh.this.e.setText(charSequence.subSequence(0, 50));
                bnh.this.e.setSelection(50);
            }
        }
    }

    public interface b {
        void onLanguageSelect();

        void onSure(String str);
    }

    public bnh(@kya Context context, b bVar) {
        super(context, R.style.custom_dialog);
        this.a = bVar;
    }

    private void initView() {
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(R.style.BottomToTopAnim);
        window.getDecorView().setPadding(0, 0, 0, 0);
        setContentView(com.watchfun.voicenotes.R.layout.voice_notes_start_dialog);
        this.b = (TextView) findViewById(com.watchfun.voicenotes.R.id.tv_language);
        this.c = (RelativeLayout) findViewById(com.watchfun.voicenotes.R.id.btn_language);
        this.d = (ImageView) findViewById(com.watchfun.voicenotes.R.id.iv_delete);
        this.e = (EditText) findViewById(com.watchfun.voicenotes.R.id.et_title);
        this.f = (TextView) findViewById(com.watchfun.voicenotes.R.id.tv_cancel);
        this.m = (TextView) findViewById(com.watchfun.voicenotes.R.id.tv_sure);
        this.e.addTextChangedListener(new a());
        this.c.setOnClickListener(new View.OnClickListener() { // from class: xmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: ymh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: zmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
        this.m.setOnClickListener(new View.OnClickListener() { // from class: anh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$3(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onLanguageSelect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.e.getText().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$3(View view) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onSure(this.e.getText().toString());
        }
        this.e.getText().clear();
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

    public void setLanguage(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.b) == null) {
            return;
        }
        textView.setText(str);
    }
}
