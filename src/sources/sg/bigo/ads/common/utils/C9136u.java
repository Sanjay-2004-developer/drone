package sg.bigo.ads.common.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p479q.C9113b;

/* renamed from: sg.bigo.ads.common.utils.u */
/* loaded from: classes4.dex */
public final class C9136u {
    /* renamed from: a */
    public static View m30808a(Context context, View view) {
        View view2 = null;
        View findViewById = !(context instanceof Activity) ? null : ((Activity) context).getWindow().getDecorView().findViewById(R.id.content);
        if (view != null) {
            if (!view.isAttachedToWindow()) {
                C9080a.m30535b("Views", "Attempting to call View#getRootView() on an unattached View.");
            }
            View rootView = view.getRootView();
            if (rootView != null && (view2 = rootView.findViewById(R.id.content)) == null) {
                view2 = rootView;
            }
        }
        return findViewById != null ? findViewById : view2;
    }

    /* renamed from: a */
    public static void m30809a(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
            return;
        }
        C9080a.m30532a(0, "Views", "parent is not a view group, parent:" + view.getParent());
    }

    /* renamed from: a */
    public static void m30810a(View view, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, int i2) {
        if (view == null || viewGroup == null) {
            return;
        }
        if (view.getParent() == null) {
            if (layoutParams == null) {
                viewGroup.addView(view, i2);
                return;
            } else {
                viewGroup.addView(view, i2, layoutParams);
                return;
            }
        }
        if (view.getParent() != viewGroup) {
            m30809a(view);
            if (layoutParams == null) {
                viewGroup.addView(view, i2);
            } else {
                viewGroup.addView(view, i2, layoutParams);
            }
        }
    }

    /* renamed from: a */
    public static boolean m30811a(int i2, int i3, View view) {
        return i2 >= view.getLeft() && i2 <= view.getRight() && i3 >= view.getTop() && i3 <= view.getBottom();
    }

    /* renamed from: a */
    public static boolean m30812a(View view, int i2, int i3) {
        return i2 >= 0 && i2 <= view.getWidth() && i3 >= 0 && i3 <= view.getHeight();
    }

    /* renamed from: b */
    public static boolean m30813b(View view) {
        Object parent;
        if (C9113b.m30678c() || view.getWindowVisibility() != 0) {
            return false;
        }
        while (view.getVisibility() == 0 && view.getAlpha() >= 0.9f && (parent = view.getParent()) != null) {
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
            if (view == null) {
                return false;
            }
        }
        return false;
    }
}
