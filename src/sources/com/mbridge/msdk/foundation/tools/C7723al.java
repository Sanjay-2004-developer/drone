package com.mbridge.msdk.foundation.tools;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URL;

/* compiled from: UriUtil.java */
/* renamed from: com.mbridge.msdk.foundation.tools.al */
/* loaded from: classes3.dex */
public final class C7723al {
    /* renamed from: a */
    public static String m26319a(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? "" : new URL(str).getHost();
        } catch (Exception e2) {
            C7712aa.m26198d("UriUtil", e2.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public static String m26321b(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : new URL(str).getPath();
        } catch (Exception e2) {
            C7712aa.m26198d("UriUtil", e2.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    public static String m26320a(String str, String str2) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : Uri.parse(str).getQueryParameter(str2);
        } catch (Exception e2) {
            C7712aa.m26198d("UriUtil", e2.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public static int m26322c(String str) {
        try {
            if (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) {
                return 0;
            }
            return Uri.parse(str).getQueryParameterNames().size();
        } catch (Exception e2) {
            C7712aa.m26198d("UriUtil", e2.getMessage());
            return 0;
        }
    }
}
