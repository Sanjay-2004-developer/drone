package sg.bigo.ads.common.utils;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Window;
import android.widget.ProgressBar;

/* renamed from: sg.bigo.ads.common.utils.s */
/* loaded from: classes4.dex */
public final class C9134s {
    /* renamed from: a */
    public static void m30802a(Context context, ProgressBar progressBar, int i2) {
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        indeterminateDrawable.setTint(C9116a.m30700c(context, R.color.white));
        progressBar.setIndeterminateDrawable(indeterminateDrawable);
    }

    /* renamed from: a */
    public static void m30803a(Window window) {
        window.getDecorView().setSystemUiVisibility(5894);
    }
}
