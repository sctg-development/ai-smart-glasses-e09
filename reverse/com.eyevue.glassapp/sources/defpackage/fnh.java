package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.bean.VoiceSettingItem;
import com.eyevue.glassapp.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class fnh extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context a;
    public List<VoiceSettingItem> b;

    public static class a extends RecyclerView.ViewHolder {
        public ImageView a;
        public TextView b;
        public TextView c;

        public a(@kya View itemView) {
            super(itemView);
            this.a = (ImageView) itemView.findViewById(R.id.iv_icon);
            this.b = (TextView) itemView.findViewById(R.id.tv_title);
            this.c = (TextView) itemView.findViewById(R.id.tv_description);
        }
    }

    public fnh(Context context, List<VoiceSettingItem> dataList) {
        new ArrayList();
        this.a = context;
        this.b = dataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        VoiceSettingItem voiceSettingItem = this.b.get(position);
        a aVar = (a) holder;
        aVar.b.setText(voiceSettingItem.getTitle());
        aVar.c.setText(voiceSettingItem.getDescription());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new a(LayoutInflater.from(this.a).inflate(R.layout.item_voice_setting, parent, false));
    }
}
