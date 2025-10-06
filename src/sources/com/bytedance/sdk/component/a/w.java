package com.bytedance.sdk.component.a;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: PermissionConfigRepository.java */
/* loaded from: classes2.dex */
class w {

    /* renamed from: a, reason: collision with root package name */
    private final Collection<String> f2365a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, v> f2366b;

    /* renamed from: c, reason: collision with root package name */
    private final k f2367c;

    /* renamed from: d, reason: collision with root package name */
    private final Set<a> f2368d;

    /* compiled from: PermissionConfigRepository.java */
    interface a {
    }

    v a(String str) {
        if (!this.f2365a.contains(str) && !TextUtils.equals(str, "host")) {
            throw new IllegalArgumentException("Namespace: " + str + " not registered.");
        }
        return a(str, null);
    }

    void a(a aVar) {
        this.f2368d.add(aVar);
    }

    void b(a aVar) {
        this.f2368d.remove(aVar);
    }

    private v a(String str, JSONObject jSONObject) {
        v vVar = this.f2366b.get(str);
        if (vVar == null) {
            v vVar2 = new v(str, this.f2367c.c(), this.f2367c.a(), this.f2367c.b(), jSONObject);
            this.f2366b.put(str, vVar2);
            return vVar2;
        }
        if (jSONObject == null) {
            return vVar;
        }
        vVar.a(jSONObject);
        return vVar;
    }
}
