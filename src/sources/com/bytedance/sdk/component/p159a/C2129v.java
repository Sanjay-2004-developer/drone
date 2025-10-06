package com.bytedance.sdk.component.p159a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.p159a.InterfaceC2118k;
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
/* renamed from: com.bytedance.sdk.component.a.v */
/* loaded from: classes2.dex */
class C2129v {

    /* renamed from: b */
    private final LruCache<String, c> f6886b;

    /* renamed from: c */
    private final InterfaceC2118k.a f6887c;

    /* renamed from: d */
    private final String f6888d;

    /* renamed from: a */
    private final Map<String, List<b>> f6885a = new ConcurrentHashMap();

    /* renamed from: e */
    private volatile boolean f6889e = false;

    /* compiled from: PermissionConfig.java */
    /* renamed from: com.bytedance.sdk.component.a.v$c */
    static final class c {

        /* renamed from: a */
        EnumC2131x f6896a = EnumC2131x.PUBLIC;

        /* renamed from: b */
        Set<String> f6897b = new HashSet();

        /* renamed from: c */
        Set<String> f6898c = new HashSet();

        c() {
        }
    }

    C2129v(String str, int i2, InterfaceC2118k.a aVar, final Executor executor, JSONObject jSONObject) {
        this.f6888d = str;
        if (i2 <= 0) {
            this.f6886b = new LruCache<>(16);
        } else {
            this.f6886b = new LruCache<>(i2);
        }
        this.f6887c = aVar;
        if (jSONObject == null) {
            aVar.m11140a(m11190d(str), new InterfaceC2118k.a.InterfaceC9431a() { // from class: com.bytedance.sdk.component.a.v.1
            });
        } else {
            m11192a(jSONObject);
        }
    }

    /* renamed from: a */
    void m11192a(JSONObject jSONObject) {
        m11187b(jSONObject);
        this.f6887c.m11141a(m11190d(this.f6888d), jSONObject.toString());
    }

    /* renamed from: a */
    c m11191a(String str, Set<String> set) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String builder = new Uri.Builder().scheme(scheme).authority(authority).path(parse.getPath()).toString();
        c cVar = new c();
        if (authority == null || authority.isEmpty()) {
            cVar.f6896a = EnumC2131x.PUBLIC;
            return cVar;
        }
        for (String str2 : set) {
            if (!authority.equals(str2)) {
                if (authority.endsWith("." + str2)) {
                }
            }
            cVar.f6896a = EnumC2131x.PRIVATE;
            return cVar;
        }
        c cVar2 = this.f6886b.get(builder);
        return cVar2 != null ? cVar2 : m11185a(builder);
    }

    /* renamed from: b */
    private void m11187b(JSONObject jSONObject) {
        this.f6885a.clear();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                LinkedList linkedList = new LinkedList();
                this.f6885a.put(next, linkedList);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    linkedList.add(m11188c(jSONArray.getJSONObject(i2)));
                }
            }
        } catch (JSONException e2) {
            C2116i.m11128b("Parse configurations failed, response: " + jSONObject.toString(), e2);
        }
        this.f6889e = true;
    }

    /* renamed from: a */
    private c m11185a(String str) throws a {
        c cVar = new c();
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String m11186b = m11186b(authority);
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(authority) || m11186b == null) {
            cVar.f6896a = EnumC2131x.PUBLIC;
            return cVar;
        }
        List<b> m11189c = m11189c(m11186b);
        if (m11189c == null) {
            return cVar;
        }
        for (b bVar : m11189c) {
            if (bVar.f6892a.matcher(str).find()) {
                if (bVar.f6893b.compareTo(cVar.f6896a) >= 0) {
                    cVar.f6896a = bVar.f6893b;
                }
                cVar.f6897b.addAll(bVar.f6894c);
                cVar.f6898c.addAll(bVar.f6895d);
            }
        }
        this.f6886b.put(str, cVar);
        return cVar;
    }

    /* compiled from: PermissionConfig.java */
    /* renamed from: com.bytedance.sdk.component.a.v$a */
    static class a extends IllegalStateException {
        a(String str) {
            super(str);
        }
    }

    /* renamed from: b */
    private static String m11186b(String str) {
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

    /* renamed from: c */
    private List<b> m11189c(String str) throws a {
        if (!this.f6889e) {
            throw new a("Permission config is outdated!");
        }
        return this.f6885a.get(str);
    }

    /* renamed from: c */
    private static b m11188c(JSONObject jSONObject) throws JSONException {
        b bVar = new b();
        bVar.f6892a = Pattern.compile(jSONObject.getString("pattern"));
        bVar.f6893b = EnumC2131x.m11197a(jSONObject.getString("group"));
        bVar.f6894c = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("included_methods");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                bVar.f6894c.add(optJSONArray.getString(i2));
            }
        }
        bVar.f6895d = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (optJSONArray2 != null) {
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                bVar.f6895d.add(optJSONArray2.getString(i3));
            }
        }
        return bVar;
    }

    /* renamed from: d */
    private static String m11190d(String str) {
        return "com.bytedance.ies.web.jsbridge2.PermissionConfig." + str;
    }

    /* compiled from: PermissionConfig.java */
    /* renamed from: com.bytedance.sdk.component.a.v$b */
    private static final class b {

        /* renamed from: a */
        Pattern f6892a;

        /* renamed from: b */
        EnumC2131x f6893b;

        /* renamed from: c */
        List<String> f6894c;

        /* renamed from: d */
        List<String> f6895d;

        private b() {
        }
    }
}
