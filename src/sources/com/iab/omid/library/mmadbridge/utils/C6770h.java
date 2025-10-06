package com.iab.omid.library.mmadbridge.utils;

import android.view.View;

/* renamed from: com.iab.omid.library.mmadbridge.utils.h */
/* loaded from: classes3.dex */
public final class C6770h {
    /* renamed from: a */
    public static String m20206a(View view) {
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
    public static View m20207b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* renamed from: c */
    public static float m20208c(View view) {
        return view.getZ();
    }

    /* renamed from: d */
    public static boolean m20209d(View view) {
        return m20206a(view) == null;
    }

    /* renamed from: e */
    public static boolean m20210e(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m20207b(view);
        }
        return true;
    }
}
