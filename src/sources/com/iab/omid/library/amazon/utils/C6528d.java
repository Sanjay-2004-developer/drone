package com.iab.omid.library.amazon.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.amazon.C6501a;

/* renamed from: com.iab.omid.library.amazon.utils.d */
/* loaded from: classes3.dex */
public final class C6528d {
    /* renamed from: a */
    public static void m19133a(String str) {
        if (!C6501a.f13604a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m19134a(String str, Exception exc) {
        if ((!C6501a.f13604a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
