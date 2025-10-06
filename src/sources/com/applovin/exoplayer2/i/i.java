package com.applovin.exoplayer2.i;

import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* loaded from: classes.dex */
public interface i {
    public static final i Ot = new i() { // from class: com.applovin.exoplayer2.i.i.1
        @Override // com.applovin.exoplayer2.i.i
        public boolean d(v vVar) {
            String str = vVar.dz;
            return MimeTypes.TEXT_VTT.equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        @Override // com.applovin.exoplayer2.i.i
        public g x(v vVar) {
            String str = vVar.dz;
            if (str != null) {
                str.hashCode();
                switch (str) {
                    case "application/dvbsubs":
                        return new com.applovin.exoplayer2.i.b.a(vVar.dB);
                    case "application/pgs":
                        return new com.applovin.exoplayer2.i.c.a();
                    case "application/x-mp4-vtt":
                        return new com.applovin.exoplayer2.i.i.a();
                    case "text/vtt":
                        return new com.applovin.exoplayer2.i.i.g();
                    case "application/x-quicktime-tx3g":
                        return new com.applovin.exoplayer2.i.h.a(vVar.dB);
                    case "text/x-ssa":
                        return new com.applovin.exoplayer2.i.e.a(vVar.dB);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new com.applovin.exoplayer2.i.a.a(str, vVar.dQ, 16000L);
                    case "text/x-exoplayer-cues":
                        return new c();
                    case "application/cea-708":
                        return new com.applovin.exoplayer2.i.a.b(vVar.dQ, vVar.dB);
                    case "application/x-subrip":
                        return new com.applovin.exoplayer2.i.f.a();
                    case "application/ttml+xml":
                        return new com.applovin.exoplayer2.i.g.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    };

    boolean d(v vVar);

    g x(v vVar);
}
