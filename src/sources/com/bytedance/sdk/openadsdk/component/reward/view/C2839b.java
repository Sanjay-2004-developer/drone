package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2795l;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2797n;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: RewardFullBackUpEndCard.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.b */
/* loaded from: classes2.dex */
public class C2839b {

    /* renamed from: a */
    private final C2784a f10653a;

    /* renamed from: b */
    private RFEndCardBackUpLayout f10654b;

    /* renamed from: c */
    private boolean f10655c;

    /* renamed from: d */
    private C2797n f10656d;

    public C2839b(C2784a c2784a) {
        this.f10653a = c2784a;
    }

    /* renamed from: a */
    public void m15328a() {
        if (this.f10655c) {
            return;
        }
        this.f10655c = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.f10653a.f10089U.findViewById(C3174i.f13153ap);
        this.f10654b = rFEndCardBackUpLayout;
        rFEndCardBackUpLayout.m15323a(this.f10653a);
        if (this.f10653a.f10094a.mo16320at()) {
            this.f10656d = new C2797n(this.f10653a);
        }
    }

    /* renamed from: a */
    public void m15329a(AbstractC2860e abstractC2860e) {
        C3165ad.m18360a(this.f10654b, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        C2797n c2797n = this.f10656d;
        if (c2797n != null) {
            c2797n.m15047a(abstractC2860e);
        }
    }

    /* renamed from: b */
    public void m15331b() {
        C2528l.m13477b("TTAD.RFBackUpEndCard", "show: ");
        C3165ad.m18358a((View) this.f10654b, 0);
    }

    /* renamed from: a */
    public boolean m15330a(C2795l c2795l) {
        C2797n c2797n = this.f10656d;
        if (c2797n == null || !c2797n.m15048a(c2795l)) {
            return false;
        }
        C3165ad.m18358a((View) this.f10654b, 0);
        return true;
    }

    /* renamed from: c */
    public void m15332c() {
        C2797n c2797n = this.f10656d;
        if (c2797n != null) {
            c2797n.m15046a();
        }
    }

    /* renamed from: d */
    public void m15333d() {
        C2797n c2797n = this.f10656d;
        if (c2797n != null) {
            c2797n.m15049b();
        }
    }

    /* renamed from: e */
    public boolean m15334e() {
        C2797n c2797n = this.f10656d;
        if (c2797n != null) {
            return c2797n.m15050c();
        }
        return false;
    }
}
