package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.bytedance2.devicevolume.d */
/* loaded from: classes3.dex */
public final class C6654d extends ContentObserver {

    /* renamed from: a */
    private final Context f14062a;

    /* renamed from: b */
    private final AudioManager f14063b;

    /* renamed from: c */
    private final C6651a f14064c;

    /* renamed from: d */
    private final InterfaceC6653c f14065d;

    /* renamed from: e */
    private float f14066e;

    public C6654d(Handler handler, Context context, C6651a c6651a, InterfaceC6653c interfaceC6653c) {
        super(handler);
        this.f14062a = context;
        this.f14063b = (AudioManager) context.getSystemService("audio");
        this.f14064c = c6651a;
        this.f14065d = interfaceC6653c;
    }

    /* renamed from: a */
    private float m19594a() {
        return this.f14064c.m19591a(this.f14063b.getStreamVolume(3), this.f14063b.getStreamMaxVolume(3));
    }

    /* renamed from: a */
    private boolean m19595a(float f2) {
        return f2 != this.f14066e;
    }

    /* renamed from: b */
    private void m19596b() {
        this.f14065d.mo19593a(this.f14066e);
    }

    /* renamed from: c */
    public void m19597c() {
        this.f14066e = m19594a();
        m19596b();
        this.f14062a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: d */
    public void m19598d() {
        this.f14062a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float m19594a = m19594a();
        if (m19595a(m19594a)) {
            this.f14066e = m19594a;
            m19596b();
        }
    }
}
