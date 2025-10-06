package com.bytedance.sdk.openadsdk.core.g;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* compiled from: ViewabilityTracker.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: c, reason: collision with root package name */
    protected String f6186c;

    /* renamed from: d, reason: collision with root package name */
    protected VastProperties f6187d;

    /* renamed from: e, reason: collision with root package name */
    private final AdSession f6188e;

    /* renamed from: f, reason: collision with root package name */
    private final AdEvents f6189f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6190g = false;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f6184a = false;

    /* renamed from: b, reason: collision with root package name */
    protected int f6185b = 0;

    void a(float f2, boolean z) {
    }

    public void a(boolean z) {
    }

    public void a(boolean z, float f2) {
    }

    void b(int i2) {
    }

    public g(AdSession adSession, AdEvents adEvents, View view) {
        this.f6188e = adSession;
        this.f6189f = adEvents;
        this.f6186c = adSession.getAdSessionId();
        a(view);
    }

    void a(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.f6188e) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.f6188e;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    boolean a() {
        return this.f6184a;
    }

    public void a(int i2) {
        int i3;
        int i4;
        if (this.f6188e == null || this.f6189f == null) {
            return;
        }
        boolean z = false;
        if (e.c()) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 && (i4 = this.f6185b) != 0 && i4 != 4) {
                            this.f6188e.finish();
                            this.f6184a = false;
                            z = true;
                        }
                    } else if (!this.f6190g && ((i3 = this.f6185b) == 1 || i3 == 2)) {
                        this.f6189f.impressionOccurred();
                        this.f6190g = true;
                        z = true;
                    }
                } else if (this.f6185b == 0) {
                    this.f6188e.start();
                    if (this.f6187d == null) {
                        this.f6187d = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    }
                    this.f6189f.loaded(this.f6187d);
                    this.f6184a = true;
                    this.f6187d = null;
                    z = true;
                }
            } else if (this.f6185b == 0) {
                this.f6188e.start();
                this.f6189f.loaded();
                this.f6184a = true;
                z = true;
            }
        }
        if (z) {
            this.f6185b = i2;
        }
    }

    void b() {
        a(1);
    }

    void c() {
        a(4);
    }

    public void d() {
        a(3);
    }

    public void a(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            a((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
