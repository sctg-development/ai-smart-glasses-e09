package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.mediarouter.R;
import androidx.mediarouter.media.f;
import androidx.mediarouter.media.g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class e7a extends i20 {
    public static final String g1 = "MediaRouteChooserDialog";
    public static final int h1 = 0;
    public static final int i1 = 1;
    public static final int j1 = 2;
    public static final int k1 = 1;
    public Context C;
    public f F;
    public List<g.i> H;
    public ImageButton L;
    public d M;
    public RecyclerView N;
    public boolean Q;
    public long X;
    public long Y;
    public final Handler Z;
    public final g f;
    public final c m;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            e7a.this.d((List) message.obj);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e7a.this.dismiss();
        }
    }

    public final class c extends g.b {
        public c() {
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteAdded(g gVar, g.i iVar) {
            e7a.this.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteChanged(g gVar, g.i iVar) {
            e7a.this.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteRemoved(g gVar, g.i iVar) {
            e7a.this.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteSelected(g gVar, g.i iVar) {
            e7a.this.dismiss();
        }
    }

    public final class d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public static final String h = "RecyclerAdapter";
        public final ArrayList<b> a = new ArrayList<>();
        public final LayoutInflater b;
        public final Drawable c;
        public final Drawable d;
        public final Drawable e;
        public final Drawable f;

        public class a extends RecyclerView.ViewHolder {
            public TextView a;

            public a(View view) {
                super(view);
                this.a = (TextView) view.findViewById(R.id.mr_picker_header_name);
            }

            public void bindHeaderView(b bVar) {
                this.a.setText(bVar.getData().toString());
            }
        }

        public class b {
            public final Object a;
            public final int b;

            public b(Object obj) {
                this.a = obj;
                if (obj instanceof String) {
                    this.b = 1;
                } else if (obj instanceof g.i) {
                    this.b = 2;
                } else {
                    this.b = 0;
                    Log.w(d.h, "Wrong type of data passed to Item constructor");
                }
            }

            public Object getData() {
                return this.a;
            }

            public int getType() {
                return this.b;
            }
        }

        public class c extends RecyclerView.ViewHolder {
            public final View a;
            public final ImageView b;
            public final ProgressBar c;
            public final TextView d;

            public class a implements View.OnClickListener {
                public final /* synthetic */ g.i a;

                public a(g.i iVar) {
                    this.a = iVar;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.a.select();
                    c.this.b.setVisibility(4);
                    c.this.c.setVisibility(0);
                }
            }

            public c(View view) {
                super(view);
                this.a = view;
                this.b = (ImageView) view.findViewById(R.id.mr_picker_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_picker_route_progress_bar);
                this.c = progressBar;
                this.d = (TextView) view.findViewById(R.id.mr_picker_route_name);
                androidx.mediarouter.app.c.p(e7a.this.C, progressBar);
            }

            public void bindRouteView(b bVar) {
                g.i iVar = (g.i) bVar.getData();
                this.a.setVisibility(0);
                this.c.setVisibility(4);
                this.a.setOnClickListener(new a(iVar));
                this.d.setText(iVar.getName());
                this.b.setImageDrawable(d.this.a(iVar));
            }
        }

        public d() {
            this.b = LayoutInflater.from(e7a.this.C);
            this.c = androidx.mediarouter.app.c.g(e7a.this.C);
            this.d = androidx.mediarouter.app.c.n(e7a.this.C);
            this.e = androidx.mediarouter.app.c.j(e7a.this.C);
            this.f = androidx.mediarouter.app.c.k(e7a.this.C);
            b();
        }

        private Drawable getDefaultIconDrawable(g.i iVar) {
            int deviceType = iVar.getDeviceType();
            if (deviceType == 1) {
                return this.d;
            }
            if (deviceType != 2) {
                return iVar.isGroup() ? this.f : this.c;
            }
            return this.e;
        }

        public Drawable a(g.i iVar) {
            Uri iconUri = iVar.getIconUri();
            if (iconUri != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(e7a.this.C.getContentResolver().openInputStream(iconUri), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException e) {
                    Log.w(h, "Failed to load " + iconUri, e);
                }
            }
            return getDefaultIconDrawable(iVar);
        }

        public void b() {
            this.a.clear();
            this.a.add(new b(e7a.this.C.getString(R.string.mr_chooser_title)));
            Iterator<g.i> it = e7a.this.H.iterator();
            while (it.hasNext()) {
                this.a.add(new b(it.next()));
            }
            notifyDataSetChanged();
        }

        public b getItem(int i) {
            return this.a.get(i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return this.a.get(i).getType();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            int itemViewType = getItemViewType(i);
            b item = getItem(i);
            if (itemViewType == 1) {
                ((a) viewHolder).bindHeaderView(item);
            } else if (itemViewType != 2) {
                Log.w(h, "Cannot bind item to ViewHolder because of wrong view type");
            } else {
                ((c) viewHolder).bindRouteView(item);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 1) {
                return new a(this.b.inflate(R.layout.mr_picker_header_item, viewGroup, false));
            }
            if (i == 2) {
                return new c(this.b.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            Log.w(h, "Cannot create ViewHolder because of wrong view type");
            return null;
        }
    }

    public static final class e implements Comparator<g.i> {
        public static final e a = new e();

        @Override // java.util.Comparator
        public int compare(g.i iVar, g.i iVar2) {
            return iVar.getName().compareToIgnoreCase(iVar2.getName());
        }
    }

    public e7a(Context context) {
        this(context, 0);
    }

    public void c() {
        getWindow().setLayout(c7a.getDialogWidthForDynamicGroup(this.C), c7a.getDialogHeight(this.C));
    }

    public void d(List<g.i> list) {
        this.Y = SystemClock.uptimeMillis();
        this.H.clear();
        this.H.addAll(list);
        this.M.b();
    }

    @kya
    public f getRouteSelector() {
        return this.F;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    @em1
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q = true;
        this.f.addCallback(this.F, this.m, 1);
        refreshRoutes();
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        androidx.mediarouter.app.c.o(this.C, this);
        this.H = new ArrayList();
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_picker_close_button);
        this.L = imageButton;
        imageButton.setOnClickListener(new b());
        this.M = new d();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.N = recyclerView;
        recyclerView.setAdapter(this.M);
        this.N.setLayoutManager(new LinearLayoutManager(this.C));
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    @em1
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q = false;
        this.f.removeCallback(this.m);
        this.Z.removeMessages(1);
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
        if (this.Q) {
            ArrayList arrayList = new ArrayList(this.f.getRoutes());
            onFilterRoutes(arrayList);
            Collections.sort(arrayList, e.a);
            if (SystemClock.uptimeMillis() - this.Y >= this.X) {
                d(arrayList);
                return;
            }
            this.Z.removeMessages(1);
            Handler handler = this.Z;
            handler.sendMessageAtTime(handler.obtainMessage(1, arrayList), this.Y + this.X);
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
        if (this.Q) {
            this.f.removeCallback(this.m);
            this.f.addCallback(fVar, this.m, 1);
        }
        refreshRoutes();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e7a(Context context, int i) {
        Context contextB = androidx.mediarouter.app.c.b(context, i, false);
        super(contextB, androidx.mediarouter.app.c.c(contextB));
        this.F = f.d;
        this.Z = new a();
        Context context2 = getContext();
        this.f = g.getInstance(context2);
        this.m = new c();
        this.C = context2;
        this.X = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }
}
