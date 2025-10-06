package com.mbridge.msdk.foundation.tools;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

/* compiled from: ViewCoveredUtils.java */
/* renamed from: com.mbridge.msdk.foundation.tools.an */
/* loaded from: classes3.dex */
public final class C7725an {

    /* renamed from: a */
    private static boolean f21119a = false;

    /* renamed from: a */
    public static boolean m26334a(View view, int i2) {
        if (view == null) {
            return true;
        }
        if (view.getVisibility() != 0) {
            C7712aa.m26198d("ViewUtils", "Banner Judge : Banner's not visible.");
            return true;
        }
        if (view.getAlpha() < 0.5f) {
            C7712aa.m26198d("ViewUtils", "Banner Judge : Banner's alpha must set up 50%.");
            return true;
        }
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup) && ((ViewGroup) view.getParent()).getVisibility() != 0) {
            C7712aa.m26198d("ViewUtils", "View Judge : View's container is not visible.");
            return true;
        }
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        boolean z = ((float) ((rect.bottom - rect.top) * (rect.right - rect.left))) > ((float) (view.getMeasuredHeight() * view.getMeasuredWidth())) * (i2 == 1 ? 0.0f : 0.5f);
        boolean z2 = globalVisibleRect && z;
        C7712aa.m26198d("ViewUtils", "View Judge : partVisible is " + globalVisibleRect + " halfPercentVisible is " + z);
        StringBuilder sb = new StringBuilder("View Judge : totalViewVisible is ");
        sb.append(z2);
        C7712aa.m26198d("ViewUtils", sb.toString());
        if (!z2) {
            return true;
        }
        View view2 = view;
        while (view2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            for (int m26332a = m26332a(view2, viewGroup) + 1; m26332a < viewGroup.getChildCount(); m26332a++) {
                View childAt = viewGroup.getChildAt(m26332a);
                if (childAt.getVisibility() == 0 && m26335a(view, childAt, i2)) {
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) childAt;
                        if (viewGroup2.getChildCount() > 0) {
                            C7712aa.m26198d("ViewUtils", "View Judge : Covered by ViewGroup.");
                            boolean m26336a = m26336a(view, viewGroup2, i2);
                            f21119a = false;
                            if (m26336a) {
                                return true;
                            }
                        }
                    }
                    if (m26333a(childAt)) {
                        C7712aa.m26198d("ViewUtils", "View Judge : View Covered and Cover View is not transparent.");
                        return true;
                    }
                }
            }
            view2 = viewGroup;
        }
        C7712aa.m26198d("ViewUtils", "View Judge : Well done, View is not covered.");
        return false;
    }

    /* renamed from: a */
    private static boolean m26333a(View view) {
        return !(view != null && (view.getTag() instanceof String) && "mb_wm".equals(view.getTag())) && view.getBackground() != null && view.getBackground().getAlpha() > 127 && view.getAlpha() > 0.5f;
    }

    /* renamed from: a */
    private static boolean m26335a(View view, View view2, int i2) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        view2.getGlobalVisibleRect(rect2);
        if (!Rect.intersects(rect, rect2)) {
            return false;
        }
        int min = Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left);
        int min2 = Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top);
        return (i2 != 1 && (min * min2) * 2 >= view.getMeasuredHeight() * view.getMeasuredWidth()) || (i2 == 1 && min * min2 >= view.getMeasuredHeight() * view.getMeasuredWidth());
    }

    /* renamed from: a */
    private static int m26332a(View view, ViewGroup viewGroup) {
        int i2 = 0;
        while (i2 < viewGroup.getChildCount() && viewGroup.getChildAt(i2) != view) {
            i2++;
        }
        return i2;
    }

    /* renamed from: a */
    private static boolean m26336a(View view, ViewGroup viewGroup, int i2) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            C7712aa.m26198d("ViewUtils", "View Judge : Start Loop");
            View childAt = viewGroup.getChildAt(i3);
            if (childAt.getVisibility() == 0 && m26335a(view, childAt, i2)) {
                if ((childAt instanceof WebView) && childAt.getVisibility() == 0) {
                    C7712aa.m26198d("ViewUtils", "View Judge : View Covered by WebView.");
                    f21119a = true;
                }
                if (m26333a(childAt)) {
                    C7712aa.m26198d("ViewUtils", "View Judge : View Covered and Cover ViewGroup is not transparent.");
                    f21119a = true;
                }
                if (f21119a) {
                    break;
                }
                if (childAt instanceof ViewGroup) {
                    m26336a(view, (ViewGroup) childAt, i2);
                }
            }
        }
        return f21119a;
    }
}
