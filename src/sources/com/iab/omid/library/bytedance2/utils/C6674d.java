package com.iab.omid.library.bytedance2.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.bytedance2.C6647a;

/* renamed from: com.iab.omid.library.bytedance2.utils.d */
/* loaded from: classes3.dex */
public final class C6674d {
    /* renamed from: a */
    public static void m19716a(String str) {
        if (!C6647a.f14037a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m19717a(String str, Exception exc) {
        if ((!C6647a.f14037a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
