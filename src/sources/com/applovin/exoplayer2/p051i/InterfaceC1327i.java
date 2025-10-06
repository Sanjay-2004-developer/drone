package com.applovin.exoplayer2.p051i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p051i.p052a.C1290a;
import com.applovin.exoplayer2.p051i.p052a.C1291b;
import com.applovin.exoplayer2.p051i.p053b.C1295a;
import com.applovin.exoplayer2.p051i.p054c.C1299a;
import com.applovin.exoplayer2.p051i.p056e.C1308a;
import com.applovin.exoplayer2.p051i.p057f.C1313a;
import com.applovin.exoplayer2.p051i.p058g.C1318c;
import com.applovin.exoplayer2.p051i.p059h.C1325a;
import com.applovin.exoplayer2.p051i.p060i.C1328a;
import com.applovin.exoplayer2.p051i.p060i.C1334g;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* renamed from: com.applovin.exoplayer2.i.i */
/* loaded from: classes.dex */
public interface InterfaceC1327i {

    /* renamed from: Ot */
    public static final InterfaceC1327i f4685Ot = new InterfaceC1327i() { // from class: com.applovin.exoplayer2.i.i.1
        @Override // com.applovin.exoplayer2.p051i.InterfaceC1327i
        /* renamed from: d */
        public boolean mo5421d(C1468v c1468v) {
            String str = c1468v.f5539dz;
            return MimeTypes.TEXT_VTT.equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        @Override // com.applovin.exoplayer2.p051i.InterfaceC1327i
        /* renamed from: x */
        public InterfaceC1315g mo5422x(C1468v c1468v) {
            String str = c1468v.f5539dz;
            if (str != null) {
                str.hashCode();
                switch (str) {
                    case "application/dvbsubs":
                        return new C1295a(c1468v.f5510dB);
                    case "application/pgs":
                        return new C1299a();
                    case "application/x-mp4-vtt":
                        return new C1328a();
                    case "text/vtt":
                        return new C1334g();
                    case "application/x-quicktime-tx3g":
                        return new C1325a(c1468v.f5510dB);
                    case "text/x-ssa":
                        return new C1308a(c1468v.f5510dB);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new C1290a(str, c1468v.f5525dQ, 16000L);
                    case "text/x-exoplayer-cues":
                        return new C1298c();
                    case "application/cea-708":
                        return new C1291b(c1468v.f5525dQ, c1468v.f5510dB);
                    case "application/x-subrip":
                        return new C1313a();
                    case "application/ttml+xml":
                        return new C1318c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    };

    /* renamed from: d */
    boolean mo5421d(C1468v c1468v);

    /* renamed from: x */
    InterfaceC1315g mo5422x(C1468v c1468v);
}
