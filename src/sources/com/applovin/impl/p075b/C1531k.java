package com.applovin.impl.p075b;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.applovin.impl.b.k */
/* loaded from: classes.dex */
public class C1531k {
    private String aXR;
    private String aXS;
    private long aXT = -1;
    private int aXU = -1;
    private String ahJ;

    private C1531k() {
    }

    /* renamed from: b */
    public static C1531k m7210b(C1816y c1816y, C1525e c1525e, C1760n c1760n) {
        List<String> explode;
        int size;
        long seconds;
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String m9991LK = c1816y.m9991LK();
            if (StringUtils.isValidString(m9991LK)) {
                C1531k c1531k = new C1531k();
                c1531k.aXS = m9991LK;
                c1531k.ahJ = c1816y.m9990LJ().get("id");
                c1531k.aXR = c1816y.m9990LJ().get(NotificationCompat.CATEGORY_EVENT);
                c1531k.aXU = m7209a(c1531k.m7211Ai(), c1525e);
                String str = c1816y.m9990LJ().get(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
                if (StringUtils.isValidString(str)) {
                    String trim = str.trim();
                    if (trim.contains("%")) {
                        c1531k.aXU = StringUtils.parseInt(trim.substring(0, trim.length() - 1));
                    } else if (trim.contains(":") && (size = (explode = CollectionUtils.explode(trim, ":")).size()) > 0) {
                        int i2 = size - 1;
                        long j2 = 0;
                        for (int i3 = i2; i3 >= 0; i3--) {
                            String str2 = explode.get(i3);
                            if (StringUtils.isNumeric(str2)) {
                                int parseInt = Integer.parseInt(str2);
                                if (i3 == i2) {
                                    seconds = parseInt;
                                } else if (i3 == size - 2) {
                                    seconds = TimeUnit.MINUTES.toSeconds(parseInt);
                                } else if (i3 == size - 3) {
                                    seconds = TimeUnit.HOURS.toSeconds(parseInt);
                                }
                                j2 += seconds;
                            }
                        }
                        c1531k.aXT = j2;
                        c1531k.aXU = -1;
                    }
                }
                return c1531k;
            }
            c1760n.m9105BN();
            if (!C1820x.m10022Fn()) {
                return null;
            }
            c1760n.m9105BN().m10036i("VastTracker", "Unable to create tracker. Could not find URL.");
            return null;
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("VastTracker", "Error occurred while initializing", th);
            }
            c1760n.m9156Cs().m9563g("VastTracker", th);
            return null;
        }
    }

    /* renamed from: a */
    private static int m7209a(String str, C1525e c1525e) {
        if ("start".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            return 25;
        }
        if (CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT.equalsIgnoreCase(str)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            return 75;
        }
        if (!CampaignEx.JSON_NATIVE_VIDEO_COMPLETE.equalsIgnoreCase(str)) {
            return -1;
        }
        if (c1525e != null) {
            return c1525e.m7187GE();
        }
        return 95;
    }

    /* renamed from: Ai */
    public String m7211Ai() {
        return this.aXR;
    }

    /* renamed from: MD */
    public String m7212MD() {
        return this.aXS;
    }

    /* renamed from: h */
    public boolean m7213h(long j2, int i2) {
        long j3 = this.aXT;
        boolean z = j3 >= 0;
        boolean z2 = j2 >= j3;
        int i3 = this.aXU;
        boolean z3 = i3 >= 0;
        boolean z4 = i2 >= i3;
        if (z && z2) {
            return true;
        }
        return z3 && z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1531k)) {
            return false;
        }
        C1531k c1531k = (C1531k) obj;
        if (this.aXT != c1531k.aXT || this.aXU != c1531k.aXU) {
            return false;
        }
        String str = this.ahJ;
        if (str == null ? c1531k.ahJ != null : !str.equals(c1531k.ahJ)) {
            return false;
        }
        String str2 = this.aXR;
        if (str2 == null ? c1531k.aXR == null : str2.equals(c1531k.aXR)) {
            return this.aXS.equals(c1531k.aXS);
        }
        return false;
    }

    public int hashCode() {
        String str = this.ahJ;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.aXR;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.aXS.hashCode()) * 31;
        long j2 = this.aXT;
        return ((hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.aXU;
    }

    public String toString() {
        return "VastTracker{identifier='" + this.ahJ + "', event='" + this.aXR + "', uriString='" + this.aXS + "', offsetSeconds=" + this.aXT + ", offsetPercent=" + this.aXU + AbstractJsonLexerKt.END_OBJ;
    }
}
