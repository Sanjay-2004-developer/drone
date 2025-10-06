package com.bytedance.sdk.component.p206f.p209c;

import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: TNCConfig.java */
/* renamed from: com.bytedance.sdk.component.f.c.c */
/* loaded from: classes2.dex */
public class C2490c {

    /* renamed from: a */
    public boolean f8591a = false;

    /* renamed from: b */
    public boolean f8592b = true;

    /* renamed from: c */
    public Map<String, Integer> f8593c = null;

    /* renamed from: d */
    public Map<String, String> f8594d = null;

    /* renamed from: e */
    public int f8595e = 10;

    /* renamed from: f */
    public int f8596f = 1;

    /* renamed from: g */
    public int f8597g = 1;

    /* renamed from: h */
    public int f8598h = 10;

    /* renamed from: i */
    public int f8599i = 1;

    /* renamed from: j */
    public int f8600j = 1;

    /* renamed from: k */
    public int f8601k = IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;

    /* renamed from: l */
    public int f8602l = 120;

    /* renamed from: m */
    public String f8603m = null;

    /* renamed from: n */
    public int f8604n = 0;

    /* renamed from: o */
    public long f8605o = 0;

    public String toString() {
        StringBuilder sb = new StringBuilder(" localEnable: ");
        sb.append(this.f8591a);
        sb.append(" probeEnable: ");
        sb.append(this.f8592b);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.f8593c;
        sb.append(map != null ? map.size() : 0);
        sb.append(" hostMap: ");
        Map<String, String> map2 = this.f8594d;
        sb.append(map2 != null ? map2.size() : 0);
        sb.append(" reqTo: ");
        sb.append(this.f8595e);
        sb.append("#");
        sb.append(this.f8596f);
        sb.append("#");
        sb.append(this.f8597g);
        sb.append(" reqErr: ");
        sb.append(this.f8598h);
        sb.append("#");
        sb.append(this.f8599i);
        sb.append("#");
        sb.append(this.f8600j);
        sb.append(" updateInterval: ");
        sb.append(this.f8601k);
        sb.append(" updateRandom: ");
        sb.append(this.f8602l);
        sb.append(" httpBlack: ");
        sb.append(this.f8603m);
        return sb.toString();
    }
}
