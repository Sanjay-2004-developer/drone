package com.applovin.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.applovin.exoplayer2.C0938c;
import com.applovin.exoplayer2.p023b.C0913d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;

/* renamed from: com.applovin.exoplayer2.c */
/* loaded from: classes.dex */
final class C0938c {

    /* renamed from: K */
    private final AudioManager f2265K;

    /* renamed from: L */
    private final a f2266L;

    /* renamed from: M */
    private b f2267M;

    /* renamed from: N */
    private C0913d f2268N;

    /* renamed from: P */
    private int f2270P;

    /* renamed from: R */
    private AudioFocusRequest f2272R;

    /* renamed from: S */
    private boolean f2273S;

    /* renamed from: Q */
    private float f2271Q = 1.0f;

    /* renamed from: O */
    private int f2269O = 0;

    /* renamed from: com.applovin.exoplayer2.c$b */
    public interface b {
        /* renamed from: b */
        void mo2863b(float f2);

        /* renamed from: l */
        void mo2868l(int i2);
    }

    public C0938c(Context context, Handler handler, b bVar) {
        this.f2265K = (AudioManager) C1383a.checkNotNull((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f2267M = bVar;
        this.f2266L = new a(handler);
    }

    /* renamed from: n */
    public float m3254n() {
        return this.f2271Q;
    }

    /* renamed from: a */
    public void m3253a(C0913d c0913d) {
        if (C1392ai.m5926r(this.f2268N, c0913d)) {
            return;
        }
        this.f2268N = c0913d;
        int m3240b = m3240b(c0913d);
        this.f2270P = m3240b;
        boolean z = true;
        if (m3240b != 1 && m3240b != 0) {
            z = false;
        }
        C1383a.checkArgument(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* renamed from: a */
    public int m3252a(boolean z, int i2) {
        if (m3241i(i2)) {
            m3246p();
            return z ? 1 : -1;
        }
        if (z) {
            return m3245o();
        }
        return -1;
    }

    public void release() {
        this.f2267M = null;
        m3246p();
    }

    /* renamed from: i */
    private boolean m3241i(int i2) {
        return i2 == 1 || this.f2270P != 1;
    }

    /* renamed from: o */
    private int m3245o() {
        if (this.f2269O == 1) {
            return 1;
        }
        if ((C1392ai.acV >= 26 ? m3248r() : m3247q()) == 1) {
            m3242j(1);
            return 1;
        }
        m3242j(0);
        return -1;
    }

    /* renamed from: p */
    private void m3246p() {
        if (this.f2269O == 0) {
            return;
        }
        if (C1392ai.acV >= 26) {
            m3250t();
        } else {
            m3249s();
        }
        m3242j(0);
    }

    /* renamed from: q */
    private int m3247q() {
        return this.f2265K.requestAudioFocus(this.f2266L, C1392ai.m5907fM(((C0913d) C1383a.checkNotNull(this.f2268N)).f1973jG), this.f2270P);
    }

    /* renamed from: r */
    private int m3248r() {
        AudioFocusRequest.Builder builder;
        AudioFocusRequest audioFocusRequest = this.f2272R;
        if (audioFocusRequest == null || this.f2273S) {
            if (audioFocusRequest == null) {
                builder = new AudioFocusRequest.Builder(this.f2270P);
            } else {
                builder = new AudioFocusRequest.Builder(this.f2272R);
            }
            this.f2272R = builder.setAudioAttributes(((C0913d) C1383a.checkNotNull(this.f2268N)).m2910dA()).setWillPauseWhenDucked(m3251u()).setOnAudioFocusChangeListener(this.f2266L).build();
            this.f2273S = false;
        }
        return this.f2265K.requestAudioFocus(this.f2272R);
    }

    /* renamed from: s */
    private void m3249s() {
        this.f2265K.abandonAudioFocus(this.f2266L);
    }

    /* renamed from: t */
    private void m3250t() {
        AudioFocusRequest audioFocusRequest = this.f2272R;
        if (audioFocusRequest != null) {
            this.f2265K.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* renamed from: u */
    private boolean m3251u() {
        C0913d c0913d = this.f2268N;
        return c0913d != null && c0913d.f1971jE == 1;
    }

    /* renamed from: b */
    private static int m3240b(C0913d c0913d) {
        if (c0913d == null) {
            return 0;
        }
        switch (c0913d.f1973jG) {
            case 0:
                C1409q.m6001h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (c0913d.f1971jE == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                C1409q.m6001h("AudioFocusManager", "Unidentified audio usage: " + c0913d.f1973jG);
                return 0;
            case 16:
                return C1392ai.acV >= 19 ? 4 : 2;
        }
    }

    /* renamed from: j */
    private void m3242j(int i2) {
        if (this.f2269O == i2) {
            return;
        }
        this.f2269O = i2;
        float f2 = i2 == 3 ? 0.2f : 1.0f;
        if (this.f2271Q == f2) {
            return;
        }
        this.f2271Q = f2;
        b bVar = this.f2267M;
        if (bVar != null) {
            bVar.mo2863b(f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m3243k(int i2) {
        if (i2 == -3 || i2 == -2) {
            if (i2 == -2 || m3251u()) {
                m3244l(0);
                m3242j(2);
                return;
            } else {
                m3242j(3);
                return;
            }
        }
        if (i2 == -1) {
            m3244l(-1);
            m3246p();
        } else if (i2 == 1) {
            m3242j(1);
            m3244l(1);
        } else {
            C1409q.m6001h("AudioFocusManager", "Unknown focus change type: " + i2);
        }
    }

    /* renamed from: l */
    private void m3244l(int i2) {
        b bVar = this.f2267M;
        if (bVar != null) {
            bVar.mo2868l(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.c$a */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: I */
        private final Handler f2274I;

        public a(Handler handler) {
            this.f2274I = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public /* synthetic */ void m3255m(int i2) {
            C0938c.this.m3243k(i2);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i2) {
            this.f2274I.post(new Runnable() { // from class: com.applovin.exoplayer2.c$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C0938c.a.this.m3255m(i2);
                }
            });
        }
    }
}
