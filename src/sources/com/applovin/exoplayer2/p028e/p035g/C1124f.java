package com.applovin.exoplayer2.p028e.p035g;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.C1188r;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p045e.AbstractC1234h;
import com.applovin.exoplayer2.p040g.p045e.C1227a;
import com.applovin.exoplayer2.p040g.p045e.C1231e;
import com.applovin.exoplayer2.p040g.p045e.C1235i;
import com.applovin.exoplayer2.p040g.p045e.C1238l;
import com.applovin.exoplayer2.p040g.p046f.C1241a;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.g.f */
/* loaded from: classes.dex */
final class C1124f {

    /* renamed from: Ay */
    static final String[] f3148Ay = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
    
        if (r6 != null) goto L19;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m4163a(int r5, com.applovin.exoplayer2.p040g.C1212a r6, com.applovin.exoplayer2.p040g.C1212a r7, com.applovin.exoplayer2.C1468v.a r8, com.applovin.exoplayer2.p040g.C1212a... r9) {
        /*
            com.applovin.exoplayer2.g.a r0 = new com.applovin.exoplayer2.g.a
            r1 = 0
            com.applovin.exoplayer2.g.a$a[] r2 = new com.applovin.exoplayer2.p040g.C1212a.a[r1]
            r0.<init>(r2)
            r2 = 1
            if (r5 != r2) goto Le
            if (r6 == 0) goto L3c
            goto L3d
        Le:
            r6 = 2
            if (r5 != r6) goto L3c
            if (r7 == 0) goto L3c
            r5 = 0
        L14:
            int r6 = r7.m4755kD()
            if (r5 >= r6) goto L3c
            com.applovin.exoplayer2.g.a$a r6 = r7.m4753de(r5)
            boolean r3 = r6 instanceof com.applovin.exoplayer2.p040g.p046f.C1241a
            if (r3 == 0) goto L39
            com.applovin.exoplayer2.g.f.a r6 = (com.applovin.exoplayer2.p040g.p046f.C1241a) r6
            java.lang.String r3 = "com.android.capture.fps"
            java.lang.String r4 = r6.f4021Jx
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L39
            com.applovin.exoplayer2.g.a r5 = new com.applovin.exoplayer2.g.a
            com.applovin.exoplayer2.g.a$a[] r7 = new com.applovin.exoplayer2.p040g.C1212a.a[r2]
            r7[r1] = r6
            r5.<init>(r7)
            r6 = r5
            goto L3d
        L39:
            int r5 = r5 + 1
            goto L14
        L3c:
            r6 = r0
        L3d:
            int r5 = r9.length
        L3e:
            if (r1 >= r5) goto L49
            r7 = r9[r1]
            com.applovin.exoplayer2.g.a r6 = r6.m4754g(r7)
            int r1 = r1 + 1
            goto L3e
        L49:
            int r5 = r6.m4755kD()
            if (r5 <= 0) goto L52
            r8.m6701b(r6)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p035g.C1124f.m4163a(int, com.applovin.exoplayer2.g.a, com.applovin.exoplayer2.g.a, com.applovin.exoplayer2.v$a, com.applovin.exoplayer2.g.a[]):void");
    }

    /* renamed from: a */
    public static void m4162a(int i2, C1188r c1188r, C1468v.a aVar) {
        if (i2 == 1 && c1188r.m4509ij()) {
            aVar.m6694Q(c1188r.f3725dO).m6695R(c1188r.f3726dP);
        }
    }

    /* renamed from: z */
    public static C1212a.a m4167z(C1417y c1417y) {
        int m6080il = c1417y.m6080il() + c1417y.m6107px();
        int m6107px = c1417y.m6107px();
        int i2 = (m6107px >> 24) & 255;
        try {
            if (i2 == 169 || i2 == 253) {
                int i3 = 16777215 & m6107px;
                if (i3 == 6516084) {
                    return m4164b(m6107px, c1417y);
                }
                if (i3 == 7233901 || i3 == 7631467) {
                    return m4160a(m6107px, "TIT2", c1417y);
                }
                if (i3 == 6516589 || i3 == 7828084) {
                    return m4160a(m6107px, "TCOM", c1417y);
                }
                if (i3 == 6578553) {
                    return m4160a(m6107px, "TDRC", c1417y);
                }
                if (i3 == 4280916) {
                    return m4160a(m6107px, "TPE1", c1417y);
                }
                if (i3 == 7630703) {
                    return m4160a(m6107px, "TSSE", c1417y);
                }
                if (i3 == 6384738) {
                    return m4160a(m6107px, "TALB", c1417y);
                }
                if (i3 == 7108978) {
                    return m4160a(m6107px, "USLT", c1417y);
                }
                if (i3 == 6776174) {
                    return m4160a(m6107px, "TCON", c1417y);
                }
                if (i3 == 6779504) {
                    return m4160a(m6107px, "TIT1", c1417y);
                }
            } else {
                if (m6107px == 1735291493) {
                    return m4156A(c1417y);
                }
                if (m6107px == 1684632427) {
                    return m4165b(m6107px, "TPOS", c1417y);
                }
                if (m6107px == 1953655662) {
                    return m4165b(m6107px, "TRCK", c1417y);
                }
                if (m6107px == 1953329263) {
                    return m4159a(m6107px, "TBPM", c1417y, true, false);
                }
                if (m6107px == 1668311404) {
                    return m4159a(m6107px, "TCMP", c1417y, true, true);
                }
                if (m6107px == 1668249202) {
                    return m4157B(c1417y);
                }
                if (m6107px == 1631670868) {
                    return m4160a(m6107px, "TPE2", c1417y);
                }
                if (m6107px == 1936682605) {
                    return m4160a(m6107px, "TSOT", c1417y);
                }
                if (m6107px == 1936679276) {
                    return m4160a(m6107px, "TSO2", c1417y);
                }
                if (m6107px == 1936679282) {
                    return m4160a(m6107px, "TSOA", c1417y);
                }
                if (m6107px == 1936679265) {
                    return m4160a(m6107px, "TSOP", c1417y);
                }
                if (m6107px == 1936679791) {
                    return m4160a(m6107px, "TSOC", c1417y);
                }
                if (m6107px == 1920233063) {
                    return m4159a(m6107px, "ITUNESADVISORY", c1417y, false, false);
                }
                if (m6107px == 1885823344) {
                    return m4159a(m6107px, "ITUNESGAPLESS", c1417y, false, true);
                }
                if (m6107px == 1936683886) {
                    return m4160a(m6107px, "TVSHOWSORT", c1417y);
                }
                if (m6107px == 1953919848) {
                    return m4160a(m6107px, "TVSHOW", c1417y);
                }
                if (m6107px == 757935405) {
                    return m4166l(c1417y, m6080il);
                }
            }
            C1409q.m5999f("MetadataUtil", "Skipped unknown metadata entry: " + AbstractC1119a.m4064ch(m6107px));
            c1417y.m6077fx(m6080il);
            return null;
        } finally {
            c1417y.m6077fx(m6080il);
        }
    }

    /* renamed from: a */
    public static C1241a m4161a(C1417y c1417y, int i2, String str) {
        while (true) {
            int m6080il = c1417y.m6080il();
            if (m6080il >= i2) {
                return null;
            }
            int m6107px = c1417y.m6107px();
            if (c1417y.m6107px() == 1684108385) {
                int m6107px2 = c1417y.m6107px();
                int m6107px3 = c1417y.m6107px();
                int i3 = m6107px - 16;
                byte[] bArr = new byte[i3];
                c1417y.m6110r(bArr, 0, i3);
                return new C1241a(str, bArr, m6107px3, m6107px2);
            }
            c1417y.m6077fx(m6080il + m6107px);
        }
    }

    /* renamed from: a */
    private static C1238l m4160a(int i2, String str, C1417y c1417y) {
        int m6107px = c1417y.m6107px();
        if (c1417y.m6107px() == 1684108385) {
            c1417y.m6078fz(8);
            return new C1238l(str, null, c1417y.m6076fC(m6107px - 16));
        }
        C1409q.m6001h("MetadataUtil", "Failed to parse text attribute: " + AbstractC1119a.m4064ch(i2));
        return null;
    }

    /* renamed from: b */
    private static C1231e m4164b(int i2, C1417y c1417y) {
        int m6107px = c1417y.m6107px();
        if (c1417y.m6107px() == 1684108385) {
            c1417y.m6078fz(8);
            String m6076fC = c1417y.m6076fC(m6107px - 16);
            return new C1231e(C7963C.LANGUAGE_UNDETERMINED, m6076fC, m6076fC);
        }
        C1409q.m6001h("MetadataUtil", "Failed to parse comment attribute: " + AbstractC1119a.m4064ch(i2));
        return null;
    }

    /* renamed from: a */
    private static AbstractC1234h m4159a(int i2, String str, C1417y c1417y, boolean z, boolean z2) {
        int m4158C = m4158C(c1417y);
        if (z2) {
            m4158C = Math.min(1, m4158C);
        }
        if (m4158C >= 0) {
            if (z) {
                return new C1238l(str, null, Integer.toString(m4158C));
            }
            return new C1231e(C7963C.LANGUAGE_UNDETERMINED, str, Integer.toString(m4158C));
        }
        C1409q.m6001h("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC1119a.m4064ch(i2));
        return null;
    }

    /* renamed from: b */
    private static C1238l m4165b(int i2, String str, C1417y c1417y) {
        int m6107px = c1417y.m6107px();
        if (c1417y.m6107px() == 1684108385 && m6107px >= 22) {
            c1417y.m6078fz(10);
            int m6099pp = c1417y.m6099pp();
            if (m6099pp > 0) {
                String str2 = "" + m6099pp;
                int m6099pp2 = c1417y.m6099pp();
                if (m6099pp2 > 0) {
                    str2 = str2 + "/" + m6099pp2;
                }
                return new C1238l(str, null, str2);
            }
        }
        C1409q.m6001h("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC1119a.m4064ch(i2));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.p040g.p045e.C1238l m4156A(com.applovin.exoplayer2.p063l.C1417y r3) {
        /*
            int r3 = m4158C(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.applovin.exoplayer2.p028e.p035g.C1124f.f3148Ay
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.applovin.exoplayer2.g.e.l r1 = new com.applovin.exoplayer2.g.e.l
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            com.applovin.exoplayer2.p063l.C1409q.m6001h(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p035g.C1124f.m4156A(com.applovin.exoplayer2.l.y):com.applovin.exoplayer2.g.e.l");
    }

    /* renamed from: B */
    private static C1227a m4157B(C1417y c1417y) {
        int m6107px = c1417y.m6107px();
        if (c1417y.m6107px() == 1684108385) {
            int m4063cg = AbstractC1119a.m4063cg(c1417y.m6107px());
            String str = m4063cg == 13 ? "image/jpeg" : m4063cg == 14 ? "image/png" : null;
            if (str == null) {
                C1409q.m6001h("MetadataUtil", "Unrecognized cover art flags: " + m4063cg);
                return null;
            }
            c1417y.m6078fz(4);
            int i2 = m6107px - 16;
            byte[] bArr = new byte[i2];
            c1417y.m6110r(bArr, 0, i2);
            return new C1227a(str, null, 3, bArr);
        }
        C1409q.m6001h("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    /* renamed from: l */
    private static AbstractC1234h m4166l(C1417y c1417y, int i2) {
        String str = null;
        String str2 = null;
        int i3 = -1;
        int i4 = -1;
        while (c1417y.m6080il() < i2) {
            int m6080il = c1417y.m6080il();
            int m6107px = c1417y.m6107px();
            int m6107px2 = c1417y.m6107px();
            c1417y.m6078fz(4);
            if (m6107px2 == 1835360622) {
                str = c1417y.m6076fC(m6107px - 12);
            } else if (m6107px2 == 1851878757) {
                str2 = c1417y.m6076fC(m6107px - 12);
            } else {
                if (m6107px2 == 1684108385) {
                    i3 = m6080il;
                    i4 = m6107px;
                }
                c1417y.m6078fz(m6107px - 12);
            }
        }
        if (str == null || str2 == null || i3 == -1) {
            return null;
        }
        c1417y.m6077fx(i3);
        c1417y.m6078fz(16);
        return new C1235i(str, str2, c1417y.m6076fC(i4 - 16));
    }

    /* renamed from: C */
    private static int m4158C(C1417y c1417y) {
        c1417y.m6078fz(4);
        if (c1417y.m6107px() == 1684108385) {
            c1417y.m6078fz(8);
            return c1417y.m6098po();
        }
        C1409q.m6001h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
