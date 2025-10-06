package com.iab.omid.library.bigosg.a;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8168a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f8169b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8170c;

    /* renamed from: d, reason: collision with root package name */
    private final c f8171d;

    /* renamed from: e, reason: collision with root package name */
    private float f8172e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f8168a = context;
        this.f8169b = (AudioManager) context.getSystemService("audio");
        this.f8170c = aVar;
        this.f8171d = cVar;
    }

    private float b() {
        return a.a(this.f8169b.getStreamVolume(3), this.f8169b.getStreamMaxVolume(3));
    }

    private void c() {
        this.f8171d.a(this.f8172e);
    }

    public final void a() {
        this.f8172e = b();
        c();
        this.f8168a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float b2 = b();
        if (b2 != this.f8172e) {
            this.f8172e = b2;
            c();
        }
    }
}
