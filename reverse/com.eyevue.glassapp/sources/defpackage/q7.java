package defpackage;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public interface q7 {

    public static abstract class a {
        public Bundle a;

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public void setBundle(@l1b Bundle bundle) {
            this.a = bundle;
        }
    }

    public static final class b extends a {
        public boolean getExtendSelection() {
            return this.a.getBoolean(i7.Y);
        }

        public int getGranularity() {
            return this.a.getInt(i7.W);
        }
    }

    public static final class c extends a {
        @l1b
        public String getHTMLElement() {
            return this.a.getString(i7.X);
        }
    }

    public static final class d extends a {
        public int getX() {
            return this.a.getInt(i7.f0);
        }

        public int getY() {
            return this.a.getInt(i7.g0);
        }
    }

    public static final class e extends a {
        public int getColumn() {
            return this.a.getInt(i7.d0);
        }

        public int getRow() {
            return this.a.getInt(i7.c0);
        }
    }

    public static final class f extends a {
        public float getProgress() {
            return this.a.getFloat(i7.e0);
        }
    }

    public static final class g extends a {
        public int getEnd() {
            return this.a.getInt(i7.a0);
        }

        public int getStart() {
            return this.a.getInt(i7.Z);
        }
    }

    public static final class h extends a {
        @l1b
        public CharSequence getText() {
            return this.a.getCharSequence(i7.b0);
        }
    }

    boolean perform(@kya View view, @l1b a aVar);
}
