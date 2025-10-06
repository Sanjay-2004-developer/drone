package sg.bigo.ads.common.p480r;

import android.graphics.Rect;
import android.view.View;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.common.utils.C9136u;

/* renamed from: sg.bigo.ads.common.r.a */
/* loaded from: classes4.dex */
public final class C9115a {
    /* renamed from: a */
    public static boolean m30690a(View view, Rect rect) {
        if (view == null || !C9136u.m30813b(view)) {
            C9135t.m30806a();
            return false;
        }
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            return false;
        }
        return view.getGlobalVisibleRect(rect);
    }
}
