package com.bytedance.sdk.component.f.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: NetExecutor.java */
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: c, reason: collision with root package name */
    protected k f3867c;

    /* renamed from: d, reason: collision with root package name */
    protected String f3868d = null;

    /* renamed from: e, reason: collision with root package name */
    protected final Map<String, String> f3869e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    protected String f3870f = null;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f3871g = false;

    public c(k kVar) {
        this.f3867c = kVar;
        b(UUID.randomUUID().toString());
    }

    public void a(String str) {
        this.f3870f = str;
    }

    public void b(String str, String str2) {
        this.f3869e.put(str, str2);
    }

    public void d(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f3869e.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void b(String str) {
        this.f3868d = str;
    }

    public String b() {
        return this.f3868d;
    }

    protected void a(m.a aVar) {
        if (aVar != null && this.f3869e.size() > 0) {
            for (Map.Entry<String, String> entry : this.f3869e.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    aVar.b(key, value);
                }
            }
        }
    }
}
