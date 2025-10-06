package com.iab.omid.library.amazon.utils;

import android.view.View;

/* renamed from: com.iab.omid.library.amazon.utils.h */
/* loaded from: classes3.dex */
public final class C6532h {
    /* renamed from: a */
    public static String m19153a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    /* renamed from: b */
    public static View m19154b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* renamed from: c */
    public static float m19155c(View view) {
        return view.getZ();
    }

    /* renamed from: d */
    public static boolean m19156d(View view) {
        return m19153a(view) == null;
    }

    /* renamed from: e */
    public static boolean m19157e(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m19154b(view);
        }
        return true;
    }
}
