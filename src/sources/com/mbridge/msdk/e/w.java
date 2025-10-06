package com.mbridge.msdk.e;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* compiled from: TrackConfig.java */
/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final int f13249a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13250b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13251c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13252d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13253e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13254f;

    /* renamed from: g, reason: collision with root package name */
    public final o f13255g;

    /* renamed from: h, reason: collision with root package name */
    public final d f13256h;

    /* renamed from: i, reason: collision with root package name */
    public final v f13257i;

    /* renamed from: j, reason: collision with root package name */
    public final f f13258j;

    private w(a aVar) {
        this.f13249a = aVar.f13259a;
        this.f13250b = aVar.f13260b;
        this.f13251c = aVar.f13261c;
        this.f13252d = aVar.f13263e;
        this.f13253e = aVar.f13264f;
        this.f13254f = aVar.f13265g;
        this.f13255g = aVar.f13262d;
        this.f13256h = aVar.f13266h;
        this.f13257i = aVar.f13267i;
        this.f13258j = aVar.f13268j;
    }

    /* compiled from: TrackConfig.java */
    public static final class a {

        /* renamed from: d, reason: collision with root package name */
        private o f13262d;

        /* renamed from: h, reason: collision with root package name */
        private d f13266h;

        /* renamed from: i, reason: collision with root package name */
        private v f13267i;

        /* renamed from: j, reason: collision with root package name */
        private f f13268j;

        /* renamed from: a, reason: collision with root package name */
        private int f13259a = 50;

        /* renamed from: b, reason: collision with root package name */
        private int f13260b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

        /* renamed from: c, reason: collision with root package name */
        private int f13261c = 0;

        /* renamed from: e, reason: collision with root package name */
        private int f13263e = 2;

        /* renamed from: f, reason: collision with root package name */
        private int f13264f = 50;

        /* renamed from: g, reason: collision with root package name */
        private int f13265g = 604800000;

        public final a a(int i2) {
            if (i2 <= 0) {
                this.f13259a = 50;
            } else {
                this.f13259a = i2;
            }
            return this;
        }

        public final a b(int i2) {
            if (i2 < 0) {
                this.f13260b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
            } else {
                this.f13260b = i2;
            }
            return this;
        }

        public final a a(int i2, o oVar) {
            this.f13261c = i2;
            this.f13262d = oVar;
            return this;
        }

        public final a c(int i2) {
            if (i2 <= 0) {
                this.f13263e = 2;
            } else {
                this.f13263e = i2;
            }
            return this;
        }

        public final a d(int i2) {
            if (i2 < 0) {
                this.f13264f = 50;
            } else {
                this.f13264f = i2;
            }
            return this;
        }

        public final a e(int i2) {
            if (i2 < 0) {
                this.f13265g = 604800000;
            } else {
                this.f13265g = i2;
            }
            return this;
        }

        public final a a(d dVar) {
            this.f13266h = dVar;
            return this;
        }

        public final a a(v vVar) {
            this.f13267i = vVar;
            return this;
        }

        public final a a(f fVar) {
            this.f13268j = fVar;
            return this;
        }

        public final w a() {
            if (y.a(this.f13266h) && com.mbridge.msdk.e.a.f13036a) {
                Log.e("TrackManager", "decorate can not be null");
            }
            if (y.a(this.f13267i) && com.mbridge.msdk.e.a.f13036a) {
                Log.e("TrackManager", "responseHandler can not be null");
            }
            if ((y.a(this.f13262d) || y.a(this.f13262d.c())) && com.mbridge.msdk.e.a.f13036a) {
                Log.e("TrackManager", "networkStackConfig or stack can not be null");
            }
            return new w(this);
        }
    }
}
