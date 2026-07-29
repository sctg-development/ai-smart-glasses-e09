package defpackage;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.browser.R;
import androidx.browser.browseractions.BrowserActionsFallbackMenuView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class oc1 implements AdapterView.OnItemClickListener {
    public static final String f = "BrowserActionskMenuUi";
    public final Context a;
    public final Uri b;
    public final List<lc1> c;

    @l1b
    public d d;

    @l1b
    public nc1 e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ClipboardManager) oc1.this.a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("url", oc1.this.b.toString()));
            Toast.makeText(oc1.this.a, oc1.this.a.getString(R.string.copy_toast_msg), 0).show();
        }
    }

    public class b implements DialogInterface.OnShowListener {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            d dVar = oc1.this.d;
            if (dVar == null) {
                Log.e(oc1.f, "Cannot trigger menu item listener, it is null");
            } else {
                dVar.onMenuShown(this.a);
            }
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ TextView a;

        public c(TextView textView) {
            this.a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (j7g.getMaxLines(this.a) == Integer.MAX_VALUE) {
                this.a.setMaxLines(1);
                this.a.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                this.a.setMaxLines(Integer.MAX_VALUE);
                this.a.setEllipsize(null);
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @mkh
    public interface d {
        void onMenuShown(View view);
    }

    public oc1(@kya Context context, @kya Uri uri, @kya List<lc1> list) {
        this.a = context;
        this.b = uri;
        this.c = buildFallbackMenuItemList(list);
    }

    private Runnable buildCopyAction() {
        return new a();
    }

    @kya
    private List<lc1> buildFallbackMenuItemList(List<lc1> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lc1(this.a.getString(R.string.fallback_menu_item_open_in_browser), buildOpenInBrowserAction()));
        arrayList.add(new lc1(this.a.getString(R.string.fallback_menu_item_copy_link), buildCopyAction()));
        arrayList.add(new lc1(this.a.getString(R.string.fallback_menu_item_share_link), buildShareAction()));
        arrayList.addAll(list);
        return arrayList;
    }

    private PendingIntent buildOpenInBrowserAction() {
        return PendingIntent.getActivity(this.a, 0, new Intent("android.intent.action.VIEW", this.b), 67108864);
    }

    private PendingIntent buildShareAction() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", this.b.toString());
        intent.setType("text/plain");
        return PendingIntent.getActivity(this.a, 0, intent, 67108864);
    }

    private BrowserActionsFallbackMenuView initMenuView(View view) {
        BrowserActionsFallbackMenuView browserActionsFallbackMenuView = (BrowserActionsFallbackMenuView) view.findViewById(R.id.browser_actions_menu_view);
        TextView textView = (TextView) view.findViewById(R.id.browser_actions_header_text);
        textView.setText(this.b.toString());
        textView.setOnClickListener(new c(textView));
        ListView listView = (ListView) view.findViewById(R.id.browser_actions_menu_items);
        listView.setAdapter((ListAdapter) new mc1(this.c, this.a));
        listView.setOnItemClickListener(this);
        return browserActionsFallbackMenuView;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @mkh
    public void a(@l1b d dVar) {
        this.d = dVar;
    }

    public void displayMenu() {
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.browser_actions_context_menu_page, (ViewGroup) null);
        nc1 nc1Var = new nc1(this.a, initMenuView(viewInflate));
        this.e = nc1Var;
        nc1Var.setContentView(viewInflate);
        if (this.d != null) {
            this.e.setOnShowListener(new b(viewInflate));
        }
        this.e.show();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        lc1 lc1Var = this.c.get(i);
        if (lc1Var.getAction() != null) {
            try {
                lc1Var.getAction().send();
            } catch (PendingIntent.CanceledException e) {
                Log.e(f, "Failed to send custom item action", e);
            }
        } else if (lc1Var.a() != null) {
            lc1Var.a().run();
        }
        nc1 nc1Var = this.e;
        if (nc1Var == null) {
            Log.e(f, "Cannot dismiss dialog, it has already been dismissed.");
        } else {
            nc1Var.dismiss();
        }
    }
}
