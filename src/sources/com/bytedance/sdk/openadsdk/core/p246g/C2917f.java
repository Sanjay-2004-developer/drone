package com.bytedance.sdk.openadsdk.core.p246g;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ViewabilitySessionManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.f */
/* loaded from: classes2.dex */
public class C2917f {

    /* renamed from: a */
    final Set<Pair<View, FriendlyObstructionPurpose>> f11117a = new HashSet();

    /* renamed from: b */
    private C2918g f11118b;

    private C2917f() {
        C2916e.m15833a(C2985o.m16723a());
    }

    /* renamed from: e */
    private Handler m15855e() {
        return C2524h.m13460b();
    }

    /* renamed from: a */
    public static C2917f m15839a() {
        return new C2917f();
    }

    /* renamed from: a */
    public void m15863a(final WebView webView) {
        if (webView == null || this.f11118b != null) {
            return;
        }
        if (C1912a.m10373b()) {
            m15850b(webView);
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.1
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15850b(webView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15850b(WebView webView) {
        try {
            if (this.f11118b == null) {
                this.f11118b = C2919h.m15883a(webView);
            }
        } catch (Throwable th) {
            C2528l.m13485d("createWebViewSession failed : " + th);
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createWebViewSession");
            hashMap.put("message", th.getMessage());
            C2916e.m15834a(hashMap);
        }
    }

    /* renamed from: a */
    public void m15862a(final View view, final Set<C2921j> set) {
        if (this.f11118b != null) {
            return;
        }
        if (view == null || set == null) {
            C2528l.m13481c("video view or view ability Vendors is null");
        } else if (C1912a.m10373b()) {
            m15849b(view, set);
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.4
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15849b(view, (Set<C2921j>) set);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15849b(View view, Set<C2921j> set) {
        try {
            if (this.f11118b == null) {
                this.f11118b = C2919h.m15882a(view, set);
            }
        } catch (Throwable th) {
            C2528l.m13485d("createVideoSession failed : " + th);
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createVideoSession");
            hashMap.put("message", th.getMessage());
            C2916e.m15834a(hashMap);
        }
    }

    /* renamed from: b */
    public void m15866b() {
        if (C1912a.m10373b()) {
            m15856f();
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.5
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15856f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m15856f() {
        if (this.f11118b != null) {
            try {
                m15861a((View) null, (FriendlyObstructionPurpose) null);
                this.f11118b.m15878b();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m15865a(final boolean z, final float f2) {
        if (C1912a.m10373b()) {
            m15853b(z, f2);
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.6
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15853b(z, f2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15853b(boolean z, float f2) {
        if (this.f11118b != null) {
            try {
                m15861a((View) null, (FriendlyObstructionPurpose) null);
                this.f11118b.mo15876a(z, f2);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public void m15868c() {
        if (C1912a.m10373b()) {
            m15857g();
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.7
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15857g();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m15857g() {
        C2918g c2918g = this.f11118b;
        if (c2918g != null) {
            try {
                c2918g.m15881d();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: d */
    public void m15869d() {
        if (C1912a.m10373b()) {
            m15858h();
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.8
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15858h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m15858h() {
        C2918g c2918g = this.f11118b;
        if (c2918g != null) {
            try {
                c2918g.m15880c();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m15861a(final View view, final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (C1912a.m10373b()) {
            m15848b(view, friendlyObstructionPurpose);
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.9
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15848b(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15848b(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C2918g c2918g = this.f11118b;
        try {
            if (c2918g == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.f11117a.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                c2918g.m15873a(view, friendlyObstructionPurpose);
            }
            if (this.f11117a.size() > 0) {
                c2918g.m15874a(this.f11117a);
                this.f11117a.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m15860a(final long j2, final boolean z) {
        if (C1912a.m10373b()) {
            m15867b(j2, z);
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.10
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15867b(j2, z);
                }
            });
        }
    }

    /* renamed from: b */
    public void m15867b(long j2, boolean z) {
        C2918g c2918g = this.f11118b;
        if (c2918g != null) {
            try {
                c2918g.mo15870a(j2 / 1000.0f, z);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m15864a(final boolean z) {
        if (C1912a.m10373b()) {
            m15852b(z);
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.2
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15852b(z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15852b(boolean z) {
        C2918g c2918g = this.f11118b;
        if (c2918g != null) {
            try {
                c2918g.mo15875a(z);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m15859a(final int i2) {
        if (C1912a.m10373b()) {
            m15847b(i2);
        } else {
            m15855e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.f.3
                @Override // java.lang.Runnable
                public void run() {
                    C2917f.this.m15847b(i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15847b(int i2) {
        C2918g c2918g = this.f11118b;
        if (c2918g != null) {
            try {
                c2918g.mo15879b(i2);
            } catch (Throwable unused) {
            }
        }
    }
}
