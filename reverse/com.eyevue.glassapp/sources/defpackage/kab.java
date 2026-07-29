package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface kab<T> extends List<T> {

    public static abstract class a<T extends kab> {
        public abstract void onChanged(T sender);

        public abstract void onItemRangeChanged(T sender, int positionStart, int itemCount);

        public abstract void onItemRangeInserted(T sender, int positionStart, int itemCount);

        public abstract void onItemRangeMoved(T sender, int fromPosition, int toPosition, int itemCount);

        public abstract void onItemRangeRemoved(T sender, int positionStart, int itemCount);
    }

    void addOnListChangedCallback(a<? extends kab<T>> callback);

    void removeOnListChangedCallback(a<? extends kab<T>> callback);
}
