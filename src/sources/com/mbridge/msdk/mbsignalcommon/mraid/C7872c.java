package com.mbridge.msdk.mbsignalcommon.mraid;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: MraidUriUtil.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.c */
/* loaded from: classes3.dex */
public final class C7872c {

    /* renamed from: a */
    private static volatile ConcurrentHashMap<String, String> f21886a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static ArrayList<String> f21887b = new ArrayList<>();

    /* renamed from: a */
    public static C7877a m27053a(WindVaneWebView windVaneWebView, String str) {
        Set<String> unmodifiableSet;
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.contains(CampaignEx.JSON_KEY_MRAID)) {
            return null;
        }
        C7877a c7877a = new C7877a();
        c7877a.f21921d = C7746u.m26415b("n+ztLkxpVTzBLkxgHN==");
        c7877a.f21922e = parse.getHost();
        int i2 = 0;
        if (f21887b.size() == 0) {
            for (Method method : InterfaceC7871b.class.getDeclaredMethods()) {
                f21887b.add(method.getName());
            }
        }
        if (!f21887b.contains(c7877a.f21922e) && windVaneWebView != null) {
            String campaignId = windVaneWebView.getCampaignId();
            String str2 = c7877a.f21922e;
            if (!TextUtils.isEmpty(campaignId)) {
                if (f21886a.containsKey(campaignId)) {
                    String str3 = f21886a.get(campaignId);
                    if (!TextUtils.isEmpty(str2) && !str3.contains(str2)) {
                        if (str3.length() > 0) {
                            str3 = str3.concat(",");
                        }
                        f21886a.put(campaignId, str3.concat(str2));
                    }
                } else {
                    f21886a.put(campaignId, str2);
                }
            }
            C7870a.a.f21885a.m27045a(windVaneWebView, c7877a.f21922e);
            C7870a.a.f21885a.m27046a(windVaneWebView, c7877a.f21922e, "Specified command is not implemented");
            return null;
        }
        String encodedQuery = parse.getEncodedQuery();
        if (encodedQuery == null) {
            unmodifiableSet = Collections.emptySet();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            do {
                int indexOf = encodedQuery.indexOf(38, i2);
                if (indexOf == -1) {
                    indexOf = encodedQuery.length();
                }
                int indexOf2 = encodedQuery.indexOf(61, i2);
                if (indexOf2 > indexOf || indexOf2 == -1) {
                    indexOf2 = indexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i2, indexOf2)));
                i2 = indexOf + 1;
            } while (i2 < encodedQuery.length());
            unmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str4 : unmodifiableSet) {
                jSONObject.put(str4, parse.getQueryParameter(str4));
            }
            c7877a.f21923f = jSONObject.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return c7877a;
    }

    /* renamed from: a */
    public static String m27054a(String str) {
        if (f21886a.containsKey(str)) {
            return f21886a.get(str);
        }
        return null;
    }

    /* renamed from: b */
    public static void m27055b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f21886a.remove(str);
    }
}
