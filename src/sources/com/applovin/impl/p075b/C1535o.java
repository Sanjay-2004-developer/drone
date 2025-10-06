package com.applovin.impl.p075b;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.impl.b.o */
/* loaded from: classes.dex */
public class C1535o {
    private Uri aYj;
    private Uri aYk;
    private a aYl;
    private String aYm;
    private long aYn;

    /* renamed from: dE */
    private int f5586dE;
    private int height;

    /* renamed from: com.applovin.impl.b.o$a */
    public enum a {
        Progressive,
        Streaming
    }

    private C1535o() {
    }

    /* renamed from: d */
    public static C1535o m7244d(C1816y c1816y, C1760n c1760n) {
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String m9991LK = c1816y.m9991LK();
            if (URLUtil.isValidUrl(m9991LK)) {
                Uri parse = Uri.parse(m9991LK);
                C1535o c1535o = new C1535o();
                c1535o.aYj = parse;
                c1535o.aYk = parse;
                c1535o.aYn = m7246f(c1816y);
                c1535o.aYl = m7245dS(c1816y.m9990LJ().get("delivery"));
                c1535o.height = StringUtils.parseInt(c1816y.m9990LJ().get("height"));
                c1535o.f5586dE = StringUtils.parseInt(c1816y.m9990LJ().get("width"));
                c1535o.aYm = c1816y.m9990LJ().get("type").toLowerCase(Locale.ENGLISH);
                return c1535o;
            }
            c1760n.m9105BN();
            if (!C1820x.m10022Fn()) {
                return null;
            }
            c1760n.m9105BN().m10036i("VastVideoFile", "Unable to create video file. Could not find URL.");
            return null;
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("VastVideoFile", "Error occurred while initializing", th);
            }
            c1760n.m9156Cs().m9563g("VastVideoFile", th);
            return null;
        }
    }

    /* renamed from: dS */
    private static a m7245dS(String str) {
        if (StringUtils.isValidString(str)) {
            if ("progressive".equalsIgnoreCase(str)) {
                return a.Progressive;
            }
            if ("streaming".equalsIgnoreCase(str)) {
                return a.Streaming;
            }
        }
        return a.Progressive;
    }

    /* renamed from: f */
    private static long m7246f(C1816y c1816y) {
        Map<String, String> m9990LJ = c1816y.m9990LJ();
        long parseLong = StringUtils.parseLong(m9990LJ.get(IjkMediaMeta.IJKM_KEY_BITRATE), 0L);
        return parseLong != 0 ? parseLong : (StringUtils.parseLong(m9990LJ.get("minBitrate"), 0L) + StringUtils.parseLong(m9990LJ.get("maxBitrate"), 0L)) / 2;
    }

    /* renamed from: MI */
    public Uri m7248MI() {
        return this.aYj;
    }

    /* renamed from: FI */
    public Uri m7247FI() {
        return this.aYk;
    }

    /* renamed from: j */
    public void m7251j(Uri uri) {
        this.aYk = uri;
    }

    /* renamed from: MJ */
    public String m7249MJ() {
        return this.aYm;
    }

    /* renamed from: MK */
    public long m7250MK() {
        return this.aYn;
    }

    public String toString() {
        return "VastVideoFile{sourceVideoUri=" + this.aYj + ", videoUri=" + this.aYk + ", deliveryType=" + this.aYl + ", fileType='" + this.aYm + "', width=" + this.f5586dE + ", height=" + this.height + ", bitrate=" + this.aYn + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1535o)) {
            return false;
        }
        C1535o c1535o = (C1535o) obj;
        if (this.f5586dE != c1535o.f5586dE || this.height != c1535o.height || this.aYn != c1535o.aYn) {
            return false;
        }
        Uri uri = this.aYj;
        if (uri == null ? c1535o.aYj != null : !uri.equals(c1535o.aYj)) {
            return false;
        }
        Uri uri2 = this.aYk;
        if (uri2 == null ? c1535o.aYk != null : !uri2.equals(c1535o.aYk)) {
            return false;
        }
        if (this.aYl != c1535o.aYl) {
            return false;
        }
        String str = this.aYm;
        String str2 = c1535o.aYm;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        Uri uri = this.aYj;
        int hashCode = (uri != null ? uri.hashCode() : 0) * 31;
        Uri uri2 = this.aYk;
        int hashCode2 = (hashCode + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        a aVar = this.aYl;
        int hashCode3 = (hashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.aYm;
        return ((((((hashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.f5586dE) * 31) + this.height) * 31) + Long.valueOf(this.aYn).hashCode();
    }
}
