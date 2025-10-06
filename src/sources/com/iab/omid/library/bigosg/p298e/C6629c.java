package com.iab.omid.library.bigosg.p298e;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.bigosg.C6593a;

/* renamed from: com.iab.omid.library.bigosg.e.c */
/* loaded from: classes3.dex */
public final class C6629c {
    /* renamed from: a */
    public static void m19518a(String str) {
        if (!C6593a.f13859a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m19519a(String str, Exception exc) {
        if (C6593a.f13859a.booleanValue()) {
            TextUtils.isEmpty(str);
        }
        Log.e("OMIDLIB", str, exc);
    }
}
