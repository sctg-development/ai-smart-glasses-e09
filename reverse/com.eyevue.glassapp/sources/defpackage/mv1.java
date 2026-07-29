package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class mv1 extends Dialog {
    public static final /* synthetic */ boolean b = false;
    public Context a;

    public class a implements View.OnClickListener {
        public final /* synthetic */ b a;

        public a(final b val$listener) {
            this.a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            mv1.this.dismiss();
            b bVar = this.a;
            if (bVar != null) {
                bVar.onAgree();
            }
        }
    }

    public interface b {
        void onAgree();

        void onDisagree();
    }

    public mv1(@kya Context context, final b listener) {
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
        setContentView(R.layout.dialog_check_device);
        setCanceledOnTouchOutside(false);
        if (context == null) {
            return;
        }
        ((Button) findViewById(R.id.btn_agree)).setOnClickListener(new a(listener));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
    }
}
