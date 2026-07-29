package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class jrb extends Dialog {
    public static final /* synthetic */ boolean d = false;
    public Context a;
    public TextView b;
    public TextView c;

    public class a implements View.OnClickListener {
        public final /* synthetic */ b a;

        public a(final b val$listener) {
            this.a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            jrb.this.dismiss();
            b bVar = this.a;
            if (bVar != null) {
                bVar.onAgree();
            }
        }
    }

    public interface b {
        void onAgree();
    }

    public jrb(@kya Context context, final b listener) {
        super(context, R.style.custom_dialog);
        this.a = context;
        initView(context, listener);
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(17);
        window.getAttributes().width = -1;
        setCancelable(false);
    }

    @nrf({"StringFormatInvalid"})
    private void initView(final Context context, b listener) {
        setContentView(R.layout.dialog_ota_tip);
        setCanceledOnTouchOutside(false);
        if (context == null) {
            return;
        }
        Button button = (Button) findViewById(R.id.btn_agree);
        this.b = (TextView) findViewById(R.id.tv_tip);
        this.c = (TextView) findViewById(R.id.tv_tip_content);
        button.setOnClickListener(new a(listener));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
    }

    public void setText(String tip, String tipContent) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(tip);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(tipContent);
        }
    }
}
