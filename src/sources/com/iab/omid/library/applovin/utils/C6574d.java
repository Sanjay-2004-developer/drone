package com.iab.omid.library.applovin.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.applovin.C6547a;

/* renamed from: com.iab.omid.library.applovin.utils.d */
/* loaded from: classes3.dex */
public final class C6574d {
    /* renamed from: a */
    public static void m19367a(String str) {
        if (!C6547a.f13730a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m19368a(String str, Exception exc) {
        if ((!C6547a.f13730a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
