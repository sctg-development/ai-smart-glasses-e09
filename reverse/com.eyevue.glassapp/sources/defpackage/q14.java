package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class q14 extends Dialog {
    public static final /* synthetic */ boolean d = false;
    public Context a;
    public a b;
    public v34 c;

    public interface a {
        void onNext();
    }

    public q14(@kya Context context, a listener) {
        super(context, R.style.custom_dialog);
        this.b = listener;
        this.a = context;
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(80);
        window.getDecorView().setSystemUiVisibility(260);
        window.getAttributes().width = -1;
    }

    private void initList() {
        this.c.c.setAdapter(new o14(this.a));
        this.c.c.setLayoutManager(new LinearLayoutManager(this.a, 1, false));
    }

    private void initView() {
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(R.style.BottomToTopAnim);
        window.getDecorView().setPadding(0, 0, 0, 0);
        v34 v34VarInflate = v34.inflate(getLayoutInflater());
        this.c = v34VarInflate;
        setContentView(v34VarInflate.getRoot());
        this.c.b.setOnClickListener(new View.OnClickListener() { // from class: p14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        initList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initView();
        adjustWindow();
    }
}
