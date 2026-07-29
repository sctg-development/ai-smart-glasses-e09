package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.eyevue.common.R;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;

/* JADX INFO: loaded from: classes4.dex */
public class d59 extends Dialog {
    public static final /* synthetic */ boolean d = false;
    public Context a;
    public String b;
    public String c;

    public class a implements View.OnClickListener {
        public final /* synthetic */ c a;

        public a(final c val$listener) {
            this.a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            d59.this.dismiss();
            c cVar = this.a;
            if (cVar != null) {
                cVar.onAgree();
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ c a;

        public b(final c val$listener) {
            this.a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            d59.this.dismiss();
            c cVar = this.a;
            if (cVar != null) {
                cVar.onDisagree();
            }
        }
    }

    public interface c {
        void onAgree();

        void onDisagree();
    }

    public d59(@kya Context context, String title, String content, final c listener) {
        super(context, R.style.custom_dialog);
        this.a = context;
        this.b = title;
        this.c = content;
        initView(context, listener);
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(17);
        window.getAttributes().width = -1;
        setCancelable(false);
    }

    @nrf({"StringFormatInvalid"})
    private void initView(final Context context, c listener) {
        setContentView(R.layout.dialog_logout);
        setCanceledOnTouchOutside(false);
        if (context == null) {
            return;
        }
        ((TextView) findViewById(R.id.tv_title_tip)).setText(this.b);
        ((TextView) findViewById(R.id.tv_content)).setText(this.c);
        Button button = (Button) findViewById(R.id.btn_disagree);
        ((Button) findViewById(R.id.btn_agree)).setOnClickListener(new a(listener));
        button.setOnClickListener(new b(listener));
    }

    private void onPrivacyPolicy(Context context) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(context, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", false);
        bundle.putString("url", BuildConfig.DEFAULT_PRIVACY_HTML);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void onUserService(Context context) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(context, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", true);
        bundle.putString("url", BuildConfig.DEFAULT_USER_AGREEMENT_HTML);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @kya KeyEvent event) {
        if (event.getAction() == 1 && keyCode == 4) {
            return false;
        }
        return super.onKeyDown(keyCode, event);
    }
}
