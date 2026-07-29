package defpackage;

import android.widget.RatingBar;

/* JADX INFO: loaded from: classes3.dex */
@w18({@v18(attribute = "android:rating", type = RatingBar.class)})
@fpd({fpd.a.LIBRARY})
public class b7d {

    public class a implements RatingBar.OnRatingBarChangeListener {
        public final /* synthetic */ RatingBar.OnRatingBarChangeListener a;
        public final /* synthetic */ u18 b;

        public a(RatingBar.OnRatingBarChangeListener onRatingBarChangeListener, u18 u18Var) {
            this.a = onRatingBarChangeListener;
            this.b = u18Var;
        }

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            RatingBar.OnRatingBarChangeListener onRatingBarChangeListener = this.a;
            if (onRatingBarChangeListener != null) {
                onRatingBarChangeListener.onRatingChanged(ratingBar, f, z);
            }
            this.b.onChange();
        }
    }

    @l01(requireAll = false, value = {"android:onRatingChanged", "android:ratingAttrChanged"})
    public static void setListeners(RatingBar ratingBar, RatingBar.OnRatingBarChangeListener onRatingBarChangeListener, u18 u18Var) {
        if (u18Var == null) {
            ratingBar.setOnRatingBarChangeListener(onRatingBarChangeListener);
        } else {
            ratingBar.setOnRatingBarChangeListener(new a(onRatingBarChangeListener, u18Var));
        }
    }

    @l01({"android:rating"})
    public static void setRating(RatingBar ratingBar, float f) {
        if (ratingBar.getRating() != f) {
            ratingBar.setRating(f);
        }
    }
}
