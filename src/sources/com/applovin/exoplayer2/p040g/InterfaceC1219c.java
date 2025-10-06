package com.applovin.exoplayer2.p040g;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.p041a.C1214b;
import com.applovin.exoplayer2.p040g.p042b.C1217b;
import com.applovin.exoplayer2.p040g.p044d.C1223a;
import com.applovin.exoplayer2.p040g.p045e.C1233g;
import com.applovin.exoplayer2.p040g.p047g.C1248c;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* renamed from: com.applovin.exoplayer2.g.c */
/* loaded from: classes.dex */
public interface InterfaceC1219c {

    /* renamed from: Ja */
    public static final InterfaceC1219c f3948Ja = new InterfaceC1219c() { // from class: com.applovin.exoplayer2.g.c.1
        @Override // com.applovin.exoplayer2.p040g.InterfaceC1219c
        /* renamed from: d */
        public boolean mo4771d(C1468v c1468v) {
            String str = c1468v.f5539dz;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // com.applovin.exoplayer2.p040g.InterfaceC1219c
        /* renamed from: s */
        public InterfaceC1215b mo4772s(C1468v c1468v) {
            String str = c1468v.f5539dz;
            if (str != null) {
                str.hashCode();
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C1214b();
                    case "application/x-icy":
                        return new C1223a();
                    case "application/id3":
                        return new C1233g();
                    case "application/x-emsg":
                        return new C1217b();
                    case "application/x-scte35":
                        return new C1248c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    };

    /* renamed from: d */
    boolean mo4771d(C1468v c1468v);

    /* renamed from: s */
    InterfaceC1215b mo4772s(C1468v c1468v);
}
