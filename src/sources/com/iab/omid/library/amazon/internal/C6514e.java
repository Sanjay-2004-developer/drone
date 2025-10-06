package com.iab.omid.library.amazon.internal;

import android.view.View;
import com.iab.omid.library.amazon.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.amazon.weakreference.C6545a;

/* renamed from: com.iab.omid.library.amazon.internal.e */
/* loaded from: classes3.dex */
public class C6514e {

    /* renamed from: a */
    private final C6545a f13647a;

    /* renamed from: b */
    private final String f13648b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f13649c;

    /* renamed from: d */
    private final String f13650d;

    public C6514e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f13647a = new C6545a(view);
        this.f13648b = view.getClass().getCanonicalName();
        this.f13649c = friendlyObstructionPurpose;
        this.f13650d = str;
    }

    /* renamed from: a */
    public String m19041a() {
        return this.f13650d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m19042b() {
        return this.f13649c;
    }

    /* renamed from: c */
    public C6545a m19043c() {
        return this.f13647a;
    }

    /* renamed from: d */
    public String m19044d() {
        return this.f13648b;
    }
}
