package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class xj extends Dialog {
    public static final /* synthetic */ boolean b = false;
    public Context a;

    public class a implements View.OnClickListener {
        public final /* synthetic */ c a;

        public a(final c val$listener) {
            this.a = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            xj.this.dismiss();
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
            xj.this.dismiss();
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

    public xj(@kya Context context, final c listener) {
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
    private void initView(final Context context, c listener) {
        setContentView(R.layout.dialog_ai_permission);
        setCanceledOnTouchOutside(false);
        if (context == null) {
            return;
        }
        Button button = (Button) findViewById(R.id.btn_disagree);
        ((Button) findViewById(R.id.btn_agree)).setOnClickListener(new a(listener));
        button.setOnClickListener(new b(listener));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
    }
}
