package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.q;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.utils.glide.GlideUtil;
import com.eyevue.glassapp.utils.photo.FileUtils;
import com.eyevue.glassapp.view.photo.FullScreenImageActivity;
import com.eyevue.glassapp.view.photo.FullScreenVideoActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class hz9 extends RecyclerView.Adapter<d> {
    public Context a;
    public iec b;
    public q<ArrayList<Uri>> c;
    public q<Set<Uri>> d;
    public q<Boolean> e;
    public Set<Uri> f = new HashSet();
    public boolean g = false;
    public ArrayList<Uri> h = new ArrayList<>();

    public class a implements xgb<ArrayList<Uri>> {
        public a() {
        }

        @Override // defpackage.xgb
        public void onChanged(ArrayList<Uri> uris) {
            hz9.this.h.clear();
            if (uris != null) {
                hz9.this.h.addAll(uris);
            }
            hz9.this.notifyDataSetChanged();
        }
    }

    public class b implements xgb<Set<Uri>> {
        public b() {
        }

        @Override // defpackage.xgb
        public void onChanged(Set<Uri> positions) {
            hz9.this.f.clear();
            if (positions != null) {
                hz9.this.f.addAll(positions);
            }
            hz9.this.notifyDataSetChanged();
        }
    }

    public class c implements xgb<Boolean> {
        public c() {
        }

        @Override // defpackage.xgb
        public void onChanged(Boolean editMode) {
            hz9.this.g = editMode.booleanValue();
            hz9.this.notifyDataSetChanged();
        }
    }

    public class d extends RecyclerView.ViewHolder {
        public ImageView a;
        public ImageView b;
        public ImageView c;

        public d(View itemView) {
            super(itemView);
            this.a = (ImageView) itemView.findViewById(R.id.imageView);
            this.b = (ImageView) itemView.findViewById(R.id.selectionIndicator);
            this.c = (ImageView) itemView.findViewById(R.id.videoIndicator);
        }

        public void bind(Uri uri, boolean isSelected, boolean isEditMode, boolean isVideo) {
            GlideUtil.loadRoundedImage(hz9.this.a, uri, this.a, 16);
            this.c.setVisibility(isVideo ? 0 : 8);
            this.b.setVisibility(isEditMode ? 0 : 8);
            this.b.setSelected(isSelected);
        }
    }

    public hz9(Context context, iec photoViewModel) {
        this.a = context;
        this.b = photoViewModel;
        this.c = photoViewModel.getMediaUrisLiveData();
        this.d = photoViewModel.getSelectedUrisLiveData();
        this.e = photoViewModel.getEditModeLiveData();
        if (this.c.getValue() != null) {
            this.h.addAll(this.c.getValue());
        }
        observeDataChanges();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(Uri uri, boolean z, View view) {
        if (this.g) {
            this.b.toggleSelection(uri);
            return;
        }
        if (z) {
            Intent intent = new Intent(this.a, (Class<?>) FullScreenVideoActivity.class);
            intent.putExtra("mediaUri", uri);
            this.a.startActivity(intent);
        } else {
            Intent intent2 = new Intent(this.a, (Class<?>) FullScreenImageActivity.class);
            intent2.putExtra("imageUri", uri);
            this.a.startActivity(intent2);
        }
    }

    private void observeDataChanges() {
        this.c.observeForever(new a());
        this.d.observeForever(new b());
        this.e.observeForever(new c());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya d holder, int position) {
        if (position < this.h.size()) {
            final Uri uri = this.h.get(position);
            boolean zContains = this.f.contains(Integer.valueOf(position));
            final boolean zIsVideoFile = FileUtils.isVideoFile(uri.getLastPathSegment());
            holder.bind(uri, zContains, this.g, zIsVideoFile);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: gz9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(uri, zIsVideoFile, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public d onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new d(LayoutInflater.from(this.a).inflate(R.layout.item_photo, parent, false));
    }
}
