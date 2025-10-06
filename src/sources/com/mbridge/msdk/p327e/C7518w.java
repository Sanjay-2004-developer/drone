package com.mbridge.msdk.p327e;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* compiled from: TrackConfig.java */
/* renamed from: com.mbridge.msdk.e.w */
/* loaded from: classes3.dex */
public final class C7518w {

    /* renamed from: a */
    public final int f20058a;

    /* renamed from: b */
    public final int f20059b;

    /* renamed from: c */
    public final int f20060c;

    /* renamed from: d */
    public final int f20061d;

    /* renamed from: e */
    public final int f20062e;

    /* renamed from: f */
    public final int f20063f;

    /* renamed from: g */
    public final C7510o f20064g;

    /* renamed from: h */
    public final InterfaceC7499d f20065h;

    /* renamed from: i */
    public final AbstractC7517v f20066i;

    /* renamed from: j */
    public final InterfaceC7501f f20067j;

    private C7518w(a aVar) {
        this.f20058a = aVar.f20068a;
        this.f20059b = aVar.f20069b;
        this.f20060c = aVar.f20070c;
        this.f20061d = aVar.f20072e;
        this.f20062e = aVar.f20073f;
        this.f20063f = aVar.f20074g;
        this.f20064g = aVar.f20071d;
        this.f20065h = aVar.f20075h;
        this.f20066i = aVar.f20076i;
        this.f20067j = aVar.f20077j;
    }

    /* compiled from: TrackConfig.java */
    /* renamed from: com.mbridge.msdk.e.w$a */
    public static final class a {

        /* renamed from: d */
        private C7510o f20071d;

        /* renamed from: h */
        private InterfaceC7499d f20075h;

        /* renamed from: i */
        private AbstractC7517v f20076i;

        /* renamed from: j */
        private InterfaceC7501f f20077j;

        /* renamed from: a */
        private int f20068a = 50;

        /* renamed from: b */
        private int f20069b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

        /* renamed from: c */
        private int f20070c = 0;

        /* renamed from: e */
        private int f20072e = 2;

        /* renamed from: f */
        private int f20073f = 50;

        /* renamed from: g */
        private int f20074g = 604800000;

        /* renamed from: a */
        public final a m25035a(int i2) {
            if (i2 <= 0) {
                this.f20068a = 50;
            } else {
                this.f20068a = i2;
            }
            return this;
        }

        /* renamed from: b */
        public final a m25041b(int i2) {
            if (i2 < 0) {
                this.f20069b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
            } else {
                this.f20069b = i2;
            }
            return this;
        }

        /* renamed from: a */
        public final a m25036a(int i2, C7510o c7510o) {
            this.f20070c = i2;
            this.f20071d = c7510o;
            return this;
        }

        /* renamed from: c */
        public final a m25042c(int i2) {
            if (i2 <= 0) {
                this.f20072e = 2;
            } else {
                this.f20072e = i2;
            }
            return this;
        }

        /* renamed from: d */
        public final a m25043d(int i2) {
            if (i2 < 0) {
                this.f20073f = 50;
            } else {
                this.f20073f = i2;
            }
            return this;
        }

        /* renamed from: e */
        public final a m25044e(int i2) {
            if (i2 < 0) {
                this.f20074g = 604800000;
            } else {
                this.f20074g = i2;
            }
            return this;
        }

        /* renamed from: a */
        public final a m25037a(InterfaceC7499d interfaceC7499d) {
            this.f20075h = interfaceC7499d;
            return this;
        }

        /* renamed from: a */
        public final a m25039a(AbstractC7517v abstractC7517v) {
            this.f20076i = abstractC7517v;
            return this;
        }

        /* renamed from: a */
        public final a m25038a(InterfaceC7501f interfaceC7501f) {
            this.f20077j = interfaceC7501f;
            return this;
        }

        /* renamed from: a */
        public final C7518w m25040a() {
            if (C7520y.m25049a(this.f20075h) && C7462a.f19844a) {
                Log.e("TrackManager", "decorate can not be null");
            }
            if (C7520y.m25049a(this.f20076i) && C7462a.f19844a) {
                Log.e("TrackManager", "responseHandler can not be null");
            }
            if ((C7520y.m25049a(this.f20071d) || C7520y.m25049a(this.f20071d.m24987c())) && C7462a.f19844a) {
                Log.e("TrackManager", "networkStackConfig or stack can not be null");
            }
            return new C7518w(this);
        }
    }
}
