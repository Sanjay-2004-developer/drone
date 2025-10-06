package com.applovin.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.p023b.C0914e;
import com.applovin.exoplayer2.p023b.C0923n;
import com.applovin.exoplayer2.p023b.C0926q;
import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import com.applovin.exoplayer2.p023b.InterfaceC0916g;
import com.applovin.exoplayer2.p023b.InterfaceC0917h;
import com.applovin.exoplayer2.p039f.InterfaceC1208k;
import com.applovin.exoplayer2.p040g.C1240f;
import com.applovin.exoplayer2.p040g.InterfaceC1226e;
import com.applovin.exoplayer2.p051i.C1340m;
import com.applovin.exoplayer2.p051i.InterfaceC1339l;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p064m.InterfaceC1442n;
import com.applovin.exoplayer2.p064m.p065a.C1422b;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;

/* renamed from: com.applovin.exoplayer2.n */
/* loaded from: classes.dex */
public class C1444n implements InterfaceC0903au {

    /* renamed from: E */
    private final Context f5156E;

    /* renamed from: bf */
    private boolean f5159bf;

    /* renamed from: bh */
    private boolean f5161bh;

    /* renamed from: bi */
    private boolean f5162bi;

    /* renamed from: bj */
    private boolean f5163bj;

    /* renamed from: bk */
    private boolean f5164bk;

    /* renamed from: bl */
    private boolean f5165bl;

    /* renamed from: bm */
    private boolean f5166bm;

    /* renamed from: bd */
    private int f5157bd = 0;

    /* renamed from: be */
    private long f5158be = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    /* renamed from: bg */
    private InterfaceC1208k f5160bg = InterfaceC1208k.f3922IR;

    /* renamed from: a */
    protected void m6287a(Context context, Handler handler, int i2, ArrayList<InterfaceC0900ar> arrayList) {
    }

    public C1444n(Context context) {
        this.f5156E = context;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0903au
    /* renamed from: a */
    public InterfaceC0900ar[] mo2780a(Handler handler, InterfaceC1442n interfaceC1442n, InterfaceC0916g interfaceC0916g, InterfaceC1339l interfaceC1339l, InterfaceC1226e interfaceC1226e) {
        ArrayList<InterfaceC0900ar> arrayList = new ArrayList<>();
        m6284a(this.f5156E, this.f5157bd, this.f5160bg, this.f5159bf, handler, interfaceC1442n, this.f5158be, arrayList);
        InterfaceC0917h m6283a = m6283a(this.f5156E, this.f5164bk, this.f5165bl, this.f5166bm);
        if (m6283a != null) {
            m6285a(this.f5156E, this.f5157bd, this.f5160bg, this.f5159bf, m6283a, handler, interfaceC0916g, arrayList);
        }
        m6289a(this.f5156E, interfaceC1339l, handler.getLooper(), this.f5157bd, arrayList);
        m6288a(this.f5156E, interfaceC1226e, handler.getLooper(), this.f5157bd, arrayList);
        m6286a(this.f5156E, this.f5157bd, arrayList);
        m6287a(this.f5156E, handler, this.f5157bd, arrayList);
        return (InterfaceC0900ar[]) arrayList.toArray(new InterfaceC0900ar[0]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:12|13)|15|16|17|18|19|(3:21|22|23)) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c8, code lost:
    
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d3, code lost:
    
        r8 = r9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void m6284a(android.content.Context r15, int r16, com.applovin.exoplayer2.p039f.InterfaceC1208k r17, boolean r18, android.os.Handler r19, com.applovin.exoplayer2.p064m.InterfaceC1442n r20, long r21, java.util.ArrayList<com.applovin.exoplayer2.InterfaceC0900ar> r23) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.C1444n.m6284a(android.content.Context, int, com.applovin.exoplayer2.f.k, boolean, android.os.Handler, com.applovin.exoplayer2.m.n, long, java.util.ArrayList):void");
    }

    /* renamed from: a */
    protected void m6285a(Context context, int i2, InterfaceC1208k interfaceC1208k, boolean z, InterfaceC0917h interfaceC0917h, Handler handler, InterfaceC0916g interfaceC0916g, ArrayList<InterfaceC0900ar> arrayList) {
        int i3;
        C0926q c0926q = new C0926q(context, interfaceC1208k, z, handler, interfaceC0916g, interfaceC0917h);
        c0926q.m4679M(this.f5161bh);
        c0926q.m4680N(this.f5162bi);
        c0926q.m4681O(this.f5163bj);
        arrayList.add(c0926q);
        if (i2 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i2 == 2) {
            size--;
        }
        try {
            try {
                i3 = size + 1;
                try {
                    arrayList.add(size, (InterfaceC0900ar) Class.forName("com.applovin.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC0916g.class, InterfaceC0917h.class).newInstance(handler, interfaceC0916g, interfaceC0917h));
                    C1409q.m6000g("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i3;
                    i3 = size;
                    try {
                        int i4 = i3 + 1;
                        try {
                            arrayList.add(i3, (InterfaceC0900ar) Class.forName("com.applovin.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC0916g.class, InterfaceC0917h.class).newInstance(handler, interfaceC0916g, interfaceC0917h));
                            C1409q.m6000g("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused2) {
                            i3 = i4;
                            i4 = i3;
                            arrayList.add(i4, (InterfaceC0900ar) Class.forName("com.applovin.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC0916g.class, InterfaceC0917h.class).newInstance(handler, interfaceC0916g, interfaceC0917h));
                            C1409q.m6000g("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        }
                        arrayList.add(i4, (InterfaceC0900ar) Class.forName("com.applovin.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC0916g.class, InterfaceC0917h.class).newInstance(handler, interfaceC0916g, interfaceC0917h));
                        C1409q.m6000g("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating FLAC extension", e2);
                    }
                }
            } catch (ClassNotFoundException unused3) {
            }
            try {
                int i42 = i3 + 1;
                arrayList.add(i3, (InterfaceC0900ar) Class.forName("com.applovin.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC0916g.class, InterfaceC0917h.class).newInstance(handler, interfaceC0916g, interfaceC0917h));
                C1409q.m6000g("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
            } catch (ClassNotFoundException unused4) {
            }
            try {
                arrayList.add(i42, (InterfaceC0900ar) Class.forName("com.applovin.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC0916g.class, InterfaceC0917h.class).newInstance(handler, interfaceC0916g, interfaceC0917h));
                C1409q.m6000g("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e3);
            }
        } catch (Exception e4) {
            throw new RuntimeException("Error instantiating Opus extension", e4);
        }
    }

    /* renamed from: a */
    protected void m6289a(Context context, InterfaceC1339l interfaceC1339l, Looper looper, int i2, ArrayList<InterfaceC0900ar> arrayList) {
        arrayList.add(new C1340m(interfaceC1339l, looper));
    }

    /* renamed from: a */
    protected void m6288a(Context context, InterfaceC1226e interfaceC1226e, Looper looper, int i2, ArrayList<InterfaceC0900ar> arrayList) {
        arrayList.add(new C1240f(interfaceC1226e, looper));
    }

    /* renamed from: a */
    protected void m6286a(Context context, int i2, ArrayList<InterfaceC0900ar> arrayList) {
        arrayList.add(new C1422b());
    }

    /* renamed from: a */
    protected InterfaceC0917h m6283a(Context context, boolean z, boolean z2, boolean z3) {
        return new C0923n(C0914e.m2917d(context), new C0923n.c(new InterfaceC0915f[0]), z, z2, z3 ? 1 : 0);
    }
}
