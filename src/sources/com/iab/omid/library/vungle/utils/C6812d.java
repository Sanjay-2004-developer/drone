package com.iab.omid.library.vungle.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.vungle.C6785a;

/* renamed from: com.iab.omid.library.vungle.utils.d */
/* loaded from: classes3.dex */
public final class C6812d {
    /* renamed from: a */
    public static void m20421a(String str) {
        if (!C6785a.f14413a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m20422a(String str, Exception exc) {
        if ((!C6785a.f14413a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
