package defpackage;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public class hl extends Dialog {
    public String a;

    public hl(Context context) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.a = "";
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.watchfun.voicenotes.R.layout.dialog_ai_voice_note_custom_loading);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.5f;
            window.setAttributes(attributes);
            window.addFlags(2);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            window.getDecorView().setSystemUiVisibility(1280);
            setCancelable(false);
        }
        ((TextView) findViewById(com.watchfun.voicenotes.R.id.tv_tips)).setText(this.a);
    }

    public hl(Context context, String str) {
        super(context);
        this.a = str;
    }
}
