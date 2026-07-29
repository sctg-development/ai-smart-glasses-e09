package defpackage;

import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "cardCornerRadius", method = "setRadius", type = CardView.class), @r01(attribute = "cardMaxElevation", method = "setMaxCardElevation", type = CardView.class), @r01(attribute = "cardPreventCornerOverlap", method = "setPreventCornerOverlap", type = CardView.class), @r01(attribute = "cardUseCompatPadding", method = "setUseCompatPadding", type = CardView.class)})
@fpd({fpd.a.LIBRARY})
public class nq1 {
    @l01({"contentPadding"})
    public static void setContentPadding(CardView cardView, int i) {
        cardView.setContentPadding(i, i, i, i);
    }

    @l01({"contentPaddingBottom"})
    public static void setContentPaddingBottom(CardView cardView, int i) {
        cardView.setContentPadding(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), i);
    }

    @l01({"contentPaddingLeft"})
    public static void setContentPaddingLeft(CardView cardView, int i) {
        cardView.setContentPadding(i, cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), cardView.getContentPaddingBottom());
    }

    @l01({"contentPaddingRight"})
    public static void setContentPaddingRight(CardView cardView, int i) {
        cardView.setContentPadding(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), i, cardView.getContentPaddingBottom());
    }

    @l01({"contentPaddingTop"})
    public static void setContentPaddingTop(CardView cardView, int i) {
        cardView.setContentPadding(cardView.getContentPaddingLeft(), i, cardView.getContentPaddingRight(), cardView.getContentPaddingBottom());
    }
}
