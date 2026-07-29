package defpackage;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.eyevue.common.bean.feedback.FeedbackTypeBean;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public class ef5 extends nr0<FeedbackTypeBean, BaseViewHolder> {
    public ef5() {
        super(R.layout.feedback_select_list_item);
    }

    @Override // defpackage.nr0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(@kya BaseViewHolder baseViewHolder, FeedbackTypeBean feedbackTypeBean) {
        baseViewHolder.setText(R.id.title, feedbackTypeBean.getLabel());
    }
}
