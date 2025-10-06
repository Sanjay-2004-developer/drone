package com.iab.omid.library.adcolony.p290d;

import android.view.View;

/* renamed from: com.iab.omid.library.adcolony.d.f */
/* loaded from: classes3.dex */
public final class C6483f {
    /* renamed from: a */
    public static float m18893a(View view) {
        return view.getZ();
    }

    /* renamed from: b */
    public static View m18894b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m18895c(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m18894b(view);
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m18896d(View view) {
        return m18897e(view) == null;
    }

    /* renamed from: e */
    public static String m18897e(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility != 0) {
            return visibility != 4 ? visibility != 8 ? "viewNotVisible" : "viewGone" : "viewInvisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }
}
