package com.applovin.exoplayer2.p051i.p057f;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1410r;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.i.f.a */
/* loaded from: classes.dex */
public final class C1313a extends AbstractC1301d {

    /* renamed from: RX */
    private static final Pattern f4601RX = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: RY */
    private static final Pattern f4602RY = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: RZ */
    private final StringBuilder f4603RZ;

    /* renamed from: Sa */
    private final ArrayList<String> f4604Sa;

    public C1313a() {
        super("SubripDecoder");
        this.f4603RZ = new StringBuilder();
        this.f4604Sa = new ArrayList<>();
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) {
        String str;
        ArrayList arrayList = new ArrayList();
        C1410r c1410r = new C1410r();
        C1417y c1417y = new C1417y(bArr, i2);
        while (true) {
            String m6091pJ = c1417y.m6091pJ();
            int i3 = 0;
            if (m6091pJ == null) {
                break;
            }
            if (m6091pJ.length() != 0) {
                try {
                    Integer.parseInt(m6091pJ);
                    String m6091pJ2 = c1417y.m6091pJ();
                    if (m6091pJ2 == null) {
                        C1409q.m6001h("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f4601RX.matcher(m6091pJ2);
                    if (matcher.matches()) {
                        c1410r.m6005bo(m5335a(matcher, 1));
                        c1410r.m6005bo(m5335a(matcher, 6));
                        this.f4603RZ.setLength(0);
                        this.f4604Sa.clear();
                        for (String m6091pJ3 = c1417y.m6091pJ(); !TextUtils.isEmpty(m6091pJ3); m6091pJ3 = c1417y.m6091pJ()) {
                            if (this.f4603RZ.length() > 0) {
                                this.f4603RZ.append("<br>");
                            }
                            this.f4603RZ.append(m5337a(m6091pJ3, this.f4604Sa));
                        }
                        Spanned fromHtml = Html.fromHtml(this.f4603RZ.toString());
                        while (true) {
                            if (i3 >= this.f4604Sa.size()) {
                                str = null;
                                break;
                            }
                            str = this.f4604Sa.get(i3);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i3++;
                        }
                        arrayList.add(m5336a(fromHtml, str));
                        arrayList.add(C1289a.f4351NV);
                    } else {
                        C1409q.m6001h("SubripDecoder", "Skipping invalid timing: " + m6091pJ2);
                    }
                } catch (NumberFormatException unused) {
                    C1409q.m6001h("SubripDecoder", "Skipping invalid index: " + m6091pJ);
                }
            }
        }
        return new C1314b((C1289a[]) arrayList.toArray(new C1289a[0]), c1410r.m6007pa());
    }

    /* renamed from: a */
    private String m5337a(String str, ArrayList<String> arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = f4602RY.matcher(trim);
        int i2 = 0;
        while (matcher.find()) {
            String group = matcher.group();
            arrayList.add(group);
            int start = matcher.start() - i2;
            int length = group.length();
            sb.replace(start, start + length, "");
            i2 += length;
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    private C1289a m5336a(Spanned spanned, String str) {
        char c2;
        char c3;
        C1289a.a m5205m = new C1289a.a().m5205m(spanned);
        if (str == null) {
            return m5205m.m5204lU();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0 || c2 == 1 || c2 == 2) {
            m5205m.m5197eg(0);
        } else if (c2 == 3 || c2 == 4 || c2 == 5) {
            m5205m.m5197eg(2);
        } else {
            m5205m.m5197eg(1);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        if (c3 == 0 || c3 == 1 || c3 == 2) {
            m5205m.m5196ef(2);
        } else if (c3 == 3 || c3 == 4 || c3 == 5) {
            m5205m.m5196ef(0);
        } else {
            m5205m.m5196ef(1);
        }
        return m5205m.m5206o(m5338eB(m5205m.m5202lS())).m5193b(m5338eB(m5205m.m5201lR()), 0).m5204lU();
    }

    /* renamed from: a */
    private static long m5335a(Matcher matcher, int i2) {
        String group = matcher.group(i2 + 1);
        long parseLong = (group != null ? Long.parseLong(group) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) C1383a.checkNotNull(matcher.group(i2 + 2))) * 60 * 1000) + (Long.parseLong((String) C1383a.checkNotNull(matcher.group(i2 + 3))) * 1000);
        String group2 = matcher.group(i2 + 4);
        if (group2 != null) {
            parseLong += Long.parseLong(group2);
        }
        return parseLong * 1000;
    }

    /* renamed from: eB */
    static float m5338eB(int i2) {
        if (i2 == 0) {
            return 0.08f;
        }
        if (i2 == 1) {
            return 0.5f;
        }
        if (i2 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }
}
