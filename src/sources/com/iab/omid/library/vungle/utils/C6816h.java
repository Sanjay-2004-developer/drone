package com.iab.omid.library.vungle.utils;

import android.view.View;

/* renamed from: com.iab.omid.library.vungle.utils.h */
/* loaded from: classes3.dex */
public final class C6816h {
    /* renamed from: a */
    public static String m20441a(View view) {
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
    public static View m20442b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* renamed from: c */
    public static float m20443c(View view) {
        return view.getZ();
    }

    /* renamed from: d */
    public static boolean m20444d(View view) {
        return m20441a(view) == null;
    }

    /* renamed from: e */
    public static boolean m20445e(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m20442b(view);
        }
        return true;
    }
}
