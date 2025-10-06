package com.bytedance.sdk.openadsdk.core.p246g;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* compiled from: ViewabilityTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.g */
/* loaded from: classes2.dex */
public class C2918g {

    /* renamed from: c */
    protected String f11142c;

    /* renamed from: d */
    protected VastProperties f11143d;

    /* renamed from: e */
    private final AdSession f11144e;

    /* renamed from: f */
    private final AdEvents f11145f;

    /* renamed from: g */
    private boolean f11146g = false;

    /* renamed from: a */
    protected boolean f11140a = false;

    /* renamed from: b */
    protected int f11141b = 0;

    /* renamed from: a */
    void mo15870a(float f2, boolean z) {
    }

    /* renamed from: a */
    public void mo15875a(boolean z) {
    }

    /* renamed from: a */
    public void mo15876a(boolean z, float f2) {
    }

    /* renamed from: b */
    void mo15879b(int i2) {
    }

    public C2918g(AdSession adSession, AdEvents adEvents, View view) {
        this.f11144e = adSession;
        this.f11145f = adEvents;
        this.f11142c = adSession.getAdSessionId();
        m15872a(view);
    }

    /* renamed from: a */
    void m15872a(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.f11144e) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    /* renamed from: a */
    public void m15873a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.f11144e;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    /* renamed from: a */
    boolean m15877a() {
        return this.f11140a;
    }

    /* renamed from: a */
    public void m15871a(int i2) {
        int i3;
        int i4;
        if (this.f11144e == null || this.f11145f == null) {
            return;
        }
        boolean z = false;
        if (C2916e.m15838c()) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 && (i4 = this.f11141b) != 0 && i4 != 4) {
                            this.f11144e.finish();
                            this.f11140a = false;
                            z = true;
                        }
                    } else if (!this.f11146g && ((i3 = this.f11141b) == 1 || i3 == 2)) {
                        this.f11145f.impressionOccurred();
                        this.f11146g = true;
                        z = true;
                    }
                } else if (this.f11141b == 0) {
                    this.f11144e.start();
                    if (this.f11143d == null) {
                        this.f11143d = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    }
                    this.f11145f.loaded(this.f11143d);
                    this.f11140a = true;
                    this.f11143d = null;
                    z = true;
                }
            } else if (this.f11141b == 0) {
                this.f11144e.start();
                this.f11145f.loaded();
                this.f11140a = true;
                z = true;
            }
        }
        if (z) {
            this.f11141b = i2;
        }
    }

    /* renamed from: b */
    void m15878b() {
        m15871a(1);
    }

    /* renamed from: c */
    void m15880c() {
        m15871a(4);
    }

    /* renamed from: d */
    public void m15881d() {
        m15871a(3);
    }

    /* renamed from: a */
    public void m15874a(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            m15873a((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
