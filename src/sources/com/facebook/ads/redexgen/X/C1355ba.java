package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.ba, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1355ba {
    public InterfaceC1358bd A00;
    public InterfaceC1356bb A01;
    public C1343bO A02;
    public final InterfaceC1365bk A04;
    public final InterfaceC1357bc A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC1356bb A03 = new C0754Fx(this);

    public C1355ba(InterfaceC1365bk interfaceC1365bk, InterfaceC1357bc interfaceC1357bc) {
        this.A04 = interfaceC1365bk;
        this.A05 = interfaceC1357bc;
    }

    public static C1355ba A01() {
        return new C1355ba(new G1(), null);
    }

    private void A03(AbstractC1359be abstractC1359be, InterfaceC1363bi interfaceC1363bi, InterfaceC0753Fw interfaceC0753Fw) {
        C1343bO A00 = C1343bO.A00(abstractC1359be, interfaceC1363bi, interfaceC0753Fw);
        this.A02 = A00;
        InterfaceC1358bd interfaceC1358bd = this.A00;
        if (interfaceC1358bd != null) {
            A00.A03(interfaceC1358bd);
        }
        this.A02.A04(this.A03);
    }

    public final void A04(View view) {
        C1343bO c1343bO = this.A02;
        if (c1343bO != null && view != null) {
            c1343bO.A01(view);
        }
    }

    public final void A05(View view, C1361bg c1361bg) {
        C1343bO c1343bO = this.A02;
        if (c1343bO != null && view != null && c1361bg != null) {
            c1343bO.A02(view, c1361bg);
        }
    }

    public final void A06(AbstractC1359be abstractC1359be, View view) {
        if (abstractC1359be != null && view != null) {
            C0755Fy c0755Fy = new C0755Fy(view, this.A04);
            final InterfaceC1357bc interfaceC1357bc = this.A05;
            A03(abstractC1359be, c0755Fy, new InterfaceC0753Fw(interfaceC1357bc) { // from class: com.facebook.ads.redexgen.X.3f
                public static byte[] A09;
                public static String[] A0A = {"okBgSYhQGmV0QyU32992deBLR6XrdaZQ", "E", "ZDdZ5rthnspWTI3gzSJHBR7aYCyAxUsq", "EsXM2pc2I6J3hYC1V9OQRTCtALa8wmqB", "DKA0ex9266tXplnV6PUb8C0vdYHWYjG4", "tBgdKBpc94v7LWesC8aTGIaQqZdJYwjy", "iZindrm9v6DBRttH7DMzAa7", "d9237vu9oQoOcpvZwewcjFUDz74P7MIA"};
                public static final String A0B;
                public long A00;
                public InterfaceC1358bd A01;
                public final InterfaceC1357bc A02;
                public final Map<String, C1347bS> A06 = new HashMap();
                public final C1348bT A04 = new C1348bT();
                public final C1348bT A03 = new C1348bT();
                public final List<Rect> A05 = new ArrayList(1);
                public final boolean A08 = false;
                public final boolean A07 = false;

                public static String A02(int i2, int i3, int i4) {
                    byte[] copyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
                    for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                        copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 91);
                    }
                    return new String(copyOfRange);
                }

                public static void A03() {
                    A09 = new byte[]{41, 21, 20, 14, 93, 11, 20, 24, 10, 13, 18, 20, 19, 9, 93, 21, 28, 14, 93, 19, 18, 9, 93, 31, 24, 24, 19, 93, 16, 24, 28, 14, 8, 15, 24, 25, 93, 18, 15, 93, 20, 14, 93, 28, 93, 26, 15, 18, 8, 13, 93, 10, 21, 20, 30, 21, 93, 10, 20, 17, 17, 93, 19, 24, 11, 24, 15, 93, 15, 24, 9, 8, 15, 19, 93, 28, 93, 16, 24, 28, 14, 8, 15, 24, 16, 24, 19, 9, 93, 14, 20, 19, 30, 24, 93, 20, 9, 90, 14, 93, 16, 28, 25, 24, 93, 8, 13, 93, 18, 27, 93, 14, 8, 31, 11, 20, 24, 10, 14, 93, 9, 21, 28, 9, 93, 30, 18, 8, 17, 25, 93, 31, 24, 93, 18, 27, 27, 14, 30, 15, 24, 24, 19, 118, 125, 111, 75, 123, 121, 118, Utf8.REPLACEMENT_BYTE, 36, Base64.padSymbol, Base64.padSymbol, 113, 39, 56, 52, 38, 113, 33, 35, 62, 33, 52, 35, 37, 40, 113, 55, 62, 35, 113, 35, 52, 60, 62, 39, 52, 53, 113, 56, 37, 52, 60, 113, 125, 97, 104, 122, 92, 107, 126, 97, 124, 122};
                }

                static {
                    A03();
                    A0B = C04583f.class.getSimpleName();
                }

                {
                    this.A02 = interfaceC1357bc;
                }

                public static Rect A00(C1347bS c1347bS) {
                    Rect rect;
                    Rect rect2;
                    Rect rect3;
                    Rect rect4;
                    Rect rect5;
                    if (c1347bS != null) {
                        rect = c1347bS.A02;
                        if (rect.top != Integer.MIN_VALUE) {
                            rect2 = c1347bS.A02;
                            if (rect2.left != Integer.MIN_VALUE) {
                                rect3 = c1347bS.A02;
                                String[] strArr = A0A;
                                if (strArr[1].length() == strArr[6].length()) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A0A;
                                strArr2[1] = "p";
                                strArr2[6] = "Kr6mbDoiLKwWSgNyXDF2oJW";
                                if (rect3.right != Integer.MIN_VALUE) {
                                    rect4 = c1347bS.A02;
                                    if (rect4.bottom != Integer.MIN_VALUE) {
                                        rect5 = c1347bS.A02;
                                        return rect5;
                                    }
                                }
                            }
                        }
                    }
                    throw new IllegalStateException(A02(0, Opcodes.D2L, 38));
                }

                private C1347bS A01(C1361bg c1361bg, Rect rect, Rect rect2) {
                    boolean A06;
                    Rect rect3;
                    List list;
                    C1347bS c1347bS = this.A06.get(c1361bg.A04);
                    A06 = this.A04.A06(c1361bg);
                    if (A06) {
                        if (c1347bS != null) {
                            c1347bS.A01 = EnumC1351bW.A04;
                        } else {
                            c1347bS = C1347bS.A03(this.A00);
                            this.A06.put(c1361bg.A04, c1347bS);
                        }
                    }
                    rect3 = c1347bS.A02;
                    rect3.set(rect2);
                    list = c1347bS.A03;
                    list.add(new Rect(rect));
                    return c1347bS;
                }

                private void A04(C1348bT c1348bT) {
                    Collection<C1361bg> A01;
                    List list;
                    A01 = c1348bT.A01();
                    for (C1361bg c1361bg : A01) {
                        C1347bS c1347bS = this.A06.get(c1361bg.A04);
                        if (c1347bS == null) {
                            if (this.A02 != null) {
                                String str = A02(150, 36, 10) + c1361bg.A04;
                                throw new NullPointerException(A02(Opcodes.INVOKEDYNAMIC, 10, 85));
                            }
                        } else {
                            c1347bS.A01 = EnumC1351bW.A03;
                            list = c1347bS.A03;
                            list.clear();
                            c1361bg.A03(this);
                            if (this.A08) {
                                Map<String, C1347bS> map = this.A06;
                                String[] strArr = A0A;
                                if (strArr[0].charAt(8) == strArr[2].charAt(8)) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A0A;
                                strArr2[0] = "dCpYPRypiVOHB4OlkAqBqk8EySqTLE1k";
                                strArr2[2] = "r3sjB169HJX8vOmMpko73ANLsggTEmi2";
                                map.remove(c1347bS);
                            } else {
                                continue;
                            }
                        }
                    }
                }

                private void A05(C1348bT c1348bT) {
                    Collection A00;
                    A00 = c1348bT.A00();
                    Iterator it = A00.iterator();
                    while (it.hasNext()) {
                        ((C1361bg) it.next()).A03(this);
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0753Fw
                public final void A3R(C1361bg c1361bg, Rect rect, Rect rect2) {
                    boolean A06;
                    List list;
                    Rect rect3;
                    List list2;
                    A01(c1361bg, rect, rect2);
                    C1361bg c1361bg2 = c1361bg.A01;
                    C1361bg parentViewpointData = C1361bg.A08;
                    if (c1361bg2 == parentViewpointData) {
                        return;
                    }
                    A06 = this.A03.A06(c1361bg2);
                    C1347bS parentViewProperties = this.A06.get(c1361bg2.A04);
                    if (A06) {
                        if (parentViewProperties == null) {
                            parentViewProperties = C1347bS.A03(this.A00);
                            rect3 = parentViewProperties.A02;
                            rect3.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                            this.A06.put(c1361bg2.A04, parentViewProperties);
                        } else {
                            list2 = parentViewProperties.A03;
                            list2.clear();
                            if (!this.A07 || c1361bg2.A04()) {
                                parentViewProperties.A01 = EnumC1351bW.A04;
                            }
                        }
                    }
                    list = parentViewProperties.A03;
                    list.add(new Rect(rect));
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0753Fw
                public final void A3x(long j2, List<Rect> viewportRects) {
                    Collection A01;
                    Collection A012;
                    List list;
                    this.A00 = j2;
                    this.A05.clear();
                    Iterator<Rect> it = viewportRects.iterator();
                    while (it.hasNext()) {
                        this.A05.add(new Rect(it.next()));
                    }
                    A01 = this.A04.A01();
                    Iterator it2 = A01.iterator();
                    while (it2.hasNext()) {
                        this.A06.remove(((C1361bg) it2.next()).A04);
                    }
                    A012 = this.A03.A01();
                    Iterator it3 = A012.iterator();
                    while (it3.hasNext()) {
                        this.A06.remove(((C1361bg) it3.next()).A04);
                    }
                    Iterator<C1347bS> it4 = this.A06.values().iterator();
                    while (it4.hasNext()) {
                        list = it4.next().A03;
                        list.clear();
                    }
                    this.A04.A04();
                    this.A03.A04();
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0753Fw
                public final void A5U() {
                    Collection A00;
                    Collection A002;
                    A05(this.A04);
                    A04(this.A04);
                    A05(this.A03);
                    A04(this.A03);
                    if (this.A01 != null) {
                        String obj = toString();
                        List<Rect> list = this.A05;
                        A00 = this.A04.A00();
                        A002 = this.A03.A00();
                        new C1346bR(obj, this, list, A00, A002);
                        throw new NullPointerException(A02(Opcodes.D2L, 7, 67));
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC1350bV
                public final void A71(C1361bg c1361bg, Rect rect) {
                    List list;
                    rect.setEmpty();
                    list = this.A06.get(c1361bg.A04).A03;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        rect.union((Rect) it.next());
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC1350bV
                public final EnumC1351bW A8A(C1361bg c1361bg) {
                    EnumC1351bW enumC1351bW;
                    enumC1351bW = this.A06.get(c1361bg.A04).A01;
                    return enumC1351bW;
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC1350bV
                public final void A8C(Rect rect) {
                    rect.setEmpty();
                    Iterator<Rect> it = this.A05.iterator();
                    while (it.hasNext()) {
                        rect.union(it.next());
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC1350bV
                public final float A8D(C1361bg c1361bg) {
                    List<Rect> list;
                    C1347bS c1347bS = this.A06.get(c1361bg.A04);
                    if (c1347bS != null) {
                        Rect A00 = A00(c1347bS);
                        int height = A00.height() * A00.width();
                        int totalVisibleArea = 0;
                        list = c1347bS.A03;
                        for (Rect rect : list) {
                            totalVisibleArea += rect.height() * rect.width();
                        }
                        return totalVisibleArea / height;
                    }
                    return 0.0f;
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0753Fw
                public final void AFW(InterfaceC1358bd interfaceC1358bd) {
                    this.A01 = interfaceC1358bd;
                }
            });
        }
    }
}
