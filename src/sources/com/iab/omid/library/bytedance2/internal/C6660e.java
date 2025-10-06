package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.weakreference.C6691a;

/* renamed from: com.iab.omid.library.bytedance2.internal.e */
/* loaded from: classes3.dex */
public class C6660e {

    /* renamed from: a */
    private final C6691a f14080a;

    /* renamed from: b */
    private final String f14081b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f14082c;

    /* renamed from: d */
    private final String f14083d;

    public C6660e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f14080a = new C6691a(view);
        this.f14081b = view.getClass().getCanonicalName();
        this.f14082c = friendlyObstructionPurpose;
        this.f14083d = str;
    }

    /* renamed from: a */
    public String m19624a() {
        return this.f14083d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m19625b() {
        return this.f14082c;
    }

    /* renamed from: c */
    public C6691a m19626c() {
        return this.f14080a;
    }

    /* renamed from: d */
    public String m19627d() {
        return this.f14081b;
    }
}
