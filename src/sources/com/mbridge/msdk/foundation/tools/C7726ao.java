package com.mbridge.msdk.foundation.tools;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: ViewUtil.java */
/* renamed from: com.mbridge.msdk.foundation.tools.ao */
/* loaded from: classes3.dex */
public final class C7726ao {
    /* renamed from: a */
    public static void m26337a(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }
}
