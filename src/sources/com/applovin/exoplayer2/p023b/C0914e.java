package com.applovin.exoplayer2.p023b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p026b.C1002c;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.sdk.constants.C7198a;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.b.e */
/* loaded from: classes.dex */
public final class C0914e {

    /* renamed from: jJ */
    public static final C0914e f1980jJ = new C0914e(new int[]{2}, 8);

    /* renamed from: jK */
    private static final C0914e f1981jK = new C0914e(new int[]{2, 5, 6}, 8);

    /* renamed from: jL */
    private static final int[] f1982jL = {5, 6, 18, 17, 14, 7, 8};

    /* renamed from: jM */
    private final int[] f1983jM;

    /* renamed from: jN */
    private final int f1984jN;

    /* renamed from: d */
    public static C0914e m2917d(Context context) {
        return m2916a(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* renamed from: a */
    static C0914e m2916a(Context context, Intent intent) {
        if (m2918dD() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            return f1981jK;
        }
        if (C1392ai.acV >= 29 && C1392ai.isTv(context)) {
            return new C0914e(a.m2922dF(), 8);
        }
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f1980jJ;
        }
        return new C0914e(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    }

    public C0914e(int[] iArr, int i2) {
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f1983jM = copyOf;
            Arrays.sort(copyOf);
        } else {
            this.f1983jM = new int[0];
        }
        this.f1984jN = i2;
    }

    /* renamed from: av */
    public boolean m2920av(int i2) {
        return Arrays.binarySearch(this.f1983jM, i2) >= 0;
    }

    /* renamed from: dC */
    public int m2921dC() {
        return this.f1984jN;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0914e)) {
            return false;
        }
        C0914e c0914e = (C0914e) obj;
        return Arrays.equals(this.f1983jM, c0914e.f1983jM) && this.f1984jN == c0914e.f1984jN;
    }

    public int hashCode() {
        return this.f1984jN + (Arrays.hashCode(this.f1983jM) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f1984jN + ", supportedEncodings=" + Arrays.toString(this.f1983jM) + C7198a.i.f17669e;
    }

    /* renamed from: dD */
    private static boolean m2918dD() {
        return C1392ai.acV >= 17 && ("Amazon".equals(C1392ai.acX) || "Xiaomi".equals(C1392ai.acX));
    }

    /* renamed from: com.applovin.exoplayer2.b.e$a */
    private static final class a {
        /* renamed from: dF */
        public static int[] m2922dF() {
            AbstractC0992s.a m3515gc = AbstractC0992s.m3515gc();
            for (int i2 : C0914e.f1982jL) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i2).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    m3515gc.mo3504t(Integer.valueOf(i2));
                }
            }
            m3515gc.mo3504t(2);
            return C1002c.m3595f(m3515gc.m3522gd());
        }
    }
}
