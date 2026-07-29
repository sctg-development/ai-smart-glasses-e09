package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;

/* JADX INFO: loaded from: classes.dex */
public interface d8g extends SpinnerAdapter {

    public static final class a {
        public final Context a;
        public final LayoutInflater b;
        public LayoutInflater c;

        public a(@kya Context context) {
            this.a = context;
            this.b = LayoutInflater.from(context);
        }

        @kya
        public LayoutInflater getDropDownViewInflater() {
            LayoutInflater layoutInflater = this.c;
            return layoutInflater != null ? layoutInflater : this.b;
        }

        @l1b
        public Resources.Theme getDropDownViewTheme() {
            LayoutInflater layoutInflater = this.c;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        public void setDropDownViewTheme(@l1b Resources.Theme theme) {
            if (theme == null) {
                this.c = null;
            } else if (theme.equals(this.a.getTheme())) {
                this.c = this.b;
            } else {
                this.c = LayoutInflater.from(new cy2(this.a, theme));
            }
        }
    }

    @l1b
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(@l1b Resources.Theme theme);
}
