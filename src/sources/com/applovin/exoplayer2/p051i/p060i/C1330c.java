package com.applovin.exoplayer2.p051i.p060i;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1398f;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.i.i.c */
/* loaded from: classes.dex */
final class C1330c {

    /* renamed from: To */
    private static final Pattern f4688To = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: Tp */
    private static final Pattern f4689Tp = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: Tq */
    private final C1417y f4690Tq = new C1417y();

    /* renamed from: Tr */
    private final StringBuilder f4691Tr = new StringBuilder();

    /* renamed from: ah */
    public List<C1331d> m5437ah(C1417y c1417y) {
        this.f4691Tr.setLength(0);
        int m6080il = c1417y.m6080il();
        m5432al(c1417y);
        this.f4690Tq.m6081l(c1417y.m6079hO(), c1417y.m6080il());
        this.f4690Tq.m6077fx(m6080il);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String m5425a = m5425a(this.f4690Tq, this.f4691Tr);
            if (m5425a == null || !"{".equals(m5434b(this.f4690Tq, this.f4691Tr))) {
                return arrayList;
            }
            C1331d c1331d = new C1331d();
            m5426a(c1331d, m5425a);
            String str = null;
            boolean z = false;
            while (!z) {
                int m6080il2 = this.f4690Tq.m6080il();
                String m5434b = m5434b(this.f4690Tq, this.f4691Tr);
                boolean z2 = m5434b == null || "}".equals(m5434b);
                if (!z2) {
                    this.f4690Tq.m6077fx(m6080il2);
                    m5427a(this.f4690Tq, c1331d, this.f4691Tr);
                }
                str = m5434b;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(c1331d);
            }
        }
    }

    /* renamed from: a */
    private static String m5425a(C1417y c1417y, StringBuilder sb) {
        m5430aj(c1417y);
        if (c1417y.m6093pj() < 5 || !"::cue".equals(c1417y.m6075fB(5))) {
            return null;
        }
        int m6080il = c1417y.m6080il();
        String m5434b = m5434b(c1417y, sb);
        if (m5434b == null) {
            return null;
        }
        if ("{".equals(m5434b)) {
            c1417y.m6077fx(m6080il);
            return "";
        }
        String m5429ai = "(".equals(m5434b) ? m5429ai(c1417y) : null;
        if (")".equals(m5434b(c1417y, sb))) {
            return m5429ai;
        }
        return null;
    }

    /* renamed from: ai */
    private static String m5429ai(C1417y c1417y) {
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        boolean z = false;
        while (m6080il < m6094pk && !z) {
            int i2 = m6080il + 1;
            z = ((char) c1417y.m6079hO()[m6080il]) == ')';
            m6080il = i2;
        }
        return c1417y.m6075fB((m6080il - 1) - c1417y.m6080il()).trim();
    }

    /* renamed from: a */
    private static void m5427a(C1417y c1417y, C1331d c1331d, StringBuilder sb) {
        m5430aj(c1417y);
        String m5436d = m5436d(c1417y, sb);
        if (!"".equals(m5436d) && ":".equals(m5434b(c1417y, sb))) {
            m5430aj(c1417y);
            String m5435c = m5435c(c1417y, sb);
            if (m5435c == null || "".equals(m5435c)) {
                return;
            }
            int m6080il = c1417y.m6080il();
            String m5434b = m5434b(c1417y, sb);
            if (!";".equals(m5434b)) {
                if (!"}".equals(m5434b)) {
                    return;
                } else {
                    c1417y.m6077fx(m6080il);
                }
            }
            if ("color".equals(m5436d)) {
                c1331d.m5449eI(C1398f.m5948aT(m5435c));
                return;
            }
            if ("background-color".equals(m5436d)) {
                c1331d.m5450eJ(C1398f.m5948aT(m5435c));
                return;
            }
            boolean z = true;
            if ("ruby-position".equals(m5436d)) {
                if ("over".equals(m5435c)) {
                    c1331d.m5452eL(1);
                    return;
                } else {
                    if ("under".equals(m5435c)) {
                        c1331d.m5452eL(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(m5436d)) {
                if (!"all".equals(m5435c) && !m5435c.startsWith("digits")) {
                    z = false;
                }
                c1331d.m5444ab(z);
                return;
            }
            if ("text-decoration".equals(m5436d)) {
                if (TtmlNode.UNDERLINE.equals(m5435c)) {
                    c1331d.m5439Y(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(m5436d)) {
                c1331d.m5448az(m5435c);
                return;
            }
            if ("font-weight".equals(m5436d)) {
                if (TtmlNode.BOLD.equals(m5435c)) {
                    c1331d.m5440Z(true);
                }
            } else if ("font-style".equals(m5436d)) {
                if (TtmlNode.ITALIC.equals(m5435c)) {
                    c1331d.m5443aa(true);
                }
            } else if ("font-size".equals(m5436d)) {
                m5428a(m5435c, c1331d);
            }
        }
    }

    /* renamed from: aj */
    static void m5430aj(C1417y c1417y) {
        while (true) {
            for (boolean z = true; c1417y.m6093pj() > 0 && z; z = false) {
                if (!m5431ak(c1417y) && !m5433am(c1417y)) {
                }
            }
            return;
        }
    }

    /* renamed from: b */
    static String m5434b(C1417y c1417y, StringBuilder sb) {
        m5430aj(c1417y);
        if (c1417y.m6093pj() == 0) {
            return null;
        }
        String m5436d = m5436d(c1417y, sb);
        if (!"".equals(m5436d)) {
            return m5436d;
        }
        return "" + ((char) c1417y.m6098po());
    }

    /* renamed from: ak */
    private static boolean m5431ak(C1417y c1417y) {
        char m5424E = m5424E(c1417y, c1417y.m6080il());
        if (m5424E != '\t' && m5424E != '\n' && m5424E != '\f' && m5424E != '\r' && m5424E != ' ') {
            return false;
        }
        c1417y.m6078fz(1);
        return true;
    }

    /* renamed from: al */
    static void m5432al(C1417y c1417y) {
        while (!TextUtils.isEmpty(c1417y.m6091pJ())) {
        }
    }

    /* renamed from: E */
    private static char m5424E(C1417y c1417y, int i2) {
        return (char) c1417y.m6079hO()[i2];
    }

    /* renamed from: c */
    private static String m5435c(C1417y c1417y, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int m6080il = c1417y.m6080il();
            String m5434b = m5434b(c1417y, sb);
            if (m5434b == null) {
                return null;
            }
            if ("}".equals(m5434b) || ";".equals(m5434b)) {
                c1417y.m6077fx(m6080il);
                z = true;
            } else {
                sb2.append(m5434b);
            }
        }
        return sb2.toString();
    }

    /* renamed from: am */
    private static boolean m5433am(C1417y c1417y) {
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        byte[] m6079hO = c1417y.m6079hO();
        if (m6080il + 2 > m6094pk) {
            return false;
        }
        int i2 = m6080il + 1;
        if (m6079hO[m6080il] != 47) {
            return false;
        }
        int i3 = i2 + 1;
        if (m6079hO[i2] != 42) {
            return false;
        }
        while (true) {
            int i4 = i3 + 1;
            if (i4 < m6094pk) {
                if (((char) m6079hO[i3]) == '*' && ((char) m6079hO[i4]) == '/') {
                    i3 = i4 + 1;
                    m6094pk = i3;
                } else {
                    i3 = i4;
                }
            } else {
                c1417y.m6078fz(m6094pk - c1417y.m6080il());
                return true;
            }
        }
    }

    /* renamed from: d */
    private static String m5436d(C1417y c1417y, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        while (m6080il < m6094pk && !z) {
            char c2 = (char) c1417y.m6079hO()[m6080il];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                m6080il++;
                sb.append(c2);
            }
        }
        c1417y.m6078fz(m6080il - c1417y.m6080il());
        return sb.toString();
    }

    /* renamed from: a */
    private static void m5428a(String str, C1331d c1331d) {
        Matcher matcher = f4689Tp.matcher(Ascii.toLowerCase(str));
        if (!matcher.matches()) {
            C1409q.m6001h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) C1383a.checkNotNull(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                c1331d.m5451eK(3);
                break;
            case "em":
                c1331d.m5451eK(2);
                break;
            case "px":
                c1331d.m5451eK(1);
                break;
            default:
                throw new IllegalStateException();
        }
        c1331d.m5465u(Float.parseFloat((String) C1383a.checkNotNull(matcher.group(1))));
    }

    /* renamed from: a */
    private void m5426a(C1331d c1331d, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = f4688To.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                c1331d.m5447ay((String) C1383a.checkNotNull(matcher.group(1)));
            }
            str = str.substring(0, indexOf);
        }
        String[] m5914l = C1392ai.m5914l(str, "\\.");
        String str2 = m5914l[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            c1331d.m5446ax(str2.substring(0, indexOf2));
            c1331d.m5445aw(str2.substring(indexOf2 + 1));
        } else {
            c1331d.m5446ax(str2);
        }
        if (m5914l.length > 1) {
            c1331d.m5442a((String[]) C1392ai.m5871a(m5914l, 1, m5914l.length));
        }
    }
}
