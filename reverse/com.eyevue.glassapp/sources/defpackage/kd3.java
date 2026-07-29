package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.eyevue.common.R;
import com.watchfun.voicenotes.CommonWebViewActivity;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class kd3 extends Dialog {
    public static final int c = 8;

    @dza
    public final a a;

    @dza
    public final k54 b;

    @ddf(parameters = 0)
    public static final class a {
        public static final int h = 8;

        @dza
        public final Context a;

        @k1b
        public String b;

        @k1b
        public String c;

        @k1b
        public String d;

        @k1b
        public String e;

        @k1b
        public dm6<u1h> f;

        @k1b
        public dm6<u1h> g;

        public a(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            this.a = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a setDialogLeftButton$default(a aVar, String str, dm6 dm6Var, int i, Object obj) {
            if ((i & 2) != 0) {
                dm6Var = null;
            }
            return aVar.setDialogLeftButton(str, dm6Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a setDialogRightButton$default(a aVar, String str, dm6 dm6Var, int i, Object obj) {
            if ((i & 2) != 0) {
                dm6Var = null;
            }
            return aVar.setDialogRightButton(str, dm6Var);
        }

        @dza
        public final kd3 create() {
            return new kd3(this.a, this);
        }

        @k1b
        public final String getContent() {
            return this.c;
        }

        @dza
        public final Context getContext() {
            return this.a;
        }

        @k1b
        public final String getLeftBtnText() {
            return this.d;
        }

        @k1b
        public final dm6<u1h> getLeftClickListener() {
            return this.f;
        }

        @k1b
        public final String getRightBtnText() {
            return this.e;
        }

        @k1b
        public final dm6<u1h> getRightClickListener() {
            return this.g;
        }

        @k1b
        public final String getTitle() {
            return this.b;
        }

        public final void setContent(@k1b String str) {
            this.c = str;
        }

        @fb8(name = "setDialogContent")
        @dza
        public final a setDialogContent(@dza String str) {
            t08.checkNotNullParameter(str, "content");
            this.c = str;
            return this;
        }

        @fb8(name = "setDialogLeftButton")
        @dza
        public final a setDialogLeftButton(@dza String str, @k1b dm6<u1h> dm6Var) {
            t08.checkNotNullParameter(str, "text");
            this.d = str;
            this.f = dm6Var;
            return this;
        }

        @fb8(name = "setDialogRightButton")
        @dza
        public final a setDialogRightButton(@dza String str, @k1b dm6<u1h> dm6Var) {
            t08.checkNotNullParameter(str, "text");
            this.e = str;
            this.g = dm6Var;
            return this;
        }

        @fb8(name = "setDialogTitle")
        @dza
        public final a setDialogTitle(@dza String str) {
            t08.checkNotNullParameter(str, CommonWebViewActivity.N);
            this.b = str;
            return this;
        }

        public final void setLeftBtnText(@k1b String str) {
            this.d = str;
        }

        public final void setLeftClickListener(@k1b dm6<u1h> dm6Var) {
            this.f = dm6Var;
        }

        public final void setRightBtnText(@k1b String str) {
            this.e = str;
        }

        public final void setRightClickListener(@k1b dm6<u1h> dm6Var) {
            this.g = dm6Var;
        }

        public final void setTitle(@k1b String str) {
            this.b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd3(@dza Context context, @dza a aVar) {
        super(context, R.style.CustomDialogTheme);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(aVar, "builder");
        this.a = aVar;
        k54 k54VarInflate = k54.inflate(LayoutInflater.from(context));
        t08.checkNotNullExpressionValue(k54VarInflate, "inflate(...)");
        this.b = k54VarInflate;
    }

    private final void initView() {
        this.b.e.setText(this.a.getTitle());
        this.b.c.setText(this.a.getContent());
        TextView textView = this.b.b;
        textView.setText(this.a.getLeftBtnText());
        textView.setOnClickListener(new View.OnClickListener() { // from class: id3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kd3.initView$lambda$1$lambda$0(this.a, view);
            }
        });
        TextView textView2 = this.b.d;
        textView2.setText(this.a.getRightBtnText());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: jd3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kd3.initView$lambda$3$lambda$2(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1$lambda$0(kd3 kd3Var, View view) {
        dm6<u1h> leftClickListener = kd3Var.a.getLeftClickListener();
        if (leftClickListener != null) {
            leftClickListener.invoke();
        }
        kd3Var.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3$lambda$2(kd3 kd3Var, View view) {
        dm6<u1h> rightClickListener = kd3Var.a.getRightClickListener();
        if (rightClickListener != null) {
            rightClickListener.invoke();
        }
        kd3Var.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(@k1b Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.b.getRoot());
        initView();
        setCanceledOnTouchOutside(false);
    }
}
