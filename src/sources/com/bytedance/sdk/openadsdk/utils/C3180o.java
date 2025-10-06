package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;

/* compiled from: NetUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.o */
/* loaded from: classes2.dex */
public class C3180o {
    /* renamed from: a */
    public static void m18445a(SSWebView sSWebView, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpHeaders.REFERER, TTAdConstant.REQUEST_HEAD_REFERER);
        sSWebView.m13587a(str, hashMap);
    }
}
