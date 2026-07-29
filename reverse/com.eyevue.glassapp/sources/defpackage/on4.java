package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public class on4 extends Dialog {
    public Context a;
    public String b;
    public String c;
    public String d;
    public String e;
    public c f;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (on4.this.f != null) {
                on4.this.f.onLeftClick();
            }
            on4.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (on4.this.f != null) {
                on4.this.f.onRightClick();
            }
            on4.this.dismiss();
        }
    }

    public interface c {
        void onLeftClick();

        void onRightClick();
    }

    public on4(Context context) {
        super(context, R.style.CustomDialog);
        this.a = context;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dlg_easy_dialog);
        TextView textView = (TextView) findViewById(R.id.dialog_title);
        TextView textView2 = (TextView) findViewById(R.id.dialog_message);
        TextView textView3 = (TextView) findViewById(R.id.dialog_left_btn);
        TextView textView4 = (TextView) findViewById(R.id.dialog_right_btn);
        String str = this.b;
        if (str != null) {
            textView.setText(str);
        }
        String str2 = this.c;
        if (str2 != null) {
            textView2.setText(str2);
        }
        String str3 = this.d;
        if (str3 != null) {
            textView3.setText(str3);
        }
        String str4 = this.e;
        if (str4 != null) {
            textView4.setText(str4);
        }
        textView3.setOnClickListener(new a());
        textView4.setOnClickListener(new b());
    }

    public on4 setLeftButtonText(String text) {
        this.d = text;
        return this;
    }

    public on4 setMessage(String message) {
        this.c = message;
        return this;
    }

    public on4 setOnDialogClickListener(c listener) {
        this.f = listener;
        return this;
    }

    public on4 setRightButtonText(String text) {
        this.e = text;
        return this;
    }

    public on4 setTitle(String title) {
        this.b = title;
        return this;
    }
}
