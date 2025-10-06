package com.applovin.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;

/* renamed from: com.applovin.exoplayer2.ay */
/* loaded from: classes.dex */
final class C0907ay {

    /* renamed from: I */
    private final Handler f1928I;

    /* renamed from: K */
    private final AudioManager f1929K;

    /* renamed from: hr */
    private final Context f1930hr;

    /* renamed from: ip */
    private final a f1931ip;

    /* renamed from: iq */
    private b f1932iq;

    /* renamed from: ir */
    private int f1933ir;

    /* renamed from: is */
    private int f1934is;

    /* renamed from: it */
    private boolean f1935it;

    /* renamed from: com.applovin.exoplayer2.ay$a */
    public interface a {
        /* renamed from: ai */
        void mo2862ai(int i2);

        /* renamed from: f */
        void mo2865f(int i2, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static /* synthetic */ void m2878d(C0907ay c0907ay) {
        c0907ay.m2879dc();
    }

    public C0907ay(Context context, Handler handler, a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f1930hr = applicationContext;
        this.f1928I = handler;
        this.f1931ip = aVar;
        AudioManager audioManager = (AudioManager) C1383a.m5792N((AudioManager) applicationContext.getSystemService("audio"));
        this.f1929K = audioManager;
        this.f1933ir = 3;
        this.f1934is = m2875a(audioManager, 3);
        this.f1935it = m2876b(audioManager, this.f1933ir);
        b bVar = new b();
        try {
            applicationContext.registerReceiver(bVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f1932iq = bVar;
        } catch (RuntimeException e2) {
            C1409q.m5996b("StreamVolumeManager", "Error registering stream volume receiver", e2);
        }
    }

    /* renamed from: aj */
    public void m2880aj(int i2) {
        if (this.f1933ir == i2) {
            return;
        }
        this.f1933ir = i2;
        m2879dc();
        this.f1931ip.mo2862ai(i2);
    }

    /* renamed from: da */
    public int m2881da() {
        if (C1392ai.acV >= 28) {
            return this.f1929K.getStreamMinVolume(this.f1933ir);
        }
        return 0;
    }

    /* renamed from: db */
    public int m2882db() {
        return this.f1929K.getStreamMaxVolume(this.f1933ir);
    }

    public void release() {
        b bVar = this.f1932iq;
        if (bVar != null) {
            try {
                this.f1930hr.unregisterReceiver(bVar);
            } catch (RuntimeException e2) {
                C1409q.m5996b("StreamVolumeManager", "Error unregistering stream volume receiver", e2);
            }
            this.f1932iq = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dc */
    public void m2879dc() {
        int m2875a = m2875a(this.f1929K, this.f1933ir);
        boolean m2876b = m2876b(this.f1929K, this.f1933ir);
        if (this.f1934is == m2875a && this.f1935it == m2876b) {
            return;
        }
        this.f1934is = m2875a;
        this.f1935it = m2876b;
        this.f1931ip.mo2865f(m2875a, m2876b);
    }

    /* renamed from: a */
    private static int m2875a(AudioManager audioManager, int i2) {
        try {
            return audioManager.getStreamVolume(i2);
        } catch (RuntimeException e2) {
            C1409q.m5996b("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i2, e2);
            return audioManager.getStreamMaxVolume(i2);
        }
    }

    /* renamed from: b */
    private static boolean m2876b(AudioManager audioManager, int i2) {
        if (C1392ai.acV >= 23) {
            return audioManager.isStreamMute(i2);
        }
        return m2875a(audioManager, i2) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.ay$b */
    final class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = C0907ay.this.f1928I;
            final C0907ay c0907ay = C0907ay.this;
            handler.post(new Runnable() { // from class: com.applovin.exoplayer2.ay$b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C0907ay.m2878d(C0907ay.this);
                }
            });
        }
    }
}
