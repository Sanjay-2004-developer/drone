package com.iab.omid.library.ironsrc.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.ironsrc.C6693a;

/* renamed from: com.iab.omid.library.ironsrc.utils.d */
/* loaded from: classes3.dex */
public final class C6720d {
    /* renamed from: a */
    public static void m19951a(String str) {
        if (!C6693a.f14163a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m19952a(String str, Exception exc) {
        if ((!C6693a.f14163a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
