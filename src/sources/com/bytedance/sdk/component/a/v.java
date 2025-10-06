package com.bytedance.sdk.component.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.a.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PermissionConfig.java */
/* loaded from: classes2.dex */
class v {

    /* renamed from: b, reason: collision with root package name */
    private final LruCache<String, c> f2352b;

    /* renamed from: c, reason: collision with root package name */
    private final k.a f2353c;

    /* renamed from: d, reason: collision with root package name */
    private final String f2354d;

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, List<b>> f2351a = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f2355e = false;

    /* compiled from: PermissionConfig.java */
    static final class c {

        /* renamed from: a, reason: collision with root package name */
        x f2362a = x.PUBLIC;

        /* renamed from: b, reason: collision with root package name */
        Set<String> f2363b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        Set<String> f2364c = new HashSet();

        c() {
        }
    }

    v(String str, int i2, k.a aVar, final Executor executor, JSONObject jSONObject) {
        this.f2354d = str;
        if (i2 <= 0) {
            this.f2352b = new LruCache<>(16);
        } else {
            this.f2352b = new LruCache<>(i2);
        }
        this.f2353c = aVar;
        if (jSONObject == null) {
            aVar.a(d(str), new k.a.InterfaceC0105a() { // from class: com.bytedance.sdk.component.a.v.1
            });
        } else {
            a(jSONObject);
        }
    }

    void a(JSONObject jSONObject) {
        b(jSONObject);
        this.f2353c.a(d(this.f2354d), jSONObject.toString());
    }

    c a(String str, Set<String> set) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String builder = new Uri.Builder().scheme(scheme).authority(authority).path(parse.getPath()).toString();
        c cVar = new c();
        if (authority == null || authority.isEmpty()) {
            cVar.f2362a = x.PUBLIC;
            return cVar;
        }
        for (String str2 : set) {
            if (!authority.equals(str2)) {
                if (authority.endsWith("." + str2)) {
                }
            }
            cVar.f2362a = x.PRIVATE;
            return cVar;
        }
        c cVar2 = this.f2352b.get(builder);
        return cVar2 != null ? cVar2 : a(builder);
    }

    private void b(JSONObject jSONObject) {
        this.f2351a.clear();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                LinkedList linkedList = new LinkedList();
                this.f2351a.put(next, linkedList);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    linkedList.add(c(jSONArray.getJSONObject(i2)));
                }
            }
        } catch (JSONException e2) {
            i.b("Parse configurations failed, response: " + jSONObject.toString(), e2);
        }
        this.f2355e = true;
    }

    private c a(String str) throws a {
        c cVar = new c();
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String b2 = b(authority);
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(authority) || b2 == null) {
            cVar.f2362a = x.PUBLIC;
            return cVar;
        }
        List<b> c2 = c(b2);
        if (c2 == null) {
            return cVar;
        }
        for (b bVar : c2) {
            if (bVar.f2358a.matcher(str).find()) {
                if (bVar.f2359b.compareTo(cVar.f2362a) >= 0) {
                    cVar.f2362a = bVar.f2359b;
                }
                cVar.f2363b.addAll(bVar.f2360c);
                cVar.f2364c.addAll(bVar.f2361d);
            }
        }
        this.f2352b.put(str, cVar);
        return cVar;
    }

    /* compiled from: PermissionConfig.java */
    static class a extends IllegalStateException {
        a(String str) {
            super(str);
        }
    }

    private static String b(String str) {
        String[] split;
        int length;
        if (str == null || (length = (split = str.split("[.]")).length) < 2) {
            return null;
        }
        if (length == 2) {
            return str;
        }
        return split[length - 2] + "." + split[length - 1];
    }

    private List<b> c(String str) throws a {
        if (!this.f2355e) {
            throw new a("Permission config is outdated!");
        }
        return this.f2351a.get(str);
    }

    private static b c(JSONObject jSONObject) throws JSONException {
        b bVar = new b();
        bVar.f2358a = Pattern.compile(jSONObject.getString("pattern"));
        bVar.f2359b = x.a(jSONObject.getString("group"));
        bVar.f2360c = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("included_methods");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                bVar.f2360c.add(optJSONArray.getString(i2));
            }
        }
        bVar.f2361d = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (optJSONArray2 != null) {
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                bVar.f2361d.add(optJSONArray2.getString(i3));
            }
        }
        return bVar;
    }

    private static String d(String str) {
        return "com.bytedance.ies.web.jsbridge2.PermissionConfig." + str;
    }

    /* compiled from: PermissionConfig.java */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        Pattern f2358a;

        /* renamed from: b, reason: collision with root package name */
        x f2359b;

        /* renamed from: c, reason: collision with root package name */
        List<String> f2360c;

        /* renamed from: d, reason: collision with root package name */
        List<String> f2361d;

        private b() {
        }
    }
}
