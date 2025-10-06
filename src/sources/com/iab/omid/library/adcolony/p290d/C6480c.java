package com.iab.omid.library.adcolony.p290d;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.adcolony.C6459a;

/* renamed from: com.iab.omid.library.adcolony.d.c */
/* loaded from: classes3.dex */
public final class C6480c {
    /* renamed from: a */
    public static void m18877a(String str) {
        if (!C6459a.f13487a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m18878a(String str, Exception exc) {
        if ((!C6459a.f13487a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
