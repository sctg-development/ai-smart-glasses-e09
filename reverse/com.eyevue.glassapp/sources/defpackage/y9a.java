package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.watchfun.voicenotes.R;
import com.watchfun.voicenotes.database.VoiceNotesBean;

/* JADX INFO: loaded from: classes6.dex */
public class y9a extends nr0<VoiceNotesBean, BaseViewHolder> {

    public interface a {
        void onDel(int i);

        void onEdit(int i);
    }

    public y9a(int i) {
        super(i);
    }

    @Override // defpackage.nr0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(@kya BaseViewHolder baseViewHolder, VoiceNotesBean voiceNotesBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_date);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_duration);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_content);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_title);
        if (TextUtils.isEmpty(voiceNotesBean.getTitle())) {
            textView4.setText("");
        } else {
            textView4.setText(voiceNotesBean.getTitle());
        }
        if (TextUtils.isEmpty(voiceNotesBean.getContent())) {
            textView3.setText(g().getString(R.string.string_empty_content));
        } else {
            textView3.setText(voiceNotesBean.getContent());
        }
        if (TextUtils.isEmpty(voiceNotesBean.getCreateTime())) {
            return;
        }
        textView.setText(sbg.getCollectTime(Long.parseLong(voiceNotesBean.getCreateTime())));
        textView2.setText(sbg.secondsToHMS(voiceNotesBean.getRecordTime()));
    }
}
