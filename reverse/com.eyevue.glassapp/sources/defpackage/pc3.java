package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class pc3 extends Dialog {
    public static final int c = 8;

    @dza
    public final a a;

    @dza
    public final c44 b;

    @ddf(parameters = 0)
    public static final class a {
        public static final int b = 8;

        @dza
        public final Context a;

        public a(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            this.a = context;
        }

        @dza
        public final pc3 create() {
            return new pc3(this.a, this);
        }

        @dza
        public final Context getContext() {
            return this.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc3(@dza Context context, @dza a aVar) {
        super(context, R.style.CustomDialogTheme);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(aVar, "builder");
        this.a = aVar;
        c44 c44VarInflate = c44.inflate(LayoutInflater.from(context));
        t08.checkNotNullExpressionValue(c44VarInflate, "inflate(...)");
        this.b = c44VarInflate;
    }

    @Override // android.app.Dialog
    public void onCreate(@k1b Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.b.getRoot());
        com.bumptech.glide.a.with(getContext()).asGif().load(Integer.valueOf(R.drawable.ic_loading)).into(this.b.b);
        setCanceledOnTouchOutside(false);
    }
}
