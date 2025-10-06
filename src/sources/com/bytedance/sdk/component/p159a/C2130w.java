package com.bytedance.sdk.component.p159a;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: PermissionConfigRepository.java */
/* renamed from: com.bytedance.sdk.component.a.w */
/* loaded from: classes2.dex */
class C2130w {

    /* renamed from: a */
    private final Collection<String> f6899a;

    /* renamed from: b */
    private final Map<String, C2129v> f6900b;

    /* renamed from: c */
    private final InterfaceC2118k f6901c;

    /* renamed from: d */
    private final Set<a> f6902d;

    /* compiled from: PermissionConfigRepository.java */
    /* renamed from: com.bytedance.sdk.component.a.w$a */
    interface a {
    }

    /* renamed from: a */
    C2129v m11194a(String str) {
        if (!this.f6899a.contains(str) && !TextUtils.equals(str, "host")) {
            throw new IllegalArgumentException("Namespace: " + str + " not registered.");
        }
        return m11193a(str, null);
    }

    /* renamed from: a */
    void m11195a(a aVar) {
        this.f6902d.add(aVar);
    }

    /* renamed from: b */
    void m11196b(a aVar) {
        this.f6902d.remove(aVar);
    }

    /* renamed from: a */
    private C2129v m11193a(String str, JSONObject jSONObject) {
        C2129v c2129v = this.f6900b.get(str);
        if (c2129v == null) {
            C2129v c2129v2 = new C2129v(str, this.f6901c.m11139c(), this.f6901c.m11137a(), this.f6901c.m11138b(), jSONObject);
            this.f6900b.put(str, c2129v2);
            return c2129v2;
        }
        if (jSONObject == null) {
            return c2129v;
        }
        c2129v.m11192a(jSONObject);
        return c2129v;
    }
}
