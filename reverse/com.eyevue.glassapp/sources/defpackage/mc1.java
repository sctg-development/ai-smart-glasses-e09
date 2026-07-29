package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.browser.R;
import androidx.browser.browseractions.BrowserServiceFileProvider;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class mc1 extends BaseAdapter {
    public final List<lc1> a;
    public final Context b;

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ c b;
        public final /* synthetic */ lx8 c;

        public a(String str, c cVar, lx8 lx8Var) {
            this.a = str;
            this.b = cVar;
            this.c = lx8Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap;
            if (TextUtils.equals(this.a, this.b.b.getText())) {
                try {
                    bitmap = (Bitmap) this.c.get();
                } catch (InterruptedException | ExecutionException unused) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    this.b.a.setVisibility(0);
                    this.b.a.setImageBitmap(bitmap);
                } else {
                    this.b.a.setVisibility(4);
                    this.b.a.setImageBitmap(null);
                }
            }
        }
    }

    public class b implements Executor {
        public b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@kya Runnable runnable) {
            runnable.run();
        }
    }

    public static class c {
        public final ImageView a;
        public final TextView b;

        public c(ImageView imageView, TextView textView) {
            this.a = imageView;
            this.b = textView;
        }
    }

    public mc1(List<lc1> list, Context context) {
        this.a = list;
        this.b = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        c cVar;
        lc1 lc1Var = this.a.get(i);
        if (view == null) {
            view = LayoutInflater.from(this.b).inflate(R.layout.browser_actions_context_menu_row, (ViewGroup) null);
            ImageView imageView = (ImageView) view.findViewById(R.id.browser_actions_menu_item_icon);
            TextView textView = (TextView) view.findViewById(R.id.browser_actions_menu_item_text);
            if (imageView == null || textView == null) {
                throw new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
            }
            cVar = new c(imageView, textView);
            view.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
        }
        String title = lc1Var.getTitle();
        cVar.b.setText(title);
        if (lc1Var.getIconId() != 0) {
            cVar.a.setImageDrawable(vod.getDrawable(this.b.getResources(), lc1Var.getIconId(), null));
        } else if (lc1Var.getIconUri() != null) {
            lx8<Bitmap> lx8VarLoadBitmap = BrowserServiceFileProvider.loadBitmap(this.b.getContentResolver(), lc1Var.getIconUri());
            lx8VarLoadBitmap.addListener(new a(title, cVar, lx8VarLoadBitmap), new b());
        } else {
            cVar.a.setImageBitmap(null);
            cVar.a.setVisibility(4);
        }
        return view;
    }
}
