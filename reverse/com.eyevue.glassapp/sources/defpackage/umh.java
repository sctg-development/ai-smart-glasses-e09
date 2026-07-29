package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class umh extends RecyclerView.Adapter<c> {
    public static final String e = "VoiceNotesAdapter";
    public List<VoiceNotesBean> a;
    public final Context b;
    public b c;
    public a d;

    public interface a {
        void onItemClick(int i);
    }

    public interface b {
        void onItemLongClick(int i);
    }

    public static class c extends RecyclerView.ViewHolder {
        public k38 a;

        public c(k38 k38Var) {
            super(k38Var.getRoot());
            this.a = k38Var;
        }
    }

    public umh(Context context) {
        this.b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(int i, View view) {
        this.d.onItemClick(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onBindViewHolder$1(int i, View view) {
        this.c.onItemLongClick(i);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<VoiceNotesBean> list) {
        this.a = list;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(a aVar) {
        this.d = aVar;
    }

    public void setOnItemLongClickListener(b bVar) {
        this.c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya c cVar, final int i) {
        try {
            k38 k38Var = cVar.a;
            VoiceNotesBean voiceNotesBean = this.a.get(i);
            if (!TextUtils.isEmpty(voiceNotesBean.getTitle())) {
                k38Var.e.setText(voiceNotesBean.getTitle());
            }
            if (TextUtils.isEmpty(voiceNotesBean.getContent())) {
                k38Var.b.setText(this.b.getString(R.string.string_empty_content));
            } else {
                k38Var.b.setText(voiceNotesBean.getContent());
            }
            if (!TextUtils.isEmpty(voiceNotesBean.getCreateTime())) {
                k38Var.c.setText(AppUtils.getCollectTime(Long.parseLong(voiceNotesBean.getCreateTime())));
                k38Var.d.setText(AppUtils.secondsToHMS(voiceNotesBean.getRecordTime()));
            }
            if (this.d != null) {
                q59.d(e, "onBindViewHolder mOnItemClickListener: " + i);
                cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: smh
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$onBindViewHolder$0(i, view);
                    }
                });
            }
            if (this.c != null) {
                q59.d(e, "onBindViewHolder mOnItemLongClickListener: " + i);
                cVar.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: tmh
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return this.a.lambda$onBindViewHolder$1(i, view);
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public c onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        return new c(k38.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }
}
