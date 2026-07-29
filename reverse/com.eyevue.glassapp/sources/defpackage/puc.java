package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.eyevue.common.R;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;

/* JADX INFO: loaded from: classes4.dex */
public class puc extends Dialog {
    public static final /* synthetic */ boolean b = false;
    public Context a;

    public class a extends ClickableSpan {
        public final /* synthetic */ Context a;

        public a(final Context val$context) {
            this.a = val$context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            puc.this.onUserService(this.a);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(this.a.getResources().getColor(R.color.base_blue));
            ds.setUnderlineText(false);
        }
    }

    public class b extends ClickableSpan {
        public final /* synthetic */ Context a;

        public b(final Context val$context) {
            this.a = val$context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            puc.this.onPrivacyPolicy(this.a);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(this.a.getResources().getColor(R.color.base_blue));
            ds.setUnderlineText(false);
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ f a;

        public c(final f val$listener) {
            this.a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            puc.this.dismiss();
            f fVar = this.a;
            if (fVar != null) {
                fVar.onAgree();
            }
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ f a;

        public d(final f val$listener) {
            this.a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            puc.this.dismiss();
            f fVar = this.a;
            if (fVar != null) {
                fVar.onDisagree();
            }
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ CheckBox a;
        public final /* synthetic */ f b;

        public e(final CheckBox val$checkBox, final f val$listener) {
            this.a = val$checkBox;
            this.b = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!this.a.isChecked()) {
                wdg.showToastShort(puc.this.getContext().getString(R.string.eyevue_privacy_tip_content));
                this.a.setChecked(true);
                return;
            }
            puc.this.dismiss();
            f fVar = this.b;
            if (fVar != null) {
                fVar.onAgree();
            }
        }
    }

    public interface f {
        void onAgree();

        void onDisagree();
    }

    public puc(@kya Context context, final f listener) {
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
    private void initView(final Context context, f listener) {
        setContentView(R.layout.ppw_privacy);
        setCanceledOnTouchOutside(false);
        if (context == null) {
            return;
        }
        ((TextView) findViewById(R.id.tv_privacy_tip)).setText(context.getString(R.string.eyevue_privacy_tip_one, context.getResources().getString(R.string.app_name)));
        TextView textView = (TextView) findViewById(R.id.tv_privacy_content);
        String string = context.getString(R.string.eyevue_privacy_tip_content);
        String string2 = context.getString(R.string.eyevue_user_service_name);
        int iIndexOf = string.indexOf(string2);
        if (iIndexOf != -1) {
            int length = string2.length() + iIndexOf;
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new a(context), iIndexOf, length, 33);
            String string3 = context.getString(R.string.eyevue_privacy_policy_name);
            int iIndexOf2 = string.indexOf(string3);
            if (iIndexOf2 != -1) {
                spannableString.setSpan(new b(context), iIndexOf2, string3.length() + iIndexOf2, 33);
                textView.append(spannableString);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        Button button = (Button) findViewById(R.id.btn_disagree);
        ((Button) findViewById(R.id.btn_agree)).setOnClickListener(new c(listener));
        button.setOnClickListener(new d(listener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPrivacyPolicy(Context context) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(context, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", false);
        bundle.putString("url", BuildConfig.DEFAULT_PRIVACY_HTML);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUserService(Context context) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(context, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", true);
        bundle.putString("url", BuildConfig.DEFAULT_USER_AGREEMENT_HTML);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void setBtnAgree(Button btnAgree, CheckBox checkBox, f listener) {
        btnAgree.setOnClickListener(new e(checkBox, listener));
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
