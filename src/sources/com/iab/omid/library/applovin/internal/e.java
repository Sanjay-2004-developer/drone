package com.iab.omid.library.applovin.internal;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.applovin.weakreference.a f8081a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8082b;

    /* renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f8083c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8084d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f8081a = new com.iab.omid.library.applovin.weakreference.a(view);
        this.f8082b = view.getClass().getCanonicalName();
        this.f8083c = friendlyObstructionPurpose;
        this.f8084d = str;
    }

    public String a() {
        return this.f8084d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f8083c;
    }

    public com.iab.omid.library.applovin.weakreference.a c() {
        return this.f8081a;
    }

    public String d() {
        return this.f8082b;
    }
}
