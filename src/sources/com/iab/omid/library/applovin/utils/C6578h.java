package com.iab.omid.library.applovin.utils;

import android.view.View;

/* renamed from: com.iab.omid.library.applovin.utils.h */
/* loaded from: classes3.dex */
public final class C6578h {
    /* renamed from: a */
    public static String m19387a(View view) {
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
    public static View m19388b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* renamed from: c */
    public static float m19389c(View view) {
        return view.getZ();
    }

    /* renamed from: d */
    public static boolean m19390d(View view) {
        return m19387a(view) == null;
    }

    /* renamed from: e */
    public static boolean m19391e(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m19388b(view);
        }
        return true;
    }
}
