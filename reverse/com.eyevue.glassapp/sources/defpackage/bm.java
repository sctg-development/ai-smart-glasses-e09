package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class bm extends Dialog {
    public static final /* synthetic */ boolean c = false;
    public final Context a;
    public c b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (bm.this.b != null) {
                bm.this.b.onCopy();
            }
            bm.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (bm.this.b != null) {
                bm.this.b.onDelete();
            }
            bm.this.dismiss();
        }
    }

    public interface c {
        void onCopy();

        void onDelete();
    }

    public bm(Context activity, final c listener) {
        super(activity, R.style.custom_dialog);
        this.a = activity;
        this.b = listener;
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(80);
        window.getDecorView().setSystemUiVisibility(260);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
    }

    private void initView() {
        f34 f34VarInflate = f34.inflate(getLayoutInflater());
        setContentView(f34VarInflate.getRoot());
        f34VarInflate.b.setOnClickListener(new a());
        f34VarInflate.c.setOnClickListener(new b());
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
        setCanceledOnTouchOutside(true);
    }
}
