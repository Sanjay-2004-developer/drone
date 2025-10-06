package com.bytedance.sdk.component.f.c;

import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: TNCConfig.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3893a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3894b = true;

    /* renamed from: c, reason: collision with root package name */
    public Map<String, Integer> f3895c = null;

    /* renamed from: d, reason: collision with root package name */
    public Map<String, String> f3896d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f3897e = 10;

    /* renamed from: f, reason: collision with root package name */
    public int f3898f = 1;

    /* renamed from: g, reason: collision with root package name */
    public int f3899g = 1;

    /* renamed from: h, reason: collision with root package name */
    public int f3900h = 10;

    /* renamed from: i, reason: collision with root package name */
    public int f3901i = 1;

    /* renamed from: j, reason: collision with root package name */
    public int f3902j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f3903k = IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;

    /* renamed from: l, reason: collision with root package name */
    public int f3904l = 120;

    /* renamed from: m, reason: collision with root package name */
    public String f3905m = null;

    /* renamed from: n, reason: collision with root package name */
    public int f3906n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f3907o = 0;

    public String toString() {
        StringBuilder sb = new StringBuilder(" localEnable: ");
        sb.append(this.f3893a);
        sb.append(" probeEnable: ");
        sb.append(this.f3894b);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.f3895c;
        sb.append(map != null ? map.size() : 0);
        sb.append(" hostMap: ");
        Map<String, String> map2 = this.f3896d;
        sb.append(map2 != null ? map2.size() : 0);
        sb.append(" reqTo: ");
        sb.append(this.f3897e);
        sb.append("#");
        sb.append(this.f3898f);
        sb.append("#");
        sb.append(this.f3899g);
        sb.append(" reqErr: ");
        sb.append(this.f3900h);
        sb.append("#");
        sb.append(this.f3901i);
        sb.append("#");
        sb.append(this.f3902j);
        sb.append(" updateInterval: ");
        sb.append(this.f3903k);
        sb.append(" updateRandom: ");
        sb.append(this.f3904l);
        sb.append(" httpBlack: ");
        sb.append(this.f3905m);
        return sb.toString();
    }
}
