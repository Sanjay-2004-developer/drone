package com.iab.omid.library.bigosg.p293a;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.bigosg.a.d */
/* loaded from: classes3.dex */
public final class C6597d extends ContentObserver {

    /* renamed from: a */
    public final Context f13860a;

    /* renamed from: b */
    private final AudioManager f13861b;

    /* renamed from: c */
    private final C6594a f13862c;

    /* renamed from: d */
    private final InterfaceC6596c f13863d;

    /* renamed from: e */
    private float f13864e;

    public C6597d(Handler handler, Context context, C6594a c6594a, InterfaceC6596c interfaceC6596c) {
        super(handler);
        this.f13860a = context;
        this.f13861b = (AudioManager) context.getSystemService("audio");
        this.f13862c = c6594a;
        this.f13863d = interfaceC6596c;
    }

    /* renamed from: b */
    private float m19449b() {
        return C6594a.m19447a(this.f13861b.getStreamVolume(3), this.f13861b.getStreamMaxVolume(3));
    }

    /* renamed from: c */
    private void m19450c() {
        this.f13863d.mo19448a(this.f13864e);
    }

    /* renamed from: a */
    public final void m19451a() {
        this.f13864e = m19449b();
        m19450c();
        this.f13860a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float m19449b = m19449b();
        if (m19449b != this.f13864e) {
            this.f13864e = m19449b;
            m19450c();
        }
    }
}
