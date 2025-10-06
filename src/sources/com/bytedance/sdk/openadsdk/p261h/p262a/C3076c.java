package com.bytedance.sdk.openadsdk.p261h.p262a;

import com.bytedance.sdk.component.p159a.AbstractC2111d;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.openadsdk.core.C3046x;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: DoNewClickEventMethod.java */
/* renamed from: com.bytedance.sdk.openadsdk.h.a.c */
/* loaded from: classes2.dex */
public class C3076c extends AbstractC2111d<JSONObject, JSONObject> {

    /* renamed from: a */
    private final WeakReference<C3046x> f12572a;

    @Override // com.bytedance.sdk.component.p159a.AbstractC2111d
    /* renamed from: d */
    protected void mo11101d() {
    }

    /* renamed from: a */
    public static void m17738a(C2125r c2125r, final C3046x c3046x) {
        c2125r.m11173a("newClickEvent", new AbstractC2111d.b() { // from class: com.bytedance.sdk.openadsdk.h.a.c.1
            @Override // com.bytedance.sdk.component.p159a.AbstractC2111d.b
            /* renamed from: a */
            public AbstractC2111d mo11105a() {
                return new C3076c(C3046x.this);
            }
        });
    }

    public C3076c(C3046x c3046x) {
        this.f12572a = new WeakReference<>(c3046x);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.p159a.AbstractC2111d
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo11097a(JSONObject jSONObject, C2113f c2113f) throws Exception {
        C3046x c3046x = this.f12572a.get();
        if (c3046x == null) {
            m11100c();
        } else {
            c3046x.m17589c(jSONObject);
        }
    }
}
