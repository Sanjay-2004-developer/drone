package androidx.core.widget;

import android.widget.ListView;

/* loaded from: classes.dex */
public final class ListViewCompat {
    public static void scrollListBy(ListView listView, int i2) {
        Api19Impl.scrollListBy(listView, i2);
    }

    public static boolean canScrollList(ListView listView, int i2) {
        return Api19Impl.canScrollList(listView, i2);
    }

    private ListViewCompat() {
    }

    static class Api19Impl {
        private Api19Impl() {
        }

        static void scrollListBy(ListView listView, int i2) {
            listView.scrollListBy(i2);
        }

        static boolean canScrollList(ListView listView, int i2) {
            return listView.canScrollList(i2);
        }
    }
}
