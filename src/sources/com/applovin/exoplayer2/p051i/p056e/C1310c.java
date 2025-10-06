package com.applovin.exoplayer2.p051i.p056e;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.p026b.C1002c;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.i.e.c */
/* loaded from: classes.dex */
final class C1310c {

    /* renamed from: Pn */
    public final boolean f4577Pn;

    /* renamed from: RC */
    public final int f4578RC;

    /* renamed from: RD */
    public final Integer f4579RD;

    /* renamed from: RE */
    public final float f4580RE;

    /* renamed from: RF */
    public final boolean f4581RF;

    /* renamed from: RG */
    public final boolean f4582RG;

    /* renamed from: RH */
    public final boolean f4583RH;
    public final String name;

    /* renamed from: eA */
    private static boolean m5329eA(int i2) {
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private C1310c(String str, int i2, Integer num, float f2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.name = str;
        this.f4578RC = i2;
        this.f4579RD = num;
        this.f4580RE = f2;
        this.f4581RF = z;
        this.f4582RG = z2;
        this.f4577Pn = z3;
        this.f4583RH = z4;
    }

    /* renamed from: a */
    public static C1310c m5323a(String str, a aVar) {
        C1383a.checkArgument(str.startsWith("Style:"));
        String[] split = TextUtils.split(str.substring(6), ",");
        if (split.length != aVar.f4592fR) {
            C1409q.m6001h("SsaStyle", C1392ai.m5859a("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(aVar.f4592fR), Integer.valueOf(split.length), str));
            return null;
        }
        try {
            return new C1310c(split[aVar.f4584RI].trim(), aVar.f4585RJ != -1 ? m5324ad(split[aVar.f4585RJ].trim()) : -1, aVar.f4586RK != -1 ? m5325ae(split[aVar.f4586RK].trim()) : null, aVar.f4587RL != -1 ? m5326af(split[aVar.f4587RL].trim()) : -3.4028235E38f, aVar.f4588RM != -1 && m5327ag(split[aVar.f4588RM].trim()), aVar.f4589RN != -1 && m5327ag(split[aVar.f4589RN].trim()), aVar.f4590RO != -1 && m5327ag(split[aVar.f4590RO].trim()), aVar.f4591RP != -1 && m5327ag(split[aVar.f4591RP].trim()));
        } catch (RuntimeException e2) {
            C1409q.m5996b("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ad */
    public static int m5324ad(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (m5329eA(parseInt)) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        C1409q.m6001h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    /* renamed from: ae */
    public static Integer m5325ae(String str) {
        long parseLong;
        try {
            if (str.startsWith("&H")) {
                parseLong = Long.parseLong(str.substring(2), 16);
            } else {
                parseLong = Long.parseLong(str);
            }
            C1383a.checkArgument(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(C1002c.m3589ad(((parseLong >> 24) & 255) ^ 255), C1002c.m3589ad(parseLong & 255), C1002c.m3589ad((parseLong >> 8) & 255), C1002c.m3589ad((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e2) {
            C1409q.m5996b("SsaStyle", "Failed to parse color expression: '" + str + "'", e2);
            return null;
        }
    }

    /* renamed from: af */
    private static float m5326af(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e2) {
            C1409q.m5996b("SsaStyle", "Failed to parse font size: '" + str + "'", e2);
            return -3.4028235E38f;
        }
    }

    /* renamed from: ag */
    private static boolean m5327ag(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e2) {
            C1409q.m5996b("SsaStyle", "Failed to parse boolean value: '" + str + "'", e2);
            return false;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.e.c$a */
    static final class a {

        /* renamed from: RI */
        public final int f4584RI;

        /* renamed from: RJ */
        public final int f4585RJ;

        /* renamed from: RK */
        public final int f4586RK;

        /* renamed from: RL */
        public final int f4587RL;

        /* renamed from: RM */
        public final int f4588RM;

        /* renamed from: RN */
        public final int f4589RN;

        /* renamed from: RO */
        public final int f4590RO;

        /* renamed from: RP */
        public final int f4591RP;

        /* renamed from: fR */
        public final int f4592fR;

        private a(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f4584RI = i2;
            this.f4585RJ = i3;
            this.f4586RK = i4;
            this.f4587RL = i5;
            this.f4588RM = i6;
            this.f4589RN = i7;
            this.f4590RO = i8;
            this.f4591RP = i9;
            this.f4592fR = i10;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: ai */
        public static a m5330ai(String str) {
            char c2;
            String[] split = TextUtils.split(str.substring(7), ",");
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            for (int i10 = 0; i10 < split.length; i10++) {
                String lowerCase = Ascii.toLowerCase(split[i10].trim());
                lowerCase.hashCode();
                switch (lowerCase.hashCode()) {
                    case -1178781136:
                        if (lowerCase.equals(TtmlNode.ITALIC)) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1026963764:
                        if (lowerCase.equals(TtmlNode.UNDERLINE)) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -192095652:
                        if (lowerCase.equals("strikeout")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -70925746:
                        if (lowerCase.equals("primarycolour")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3029637:
                        if (lowerCase.equals(TtmlNode.BOLD)) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3373707:
                        if (lowerCase.equals("name")) {
                            c2 = 5;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 366554320:
                        if (lowerCase.equals("fontsize")) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1767875043:
                        if (lowerCase.equals("alignment")) {
                            c2 = 7;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        i7 = i10;
                        break;
                    case 1:
                        i8 = i10;
                        break;
                    case 2:
                        i9 = i10;
                        break;
                    case 3:
                        i4 = i10;
                        break;
                    case 4:
                        i6 = i10;
                        break;
                    case 5:
                        i2 = i10;
                        break;
                    case 6:
                        i5 = i10;
                        break;
                    case 7:
                        i3 = i10;
                        break;
                }
            }
            if (i2 != -1) {
                return new a(i2, i3, i4, i5, i6, i7, i8, i9, split.length);
            }
            return null;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.e.c$b */
    static final class b {

        /* renamed from: RQ */
        private static final Pattern f4593RQ = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: RR */
        private static final Pattern f4594RR = Pattern.compile(C1392ai.m5859a("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: RT */
        private static final Pattern f4595RT = Pattern.compile(C1392ai.m5859a("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: RU */
        private static final Pattern f4596RU = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: RC */
        public final int f4597RC;

        /* renamed from: RV */
        public final PointF f4598RV;

        private b(int i2, PointF pointF) {
            this.f4597RC = i2;
            this.f4598RV = pointF;
        }

        /* renamed from: aj */
        public static b m5331aj(String str) {
            Matcher matcher = f4593RQ.matcher(str);
            PointF pointF = null;
            int i2 = -1;
            while (matcher.find()) {
                String str2 = (String) C1383a.checkNotNull(matcher.group(1));
                try {
                    PointF m5333al = m5333al(str2);
                    if (m5333al != null) {
                        pointF = m5333al;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int m5334am = m5334am(str2);
                    if (m5334am != -1) {
                        i2 = m5334am;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i2, pointF);
        }

        /* renamed from: ak */
        public static String m5332ak(String str) {
            return f4593RQ.matcher(str).replaceAll("");
        }

        /* renamed from: al */
        private static PointF m5333al(String str) {
            String group;
            String group2;
            Matcher matcher = f4594RR.matcher(str);
            Matcher matcher2 = f4595RT.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    C1409q.m6000g("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                group = matcher.group(1);
                group2 = matcher.group(2);
            } else {
                if (!find2) {
                    return null;
                }
                group = matcher2.group(1);
                group2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) C1383a.checkNotNull(group)).trim()), Float.parseFloat(((String) C1383a.checkNotNull(group2)).trim()));
        }

        /* renamed from: am */
        private static int m5334am(String str) {
            Matcher matcher = f4596RU.matcher(str);
            if (matcher.find()) {
                return C1310c.m5324ad((String) C1383a.checkNotNull(matcher.group(1)));
            }
            return -1;
        }
    }
}
