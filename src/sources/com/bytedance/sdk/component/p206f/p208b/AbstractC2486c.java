package com.bytedance.sdk.component.p206f.p208b;

import android.text.TextUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: NetExecutor.java */
/* renamed from: com.bytedance.sdk.component.f.b.c */
/* loaded from: classes2.dex */
public abstract class AbstractC2486c {

    /* renamed from: c */
    protected AbstractC2340k f8565c;

    /* renamed from: d */
    protected String f8566d = null;

    /* renamed from: e */
    protected final Map<String, String> f8567e = new HashMap();

    /* renamed from: f */
    protected String f8568f = null;

    /* renamed from: g */
    protected boolean f8569g = false;

    public AbstractC2486c(AbstractC2340k abstractC2340k) {
        this.f8565c = abstractC2340k;
        m13250b(UUID.randomUUID().toString());
    }

    /* renamed from: a */
    public void m13248a(String str) {
        this.f8568f = str;
    }

    /* renamed from: b */
    public void m13251b(String str, String str2) {
        this.f8567e.put(str, str2);
    }

    /* renamed from: d */
    public void m13252d(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f8567e.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* renamed from: b */
    public void m13250b(String str) {
        this.f8566d = str;
    }

    /* renamed from: b */
    public String m13249b() {
        return this.f8566d;
    }

    /* renamed from: a */
    protected void m13247a(AbstractC2342m.a aVar) {
        if (aVar != null && this.f8567e.size() > 0) {
            for (Map.Entry<String, String> entry : this.f8567e.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    aVar.m12456b(key, value);
                }
            }
        }
    }
}
