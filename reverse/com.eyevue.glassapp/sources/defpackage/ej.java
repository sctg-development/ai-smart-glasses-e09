package defpackage;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.database.aichat.AiChatMessage;
import com.eyevue.glassapp.database.aichat.AiChatMessageSelect;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.watchfun.aichat.R;
import com.watchfun.transcommon.manager.ai.MarkDownHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ej extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String q = "GptChatAiAdapter";
    public final Context a;
    public m b;
    public c38 d;
    public jv1 e;
    public d38 f;
    public int g;
    public hv1 h;
    public boolean i;
    public boolean j;
    public AnimationDrawable k;
    public boolean l;
    public boolean o;
    public boolean p;
    public String m = "";
    public int n = 5;
    public ArrayList<AiChatMessageSelect> c = new ArrayList<>();

    public class a implements View.OnClickListener {
        public final /* synthetic */ AiChatMessageSelect a;
        public final /* synthetic */ int b;

        public a(final AiChatMessageSelect val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ej.this.p = false;
            AiChatMessageSelect aiChatMessageSelect = this.a;
            aiChatMessageSelect.setSelect(!aiChatMessageSelect.isSelect());
            ej.this.notifyItemChanged(this.b);
            ej.this.b.click(ej.this.p);
        }
    }

    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            if (!AiWebSocketManager.getInstance().isDialogueEnd()) {
                return false;
            }
            ej ejVar = ej.this;
            ejVar.setEditMode(!ejVar.o);
            ej.this.b.onItemLongClick(ej.this.o, ej.this.p);
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ AiChatMessage b;

        public c(final int val$position, final AiChatMessage val$userAiInfo) {
            this.a = val$position;
            this.b = val$userAiInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ej.this.b.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.a, this.b);
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ AiChatMessage b;

        public d(final int val$position, final AiChatMessage val$userAiInfo) {
            this.a = val$position;
            this.b = val$userAiInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ej.this.b.onItemTranslate(this.a, this.b);
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ AiChatMessageSelect a;
        public final /* synthetic */ int b;

        public e(final AiChatMessageSelect val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ej.this.p = false;
            AiChatMessageSelect aiChatMessageSelect = this.a;
            aiChatMessageSelect.setSelect(!aiChatMessageSelect.isSelect());
            ej.this.notifyItemChanged(this.b);
            ej.this.b.click(ej.this.p);
        }
    }

    public class f implements View.OnLongClickListener {
        public f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            if (!AiWebSocketManager.getInstance().isDialogueEnd()) {
                return false;
            }
            ej ejVar = ej.this;
            ejVar.setEditMode(!ejVar.o);
            ej.this.b.onItemLongClick(ej.this.o, ej.this.p);
            return false;
        }
    }

    public class g implements View.OnClickListener {
        public final /* synthetic */ AiChatMessageSelect a;
        public final /* synthetic */ int b;

        public g(final AiChatMessageSelect val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ej.this.p = false;
            AiChatMessageSelect aiChatMessageSelect = this.a;
            aiChatMessageSelect.setSelect(!aiChatMessageSelect.isSelect());
            ej.this.notifyItemChanged(this.b);
            ej.this.b.click(ej.this.p);
        }
    }

    public class h implements View.OnLongClickListener {
        public h() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            if (!AiWebSocketManager.getInstance().isDialogueEnd()) {
                return false;
            }
            ej ejVar = ej.this;
            ejVar.setEditMode(!ejVar.o);
            ej.this.b.onItemLongClick(ej.this.o, ej.this.p);
            return false;
        }
    }

    public class i implements View.OnClickListener {
        public final /* synthetic */ AiChatMessage a;

        public i(final AiChatMessage val$userAiInfo) {
            this.a = val$userAiInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ej.this.b.onImageClick(this.a.getImagePath());
        }
    }

    public static class j extends RecyclerView.ViewHolder {
        public jv1 a;
        public m b;

        public j(View itemView, m myItemClickListener) {
            super(itemView);
            this.b = myItemClickListener;
        }

        public jv1 getBinding() {
            return this.a;
        }

        public void setBinding(jv1 binding) {
            this.a = binding;
        }
    }

    public static class k extends RecyclerView.ViewHolder {
        public c38 a;
        public m b;

        public k(View itemView, m myItemClickListener) {
            super(itemView);
            this.b = myItemClickListener;
        }

        public c38 getBinding() {
            return this.a;
        }

        public void setBinding(c38 binding) {
            this.a = binding;
        }
    }

    public static class l extends RecyclerView.ViewHolder {
        public final m a;
        public d38 b;

        public l(View itemView, m myItemClickListener) {
            super(itemView);
            this.a = myItemClickListener;
        }

        public d38 getBinding() {
            return this.b;
        }

        public void setBinding(d38 binding) {
            this.b = binding;
        }
    }

    public interface m {
        void click(boolean isAllSelect);

        void onImageClick(String url);

        void onItemChatPlayVoice(View view, int position, AiChatMessage userAiInfo);

        void onItemChatVoice(View view, int position, String path);

        void onItemLongClick(boolean isEditMode, boolean isAllSelect);

        void onItemTranslate(int position, AiChatMessage userAiInfo);
    }

    public ej(Context context) {
        this.a = context;
    }

    private int resolveThemeColor(Context context, @qb0 int attrRes) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(attrRes, typedValue, true);
        return gx2.getColor(context, typedValue.resourceId);
    }

    public void addData(AiChatMessage aiChatMessage) {
        this.j = false;
        this.c.add(new AiChatMessageSelect(false, aiChatMessage));
        notifyDataSetChanged();
    }

    public void clearData() {
        this.c.clear();
        notifyDataSetChanged();
    }

    public String getCurrentPlayingMsgId() {
        return this.m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<AiChatMessageSelect> arrayList = this.c;
        if (arrayList == null || arrayList.size() <= 0) {
            return 0;
        }
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (!qc2.isEmpty(this.c)) {
            this.g = this.c.get(position).getAiChatMessage().getMsgType();
        }
        return this.g;
    }

    public AiChatMessageSelect getLastData() {
        ArrayList<AiChatMessageSelect> arrayList = this.c;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        ArrayList<AiChatMessageSelect> arrayList2 = this.c;
        return arrayList2.get(arrayList2.size() - 1);
    }

    public List<AiChatMessage> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<AiChatMessageSelect> arrayList2 = this.c;
        if (arrayList2 != null) {
            for (AiChatMessageSelect aiChatMessageSelect : arrayList2) {
                if (aiChatMessageSelect.isSelect()) {
                    arrayList.add(aiChatMessageSelect.getAiChatMessage());
                }
            }
        }
        return arrayList;
    }

    public boolean isWorking() {
        return this.l;
    }

    public void notifyItemChangedAnim(int position, boolean mIsPointAnimation) {
        this.j = mIsPointAnimation;
        notifyItemChanged(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        try {
            AiChatMessageSelect aiChatMessageSelect = this.c.get(position);
            AiChatMessage aiChatMessage = aiChatMessageSelect.getAiChatMessage();
            cy2 cy2Var = new cy2(this.a, kxd.getInstance().getInt(kxd.b.o1, u7g.a));
            if (holder instanceof k) {
                this.d = ((k) holder).a;
                this.d.f.setBackground(r20.getDrawable(cy2Var, R.drawable.btn_ai_light_blue).mutate());
                this.d.f.postInvalidate();
                this.d.F.setVisibility(8);
                this.d.H.setText(aiChatMessage.getContent().trim());
                if (position > 1) {
                    long messageTime = this.c.get(position - 1).getAiChatMessage().getMessageTime();
                    long messageTime2 = aiChatMessage.getMessageTime();
                    if (messageTime > 0 && messageTime2 - messageTime > 360000) {
                        this.d.F.setVisibility(0);
                        this.d.F.setText(pbg.stampToDate(messageTime2));
                    }
                } else {
                    long messageTime3 = aiChatMessage.getMessageTime();
                    this.d.F.setVisibility(0);
                    this.d.F.setText(pbg.stampToDate(messageTime3));
                }
                if (this.j && position == getItemCount() - 1) {
                    this.d.m.setVisibility(0);
                    AnimationDrawable animationDrawable = (AnimationDrawable) this.d.b.getDrawable();
                    this.k = animationDrawable;
                    animationDrawable.start();
                } else {
                    this.d.m.setVisibility(8);
                }
                if (this.o) {
                    this.d.C.setVisibility(0);
                    resolveThemeColor(cy2Var, R.attr.imgbg);
                    if (aiChatMessageSelect.isSelect()) {
                        this.d.C.setImageResource(R.drawable.ic_edit_select);
                    } else {
                        this.d.C.setImageResource(R.drawable.ic_edit_unselect);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("isEditMode =========");
                    sb.append(this.o);
                } else {
                    this.d.C.setVisibility(8);
                }
                this.d.C.setOnClickListener(new a(aiChatMessageSelect, position));
                this.d.f.setOnLongClickListener(new b());
                return;
            }
            if (!(holder instanceof j)) {
                if (holder instanceof l) {
                    this.f = ((l) holder).b;
                    com.bumptech.glide.a.with(this.a).load(aiChatMessage.getImagePath()).into(this.f.e);
                    if (this.j && position == getItemCount() - 1) {
                        this.f.d.setVisibility(0);
                        AnimationDrawable animationDrawable2 = (AnimationDrawable) this.f.b.getDrawable();
                        this.k = animationDrawable2;
                        animationDrawable2.start();
                    } else {
                        this.f.d.setVisibility(8);
                    }
                    if (this.o) {
                        this.f.f.setVisibility(0);
                        resolveThemeColor(cy2Var, R.attr.imgbg);
                        if (aiChatMessageSelect.isSelect()) {
                            this.f.f.setImageResource(R.drawable.ic_edit_select);
                        } else {
                            this.f.f.setImageResource(R.drawable.ic_edit_unselect);
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("isEditMode =========");
                        sb2.append(this.o);
                    } else {
                        this.f.f.setVisibility(8);
                    }
                    this.f.f.setOnClickListener(new g(aiChatMessageSelect, position));
                    this.f.c.setOnLongClickListener(new h());
                    this.f.c.setOnClickListener(new i(aiChatMessage));
                    return;
                }
                return;
            }
            this.e = ((j) holder).a;
            resolveThemeColor(cy2Var, R.attr.imgbg);
            if (this.i && position == getItemCount() - 1) {
                this.i = false;
                this.e.m.setVisibility(8);
                this.e.H.setVisibility(8);
            } else {
                this.e.m.setVisibility(0);
                this.e.f.setBackgroundResource(R.drawable.ic_ai_play);
                if (TextUtils.isEmpty(aiChatMessage.getContent())) {
                    this.e.H.setVisibility(8);
                } else {
                    this.e.H.setVisibility(0);
                    MarkDownHelper.getInstance().setText(aiChatMessage.getContent(), this.e.H);
                    if (TextUtils.isEmpty(this.m) || !TextUtils.equals(this.m, aiChatMessage.getMsgId())) {
                        this.e.f.setBackgroundResource(R.drawable.ic_ai_play);
                    } else {
                        this.e.f.setBackgroundResource(R.drawable.ic_ai_pause);
                    }
                }
                this.e.H.setLineSpacing(1.2f, 1.3f);
                this.e.F.setLineSpacing(1.2f, 1.3f);
            }
            if (aiChatMessage.getContent().contains("在的") || aiChatMessage.getContent().contains("I am here")) {
                this.e.f.setVisibility(8);
                this.e.e.setVisibility(8);
            } else {
                this.e.f.setVisibility(0);
                this.e.e.setVisibility(0);
            }
            this.e.m.setOnClickListener(new c(position, aiChatMessage));
            this.e.L.setOnClickListener(new d(position, aiChatMessage));
            if (this.o) {
                this.e.b.setVisibility(0);
                if (aiChatMessageSelect.isSelect()) {
                    this.e.b.setImageResource(R.drawable.ic_edit_select);
                } else {
                    this.e.b.setImageResource(R.drawable.ic_edit_unselect);
                }
            } else {
                this.e.b.setVisibility(8);
            }
            this.e.b.setOnClickListener(new e(aiChatMessageSelect, position));
            this.e.d.setOnLongClickListener(new f());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 1001) {
            this.d = c38.inflate(layoutInflaterFrom, parent, false);
            k kVar = new k(this.d.getRoot(), this.b);
            kVar.setBinding(this.d);
            return kVar;
        }
        if (viewType == 1002) {
            this.f = d38.inflate(layoutInflaterFrom, parent, false);
            l lVar = new l(this.f.getRoot(), this.b);
            lVar.setBinding(this.f);
            return lVar;
        }
        this.e = jv1.inflate(layoutInflaterFrom, parent, false);
        j jVar = new j(this.e.getRoot(), this.b);
        jVar.setBinding(this.e);
        return jVar;
    }

    public void removeData(int position) {
        ArrayList<AiChatMessageSelect> arrayList = this.c;
        if (arrayList == null || position < 0 || position >= arrayList.size()) {
            return;
        }
        this.c.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, this.c.size());
    }

    public void removeSelectData() {
        ArrayList<AiChatMessageSelect> arrayList = this.c;
        if (arrayList != null) {
            Iterator<AiChatMessageSelect> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isSelect()) {
                    it.remove();
                }
            }
            notifyDataSetChanged();
        }
    }

    public void setAllSelectState(boolean isSelect) {
        this.p = isSelect;
        ArrayList<AiChatMessageSelect> arrayList = this.c;
        if (arrayList != null) {
            Iterator<AiChatMessageSelect> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelect(isSelect);
            }
        }
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setCurrentPlayingMsgId(String currentPlayingMsgId) {
        this.m = currentPlayingMsgId;
        StringBuilder sb = new StringBuilder();
        sb.append("setCurrentPlayingMsgId: ");
        sb.append(currentPlayingMsgId);
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<AiChatMessage> list, boolean isAnimation, boolean isPointAnimation) {
        this.i = isAnimation;
        this.j = isPointAnimation;
        ArrayList arrayList = new ArrayList();
        Iterator<AiChatMessage> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new AiChatMessageSelect(false, it.next()));
        }
        this.c.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void setEditMode(boolean editMode) {
        this.o = editMode;
        if (!editMode) {
            setAllSelectState(false);
        }
        notifyDataSetChanged();
    }

    public void setItemClickListener(m myItemClickListener) {
        this.b = myItemClickListener;
    }

    public void setWorking(boolean working) {
        this.l = working;
    }

    public void setmIsPointAnimation(boolean mIsPointAnimation) {
        this.j = mIsPointAnimation;
        notifyDataSetChanged();
    }
}
