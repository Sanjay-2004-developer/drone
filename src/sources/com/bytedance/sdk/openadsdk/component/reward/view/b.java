package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.component.reward.a.n;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

/* compiled from: RewardFullBackUpEndCard.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.reward.a.a f5721a;

    /* renamed from: b, reason: collision with root package name */
    private RFEndCardBackUpLayout f5722b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5723c;

    /* renamed from: d, reason: collision with root package name */
    private n f5724d;

    public b(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.f5721a = aVar;
    }

    public void a() {
        if (this.f5723c) {
            return;
        }
        this.f5723c = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.f5721a.U.findViewById(i.ap);
        this.f5722b = rFEndCardBackUpLayout;
        rFEndCardBackUpLayout.a(this.f5721a);
        if (this.f5721a.f5216a.at()) {
            this.f5724d = new n(this.f5721a);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.e eVar) {
        ad.a(this.f5722b, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        n nVar = this.f5724d;
        if (nVar != null) {
            nVar.a(eVar);
        }
    }

    public void b() {
        l.b("TTAD.RFBackUpEndCard", "show: ");
        ad.a((View) this.f5722b, 0);
    }

    public boolean a(com.bytedance.sdk.openadsdk.component.reward.a.l lVar) {
        n nVar = this.f5724d;
        if (nVar == null || !nVar.a(lVar)) {
            return false;
        }
        ad.a((View) this.f5722b, 0);
        return true;
    }

    public void c() {
        n nVar = this.f5724d;
        if (nVar != null) {
            nVar.a();
        }
    }

    public void d() {
        n nVar = this.f5724d;
        if (nVar != null) {
            nVar.b();
        }
    }

    public boolean e() {
        n nVar = this.f5724d;
        if (nVar != null) {
            return nVar.c();
        }
        return false;
    }
}
