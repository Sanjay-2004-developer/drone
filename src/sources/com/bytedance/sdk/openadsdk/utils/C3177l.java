package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C3046x;

/* compiled from: JsBridgeUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.l */
/* loaded from: classes2.dex */
public class C3177l {
    /* renamed from: a */
    public static void m18434a(Uri uri, C3046x c3046x) {
        if (c3046x == null || !c3046x.m17578a(uri)) {
            return;
        }
        try {
            c3046x.m17583b(uri);
        } catch (Exception e2) {
            C2528l.m13486d("WebView", "TTAndroidObj handleUri exception: " + e2);
        }
    }

    /* renamed from: a */
    public static String m18433a(WebView webView, int i2) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i2;
    }
}
