package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.watchfun.transcommon.R;

/* JADX INFO: loaded from: classes6.dex */
public class vbd extends Dialog {
    public static final /* synthetic */ boolean m = false;
    public a a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;

    public interface a {
        void cancel();

        void delete();

        void rename();

        void shareAudio();

        void shareText();
    }

    public vbd(@kya Context context, a listener) {
        super(context, R.style.custom_dialog);
        this.a = listener;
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
        setContentView(com.watchfun.trans.R.layout.dialog_record_share);
        this.b = (TextView) findViewById(com.watchfun.trans.R.id.tv_share_text);
        this.c = (TextView) findViewById(com.watchfun.trans.R.id.tv_share_audio);
        this.d = (TextView) findViewById(com.watchfun.trans.R.id.tv_rename);
        this.f = (TextView) findViewById(com.watchfun.trans.R.id.tv_cancel);
        this.e = (TextView) findViewById(com.watchfun.trans.R.id.tv_delete);
        this.b.setOnClickListener(new View.OnClickListener() { // from class: qbd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        this.c.setOnClickListener(new View.OnClickListener() { // from class: rbd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: sbd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: tbd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$3(view);
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: ubd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$4(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        this.a.shareText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.a.shareAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$3(View view) {
        this.a.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$4(View view) {
        this.a.rename();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initView();
        adjustWindow();
    }
}
