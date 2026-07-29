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
import android.widget.TextView;
import com.watchfun.transcommon.R;

/* JADX INFO: loaded from: classes6.dex */
public class khd extends Dialog {
    public static final /* synthetic */ boolean m = false;
    public b a;
    public ImageView b;
    public EditText c;
    public TextView d;
    public TextView e;
    public tkg f;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (s.length() > 50) {
                khd.this.c.setText(s.subSequence(0, 50));
                khd.this.c.setSelection(50);
            }
        }
    }

    public interface b {
        void onCancel();

        void onSure(String name);
    }

    public khd(@kya Context context, tkg record, b listener) {
        super(context, R.style.custom_dialog);
        this.a = listener;
        this.f = record;
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(80);
        window.getDecorView().setSystemUiVisibility(260);
        window.getAttributes().width = -1;
    }

    private void initView() {
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(R.style.BottomToTopAnim);
        window.getDecorView().setPadding(0, 0, 0, 0);
        setCanceledOnTouchOutside(false);
        setContentView(com.watchfun.trans.R.layout.dialog_record_rename);
        this.b = (ImageView) findViewById(com.watchfun.trans.R.id.iv_delete);
        this.c = (EditText) findViewById(com.watchfun.trans.R.id.et_title);
        this.d = (TextView) findViewById(com.watchfun.trans.R.id.tv_cancel);
        this.e = (TextView) findViewById(com.watchfun.trans.R.id.tv_sure);
        this.c.setText(this.f.getName());
        this.c.addTextChangedListener(new a());
        this.b.setOnClickListener(new View.OnClickListener() { // from class: hhd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: ihd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: jhd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        this.c.getText().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.a.onCancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onSure(this.c.getText().toString());
        }
        this.c.getText().clear();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initView();
        adjustWindow();
    }

    public void setRecordName(String language) {
        EditText editText;
        if (TextUtils.isEmpty(language) || (editText = this.c) == null) {
            return;
        }
        editText.setText(language);
    }
}
