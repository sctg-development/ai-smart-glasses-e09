package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.mediarouter.R;
import androidx.mediarouter.media.f;
import androidx.mediarouter.media.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a7a extends i20 {
    public static final String Y = "MediaRouteChooserDialog";
    public static final long Z = 300;
    public static final int g1 = 1;
    public TextView C;
    public f F;
    public ArrayList<g.i> H;
    public c L;
    public ListView M;
    public boolean N;
    public long Q;
    public final Handler X;
    public final g f;
    public final b m;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            a7a.this.d((List) message.obj);
        }
    }

    public final class b extends g.b {
        public b() {
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteAdded(g gVar, g.i iVar) {
            a7a.this.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteChanged(g gVar, g.i iVar) {
            a7a.this.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteRemoved(g gVar, g.i iVar) {
            a7a.this.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteSelected(g gVar, g.i iVar) {
            a7a.this.dismiss();
        }
    }

    public final class c extends ArrayAdapter<g.i> implements AdapterView.OnItemClickListener {
        public final LayoutInflater a;
        public final Drawable b;
        public final Drawable c;
        public final Drawable d;
        public final Drawable e;

        public c(Context context, List<g.i> list) {
            super(context, 0, list);
            this.a = LayoutInflater.from(context);
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
            this.b = typedArrayObtainStyledAttributes.getDrawable(0);
            this.c = typedArrayObtainStyledAttributes.getDrawable(1);
            this.d = typedArrayObtainStyledAttributes.getDrawable(2);
            this.e = typedArrayObtainStyledAttributes.getDrawable(3);
            typedArrayObtainStyledAttributes.recycle();
        }

        private Drawable getDefaultIconDrawable(g.i iVar) {
            int deviceType = iVar.getDeviceType();
            if (deviceType == 1) {
                return this.c;
            }
            if (deviceType != 2) {
                return iVar.isGroup() ? this.e : this.b;
            }
            return this.d;
        }

        private Drawable getIconDrawable(g.i iVar) {
            Uri iconUri = iVar.getIconUri();
            if (iconUri != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(getContext().getContentResolver().openInputStream(iconUri), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException e) {
                    Log.w("MediaRouteChooserDialog", "Failed to load " + iconUri, e);
                }
            }
            return getDefaultIconDrawable(iVar);
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.a.inflate(R.layout.mr_chooser_list_item, viewGroup, false);
            }
            g.i iVar = (g.i) getItem(i);
            TextView textView = (TextView) view.findViewById(R.id.mr_chooser_route_name);
            TextView textView2 = (TextView) view.findViewById(R.id.mr_chooser_route_desc);
            textView.setText(iVar.getName());
            String description = iVar.getDescription();
            if ((iVar.getConnectionState() == 2 || iVar.getConnectionState() == 1) && !TextUtils.isEmpty(description)) {
                textView.setGravity(80);
                textView2.setVisibility(0);
                textView2.setText(description);
            } else {
                textView.setGravity(16);
                textView2.setVisibility(8);
                textView2.setText("");
            }
            view.setEnabled(iVar.isEnabled());
            ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
            if (imageView != null) {
                imageView.setImageDrawable(getIconDrawable(iVar));
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return ((g.i) getItem(i)).isEnabled();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            g.i iVar = (g.i) getItem(i);
            if (iVar.isEnabled()) {
                iVar.select();
                a7a.this.dismiss();
            }
        }
    }

    public static final class d implements Comparator<g.i> {
        public static final d a = new d();

        @Override // java.util.Comparator
        public int compare(g.i iVar, g.i iVar2) {
            return iVar.getName().compareToIgnoreCase(iVar2.getName());
        }
    }

    public a7a(Context context) {
        this(context, 0);
    }

    public void c() {
        getWindow().setLayout(c7a.getDialogWidth(getContext()), -2);
    }

    public void d(List<g.i> list) {
        this.Q = SystemClock.uptimeMillis();
        this.H.clear();
        this.H.addAll(list);
        this.L.notifyDataSetChanged();
    }

    @kya
    public f getRouteSelector() {
        return this.F;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        this.f.addCallback(this.F, this.m, 1);
        refreshRoutes();
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_chooser_dialog);
        this.H = new ArrayList<>();
        this.L = new c(getContext(), this.H);
        ListView listView = (ListView) findViewById(R.id.mr_chooser_list);
        this.M = listView;
        listView.setAdapter((ListAdapter) this.L);
        this.M.setOnItemClickListener(this.L);
        this.M.setEmptyView(findViewById(android.R.id.empty));
        this.C = (TextView) findViewById(R.id.mr_chooser_title);
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.N = false;
        this.f.removeCallback(this.m);
        this.X.removeMessages(1);
        super.onDetachedFromWindow();
    }

    public boolean onFilterRoute(@kya g.i iVar) {
        return !iVar.isDefaultOrBluetooth() && iVar.isEnabled() && iVar.matchesSelector(this.F);
    }

    public void onFilterRoutes(@kya List<g.i> list) {
        int size = list.size();
        while (true) {
            int i = size - 1;
            if (size <= 0) {
                return;
            }
            if (!onFilterRoute(list.get(i))) {
                list.remove(i);
            }
            size = i;
        }
    }

    public void refreshRoutes() {
        if (this.N) {
            ArrayList arrayList = new ArrayList(this.f.getRoutes());
            onFilterRoutes(arrayList);
            Collections.sort(arrayList, d.a);
            if (SystemClock.uptimeMillis() - this.Q >= 300) {
                d(arrayList);
                return;
            }
            this.X.removeMessages(1);
            Handler handler = this.X;
            handler.sendMessageAtTime(handler.obtainMessage(1, arrayList), this.Q + 300);
        }
    }

    public void setRouteSelector(@kya f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.F.equals(fVar)) {
            return;
        }
        this.F = fVar;
        if (this.N) {
            this.f.removeCallback(this.m);
            this.f.addCallback(fVar, this.m, 1);
        }
        refreshRoutes();
    }

    @Override // defpackage.i20, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        this.C.setText(charSequence);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a7a(Context context, int i) {
        Context contextB = androidx.mediarouter.app.c.b(context, i, false);
        super(contextB, androidx.mediarouter.app.c.c(contextB));
        this.F = f.d;
        this.X = new a();
        this.f = g.getInstance(getContext());
        this.m = new b();
    }

    @Override // defpackage.i20, android.app.Dialog
    public void setTitle(int i) {
        this.C.setText(i);
    }
}
