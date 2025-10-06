package com.applovin.exoplayer2.p051i.p056e;

import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p051i.p056e.C1310c;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.i.e.a */
/* loaded from: classes.dex */
public final class C1308a extends AbstractC1301d {

    /* renamed from: Rs */
    private static final Pattern f4566Rs = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: Rt */
    private final boolean f4567Rt;

    /* renamed from: Ru */
    private final C1309b f4568Ru;

    /* renamed from: Rv */
    private Map<String, C1310c> f4569Rv;

    /* renamed from: Rw */
    private float f4570Rw;

    /* renamed from: Rx */
    private float f4571Rx;

    /* renamed from: ez */
    private static float m5321ez(int i2) {
        if (i2 == 0) {
            return 0.05f;
        }
        if (i2 != 1) {
            return i2 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    public C1308a() {
        this(null);
    }

    public C1308a(List<byte[]> list) {
        super("SsaDecoder");
        this.f4570Rw = -3.4028235E38f;
        this.f4571Rx = -3.4028235E38f;
        if (list != null && !list.isEmpty()) {
            this.f4567Rt = true;
            String m5843J = C1392ai.m5843J(list.get(0));
            C1383a.checkArgument(m5843J.startsWith("Format:"));
            this.f4568Ru = (C1309b) C1383a.checkNotNull(C1309b.m5322ac(m5843J));
            m5315ad(new C1417y(list.get(1)));
            return;
        }
        this.f4567Rt = false;
        this.f4568Ru = null;
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C1417y c1417y = new C1417y(bArr, i2);
        if (!this.f4567Rt) {
            m5315ad(c1417y);
        }
        m5312a(c1417y, arrayList, arrayList2);
        return new C1311d(arrayList, arrayList2);
    }

    /* renamed from: ad */
    private void m5315ad(C1417y c1417y) {
        while (true) {
            String m6091pJ = c1417y.m6091pJ();
            if (m6091pJ == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(m6091pJ)) {
                m5316ae(c1417y);
            } else if ("[V4+ Styles]".equalsIgnoreCase(m6091pJ)) {
                this.f4569Rv = m5317af(c1417y);
            } else if ("[V4 Styles]".equalsIgnoreCase(m6091pJ)) {
                C1409q.m6000g("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(m6091pJ)) {
                return;
            }
        }
    }

    /* renamed from: ae */
    private void m5316ae(C1417y c1417y) {
        while (true) {
            String m6091pJ = c1417y.m6091pJ();
            if (m6091pJ == null) {
                return;
            }
            if (c1417y.m6093pj() != 0 && c1417y.m6096pm() == 91) {
                return;
            }
            String[] split = m6091pJ.split(":");
            if (split.length == 2) {
                String lowerCase = Ascii.toLowerCase(split[0].trim());
                lowerCase.hashCode();
                if (lowerCase.equals("playresx")) {
                    this.f4570Rw = Float.parseFloat(split[1].trim());
                } else if (lowerCase.equals("playresy")) {
                    try {
                        this.f4571Rx = Float.parseFloat(split[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    /* renamed from: af */
    private static Map<String, C1310c> m5317af(C1417y c1417y) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1310c.a aVar = null;
        while (true) {
            String m6091pJ = c1417y.m6091pJ();
            if (m6091pJ == null || (c1417y.m6093pj() != 0 && c1417y.m6096pm() == 91)) {
                break;
            }
            if (m6091pJ.startsWith("Format:")) {
                aVar = C1310c.a.m5330ai(m6091pJ);
            } else if (m6091pJ.startsWith("Style:")) {
                if (aVar == null) {
                    C1409q.m6001h("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + m6091pJ);
                } else {
                    C1310c m5323a = C1310c.m5323a(m6091pJ, aVar);
                    if (m5323a != null) {
                        linkedHashMap.put(m5323a.name, m5323a);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    private void m5312a(C1417y c1417y, List<List<C1289a>> list, List<Long> list2) {
        C1309b c1309b = this.f4567Rt ? this.f4568Ru : null;
        while (true) {
            String m6091pJ = c1417y.m6091pJ();
            if (m6091pJ == null) {
                return;
            }
            if (m6091pJ.startsWith("Format:")) {
                c1309b = C1309b.m5322ac(m6091pJ);
            } else if (m6091pJ.startsWith("Dialogue:")) {
                if (c1309b == null) {
                    C1409q.m6001h("SsaDecoder", "Skipping dialogue line before complete format: " + m6091pJ);
                } else {
                    m5313a(m6091pJ, c1309b, list, list2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m5313a(String str, C1309b c1309b, List<List<C1289a>> list, List<Long> list2) {
        C1383a.checkArgument(str.startsWith("Dialogue:"));
        String[] split = str.substring(9).split(",", c1309b.f4576fR);
        if (split.length != c1309b.f4576fR) {
            C1409q.m6001h("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long m5314ab = m5314ab(split[c1309b.f4574Ry]);
        if (m5314ab == C7963C.TIME_UNSET) {
            C1409q.m6001h("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long m5314ab2 = m5314ab(split[c1309b.f4575Rz]);
        if (m5314ab2 == C7963C.TIME_UNSET) {
            C1409q.m6001h("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        C1310c c1310c = (this.f4569Rv == null || c1309b.f4572RA == -1) ? null : this.f4569Rv.get(split[c1309b.f4572RA].trim());
        String str2 = split[c1309b.f4573RB];
        C1289a m5311a = m5311a(C1310c.b.m5332ak(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), c1310c, C1310c.b.m5331aj(str2), this.f4570Rw, this.f4571Rx);
        int m5310a = m5310a(m5314ab2, list2, list);
        for (int m5310a2 = m5310a(m5314ab, list2, list); m5310a2 < m5310a; m5310a2++) {
            list.get(m5310a2).add(m5311a);
        }
    }

    /* renamed from: ab */
    private static long m5314ab(String str) {
        Matcher matcher = f4566Rs.matcher(str.trim());
        return !matcher.matches() ? C7963C.TIME_UNSET : (Long.parseLong((String) C1392ai.m5848R(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) C1392ai.m5848R(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) C1392ai.m5848R(matcher.group(3))) * 1000000) + (Long.parseLong((String) C1392ai.m5848R(matcher.group(4))) * WorkRequest.MIN_BACKOFF_MILLIS);
    }

    /* renamed from: a */
    private static C1289a m5311a(String str, C1310c c1310c, C1310c.b bVar, float f2, float f3) {
        SpannableString spannableString = new SpannableString(str);
        C1289a.a m5205m = new C1289a.a().m5205m(spannableString);
        if (c1310c != null) {
            if (c1310c.f4579RD != null) {
                spannableString.setSpan(new ForegroundColorSpan(c1310c.f4579RD.intValue()), 0, spannableString.length(), 33);
            }
            if (c1310c.f4580RE != -3.4028235E38f && f3 != -3.4028235E38f) {
                m5205m.m5195c(c1310c.f4580RE / f3, 1);
            }
            if (c1310c.f4581RF && c1310c.f4582RG) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (c1310c.f4581RF) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (c1310c.f4582RG) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (c1310c.f4577Pn) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (c1310c.f4583RH) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i2 = -1;
        if (bVar.f4597RC != -1) {
            i2 = bVar.f4597RC;
        } else if (c1310c != null) {
            i2 = c1310c.f4578RC;
        }
        m5205m.m5192a(m5318ew(i2)).m5197eg(m5320ey(i2)).m5196ef(m5319ex(i2));
        if (bVar.f4598RV != null && f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
            m5205m.m5206o(bVar.f4598RV.x / f2);
            m5205m.m5193b(bVar.f4598RV.y / f3, 0);
        } else {
            m5205m.m5206o(m5321ez(m5205m.m5202lS()));
            m5205m.m5193b(m5321ez(m5205m.m5201lR()), 0);
        }
        return m5205m.m5204lU();
    }

    /* renamed from: ew */
    private static Layout.Alignment m5318ew(int i2) {
        switch (i2) {
            case -1:
                return null;
            case 0:
            default:
                C1409q.m6001h("SsaDecoder", "Unknown alignment: " + i2);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    /* renamed from: ex */
    private static int m5319ex(int i2) {
        switch (i2) {
            case -1:
                break;
            case 0:
            default:
                C1409q.m6001h("SsaDecoder", "Unknown alignment: " + i2);
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: ey */
    private static int m5320ey(int i2) {
        switch (i2) {
            case -1:
                break;
            case 0:
            default:
                C1409q.m6001h("SsaDecoder", "Unknown alignment: " + i2);
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: a */
    private static int m5310a(long j2, List<Long> list, List<List<C1289a>> list2) {
        int i2;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i2 = 0;
                break;
            }
            if (list.get(size).longValue() == j2) {
                return size;
            }
            if (list.get(size).longValue() < j2) {
                i2 = size + 1;
                break;
            }
            size--;
        }
        list.add(i2, Long.valueOf(j2));
        list2.add(i2, i2 == 0 ? new ArrayList() : new ArrayList(list2.get(i2 - 1)));
        return i2;
    }
}
