package com.applovin.exoplayer2.i.i;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
final class c {
    private static final Pattern To = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern Tp = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final y Tq = new y();
    private final StringBuilder Tr = new StringBuilder();

    public List<d> ah(y yVar) {
        this.Tr.setLength(0);
        int il = yVar.il();
        al(yVar);
        this.Tq.l(yVar.hO(), yVar.il());
        this.Tq.fx(il);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String a2 = a(this.Tq, this.Tr);
            if (a2 == null || !"{".equals(b(this.Tq, this.Tr))) {
                return arrayList;
            }
            d dVar = new d();
            a(dVar, a2);
            String str = null;
            boolean z = false;
            while (!z) {
                int il2 = this.Tq.il();
                String b2 = b(this.Tq, this.Tr);
                boolean z2 = b2 == null || "}".equals(b2);
                if (!z2) {
                    this.Tq.fx(il2);
                    a(this.Tq, dVar, this.Tr);
                }
                str = b2;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(dVar);
            }
        }
    }

    private static String a(y yVar, StringBuilder sb) {
        aj(yVar);
        if (yVar.pj() < 5 || !"::cue".equals(yVar.fB(5))) {
            return null;
        }
        int il = yVar.il();
        String b2 = b(yVar, sb);
        if (b2 == null) {
            return null;
        }
        if ("{".equals(b2)) {
            yVar.fx(il);
            return "";
        }
        String ai = "(".equals(b2) ? ai(yVar) : null;
        if (")".equals(b(yVar, sb))) {
            return ai;
        }
        return null;
    }

    private static String ai(y yVar) {
        int il = yVar.il();
        int pk = yVar.pk();
        boolean z = false;
        while (il < pk && !z) {
            int i2 = il + 1;
            z = ((char) yVar.hO()[il]) == ')';
            il = i2;
        }
        return yVar.fB((il - 1) - yVar.il()).trim();
    }

    private static void a(y yVar, d dVar, StringBuilder sb) {
        aj(yVar);
        String d2 = d(yVar, sb);
        if (!"".equals(d2) && ":".equals(b(yVar, sb))) {
            aj(yVar);
            String c2 = c(yVar, sb);
            if (c2 == null || "".equals(c2)) {
                return;
            }
            int il = yVar.il();
            String b2 = b(yVar, sb);
            if (!";".equals(b2)) {
                if (!"}".equals(b2)) {
                    return;
                } else {
                    yVar.fx(il);
                }
            }
            if ("color".equals(d2)) {
                dVar.eI(com.applovin.exoplayer2.l.f.aT(c2));
                return;
            }
            if ("background-color".equals(d2)) {
                dVar.eJ(com.applovin.exoplayer2.l.f.aT(c2));
                return;
            }
            boolean z = true;
            if ("ruby-position".equals(d2)) {
                if ("over".equals(c2)) {
                    dVar.eL(1);
                    return;
                } else {
                    if ("under".equals(c2)) {
                        dVar.eL(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(d2)) {
                if (!"all".equals(c2) && !c2.startsWith("digits")) {
                    z = false;
                }
                dVar.ab(z);
                return;
            }
            if ("text-decoration".equals(d2)) {
                if (TtmlNode.UNDERLINE.equals(c2)) {
                    dVar.Y(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(d2)) {
                dVar.az(c2);
                return;
            }
            if ("font-weight".equals(d2)) {
                if (TtmlNode.BOLD.equals(c2)) {
                    dVar.Z(true);
                }
            } else if ("font-style".equals(d2)) {
                if (TtmlNode.ITALIC.equals(c2)) {
                    dVar.aa(true);
                }
            } else if ("font-size".equals(d2)) {
                a(c2, dVar);
            }
        }
    }

    static void aj(y yVar) {
        while (true) {
            for (boolean z = true; yVar.pj() > 0 && z; z = false) {
                if (!ak(yVar) && !am(yVar)) {
                }
            }
            return;
        }
    }

    static String b(y yVar, StringBuilder sb) {
        aj(yVar);
        if (yVar.pj() == 0) {
            return null;
        }
        String d2 = d(yVar, sb);
        if (!"".equals(d2)) {
            return d2;
        }
        return "" + ((char) yVar.po());
    }

    private static boolean ak(y yVar) {
        char E = E(yVar, yVar.il());
        if (E != '\t' && E != '\n' && E != '\f' && E != '\r' && E != ' ') {
            return false;
        }
        yVar.fz(1);
        return true;
    }

    static void al(y yVar) {
        while (!TextUtils.isEmpty(yVar.pJ())) {
        }
    }

    private static char E(y yVar, int i2) {
        return (char) yVar.hO()[i2];
    }

    private static String c(y yVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int il = yVar.il();
            String b2 = b(yVar, sb);
            if (b2 == null) {
                return null;
            }
            if ("}".equals(b2) || ";".equals(b2)) {
                yVar.fx(il);
                z = true;
            } else {
                sb2.append(b2);
            }
        }
        return sb2.toString();
    }

    private static boolean am(y yVar) {
        int il = yVar.il();
        int pk = yVar.pk();
        byte[] hO = yVar.hO();
        if (il + 2 > pk) {
            return false;
        }
        int i2 = il + 1;
        if (hO[il] != 47) {
            return false;
        }
        int i3 = i2 + 1;
        if (hO[i2] != 42) {
            return false;
        }
        while (true) {
            int i4 = i3 + 1;
            if (i4 < pk) {
                if (((char) hO[i3]) == '*' && ((char) hO[i4]) == '/') {
                    i3 = i4 + 1;
                    pk = i3;
                } else {
                    i3 = i4;
                }
            } else {
                yVar.fz(pk - yVar.il());
                return true;
            }
        }
    }

    private static String d(y yVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int il = yVar.il();
        int pk = yVar.pk();
        while (il < pk && !z) {
            char c2 = (char) yVar.hO()[il];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                il++;
                sb.append(c2);
            }
        }
        yVar.fz(il - yVar.il());
        return sb.toString();
    }

    private static void a(String str, d dVar) {
        Matcher matcher = Tp.matcher(Ascii.toLowerCase(str));
        if (!matcher.matches()) {
            q.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                dVar.eK(3);
                break;
            case "em":
                dVar.eK(2);
                break;
            case "px":
                dVar.eK(1);
                break;
            default:
                throw new IllegalStateException();
        }
        dVar.u(Float.parseFloat((String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(1))));
    }

    private void a(d dVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = To.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                dVar.ay((String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(1)));
            }
            str = str.substring(0, indexOf);
        }
        String[] l2 = ai.l(str, "\\.");
        String str2 = l2[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            dVar.ax(str2.substring(0, indexOf2));
            dVar.aw(str2.substring(indexOf2 + 1));
        } else {
            dVar.ax(str2);
        }
        if (l2.length > 1) {
            dVar.a((String[]) ai.a(l2, 1, l2.length));
        }
    }
}
