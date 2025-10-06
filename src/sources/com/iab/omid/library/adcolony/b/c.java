package com.iab.omid.library.adcolony.b;

import android.view.View;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.adcolony.e.a f7825a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7826b;

    /* renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f7827c;

    /* renamed from: d, reason: collision with root package name */
    private final String f7828d;

    public c(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f7825a = new com.iab.omid.library.adcolony.e.a(view);
        this.f7826b = view.getClass().getCanonicalName();
        this.f7827c = friendlyObstructionPurpose;
        this.f7828d = str;
    }

    public com.iab.omid.library.adcolony.e.a a() {
        return this.f7825a;
    }

    public String b() {
        return this.f7826b;
    }

    public FriendlyObstructionPurpose c() {
        return this.f7827c;
    }

    public String d() {
        return this.f7828d;
    }
}
