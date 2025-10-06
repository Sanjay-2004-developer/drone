package com.mbridge.msdk.mbnative.controller;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;

/* compiled from: Views.java */
/* renamed from: com.mbridge.msdk.mbnative.controller.d */
/* loaded from: classes3.dex */
public final class C7849d {
    /* renamed from: a */
    private static View m26976a(View view) {
        if (view == null) {
            return null;
        }
        try {
            ViewCompat.isAttachedToWindow(view);
        } catch (Throwable unused) {
        }
        try {
            View rootView = view.getRootView();
            if (rootView == null) {
                return null;
            }
            View findViewById = rootView.findViewById(R.id.content);
            return findViewById != null ? findViewById : rootView;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static View m26975a(Context context, View view) {
        View view2 = null;
        if (context != null && (context instanceof Activity)) {
            view2 = ((Activity) context).getWindow().getDecorView().findViewById(R.id.content);
        }
        return view2 != null ? view2 : m26976a(view);
    }
}
