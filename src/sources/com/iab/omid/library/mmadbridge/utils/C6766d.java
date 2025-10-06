package com.iab.omid.library.mmadbridge.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.mmadbridge.C6739a;

/* renamed from: com.iab.omid.library.mmadbridge.utils.d */
/* loaded from: classes3.dex */
public final class C6766d {
    /* renamed from: a */
    public static void m20186a(String str) {
        if (!C6739a.f14288a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m20187a(String str, Exception exc) {
        if ((!C6739a.f14288a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
