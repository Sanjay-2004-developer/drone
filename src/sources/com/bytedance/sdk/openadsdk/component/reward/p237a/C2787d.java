package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import org.json.JSONObject;

/* compiled from: RewardFullDownloadManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.d */
/* loaded from: classes2.dex */
public class C2787d {

    /* renamed from: a */
    InterfaceC3194c f10126a;

    /* renamed from: b */
    private final AbstractC2944q f10127b;

    /* renamed from: c */
    private final String f10128c;

    /* renamed from: d */
    private boolean f10129d;

    /* renamed from: e */
    private final C2784a f10130e;

    /* compiled from: RewardFullDownloadManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.d$a */
    public interface a {
        /* renamed from: a */
        void mo14735a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, int i2, int i3, int i4);

        /* renamed from: a */
        void mo14736a(String str, JSONObject jSONObject);
    }

    public C2787d(C2784a c2784a) {
        this.f10130e = c2784a;
        this.f10127b = c2784a.f10094a;
        this.f10128c = c2784a.f10100g;
    }

    /* renamed from: a */
    public void m14731a() {
        if (this.f10129d) {
            return;
        }
        this.f10129d = true;
        m14730d();
    }

    /* renamed from: d */
    private void m14730d() {
        if (!C3136b.m18071c() && this.f10127b.mo16238M() == 4) {
            this.f10126a = C3195d.m18516a(this.f10130e.f10091W, this.f10127b, this.f10128c);
        }
        if (this.f10126a == null) {
            this.f10126a = C3195d.m18516a(this.f10130e.f10090V, this.f10127b, this.f10128c);
        }
    }

    /* renamed from: b */
    public void m14733b() {
        InterfaceC3194c interfaceC3194c = this.f10126a;
        if (interfaceC3194c != null) {
            interfaceC3194c.mo18514d();
        }
    }

    /* renamed from: c */
    public InterfaceC3194c m14734c() {
        return this.f10126a;
    }

    /* renamed from: a */
    public void m14732a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, int i2, int i3, int i4, a aVar) {
        if (this.f10126a != null) {
            int id = view.getId();
            if (id == C3174i.f13193e) {
                aVar.mo14736a("click_play_star_level", null);
                return;
            }
            if (id == C3174i.f13192d) {
                aVar.mo14736a("click_play_star_nums", null);
                return;
            } else if (id == C3174i.f13191c) {
                aVar.mo14736a("click_play_source", null);
                return;
            } else {
                if (id == C3174i.f13164b) {
                    aVar.mo14736a("click_play_logo", null);
                    return;
                }
                return;
            }
        }
        aVar.mo14735a(view, f2, f3, f4, f5, sparseArray, i2, i3, i4);
    }
}
