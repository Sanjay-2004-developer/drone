package com.bytedance.sdk.openadsdk.p259f;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ImageLoaderLogListenerWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.f.b */
/* loaded from: classes2.dex */
public class C3065b<T> implements InterfaceC2408o<T> {

    /* renamed from: a */
    private final long f12541a = SystemClock.elapsedRealtime();

    /* renamed from: b */
    private final String f12542b;

    /* renamed from: c */
    private final InterfaceC2408o<T> f12543c;

    /* renamed from: d */
    private final AbstractC2944q f12544d;

    public C3065b(AbstractC2944q abstractC2944q, String str, InterfaceC2408o<T> interfaceC2408o) {
        this.f12543c = interfaceC2408o;
        this.f12544d = abstractC2944q;
        this.f12542b = str;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
    /* renamed from: a */
    public void mo12076a(InterfaceC2404k<T> interfaceC2404k) {
        InterfaceC2408o<T> interfaceC2408o = this.f12543c;
        if (interfaceC2408o != null) {
            interfaceC2408o.mo12076a(interfaceC2404k);
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime() - this.f12541a;
        String m18276a = C3164ac.m18276a(this.f12544d);
        if (TextUtils.isEmpty(m18276a)) {
            return;
        }
        final int mo12694f = interfaceC2404k.mo12694f() / 1024;
        boolean mo12693e = interfaceC2404k.mo12693e();
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC2944q abstractC2944q = this.f12544d;
        final int i2 = mo12693e ? 1 : 0;
        C2703c.m14203a(currentTimeMillis, abstractC2944q, m18276a, "load_image_success", (JSONObject) null, (C2729g) null, new InterfaceC2700a() { // from class: com.bytedance.sdk.openadsdk.f.b.1
            @Override // com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a
            /* renamed from: a */
            public void mo13662a(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                jSONObject2.put("url", C3065b.this.f12542b);
                jSONObject2.put("preload_size", mo12694f);
                jSONObject2.put("local_cache", i2);
                jSONObject.put("ad_extra_data", jSONObject2.toString());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
            }
        });
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
    /* renamed from: a */
    public void mo12075a(final int i2, final String str, Throwable th) {
        InterfaceC2408o<T> interfaceC2408o = this.f12543c;
        if (interfaceC2408o != null) {
            interfaceC2408o.mo12075a(i2, str, th);
        }
        AbstractC2944q abstractC2944q = this.f12544d;
        if (abstractC2944q != null) {
            String m18276a = C3164ac.m18276a(abstractC2944q);
            if (TextUtils.isEmpty(m18276a)) {
                return;
            }
            final long elapsedRealtime = SystemClock.elapsedRealtime() - this.f12541a;
            C2703c.m14203a(System.currentTimeMillis(), this.f12544d, m18276a, "load_image_error", (JSONObject) null, (C2729g) null, new InterfaceC2700a() { // from class: com.bytedance.sdk.openadsdk.f.b.2
                @Override // com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a
                /* renamed from: a */
                public void mo13662a(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error_code", i2);
                    jSONObject2.put("error_message", str);
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                    jSONObject2.put("url", C3065b.this.f12542b);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                }
            });
        }
    }
}
